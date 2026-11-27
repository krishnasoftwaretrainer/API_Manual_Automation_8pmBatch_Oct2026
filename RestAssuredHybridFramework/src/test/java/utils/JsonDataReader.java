package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonDataReader {

    private static final ObjectMapper mapper = new ObjectMapper();

    private static JsonNode root;

    // Load testdata.json from src/test/resources
    static {
        try (InputStream input = JsonDataReader.class
                .getClassLoader()
                .getResourceAsStream("testdata.json")) {

            if (input == null) {
                throw new RuntimeException(
                        "testdata.json not found in src/test/resources");
            }

            root = mapper.readTree(input);

            if (root == null || !root.isObject()) {
                throw new RuntimeException(
                        "Invalid testdata.json: Root must be a JSON object");
            }

        } catch (IOException e) {
            throw new RuntimeException(
                    "Unable to read testdata.json", e);
        }
    }

    // Read POST or PUT request body
    public static JsonNode getRequestBody(String key) {

        JsonNode node = root.get(key);

        if (node == null || !node.isObject()) {
            throw new IllegalArgumentException(
                    "Request data not found or invalid for key: " + key);
        }

        return node;
    }

    // Read employee IDs from JSON array
    public static List<Integer> getEmployeeIds() {

        JsonNode node = root.get("employeeIds");

        if (node == null || !node.isArray()) {
            throw new IllegalArgumentException(
                    "employeeIds array not found in testdata.json");
        }

        for (JsonNode id : node) {
            if (!id.isIntegralNumber() || !id.canConvertToInt()) {
                throw new IllegalArgumentException(
                        "Invalid employee ID in testdata.json: " + id);
            }
        }

        return mapper.convertValue(
                node,
                new TypeReference<List<Integer>>() {}
        );
    }
}


