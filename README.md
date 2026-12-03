Sistema de Gerenciamento Bancário em Java

Aplicação de console desenvolvida em Java para simular operações bancárias básicas, aplicando os conceitos fundamentais do paradigma de Programação Orientada a Objetos (POO).

Sobre o Projeto

Este projeto foi desenvolvido como atividade prática da disciplina de Linguagem Orientada a Objetos (Curso de Engenharia de Software). O sistema permite ao usuário cadastrar uma conta bancária simples e realizar movimentações financeiras através de um menu interativo no terminal.

Funcionalidades

Cadastro de Conta: Registro de titular com Nome, Sobrenome e CPF (saldo inicial definido automaticamente como R$ 0,00).

Consulta de Saldo: Exibição do saldo atual disponível na conta.

Depósito: Adição de valores ao saldo da conta.

Saque: Retirada de valores com validação automática de saldo disponível.

Menu Interativo: Navegação contínua via terminal até que o usuário opte por encerrar a aplicação.

Conceitos de POO e Java Aplicados

Classes e Objetos: Estruturação modular dividida entre a classe principal de controle (GerenciaBanco) e a classe de domínio (ContaBancaria).

Encapsulamento: Uso do modificador de acesso private nos atributos da conta (nome, sobrenome, cpf, saldo), garantindo que o saldo seja manipulado apenas pelos métodos apropriados.

Construtores: Inicialização dos dados do cliente no momento da instanciação do objeto ContaBancaria.

Estruturas de Controle: Uso de laço de repetição do-while para manter o menu ativo e estrutura condicional switch-case para roteamento das operações.

Entrada de Dados: Utilização da classe java.util.Scanner para captura de dados via console.

Estrutura de Arquivos

GerenciaBanco/
├── GerenciaBanco.java   # Código-fonte principal contendo as classes GerenciaBanco e ContaBancaria
└── README.md            # Documentação do projeto


Como Executar o Projeto

Pré-requisitos

Java Development Kit (JDK) 11 ou superior instalado.

Visual Studio Code (com o pacote Extension Pack for Java) ou outra IDE de sua preferência (NetBeans, IntelliJ, Eclipse).

Passo a Passo no VS Code

Clone ou baixe este repositório para a sua máquina.

Abra a pasta do projeto no VS Code (File > Open Folder).

Abra o arquivo GerenciaBanco.java.

Clique no botão Run acima do método main (ou pressione F5).

Utilize o terminal integrado para inserir seus dados e navegar pelas opções do menu.

Executando via Terminal (Linha de Comando)

Caso prefira compilar e executar diretamente pelo terminal:

# Compilar o arquivo Java
javac GerenciaBanco.java

# Executar a aplicação
java GerenciaBanco


Exemplo de Uso

Digite seu nome: 
Pedro
Digite seu sobrenome: 
Henrique
Digite seu CPF: 
40028922

=== Menu ===
1. Consultar saldo
2. Realizar deposito
3. Realizar saque
4. Encerrar
Escolha uma opcao:
1
Ola, Pedro. Seu saldo: R$ 0.0

=== Menu ===
1. Consultar saldo
2. Realizar deposito
3. Realizar saque
4. Encerrar
Escolha uma opcao:
2
Digite o valor a ser depositado: 
50
Deposito de R$ 50.0 realizado com sucesso
Seu saldo atual: R$ 50.0

=== Menu ===
1. Consultar saldo
2. Realizar deposito
3. Realizar saque
4. Encerrar
Escolha uma opcao:
4
Obrigado, tchau!!
