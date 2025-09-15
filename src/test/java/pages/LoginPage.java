package pages;

import org.openqa.selenium.By;

import metodos.Metodos;

public class LoginPage {
	
	Metodos metodos = new Metodos();
	
	private By loginEmail = By.id("email");
	private By loginPassword = By.id("pass");
	private By botaoSignIn = By.id("send2");
	
	public void login (String campoLoginEmail, String campoLoginPassword) {
		
		metodos.escrever(loginEmail, campoLoginEmail);
		metodos.escrever(loginPassword, campoLoginPassword);
	}
	
	public void botaoSign () {
		metodos.clicar(botaoSignIn);
	}
}
