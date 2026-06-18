package repositorio;

import java.util.Vector;

import excecao.ObraJaCadastradaException;
import excecao.ObraNaoEncontradaException;
import modelo.Obra;

public class RepositorioObra implements IRepositorioObra {

    private Vector<Obra> obras;

    public RepositorioObra() {
        this.obras = new Vector<>();
    }

    @Override
    public void cadastrar(Obra obra) throws ObraJaCadastradaException {
        for (Obra o : obras) {
            if (o.getTitulo().equalsIgnoreCase(obra.getTitulo().trim()) && 
                o.getAutor().equalsIgnoreCase(obra.getAutor().trim())) {
                throw new ObraJaCadastradaException("Já existe uma obra '" + obra.getTitulo()
                        + "' do autor " + obra.getAutor());
            }
        }
        obras.add(obra);
    }

    @Override
    public Obra buscar(String titulo) {
        if (titulo == null) return null;
        
        String tituloBusca = titulo.trim();
        for (Obra o : obras) {
            if (o.getTitulo().equalsIgnoreCase(tituloBusca)) {
                return o;
            }
        }
        return null;
    }

    @Override
    public void atualizar(Obra obra) throws ObraNaoEncontradaException {
        for (int i = 0; i < obras.size(); i++) {
            if (obras.get(i).getTitulo().equalsIgnoreCase(obra.getTitulo())) {
                obras.set(i, obra);
                return;
            }
        }
        throw new ObraNaoEncontradaException("Obra não encontrada: " + obra.getTitulo());
    }

    @Override
    public void remover(String titulo) {
        Obra obra = buscar(titulo);
        if (obra != null) {
            obra.setAtiva(false);
        }
    }

    @Override
    public Vector<Obra> listar() {
        return obras;
    }
}
