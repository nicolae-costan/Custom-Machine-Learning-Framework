package org.example;


import org.example.Classifiers.*;
import org.example.Core.Instance;
import org.example.Core.Model;
import org.example.Data.DataLoader;
import org.example.Data.ModelSerializer;
import org.example.Evaluation.Accuracy;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("Loading data...");

        List<Instance<Double, String>> allData = DataLoader.loadCsv("Datasets/nasa.csv");


        DataLoader.Split split = DataLoader.splitData(allData, 0.7);
        System.out.println("Training size: " + split.train.size());
        System.out.println("Testing size: " + split.test.size());

        //KNN
//        System.out.println("Training KNN...");
//        KNN knn = new KNN(3);
//        knn.train(split.train);
//
//
//        System.out.println("Testing...");
//        List<String> predictions = knn.test(split.test);
//
//
//        Accuracy<Double, String> accuracy = new Accuracy<>();
//        double score = accuracy.evaluate(split.test, predictions);
//
//        System.out.println("-------------------------");
//        System.out.println("Accuracy: " + (score * 100) + "%");
//

        //Perceptron
//        System.out.println("Training Perceptron...");
//
//        Perceptron perceptron = new Perceptron(0.1, 1000, "True", "False");
//        perceptron.train(split.train);
//
//
//        System.out.println("Testing...");
//        List<String> predictions = perceptron.test(split.test);
//
//
//        Accuracy<Double, String> accuracy = new Accuracy<>();
//        double score = accuracy.evaluate(split.test, predictions);
//
//        System.out.println("-------------------------");
//        System.out.println("Perceptron Accuracy: " + (score * 100) + "%");

        //Naive Bayes
//        System.out.println("Training Naive Bayes...");
//
//        NaiveBayes  naiveBayes = new NaiveBayes();
//        naiveBayes.train(split.train);
//
//        System.out.println("Testing...");
//        List<String> predictions = naiveBayes.test(split.test);
//
//
//        Accuracy<Double, String> accuracy = new Accuracy<>();
//        double score = accuracy.evaluate(split.test, predictions);
//
//        System.out.println("-------------------------");
//        System.out.println("Naive Bayes Accuracy: " + (score * 100) + "%");

        //Logistic Regression
//        System.out.println("Training Logistic Regression...");
//
//        LogisticRegression logisticRegression = new LogisticRegression(0.1, 1000, "True", "False");
//        logisticRegression.train(split.train);
//
//        System.out.println("Testing...");
//        List<String> predictions = logisticRegression.test(split.test);
//
//
//        Accuracy<Double, String> accuracy = new Accuracy<>();
//        double score = accuracy.evaluate(split.test, predictions);
//
//        System.out.println("-------------------------");
//        System.out.println("Logistic Regression Accuracy: " + (score * 100) + "%");
//
        //Decision Tree
        System.out.println("Training Decision Tree...");

        DecisionTree decisionTree=new DecisionTree(5);
        decisionTree.train(split.train);


        System.out.println("Testing...");
        List<String> predictions = decisionTree.test(split.test);


        Accuracy<Double, String> accuracy = new Accuracy<>();
        double score = accuracy.evaluate(split.test, predictions);

        System.out.println("-------------------------");
        System.out.println("Decision Tree Accuracy: " + (score * 100) + "%");


        //Testing Serializer
        ModelSerializer.saveModel(decisionTree, "tree.ser");
        System.out.println("Loading model from file...");
        Model<Double, String> loadedTree = (Model<Double,String>) ModelSerializer.loadModel("tree.ser");

        if(loadedTree!=null){
            System.out.println("Testing the loaded model...");
            List<String> loadedPredictions = loadedTree.test(split.test);

            Accuracy<Double, String> acc = new Accuracy<>();
            double loadedScore = acc.evaluate(split.test, loadedPredictions);

            System.out.println("Loaded Model Accuracy: " + (loadedScore * 100) + "%");
        }



    }
}