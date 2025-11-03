package br.senai.sp.jandira.media_final;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Optional;

public class MediaFinalApp extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        // Determinar o tamanho do stage
        stage.setWidth(600);
        stage.setHeight(500);

        // Determinar o título do stage (tela/janela)
        stage.setTitle("Média Final");

        // Painel Raiz (root)
        BorderPane root = new BorderPane(); // Decidindo as bordas

        Scene scene = new Scene(root);

        stage.setScene(scene);

        Label labelTitulo = new Label();
        labelTitulo.setText("Escola \"Prof. Vincente Amato\"");
        // Fomatação do texto da Label
        labelTitulo.setStyle("-fx-text-fill: #ff2300;-fx-font-size: 32;-fx-font-weight: bold;");
        labelTitulo.setPadding(new Insets(10, 0, 10, 10));

        // Painel de resultados - Parte de baixo
        VBox painelResultado = new VBox();
        painelResultado.setPadding(new Insets(0, 0, 10, 10));
        Label labelAluno = new Label("Nome do aluno: ");
        Label labelMediaFinal = new Label("Média Final: ");
        Label labelSituacao = new Label("Situação: ");
        painelResultado.getChildren().addAll(labelAluno, labelMediaFinal, labelSituacao);

        // Painel de botões
        VBox painelDeBotoes = new VBox();
        painelDeBotoes.setPadding(new Insets(100, 20, 10, 0));
        painelDeBotoes.setSpacing(15);
        Button buttonCalcularMedia =  new Button("Calcular Média");
        buttonCalcularMedia.setPrefWidth(150);
        buttonCalcularMedia.setPrefHeight(60);
        Button buttonLimpar =  new Button("Limpar");
        buttonLimpar.setPrefWidth(150);
        buttonLimpar.setPrefHeight(60);
        Button buttonSair =  new Button("Sair");
        buttonSair.setPrefWidth(150);
        buttonSair.setPrefHeight(60);
        painelDeBotoes.getChildren().addAll(buttonCalcularMedia, buttonLimpar, buttonSair);

        // Painel Formulário
        VBox painelFormulario = new VBox();
        painelFormulario.setSpacing(5);
        painelFormulario.setPadding(new Insets(0, 0, 10, 10));
        Label labelNome = new Label("Nome do Aluno:");
        labelNome.setPrefWidth(390);
        Label labelNota1 = new Label("Nota 1:");
        Label labelNota2 = new Label("Nota 2:");
        Label labelNota3 = new Label("Nota 3:");
        Label labelNota4 = new Label("Nota 4:");
        TextField textFieldNome = new TextField();
        TextField textFieldNota1 = new TextField();
        TextField textFieldNota2 = new TextField();
        TextField textFieldNota3 = new TextField();
        TextField textFieldNota4 = new TextField();
        painelFormulario.getChildren().addAll(
                labelNome, textFieldNome,
                labelNota1, textFieldNota1,
                labelNota2, textFieldNota2,
                labelNota3, textFieldNota3,
                labelNota4, textFieldNota4
        );

        root.setTop(labelTitulo);               // Orientação dos conteúdos
        root.setBottom(painelResultado);
        root.setRight(painelDeBotoes);
        root.setLeft(painelFormulario);

        // Mostrar o stage (tela)
        stage.show();

        // Eventos de clique de botões
        buttonCalcularMedia.setOnAction(click ->{
            System.out.println("Botão clicado!");
            String nomeDigitado = textFieldNome.getText();
            labelAluno.setText("Nome do aluno: " + nomeDigitado);

            // OBTER AS NOTAS

            //Criar um vetor (arry) de notas
            double[] notas = new double[4];
            String[] notasStr = new String[4];

            notasStr[0] = textFieldNota1.getText();
            notas[0] = Double.parseDouble(notasStr[0]);

            notasStr[1] = textFieldNota2.getText();
            notas[1] = Double.parseDouble(notasStr[1]);

            notasStr[2] = textFieldNota3.getText();
            notas[2] = Double.parseDouble(notasStr[2]);

            notasStr[3] = textFieldNota4.getText();
            notas[3] = Double.parseDouble(notasStr[3]);

            // USO DE LOOP while (Enquanto)
            int volta = 0;
            while (volta < 10){
                System.out.println("SENAI JANDIRA");
                volta = volta + 1;
            }

            double mediaFinal = 0.0;
            int i = 0;
            while (i < notas.length){
                //mediaFinal = mediaFinal + notas[i];
                mediaFinal += notas[i];
                //i = i + 1;
                i++;
            }

            // CALCULAR MÉDIA
            mediaFinal = mediaFinal / notas.length;

            String mediaFinalStr = String.format("%.1f", mediaFinal);

            labelMediaFinal.setText("Média Final: " + mediaFinal);
            String situacao;

            if (mediaFinal <= 4) {
                 situacao = "REPROVADO!";
            } else if (mediaFinal >= 6) {
                situacao = "APROVADO!";
            } else {
                situacao = "RECUPERAÇÃO!";
            }

            labelSituacao.setText("Situação: " + situacao);
        });

        buttonLimpar.setOnAction(click ->{
            textFieldNome.clear();
            textFieldNota1.clear();
            textFieldNota2.clear();
            textFieldNota3.clear();
            textFieldNota4.clear();
            labelMediaFinal.setText("Média Final: ");
            labelSituacao.setText("Situação: ");
            labelAluno.setText("Nome do aluno: ");
            textFieldNome.requestFocus();
        });

        buttonSair.setOnAction(click ->{
            Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, "Confirma a saída?", ButtonType.YES, ButtonType.NO);
            Optional<ButtonType> botaoPressionado = alerta.showAndWait();

            if (botaoPressionado.get() == ButtonType.YES){
                Alert alerta2 = new Alert(Alert.AlertType.INFORMATION, "Até logo!");
                alerta2.showAndWait();
                System.exit(0);
            }

        });

    }
}
