package repositorio;

import java.util.Vector;

import excecao.ObraJaCadastradaException;
import excecao.ObraNaoEncontradaException;
import modelo.Obra;

public interface IRepositorioObra {

    void cadastrar(Obra obra) throws ObraJaCadastradaException;

    Obra buscar(String titulo);

    void atualizar(Obra obra) throws ObraNaoEncontradaException;

    void remover(String titulo);

    Vector<Obra> listar();
}
