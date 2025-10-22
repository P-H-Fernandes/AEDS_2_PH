import java.util.*;
import java.io.*;

public class Game {
    // Atributos da classe
    private int id;
    private String name;
    private String releaseDate;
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
    
    // Construtor que recebe uma linha CSV
    public Game(String csvLine) {
        String[] fields = splitCSVLine(csvLine);
        
        this.id = Integer.parseInt(fields[0]);
        this.name = fields[1];
        this.releaseDate = fields[2];
        this.estimatedOwners = Integer.parseInt(fields[3]);
        this.price = Float.parseFloat(fields[4]);
        
        // Processar arrays corretamente
        this.supportedLanguages = processArray(fields[5]);
        this.metacriticScore = Integer.parseInt(fields[6]);
        this.userScore = Float.parseFloat(fields[7]);
        this.achievements = Integer.parseInt(fields[8]);
        this.publishers = processArray(fields[9]);
        this.developers = processArray(fields[10]);
        this.categories = processArray(fields[11]);
        this.genres = processArray(fields[12]);
        this.tags = processArray(fields[13]);
    }
    
    // Método para processar arrays - VERSÃO CORRIGIDA
    private String[] processArray(String field) {
    if (field == null || field.trim().isEmpty()) {
        return new String[0];
    }
    
    // Remove caracteres um por um
    String cleaned = field;
    cleaned = cleaned.replace("[", "");
    cleaned = cleaned.replace("]", "");
    cleaned = cleaned.replace("'", "");
    cleaned = cleaned.replace(String.valueOf('"'), "");
    cleaned = cleaned.trim();
    
    String[] result = cleaned.split(",");
    
    // Remove espaços extras de cada elemento
    for (int i = 0; i < result.length; i++) {
        result[i] = result[i].trim();
    }
    
    return result;
}
    
    // Método para separar linha CSV respeitando aspas
    private String[] splitCSVLine(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder currentField = new StringBuilder();
        boolean insideQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                insideQuotes = !insideQuotes;
            } else if (c == ',' && !insideQuotes) {
                fields.add(currentField.toString().trim());
                currentField = new StringBuilder();
            } else {
                currentField.append(c);
            }
        }
        fields.add(currentField.toString().trim());
        return fields.toArray(new String[0]);
    }
    
    // Método para converter array em string formatada
    private String arrayToString(String[] array) {
        if (array == null || array.length == 0) {
            return "[]";
        }
        
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < array.length; i++) {
            sb.append(array[i]);
            if (i < array.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
    
    // Método toString para formatar a saída conforme o exemplo
    @Override
    public String toString() {
        return String.format("=> %d ## %s ## %s ## %d ## %.2f ## %s ## %d ## %.1f ## %d ## %s ## %s ## %s ## %s ## %s ##",
            this.id,
            this.name,
            this.releaseDate,
            this.estimatedOwners,
            this.price,
            arrayToString(this.supportedLanguages),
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
    
    // Método para buscar jogo por ID
    public static Game findGameById(List<Game> games, int targetId) {
        for (Game game : games) {
            if (game.id == targetId) {
                return game;
            }
        }
        return null; // Não encontrado
    }
    
    // Método main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Game> games = new ArrayList<>();
        
        // Ler arquivo CSV da pasta /tmp
        try (BufferedReader br = new BufferedReader(new FileReader("/tmp/games.csv"))) {
            String line;
            boolean firstLine = true;
            
            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    firstLine = false; // Pula cabeçalho
                    continue;
                }
                try {
                    games.add(new Game(line));
                } catch (Exception e) {
                    // Ignora linhas com problemas
                    System.err.println("Erro ao processar linha: " + e.getMessage());
                }
            }
        
            
        } catch (IOException e) {
            System.err.println("Erro ao ler arquivo: " + e.getMessage());
            return;
        }
        
        // Ler IDs do pub.in e buscar jogos
        while (sc.hasNextInt()) {
            int id = sc.nextInt();
            Game game = findGameById(games, id);
            
            if (game != null) {
                System.out.println(game.toString());
            } else {
                System.out.println("Jogo com ID " + id + " não encontrado.");
            }
        }
        
        sc.close();
    }
}