package com.downloadfile;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DownloadFileToCustomFolder {

	public static void main(String[] args) throws InterruptedException {
		String downloadfolderPath = "E:\\Eclipse_Workspace\\DownloadFileUsingSelenium\\JenkinsDownloads";

		// Create the directory if it does not exist

		File file = new File(downloadfolderPath);
		if (!file.exists()) {
			System.out.println("Jenkins Folder is not present, so creating new folder");

			if (file.mkdir()) {
				System.out.println("Created Jenkins Download Directory");
			} else {
				System.out.println("Failed to create directory");
			}

		} else {
			System.out.println("Jenkins Download Folder is already present");
		}

		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("download.default_directory", downloadfolderPath);
		prefs.put("download.prompt_for_download", false);

		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", prefs);

		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://get.jenkins.io/war-stable/2.516.2/jenkins.war");

		// Checking if the file has been downloaded successfully
		File jenkinsfile = new File(file, "jenkins.war");

		while (!jenkinsfile.exists()) {
			Thread.sleep(5000);
			System.out.println("Waiting for file to be downloaded...");
		}
		if (jenkinsfile.exists()) {
			System.out.println("File has been downloaded successfully");
		}
	}
}
