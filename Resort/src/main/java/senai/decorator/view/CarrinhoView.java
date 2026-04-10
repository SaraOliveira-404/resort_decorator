package senai.decorator.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import senai.decorator.ingressos.Ingresso;
import senai.decorator.pedido.Pedido;

import java.math.BigDecimal;

public class CarrinhoView {

    public static void show(Stage stage, Pedido pedido) {

        Label titulo = new Label("✦ Carrinho de Compras ✦ ");
        titulo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        titulo.setStyle("-fx-text-fill: #0077b6;");

        Button btnVoltarCompra = new Button("+ Adicionar Ingresso");
        estilizarBotao(btnVoltarCompra, "#5dade2", "#3498db");
        btnVoltarCompra.setOnAction(e -> CompraView.show(stage, pedido));

        VBox listaIngressosVBox = new VBox(15);
        listaIngressosVBox.setAlignment(Pos.TOP_LEFT);

        if (pedido.getIngressos().isEmpty()) {
            Label vazio = new Label("O seu carrinho está vazio no momento.");
            vazio.setStyle("-fx-text-fill: #7f8c8d; -fx-font-style: italic; -fx-font-size: 16px;");
            listaIngressosVBox.getChildren().add(vazio);
        } else {
            for (Ingresso ingresso : pedido.getIngressos()) {
                listaIngressosVBox.getChildren().add(criarCardIngresso(ingresso));
            }
        }

        ScrollPane scrollPane = new ScrollPane(listaIngressosVBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(400);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");

        BigDecimal totalPedido = pedido.getValorTotal();

        Label lblTotalTexto = new Label("VALOR TOTAL DO PEDIDO:");
        lblTotalTexto.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        lblTotalTexto.setStyle("-fx-text-fill: #2c3e50;");

        Label lblTotalValor = new Label(String.format("R$ %.2f", totalPedido));
        lblTotalValor.setFont(Font.font("Segoe UI", FontWeight.BOLD, 26));
        lblTotalValor.setStyle("-fx-text-fill: #27ae60;");

        HBox footerTotalBox = new HBox(20, lblTotalTexto, lblTotalValor);
        footerTotalBox.setAlignment(Pos.CENTER_LEFT);
        footerTotalBox.setPadding(new Insets(10, 0, 10, 0));

        Button btnFinalizar = new Button("Finalizar Pedido");
        estilizarBotao(btnFinalizar, "#27ae60", "#219150");
        btnFinalizar.setOnAction(e -> BemVindoView.show(stage));

        Button btnSair = new Button("Sair");
        estilizarBotao(btnSair, "#e67e72", "#e74c3c");
        btnSair.setOnAction(e -> stage.close());


        HBox containerBotoes = new HBox(15, btnFinalizar, btnSair);
        containerBotoes.setAlignment(Pos.CENTER_LEFT);
        containerBotoes.setPadding(new Insets(10, 0, 0, 0));

        VBox mainLayout = new VBox(20);
        mainLayout.setPadding(new Insets(40, 60, 40, 60));
        mainLayout.setStyle("-fx-background-color: linear-gradient(to bottom, #FFF9C4, #FFF3E0);");

        mainLayout.getChildren().addAll(
                titulo,
                btnVoltarCompra,
                scrollPane,
                new Separator(),
                footerTotalBox,
                containerBotoes
        );

        stage.setScene(new Scene(mainLayout, 900, 800));
        stage.setTitle("✦ Tropical Splash Resort - Carrinho ✦");
        stage.setMinWidth(800);
        stage.setMinHeight(600);
        stage.setMaximized(false);
        stage.setMaximized(true);
        stage.show();
    }

    private static VBox criarCardIngresso(Ingresso ingresso) {
        VBox card = new VBox(8);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: white; -fx-background-radius: 12;");
        card.setEffect(new DropShadow(8, Color.rgb(0,0,0,0.08)));

        Label lblTipo = new Label("Ingresso " + ingresso.getTipo());
        lblTipo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        lblTipo.setStyle("-fx-text-fill: #0077b6;");

        Label lblEndereco = new Label("Unidade: " + ingresso.getEndereco());
        lblEndereco.setStyle("-fx-text-fill: #7f8c8d; -fx-font-size: 13px; -fx-font-weight: bold;");

        Label lblValor = new Label(String.format("Valor: R$ %.2f", ingresso.getValorTotal()));
        lblValor.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
        lblValor.setStyle("-fx-text-fill: #2c3e50;");

        VBox detalhesExtras = new VBox(0);
        detalhesExtras.setManaged(false);
        detalhesExtras.setVisible(false);
        detalhesExtras.setPadding(new Insets(10, 0, 0, 15));
        detalhesExtras.setStyle("-fx-border-color: #dcdde1; -fx-border-width: 1 0 0 0;");


        Label lblDetalhesBase = new Label("Ingresso Base: ");
        lblDetalhesBase.setStyle("-fx-font-weight: bold; -fx-text-fill: #34495e; -fx-font-size: 13px;");
        Label lblBase = new Label(String.format("R$ %.2f", ingresso.getValorBase()));
        lblBase.setStyle("-fx-text-fill: #95a5a6; -fx-font-size: 13px;");
        HBox hbBase = new HBox(lblDetalhesBase, lblBase);
        VBox.setMargin(hbBase, new Insets(0, 0, 8, 0));

        Label lblDetalhesAdicionais = new Label("Adicionais:");
        lblDetalhesAdicionais.setStyle("-fx-font-weight: bold; -fx-text-fill: #7f8c8d; -fx-font-size: 13px;");
        Label txtExtras = new Label(ingresso.getExtras().trim());
        txtExtras.setWrapText(true);
        txtExtras.setStyle("-fx-text-fill: #95a5a6; -fx-font-size: 13px;");

        Label lblTituloExtraValor = new Label("Total Adicionais: ");
        lblTituloExtraValor.setStyle("-fx-font-weight: bold; -fx-text-fill: #34495e; -fx-font-size: 13px;");
        Label lblExtraValor = new Label(String.format("R$ %.2f", ingresso.getValorExtra()));
        lblExtraValor.setStyle("-fx-text-fill: #95a5a6; -fx-font-size: 13px;");
        HBox hbExtraValor = new HBox(lblTituloExtraValor, lblExtraValor);
        VBox.setMargin(hbExtraValor, new Insets(5, 0, 10, 0));

        detalhesExtras.getChildren().addAll(hbBase, hbExtraValor, lblDetalhesAdicionais, txtExtras);

        Button btnExpandir = new Button("Ver detalhes e extras ▼");
        btnExpandir.setStyle("-fx-background-color: transparent; -fx-text-fill: #3498db; -fx-cursor: hand; -fx-padding: 5 0 0 0;");
        btnExpandir.setOnAction(e -> {
            boolean visivel = !detalhesExtras.isVisible();
            detalhesExtras.setVisible(visivel);
            detalhesExtras.setManaged(visivel);
            btnExpandir.setText(visivel ? "Ocultar detalhes ▲" : "Ver detalhes e extras ▼");
        });

        card.getChildren().addAll(lblTipo, lblEndereco, lblValor, btnExpandir, detalhesExtras);
        return card;
    }

    private static void estilizarBotao(Button botao, String corBase, String corHover) {
        String styleBase = "-fx-background-color: " + corBase + "; -fx-text-fill: white; " +
                "-fx-font-weight: bold; -fx-font-size: 14px; -fx-padding: 10 25; " +
                "-fx-background-radius: 8; -fx-cursor: hand;";
        String styleHover = "-fx-background-color: " + corHover + "; -fx-text-fill: white; " +
                "-fx-font-weight: bold; -fx-font-size: 14px; -fx-padding: 10 25; " +
                "-fx-background-radius: 8; -fx-cursor: hand;";
        botao.setStyle(styleBase);
        botao.setOnMouseEntered(e -> botao.setStyle(styleHover));
        botao.setOnMouseExited(e -> botao.setStyle(styleBase));
    }
}