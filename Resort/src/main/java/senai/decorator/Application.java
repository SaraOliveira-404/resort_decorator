package senai.decorator;

import javafx.stage.Stage;
import senai.decorator.view.BemVindoView;

import java.io.IOException;

public class Application extends javafx.application.Application {
    @Override
    public void start(Stage stage) throws IOException {
        BemVindoView.show(stage);
    }
}
