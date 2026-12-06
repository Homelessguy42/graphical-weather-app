package weatherGui;

import javafx.geometry.Rectangle2D;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Locale;
import weatherGui.geocoderUtils;
import weatherGui.weatherUtils;
import weatherGui.weeklyForecast;


public class Main extends Application {

    private static final  appUtils deliverForecast = new appUtils();

    @Override


    public void start(Stage primaryStage) throws Exception{
        Parent root = FXMLLoader.load(getClass().getResource("weatherGui.fxml"));
        primaryStage.setTitle("Weather App");
        primaryStage.setScene(new Scene(root, 1280, 720));

        String weekDays[] = appUtils.getWeekDays(LocalDate.now(), Locale.US);
        appUtils.swapDayElementByID(root, "day", weekDays);
        System.out.println("Days labeled successfully");
        primaryStage.setResizable(true);
        primaryStage.show();

        appUtils.lockWindowedSize(primaryStage);
        Platform.runLater(() -> appUtils.lockWindowedSize(primaryStage));
        
        primaryStage.maximizedProperty().addListener((obs, wasMax, isMax) -> {
            if (isMax){
                appUtils.unlockWindowBounds(primaryStage);
                Rectangle2D bounds = Screen.getPrimary().getVisualBounds();
                primaryStage.setX(bounds.getMinX());
                primaryStage.setY(bounds.getMinY());
                primaryStage.setWidth(bounds.getWidth());
                primaryStage.setHeight(bounds.getHeight());

            } else {
               Platform.runLater(() -> appUtils.lockWindowedSize(primaryStage));
            }
        });
    }


    public static void main(String[] args) throws IOException, InterruptedException{
        System.out.println("Starting program");

        //Fix this naming scheme
        geocoderUtils parser = new geocoderUtils();
        weatherUtils checkWeather = new weatherUtils();
        weeklyForecast weeklyWeather = new weeklyForecast();
        appUtils toolSet = new appUtils();
        deliverForecast.currentForecast = weeklyWeather;
        
        



        String city = "Taylor";
        String state = "Michigan";
        String zipCode = "48180";
        String safeCity = URLEncoder.encode(city, StandardCharsets.UTF_8);
        String safeState = URLEncoder.encode(state, StandardCharsets.UTF_8);
        String safeZip = URLEncoder.encode(zipCode, StandardCharsets.UTF_8);
        
        String unformattedResponse = parser.coordinateGrabber(safeCity, safeState, safeZip);

        parser.coordinateParser(unformattedResponse);

        Float responseLat = parser.getLat();
        Float responseLong = parser.getLong();
        

        
        System.out.println("Latitude is " + responseLat + " and " + " the Longitude is " + responseLong);

        //change this name too
        checkWeather.weatherChecker(responseLat, responseLong);
        String responseString  =  checkWeather.getResponseString();


        float[] rainValues = toolSet.pullFloatArray("rain",responseString);
        System.out.println( "RAIN VALUES:" + Arrays.toString(rainValues));

        System.out.println(responseString);

        toolSet.dateGrabber(responseString);

        for (String param : checkWeather.floatWeatherVals){
            float [] values = toolSet.pullFloatArray(param, responseString);
            
        }

        //System.out.println("Day 1, Hour 0 Rain: " + weeklyWeather.days[0].hours[0].rain + " in");
       //System.out.println("Day 1, Hour 1 Rain: " + weeklyWeather.days[0].hours[3].rain + " in");

        System.out.println("Program finished");

        launch(args);
    }
}