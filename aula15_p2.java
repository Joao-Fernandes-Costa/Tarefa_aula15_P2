import java.util.Deque;
import java.util.LinkedList;
import java.util.Random;

public class aula15_p2 {

    public static void main(String[] args) {

        // A interface Deque implementada com LinkedList nos dá os métodos
        // push() e pop() de uma pilha. [cite: 303, 311]
        Deque<Integer> pilha1 = new LinkedList<>();
        Deque<Integer> pilha2 = new LinkedList<>();
        Deque<Integer> pilha3 = new LinkedList<>();

        Random rand = new Random();

        // --- FASE 1: Preenchendo as pilhas ---
        System.out.println("--- FASE 1: Preenchendo as 3 pilhas ---");
        for (int i = 0; i < 100; i++) {
            int numSorteado = rand.nextInt(9) + 1; // Gera números de 1 a 9

            if (numSorteado <= 3) {
                pilha1.push(numSorteado);
            } else if (numSorteado <= 6) {
                pilha2.push(numSorteado);
            } else {
                pilha3.push(numSorteado);
            }
        }

        System.out.println("Estado inicial - Pilha 1: " + pilha1);
        System.out.println("Estado inicial - Pilha 2: " + pilha2);
        System.out.println("Estado inicial - Pilha 3: " + pilha3);
        System.out.println("----------------------------------------\n");

        // --- FASE 2: Processando as pilhas ---
        System.out.println("--- FASE 2: Processando as pilhas ---");
        String motivoEncerramento = "Processo atingiu os 100 números sorteados.";

        for (int i = 0; i < 100; i++) {
            int pilhaDestinoNum = rand.nextInt(3) + 1; // Sorteia 1, 2 ou 3

            Deque<Integer> pDestino, pFonte1, pFonte2;
            int numFonte1, numFonte2;

            if (pilhaDestinoNum == 1) {
                pDestino = pilha1;
                pFonte1 = pilha2;
                pFonte2 = pilha3;
                numFonte1 = 2;
                numFonte2 = 3;
            } else if (pilhaDestinoNum == 2) {
                pDestino = pilha2;
                pFonte1 = pilha1;
                pFonte2 = pilha3;
                numFonte1 = 1;
                numFonte2 = 3;
            } else { // pilhaDestinoNum == 3
                pDestino = pilha3;
                pFonte1 = pilha1;
                pFonte2 = pilha2;
                numFonte1 = 1;
                numFonte2 = 2;
            }

            // Verificar a condição de parada: uma das pilhas de ORIGEM está vazia
            if (pFonte1.isEmpty()) {
                motivoEncerramento = "O programa foi encerrado porque a pilha " + numFonte1 + " está vazia";
                break;
            }
            if (pFonte2.isEmpty()) {
                motivoEncerramento = "O programa foi encerrado porque a pilha " + numFonte2 + " está vazia";
                break;
            }

            // Se nenhuma está vazia, faz a operação de mover
            int val1 = pFonte1.pop(); // Tira do topo da fonte 1
            int val2 = pFonte2.pop(); // Tira do topo da fonte 2

            // (Obs.: "Deve ser impresso os números que serão empilhados")
            System.out.println("Rodada " + (i + 1) + ": Sorteado Pilha " + pilhaDestinoNum + ". Movendo " + val1 + " e " + val2 + ".");

            pDestino.push(val1); // Coloca na pilha de destino
            pDestino.push(val2); // Coloca na pilha de destino
        }

        // --- Resultados Finais ---
        System.out.println("\n----------------------------------------");
        System.out.println("Fase 2 encerrada.");
        System.out.println("Motivo: " + motivoEncerramento);
        System.out.println("----------------------------------------");
        System.out.println("Estado final - Pilha 1: " + pilha1);
        System.out.println("Estado final - Pilha 2: " + pilha2);
        System.out.println("Estado final - Pilha 3: " + pilha3);
    }
}