package pages;

import org.openqa.selenium.By;

import metodos.Metodos;

public class ProdutosPage {
	
	Metodos metodos = new Metodos();
	
	private By tipoProduto = By.xpath("//*[@id=\"maincontent\"]/div[3]/div/div[2]/div[1]/div/a[1]/span/span[2]");
	private By escolherProduto = By.xpath("//*[@id=\"product-item-info_771\"]/a/span/span/img");
	private By escolherTamanho = By.xpath("//*[@id=\"option-label-size-157-item-181\"]");
	private By escolherCor = By.xpath("//*[@id=\"option-label-color-93-item-53\"]");
	private By adicionarCarrinho = By.id("product-addtocart-button"); 
	private By verCarrinho = By.xpath("/html/body/div[2]/header/div[2]/div[1]/a/span[2]");
	private By irParaCheckout = By.id("top-cart-btn-checkout");
	private By streetAddreess = By.name("street[0]");
	private By stateProvince = By.name("region_id");
	private By city = By.name("city");
	private By zipPostalCode = By.name("postcode");
	private By phoneNumber = By.name("telephone");
	private By shippingMethods = By.xpath("//*[@id=\"checkout-shipping-method-load\"]/table/tbody/tr[2]/td[1]/input");
	private By next = By.xpath("//*[@id=\"shipping-method-buttons-container\"]/div/button");
	
	
	public void escolherTipoProduto () {
		
		metodos.clicar(tipoProduto);
	}

	public void produto () {
		
		metodos.clicar(escolherProduto);
	}
	
	public void tamanho () {
		
		metodos.esperar();
		metodos.clicar(escolherTamanho);
	}
	
	public void cor () {
		
		metodos.clicar(escolherCor);
	}
	
	public void adicionar () {
		
		metodos.esperar();
		metodos.clicar(adicionarCarrinho);
	}
	
	public void itemCarrinho () {
		
		metodos.esperar();
		metodos.clicar(verCarrinho);
	}
	
	public void irCheckout () {
		
		metodos.clicar(irParaCheckout);
	}
	
	public void preencherCampos (String endereço, String state, String escolherCity, String zipCode, String escolherPhoneNumber) {
		
		metodos.escrever(streetAddreess,endereço);
		metodos.escrever(stateProvince, state);
		metodos.escrever(city, escolherCity);
		metodos.escrever(zipPostalCode, zipCode);
		metodos.escrever(phoneNumber, escolherPhoneNumber);
		metodos.clicar(shippingMethods);
		metodos.clicar(next);
	}
	
	
	
}
