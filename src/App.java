import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class App {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n-----------------------------------------");
            System.out.println("       SISTEMA DE LEILÕES      ");
            System.out.println("-----------------------------------------");
            System.out.println("1. Menu Participantes");
            System.out.println("2. Menu Leilões (Iniciar/Finalizar)");
            System.out.println("3. Menu Itens de Leilão");
            System.out.println("4. Menu Lances");
            System.out.println("0. Sair");
            System.out.println("-----------------------------------------");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida! Digite um número.");
                continue;
            }

            switch (opcao) {
                case 1:
                    menuParticipantes();
                    break;
                case 2:
                    menuLeiloes();
                    break;
                case 3:
                    menuItens();
                    break;
                case 4:
                    menuLances();
                    break;
                case 0:
                    System.out.println("Sistema encerrado");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    private static void menuParticipantes() {
        System.out.println("\n--- GERIR PARTICIPANTES ---");
        System.out.println("1. Cadastro de Participante");
        System.out.println("2. Listar os Participantes");
        System.out.print("Opção: ");
        
        int op = lerInteiro();
        Participante p = new Participante();

        try {
            if (op == 1) {
                System.out.print("ID: ");
                int id = lerInteiro();
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("Login: ");
                String login = scanner.nextLine();
                System.out.print("Senha: ");
                String senha = scanner.nextLine();
                System.out.print("Email: ");
                String email = scanner.nextLine();
                System.out.print("Endereço: ");
                String endereco = scanner.nextLine();
                System.out.print("Telefone: ");
                String telefone = scanner.nextLine();

                Participante novo = new Participante(id, nome, login, senha, email, endereco, telefone);
                novo.registrarParticipante(novo);

            } else if (op == 2) {
                ArrayList<Participante> lista = p.listar();
                if (lista.isEmpty()) System.out.println("Não há cadastrado.");
                
                for (Participante item : lista) {
                    System.out.println("ID: " + item.getIdParticipante() + " | Nome: " + item.getNomeParticipante() + " | Login: " + item.getLoginParticipante());
                }
            }
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void menuLeiloes() {
        System.out.println("\n--- GERENCIAR LEILÕES ---");
        System.out.println("1. Cadastrar - Leilão");
        System.out.println("2. Listar - Leilões");
        System.out.println("3. Iniciar Leilão --> DATA/HORA");
        System.out.println("4. Finalizar Leilão --> DATA/HORA");
        System.out.print("Opção: ");

        int op = lerInteiro();
        Leilao l = new Leilao();

        try {
            switch (op) {
                case 1:
                    System.out.print("ID do Leilão: ");
                    l.setIdLeilao(lerInteiro());
                    // Ao registrar, datas ficam nulas e status "Registrado" automaticamente
                    if (l.registrarLeilao()) {
                        System.out.println("Leilão registrado com sucesso!");
                    }
                    break;

                case 2:
                    ArrayList<Leilao> lista = l.listarLeiloes();
                    if (lista.isEmpty()) System.out.println("Nenhum leilão cadastrado.");
                    for (Leilao item : lista) {
                        System.out.println("ID: " + item.getIdLeilao() + " | Status: " + item.getStatusLeilao() + 
                                           " | Início: " + item.getDataInicioLeilao());
                    }
                    break;

                case 3:
                    System.out.print("ID do Leilão para INICIAR: ");
                    l.setIdLeilao(lerInteiro());
                    System.out.print("Data de Início (AAAA-MM-DD): ");
                    LocalDate dataIni = LocalDate.parse(scanner.nextLine());
                    System.out.print("Hora de Início (HH:MM): ");
                    LocalTime horaIni = LocalTime.parse(scanner.nextLine());
                    
                    if (l.iniciarLeilao(dataIni, horaIni)) {
                        System.out.println("Leilão iniciado (Agendado) com sucesso!");
                    } else {
                        System.out.println("Leilão não encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("ID do Leilão para FINALIZAR: ");
                    l.setIdLeilao(lerInteiro());
                    System.out.print("Data de Fim (AAAA-MM-DD): ");
                    LocalDate dataFim = LocalDate.parse(scanner.nextLine());
                    System.out.print("Hora de Fim (HH:MM): ");
                    LocalTime horaFim = LocalTime.parse(scanner.nextLine());
                    
                    if (l.finalizarLeilao(dataFim, horaFim)) {
                        System.out.println("Leilão finalizado com sucesso!");
                    } else {
                        System.out.println("Leilão não encontrado.");
                    }
                    break;
            }
        } catch (DateTimeParseException e) {
            System.out.println("Erro de formato de data/hora. Use AAAA-MM-DD e HH:MM");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void menuItens() {
        System.out.println("\n--- GERENCIAR ITENS ---");
        System.out.println("1. Cadastrar Item em Leilão");
        System.out.println("2. Listar Itens");
        System.out.println("3. Arrematar Item (Vincular Lance Vencedor)");
        System.out.print("Opção: ");

        int op = lerInteiro();
        ItemLeilao item = new ItemLeilao();

        try {
            if (op == 1) {
                System.out.print("ID do Item: ");
                item.setIdItem(lerInteiro());
                
                System.out.print("Descrição do Item: ");
                item.setDescricaoItem(scanner.nextLine());
                
                System.out.print("Lance Mínimo (Valor): ");
                item.setLanceMinimoItem(Double.parseDouble(scanner.nextLine()));
                
                System.out.print("ID do Leilão pertencente: ");
                int idLeilao = lerInteiro();
                Leilao lAux = new Leilao();
                lAux.setIdLeilao(idLeilao);
                item.setLeilao(lAux);

                item.setItemArrematado(false);

                if (item.registrarItem()) {
                    System.out.println("Item cadastrado com sucesso!");
                }
            } else if (op == 2) {
                ArrayList<ItemLeilao> lista = item.listarItens();
                for (ItemLeilao i : lista) {
                    System.out.println("ID: " + i.getIdItem() + " | Desc: " + i.getDescricaoItem() +
                                       " | Valor Min: " + i.getLanceMinimoItem() +
                                       " | Leilão ID: " + (i.getLeilao() != null ? i.getLeilao().getIdLeilao() : "N/A") +
                                       " | Arrematado: " + i.getItemArrematado());
                }
            } else if (op == 3) {
                System.out.print("ID do Item a ser arrematado: ");
                item.setIdItem(lerInteiro());
                
                System.out.print("ID do Lance Vencedor: ");
                int idLance = lerInteiro();
                Lance lanceVencedor = new Lance();
                lanceVencedor.setIdLance(idLance);
                
                // Atualiza o item
                item.arrematarItem(lanceVencedor);
                System.out.println("Item atualizado como arrematado pelo lance " + idLance);
            }
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void menuLances() {
        System.out.println("\n--- GERENCIAR LANCES ---");
        System.out.println("1. Registrar Lance");
        System.out.println("2. Listar Lances");
        System.out.print("Opção: ");

        int op = lerInteiro();
        Lance lance = new Lance();

        if (op == 1) {
            try {
                System.out.print("ID do Lance: ");
                lance.setIdLance(lerInteiro());
                
                System.out.print("Valor do Lance: ");
                lance.setValorLance(Double.parseDouble(scanner.nextLine()));
                
                System.out.print("ID do Participante: ");
                int idPart = lerInteiro();
                Participante p = new Participante();
                p.setIdParticipante(idPart);
                lance.setParticipante(p);

                System.out.print("ID do Item: ");
                int idItem = lerInteiro();
                ItemLeilao i = new ItemLeilao();
                i.setIdItem(idItem);
                lance.setItemLeilao(i);

                lance.setDataLance(LocalDate.now());
                lance.setHoraLance(LocalTime.now());

                if (lance.registrarLance()) {
                    System.out.println("Lance registrado com sucesso em " + lance.getDataLance() + " " + lance.getHoraLance());
                }
            } catch (Exception e) {
                System.out.println("Erro ao registrar lance: " + e.getMessage());
            }
        } else if (op == 2) {
            ArrayList<Lance> lista = lance.listarLances();
            for (Lance l : lista) {
                System.out.println("ID: " + l.getIdLance() + " | Valor: " + l.getValorLance() + 
                                   " | Item ID: " + (l.getItemLeilao() != null ? l.getItemLeilao().getIdItem() : "N/A") +
                                   " | Participante ID: " + (l.getParticipante() != null ? l.getParticipante().getIdParticipante() : "N/A"));
            }
        }
    }

    private static int lerInteiro() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}