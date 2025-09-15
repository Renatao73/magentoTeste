package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import metodos.Browser;
import metodos.Metodos;
import pages.HomePage;
import pages.LoginPage;
import pages.ProdutosPage;

public class Carrinho {
	
	Metodos metodos = new Metodos ();
	Browser browser = new Browser ();
	HomePage hPage = new HomePage ();
	LoginPage lPage = new LoginPage ();
	ProdutosPage pPage = new ProdutosPage ();
	
	
	@When("eu clicar em um item na tela")
	public void eu_clicar_em_um_item_na_tela() {
	    pPage.escolherTipoProduto();
	}

	@When("escolher um item")
	public void escolher_um_item() {
	    pPage.produto();
	}

	@When("escolher o tamanho")
	public void escolher_o_tamanho() {
	    pPage.tamanho();
	}

	@When("selecionar a cor")
	public void selecionar_a_cor() {
	    pPage.cor();
	}

	@When("clicar em Add to Cart")
	public void clicar_em_add_to_cart() {
	    pPage.adicionar();
	   
	}

	@When("clicar no carrinho")
	public void clicar_no_carrinho() throws InterruptedException {
		
		 Thread.sleep(3000);
		 pPage.itemCarrinho();
	     
	}

	@Then("posso validar que o item esta no carrinho")
	public void posso_validar_que_o_item_esta_no_carrinho()  {
		
	}
	
	@Then("clicar em Proceed to Checkout")
	public void clicar_em_proceed_to_checkout()  {
	
		
		pPage.irCheckout();
	}

	@Then("preencher os campos")
	public void preencher_os_campos() throws InterruptedException {
		Thread.sleep(3000);
	    pPage.preencherCampos("Rua João Fonseca, 25", "Colorado", "Boulevard", "36975-5236", "6954233968");
	}

	@Then("clicar em Next")
	public void clicar_em_next() {
	    
	}

	@Then("Valido a tela de pagamento")
	public void valido_a_tela_de_pagamento() throws InterruptedException {
		Thread.sleep(3000);
		metodos.screenShot("TelaPaganento");
	}

}
