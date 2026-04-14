import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class weather {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);

        try {
            System.out.print("Enter Latitude: ");
            double lat = sc.nextDouble();
            if (lat < -90 || lat > 90) {
                     System.out.println("Invalid Latitude! Must be between -90 and 90.");
                     return; 
            }

            System.out.print("Enter Longitude: ");
            double lon = sc.nextDouble();
            if (lon < -180 || lon > 180) {
                    System.out.println("Invalid Longitude! Must be between -180 and 180.");
                    return; 
            }

            HttpClient client = HttpClient.newHttpClient();
            String geoUrl = "https://nominatim.openstreetmap.org/reverse?format=json"
                    + "&lat=" + lat + "&lon=" + lon;

            HttpRequest geoRequest = HttpRequest.newBuilder().uri(URI.create(geoUrl)).header("User-Agent", "JavaWeatherApp").GET().build();

            HttpResponse<String> geoResponse =client.send(geoRequest, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));

            String geoBody = geoResponse.body();

            String location = geoBody.contains("display_name")? geoBody.split("\"display_name\":\"")[1].split("\"")[0]: "Unknown Location";
            location = location.replaceAll("[^\\x00-\\x7F]", "");

            String weatherUrl = "https://api.open-meteo.com/v1/forecast?latitude="+ lat + "&longitude=" + lon + "&current_weather=true&hourly=relativehumidity_2m";

            HttpRequest weatherRequest = HttpRequest.newBuilder().uri(URI.create(weatherUrl)).GET().build();

            HttpResponse<String> weatherResponse =client.send(weatherRequest, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));

            String weatherBody = weatherResponse.body();

            String current = weatherBody.split("\"current_weather\":\\{")[1].split("\\}")[0];

            String time = current.split("\"time\":\"")[1].split("\"")[0];
            String temp = current.split("\"temperature\":")[1].split(",")[0];
            String wind = current.split("\"windspeed\":")[1].split(",")[0];
            String windDir = current.split("\"winddirection\":")[1].split(",")[0];
            String humidity = weatherBody.split("\"relativehumidity_2m\":\\[")[1].split(",")[0];
            String code = current.split("\"weathercode\":")[1].split(",")[0];

            System.out.println("Location     : " + location);
            System.out.println("Time         : " + time);
            System.out.println("Temperature  : " + temp + " °C");
            System.out.println("Wind Speed   : " + wind + " km/h");
            System.out.println("Wind Dir     : " + windDir + "°");
            System.out.println("Humidity     : " + humidity + " %");
            System.out.println("Weather Code : " + code);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            sc.close();
        }
    }
}