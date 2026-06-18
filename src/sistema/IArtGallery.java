package sistema;

import java.util.Vector;

import excecao.ObraJaCadastradaException;
import excecao.ObraNaoEncontradaException;
import modelo.Avaliacao;
import modelo.Obra;

public interface IArtGallery {

    void publicarObra(Obra obra) throws ObraJaCadastradaException;

    void removerObra(String titulo) throws ObraNaoEncontradaException;

    void avaliarObra(String titulo, Avaliacao avaliacao) throws ObraNaoEncontradaException;

    Vector<Obra> listarObras();

    Vector<Obra> buscarPorAutor(String autor);

    Vector<Obra> topObras();

    Vector<Obra> obrasExpostas(String nomeExposicao);
}
