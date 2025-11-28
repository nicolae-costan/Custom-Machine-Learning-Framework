package org.example.Classifiers;
import org.example.Core.Instance;
import org.example.Core.Model;

import java.util.List;

public class KNN implements Model<Double, String>{
    private int k;
    private List<Instance<Double,String>> trainingData;

    public KNN(int k){
        this.k = k;
    }

    @Override
    public void train(List<Instance<Double, String>> instance) {

    }

    @Override
    public List<String> test(List<Instance<Double, String>> instance) {
        return List.of();

    }

    private Double calculateDistance(List<Double> vectorA, List<Double> vectorB) {

    }
}
