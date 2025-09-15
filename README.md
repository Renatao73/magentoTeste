# Testes Automatizados – Magento Teste

Este repositório contém a automação de testes utilizando **Java + Maven**, com **Selenium WebDriver** e **Cucumber (BDD)**.

---

## Requisitos

Antes de executar os testes, certifique-se de ter instalado:

- [Java JDK 8+](https://www.oracle.com/java/technologies/javase-downloads.html)
- [Maven 3.6+](https://maven.apache.org/download.cgi)
- [Git](https://git-scm.com/)
- Navegador (Chrome ou Firefox)
- WebDriver compatível (ex: [ChromeDriver](https://chromedriver.chromium.org/downloads)) configurado no **PATH** do sistema

---

## Clonar o Projeto

```bash
git clone <url-do-repositorio>
cd magentoTeste
```

---

## Como Executar os Testes

### 1. Compilar o projeto
```bash
mvn clean install
```

### 2. Executar todos os testes
```bash
mvn test
```

### 3. Executar testes com relatório do Cucumber
```bash
mvn test -Dcucumber.options="--plugin html:target/cucumber-report.html"
```

O relatório será gerado em:  
`target/cucumber-report.html`

---

## Estrutura do Projeto

- **src/test/resources/features/** → arquivos `.feature` com os cenários em **Gherkin**
- **src/test/java/steps/** → implementação dos passos dos cenários
- **src/test/java/runners/** → classes runner para execução com JUnit
- **target/** → saída dos relatórios e resultados da execução

---

## Exemplos de Cenários Automatizados

### Cenário 1 – Login válido
```
Dado que o usuário está na página de login
Quando ele informa usuário e senha válidos
Então deve ser redirecionado para a página inicial
```

### Cenário 2 – Login inválido
```
Dado que o usuário está na página de login
Quando ele informa credenciais inválidas
Então deve visualizar uma mensagem de erro
```

### Cenário 3 – Pesquisa de produto
```
Dado que o usuário está na página inicial
Quando ele pesquisa por "camisa"
Então deve visualizar resultados relacionados
```

---

## Relatórios e Evidências

- Relatórios HTML do Cucumber → `target/cucumber-report.html`
- Screenshots de falhas (gerados com **Ashot**) → `target/screenshots/`

---

## Tecnologias Utilizadas

- [Java](https://www.oracle.com/java/)
- [Maven](https://maven.apache.org/)
- [Selenium WebDriver](https://www.selenium.dev/)
- [Cucumber](https://cucumber.io/)
- [Ashot](https://github.com/yandex-qatools/ashot)

---
