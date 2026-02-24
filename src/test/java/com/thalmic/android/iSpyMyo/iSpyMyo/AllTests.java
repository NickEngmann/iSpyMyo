package com.thalmic.android.iSpyMyo.iSpyMyo;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
    MainTest.class,
    SaveTextTest.class,
    SaveAudioTest.class,
    PhoneCallTest.class,
    SplashTest.class,
    HowToTest.class
})
public class AllTests {
    // This class combines all tests into a single suite
}
