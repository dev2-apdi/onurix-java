//Para este codigo se uso jdk 11

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class SendWhatsAppWithoutTemplate {

    public static void main(String[] args) {
        String apiUrl = "https://www.onurix.com/api/v1/whatsapp/send/no-template";
        String apiKey = "AQUI_SU_SECRET_KEY"; // Replace with your actual API key
        String client = "AQUI_SU_CLIENT_ID"; // Replace with your actual client ID
        String phoneSenderId = "AQUI_EL_ID_DEL_NUMERO_DE_TELEFONO_REMITENTE"; // Replace with your phone sender meta ID

        try {
            // Construct the URL with query parameters
            String fullUrl = apiUrl + "?key=" + apiKey + "&client=" + client + "&phone-sender-id=" + phoneSenderId;
            URL url = new URL(fullUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            // Set the request method to POST
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            // ✅ JSON payload usando text block (Java 15+)
            String jsonInputString = """
            {
                "phone": "AQUI_EL_TELEFONO_DESTINO",
                "message": {
                    "type": "text",
                    "value": "AQUI_EL_MENSAJE"
                }
            }
            """;

            // Para enviar un archivo, quite los comentarios de este bloque. Tipos: "image", "document", "video" o "audio".
            // - link: o "meta_media_id" con el ID de un archivo ya subido a Meta, nunca ambos
            // - filename: solo para "document", donde es obligatorio
            // - caption: opcional, hasta 1024 caracteres. No aplica a "audio"
            // jsonInputString = """
            // {
            //     "phone": "AQUI_EL_TELEFONO_DESTINO",
            //     "message": {
            //         "type": "document",
            //         "value": {
            //             "link": "AQUI_URL_HTTPS_PUBLICA_DEL_ARCHIVO",
            //             "filename": "AQUI_NOMBRE_DEL_ARCHIVO.pdf",
            //             "caption": "AQUI_TEXTO_QUE_ACOMPANA_AL_ARCHIVO"
            //         }
            //     }
            // }
            // """;

            // Write the JSON data to the request body
            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }

            // Get the response code
            int responseCode = conn.getResponseCode();
            System.out.println("Response Code: " + responseCode);

            // Read the response
            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    response.append(line.trim());
                }
                System.out.println("Response Body: " + response);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}