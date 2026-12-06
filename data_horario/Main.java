import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Lembrete lembrete = null;
        Compromisso compromisso = null;

        int opcao;
        do {
            System.out.println("\n=== AGENDA ===");
            System.out.println("1 - Criar/ajustar Lembrete");
            System.out.println("2 - Imprimir Lembrete");
            System.out.println("3 - Criar/ajustar Compromisso");
            System.out.println("4 - Imprimir Compromisso");
            System.out.println("5 - Ajustar Data do Lembrete");
            System.out.println("6 - Ajustar Data do Compromisso");
            System.out.println("7 - Ajustar Horário do Compromisso");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = lerInteiro(sc);

            try {
                switch (opcao) {
                    case 1: {
                        System.out.print("Descrição do lembrete: ");
                        String desc = sc.nextLine();
                        Data data = lerData(sc);

                        if (lembrete == null) {
                            lembrete = new Lembrete(desc, data);
                        } else {
                            lembrete.ajustarLembrete(desc, data);
                        }
                        System.out.println("Lembrete salvo com sucesso!");
                        break;
                    }
                    case 2: {
                        if (lembrete == null) {
                            System.out.println("Nenhum lembrete cadastrado ainda.");
                        } else {
                            System.out.println("Lembrete: " + lembrete.imprimirLembrete());
                        }
                        break;
                    }
                    case 3: {
                        System.out.print("Descrição do compromisso: ");
                        String desc = sc.nextLine();
                        Data data = lerData(sc);
                        Horario hora = lerHorario(sc);

                        if (compromisso == null) {
                            compromisso = new Compromisso(desc, data, hora);
                        } else {
                            compromisso.ajustarCompromisso(desc, data, hora);
                        }
                        System.out.println("Compromisso salvo com sucesso!");
                        break;
                    }
                    case 4: {
                        if (compromisso == null) {
                            System.out.println("Nenhum compromisso cadastrado ainda.");
                        } else {
                            System.out.println("Compromisso: " + compromisso.imprimirCompromisso());
                        }
                        break;
                    }
                    case 5: {
                        if (lembrete == null) {
                            System.out.println("Crie um lembrete primeiro (opção 1).");
                        } else {
                            Data novaData = lerData(sc);
                            lembrete.ajustarLembrete(lembrete.descricao, novaData);
                            System.out.println("Data do lembrete atualizada!");
                        }
                        break;
                    }
                    case 6: {
                        if (compromisso == null) {
                            System.out.println("Crie um compromisso primeiro (opção 3).");
                        } else {
                            Data novaData = lerData(sc);
                            novaData.ajustarData(
                                lerInteiroComMensagem(sc, "Confirme o dia: "),
                                lerInteiroComMensagem(sc, "Confirme o mês: "),
                                lerInteiroComMensagem(sc, "Confirme o ano: ")
                            );
                            System.out.println("Data validada: " + novaData);
                        }
                        break;
                    }
                    case 7: {
                        if (compromisso == null) {
                            System.out.println("Crie um compromisso primeiro (opção 3).");
                        } else {
                            Horario novoHorario = lerHorario(sc);
                            System.out.println("Novo horário criado: " + novoHorario);
                        }
                        break;
                    }
                    case 0:
                        System.out.println("Encerrando programa...");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Erro de validação: " + e.getMessage());
            }

        } while (opcao != 0);

        sc.close();
    }

    private static Data lerData(Scanner sc) {
        int dia = lerInteiroComMensagem(sc, "Dia (1-31): ");
        int mes = lerInteiroComMensagem(sc, "Mês (1-12): ");
        int ano = lerInteiroComMensagem(sc, "Ano (ex: 2026): ");
        return new Data(dia, mes, ano);
    }

    private static Horario lerHorario(Scanner sc) {
        int hora = lerInteiroComMensagem(sc, "Hora (0-23): ");
        int min = lerInteiroComMensagem(sc, "Minuto (0-59): ");
        return new Horario(hora, min);
    }

    private static int lerInteiroComMensagem(Scanner sc, String mensagem) {
        System.out.print(mensagem);
        return lerInteiro(sc);
    }

    private static int lerInteiro(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Digite um número inteiro válido: ");
            sc.next();
        }
        int valor = sc.nextInt();
        sc.nextLine();
        return valor;
    }
}