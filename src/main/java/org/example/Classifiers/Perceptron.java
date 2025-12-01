package org.example.Classifiers;
import org.example.Core.Instance;
import org.example.Core.Model;

import java.util.ArrayList;
import java.util.List;

public class Perceptron implements Model<Double,String> {
    private double[] weights;
    double bias;
    private int epochs;
    private double learningRate;
    private String positiveClass;
    private String negativeClass;

    public Perceptron(double learningRate, int epochs, String positiveClass,String negativeClass) {
        this.learningRate = learningRate;
        this.bias = 0.0;
        this.epochs = epochs;
        this.positiveClass = positiveClass;
        this.negativeClass = negativeClass;


    }


    @Override
    public void train(List<Instance<Double, String>> instances) {
        int numFeatures = instances.get(0).getInput().size();
        this.weights = new double[numFeatures];

        for (int e=0; e<epochs; e++) {
            for(Instance<Double, String>  inst : instances) {
                double prediction=predictOne(inst.getInput());

                double actual=inst.getOutput().equals(positiveClass)?1.0:0.0;

                double error=actual-prediction;

                if(error!=0){
                    this.bias+=error*learningRate;
                }

                for(int i=0; i<numFeatures; i++){
                    this.weights[i] += error * learningRate * inst.getInput().get(i);                }

            }

        }
    }

    @Override
    public List<String> test(List<Instance<Double, String>> instances) {
        List<String> predictions = new ArrayList<>();
        for(Instance<Double, String>  inst : instances) {
            double resutl=predictOne(inst.getInput());

            if(resutl==1.0){
                predictions.add(positiveClass);
            }
            else{
                predictions.add(negativeClass);

            }
        }

        return predictions;
    }

    private double predictOne(List<Double> inputs){
        double sum=bias;
        for(int i=0; i<weights.length; i++){
            sum+=weights[i]*inputs.get(i);
        }
        if(sum>0){
            return 1.0;
        }
        else {
            return 0.0;
        }

    }
}
