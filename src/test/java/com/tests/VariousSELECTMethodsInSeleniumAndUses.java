package com.tests;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class VariousSELECTMethodsInSeleniumAndUses {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/select-menu");
		driver.manage().window().maximize();
		Thread.sleep(2000);
//How to use IsMultiple()	(Boolean check, if it's is a Multi Select Drop down or Single Select Drop Down?)	
		
		Select singleselect= new Select (driver.findElement(By.id("oldSelectMenu")));
		Thread.sleep(2000);
		Select multiselect= new Select(driver.findElement(By.id("cars")));
		Thread.sleep(2000);
		
		System.out.println("Is it a MultiSelect DropDown:  "+ multiselect.isMultiple());
		System.out.println("Is the Dropdown selected (singleselect) is Multi Dropdown: " + singleselect.isMultiple());
//How to use getOptions()		
		List <WebElement> storeinmulti=multiselect.getOptions();
		int length = storeinmulti.size();
		System.out.println("The size of above listed webelement:" +storeinmulti.size());
		
		for (int i=0; i<=length-1 ; i++)
		{
			System.out.println("The WebElements in the List of MultiSelect Dropdown : "
		+ storeinmulti.get(i).getText());
		}

//How to use getAllSelectedOptions		
		Thread.sleep(2000);
		multiselect.selectByIndex(0);
		Thread.sleep(2000);
		multiselect.selectByVisibleText("Saab");
		Thread.sleep(2000);
		multiselect.selectByValue("opel");
		Thread.sleep(2000);
		List <WebElement> WhatallSelectedUsingMultiDropdownMethod=multiselect.getAllSelectedOptions();
		int length1=WhatallSelectedUsingMultiDropdownMethod.size();
		System.out.println("WhatallSelectedUsingMultiDropdown: "+length1);
		
		for (int i=0;i<=length1-1 ;i++)
		{
			System.out.println("The elements Selected using Selenium Select methods from MULTI Dropdown are :" 
		+ WhatallSelectedUsingMultiDropdownMethod.get(i).getText());
		}
		
//How to use the getFirstSelectedOption()
		
		System.out.println("The first selected element in MultiSELECT Dropdown is printing and is ::"
		+multiselect.getFirstSelectedOption().getText());
	}

}
