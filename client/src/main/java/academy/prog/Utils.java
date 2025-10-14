package academy.prog;
/*
    /add - POST(json) -> list
    /get?from=x - GET(json[])
 */

import com.google.gson.Gson;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class Utils {
    private static final String URL = "http://localhost:8080/chat";

    public static int sendMessage(Message message) throws IOException {
        URL obj = new URL(getURL() + "/add");
        HttpURLConnection conn = (HttpURLConnection) obj.openConnection();
        conn.setDoOutput(true);
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");

        String json = new Gson().toJson(message);
        try (OutputStream os = conn.getOutputStream()) {
            os.write(json.getBytes("UTF-8"));
        }

        return conn.getResponseCode();
    }

    public static InputStream getMessages(int from) throws IOException {
        URL obj = new URL(getURL() + "/get?from=" + from);
        HttpURLConnection conn = (HttpURLConnection) obj.openConnection();
        return conn.getInputStream();
    }

    public static String getURL() {
        return URL;
    }
}
