package sp.senac.dado;

public class Jogador {
    private String nome;
    private int vidas;

    public Jogador(String nome, int vidasIniciais) {
        this.nome = nome;
        this.vidas = vidasIniciais;
    }

    public String getNome() {
        return nome;
    }

    public int getVidas() {
        return vidas;
    }

    public void ganharVida() {
        vidas++;
    }

    public void perderVida() {
        if (vidas > 0) {
            vidas--;
        }
    }

    public boolean estaVivo() {
        return vidas > 0;
    }

    public int rolarDado(Dado dado) {
        int resultado = dado.rolar();
        if (resultado % 2 == 0) {
            ganharVida();
        } else {
            perderVida();
        }
        return resultado;
    }
}
