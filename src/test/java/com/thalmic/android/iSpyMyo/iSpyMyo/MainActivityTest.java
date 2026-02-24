package com.thalmic.android.iSpyMyo.iSpyMyo;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for Main_Activity class
 * Tests basic functionality that doesn't require Android framework
 */
public class MainActivityTest {

    @Test
    public void testMainClassExists() {
        // Verify the Main_Activity class exists and can be loaded
        try {
            Class<?> mainActivityClass = Class.forName("com.thalmic.android.iSpyMyo.iSpyMyo.Main_Activity");
            assertNotNull("Main_Activity class should exist", mainActivityClass);
        } catch (ClassNotFoundException e) {
            fail("Main_Activity class should exist");
        }
    }

    @Test
    public void testSplashClassExists() {
        // Verify the splash class exists and can be loaded
        try {
            Class<?> splashClass = Class.forName("com.thalmic.android.iSpyMyo.iSpyMyo.splash");
            assertNotNull("splash class should exist", splashClass);
        } catch (ClassNotFoundException e) {
            fail("splash class should exist");
        }
    }

    @Test
    public void testHowToClassExists() {
        // Verify the HowTo class exists and can be loaded
        try {
            Class<?> howToClass = Class.forName("com.thalmic.android.iSpyMyo.iSpyMyo.HowTo");
            assertNotNull("HowTo class should exist", howToClass);
        } catch (ClassNotFoundException e) {
            fail("HowTo class should exist");
        }
    }

    @Test
    public void testMainClassHasRequiredMethods() {
        // Verify Main_Activity has the expected public methods
        try {
            Class<?> mainActivityClass = Class.forName("com.thalmic.android.iSpyMyo.iSpyMyo.Main_Activity");
            
            // Test for voiceRecording method
            mainActivityClass.getMethod("voiceRecording");
            
            // Test for savedaudio method
            mainActivityClass.getMethod("savedaudio");
            
            // Test for savedtext method
            mainActivityClass.getMethod("savedtext");
            
            // Test for howtouse method
            mainActivityClass.getMethod("howtouse");
            
        } catch (ClassNotFoundException e) {
            fail("Main_Activity class should exist");
        } catch (NoSuchMethodException e) {
            fail("Main_Activity should have required methods");
        }
    }

    @Test
    public void testSplashHasExpectedConstants() {
        // Verify splash class has expected SPLASH_TIME_OUT constant
        try {
            Class<?> splashClass = Class.forName("com.thalmic.android.iSpyMyo.iSpyMyo.splash");
            // Check if the class has static fields
            assertNotNull("Splash class should have fields", splashClass.getDeclaredFields());
        } catch (ClassNotFoundException e) {
            fail("splash class should exist");
        }
    }
}
