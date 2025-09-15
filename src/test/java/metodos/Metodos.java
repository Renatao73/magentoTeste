package metodos;

import java.io.File;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Metodos extends Browser{
	
	public void clicar(By elemento) {

		try {
			
			driver.findElement(elemento).click();

		} catch (Exception e) {
			System.err.println("----------- erro ao clicar ----------" + e.getMessage());
		}

	}
	
		
	public void enter(By elemento) {

		try {
			
			driver.findElement(elemento).submit();

		} catch (Exception e) {
			System.err.println("----------- erro ao pressionar enter ----------" + e.getMessage());
		}

	}

	public void escrever(By elemento, String texto) {

		try {

			driver.findElement(elemento).sendKeys(texto);

		} catch (Exception e) {

			System.err.println("----------- erro ao preencher ----------" + e.getMessage());

		}
	}
	
	public void esperar() {

		try {
			
			driver.manage().timeouts().implicitlyWait(25,TimeUnit.SECONDS);

		} catch (Exception e) {
			System.err.println("----------- erro ao esperar por elemento ----------" + e.getMessage());
		}

	}
	
	
	public void screenShot(String nome) {
		try {
			//Thread.sleep(3000);
			TakesScreenshot scrShot = ((TakesScreenshot) driver);
			File scrFile = scrShot.getScreenshotAs(OutputType.FILE);
			File destFile = new File("./Relatorios Screen/" + nome + ".png");
			FileUtils.copyFile(scrFile, destFile);
			
		} catch (Exception e) {
			System.out.println("----- erro no screenShot -----" + " " + e.getMessage());
			
		
		}

	}

	public void clicarPorTexto(String texto, String tag) {
	
		try {
			//Thread.sleep(3000);
			driver.findElement(By.xpath("//" + tag + "[text()=\"" + texto + "\"]")).click();

		} catch (Exception e) {

			System.err.println("-----------erro ao clicarPorTexto -------" + e.getMessage());
		}
		
	}
	


}
