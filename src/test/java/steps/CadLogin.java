package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import metodos.Browser;
import metodos.Metodos;
import pages.DadosCadPage;
import pages.HomePage;

public class CadLogin {
	
	Metodos metodos = new Metodos ();
	Browser browser = new Browser ();
	HomePage hPage = new HomePage ();
	DadosCadPage dCPage = new DadosCadPage ();
	
	@Given("que eu esteja no site {string}")
	public void que_eu_esteja_no_site(String site) {
		browser.abrirNavegador(site);
	    
	}

	@Given("clique em Create an Account")
	public void clique_em_create_an_account() {
	  hPage.criarConta(); 
	}

	@When("abrir a tela de cadastro")
	public void abrir_a_tela_de_cadastro() {
	    
	}

	@When("preencher o First name")
	public void preencher_o_first_name() {
		
	    dCPage.cadFirstName("Joao");
	}

	@When("preencher o Last name")
	public void preencher_o_last_name() {
		
	    dCPage.cadLastName("Vicente");
	}

	@When("preencher o email")
	public void preencher_o_email() {
	    
		dCPage.cadEmail("joao22_tre@mtc.eng.br");
	}

	@When("preencher o password")
	public void preencher_o_password() {
	   
		dCPage.cadPassword("@Teste1234");
	}

	@When("preencher o confirm password")
	public void preencher_o_confirm_password() {
	    
		dCPage.cadConfirmPassword("@Teste1234");
	}

	@When("clicar no botao Create an Account")
	public void clicar_no_botao_create_an_account() {
	    
		dCPage.botaoCreateAccount();
	}
	

	@Then("a conta sera cadastrada")
	public void a_conta_sera_cadastrada() {
	    
	}

	@Then("valido com a tela da conta aberta")
	public void valido_com_a_tela_da_conta_aberta() throws InterruptedException {
		
		Thread.sleep(3000);
		 metodos.screenShot("TelaContaAberta");
	}

}
