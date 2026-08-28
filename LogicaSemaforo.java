/**
 * Logica do semaforo, separada da tela (Swing).
 *
 * Guarda os 3 estados possiveis num array e um indice para o estado
 * atual. avancar() faz o ciclo VERMELHO -> AMARELO -> VERDE -> VERMELHO
 * usando o operador % para voltar ao inicio depois do ultimo estado.
 */
public class LogicaSemaforo {
    private String[] estados = {"VERMELHO", "AMARELO", "VERDE"};
    private int indiceAtual = 0;

    public String estadoAtual() {
        return estados[indiceAtual];
    }

    public void avancar() {
        // avanca para o proximo indice do array
        // o operador % faz voltar ao inicio depois do ultimo estado
        indiceAtual = (indiceAtual + 1) % estados.length;
    }

    public static void main(String[] args) {
        LogicaSemaforo semaforo = new LogicaSemaforo();
        System.out.println(semaforo.estadoAtual());
        semaforo.avancar();
        System.out.println(semaforo.estadoAtual());
        semaforo.avancar();
        System.out.println(semaforo.estadoAtual());
        semaforo.avancar();
        System.out.println(semaforo.estadoAtual());
    }
}
