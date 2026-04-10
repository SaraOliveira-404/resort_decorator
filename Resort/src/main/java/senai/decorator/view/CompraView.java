package senai.decorator.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import senai.decorator.extras.FabricaExtra;
import senai.decorator.extras.TipoExtra;
import senai.decorator.ingressos.*;
import senai.decorator.pedido.Pedido;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CompraView {

    public static void show(Stage stage, Pedido pedido) {
        Label titulo = new Label("✦ Personalize seu Ingresso ✦");
        titulo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        titulo.setStyle("-fx-text-fill: #0077b6;");
        titulo.setPadding(new Insets(0, 0, 10, 0));

        VBox cardContainer = new VBox(20);
        cardContainer.setAlignment(Pos.TOP_LEFT);
        cardContainer.setPadding(new Insets(30));
        cardContainer.setPrefWidth(700);
        cardContainer.setStyle("-fx-background-color: white; -fx-background-radius: 15;");
        cardContainer.setEffect(new DropShadow(10, Color.rgb(0, 0, 0, 0.1)));

        ComboBox<Endereco> enderecoCombo = criarComboEndereco();
        DatePicker dataPicker = criarDatePicker();
        ComboBox<TiposIngresso> tipoIngressoCombo = criarComboTipoIngresso();

        VBox formPrincipal = new VBox(15,
                criarGrupo("1. Selecione a Unidade", enderecoCombo),
                criarGrupo("2. Data da Visita", dataPicker),
                criarGrupo("3. Tipo de Ingresso", tipoIngressoCombo)
        );

        VBox extrasGroup = new VBox(12);
        extrasGroup.setAlignment(Pos.TOP_LEFT);
        extrasGroup.setPadding(new Insets(15, 0, 10, 0));
        Label extrasLabel = criarLabelSecao("4. Adições Opcionais");
        extrasGroup.getChildren().add(extrasLabel);

        List<CheckBox> checkBoxesExtras = new ArrayList<>();

        List<TipoExtra> extrasProibidosCrianca = List.of(
                TipoExtra.MERGULHO,
                TipoExtra.CAIAQUE,
                TipoExtra.TIROLESA
        );

        for (TipoExtra tipoExtra : TipoExtra.values()) {
            CheckBox cb = new CheckBox();
            cb.setUserData(tipoExtra);
            checkBoxesExtras.add(cb);

            Label lblNome = new Label(montarNomeComPreco(tipoExtra, TiposIngresso.SELECIONE));
            lblNome.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
            lblNome.setStyle("-fx-text-fill: #34495e;");

            // Atualiza o preço no label quando o tipo de ingresso mudar
            tipoIngressoCombo.valueProperty().addListener((obs, antigo, novo) -> {
                if (novo != null && novo != TiposIngresso.SELECIONE) {
                    lblNome.setText(montarNomeComPreco(tipoExtra, novo));
                }
            });

            Label lblDesc = new Label(tipoExtra.getDescricao());
            lblDesc.setFont(Font.font("Segoe UI", 12));
            lblDesc.setStyle("-fx-text-fill: #7f8c8d;");
            lblDesc.setWrapText(true);
            lblDesc.setMaxWidth(580);

            VBox textos = new VBox(2, lblNome, lblDesc);
            HBox linha = new HBox(10, cb, textos);
            linha.setAlignment(Pos.CENTER_LEFT);

            tipoIngressoCombo.valueProperty().addListener((obs, antigo, novo) -> {
                if (novo == TiposIngresso.CRIANCA && extrasProibidosCrianca.contains(tipoExtra)) {
                    linha.setVisible(false);
                    linha.setManaged(false);
                    cb.setSelected(false);
                } else {
                    linha.setVisible(true);
                    linha.setManaged(true);
                }
            });

            extrasGroup.getChildren().add(linha);
        }

        VBox resumoConteudo = new VBox(10);
        resumoConteudo.setPadding(new Insets(15));
        resumoConteudo.setPrefWidth(550);
        resumoConteudo.setMaxWidth(Region.USE_PREF_SIZE);
        resumoConteudo.setStyle("-fx-background-color: #fdfdfd; -fx-border-color: #dcdde1; -fx-border-radius: 10; -fx-background-radius: 10; -fx-border-style: dashed;");

        VBox resumoGroup = new VBox(10, criarLabelSecao("5. Resumo do Pedido"), resumoConteudo);
        resumoGroup.setFillWidth(false);
        resumoGroup.setPadding(new Insets(15, 0, 0, 0));

        cardContainer.getChildren().addAll(formPrincipal, extrasGroup, resumoGroup);

        Label mensagem = new Label();
        mensagem.setStyle("-fx-text-fill: #d9534f; -fx-font-size: 14px; -fx-font-weight: bold;");

        Runnable atualizarResumo = () -> {
            LocalDate data = dataPicker.getValue();
            Endereco endereco = enderecoCombo.getValue();
            TiposIngresso tipo = tipoIngressoCombo.getValue();

            resumoConteudo.getChildren().clear();
            if (data == null || endereco == Endereco.SELECIONE || tipo == TiposIngresso.SELECIONE) {
                Label placeholder = new Label("Aguardando preenchimento dos campos obrigatórios...");
                placeholder.setStyle("-fx-text-fill: #95a5a6; -fx-font-style: italic;");
                resumoConteudo.getChildren().add(placeholder);
                return;
            }

            double valorBase = getValorBase(tipo);
            double totalExtras = 0;

            resumoConteudo.getChildren().add(criarLinhaResumo("Ingresso " + tipo, valorBase));

            for (CheckBox cb : checkBoxesExtras) {
                if (cb.isSelected()) {
                    TipoExtra te = (TipoExtra) cb.getUserData();
                    double valor = getValorExtraPreview(te, tipo);
                    resumoConteudo.getChildren().add(criarLinhaResumo("+ " + te.getNome(), valor));
                    totalExtras += valor;
                }
            }
            resumoConteudo.getChildren().add(new Separator());
            HBox linhaTotal = criarLinhaResumo("TOTAL DO INGRESSO", valorBase + totalExtras);
            ((Label) linhaTotal.getChildren().get(0)).setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
            Label lblPrecoTotal = (Label) linhaTotal.getChildren().get(2);
            lblPrecoTotal.setStyle("-fx-text-fill: #27ae60; -fx-font-size: 18px; -fx-font-weight: bold;");
            Label lblInfo = new Label(String.format("📅 %s  |  📍 %s", data, endereco));
            lblInfo.setStyle("-fx-text-fill: #7f8c8d; -fx-font-size: 12px; -fx-padding: 5 0 0 0;");
            resumoConteudo.getChildren().addAll(linhaTotal, lblInfo);
        };

        dataPicker.valueProperty().addListener((obs, o, n) -> atualizarResumo.run());
        enderecoCombo.valueProperty().addListener((obs, o, n) -> atualizarResumo.run());
        tipoIngressoCombo.valueProperty().addListener((obs, o, n) -> atualizarResumo.run());
        checkBoxesExtras.forEach(cb -> cb.selectedProperty().addListener((obs, o, n) -> atualizarResumo.run()));
        atualizarResumo.run();

        Button btnConfirmar = new Button("Adicionar ao Carrinho");
        estilizarBotao(btnConfirmar, "#5dade2", "#3498db");
        btnConfirmar.setOnAction(e -> {
            LocalDate data = dataPicker.getValue();
            Endereco endereco = enderecoCombo.getValue();
            TiposIngresso tipoIngresso = tipoIngressoCombo.getValue();

            if (data == null || endereco == Endereco.SELECIONE || tipoIngresso == TiposIngresso.SELECIONE) {
                mensagem.setText("Preencha todos os campos antes de confirmar!");
                return;
            }
            if (data.isBefore(LocalDate.now())) {
                mensagem.setText("A data não pode ser anterior ao dia atual!");
                return;
            }

            try {
                Ingresso ingresso = FabricaIngresso.getInstance().criarIngresso(tipoIngresso, data, endereco);
                for (CheckBox cb : checkBoxesExtras) {
                    if (cb.isSelected()) {
                        TipoExtra te = (TipoExtra) cb.getUserData();
                        ingresso = FabricaExtra.getInstance().adicionarExtra(ingresso, te);
                    }
                }
                pedido.adicionarIngresso(ingresso);
                CarrinhoView.show(stage, pedido);
            } catch (Exception ex) {
                mensagem.setText("Erro: " + ex.getMessage());
            }
        });

        Button btnVoltar = new Button("Voltar ao Carrinho");
        estilizarBotao(btnVoltar, "#e67e72", "#e74c3c");
        btnVoltar.setOnAction(e -> CarrinhoView.show(stage, pedido));

        HBox botoesBox = new HBox(20, btnConfirmar, btnVoltar);
        botoesBox.setAlignment(Pos.CENTER_LEFT);

        VBox mainLayout = new VBox(25, titulo, cardContainer, mensagem, botoesBox);
        mainLayout.setPadding(new Insets(30, 50, 30, 50));
        mainLayout.setStyle("-fx-background-color: linear-gradient(to bottom, #FFF9C4, #FFF3E0);");

        ScrollPane scrollPane = new ScrollPane(mainLayout);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");

        stage.setScene(new Scene(scrollPane));
        stage.setTitle("Tropical Splash Resort - Personalizar Ingresso");
        stage.setMaximized(false);
        stage.setMaximized(true);
        stage.show();
    }

    // Métodos auxiliares (mantidos iguais)
    private static HBox criarLinhaResumo(String item, double valor) {
        Label lblItem = new Label(item);
        lblItem.setStyle("-fx-text-fill: #34495e; -fx-font-size: 14px;");
        Label lblPreco = new Label(String.format("R$ %.2f", valor));
        lblPreco.setStyle("-fx-text-fill: #2c3e50; -fx-font-weight: bold;");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox linha = new HBox(lblItem, spacer, lblPreco);
        linha.setAlignment(Pos.CENTER_LEFT);
        return linha;
    }

    private static VBox criarGrupo(String labelTexto, Control control) {
        Label lbl = new Label(labelTexto);
        lbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        lbl.setStyle("-fx-text-fill: #2c3e50;");
        return new VBox(5, lbl, control);
    }

    private static ComboBox<Endereco> criarComboEndereco() {
        ComboBox<Endereco> combo = new ComboBox<>();
        combo.getItems().addAll(Endereco.values());
        combo.getSelectionModel().select(Endereco.SELECIONE);
        combo.setPrefWidth(400);
        combo.setStyle(estiloCampo());
        return combo;
    }

    private static DatePicker criarDatePicker() {
        DatePicker dp = new DatePicker(LocalDate.now());
        dp.setPrefWidth(200);
        dp.setStyle(estiloCampo());
        return dp;
    }

    private static ComboBox<TiposIngresso> criarComboTipoIngresso() {
        ComboBox<TiposIngresso> combo = new ComboBox<>();
        combo.getItems().addAll(TiposIngresso.values());
        combo.getSelectionModel().select(TiposIngresso.SELECIONE);
        combo.setPrefWidth(300);
        combo.setStyle(estiloCampo());
        return combo;
    }

    private static Label criarLabelSecao(String texto) {
        Label lbl = new Label(texto);
        lbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        lbl.setStyle("-fx-text-fill: #2c3e50;");
        return lbl;
    }

    private static void estilizarBotao(Button botao, String corBase, String corHover) {
        String baseStyle = "-fx-background-color: " + corBase + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-padding: 10 25; -fx-background-radius: 8; -fx-cursor: hand;";
        String hoverStyle = "-fx-background-color: " + corHover + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-padding: 10 25; -fx-background-radius: 8; -fx-cursor: hand;";
        botao.setStyle(baseStyle);
        botao.setOnMouseEntered(e -> botao.setStyle(hoverStyle));
        botao.setOnMouseExited(e -> botao.setStyle(baseStyle));
    }

    private static String estiloCampo() {
        return "-fx-font-size: 14px; -fx-padding: 5px; -fx-border-color: #cccccc; -fx-border-radius: 8; -fx-background-radius: 8; -fx-background-color: white;";
    }

    private static String montarNomeComPreco(TipoExtra tipo, TiposIngresso tipoIngresso) {
        double preco = (tipoIngresso == TiposIngresso.SELECIONE) ? 0.0 : getValorExtraPreview(tipo, tipoIngresso);
        String precoStr = (tipoIngresso == TiposIngresso.SELECIONE) ? "–" : String.format("R$ %.2f", preco);
        return tipo.getNome() + "  —  " + precoStr;
    }

    private static double getValorExtraPreview(TipoExtra tipo, TiposIngresso tipoIngresso) {
        switch (tipo) {
            case ACESSO_VIP:     return 120.0;
            case ALL_INCLUSIVE:  return tipoIngresso == TiposIngresso.ADULTO ? 200.0 : 90.0;
            case ALMOCO_INCLUSO: return tipoIngresso == TiposIngresso.ADULTO ? 90.0 : 50.0;
            case SPA:            return 180.0;
            case MERGULHO:       return 150.0;
            case CAIAQUE:        return 70.0;
            case TIROLESA:       return 100.0;
            case OPEN_BAR:       return tipoIngresso == TiposIngresso.ADULTO ? 120.0 : 50.0;
            default:             return 0.0;
        }
    }

    private static double getValorBase(TiposIngresso tipo) {
        return switch (tipo) {
            case ADULTO -> 159.99;
            case JOVEM -> 109.99;
            case CRIANCA -> 59.99;
            default -> 0.0;
        };
    }
}