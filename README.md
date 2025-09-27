# RiftLink P2P - Optimized Edition

A peer-to-peer file sharing application built with Java and JavaFX, featuring distributed hash table (DHT) technology for decentralized file discovery and transfer.

## 🚀 Improvements Made

### Bug Fixes
- **Fixed TomP2P dependency issue**: Changed repository URL from HTTP to HTTPS to comply with Maven 3.8+ security requirements
- **Removed duplicate code**: Fixed duplicate `setupDoubleClickActions()` method in MainWindowController
- **Fixed resource leaks**: Properly closing sockets and file handles
- **Added null checks**: Added proper null validation in P2PService methods

### Performance Optimizations
- **NIO-based file operations**: Implemented efficient FileUtils class using Java NIO for chunk reading/writing
- **Optimized chunk handling**: Removed unnecessary byte array copies in FileManager
- **Improved memory usage**: Reduced object creation in hot paths
- **Automatic cleanup**: Added automatic chunk directory cleanup after successful file reassembly

### Code Structure Improvements
- **Centralized configuration**: Created AppConfig singleton for managing application paths
- **Simplified security**: Replaced complex SSL implementation with simple socket communication (for development)
- **Cleaner imports**: Removed unused imports across all classes
- **Better error handling**: Improved exception handling and logging

### Dependency Updates
- Updated JavaFX to version 21 (from 17.0.2)
- Updated SLF4J to 2.0.9 (from 2.0.7)
- Updated Logback to 1.4.11 (from 1.4.7)
- Added Maven Compiler Plugin 3.11.0 for better Java 17+ support

## 📋 Requirements

- Java 17 or higher
- Maven 3.6+ (or use the included portable Maven)

## 🛠️ Building the Application

```bash
# Using system Maven
mvn clean package

# Or using the included portable Maven
./apache-maven-3.8.8/bin/mvn clean package
```

The packaged JAR will be created at `target/p2p-1.0.0.jar`

## 🚀 Running the Application

### As the first peer (bootstrap node):
```bash
java -jar target/p2p-1.0.0.jar
```

### Connecting to an existing network:
```bash
java -jar target/p2p-1.0.0.jar <bootstrap-ip>:<bootstrap-port>
# Example: java -jar target/p2p-1.0.0.jar 192.168.1.100:4001
```

## 🏗️ Architecture

### Core Components

- **P2PService**: Manages DHT operations using TomP2P library
- **FileManager**: Handles file chunking, hashing, and reassembly with NIO optimizations
- **UploadManager**: Serves file chunks to requesting peers
- **DownloadManager**: Manages concurrent chunk downloads with pause/resume support
- **SecurityService**: Simplified socket communication layer
- **MainViewModel**: MVVM pattern implementation for UI state management

### Key Features

- **Distributed Hash Table (DHT)**: Decentralized file discovery
- **Chunk-based transfers**: Files split into 1MB chunks for efficient transfer
- **SHA-256 verification**: Each chunk verified for integrity
- **Concurrent downloads**: Multiple chunks downloaded in parallel
- **JavaFX UI**: Modern, responsive user interface
- **Pause/Resume support**: Download management capabilities

## 📁 File Structure

```
~/.riftlink/
├── shared/        # Files you're sharing
├── downloads/     # Downloaded files and temporary chunks
└── *.rift         # Metadata files for shared content
```

## 🔧 Configuration

Default ports:
- P2P DHT: 4001
- File Transfer: 4443

These can be modified in `Constants.java`

## 🎯 Usage

1. **Share a file**: Library tab → "Share New File..." → Select file
2. **Search for files**: Search tab → Enter infohash → Search
3. **Download**: Double-click search result or select and click Download
4. **Manage downloads**: Downloads tab → Pause/Resume/Cancel options

## ⚠️ Security Note

The current implementation uses plain sockets without encryption for simplicity. For production use, implement proper TLS/SSL with certificate validation.

## 📊 Performance

- Efficient NIO-based file operations
- Minimal memory footprint
- Concurrent chunk processing
- Automatic resource cleanup
- Optimized for files of any size

## 🐛 Known Limitations

- Search currently requires exact infohash (no keyword search)
- No encryption in current simplified version
- Single shared folder structure
- No bandwidth limiting options

## 📜 License

This project is licensed under the MIT License - see the LICENSE file for details.