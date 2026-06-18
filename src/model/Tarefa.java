package model;

public class Tarefa {
    private int id;
    private String titulo;
    private String descricao;
    private boolean concluida;

    public Tarefa(int id, String titulo, String descricao, boolean concluida) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.concluida = concluida;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public boolean isConcluida() { return concluida; }
    public void setConcluida(boolean concluida) { this.concluida = concluida; }

    // Formata os dados para salvar no CSV
    public String toCSV() {
        return id + ";" + titulo + ";" + descricao + ";" + concluida;
    }

    // Cria um objeto Tarefa a partir de uma linha do CSV
    public static Tarefa fromCSV(String linhaCSV) {
        String[] partes = linhaCSV.split(";");
        return new Tarefa(
            Integer.parseInt(partes[0]),
            partes[1],
            partes[2],
            Boolean.parseBoolean(partes[3])
        );
    }
}