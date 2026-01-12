package org.example;

import org.example.connection.MongoDBConnection;
import org.example.dao.PokemonDAO;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        // 1. Obtener la conexión a través de nuestra clase de utilidad
        // Si usas una MV, recuerda cambiar la IP en MongoDBConnection.java
        MongoDatabase database = MongoDBConnection.getDatabase();

        if (database == null) {
            System.err.println("Non se puido establecer a conexión. Revisa a túa MV ou servidor.");
            return;
        }

        // 2. Instanciar el DAO (Data Access Object)
        PokemonDAO pokemonDAO = new PokemonDAO(database);

        try {
            System.out.println("Iniciando práctica de MongoDB...");

            // --- SECCIÓN A: CREACIÓN DE ADESTRADORES (Para ter referencias) ---

            // Caso 1: Adestrador con ObjectID (Automático de MongoDB)
            Document adestrador1 = new Document("nome", "Ash Ketchum")
                    .append("idade", 10)
                    .append("cidade", "Pueblo Paleta");

            database.getCollection("adestradores").insertOne(adestrador1);
            ObjectId idAsh = adestrador1.getObjectId("_id"); // Recuperamos o ObjectID xerado
            System.out.println("Adestrador creado con ObjectID: " + idAsh);

            // Caso 2: Adestrador con ID Manual (Referencia normal/String)
            String idMistyManual = "AD-002-MISTY";
            Document adestrador2 = new Document("_id", idMistyManual)
                    .append("nome", "Misty")
                    .append("idade", 12)
                    .append("cidade", "Ciudad Celeste");

            database.getCollection("adestradores").insertOne(adestrador2);
            System.out.println("Adestrador creado con ID Manual: " + idMistyManual);


            // --- SECCIÓN B: INSERCIÓN DE POKEMONS ---

            // 1. Inserción Directa (Usando o ObjectID de Ash)
            System.out.println("\nExecutando inserción directa...");
            pokemonDAO.inserirDirecto(
                    "Pikachu",
                    Arrays.asList("Eléctrico"),
                    25,
                    Arrays.asList("Impactrueno", "Ataque Rápido"),
                    idAsh
            );

            // 2. Inserción por JSON (Usando a referencia normal de Misty)
            // Asegúrate de que o arquivo 'pokemon.json' estea na raíz do proxecto
            System.out.println("Executando inserción desde arquivo JSON...");
            pokemonDAO.importarDesdeJSON("pokemon.json", idMistyManual);


            // --- SECCIÓN C: LECTURA DE DATOS ---

            pokemonDAO.lerTodo();

        } catch (Exception e) {
            System.err.println("Ocorreu un erro durante a execución: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Pechar a conexión ao terminar
            MongoDBConnection.close();
            System.out.println("\nPrograma finalizado.");
        }
    }
}