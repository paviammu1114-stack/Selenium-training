package org.utility;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;

public class Baseclass {
	public static WebDriver driver;

	public static void launchBrowser() {
		System.setProperty("webdriver.chrome.driver", 
		"C:\\Users\\admin\\eclipse-workspace\\new\\Arunaproject\\driver\\chromedriver.exe");
        //WebDriverManager.chromedriver().setup(); 
        driver = new ChromeDriver();              
    }
	public static void WindowMaximize() {
		driver.manage().window().maximize();
		}

	// Open given URL
	public static void launchUrl(String url) {
		driver.get(url); // Go to website
	}

	// to get title
	public static String pagetitle() {
		 String title = driver.getTitle();
		 return title;

	}
	// to get page url
	public static String pageurl() {
		String url = driver.getCurrentUrl();
		return url;


	}
	// Close all browser windows
	public static void closeEntireBrowser() {
		driver.quit(); // Close browser completely
	}

	// Type text into input field
	public static void passText(String txt, WebElement ele) {
		ele.sendKeys(txt); // Enter text in element
	}

	// Click on any element
	public static void clickBtn(WebElement ele) {
		ele.click(); // Click element
	}

	// Take screenshot and save with given name
	public static void screenShot(String imgName) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver; // Cast driver for screenshot
		File image = ts.getScreenshotAs(OutputType.FILE); // Take screenshot
		File f = new File("location" + imgName + ".png"); // File path
		FileUtils.copyFile(image, f); // Save file
	}

	// Declare Actions variable for mouse operations
	public static Actions ar;

	// Move mouse over element
	public static void moveTheCursor(WebElement targetWebElement) {
		Actions a = new Actions(driver); // Create Actions object
		a.moveToElement(targetWebElement).perform(); // Hover over element
	}

	// Drag one element and drop on another
	public static void dragDrop(WebElement dragWebElement, WebElement dropElement) {
		Actions a = new Actions(driver); // Create Actions object
		a.dragAndDrop(dragWebElement, dropElement).perform(); // Perform drag and drop
	}

	// Declare JavascriptExecutor variable
	public static JavascriptExecutor js;

	// Scroll page so element is at top
	public static void scrollThePage(WebElement tarWebEle) {
		js = (JavascriptExecutor) driver; // Cast driver to JS executor
		js.executeScript("arguments[0].scrollIntoView(true)", tarWebEle); // Scroll element to top
	}

	// Scroll page so element is at bottom
	public static void scroll(WebElement element) {
		js = (JavascriptExecutor) driver; // Cast driver to JS executor
		js.executeScript("arguments[0].scrollIntoView(false)", element); // Scroll element to bottom
	}

	// Read Excel cell data
	public static void excelRead(String sheetName, int rowNum, int cellNum) throws IOException {
		File f = new File("C:\\\\Users\\\\admin\\\\eclipse-workspace\\\\mavenproject\\\\Excel\\\\file1.xlsx"); // Excel
																												// file
																												// path
		FileInputStream fis = new FileInputStream(f); // Open file input stream
		Workbook wb = new XSSFWorkbook(fis); // Open workbook
		Sheet mySheet = wb.getSheet(sheetName); // Get sheet
		Row r = mySheet.getRow(rowNum); // Get row
		Cell c = r.getCell(cellNum); // Get cell
		int cellType = c.getCellType(); // Get type of cell
		String value = ""; // Initialize value
		if (cellType == 1) { // If string
			value = c.getStringCellValue(); // Read string
		} else if (DateUtil.isCellDateFormatted(c)) { // If date
			Date dd = c.getDateCellValue(); // Read date
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy"); // Format date
			value = sdf.format(dd); // Convert to string
		} else { // If numeric
			double d = c.getNumericCellValue(); // Read number
			value = String.valueOf(d); // Convert to string
		}
	}

	// Create new Excel file and write data
	public static void createNewExcelFile(int rowNum, int cellNum, String writeData) throws IOException {
		File f = new File("C:\\\\Users\\\\admin\\\\eclipse-workspace\\\\mavenproject\\\\Excel\\\\file1.xlsx"); // File
																												// path
		Workbook w = new XSSFWorkbook(); // Create workbook
		Sheet newSheet = w.createSheet("Datas"); // Create sheet
		Row newRow = newSheet.createRow(rowNum); // Create row
		Cell newCell = newRow.createCell(cellNum); // Create cell
		newCell.setCellValue(writeData); // Write data
		FileOutputStream fos = new FileOutputStream(f); // Output stream
		w.write(fos); // Save file
	}

	// Add a new cell to existing Excel row
	public static void createCell(int getRow, int creCell, String newData) throws IOException {
		File f = new File("C:\\\\Users\\\\admin\\\\eclipse-workspace\\\\mavenproject\\\\Excel\\\\file1.xlsx"); // File
																												// path
		FileInputStream fis = new FileInputStream(f); // Open file
		Workbook wb = new XSSFWorkbook(fis); // Open workbook
		Sheet wbSheet = wb.getSheet("Datas"); // Get sheet
		Row r = wbSheet.getRow(getRow); // Get row
		Cell c = r.createCell(creCell); // Create cell
		c.setCellValue(newData); // Write data
		FileOutputStream fos = new FileOutputStream(f); // Open output stream
		wb.write(fos); // Save file
	}

	// Add a new row and cell with data
	public static void createRow(int creRow, int creCell, String newData) throws IOException {
		File f = new File("C:\\\\Users\\\\admin\\\\eclipse-workspace\\\\mavenproject\\\\Excel\\\\file1.xlsx"); // File
																												// path
		FileInputStream fis = new FileInputStream(f); // Open file
		Workbook wb = new XSSFWorkbook(fis); // Open workbook
		Sheet a = wb.getSheet("Datas"); // Get sheet
		Row r = a.createRow(creRow); // Create row
		Cell c = r.createCell(creCell); // Create cell
		c.setCellValue(newData); // Write data
		FileOutputStream fos = new FileOutputStream(f); // Open output stream
		wb.write(fos); // Save file
	}

	// Update specific Excel cell if matches existing data
	public static void updateDataToParticularCell(int getTheRow, int getTheCell, String existingData,
			String writeNewData) throws IOException {
		File f = new File("C:\\\\Users\\\\admin\\\\eclipse-workspace\\\\mavenproject\\\\Excel\\\\file1.xlsx"); // File
																												// path
		FileInputStream fis = new FileInputStream(f); // Open file
		Workbook wb = new XSSFWorkbook(fis); // Open workbook
		Sheet wbSheet = wb.getSheet("Datas"); // Get sheet
		Row r = wbSheet.getRow(getTheRow); // Get row
		Cell c = r.getCell(getTheCell); // Get cell
		String str = c.getStringCellValue(); // Read cell value
		if (str.equals(existingData)) { // If matches existing data
			c.setCellValue(writeNewData); // Update cell
		}
		FileOutputStream fos = new FileOutputStream(f); // Open output stream
		wb.write(fos); // Save file
	}
}


