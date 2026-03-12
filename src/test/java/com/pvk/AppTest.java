package com.pvk;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

public class AppTest extends TestCase {

    public AppTest(String testName) {
        super(testName);
    }

    public static Test suite() {
        return new TestSuite(AppTest.class);
    }

    public void testFactorial() {

        assertEquals(120, App.factorial(5));
        assertEquals(1, App.factorial(0));
        assertEquals(6, App.factorial(3));

    }
}