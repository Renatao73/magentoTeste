package pages;

import org.openqa.selenium.By;

import metodos.Metodos;

public class DadosCadPage {
	
	Metodos metodos = new Metodos();
	
	private By firstName = By.id("firstname");
	private By lastName = By.id("lastname");
	private By cadEmail = By.id("email_address");
	private By cadPassword = By.id("password");
	private By cadConfirmPassword = By.id("password-confirmation");
	private By botaoCreateAccount = By.xpath("//*[@id=\"form-validate\"]/div/div[1]/button");
	
	public void cadFirstName (String campoFirstName) {
		
		metodos.escrever(firstName, campoFirstName);
	}

	public void cadLastName (String campoLastName) {
		
		metodos.escrever(lastName, campoLastName);
	}
	
	public void cadEmail (String campoEmail) {
		
		metodos.escrever(cadEmail, campoEmail);
	}
	
	public void cadPassword (String campoPassword) {
		
		metodos.escrever(cadPassword, campoPassword);
	}
	
	public void cadConfirmPassword (String campoConfirmPassword) {
		
		metodos.escrever(cadConfirmPassword, campoConfirmPassword);
	}
	
	public void botaoCreateAccount () {
		
		metodos.clicar(botaoCreateAccount);
	}
}
