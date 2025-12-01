package org.example.Classifiers;
import org.example.Core.Instance;
import org.example.Core.Model;

import java.util.*;

import static java.lang.Math.sqrt;

public class KNN implements Model<Double, String>{
    private int k;
    private List<Instance<Double,String>> trainingData;

    public KNN(int k){
        this.k = k;
        this.trainingData = new ArrayList<>();
    }

    @Override
    public void train(List<Instance<Double, String>> instances) {
        this.trainingData.clear();
        this.trainingData.addAll(instances);
    }

    @Override
    public List<String> test(List<Instance<Double, String>> instances) {
        List<String> predictions= new ArrayList<>();

        for (Instance<Double,String> testInstance : instances){
            List<Neighbor> neighbors=new ArrayList<>();

            for(Instance<Double,String> trainInstance : trainingData){
                Double distance=calculateDistance(testInstance.getInput(),trainInstance.getInput());
                neighbors.add(new Neighbor(distance,trainInstance.getOutput()));
            }
            Collections.sort(neighbors);

            Map<String, Integer> voteCount = new HashMap<>();

            int limit=Math.min(neighbors.size(),k);

            for(int i=0;i<limit;i++){
                String label= neighbors.get(i).label;

                voteCount.put(label,voteCount.getOrDefault(label,0) + 1);
            }

            String bestLabel=null;
            int maxVotes=-1;

            for(Map.Entry<String, Integer> entry : voteCount.entrySet()){
                if(entry.getValue()>maxVotes){
                    maxVotes=entry.getValue();
                    bestLabel=entry.getKey();
                }
            }
            predictions.add(bestLabel);

        }

        return predictions;

    }

    private Double calculateDistance(List<Double> vectorA, List<Double> vectorB) {
        if (vectorA.size() != vectorB.size()) {
            throw new IllegalArgumentException();
        }

        Double sum=0.0;
        for (int i = 0; i < vectorA.size(); i++) {
            Double diff = vectorA.get(i) - vectorB.get(i);
            sum+=diff*diff;
        }
        return Math.sqrt(sum);
    }
    private class Neighbor implements Comparable<Neighbor> {
        double distance;
        String label;

        public Neighbor(double distance, String label) {
            this.distance = distance;
            this.label = label;
        }
        @Override
        public int compareTo(Neighbor other) {
            return Double.compare(this.distance, other.distance);
        }
    }
}

