package Utility;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

/**
 * This listener class is used to automatically apply the RetryAnalyzer
 * to every @Test method at runtime.
 */
public class AnnotationTransformer implements IAnnotationTransformer {

    @Override
    public void transform(ITestAnnotation annotation, Class testClass,
                          Constructor testConstructor, Method testMethod) {
        // This method is called by TestNG for every test.
        // We set the retryAnalyzer for the test to be our custom RetryAnalyzer class.
        annotation.setRetryAnalyzer(RetryAnalyser.class);
    }
}
