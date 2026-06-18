package gui;

import dao.TarefaDAO;
import model.Tarefa;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TarefaFrame extends JFrame {
    private TarefaDAO dao;
    private List<Tarefa> listaTarefas;
    
    private JTextField txtTitulo;
    private JTextArea txtDescricao;
    private JCheckBox chkConcluida;
    private JTable tabela;
    private DefaultTableModel modeloTabela;

    public TarefaFrame() {
        dao = new TarefaDAO();
        listaTarefas = dao.carregarTarefas();

        setTitle("Gerenciador de Tarefas CRUD");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        inicializarComponentes();
        atualizarTabela();
    }

    private void inicializarComponentes() {
        // --- Painel de Formulário (Norte) ---
        JPanel painelForm = new JPanel(new GridLayout(3, 2, 5, 5));
        painelForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        painelForm.add(new JLabel("Título:"));
        txtTitulo = new JTextField();
        painelForm.add(txtTitulo);

        painelForm.add(new JLabel("Descrição:"));
        txtDescricao = new JTextArea(2, 20);
        painelForm.add(new JScrollPane(txtDescricao));

        painelForm.add(new JLabel("Status:"));
        chkConcluida = new JCheckBox("Concluída");
        painelForm.add(chkConcluida);

        add(painelForm, BorderLayout.NORTH);

        // --- Tabela (Centro) ---
        String[] colunas = {"ID", "Título", "Descrição", "Concluída"};
        modeloTabela = new DefaultTableModel(colunas, 0);
        tabela = new JTable(modeloTabela);
        
        // Preenche o formulário ao clicar na tabela
        tabela.getSelectionModel().addListSelectionListener(e -> preencherFormulario());
        
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        // --- Painel de Botões (Sul) ---
        JPanel painelBotoes = new JPanel();
        JButton btnAdicionar = new JButton("Adicionar");
        JButton btnAtualizar = new JButton("Atualizar");
        JButton btnRemover = new JButton("Remover");
        JButton btnLimpar = new JButton("Limpar Form");

        btnAdicionar.addActionListener(e -> adicionarTarefa());
        btnAtualizar.addActionListener(e -> atualizarTarefa());
        btnRemover.addActionListener(e -> removerTarefa());
        btnLimpar.addActionListener(e -> limparFormulario());

        painelBotoes.add(btnAdicionar);
        painelBotoes.add(btnAtualizar);
        painelBotoes.add(btnRemover);
        painelBotoes.add(btnLimpar);

        add(painelBotoes, BorderLayout.SOUTH);
    }

    // --- Métodos de CRUD da Interface ---

    private void adicionarTarefa() {
        // Estrutura condicional para validação
        if (txtTitulo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "O Título é obrigatório!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int novoId = listaTarefas.isEmpty() ? 1 : listaTarefas.get(listaTarefas.size() - 1).getId() + 1;
        Tarefa novaTarefa = new Tarefa(
                novoId,
                txtTitulo.getText().trim(),
                txtDescricao.getText().trim(),
                chkConcluida.isSelected()
        );

        listaTarefas.add(novaTarefa);
        dao.salvarTarefas(listaTarefas); // Persiste os dados
        atualizarTabela();
        limparFormulario();
    }

    private void atualizarTarefa() {
        int linhaSelecionada = tabela.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma tarefa para atualizar.");
            return;
        }

        if (txtTitulo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "O Título é obrigatório!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Tarefa tarefa = listaTarefas.get(linhaSelecionada);
        tarefa.setTitulo(txtTitulo.getText().trim());
        tarefa.setDescricao(txtDescricao.getText().trim());
        tarefa.setConcluida(chkConcluida.isSelected());

        dao.salvarTarefas(listaTarefas);
        atualizarTabela();
        limparFormulario();
    }

    private void removerTarefa() {
        int linhaSelecionada = tabela.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma tarefa para remover.");
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja remover?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirmacao == JOptionPane.YES_OPTION) {
            listaTarefas.remove(linhaSelecionada);
            dao.salvarTarefas(listaTarefas);
            atualizarTabela();
            limparFormulario();
        }
    }

    // --- Métodos Auxiliares ---

    private void atualizarTabela() {
        modeloTabela.setRowCount(0); // Limpa a tabela
        for (Tarefa t : listaTarefas) {
            Object[] linha = {
                    t.getId(),
                    t.getTitulo(),
                    t.getDescricao(),
                    t.isConcluida() ? "Sim" : "Não"
            };
            modeloTabela.addRow(linha);
        }
    }

    private void preencherFormulario() {
        int linhaSelecionada = tabela.getSelectedRow();
        if (linhaSelecionada != -1) {
            Tarefa t = listaTarefas.get(linhaSelecionada);
            txtTitulo.setText(t.getTitulo());
            txtDescricao.setText(t.getDescricao());
            chkConcluida.setSelected(t.isConcluida());
        }
    }

    private void limparFormulario() {
        txtTitulo.setText("");
        txtDescricao.setText("");
        chkConcluida.setSelected(false);
        tabela.clearSelection();
    }
}