package utils;

import org.testng.Assert;

public class TestNGUtils {

	public static CharSequence expected;
	public static String actual;
	

		
	public static void assertFail(String message) {

		if(actual.contains(expected)) {
			System.out.println("print as wrong ");
		} else {
		
			System.out.println(expected+" not present in "+actual);
		}
	}
	
	
	public static void verifyTextPresent(String actual, String expected) {

        if (actual.contains(expected)) {
            Assert.assertTrue(true);
        } else {
            Assert.fail(expected + " not present in " + actual);
        }
    }
}
	
		
	


