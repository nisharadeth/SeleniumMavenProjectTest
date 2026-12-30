package com.tests;

import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

									   
									  
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;
														 

public class ScreenShotFullPageForChromeAndEdge {

    public static void main(String[] args) throws IOException, InterruptedException {

        //WebDriver driver = new ChromeDriver();
    	WebDriver driver = new EdgeDriver();
        driver.get("https://amazon.in/");
        driver.manage().window().maximize();

        Thread.sleep(3000);

        Screenshot screenshot = new AShot()
                .shootingStrategy(ShootingStrategies.viewportPasting(100))
                .takeScreenshot(driver);

        //File folder = new File("./Screenshots");
        //folder.mkdirs();

        ImageIO.write(
                screenshot.getImage(),
                "PNG",
                new File("./Screenshots/Edgeamazon.png"));

        System.out.println("Full-page screenshot captured successfully");

        driver.quit();
       

    }
}