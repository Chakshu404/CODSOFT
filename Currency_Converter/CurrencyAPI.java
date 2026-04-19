import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class CurrencyAPI {

    public static double getRate(String from, String to) {
        try {
            String urlStr = "https://api.exchangerate-api.com/v4/latest/" + from;
            URL url = new URL(urlStr);

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream())
            );

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            String json = response.toString();

            // Simple parsing (not perfect but works for beginners)
            String search = "\"" + to + "\":";
            int index = json.indexOf(search);

            if (index == -1) return -1;

            int start = index + search.length();
            int end = json.indexOf(",", start);

            return Double.parseDouble(json.substring(start, end));

        } catch (Exception e) {
            System.out.println("Error fetching API!");
            return -1;
        }
    }
}
