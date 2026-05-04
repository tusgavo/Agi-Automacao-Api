# 🐶 Dog API - Testes Automatizados

## 📌 Objetivo

Automatizar testes para validar os endpoints da Dog API, garantindo integridade, disponibilidade e comportamento esperado da API.

## 🚀 Tecnologias utilizadas

* Java 17
* Rest Assured
* JUnit 5
* Gradle (com Wrapper)

## ⚙️ Como executar o projeto

### Pré-requisitos

* Java 17 instalado

### Executar os testes

```bash
gradlew.bat test
```

## 📊 Relatório de Testes

Após a execução, o relatório pode ser acessado em:

```
build/reports/tests/test/index.html
```

## ✅ Cenários testados

### 🔹 GET /breeds/list/all

* Retorno com sucesso
* Estrutura válida

### 🔹 GET /breed/{breed}/images

* Retorno com raça válida
* Validação de erro para raça inválida

### 🔹 GET /breeds/image/random

* Retorno de imagem aleatória válida

## 🔍 Boas práticas aplicadas

* Uso de BaseTest para configuração comum
* Separação de responsabilidades (base / testes)
* Validações de status e conteúdo
* Projeto executável via Gradle Wrapper (sem necessidade de instalação externa)


## 📊 Relatório de Testes

Após a execução dos testes, o relatório pode ser acessado em:

build/reports/tests/test/index.html