package ListenerUtilization;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseclassUtility.Baseclass;

// Correct annotation usage - your custom listener class
@Listeners(ListenerUtilization.Listeners.class)
public class ListenersTest extends Baseclass {

    @Test
    public void demo() {
        System.out.println("Listeners Test");
        Assert.fail(); // This test will fail intentionally
    }

    @Test(dependsO
