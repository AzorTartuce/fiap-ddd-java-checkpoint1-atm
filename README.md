# FIAP Bank ATM

Este projeto é um simulador simples de terminal de autoatendimento bancário (ATM) desenvolvido em Java.

## Funcionalidades
- Cadastro de usuário com nome completo
- Cadastro de senha forte (mínimo 8 caracteres, 1 número, 1 letra maiúscula, 1 caractere especial)
- Autenticação com limite de tentativas
- Consulta de saldo
- Depósito
- Saque
- Menu interativo

## Como executar
1. Certifique-se de ter o Java instalado (Java 8 ou superior).
2. Compile o arquivo:
   ```bash
   javac FiapBankAtm.java
   ```
3. Execute o programa:
   ```bash
   java FiapBankAtm
   ```

## Observações
- O saldo não é persistido após o encerramento do programa.
- O projeto não utiliza banco de dados, apenas variáveis em memória.
- O código é compatível com versões recentes do Java.

## Estrutura
- `FiapBankAtm.java`: Código-fonte principal do simulador ATM.
