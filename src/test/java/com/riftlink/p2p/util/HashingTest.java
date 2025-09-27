package com.riftlink.p2p.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HashingTest {
    
    @Test
    public void testSha256() {
        String testData = "Hello, RiftLink!";
        String hash = Hashing.sha256(testData.getBytes());
        
        assertNotNull(hash);
        assertEquals(64, hash.length()); // SHA-256 produces 64 hex characters
        assertTrue(hash.matches("[a-f0-9]+"));
    }
    
    @Test
    public void testCreateInfoHash() {
        TestObject obj = new TestObject("test", 123);
        String hash = Hashing.createInfoHash(obj);
        
        assertNotNull(hash);
        assertEquals(64, hash.length());
    }
    
    static class TestObject {
        String name;
        int value;
        
        TestObject(String name, int value) {
            this.name = name;
            this.value = value;
        }
    }
}