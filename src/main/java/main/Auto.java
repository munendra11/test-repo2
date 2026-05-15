package main;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Auto {
	
	public static void run(String username, String password) {
		for(;;) {
			resumeAutoUpdate(username, password);
			try {
	            Thread.sleep(600000);
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
		}
		
	}
	
	public static void resumeAutoUpdate(String username, String password) {
		
        WebDriver driver = new ChromeDriver();
        driver.get("http://naukri.com/nlogin/login");

        driver.manage().window().maximize();

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        WebElement username1 = driver.findElement(By.xpath("//*[@id=\"usernameField\"]"));
        username1.sendKeys(username);

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        WebElement password1 = driver.findElement(By.xpath("//*[@id=\"passwordField\"]"));
        password1.sendKeys(password);
        
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        driver.findElement(By.xpath("//*[@id=\"loginForm\"]/div[2]/div[3]/div/button[1]")).click();
        
        
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        driver.findElement(By.xpath("/html/body/main/div/div/div[3]/div/div[3]/div[2]/a")).click();
        
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/span/div/div/div/div/div[1]/div[1]/div[1]/div/div/div/div[2]/div[1]/div/div[1]/em")).click();
        
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        driver.findElement(By.xpath("//*[@id=\"saveBasicDetailsBtn\"]")).click();
        
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Close browser
        driver.quit();
	}
	
//	public static void main(String[] args) {
//		for(;;) {
//			resumeAutoUpdate();
//			try {
//	            Thread.sleep(600000);
//	        } catch (InterruptedException e) {
//	            e.printStackTrace();
//	        }
//		}
//		
//	}

}
