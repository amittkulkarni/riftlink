package com.riftlink.p2p;

import com.riftlink.p2p.service.*;
import com.riftlink.p2p.ui.viewmodel.MainViewModel;
import com.riftlink.p2p.ui.viewmodel.MainWindowController;
import com.riftlink.p2p.util.Constants;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.InetAddress;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import net.rgielen.fxweaver.core.FxWeaver;
import javafx.application.Platform;
import javafx.scene.Parent;

/**
 * The main entry point for the RiftLink P2P application.
 * Initializes services, loads the UI, and manages the application lifecycle.
 */
@SpringBootApplication
public class RiftLinkApp extends Application {
    private static final Logger logger = LoggerFactory.getLogger(RiftLinkApp.class);

    private ConfigurableApplicationContext applicationContext;

    public static void main(String[] args) {
        launch(RiftLinkApp.class, args);
    }

    @Override
    public void init() {
        String[] args = getParameters().getRaw().toArray(new String[0]);
        this.applicationContext = new SpringApplicationBuilder()
                .sources(RiftLinkApp.class)
                .run(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        logger.info("Starting RiftLink P2P Application...");

        FxWeaver fxWeaver = applicationContext.getBean(FxWeaver.class);
        Parent root = fxWeaver.loadView(MainWindowController.class);
        Scene scene = new Scene(root);

        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/styles.css")).toExternalForm());

        primaryStage.setTitle("RiftLink P2P");
        primaryStage.setScene(scene);
        primaryStage.show();

        P2PService p2pService = applicationContext.getBean(P2PService.class);
        handleBootstrapping(p2pService);
    }

    /**
     * Handles the peer bootstrapping logic based on command-line arguments.
     */
    private void handleBootstrapping(P2PService p2pService) {
        Parameters params = getParameters();
        List<String> args = params.getRaw();
        InetAddress bootstrapAddress = null;
        int bootstrapPort = Constants.P2P_PORT;

        if (!args.isEmpty()) {
            try {
                String[] parts = args.get(0).split(":");
                bootstrapAddress = InetAddress.getByName(parts[0]);
                if (parts.length > 1) {
                    bootstrapPort = Integer.parseInt(parts[1]);
                }
            } catch (Exception e) {
                logger.error("Invalid bootstrap address provided: {}. Starting as a root peer.", args.get(0), e);
            }
        }

        p2pService.start(bootstrapAddress, bootstrapPort);
    }
    
    @Override
    public void stop() {
        logger.info("Shutting down RiftLink P2P Application...");
        this.applicationContext.close();
        Platform.exit();
        logger.info("Shutdown complete.");
    }
}