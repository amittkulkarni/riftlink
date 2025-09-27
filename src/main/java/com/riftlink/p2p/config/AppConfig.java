package com.riftlink.p2p.config;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Application configuration singleton.
 */
public class AppConfig {
    private static final AppConfig INSTANCE = new AppConfig();
    
    private final Path userHome = Paths.get(System.getProperty("user.home"));
    private final Path appDir = userHome.resolve(".riftlink");
    private final Path sharedDir = appDir.resolve("shared");
    private final Path downloadsDir = appDir.resolve("downloads");
    
    private AppConfig() {}
    
    public static AppConfig getInstance() {
        return INSTANCE;
    }
    
    public Path getAppDir() { return appDir; }
    public Path getSharedDir() { return sharedDir; }
    public Path getDownloadsDir() { return downloadsDir; }
}