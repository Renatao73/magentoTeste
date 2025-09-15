package pages;

import org.openqa.selenium.By;

import metodos.Metodos;

public class HomePage {
	
	Metodos metodos = new Metodos();
	//private By createAccount = By.xpath("//*[@id=\"idCNC4D9TB\"]");
	private By signIn = By.xpath("/html/body/div[2]/header/div[1]/div/ul/li[2]/a");
	
	public void criarConta () {
		
		metodos.clicarPorTexto("Create an Account", "a");
	}
	
	public void acessarConta () {
		
		metodos.clicar(signIn);
	}
	
}
