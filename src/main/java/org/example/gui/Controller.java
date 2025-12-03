package org.example.gui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import org.example.Classifiers.*;
import org.example.Core.Instance;
import org.example.Core.Model;
import org.example.Data.DataLoader;
import org.example.Evaluation.*;

import java.io.File;
import java.util.List;

public class Controller {


    @FXML private TextField filePathField;
    @FXML private ComboBox<String> algoComboBox;
    @FXML private TextField param1Field;
    @FXML private TextField param2Field;
    @FXML private Slider splitSlider;
    @FXML private TextArea outputArea;
    @FXML private Label param1Label;
    @FXML private Label param2Label;

    private File selectedFile;




    public void initialize() {
        algoComboBox.getItems().addAll(
                "KNN",
                "Perceptron",
                "Naive Bayes",
                "Logistic Regression",
                "Decision Tree"
        );

        algoComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            updateForm(newVal);
        });

        algoComboBox.getSelectionModel().selectFirst();
    }

    private void updateForm(String algo) {
        switch (algo) {
            case "KNN":
                param1Label.setText("K (Neighbors):");
                param1Field.setText("3");
                param1Field.setDisable(false);

                param2Label.setText("N/A");
                param2Field.setText("");
                param2Field.setDisable(true);
                break;

            case "Perceptron":
            case "Logistic Regression":
                param1Label.setText("Learning Rate:");
                param1Field.setText("0.1");
                param1Field.setDisable(false);

                param2Label.setText("Epochs:");
                param2Field.setText("100");
                param2Field.setDisable(false);
                break;

            case "Naive Bayes":
                param1Label.setText("N/A");
                param1Field.setText("");
                param1Field.setDisable(true);

                param2Label.setText("N/A");
                param2Field.setText("");
                param2Field.setDisable(true);
                break;

            case "Decision Tree":
                param1Label.setText("Max Depth:");
                param1Field.setText("5");
                param1Field.setDisable(false);

                param2Label.setText("N/A");
                param2Field.setText("");
                param2Field.setDisable(true);
                break;
        }
    }


    @FXML
    public void handleBrowse() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Data File");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv"));


        selectedFile = fileChooser.showOpenDialog(filePathField.getScene().getWindow());

        if (selectedFile != null) {
            filePathField.setText(selectedFile.getAbsolutePath());
        }
    }


    @FXML
    public void handleTrain() {
        outputArea.clear();

        if (selectedFile == null || !selectedFile.exists()) {
            outputArea.appendText("Error: Please select a valid CSV file.\n");
            return;
        }

        try {
            outputArea.appendText("Loading data from " + selectedFile.getName() + "...\n");


            List<Instance<Double, String>> allData = DataLoader.loadCsv(selectedFile.getAbsolutePath());


            double splitRatio = splitSlider.getValue() / 100.0;
            DataLoader.Split split = DataLoader.splitData(allData, splitRatio);

            outputArea.appendText("Training Size: " + split.train.size() + "\n");
            outputArea.appendText("Testing Size: " + split.test.size() + "\n");


            String algoType = algoComboBox.getValue();
            Model<Double, String> model = null;


            switch (algoType) {
                case "KNN":
                    int k = Integer.parseInt(param1Field.getText());
                    model = new KNN(k);
                    outputArea.appendText("Algorithm: KNN (k=" + k + ")\n");
                    break;

                case "Perceptron":
                    double pRate = Double.parseDouble(param1Field.getText());
                    int pEpochs = Integer.parseInt(param2Field.getText());
                    model = new Perceptron(pRate, pEpochs, "True", "False");
                    outputArea.appendText("Algorithm: Perceptron\n");
                    break;

                case "Naive Bayes":
                    model = new NaiveBayes();
                    outputArea.appendText("Algorithm: Naive Bayes\n");
                    break;

                case "Logistic Regression":
                    double lRate = Double.parseDouble(param1Field.getText());
                    int lEpochs = Integer.parseInt(param2Field.getText());
                    model = new LogisticRegression(lRate, lEpochs, "True", "False");
                    outputArea.appendText("Algorithm: Logistic Regression\n");
                    break;

                case "Decision Tree":
                    int depth = Integer.parseInt(param1Field.getText());
                    model = new DecisionTree(depth);
                    outputArea.appendText("Algorithm: Decision Tree (Depth=" + depth + ")\n");
                    break;
            }


            long startTime = System.currentTimeMillis();
            model.train(split.train);
            long trainTime = System.currentTimeMillis() - startTime;
            outputArea.appendText("Training completed in " + trainTime + "ms.\n");


            List<String> predictions = model.test(split.test);


            Accuracy<Double, String> acc = new Accuracy<>();
            double score = acc.evaluate(split.test, predictions);

            outputArea.appendText("-----------------------------\n");
            outputArea.appendText("Accuracy: " + (score * 100) + "%\n");


            Precision<Double, String> precision = new Precision<>("True");
            double pScore = precision.evaluate(split.test, predictions);


            outputArea.appendText("Precision: " + (pScore*100)  + "%\n");


            Recall<Double, String> recall = new Recall<>("True");
            outputArea.appendText("Recall: " + (recall.evaluate(split.test, predictions) * 100) + "%\n");


            F1Score<Double, String> f1 = new F1Score<>("True");
            outputArea.appendText("F1 Score: " + f1.evaluate(split.test, predictions) + "\n");


            MatthewsCorrelationCoefficient<Double, String> mcc = new MatthewsCorrelationCoefficient<>("True");
            outputArea.appendText("MCC: " + mcc.evaluate(split.test, predictions) + "\n");

            outputArea.appendText("-----------------------------\n");

            ConfusionMatrix matrix=new ConfusionMatrix(split.test,predictions,"True");
            outputArea.appendText("\n"+ matrix.toString());

        } catch (Exception e) {
            outputArea.appendText("Error: " + e.getMessage() + "\n");
            e.printStackTrace();
        }
    }
}