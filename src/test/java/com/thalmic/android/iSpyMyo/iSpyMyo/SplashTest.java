package com.thalmic.android.iSpyMyo.iSpyMyo;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.android.controller.ActivityController;

@RunWith(RobolectricTestRunner.class)
public class SplashTest {
    
    private splash activity;
    private ActivityController<splash> controller;
    
    @Before
    public void setUp() {
        controller = ActivityController.of(splash.class);
        activity = controller.create().start().resume().get();
    }
    
    @Test
    public void testOnCreate() {
        assertNotNull("Activity should be created successfully", activity);
    }
    
    @Test
    public void testOnResume() {
        activity.onResume();
        assertTrue("onResume should complete without error", true);
    }
}
