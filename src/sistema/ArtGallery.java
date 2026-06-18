package sistema;

import java.util.Vector;

import excecao.ObraJaCadastradaException;
import excecao.ObraNaoEncontradaException;
import modelo.Avaliacao;
import modelo.Exposicao;
import modelo.Obra;
import repositorio.IRepositorioObra;

public class ArtGallery implements IArtGallery {

    private IRepositorioObra repositorio;
    private Vector<Exposicao> exposicoes;

    public ArtGallery(IRepositorioObra repositorio) {
        this.repositorio = repositorio;
        this.exposicoes = new Vector<>();
    }

    @Override
    public void publicarObra(Obra obra) throws ObraJaCadastradaException {
        repositorio.cadastrar(obra);
    }

    @Override
    public void removerObra(String titulo) throws ObraNaoEncontradaException {
        Obra obra = repositorio.buscar(titulo);
        if (obra == null) {
            throw new ObraNaoEncontradaException("Obra não encontrada: " + titulo);
        }
        if (!obra.isAtiva()) {
            throw new IllegalStateException("A obra '" + titulo + "' já está inativa.");
        }
        repositorio.remover(titulo);
    }

    @Override
    public void avaliarObra(String titulo, Avaliacao avaliacao) throws ObraNaoEncontradaException {
        Obra obra = repositorio.buscar(titulo);
        if (obra == null) {
            throw new ObraNaoEncontradaException("Obra não encontrada: " + titulo);
        }
        if (!obra.isAtiva()) {
            throw new IllegalStateException("Não é possível avaliar a obra '" + titulo + "', pois está inativa.");
        }
        obra.adicionarAvaliacao(avaliacao);
    }

    @Override
    public Vector<Obra> listarObras() {
        Vector<Obra> ativas = new Vector<>();
        for (Obra o : repositorio.listar()) {
            if (o.isAtiva()) {
                ativas.add(o);
            }
        }
        return ativas;
    }

    @Override
    public Vector<Obra> buscarPorAutor(String autor) {
        Vector<Obra> resultado = new Vector<>();
        if (autor == null) return resultado;
        
        String autorBusca = autor.trim();
        for (Obra o : repositorio.listar()) {
            if (o.getAutor().equalsIgnoreCase(autorBusca)) {
                resultado.add(o);
            }
        }
        return resultado;
    }

    @Override
    public Vector<Obra> topObras() {
        Vector<Obra> ordenadas = new Vector<>(repositorio.listar());
        ordenadas.sort((a, b) -> Double.compare(b.mediaAvaliacoes(), a.mediaAvaliacoes()));
        return ordenadas;
    }

    @Override
    public Vector<Obra> obrasExpostas(String nomeExposicao) {
        if (nomeExposicao == null) return new Vector<>();
        
        String nomeBusca = nomeExposicao.trim();
        for (Exposicao e : exposicoes) {
            if (e.getNome().equalsIgnoreCase(nomeBusca)) {
                return e.listarObras();
            }
        }
        return new Vector<>();
    }

    public void adicionarExposicao(Exposicao exposicao) {
        if (exposicao != null) {
            exposicoes.add(exposicao);
        }
    }
}
