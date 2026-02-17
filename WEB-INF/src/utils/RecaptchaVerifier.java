package utils;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import javax.json.Json;
import javax.json.JsonObject;
import javax.json.JsonReader;

public class RecaptchaVerifier {
    private static final String secretKey = "6LcdUaAqAAAAADvm673Rr5iynvDKrA9eaJFP9eLA";
    private static final String target_url = "https://www.google.com/recaptcha/api/siteverify";

    @SuppressWarnings("deprecation")
    public static Boolean verify(String recaptchaResponse) {
        try {
            URL url = new URL(target_url + "?secret=" + secretKey + "&response=" + recaptchaResponse);

            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestProperty("content-type", "application/x-www-form-urlencoded");
            httpURLConnection.connect();

            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
            dataOutputStream.flush();
            dataOutputStream.close();

            if (httpURLConnection.getResponseCode() == HttpURLConnection.HTTP_OK) {
                InputStream inputStream = httpURLConnection.getInputStream();
                JsonReader jsonReader = Json.createReader(inputStream);
                JsonObject jsonObject = jsonReader.readObject();
                if (jsonObject.getBoolean("success")) {
                    return true;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}