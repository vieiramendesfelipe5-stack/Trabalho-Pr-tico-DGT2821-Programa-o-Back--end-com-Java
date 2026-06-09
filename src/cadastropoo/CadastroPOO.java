package cadastropoo;

import java.io.IOException;
import java.util.Scanner;
import model.PessoaFisica;
import model.PessoaFisicaRepo;
import model.PessoaJuridica;
import model.PessoaJuridicaRepo;

public class CadastroPOO {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PessoaFisicaRepo repoFisica = new PessoaFisicaRepo();
        PessoaJuridicaRepo repoJuridica = new PessoaJuridicaRepo();
        int opcao;

        do {
            System.out.println("\n=================================");
            System.out.println("1 - Incluir");
            System.out.println("2 - Alterar");
            System.out.println("3 - Excluir");
            System.out.println("4 - Exibir pelo ID");
            System.out.println("5 - Exibir Todos");
            System.out.println("6 - Salvar Dados");
            System.out.println("7 - Recuperar Dados");
            System.out.println("0 - Finalizar Execucao");
            System.out.println("=================================");
            System.out.print("Opcao: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Tipo (F-Fisica / J-Juridica): ");
                    String tipo = scanner.nextLine().toUpperCase();
                    if (tipo.equals("F")) {
                        System.out.print("ID: "); int id = scanner.nextInt(); scanner.nextLine();
                        System.out.print("Nome: "); String nome = scanner.nextLine();
                        System.out.print("CPF: "); String cpf = scanner.nextLine();
                        System.out.print("Idade: "); int idade = scanner.nextInt();
                        repoFisica.inserir(new PessoaFisica(id, nome, cpf, idade));
                    } else if (tipo.equals("J")) {
                        System.out.print("ID: "); int id = scanner.nextInt(); scanner.nextLine();
                        System.out.print("Nome: "); String nome = scanner.nextLine();
                        System.out.print("CNPJ: "); String cnpj = scanner.nextLine();
                        repoJuridica.inserir(new PessoaJuridica(id, nome, cnpj));
                    }
                    break;

                case 2:
                    System.out.print("Tipo (F/J): ");
                    String tipoAlt = scanner.nextLine().toUpperCase();
                    System.out.print("Digite o ID para alterar: ");
                    int idAlt = scanner.nextInt(); scanner.nextLine();
                    if (tipoAlt.equals("F")) {
                        PessoaFisica pf = repoFisica.obter(idAlt);
                        if (pf != null) {
                            System.out.println("Dados atuais:"); pf.exibir();
                            System.out.print("Novo Nome: "); String nome = scanner.nextLine();
                            System.out.print("Novo CPF: "); String cpf = scanner.nextLine();
                            System.out.print("Nova Idade: "); int idade = scanner.nextInt();
                            repoFisica.alterar(new PessoaFisica(idAlt, nome, cpf, idade));
                        } else {
                            System.out.println("Pessoa Fisica nao encontrada.");
                        }
                    } else if (tipoAlt.equals("J")) {
                        PessoaJuridica pj = repoJuridica.obter(idAlt);
                        if (pj != null) {
                            System.out.println("Dados atuais:"); pj.exibir();
                            System.out.print("Novo Nome: "); String nome = scanner.nextLine();
                            System.out.print("Novo CNPJ: "); String cnpj = scanner.nextLine();
                            repoJuridica.alterar(new PessoaJuridica(idAlt, nome, cnpj));
                        } else {
                            System.out.println("Pessoa Juridica nao encontrada.");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Tipo (F/J): ");
                    String tipoExc = scanner.nextLine().toUpperCase();
                    System.out.print("Digite o ID para excluir: ");
                    int idExc = scanner.nextInt();
                    if (tipoExc.equals("F")) repoFisica.excluir(idExc);
                    else if (tipoExc.equals("J")) repoJuridica.excluir(idExc);
                    System.out.println("Remocao concluida (se ID existia).");
                    break;

                case 4:
                    System.out.print("Tipo (F/J): ");
                    String tipoObt = scanner.nextLine().toUpperCase();
                    System.out.print("Digite o ID: ");
                    int idObt = scanner.nextInt();
                    if (tipoObt.equals("F")) {
                        PessoaFisica pf = repoFisica.obter(idObt);
                        if (pf != null) pf.exibir(); else System.out.println("Nao encontrado.");
                    } else if (tipoObt.equals("J")) {
                        PessoaJuridica pj = repoJuridica.obter(idObt);
                        if (pj != null) pj.exibir(); else System.out.println("Nao encontrado.");
                    }
                    break;

                case 5:
                    System.out.print("Tipo (F/J): ");
                    String tipoTodos = scanner.nextLine().toUpperCase();
                    if (tipoTodos.equals("F")) {
                        for (PessoaFisica pf : repoFisica.obterTodos()) {
                            pf.exibir(); System.out.println("--------------------");
                        }
                    } else if (tipoTodos.equals("J")) {
                        for (PessoaJuridica pj : repoJuridica.obterTodos()) {
                            pj.exibir(); System.out.println("--------------------");
                        }
                    }
                    break;

                case 6:
                    System.out.print("Digite o prefixo do arquivo: ");
                    String prefixoSalvar = scanner.nextLine();
                    try {
                        repoFisica.persistir(prefixoSalvar + ".fisica.bin");
                        repoJuridica.persistir(prefixoSalvar + ".juridica.bin");
                        System.out.println("Dados salvos com sucesso!");
                    } catch (IOException e) {
                        System.out.println("Erro ao salvar dados: " + e.getMessage());
                    }
                    break;

                case 7:
                    System.out.print("Digite o prefixo do arquivo: ");
                    String prefixoRec = scanner.nextLine();
                    try {
                        repoFisica.recuperar(prefixoRec + ".fisica.bin");
                        repoJuridica.recuperar(prefixoRec + ".juridica.bin");
                        System.out.println("Dados recuperados com sucesso!");
                    } catch (IOException | ClassNotFoundException e) {
                        System.out.println("Erro ao recuperar dados: " + e.getMessage());
                    }
                    break;

                case 0:
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opcao invalida!");
                    break;
            }
        } while (opcao != 0);
    }
}