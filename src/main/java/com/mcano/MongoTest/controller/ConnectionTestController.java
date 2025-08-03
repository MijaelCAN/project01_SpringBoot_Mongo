package com.mcano.MongoTest.controller;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoClients;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/debug")
public class ConnectionTestController {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Value("${spring.data.mongodb.uri}")
    private String mongoUri;

    @GetMapping("/test-direct-connection")
    public Map<String, Object> testDirectConnection() {
        Map<String, Object> result = new HashMap<>();

        try {
            // Test 1: Conexión directa usando la URI
            result.put("testing_uri", mongoUri.replaceAll("://[^@]+@", "://***:***@"));

            MongoClient directClient = MongoClients.create(mongoUri);
            MongoDatabase database = directClient.getDatabase("sample_mflix");

            // Test básico de conexión
            var collections = database.listCollectionNames();
            long collectionCount = 0;
            for (String collection : collections) {
                collectionCount++;
                if (collectionCount > 5) break; // Solo contar las primeras 5
            }

            result.put("direct_connection_status", "✅ SUCCESS");
            result.put("direct_connection_collections", collectionCount);
            result.put("database_name", database.getName());

            // Cerrar conexión directa
            directClient.close();

        } catch (Exception e) {
            result.put("direct_connection_status", "❌ FAILED");
            result.put("direct_connection_error", e.getMessage());
            result.put("error_type", e.getClass().getSimpleName());
        }

        // Test 2: Conexión a través de Spring MongoTemplate
        try {
            String currentDbName = mongoTemplate.getDb().getName();
            var collections = mongoTemplate.getCollectionNames();

            result.put("spring_connection_status", "✅ SUCCESS");
            result.put("spring_database_name", currentDbName);
            result.put("spring_collections_count", collections.size());

        } catch (Exception e) {
            result.put("spring_connection_status", "❌ FAILED");
            result.put("spring_connection_error", e.getMessage());
            result.put("spring_error_type", e.getClass().getSimpleName());
        }

        return result;
    }

    @GetMapping("/test-movies-collection")
    public Map<String, Object> testMoviesCollection() {
        Map<String, Object> result = new HashMap<>();

        try {
            // Intentar acceder directamente a la colección movies
            long movieCount = mongoTemplate.getCollection("movies").countDocuments();
            result.put("status", "✅ SUCCESS");
            result.put("movies_count", movieCount);
            result.put("message", "Acceso exitoso a la colección movies");

        } catch (Exception e) {
            result.put("status", "❌ FAILED");
            result.put("error", e.getMessage());
            result.put("error_type", e.getClass().getSimpleName());

            // Intentar listar todas las colecciones disponibles
            try {
                var collections = mongoTemplate.getCollectionNames();
                result.put("available_collections", collections);
            } catch (Exception ex) {
                result.put("collections_error", ex.getMessage());
            }
        }

        return result;
    }

    @GetMapping("/validate-connection-string")
    public Map<String, Object> validateConnectionString() {
        Map<String, Object> result = new HashMap<>();

        // Validar formato de la URI
        if (mongoUri.startsWith("mongodb+srv://")) {
            result.put("protocol", "✅ mongodb+srv (Atlas)");
        } else if (mongoUri.startsWith("mongodb://")) {
            result.put("protocol", "⚠️ mongodb (estándar)");
        } else {
            result.put("protocol", "❌ Protocolo inválido");
        }

        // Verificar componentes de la URI
        if (mongoUri.contains("@prod-aws-test.sf6ehus.mongodb.net")) {
            result.put("host", "✅ Atlas host correcto");
        } else {
            result.put("host", "❌ Host incorrecto");
        }

        if (mongoUri.contains("/sample_mflix")) {
            result.put("database", "✅ Base de datos especificada");
        } else {
            result.put("database", "❌ Base de datos no especificada");
        }

        if (mongoUri.contains("retryWrites=true")) {
            result.put("retry_writes", "✅ Configurado");
        }

        // Verificar credenciales (sin mostrarlas)
        if (mongoUri.contains("mcano:") && mongoUri.contains("@")) {
            result.put("credentials", "✅ Usuario configurado");
        } else {
            result.put("credentials", "❌ Credenciales faltantes");
        }

        return result;
    }
}