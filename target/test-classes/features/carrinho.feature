#Author: your.email@your.domain.com

@all
Feature: Preencher o carrinho
  Eu como usuario quero inserir um produto para ver ele no carrinho  

@carrinho
  Scenario: Inserindo produto no carrinho
  Given que eu entre no site "https://magento2-demo.magebit.com/"
  And clicar em Sign In
  And preencher os campos email e password
  And clicar no botao Sign In
  When eu clicar em um item na tela
  And escolher um item
  And escolher o tamanho
  And selecionar a cor
  And clicar em Add to Cart
  And clicar no carrinho
  Then posso validar que o item esta no carrinho
  And clicar em Proceed to Checkout
  And preencher os campos
  And clicar em Next
  And Valido a tela de pagamento  
 