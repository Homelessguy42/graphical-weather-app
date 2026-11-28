package weatherGui;
import javafx.stage.Stage;

public final class appUtils {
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

}
