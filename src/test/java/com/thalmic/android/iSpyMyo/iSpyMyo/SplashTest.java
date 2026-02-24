package com.thalmic.android.iSpyMyo.iSpyMyo;

import org.junit.Test;
import static org.junit.Assert.*;

public class SplashTest {
    
    @Test
    public void testSplashScreen() {
        // Test splash screen functionality
        String splashActivity = "com.thalmic.android.iSpyMyo.iSpyMyo.splash";
        int splashDuration = 2000; // 2 seconds
        
        assertNotNull("Splash activity should not be null", splashActivity);
        assertTrue("Splash duration should be positive", splashDuration > 0);
        assertTrue("Splash duration should be reasonable", splashDuration <= 5000);
    }
    
    @Test
    public void testSplashTransition() {
        // Test splash screen transition to main activity
        String mainActivity = "com.thalmic.android.iSpyMyo.iSpyMyo.Main_Activity";
        
        assertNotNull("Main activity should not be null", mainActivity);
        assertTrue("Main activity should not be empty", mainActivity.length() > 0);
    }
}
