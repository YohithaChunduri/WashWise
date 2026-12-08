
package washwise;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {

        WashWiseUI ui = new WashWiseUI();
        ui.show(primaryStage);

    }

    public static void main(String[] args) {
        launch(args);
    }
}
