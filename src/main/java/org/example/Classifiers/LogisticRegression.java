package org.example.Classifiers;

import org.example.Core.Instance;
import org.example.Core.Model;

import java.util.ArrayList;
import java.util.List;

public class LogisticRegression implements Model<Double, String> {

    private double[] weights;
    private double bias;
    private double learningRate;
    private int epochs;
    private String positiveClass;
    private String negativeClass;

    public LogisticRegression(double learningRate, int epochs, String positiveClass, String negativeClass) {
        this.learningRate = learningRate;
        this.epochs = epochs;
        this.positiveClass = positiveClass;
        this.negativeClass = negativeClass;
        this.bias=0.0;
    }

    @Override
    public void train(List<Instance<Double, String>> instances) {
        int numFeatures=instances.get(0).getInput().size();
        this.weights = new double[numFeatures];

        for(int e=0;e<epochs;e++){
            for(Instance<Double, String> inst:instances){
                double z=bias;
                for(int i=0;i<numFeatures;i++){
                    z+=weights[i]*inst.getInput().get(i);
                }

                double predictedProb=sigmoid(z);

                double actual=inst.getOutput().equals(positiveClass)?1.0:0.0;

                double error = actual-predictedProb;

                this.bias+= error*learningRate;

                for(int i=0;i<numFeatures;i++){
                    this.weights[i]+=error*learningRate*inst.getInput().get(i)*predictedProb*(1-predictedProb);
                    //predictedProb * (1 - predictedProb) is the derivative of sigmoid
                }


            }
        }


    }

    @Override
    public List<String> test(List<Instance<Double, String>> instances) {
        List<String> predictions=new ArrayList<>();

        for(Instance<Double, String> inst:instances){
            double z=bias;
            for(int i=0;i<weights.length;i++){
                z+=weights[i]*inst.getInput().get(i);
            }
            double prob=sigmoid(z);
            if(prob>=0.5){
                predictions.add(positiveClass);
            }
            else{
                predictions.add(negativeClass);
        }}


        return predictions;
    }

    private double sigmoid(double z) {
        return 1.0 / (1.0 + Math.exp(-z));
    }
}

