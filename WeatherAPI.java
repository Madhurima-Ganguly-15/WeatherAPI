package com.input;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class WeatherAPI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // --- User Input ---
            System.out.print("Enter city name: ");
            String city = sc.nextLine();

            System.out.print("Enter your OpenWeatherMap API key: ");
            String apiKey = sc.nextLine();

            // --- Build API URL ---
            String urlString = "https://api.openweathermap.org/data/2.5/weather?q=" 
                                + city + "&appid=" + apiKey + "&units=metric";

            // --- Make HTTP GET Request ---
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            // --- Check for Unauthorized Access ---
            if (conn.getResponseCode() == 401) {
                System.out.println("❌ Error 401: Unauthorized. Check your API key!");
                return;
            }

            // --- Read Response ---
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {
                response.append(line);
            }
            in.close();

            // --- Extract Values from JSON Response ---
            String json = response.toString();
            String temp = json.split("\"temp\":")[1].split(",")[0];
            String humidity = json.split("\"humidity\":")[1].split(",")[0];
            String weather = json.split("\"description\":\"")[1].split("\"")[0];

            // --- Display Weather Report ---
            System.out.println("\n🌍 Weather Report for " + city + ":");
            System.out.println("----------------------------");
            System.out.println("Temperature : " + temp + " °C");
            System.out.println("Condition   : " + weather);
            System.out.println("Humidity    : " + humidity + " %");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}

// use this API KEY to run the code = 13cfe593693d334d2f2ec8e7a0037152
//


