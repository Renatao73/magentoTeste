#Author: your.email@your.domain.com

@all
Feature: Efetuando o login da conta
  Eu como usuario quero efetuar o login para acessar minha conta
  
  
@login
  Scenario: Efetuando login 
  Given que eu entre no site "https://magento2-demo.magebit.com/"
  And clicar em Sign In
  And preencher os campos email e password
  And clicar no botao Sign In
  When o login for efetuado
  Then sera validado que foi efetuado o login
  
  