import java.util.Scanner;

public class FiapBankAtm {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

       // cadastro de dados e autenticação

        System.out.println("|---------------------------------------|");
        System.out.println("|        Bem-vindo ao FIAP Bank        |");
        System.out.println("|---------------------------------------|");
        System.out.println();

        //  1. Solicitação do Nome Completo 
        System.out.print("Por favor, informe seu nome completo: ");
        String nomeCompleto = scanner.nextLine().trim(); 

        String primeiroNome = nomeCompleto.split(" ")[0];
        System.out.println();
        System.out.println("Olá, " + primeiroNome + "! Seja bem-vindo(a) ao FIAP Bank.");
        System.out.println();

        // 2. Cadastro de Senha Forte
        String regexSenhaForte = "(?=.*[0-9])(?=.*[A-Z])(?=.*[!@#$%^&*()\\-_+=?><]).{8,}$";
        String senhaCadastrada = "";

        System.out.println("|---------------------------------------|");
        System.out.println("          CADASTRO DE SENHA FORTE        ");
        System.out.println("|---------------------------------------|");
        System.out.println("Sua senha deve conter:");
        System.out.println("  • No mínimo 8 caracteres");
        System.out.println("  • Pelo menos um número");
        System.out.println("  • Pelo menos uma letra maiúscula");
        System.out.println("  • Pelo menos um caractere especial: !@#$%^&*()-_+=?><");
        System.out.println();

        boolean senhaValida = false;
        while (!senhaValida) {
            System.out.print("Digite sua nova senha: ");
            String tentativaSenha = scanner.nextLine();

            if (tentativaSenha.matches(regexSenhaForte)) {
                senhaCadastrada = tentativaSenha;
                senhaValida = true;
                System.out.println("✔ Senha cadastrada com sucesso!");
            } else {
                System.out.println("✘ Senha fraca! Verifique os requisitos e tente novamente.");
            }
        }

        System.out.println();

        // 3. Autenticação (Login) 
        System.out.println("|---------------------------------------|");
        System.out.println("               AUTENTICAÇÃO              ");
        System.out.println("|---------------------------------------|");

        int tentativasLogin = 0;
        int limiteMaximoTentativas = 3;
        boolean autenticado = false;

        while (tentativasLogin < limiteMaximoTentativas) {
                System.out.print("Digite sua senha para acessar o terminal: ");
            String senhaDigitada = scanner.nextLine();
            tentativasLogin++;

            
            if (senhaDigitada.equals(senhaCadastrada)) {
                autenticado = true;
                System.out.println("✔ Acesso autorizado! Bem-vindo(a), " + primeiroNome + ".");
                System.out.println();
                break;
            } else {
                int tentativasRestantes = limiteMaximoTentativas - tentativasLogin;
                if (tentativasRestantes > 0) {
                    System.out.println("✘ Senha incorreta! Você ainda tem " + tentativasRestantes + " tentativa(s).");
                }
            }
        }

        if (!autenticado) {
            System.out.println();
            System.out.println("|---------------------------------------|");
            System.out.println("|          ACESSO BLOQUEADO            |");
            System.out.println("|---------------------------------------|");
            System.out.println("| Número máximo de tentativas atingido. |");
            System.out.println("| Por segurança, o terminal foi encerrado.|");
            System.out.println("|---------------------------------------|");
            scanner.close();
            return;
        }

       // menu principal

        double saldo = 0.00; 
        int opcaoMenu = 0;

        do {
            System.out.println("|---------------------------------------|");
            System.out.println("|           FIAP Bank - Menu           |");
            System.out.println("|---------------------------------------|");
            System.out.println("|  [1] Consultar Saldo                 |");
            System.out.println("|  [2] Fazer Depósito                  |");
            System.out.println("|  [3] Fazer Saque                     |");
            System.out.println("|  [4] Sair                            |");
            System.out.println("|---------------------------------------|");
            System.out.print("Escolha uma opção: ");

            // regras das operações
            try {
                opcaoMenu = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                scanner.nextLine();
                System.out.println("✘ Opção inválida! Digite um número de 1 a 4.");
                System.out.println();
                continue;
            }

            System.out.println();

            switch (opcaoMenu) {

                case 1: // Consultar Saldo
                    System.out.println("|---------------------------------------|");
                    System.out.printf("  Saldo atual: R$ %.2f%n", saldo);
                    System.out.println("|---------------------------------------|");
                    break;

                case 2: // Fazer Depósito
                    System.out.println("|---------------------------------------|");
                    System.out.print("  Informe o valor do depósito: R$ ");

                    try {
                        double valorDeposito = scanner.nextDouble();
                        scanner.nextLine();

                        if (valorDeposito <= 0) {
                            System.out.println("✘ Valor inválido! O depósito deve ser maior que R$ 0,00.");
                        } else {
                            saldo += valorDeposito;
                            System.out.printf("✔ Depósito de R$ %.2f realizado com sucesso!%n", valorDeposito);
                            System.out.printf("  Novo saldo: R$ %.2f%n", saldo);
                        }
                    } catch (Exception e) {
                        scanner.nextLine();
                        System.out.println("✘ Valor inválido! Digite um número válido.");
                    }
                    System.out.println("|---------------------------------------|");
                    break;

                case 3: // Fazer Saque
                    System.out.println("|---------------------------------------|");
                    System.out.print("  Informe o valor do saque: R$ ");

                    try {
                        double valorSaque = scanner.nextDouble();
                        scanner.nextLine();

                        if (valorSaque <= 0) {
                            System.out.println("✘ Valor inválido! O saque deve ser maior que R$ 0,00.");
                        } else if (valorSaque > saldo) {
                            System.out.printf("✘ Saldo insuficiente! Seu saldo é de R$ %.2f.%n", saldo);
                        } else {
                            saldo -= valorSaque;
                            System.out.printf("✔ Saque de R$ %.2f realizado com sucesso!%n", valorSaque);
                            System.out.printf("  Novo saldo: R$ %.2f%n", saldo);
                        }
                    } catch (Exception e) {
                        scanner.nextLine();
                        System.out.println("✘ Valor inválido! Digite um número válido.");
                    }
                    System.out.println("|---------------------------------------|");
                    break;

                case 4: // Sair
                    System.out.println("O FIAP Bank agradece sua preferência!");
                    System.out.println("Até logo, " + primeiroNome + "!");
                    break;

                default:
                    System.out.println("✘ Opção inválida! Digite um número de 1 a 4.");
            }

            System.out.println();

        } while (opcaoMenu != 4);

        scanner.close();
    }
}