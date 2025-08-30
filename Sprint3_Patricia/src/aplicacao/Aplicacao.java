package aplicacao;

import colaborador.Colaborador;
import listaEvolucao.ListaEvolucao;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Aplicacao {
    private static ListaEvolucao lista = new ListaEvolucao();
    private static Scanner teclado = new Scanner(System.in);

    public static void geraLista() {
        try (BufferedReader ler = new BufferedReader(new FileReader("Colaboradores.txt"))) {
            String linha;
            while ((linha = ler.readLine()) != null) {
                String[] dados = linha.split(";");
                int id = Integer.parseInt(dados[0].trim());
                String nome = dados[1].trim();
                String setor = dados[2].trim();
                String buddy = dados[3].trim();
                double nota = Double.parseDouble(dados[4].trim());

                Colaborador novoColaborador = new Colaborador(id, nome, setor, buddy, nota);
                lista.inserir(novoColaborador);
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }

    public static void exibirMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("0 - Encerrar o programa");
        System.out.println("1 - Obter colaboradores com piores notas");
        System.out.println("2 - Atualizar nota de um colaborador");
        System.out.println("3 - Inserir novo colaborador");
        System.out.println("------------");
    }

    public static void main(String[] args) {
        geraLista();
        int opcao;

        do {
            exibirMenu();
            System.out.println("Escolha uma opcao: ");
            opcao = teclado.nextInt();

            switch (opcao) {
                case 0:
                    System.out.println("Encerrar o programa ---- Lista de colaboradores");
                    lista.mostrarTodos();
                    break;
                case 1:
                    System.out.println("Quantos colaboradores você quer ver? ");
                    int quantidade = teclado.nextInt();
                    teclado.nextLine();
                    lista.mostrarPiores(quantidade);
                    break;
                case 2:
                    System.out.println("Digite o ID do colaborador para atualizar a nota: ");
                    int idAtualizar = teclado.nextInt();
                    Colaborador colaboradorAtualizar = lista.removerPorId(idAtualizar);

                    if (colaboradorAtualizar != null) {
                        System.out.println("Digite a nova nota: ");
                        double novaNota = teclado.nextDouble();
                        teclado.nextLine();
                        colaboradorAtualizar.setNota(novaNota);
                        lista.inserir(colaboradorAtualizar);
                        System.out.println("Colaborador atualizado com sucesso!");
                    } else {
                        System.out.println("Colaborador nao encontrado!");
                    }
                    break;
                case 3:
                    System.out.println("Digite o ID: ");
                    int novoId = teclado.nextInt();
                    teclado.nextLine();
                    System.out.println("Digite o Nome: ");
                    String novoNome = teclado.nextLine();
                    System.out.println("Digite o Setor: ");
                    String novoSetor = teclado.nextLine();
                    System.out.println("Digite o Buddy: ");
                    String novoBuddy = teclado.nextLine();

                    Colaborador novoColaborador = new Colaborador(novoId, novoNome, novoSetor, novoBuddy, -1);
                    lista.inserir(novoColaborador);
                    System.out.println("Colaborador inserido com sucesso!");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }
        } while (opcao != 0);
        teclado.close();
    }
}

































