package weatherGui;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class weatherUtils {

        //done
        public String [] intWeatherVals = {"precipitationProbability", "cloudCover" , "relativeHumidity"};
//
        public String [] floatWeatherVals = {"rain", "snow", "showers", "apparentTemperature", "temperature", "dewPoint", "windSpeed", "totalPrecipitation", "visibility", "snowDepth" };

        String responseString = null;

        


        
        // Like this float[] rainValues = extractFloatArray("rain", responseString);
        //int globalIndex = 0;
//for (int day = 0; day < 7; day++) {
  //  for (int hour = 0; hour < 24; hour++) {
    //    forecast.days[day].hours[hour].rain = rainValues[globalIndex];
      //  forecast.days[day].hours[hour].snow = snowValues[globalIndex];
        // forecast.days[day].hours[hour].temperature = tempValues[globalIndex];
        // globalIndex++;
        //
        //
        //

        public void populateFloatWeatherValues (String responseString, String weatherFloat, weeklyForecast forecast){
                float[] populatedData = pullFloatArray(weatherFloat, responseString);
                int week = Math.min(populatedData.length, 7*24);

                for (int i = 0; i < week; i++) {
                    int day = i / 24;
                    int hour = i % 24;
                    hourlyForecast timeSlot = forecast.days[day].hours[hour];
                
                switch (weatherFloat){
                        case "rain" -> timeSlot.rain = populatedData[i];
                        case "snow" -> timeSlot.snow = populatedData[i];
                        case "showers" -> timeSlot.showers = populatedData[i];
                        case "apparentTemperature" -> timeSlot.apparentTemperature = populatedData[i];
                        case "temperature" -> timeSlot.temperature = populatedData[i];
                        case "dewPoint" -> timeSlot.dewPoint = populatedData[i];
                        case "windSpeed" -> timeSlot.windSpeed = populatedData[i];
                        case "totalPrecipitation" -> timeSlot.totalPrecipitation = populatedData[i];
                        case "snowDepth" -> timeSlot.snowDepth = populatedData[i];
                        default -> {}
                        }
                }
                
        }

        public void populateIntWeatherValues (String responseString, String weatherInt, weeklyForecast forecast){
                int[] populatedData = pullIntArray(weatherInt, responseString);
                int week = Math.min(populatedData.length, 7*24);

                for (int i = 0; i < week; i++) {
                    int day = i / 24;
                    int hour = i % 24;
                    hourlyForecast timeSlot = forecast.days[day].hours[hour];
                
                switch (weatherInt){
                        case "precipitationProbabilty" -> timeSlot.precipitationProbability = populatedData[i];
                        case "cloudCover" -> timeSlot.cloudCover = populatedData[i];
                        case "relativeHumidity" -> timeSlot.relativeHumidity = populatedData[i];
                        default -> {}
                        }
                }
                
        }


        //Get current date
        public String weatherChecker(Float latitude, Float longitude)throws IOException,InterruptedException {
                HttpClient weatherClient = HttpClient.newBuilder()
                           .followRedirects(HttpClient.Redirect.NORMAL)
                           .build();


//pull diifferent parameters and the end user can decide what they want to see via the gui 

        HttpRequest request = HttpRequest.newBuilder()
               .uri(URI.create("https://api.open-meteo.com/v1/forecast?latitude=" + latitude 
                                 + "&longitude=" + longitude 
                                 + "&daily=temperature_2m_max,daylight_duration"
                                  + "&hourly=relative_humidity_2m,dew_point_2m,temperature_2m,apparent_temperature,precipitation_probability,snow_depth,precipitation,rain,showers,snowfall,cloud_cover,visibility,wind_speed_80m,temperature_80m"
                                 + "&current=precipitation,rain,showers,snowfall"
                                 + "&timezone=America%2FNew_York"
                                 + "&wind_speed_unit=mph"
                                 + "&temperature_unit=fahrenheit"
                                + "&precipitation_unit=inch"))
                .header("User-Agent", "Currently Unnamed Weather App, created for learning (antoniodebono7@protonmail.com)")
                .GET()
                .build();

                HttpResponse<String> response = weatherClient.send(request,HttpResponse.BodyHandlers.ofString());

               //https://api.open-meteo.com/v1/forecast?latitude=" + latitude +  "&longitude=" + longitude &daily=temperature_2m_max,daylight_duration&hourly=relative_humidity_2m,dew_point_2m,temperature_2m,apparent_temperature,precipitation_probability,snow_depth,precipitation,cloud_cover,visibility,wind_speed_80m,temperature_80m&current=precipitation,rain,showers,snowfall&timezone=America%2FNew_York&wind_speed_unit=mph&temperature_unit=fahrenheit&precipitation_unit=inch 
                    //Send request and get response
                   
 

                    //Print response status code and body
                    System.err.println("Status code: " + response.statusCode());
                    System.out.println("Response: " + response.body());
                     responseString = response.body();

                        //grab dates 
                        return response.body(); 
                }

                    //check first day of week
                
       public String getResponseString(){
                return responseString;
       }

     // figure out how to take location from entry box in ui, maybe a dropdown menu with a search box where the user can type their city and click on it?
     //Read more into scenebuilder logic 

     //Find some pictures to depict the weather conditions 

        //timezone,preciptitation, showers, snow depth, visibility,

        //RETURN POINT: Next, sort the weather json into more manageable data sets. 
        //TODO: TEST API CALLS IN MAIN, ORGANIZE WEATHER RESPONSE, COMPILE TO EXE

    }


    
