
import java.util.Arrays;
import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int opcao = -1;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Ex01 (Progressão Geométrica)");
            System.out.println("2 - Ex02 (Sequência Decrescente)");
            System.out.println("3 - Ex03 (Vetor Dinâmico)");
            System.out.println("4 - Ex04 (Sequência Crescente + Soma)");
            System.out.println("5 - Ex05 (Matriz Incremental)");
            System.out.println("6 - Ex06 (Operação entre Matrizes)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            // valida entrada numérica
            while (!sc.hasNextInt()) {
                System.out.print("Digite um número válido: ");
                sc.next();
            }

            opcao = sc.nextInt();

            switch (opcao) {

                case 1: {
                    int valor;
                    do {
                        System.out.print("Digite um valor <= 20: ");
                        valor = sc.nextInt();
                    } while (valor > 20);

                    int[] res = progressaoGeometrica(valor);
                    System.out.println(Arrays.toString(res));
                    break;
                }

                case 2: {
                    int valor;
                    do {
                        System.out.print("Digite um valor (1 < valor < 100): ");
                        valor = sc.nextInt();
                    } while (valor <= 1 || valor >= 100);

                    int[] res = sequenciaDecrescente(valor);
                    System.out.println(Arrays.toString(res));
                    break;
                }

                case 3: {
                    int valor;
                    do {
                        System.out.print("Digite um valor (1 < valor <= 1000): ");
                        valor = sc.nextInt();
                    } while (valor <= 1 || valor > 1000);

                    int[] res = vetorDinamico(valor);
                    System.out.println(Arrays.toString(res));
                    break;
                }

                case 4: {
                    int valor;
                    do {
                        System.out.print("Digite um valor (1 < valor < 100): ");
                        valor = sc.nextInt();
                    } while (valor <= 1 || valor >= 100);

                    int[] res = sequenciaCresenteComSoma(valor);
                    System.out.println(Arrays.toString(res));
                    System.out.println("Soma: " + calcularSoma(res));
                    break;
                }

                case 5: {
                    int valor;
                    do {
                        System.out.print("Digite um valor (3 < valor <= 50): ");
                        valor = sc.nextInt();
                    } while (valor <= 3 || valor > 50);

                    int[][] matriz = matrizIncrementais(valor);

                    for (int i = 0; i < valor; i++) {
                        for (int j = 0; j < valor; j++) {
                            System.out.printf("%4d ", matriz[i][j]);
                        }
                        System.out.println();
                    }
                    break;
                }

                case 6: {
                    int valor;
                    do {
                        System.out.print("Digite um valor (3 < valor <= 50): ");
                        valor = sc.nextInt();
                    } while (valor <= 3 || valor > 50);

                    int[][][] matrizes = operacaoEntreMatrizes(valor);

                    String[] nomes = { "Matriz N", "Matriz Z", "Matriz Soma" };

                    for (int k = 0; k < 3; k++) {
                        System.out.println("\n" + nomes[k]);
                        for (int i = 0; i < valor; i++) {
                            for (int j = 0; j < valor; j++) {
                                System.out.printf("%4d ", matrizes[k][i][j]);
                            }
                            System.out.println();
                        }
                    }
                    break;
                }

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

    }

    /**
     * Metodo auxiliar para ler e validar entrada do usuario
     * 
     * @param scanner  Scanner para leitura
     * @param mensagem Mensagem a ser exibida
     * @param min      Valor minimo (exclusivo)
     * @param max      Valor maximo (inclusivo)
     * @return Valor valido lido
     */
    private static int lerValor(Scanner scanner, String mensagem, int min, int max) {
        // TODO: Implementar validacao de entrada
        // Deve repetir a leitura ate que o valor seja valido (min < valor <= max)
        return 0; // Remover esta linha apos implementacao
    }

    /**
     * Metodo auxiliar para exibir matriz formatada
     * 
     * @param matriz Matriz a ser exibida
     */
    private static void exibirMatriz(int[][] matriz) {
        // TODO: Implementar exibicao da matriz
        // Use System.out.printf("%4d ", matriz[i][j]) para formatacao
    }

    /**
     * Exercicio 01: Progressao Geometrica
     * 
     * @param valorInicial Valor inicial (deve ser <= 20)
     * @return Vetor de 10 elementos com progressao geometrica (dobro) ou null se
     *         invalido
     */
    public static int[] progressaoGeometrica(int valorInicial) {
        if (valorInicial > 20)
            return null;

        int[] n = new int[10];
        n[0] = valorInicial;

        for (int i = 1; i < 10; i++) {
            n[i] = n[i - 1] * 2;
        }

        return n;

    }

    /**
     * Exercicio 02: Sequencia Decrescente
     * 
     * @param valorInicial Valor inicial (deve ser > 1)
     * @return Vetor de 10 elementos com sequencia decrescente ou null se invalido
     */
    public static int[] sequenciaDecrescente(int valorInicial) {
        if (valorInicial <= 1 || valorInicial >= 100)
            return null;

        int[] n = new int[10];
        n[0] = valorInicial;

        for (int i = 1; i < 10; i++) {
            n[i] = n[i - 1] - 1;
        }

        return n;
    }

    /**
     * Exercicio 03: Vetor Dinamico
     * 
     * @param tamanho Tamanho do vetor (deve ser <= 1000)
     * @return Vetor com sequencia de 1 ate tamanho ou null se invalido
     */
    public static int[] vetorDinamico(int tamanho) {
        if (tamanho <= 1 || tamanho > 1000)
            return null;

        int[] n = new int[tamanho];

        for (int i = 0; i < tamanho; i++) {
            n[i] = i + 1;
        }

        return n;
    }

    /**
     * Exercicio 04: Sequencia Crescente com Soma
     * 
     * @param valorInicial Valor inicial
     * @return Vetor de 10 elementos com sequencia crescente
     */
    public static int[] sequenciaCresenteComSoma(int valorInicial) {
        if (valorInicial <= 1 || valorInicial >= 100)
            return null;

        int[] n = new int[10];
        n[0] = valorInicial;

        for (int i = 1; i < 10; i++) {
            n[i] = n[i - 1] + 1;
        }

        return n;
    }

    /**
     * Calcula a soma de todos os elementos do vetor
     * 
     * @param vetor Vetor para calcular a soma
     * @return Soma de todos os elementos
     */
    public static int calcularSoma(int[] vetor) {
        int soma = 0;
        for (int v : vetor)
            soma += v;
        return soma;
    }

    /**
     * Exercicio 05: Matriz com Valores Incrementais
     * 
     * @param tamanho Tamanho da matriz quadrada
     * @return Matriz NxN com valores incrementais iniciando em tamanho+1
     */
    public static int[][] matrizIncrementais(int tamanho) {
        if (tamanho <= 3 || tamanho > 50)
            return null;

        int[][] m = new int[tamanho][tamanho];
        int contador = tamanho + 1;

        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                m[i][j] = contador++;
            }
        }

        return m;
    }

    /**
     * Exercicio 06: Operacao entre Matrizes
     * 
     * @param tamanho Tamanho das matrizes quadradas
     * @return Array com 3 matrizes: [0]=N, [1]=Z, [2]=Soma
     */
    public static int[][][] operacaoEntreMatrizes(int tamanho) {
        if (tamanho <= 3 || tamanho > 50)
            return null;

        int[][] n = new int[tamanho][tamanho];
        int[][] z = new int[tamanho][tamanho];
        int[][] soma = new int[tamanho][tamanho];

        int contador = tamanho + 1;

        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                n[i][j] = contador;
                z[i][j] = contador;
                soma[i][j] = n[i][j] + z[i][j];
                contador++;
            }
        }

        return new int[][][] { n, z, soma };
    }

    // ========================================
    // METODOS REQUERIDOS PELO AUTOGRADER
    // NAO REMOVER - Necessarios para avaliacao automatica
    // ========================================

    /**
     * Metodo ex01 para compatibilidade com autograder
     * 
     * @return resultado do exercicio 01
     */
    public static int[] ex01() {
        // TODO: Implementar leitura de entrada e chamar progressaoGeometrica()
        return null; // Remover esta linha apos implementacao
    }

    /**
     * Metodo ex02 para compatibilidade com autograder
     * 
     * @return resultado do exercicio 02
     */
    public static int[] ex02() {
        // TODO: Implementar leitura de entrada e chamar sequenciaDecrescente()
        return null; // Remover esta linha apos implementacao
    }

    /**
     * Metodo ex03 para compatibilidade com autograder
     * 
     * @return resultado do exercicio 03
     */
    public static int[] ex03() {
        // TODO: Implementar leitura de entrada e chamar vetorDinamico()
        return null; // Remover esta linha apos implementacao
    }

    /**
     * Metodo ex04 para compatibilidade com autograder
     * 
     * @return resultado do exercicio 04
     */
    public static int[] ex04() {
        // TODO: Implementar leitura de entrada e chamar sequenciaCresenteComSoma()
        return null; // Remover esta linha apos implementacao
    }

    /**
     * Metodo ex05 para compatibilidade com autograder
     * 
     * @return resultado do exercicio 05
     */
    public static int[][] ex05() {
        // TODO: Implementar leitura de entrada e chamar matrizIncrementais()
        return null; // Remover esta linha apos implementacao
    }

    /**
     * Metodo ex06 para compatibilidade com autograder
     * 
     * @return resultado do exercicio 06
     */
    public static int[][][] ex06() {
        // TODO: Implementar leitura de entrada e chamar operacaoEntreMatrizes()
        return null; // Remover esta linha apos implementacao
    }
}
