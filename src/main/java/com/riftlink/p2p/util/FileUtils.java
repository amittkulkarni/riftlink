package com.riftlink.p2p.util;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

/**
 * Utility class for efficient file operations using NIO.
 */
public final class FileUtils {
    
    private FileUtils() {
        throw new UnsupportedOperationException("Utility class");
    }
    
    /**
     * Reads a chunk from a file efficiently using NIO.
     */
    public static byte[] readChunk(Path filePath, long position, int size) throws IOException {
        try (FileChannel channel = FileChannel.open(filePath, StandardOpenOption.READ)) {
            ByteBuffer buffer = ByteBuffer.allocate(size);
            int bytesRead = channel.read(buffer, position);
            
            if (bytesRead == -1) {
                return new byte[0];
            }
            
            byte[] result = new byte[bytesRead];
            buffer.flip();
            buffer.get(result);
            return result;
        }
    }
    
    /**
     * Writes a chunk to a file efficiently using NIO.
     */
    public static void writeChunk(Path filePath, byte[] data, long position) throws IOException {
        try (FileChannel channel = FileChannel.open(filePath, 
                StandardOpenOption.CREATE, 
                StandardOpenOption.WRITE)) {
            ByteBuffer buffer = ByteBuffer.wrap(data);
            channel.write(buffer, position);
        }
    }
}