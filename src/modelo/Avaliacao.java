package modelo;

import excecao.NotaInvalidaException;

public class Avaliacao {

    private String usuario;
    private int nota;
    private String comentario;

    public Avaliacao(String usuario, int nota, String comentario) throws NotaInvalidaException {
        if (nota < 0 || nota > 10) {
            throw new NotaInvalidaException("A nota deve estar entre 0 e 10. Valor informado: " + nota);
        }
        this.usuario = usuario != null ? usuario.trim() : "Anônimo";
        this.nota = nota;
        this.comentario = comentario != null ? comentario.trim() : "";
    }

    public String getUsuario() {
        return usuario;
    }

    public int getNota() {
        return nota;
    }

    public String getComentario() {
        return comentario;
    }
}
