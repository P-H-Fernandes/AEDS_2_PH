import java.util.*;
import java.io.*;

public class Game_1 {
    //Declaro os atributos da classe
    private int id;
    private String name;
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

    //Construtor que irá receber uma linha do CSV
    public Game_1(String csvLine) {
    //Aqui eu chamo o método que irá separar os campos da linha CSV
    //Criando um array de strings para armazenar os campos que recebe o retorno do método LeitordeLinha
    String [] campo = LeitordeLinha(csvLine);
    //Agora eu atribuo os valores do array aos atributos da classe
    //this se refere ao objeto atual da classe
    this.id= Integer.parseInt(campo[0]);
    this.name=campo[1];
    this.estimatedOwners= Integer.parseInt(campo[2]);
    this.price= Float.parseFloat(campo[3]);
    this.supportedLanguages= processaArray(campo[4]);
    this.metacriticScore= Integer.parseInt(campo[5]);
    this.userScore= Float.parseFloat(campo[6]);
    this.achievements= Integer.parseInt(campo[7]);
    this.publishers= processaArray(campo[8]);
    this.developers= processaArray(campo[9]);
    this.categories= processaArray(campo[10]);
    this.genres= processaArray(campo[11]);
    this.tags= processaArray(campo[12]);
}
    private String [] processaArray(String campo) {
    //Verifico se a string é nula ou vazia ( .trim() remove espaços em branco no início e no fim e .isEmpty() 
    //verifica se a string está vazia)
        if (campo == null || campo.trim().isEmpty()) {
        //Se for nula ou vazia, retorno um array vazio
            return new String[0];
    }

    //Removo os caracteres que não quero na string um por um
    String limpa = campo;
    // O replace substitui todas as ocorrências de um caractere ou sequência de caracteres por outro
    limpa = limpa.replace("]", "");
    limpa = limpa.replace("'", "");
    limpa = limpa.replace("[", "");
    // Chamamos o String.valueOf para garantir que estamos lidando com uma string porque o caractere " é especial em Java
    limpa = limpa.replace(String.valueOf('"'), "");
    limpa = limpa.trim(); // Remove espaços em branco no início e no fim

    String[] resultado = limpa.split(","); // Divido a string em um array usando a vírgula como separador

    //Removo os espaços extras de cada texto da string que já está separado por virgula
    for (int i = 0 ; i < resultado.length ; i++){
        resultado[i] = resultado[i].trim();
    }

}
    //Aqui vamos ler cada linha do CSV
    private String [] LeitordeLinha(String line){
       //Criamos uma lista pois não sabemos o numero de caracteres que pode ter a linha
        List < String > campo = new ArrayList<>();
        // Criamos uma StringBuilder que pode ser modificada e estanciamos ela
        StringBuilder campodivido = new StringBuilder();
        //Criação de uma variável booleeana que verifica se estamos lendo um campo com aspas
        boolean verifica_aspas = false;
        //Estrutura de reptição onde vamos percorrer por toda a linha
        for (int i = 0 ; i < line.length() ; i++){
            // Criamos uma variável tipo caractere onde recebe cada caractere da linha
            char c = line.charAt(i);
            /*Aqui verificamos se o caractere lido é uma aspas se for ele muda o estado para verdadeiro e 
            vai adicionando os caracteres e após ler a aspas de novo ele muda o estado para falso para entrar 
            no primeiro if onde coloca as palavras da linha que são separados por linha */
            if ( c == '"'){
                verifica_aspas = !verifica_aspas;
            /* Se não encontrar as aspas e as verificaaspas estiver falso 
             Finalizamos o campo atual, convertemos para String, removemos espaços e o adicionamos à lista.  */
            } else if ( c == ',' && !verifica_aspas){
                campo.add(campodivido.toString().trim());
                campodivido.setLength(0);
                // Se for qualquer outro caractere, ele faz parte do campo atual e é adicionado ao StringBuilder.
            } else {
                campodivido.append(c);
            }
        }
         // Adiciona o último campo à lista (pois ele não termina com uma vírgula).
        campo.add(campodivido.toString().trim());
        // Converte a List<String> para um array String[] e o retorna.
        return campo.toArray(new String[0]);

    }

}