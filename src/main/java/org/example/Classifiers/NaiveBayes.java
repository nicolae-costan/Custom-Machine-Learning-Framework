package org.example.Classifiers;


import org.example.Core.Instance;
import org.example.Core.Model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static java.lang.Double.sum;
import static java.lang.Math.sqrt;

public class NaiveBayes implements Model<Double, String> {
   private Map<String, List<Double>> means = new HashMap<>();
   private Map<String, List<Double>> stdevs = new HashMap<>();
   private Map<String, Double> priors = new HashMap<>();

    @Override
    public void train(List<Instance<Double, String>> instances) {
        Map <String, List<List<Double>>> separated = new HashMap<>();

        for (Instance<Double,String> inst: instances) {
            String label=inst.getOutput();
            separated.putIfAbsent(label, new ArrayList<>());
            separated.get(label).add(inst.getInput());

        }

        for(String label: separated.keySet()){
            List<List<Double>> data = separated.get(label);
            int count=data.size();
            int numFeatures=data.get(0).size();

            priors.put(label,(double) count/ instances.size());

            List<Double> classMeans=new ArrayList<>();
            List<Double> classStdevs=new ArrayList<>();

            for(int i=0;i<numFeatures;i++){
                double sum=0.0;
                for (List<Double> list: data){
                    sum+=list.get(i);
                }
                double mean=sum/count;
                classMeans.add(mean);

                double varianceSum=0.0;
                for (List<Double> list: data){
                    double diff=list.get(i)-mean;
                    varianceSum+=diff*diff;
                }
                double stdev = Math.sqrt(varianceSum / count);

                if(stdev ==0)//avoid division by 0 (1e-9=small number)
                {
                    stdev=1e-9;
                }
                classStdevs.add(stdev);

                means.put(label, classMeans);
                stdevs.put(label, classStdevs);

            }
        }
    }

    @Override
    public List<String> test(List<Instance<Double, String>> instances) {
        List<String> predictions = new ArrayList<>();

        for (Instance<Double, String> inst : instances) {
            String bestLabel = null;
            double bestScore = -1.0;

            for (String label : means.keySet()) {
                double posterios = priors.get(label);

                List<Double> input=inst.getInput();
                List<Double> classMeans=means.get(label);
                List<Double> classStdevs=stdevs.get(label);

                for(int i=0;i<input.size();i++){
                    double p=calculateProbability(input.get(i),classMeans.get(i),classStdevs.get(i));
                    posterios*=p;
                }
                if(posterios > bestScore){
                    bestLabel=label;
                    bestScore=posterios;
                }

            }
            predictions.add(bestLabel);
        }

        return predictions;
    }


    private double calculateProbability(double x, double mean, double stdev) {
        double exponent = Math.exp(-Math.pow(x - mean, 2) / (2 * Math.pow(stdev, 2)));
        return (1 / (Math.sqrt(2 * Math.PI) * stdev)) * exponent;
    }
}
