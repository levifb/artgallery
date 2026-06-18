package app;

import javax.swing.*;
import java.awt.*;
import java.util.Vector;

import excecao.NotaInvalidaException;
import excecao.ObraJaCadastradaException;
import excecao.ObraNaoEncontradaException;
import modelo.ArteGenerativa;
import modelo.Avaliacao;
import modelo.Exposicao;
import modelo.Modelagem3D;
import modelo.Obra;
import modelo.PinturaDigital;
import repositorio.RepositorioObra;
import sistema.ArtGallery;

public class Main {

    private static ArtGallery galeria = new ArtGallery(new RepositorioObra());
    private static JTextArea txtAreaOutput;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> criarEMostrarGUI());
    }

    private static void criarEMostrarGUI() {
        JFrame frame = new JFrame("ArtGallery - Gerenciador Desktop");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 500);
        frame.setMinimumSize(new Dimension(650, 400));
        frame.setLayout(new BorderLayout(5, 5));

        JPanel painelMenu = new JPanel();
        painelMenu.setLayout(new GridLayout(0, 1, 5, 5));
        painelMenu.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 5));

        JButton btnPublicar = new JButton("Publicar Obra");
        JButton btnListar = new JButton("Listar Obras Ativas");
        JButton btnAvaliar = new JButton("Avaliar Obra");
        JButton btnRemover = new JButton("Remover (Desativar) Obra");
        JButton btnBuscarAutor = new JButton("Buscar por Autor");
        JButton btnTopObras = new JButton("Top Obras (Média)");
        JButton btnCriarExpo = new JButton("Criar Exposição");
        JButton btnListarExpo = new JButton("Listar Exposição");
        JButton btnSair = new JButton("Sair");

        painelMenu.add(btnPublicar);
        painelMenu.add(btnListar);
        painelMenu.add(btnAvaliar);
        painelMenu.add(btnRemover);
        painelMenu.add(btnBuscarAutor);
        painelMenu.add(btnTopObras);
        painelMenu.add(btnCriarExpo);
        painelMenu.add(btnListarExpo);
        painelMenu.add(btnSair);

        JPanel painelVisualizacao = new JPanel(new BorderLayout());
        painelVisualizacao.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 10));

        txtAreaOutput = new JTextArea();
        txtAreaOutput.setEditable(false);
        txtAreaOutput.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtAreaOutput.setText("=== Bem-vindo ao Sistema ArtGallery ===\nSelecione uma opção no menu lateral para começar.");

        JScrollPane scrollPane = new JScrollPane(txtAreaOutput);
        painelVisualizacao.add(scrollPane, BorderLayout.CENTER);

        frame.add(painelMenu, BorderLayout.WEST);
        frame.add(painelVisualizacao, BorderLayout.CENTER);

        btnPublicar.addActionListener(e -> publicarObra(frame));
        btnListar.addActionListener(e -> listarObras());
        btnAvaliar.addActionListener(e -> avaliarObra(frame));
        btnRemover.addActionListener(e -> removerObra(frame));
        btnBuscarAutor.addActionListener(e -> buscarPorAutor(frame));
        btnTopObras.addActionListener(e -> topObras());
        btnCriarExpo.addActionListener(e -> criarExposicao(frame));
        btnListarExpo.addActionListener(e -> listarExposicao(frame));
        btnSair.addActionListener(e -> System.exit(0));

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void publicarObra(JFrame parent) {
        String[] tipos = {"Pintura Digital", "Modelagem 3D", "Arte Generativa"};
        String escolhaTipo = (String) JOptionPane.showInputDialog(
                parent,
                "Selecione o tipo de obra para cadastrar:",
                "Tipo de Obra",
                JOptionPane.QUESTION_MESSAGE,
                null,
                tipos,
                tipos[0]
        );

        if (escolhaTipo == null) return;

        String titulo = JOptionPane.showInputDialog(parent, "Digite o Título da obra:", "Cadastro de Obra", JOptionPane.PLAIN_MESSAGE);
        if (titulo == null || titulo.trim().isEmpty()) return;

        String autor = JOptionPane.showInputDialog(parent, "Digite o Autor da obra:", "Cadastro de Obra", JOptionPane.PLAIN_MESSAGE);
        if (autor == null || autor.trim().isEmpty()) return;

        Obra obra = null;

        try {
            if (escolhaTipo.equals("Pintura Digital")) {
                String resolucao = JOptionPane.showInputDialog(parent, "Digite a Resolução (ex: 4K):", "Pintura Digital", JOptionPane.PLAIN_MESSAGE);
                if (resolucao == null) return;
                String software = JOptionPane.showInputDialog(parent, "Digite o Software utilizado (ex: Photoshop):", "Pintura Digital", JOptionPane.PLAIN_MESSAGE);
                if (software == null) return;
                obra = new PinturaDigital(titulo, autor, resolucao, software);

            } else if (escolhaTipo.equals("Modelagem 3D")) {
                String strPoligonos = JOptionPane.showInputDialog(parent, "Digite o número de polígonos:", "Modelagem 3D", JOptionPane.PLAIN_MESSAGE);
                if (strPoligonos == null) return;
                int poligonos = Integer.parseInt(strPoligonos.trim());
                String engine = JOptionPane.showInputDialog(parent, "Digite a Engine utilizada (ex: Blender):", "Modelagem 3D", JOptionPane.PLAIN_MESSAGE);
                if (engine == null) return;
                obra = new Modelagem3D(titulo, autor, poligonos, engine);

            } else if (escolhaTipo.equals("Arte Generativa")) {
                String algoritmo = JOptionPane.showInputDialog(parent, "Digite o Algoritmo (ex: Perlin Noise):", "Arte Generativa", JOptionPane.PLAIN_MESSAGE);
                if (algoritmo == null) return;
                String strSeed = JOptionPane.showInputDialog(parent, "Digite a Seed (número longo):", "Arte Generativa", JOptionPane.PLAIN_MESSAGE);
                if (strSeed == null) return;
                long seed = Long.parseLong(strSeed.trim());
                obra = new ArteGenerativa(titulo, autor, algoritmo, seed);
            }

            if (obra != null) {
                galeria.publicarObra(obra);
                txtAreaOutput.setText("SUCESSO: Obra '" + titulo + "' publicada com sucesso!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(parent, "Valor numérico inválido informado.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
        } catch (ObraJaCadastradaException ex) {
            JOptionPane.showMessageDialog(parent, ex.getMessage(), "Erro no Cadastro", JOptionPane.WARNING_MESSAGE);
        }
    }

    private static void listarObras() {
        Vector<Obra> obras = galeria.listarObras();
        if (obras.isEmpty()) {
            txtAreaOutput.setText("Nenhuma obra ativa cadastrada no sistema.");
            return;
        }

        StringBuilder sb = new StringBuilder("=== OBRAS ATIVAS NA GALERIA ===\n\n");
        for (Obra o : obras) {
            sb.append(o.exibirDetalhes()).append("\n");
            sb.append("Média das Avaliações: ").append(o.mediaAvaliacoes()).append("\n");
            sb.append("--------------------------------------------------\n");
        }
        txtAreaOutput.setText(sb.toString());
    }

    private static void avaliarObra(JFrame parent) {
        String titulo = JOptionPane.showInputDialog(parent, "Título da obra que deseja avaliar:", "Avaliar Obra", JOptionPane.QUESTION_MESSAGE);
        if (titulo == null || titulo.trim().isEmpty()) return;

        String usuario = JOptionPane.showInputDialog(parent, "Seu nome / Usuário:", "Avaliar Obra", JOptionPane.PLAIN_MESSAGE);
        if (usuario == null || usuario.trim().isEmpty()) return;

        String strNota = JOptionPane.showInputDialog(parent, "Sua nota (de 0 a 10):", "Avaliar Obra", JOptionPane.PLAIN_MESSAGE);
        if (strNota == null) return;

        try {
            int nota = Integer.parseInt(strNota.trim());
            String comentario = JOptionPane.showInputDialog(parent, "Comentário (opcional):", "Avaliar Obra", JOptionPane.PLAIN_MESSAGE);
            if (comentario == null) comentario = "";

            Avaliacao avaliacao = new Avaliacao(usuario, nota, comentario);
            galeria.avaliarObra(titulo, avaliacao);
            txtAreaOutput.setText("SUCESSO: Avaliação registrada para a obra '" + titulo + "'!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(parent, "A nota deve ser um número inteiro.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
        } catch (NotaInvalidaException | ObraNaoEncontradaException ex) {
            JOptionPane.showMessageDialog(parent, ex.getMessage(), "Erro na Avaliação", JOptionPane.WARNING_MESSAGE);
        }
    }

    private static void removerObra(JFrame parent) {
        String titulo = JOptionPane.showInputDialog(parent, "Título da obra a desativar/remover:", "Remover Obra", JOptionPane.WARNING_MESSAGE);
        if (titulo == null || titulo.trim().isEmpty()) return;

        try {
            galeria.removerObra(titulo);
            txtAreaOutput.setText("SUCESSO: Obra '" + titulo + "' desativada do acervo ativo.");
        } catch (ObraNaoEncontradaException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(parent, ex.getMessage(), "Erro ao Remover", JOptionPane.WARNING_MESSAGE);
        }
    }

    private static void buscarPorAutor(JFrame parent) {
        String autor = JOptionPane.showInputDialog(parent, "Nome do autor que deseja buscar:", "Buscar por Autor", JOptionPane.QUESTION_MESSAGE);
        if (autor == null || autor.trim().isEmpty()) return;

        Vector<Obra> obras = galeria.buscarPorAutor(autor);
        if (obras.isEmpty()) {
            txtAreaOutput.setText("Nenhuma obra encontrada para o autor: " + autor);
            return;
        }

        StringBuilder sb = new StringBuilder("=== OBRAS DO AUTOR: " + autor.toUpperCase() + " ===\n\n");
        for (Obra o : obras) {
            sb.append(o.exibirDetalhes()).append("\n");
            sb.append("Média das Avaliações: ").append(o.mediaAvaliacoes()).append("\n");
            sb.append("--------------------------------------------------\n");
        }
        txtAreaOutput.setText(sb.toString());
    }

    private static void topObras() {
        Vector<Obra> obras = galeria.topObras();
        if (obras.isEmpty()) {
            txtAreaOutput.setText("Nenhuma obra cadastrada.");
            return;
        }

        StringBuilder sb = new StringBuilder("=== TOP OBRAS (POR ORDEM DE MÉDIA DE AVALIAÇÕES) ===\n\n");
        for (int i = 0; i < obras.size(); i++) {
            Obra o = obras.get(i);
            sb.append(i + 1).append(". ").append(o.getTitulo())
                    .append(" (").append(o.getAutor()).append(") - Média: ")
                    .append(o.mediaAvaliacoes()).append("\n");
        }
        txtAreaOutput.setText(sb.toString());
    }

    private static void criarExposicao(JFrame parent) {
        String nome = JOptionPane.showInputDialog(parent, "Nome da nova exposição:", "Criar Exposição", JOptionPane.PLAIN_MESSAGE);
        if (nome == null || nome.trim().isEmpty()) return;

        Exposicao exposicao = new Exposicao(nome);

        boolean continuar = true;
        while (continuar) {
            String titulo = JOptionPane.showInputDialog(parent, "Título da obra para adicionar à exposição:", "Adicionar à Exposição", JOptionPane.QUESTION_MESSAGE);
            if (titulo != null && !titulo.trim().isEmpty()) {
                Obra obra = buscarObraNoSistema(titulo);
                if (obra != null) {
                    exposicao.adicionarObra(obra);
                    JOptionPane.showMessageDialog(parent, "Obra '" + titulo + "' adicionada à exposição.", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(parent, "Obra não encontrada ou inativa.", "Erro", JOptionPane.WARNING_MESSAGE);
                }
            }

            int resposta = JOptionPane.showConfirmDialog(
                    parent,
                    "Deseja adicionar outra obra à exposição?",
                    "Continuar?",
                    JOptionPane.YES_NO_OPTION
            );
            if (resposta != JOptionPane.YES_OPTION) {
                continuar = false;
            }
        }

        galeria.adicionarExposicao(exposicao);
        txtAreaOutput.setText("SUCESSO: Exposição '" + nome + "' criada e salva!");
    }

    private static void listarExposicao(JFrame parent) {
        String nome = JOptionPane.showInputDialog(parent, "Nome da exposição que deseja visualizar:", "Listar Exposição", JOptionPane.QUESTION_MESSAGE);
        if (nome == null || nome.trim().isEmpty()) return;

        Vector<Obra> obras = galeria.obrasExpostas(nome);
        if (obras.isEmpty()) {
            txtAreaOutput.setText("A exposição '" + nome + "' está vazia ou não existe.");
            return;
        }

        StringBuilder sb = new StringBuilder("=== OBRAS NA EXPOSIÇÃO: " + nome.toUpperCase() + " ===\n\n");
        for (Obra o : obras) {
            sb.append(o.exibirDetalhes()).append("\n");
            sb.append("--------------------------------------------------\n");
        }
        txtAreaOutput.setText(sb.toString());
    }

    private static Obra buscarObraNoSistema(String titulo) {
        for (Obra o : galeria.listarObras()) {
            if (o.getTitulo().equalsIgnoreCase(titulo.trim())) {
                return o;
            }
        }
        return null;
    }
}
