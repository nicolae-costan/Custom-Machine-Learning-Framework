# Custom Machine Learning Framework

A custom-built Machine Learning framework implemented from scratch in Java, featuring classic classification algorithms, a structured data pipeline, and evaluation metrics — all wrapped with a JavaFX GUI.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Project Structure](#project-structure)
- [Algorithms Implemented](#algorithms-implemented)
- [Evaluation Metrics](#evaluation-metrics)
- [Requirements](#requirements)
- [Setup & Running](#setup--running)
- [Dataset](#dataset)

---

## Overview

This project demonstrates the implementation of fundamental machine learning algorithms without relying on external ML libraries. It is built as a Maven Java project and targets Java 25, with a JavaFX-based graphical user interface for running and visualizing experiments.

---

## Features

- **From-scratch implementations** of 5 classification algorithms
- **Data loading** from CSV datasets
- **Model serialization** (save & load trained models)
- **Multiple evaluation metrics** including Accuracy, Precision, Recall, F1-Score, MCC, and Confusion Matrix
- **JavaFX GUI** for interactive training and evaluation
- **Modular architecture** following OOP principles

---

## Project Structure

```
Ml_project/
├── Datasets/
│   └── breast_cancer.csv          # Sample dataset
├── src/
│   └── main/
│       └── java/
│           └── org/example/
│               ├── App.java                    # Application entry point
│               ├── Main.java                   # Main runner
│               ├── module-info.java
│               ├── Core/
│               │   ├── Instance.java           # Data instance representation
│               │   └── Model.java              # Base model interface
│               ├── Classifiers/
│               │   ├── DecisionTree.java
│               │   ├── KNN.java
│               │   ├── LogisticRegression.java
│               │   ├── NaiveBayes.java
│               │   └── Perceptron.java
│               ├── Data/
│               │   ├── DataLoader.java         # CSV data loading & preprocessing
│               │   └── ModelSerializer.java    # Save/load models
│               ├── Evaluation/
│               │   ├── EvaluationMeasure.java  # Base evaluation interface
│               │   ├── Accuracy.java
│               │   ├── ConfusionMatrix.java
│               │   ├── F1Score.java
│               │   ├── MatthewsCorrelationCoefficient.java
│               │   ├── Precision.java
│               │   └── Recall.java
│               └── gui/
│                   └── Controller.java         # JavaFX GUI controller
├── pom.xml
└── .gitignore
```

---

## Algorithms Implemented

| Algorithm | Type | Notes |
|---|---|---|
| **K-Nearest Neighbors (KNN)** | Instance-based | Euclidean distance |
| **Decision Tree** | Tree-based | Recursive partitioning |
| **Logistic Regression** | Linear | Gradient descent |
| **Naive Bayes** | Probabilistic | Gaussian NB |
| **Perceptron** | Neural (single-layer) | Binary classification |

---

## Evaluation Metrics

- **Accuracy** — Overall correct prediction rate
- **Precision** — Positive predictive value
- **Recall** — Sensitivity / True positive rate
- **F1-Score** — Harmonic mean of Precision and Recall
- **Matthews Correlation Coefficient (MCC)** — Balanced metric for imbalanced datasets
- **Confusion Matrix** — Full prediction breakdown

---

## Requirements

- Java 25+
- Maven 3.8+
- JavaFX 21.0.1

---

## Setup & Running

1. **Clone the repository**
   ```bash
   git clone https://github.com/nicolae-costan/Custom-Machine-Learning-Framework.git
   cd Custom-Machine-Learning-Framework
   ```

2. **Build with Maven**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn javafx:run
   ```
   Or run `App.java` directly from your IDE (IntelliJ IDEA recommended).

---

## Dataset

The project includes the **Breast Cancer Wisconsin dataset** (`Datasets/breast_cancer.csv`) as a sample dataset for binary classification experiments.

---

## License

This project is open-source and available under the [MIT License](LICENSE).
