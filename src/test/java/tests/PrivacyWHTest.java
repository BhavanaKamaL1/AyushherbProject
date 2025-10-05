package tests;

import java.io.IOException;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.PrivacyWHPage;

public class PrivacyWHTest extends BaseClass{

	
	@Test
	public void privacytest() throws IOException {
		PrivacyWHPage privacy =new PrivacyWHPage(driver);
		privacy.redirectToPrivacy();
		privacy.youtubewindowhandle();
	}
}
