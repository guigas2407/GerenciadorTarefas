# Gerenciador de Tarefas - Projeto Final Java

## Descrição da Aplicação

O **Gerenciador de Tarefas** é uma aplicação desktop desenvolvida em Java que permite aos usuários organizar suas atividades diárias. O sistema possui uma interface gráfica intuitiva onde o usuário pode cadastrar, visualizar, editar e excluir tarefas. Os dados são salvos localmente em um arquivo `.csv`, garantindo que as informações não sejam perdidas ao fechar o programa.

## Funcionalidades

- **Create (Adicionar):** Inserção de novas tarefas com título, descrição e status (Pendente/Concluída). Validação para não permitir títulos vazios.
- **Read (Listar):** Visualização de todas as tarefas cadastradas em uma tabela dinâmica.
- **Update (Atualizar):** Edição dos dados de uma tarefa existente (selecionando a linha na tabela).
- **Delete (Remover):** Exclusão de uma tarefa selecionada.
- **Persistência:** Salvamento automático das tarefas no arquivo `tarefas.csv`.

## Como Executar o Projeto

1. Certifique-se de ter o [JDK (Java Development Kit)](https://www.oracle.com/java/technologies/downloads/) instalado na sua máquina (versão 8 ou superior).
2. Salve os arquivos `.java` respeitando a estrutura de pacotes (pastas `main`, `model`, `dao`, `gui` dentro da pasta `src`).
3. Abra o terminal (ou prompt de comando) e navegue até a pasta `src`.
4. Compile o projeto com o comando:
   `javac main/Main.java model/Tarefa.java dao/TarefaDAO.java gui/TarefaFrame.java`
5. Execute a aplicação com o comando:
   `java main.Main`
