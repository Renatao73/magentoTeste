#Author: your.email@your.domain.com

@all
Feature: Cadastro de conta
  Eu como usuario quero cadastrar uma conta

  @createaccount
  Scenario: Criar a conta
    Given que eu esteja no site "https://magento2-demo.magebit.com/"
    And clique em Create an Account
    When abrir a tela de cadastro
    And preencher o First name
    And preencher o Last name
    And preencher o email
    And preencher o password
    And preencher o confirm password
    And clicar no botao Create an Account
    Then a conta sera cadastrada
    And valido com a tela da conta aberta

 