package weatherGui;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.Parent;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;
import javafx.scene.control.Label;

public final class appUtils {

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
            String selector = idSelector + (i + 1) + "label";
            Node node = root.lookup(selector);
            if (node instanceof Label lbl){
                lbl.setText(weekDays[i]);   
       
            }
        }
    }



// call find element with params for finding days 





}
