package weatherGui;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.Parent;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;
import javafx.scene.control.Label;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javafx.scene.control.Labeled;
import javafx.scene.text.Text;

public final class appUtils {

    String currentDate = null;

        private int selectedDay = 0;
        private int selectedHour = 0;


        public weeklyForecast currentForecast;

    public static String[] getWeekDays(LocalDate weekStart, Locale locale){
        String[] weekDays = new String[7];
        for (int i = 0; i < 7; i++) {
            DayOfWeek day = weekStart.plusDays(i).getDayOfWeek();
            String shortName = day.getDisplayName(TextStyle.SHORT, locale);
            weekDays[i] = shortName;
            System.out.println(shortName);            
        }
        return weekDays;
    }

    public static void lockWindowedSize(Stage stage){
        double w  = stage.getWidth();
        double h = stage.getHeight();
        stage.setMinWidth(w);
        stage.setMaxWidth(w);
        stage.setMinHeight(h);
        stage.setMaxHeight(h);
    }

    public static void unlockWindowBounds (Stage stage){
        stage.setMinWidth(0);
        stage.setMaxWidth(Double.MAX_VALUE);
        stage.setMinHeight(0);
        stage.setMaxHeight(Double.MAX_VALUE);
    }

 
    public static void swapDayElementByID(Parent root, String fxId, String [] weekDays){
        
        
         for (int i = 0; i < weekDays.length; i++) {
            String idSelector = fxId.startsWith("#") ? fxId  : "#" + fxId; 
            String selector = idSelector + (i + 1);
            Node node = root.lookup(selector);
            if (node instanceof Label lbl){
                lbl.setText(weekDays[i]);   
            }
        }
    }

    private void insertNodeText(Parent root, String selector, String text){
        Node node = root.lookup(selector);
        if (node instanceof Labeled labeledNode){
            labeledNode.setText(text);

        } else if (node instanceof Text textNode){
            textNode.setText(text);
        }

    }

public String dateGrabber(String responseString){
                String regex = "\"?daily\"?\\s*:\\s*\\{\\s*\"time\"\\s*:\\s*\\[\\s*\"(\\d{4}-\\d{2}-\\d{2})\"";
                Matcher matcher = Pattern.compile(regex).matcher(responseString);
                 currentDate = null;
                if (matcher.find()){
                         currentDate = matcher.group(1);
                        System.out.println("This weekly starts on " + currentDate);
                }
                return currentDate;
        }

        public int [] pullIntArray ( String apiParam, String responseString){
                 String regex  = "\"?" + apiParam +"\"?\\s*:\\s*\\[\\s*([^\\]]+)\\]";

                  Matcher matcher = Pattern.compile(regex).matcher(responseString);

                  if (matcher.find()){

                        String[] rawValues = matcher.group(1).split("\\s*,\\s*");
                        int [] values = new int[rawValues.length];
                        for (int i = 0; i < rawValues.length; i++) {
                            values [i] = Integer.parseInt(rawValues[i]);
                        }
                        return values;

                  }
                  return new int[0];
                }

        public void  intParamCycle (String [] paramArray, String inputResponseString){

                for (int i = 0; i < paramArray.length; i++){
                       int [] intResults = pullIntArray( paramArray[i], inputResponseString);

                        }                 
                }


//pass parameter to get weather data on it
        public float[] pullFloatArray(String apiParam, String responseString){
                String regex  = "\"?" + apiParam +"\"?\\s*:\\s*\\[\\s*([^\\]]+)\\]";

                  Matcher matcher = Pattern.compile(regex).matcher(responseString);

                  if (matcher.find()){

                        String[] rawValues = matcher.group(1).split("\\s*,\\s*");
                        float [] values = new float[rawValues.length];
                        for (int i = 0; i < rawValues.length; i++) {
                            values [i] = Float.parseFloat(rawValues[i]);
                        }
                        return values;

                  }
                  return new float[0];
        }



        //  An implementation of a dynamic field mapper for working with floats
        private float floatMetricFieldMapper(String param, hourlyForecast timeSlot ){
            return switch (param){
              case "rain" -> timeSlot.rain;
              case "snow" -> timeSlot.snow;
              case "showers" -> timeSlot.showers;
              case "apparentTemperature" -> timeSlot.apparentTemperature;
              case "temperature" -> timeSlot.temperature;
              case "dewPoint" -> timeSlot.dewPoint;
              case "windspeed" -> timeSlot.windSpeed;
              case "totalPrecipitation" -> timeSlot.totalPrecipitation;
              case "visbility" -> timeSlot.visibility;
              case "snowDepth" -> timeSlot.snowDepth;
              default ->Float.NaN;
            };
        }

        // Another implementation of a dynamic field mapper for wokring with int values


        private int intMetricFieldMapper(String  param, hourlyForecast timeSlot){
            return switch (param){
                case "precipitationProbability" -> timeSlot.precipitationProbability;
                case "cloudCover" -> timeSlot.cloudCover;
                case "relativeHumidity" -> timeSlot.relativeHumidity;
                default -> 0;
            };
        }



        public void insertHourlyWeatherInfo(int day, int hour, String [] floatWeatherParams, String [] intWeatherParams, Parent root){
                selectedDay = Math.max(0, Math.min(6, day));
                selectedHour = Math.max(0, Math.min(23, hour));

                hourlyForecast timeSlot = currentForecast.days[selectedDay].hours[selectedHour];

                for(int i = 0; i < floatWeatherParams.length; i++){
                    String param = floatWeatherParams[i];
                    String targetId = "#" + floatWeatherParams[i] + "Data";

                    Float value = floatMetricFieldMapper(param, timeSlot);

                    insertNodeText(root, targetId, Float.toString(value));
                }

                for (int i = 0; i < intWeatherParams.length; i++){
                    String param = intWeatherParams[i];
                    String targetId = "#" + intWeatherParams[i] + "Data";

                    int value = intMetricFieldMapper(param, timeSlot);

                    insertNodeText(root, targetId, Integer.toString(value));
                }

        

/// add helper method to point params to their hour objects for both floats and ints
/// DYNAMIC FIELD MAPPER!!!

        }


    
}
