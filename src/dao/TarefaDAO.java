package dao;

import model.Tarefa;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TarefaDAO {
    private final String ARQUIVO = "tarefas.csv";

    // Carrega todas as tarefas do arquivo
    public List<Tarefa> carregarTarefas() {
        List<Tarefa> tarefas = new ArrayList<>();
        File file = new File(ARQUIVO);
        
        if (!file.exists()) return tarefas;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                tarefas.add(Tarefa.fromCSV(linha)); // Função auxiliar usada aqui
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
        }
        return tarefas;
    }

    // Salva a lista completa no arquivo
    public void salvarTarefas(List<Tarefa> tarefas) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO))) {
            for (Tarefa t : tarefas) { // Laço de repetição
                bw.write(t.toCSV());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Erro ao salvar o arquivo: " + e.getMessage());
        }
    }
}