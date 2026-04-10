package senai.decorator.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import senai.decorator.pedido.Pedido;
import java.util.ArrayList;
import java.util.regex.Pattern;

public class BemVindoView {
    public static void show(Stage stage) {

        Label titulo = new Label("✦ Bem-vindo ao Tropical Splash Resort! ✦");
        titulo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        titulo.setStyle("-fx-text-fill: #0077b6;");

        Label subtitulo = new Label("Faça login para continuar");
        subtitulo.setFont(Font.font("Segoe UI", 14));
        subtitulo.setStyle("-fx-text-fill: #5a8fad;");
        subtitulo.setPadding(new Insets(0, 0, 10, 0));

        Label emailLabel = new Label("Email");
        emailLabel.setFont(Font.font("Segoe UI", 14));
        emailLabel.setStyle("-fx-text-fill: #5a8fad;");
        TextField emailField = new TextField();
        emailField.setPromptText("Digite seu e-mail");
        emailField.setMaxWidth(300);
        emailField.setStyle("-fx-font-size: 14px; -fx-padding: 10px; -fx-background-radius: 8; -fx-border-radius: 8; -fx-border-color: #cccccc; -fx-border-width: 1;");
        emailField.setEffect(new DropShadow(5, Color.rgb(0,0,0,0.1)));
        VBox emailGroup = new VBox(5, emailLabel, emailField);
        emailGroup.setAlignment(Pos.CENTER_LEFT);
        emailGroup.setMaxWidth(300);

        Label senhaLabel = new Label("Senha");
        senhaLabel.setFont(Font.font("Segoe UI", 14));
        senhaLabel.setStyle("-fx-text-fill: #5a8fad;");
        PasswordField senhaField = new PasswordField();
        senhaField.setPromptText("Digite sua senha");
        senhaField.setMaxWidth(300);
        senhaField.setStyle("-fx-font-size: 14px; -fx-padding: 10px; -fx-background-radius: 8; -fx-border-radius: 8; -fx-border-color: #cccccc; -fx-border-width: 1;");
        senhaField.setEffect(new DropShadow(5, Color.rgb(0,0,0,0.1)));
        VBox senhaGroup = new VBox(5, senhaLabel, senhaField);
        senhaGroup.setAlignment(Pos.CENTER_LEFT);
        senhaGroup.setMaxWidth(300);

        Label mensagem = new Label();
        mensagem.setStyle("-fx-text-fill: #d9534f; -fx-font-size: 12px; -fx-padding: 5px;");

        Pattern emailPattern = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

        Button btnComprar = new Button("Comprar Ingresso");
        btnComprar.setStyle("-fx-background-color: #5dade2; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 30; -fx-background-radius: 25; -fx-cursor: hand;");
        btnComprar.setEffect(new DropShadow(5, Color.rgb(0,0,0,0.2)));
        btnComprar.setOnMouseEntered(e -> btnComprar.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 30; -fx-background-radius: 25; -fx-cursor: hand;"));
        btnComprar.setOnMouseExited(e -> btnComprar.setStyle("-fx-background-color: #5dade2; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 30; -fx-background-radius: 25; -fx-cursor: hand;"));
        btnComprar.setOnAction(e -> {
            String email = emailField.getText();
            String senha = senhaField.getText();
            if (email.isEmpty() || senha.isEmpty()) {
                mensagem.setText("Preencha todos os campos!");
                return;
            }
            if (!emailPattern.matcher(email).matches()) {
                mensagem.setText("E-mail inválido!");
                return;
            }
            if (senha.length() < 3) {
                mensagem.setText("Senha deve ter pelo menos 3 caracteres!");
                return;
            }
            Pedido pedido = new Pedido(senha, email, new ArrayList<>());
            CompraView.show(stage, pedido);
        });

        Button btnSair = new Button("Sair");
        btnSair.setStyle("-fx-background-color: #e67e72; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 30; -fx-background-radius: 25; -fx-cursor: hand;");
        btnSair.setOnAction(e -> stage.close());

        VBox layout = new VBox(20, titulo, subtitulo, emailGroup, senhaGroup, btnComprar, btnSair, mensagem);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(40));
        layout.setStyle("-fx-background-color: linear-gradient(to bottom, #FFF9C4, #FFF3E0); -fx-background-radius: 15;");
        layout.setEffect(new DropShadow(15, Color.rgb(0,0,0,0.15)));

        Scene scene = new Scene(layout, 700, 450);
        stage.setTitle("Tropical Splash Resort - Login");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }
}