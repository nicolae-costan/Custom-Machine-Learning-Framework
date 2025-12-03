package org.example.Classifiers;

import org.example.Core.Instance;
import org.example.Core.Model;


import java.io.Serializable;
import java.util.*;

public class DecisionTree implements Model<Double, String> {

    private int maxDepth;
    private Node root;

    public DecisionTree(int maxDepth){
        this.maxDepth=maxDepth;
    }


    @Override
    public void train(List<Instance<Double, String>> instances) {
        this.root=buildTree(instances,0);
    }


    @Override
    public List<String> test(List<Instance<Double, String>> instances) {
        List<String> predictions=new ArrayList<>();
        for(Instance<Double, String> inst:instances){
            predictions.add(predict(this.root, inst));
        }
        return predictions;
    }

    private String predict(Node node, Instance<Double, String> inst) {
        if(node.isLeaf){
            return node.label;
        }

        double val= inst.getInput().get(node.featuresIndex);
        if(val<node.threshold){
            return predict(node.left,inst);
        }
        else{
            return predict(node.right,inst);
        }

    }


    private Node buildTree(List<Instance<Double, String>> data, int depth) {
        String majorityLabel=getMajorityLabel(data);

        if(depth>=maxDepth || isPure(data)||data.isEmpty()){
            return new Node(majorityLabel);
        }

        Split bestSplit=findBestSplit(data);

        if(bestSplit==null||bestSplit.gain==0){
            return new Node(majorityLabel);
        }

        Node node=new Node(bestSplit.featuresIndex, bestSplit.threshold);
        node.left=buildTree(bestSplit.leftData, depth+1);
        node.right=buildTree(bestSplit.rightData, depth+1);
        return node;
    }

    private Split findBestSplit(List<Instance<Double, String>> data) {
        Split best=null;
        double currentGini=calculateGini(data);
        double bestGain=0.0;
        int numFeatures=data.get(0).getInput().size();

        for(int f=0;f<numFeatures;f++){
            int finalF = f;
            data.sort(Comparator.comparingDouble(inst->inst.getInput().get(finalF)));

            for(int i=0;i<data.size()-1;i++){
                double val1=data.get(i).getInput().get(f);
                double val2=data.get(i+1).getInput().get(finalF);
                if(val1==val2){
                    continue;
                }
                double threshold=(val1+val2)/2.0;

                List<Instance<Double,String>> left = new ArrayList<>();
                List<Instance<Double,String>> right = new ArrayList<>();
                for(Instance<Double, String> inst:data){
                    if(inst.getInput().get(f)<threshold){
                        left.add(inst);
                    }else {
                        right.add(inst);
                    }
                }

                double giniLeft=calculateGini(left);
                double giniRight=calculateGini(right);
                double weightedGini=((double) left.size()/data.size()*giniLeft)+((double) right.size()/data.size()*giniRight);
                double gain=currentGini-weightedGini;

                if(gain>bestGain){
                    bestGain=gain;
                    best= new Split(f,threshold,left,right,gain);
                }

            }
        }
        return best;
    }

    private double calculateGini(List<Instance<Double, String>> data) {
        if(data.isEmpty()){
            return 0.0;
        }
        Map<String, Integer> counts = new HashMap<>();

        for(Instance<Double, String> inst:data){
            counts.put(inst.getOutput(), counts.getOrDefault(inst.getOutput(), 0) + 1);
        }

        double impurity=1.0;
        for(int count:counts.values()){
            double prob=(double)count/data.size();
            impurity-=prob*prob;
        }
        return impurity;
    }

    private boolean isPure(List<Instance<Double, String>> data) {
        if(data.isEmpty()){
            return true;
        }
        String first =data.get(0).getOutput();
        for(Instance<Double, String> inst:data){
            if(!inst.getOutput().equals(first)){
                return false;
            }
        }
        return true;
    }

    private String getMajorityLabel(List<Instance<Double, String>> data) {
        if(data.isEmpty()){
            return null;
        }
        Map<String, Integer> counts = new HashMap<>();
        for(Instance<Double, String> inst:data){
            counts.put(inst.getOutput(), counts.getOrDefault(inst.getOutput(), 0) + 1);
        }
        return Collections.max(counts.entrySet(), Map.Entry.comparingByValue()).getKey();
    }

    private static class Node implements Serializable {
        boolean isLeaf;
        String label;
        int featuresIndex;
        double threshold;
        Node left, right;


        public Node(String label){
            this.isLeaf=true;
            this.label=label;
        }

        public Node(int featuresIndex, double threshold){
            this.isLeaf=false;
            this.featuresIndex=featuresIndex;
            this.threshold=threshold;
        }
    }

    private static class Split{
        int featuresIndex;
        double threshold;
        List<Instance<Double, String>> leftData, rightData;
        double gain;

        public Split(int feturesIndex,double threshold, List<Instance<Double, String>> leftData, List<Instance<Double, String>> rightData, double gain){
            this.featuresIndex=feturesIndex;
            this.threshold=threshold;
            this.gain=gain;
            this.leftData=leftData;
            this.rightData=rightData;
        }
    }

}
