package org.example.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class PokemonDAO {
    private final MongoCollection<Document> collection;

    public PokemonDAO(MongoDatabase db) {
        this.collection = db.getCollection("pokemons");
    }

    // Inserción directa (Punto 1)
    public void inserirDirecto(String nome, List<String> tipos, int nivel, List<String> habilidades, Object idAdestrador) {
        Document doc = new Document("nome", nome)
                .append("tipo", tipos)
                .append("nivel", nivel)
                .append("habilidades", habilidades)
                .append("id_adestrador", idAdestrador);
        collection.insertOne(doc);
        System.out.println("Pokemon inserido directamente: " + nome);
    }

    // Inserción vía JSON (Punto 2)
    public void importarDesdeJSON(String rutaArquivo, Object idAdestrador) {
        try {
            String contido = new String(Files.readAllBytes(Paths.get(rutaArquivo)));
            Document doc = Document.parse(contido);
            doc.append("id_adestrador", idAdestrador);
            collection.insertOne(doc);
            System.out.println("Pokemon importado desde JSON correctamente.");
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo JSON: " + e.getMessage());
        }
    }

    // Método para ler datos
    public void lerTodo() {
        System.out.println("\n--- LISTAXE DE POKEMONS NA BD ---");
        for (Document d : collection.find()) {
            System.out.println(d.toJson());
        }
    }
}
