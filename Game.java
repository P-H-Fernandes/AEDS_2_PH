import java.util.*;
import java.io.*;

// Declaração da classe principal, que modela um "Game" (Jogo).
public class Game { // CORREÇÃO: Classe renomeada de Game_1 para Game para consistência com o restante do código.
    // Declaro os atributos da classe
    private int id;
    private String name;
    private String releaseDate; // CORREÇÃO: Atributo 'releaseDate' adicionado, pois é usado no toString().
    private int estimatedOwners;
    private float price;
    private String[] supportedLanguages; 
    private int metacriticScore;
    private float userScore; 
    private int achievements;
    private String[] publishers; 
    private String[] developers; 
    private String[] categories; 
    private String[] genres; 
    private String[] tags;

    // Construtor que irá receber uma linha do CSV (Comma Separated Values - Valores Separados por Vírgula)
    public Game(String csvLine) { // CORREÇÃO: Nome do construtor ajustado para Game.
        // Aqui eu chamo o método que irá separar os campos da linha CSV
        // Criando um array de strings para armazenar os campos que recebe o retorno do método LeitordeLinha
        String [] campo = LeitordeLinha(csvLine);
        
        // Agora eu atribuo os valores do array aos atributos da classe
        // 'this' se refere ao objeto atual da classe
        this.id= Integer.parseInt(campo[0]); // Converte o primeiro campo (ID) para inteiro.
        this.name=campo[1]; // Atribui o nome (String).
        this.releaseDate=campo[2]; // CORREÇÃO: Adicionando a atribuição da data de lançamento (campo[2]).
        this.estimatedOwners= Integer.parseInt(campo[3]); // Converte o terceiro campo (Estimated Owners) para inteiro.
        this.price= Float.parseFloat(campo[4]); // Converte o quarto campo (Price) para float.
        this.supportedLanguages= processaArray(campo[5]); // Processa o campo de idiomas, que é um array formatado.
        this.metacriticScore= Integer.parseInt(campo[6]); // Converte o Metacritic Score para inteiro.
        this.userScore= Float.parseFloat(campo[7]); // Converte o User Score para float.
        this.achievements= Integer.parseInt(campo[8]); // Converte Achievements para inteiro.
        this.publishers= processaArray(campo[9]); // Processa o campo de Publishers.
        this.developers= processaArray(campo[10]); // Processa o campo de Developers.
        this.categories= processaArray(campo[11]); // Processa o campo de Categories.
        this.genres= processaArray(campo[12]); // Processa o campo de Genres.
        this.tags= processaArray(campo[13]); // Processa o campo de Tags.
    }
    
    // Método auxiliar para limpar e converter campos que contêm listas (arrays) de strings.
    private String [] processaArray(String campo) {
        // Verifico se a string é nula ou vazia ( .trim() remove espaços em branco no início e no fim e .isEmpty() 
        // verifica se a string está vazia)
        if (campo == null || campo.trim().isEmpty()) {
            // Se for nula ou vazia, retorno um array vazio
            return new String[0];
        }

        // Removo os caracteres que não quero na string um por um
        String limpa = campo;
        // O replace substitui todas as ocorrências de um caractere ou sequência de caracteres por outro
        limpa = limpa.replace("]", ""); // Remove colchete de fechamento.
        limpa = limpa.replace("'", ""); // Remove aspas simples.
        limpa = limpa.replace("[", ""); // Remove colchete de abertura.
        // Chamamos o String.valueOf para garantir que estamos lidando com uma string porque o caractere " é especial em Java
        limpa = limpa.replace(String.valueOf('"'), ""); // Remove aspas duplas.
        limpa = limpa.trim(); // Remove espaços em branco no início e no fim

        // Verifica se a string limpa resultou em algo vazio (após remover os caracteres de array).
        if (limpa.isEmpty()) {
            return new String[0];
        }

        // Divido a string em um array usando a vírgula como separador
        String[] resultado = limpa.split(","); 

        // Removo os espaços extras de cada texto da string que já está separado por virgula
        for (int i = 0 ; i < resultado.length ; i++){
            resultado[i] = resultado[i].trim(); // Remove espaços em branco de cada item.
        }
        
        return resultado; // CORREÇÃO: Retorna o array processado (faltava no fluxo principal).
    }
    
    // Aqui vamos ler cada linha do CSV, tratando o caso especial de campos entre aspas.
    private String [] LeitordeLinha(String line){
        // Criamos uma lista pois não sabemos o numero de caracteres que pode ter a linha
        List < String > campo = new ArrayList<>();
        // Criamos uma StringBuilder que pode ser modificada e estanciamos ela para construir o campo atual.
        StringBuilder campodivido = new StringBuilder();
        // Criação de uma variável booleeana que verifica se estamos lendo um campo com aspas
        boolean verifica_aspas = false;
        
        // Estrutura de reptição onde vamos percorrer por toda a linha
        for (int i = 0 ; i < line.length() ; i++){
            // Criamos uma variável tipo caractere onde recebe cada caractere da linha
            char c = line.charAt(i);
            
            /* Aqui verificamos se o caractere lido é uma aspas se for ele muda o estado para verdadeiro e 
            vai adicionando os caracteres e após ler a aspas de novo ele muda o estado para falso para entrar 
            no primeiro if onde coloca as palavras da linha que são separados por linha */
            if ( c == '"'){
                verifica_aspas = !verifica_aspas; // Inverte o estado da flag de aspas.
                
            /* Se não encontrar as aspas e as verificaaspas estiver falso 
            Finalizamos o campo atual, convertemos para String, removemos espaços e o adicionamos à lista. */
            } else if ( c == ',' && !verifica_aspas){
                campo.add(campodivido.toString().trim()); // Adiciona o campo atual à lista, removendo espaços.
                campodivido.setLength(0); // Limpa o StringBuilder para iniciar a leitura do próximo campo.
                
                // Se for qualquer outro caractere, ele faz parte do campo atual e é adicionado ao StringBuilder.
            } else {
                campodivido.append(c); // Adiciona o caractere ao campo que está sendo construído.
            }
        }
        
        // Adiciona o último campo à lista (pois ele não termina com uma vírgula).
        campo.add(campodivido.toString().trim());
        
        // Converte a List<String> para um array String[] e o retorna.
        return campo.toArray(new String[0]);
    }
    
    // CORREÇÃO: Método 'arrayToString' adicionado, conforme usado no método toString().
    // O nome do método é arrayToString e ele recebe um array de String.
    private String arrayToString(String[] array) {
        
        // Criamos uma StringBuilder (String que é mutável) e estanciamos ela
        // Inicializa o StringBuilder com o caractere de abertura de colchetes "[".
        StringBuilder sb = new StringBuilder("[");

        // Percorremos o array
        // Inicia um laço de repetição 'for' para percorrer cada elemento do array.
        for (int i = 0; i < array.length; i++) {
            // Adiciona o valor do elemento atual do array (na posição 'i') ao StringBuilder.
            sb.append(array[i]);

            // Inicia uma verificação condicional:
            // Verifica se o índice atual 'i' é menor que o tamanho do array menos 1.
            // Esta condição é verdadeira para todos os elementos, EXCETO o último.
            if (i < array.length - 1) {
                // Se a condição acima for verdadeira (ou seja, não é o último elemento do array),
                // adiciona uma vírgula e um espaço ", " ao StringBuilder.
                // Isso garante que não haja uma vírgula extra após o último elemento.
                sb.append(", ");
            }
        }
        // Após o loop 'for' terminar (ou seja, todos os elementos foram processados),
        // anexa o caractere de fechamento de colchetes "]" ao final da String sendo construída.
        sb.append("]");

        // Converte o conteúdo final do objeto StringBuilder de volta para um objeto String imutável.
        return sb.toString();
    }
    
    // Método toString para formatar a saída conforme o exemplo
    @Override // Sobrescreve o método toString() da classe Object.
    public String toString() {
        // Utiliza String.format para criar uma string formatada com os atributos.
        return String.format("=> %d ## %s ## %s ## %d ## %.2f ## %s ## %d ## %.1f ## %d ## %s ## %s ## %s ## %s ## %s ##",
            this.id,
            this.name,
            this.releaseDate, // Atributo releaseDate usado.
            this.estimatedOwners,
            this.price,
            arrayToString(this.supportedLanguages), // Chama o método arrayToString para formatar arrays.
            this.metacriticScore,
            this.userScore,
            this.achievements,
            arrayToString(this.publishers),
            arrayToString(this.developers),
            arrayToString(this.categories),
            arrayToString(this.genres),
            arrayToString(this.tags)
        );
    }

    // Método estático para buscar um objeto Game por ID em uma lista.
    public static Game findGameById(List<Game> games, int targetId) { // CORREÇÃO: Mudado o tipo List<Game_1> para List<Game>.
        // Percorre a lista de jogos.
        for (Game game : games) {
            // Verifica se o ID do jogo atual corresponde ao ID alvo.
            if (game.id == targetId) {
                return game; // Retorna o objeto Game se o ID for encontrado.
            }
        }
        return null; // Retorna null se nenhum jogo com o ID alvo for encontrado.
    }
    
    // Método main: ponto de entrada da aplicação.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Cria um Scanner para ler dados da entrada padrão (pub.in).
        List<Game> games = new ArrayList<>(); // Cria uma lista dinâmica para armazenar os objetos Game.
        
        // Bloco try-with-resources para garantir que o BufferedReader seja fechado automaticamente.
        // Tenta ler o arquivo CSV.
        try (BufferedReader br = new BufferedReader(new FileReader("/tmp/games.csv"))) {
            String line; // Variável para armazenar cada linha lida do arquivo.
            boolean firstLine = true; // Flag para controlar a primeira linha (cabeçalho).
            
            // Loop que lê cada linha do arquivo até o final (linha != null).
            while ((line = br.readLine()) != null) {
                // Se for a primeira linha...
                if (firstLine) {
                    firstLine = false; // Desliga a flag.
                    continue; // Pula a iteração (ignora o cabeçalho).
                }
                // Bloco interno para tratar exceções de conversão ou parsing de linha.
                try {
                    games.add(new Game(line)); // Cria um novo objeto Game com a linha lida e adiciona à lista.
                } catch (Exception e) {
                    // Ignora linhas com problemas e imprime uma mensagem de erro no console de erro.
                    System.err.println("Erro ao processar linha: " + e.getMessage());
                }
            }
        // Captura a exceção de I/O (Input/Output), como arquivo não encontrado.
        } catch (IOException e) {
            System.err.println("Erro ao ler arquivo: " + e.getMessage());
            return; // Termina a execução do programa em caso de erro de leitura de arquivo.
        }
        
        // Ler IDs do pub.in e buscar jogos
        // Continua lendo inteiros da entrada padrão (pub.in) enquanto houver.
        while (sc.hasNextInt()) {
            int id = sc.nextInt(); // Lê o próximo ID.
            Game game = findGameById(games, id); // Busca o jogo correspondente na lista.
            
            // Se o jogo for encontrado...
            if (game != null) {
                System.out.println(game.toString()); // Imprime a representação formatada do jogo.
            } else {
                // Se não for encontrado...
                System.out.println("Jogo com ID " + id + " não encontrado."); // Imprime mensagem de não encontrado.
            }
        }
        
        sc.close(); // Fecha o objeto Scanner para liberar recursos.
    }
}