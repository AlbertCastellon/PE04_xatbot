import java.net.URL;
import java.util.Scanner;
import java.net.MalformedURLException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;

public class PE04_xatbot {

    public static String consult(String prompt){

        String urlString = "https://api.openai.com/v1/chat/completions";
        final String API_KEY = "api_key";
        String modelo = "gpt-3.5-turbo";
        try {
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Authorization", "Bearer " + API_KEY);
            connection.setRequestProperty("Content-Type", "application/json");
            String cuerpo = "{\"model\": \"" + modelo + "\", \"messages\": [{\"role\": \"user\", \"content\": \"" + prompt + "\"}]}";
            connection.setDoOutput(true);
            OutputStreamWriter escritor = new OutputStreamWriter(connection.getOutputStream());
            escritor.write(cuerpo);
            escritor.flush();
            escritor.close();

            BufferedReader lector = new BufferedReader(new InputStreamReader(connection.getInputStream()));

            String linea;
            StringBuffer sr = new StringBuffer();

            while((linea = lector.readLine()) != null){
                sr.append(linea);
            }
            lector.close();

            String finalAnswer = extractJSON(sr.toString());
            return finalAnswer;

        }catch (MalformedURLException e){
            System.out.println("Error link");
            return null;
        }catch (IOException e) {
            System.out.println("Error conexión: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
        


    }

    public static String extractJSON(String json) {
        int start = json.indexOf("content") + 11;
        int end = json.indexOf("\"", start);
        return json.substring(start, end);
    }

    public static void main(String[] args) {

        Scanner escaner = new Scanner(System.in);
        System.out.println("ChatGPT en Java — escribe 'salir' para terminar.\n");
        boolean conversation = true;
        while (conversation) {
            System.out.print("Tú: ");
            String input = escaner.nextLine();
            if (!input.equalsIgnoreCase("salir")){
                String respuesta = consult(input);
                System.out.println("Bot: " + respuesta + "\n");
            }else{
                conversation = false;
            }

  
        }

        escaner.close();
        System.out.println("¡Conversación terminada!");
    }
}
