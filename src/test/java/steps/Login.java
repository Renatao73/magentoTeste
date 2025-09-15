package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import metodos.Browser;
import metodos.Metodos;
import pages.HomePage;
import pages.LoginPage;
import pages.ProdutosPage;

public class Login {
	
	Metodos metodos = new Metodos ();
	Browser browser = new Browser ();
	HomePage hPage = new HomePage ();
	LoginPage lPage = new LoginPage ();
	ProdutosPage pPage = new ProdutosPage ();
	 
	@Given("que eu entre no site {string}")
	public void que_eu_entre_no_site(String site) {
		browser.abrirNavegador(site);
	}

	@Given("clicar em Sign In")
	public void clicar_em_sign_in() {
	   hPage.acessarConta();
	}

	@Given("preencher os campos email e password")
	public void preencher_os_campos_email_e_password() {
	    lPage.login("joao22_tre@mtc.eng.br", "@Teste1234");
	}

	@Given("clicar no botao Sign In")
	public void clicar_no_botao_sign_in() {
	    lPage.botaoSign();
	}

	@When("o login for efetuado")
	public void o_login_for_efetuado() {
	    
	}

	@Then("sera validado que foi efetuado o login")
	public void sera_validado_que_foi_efetuado_o_login() {
	    
	}
	
	
}
