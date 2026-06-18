package modelo;

import java.util.Vector;

public class Exposicao {

    private String nome;
    private Vector<Obra> obras;

    public Exposicao(String nome) {
        this.nome = nome != null ? nome.trim() : "";
        this.obras = new Vector<>();
    }

    public String getNome() {
        return nome;
    }

    public void adicionarObra(Obra obra) {
        if (obra != null) {
            obras.add(obra);
        }
    }

    public Vector<Obra> listarObras() {
        return obras;
    }
}
