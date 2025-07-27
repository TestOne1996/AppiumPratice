package testpackageappiumrundemo;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.remote.AutomationName;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class AndroidRunDemo {
    public static void main(String[] args) throws MalformedURLException, InterruptedException {
        //This is configuration for Android Appium run demo
        UiAutomator2Options Objec_android=new UiAutomator2Options();
        Objec_android.setPlatformName("Android");
        Objec_android.setAutomationName(AutomationName.ANDROID_UIAUTOMATOR2);
        Objec_android.setUdid("emulator-5554");
      //  Objec_android.setApp(System.getProperty("user.dir") + "/src/test/resources/sampleapp/Android.SauceLabs.Mobile.Sample.app.2.7.1.apk");
        //open the app by app package and app activity
//        Objec_android.setAppPackage("com.swaglabsmobileapp");
//        Objec_android.setAppActivity("com.swaglabsmobileapp.MainActivity");

        Objec_android.setAppPackage("com.android.vending");
     //   Objec_android.setAppActivity("com.google.android.finsky.unauthenticated.activity.UnauthenticatedMainActivity");

        Objec_android.setUiautomator2ServerLaunchTimeout(Duration.ofSeconds(20000)); // 20 seconds
        AndroidDriver driver=new AndroidDriver(new URL("http://127.0.0.1:4723"), Objec_android);
        Thread.sleep(30000); // Wait for 30 seconds to observe the app launch
        driver.quit(); // Close the app and end the session
    }
}
