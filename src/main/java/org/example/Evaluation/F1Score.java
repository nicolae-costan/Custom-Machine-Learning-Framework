package org.example.Evaluation;

import org.example.Core.Instance;

import java.util.List;

public class F1Score<L,F> implements EvaluationMeasure<L,F> {
    private F positiveClass;

    public F1Score(F positiveClass){
        this.positiveClass = positiveClass;
    }

    @Override
    public double evaluate(List<Instance<L, F>> testData, List<F> predictions) {
        int tp=0;
        int fp=0;
        int fn=0;

        for(int i=0;i<testData.size();i++){
            F actual=testData.get(i).getOutput();
            F predicted=predictions.get(i);

            if(actual.equals(predicted)){
                if(predicted.equals(positiveClass)){
                    tp++;
                }else{
                    fn++;
                }
            }else{
                if(predicted.equals(positiveClass)){
                    fp++;
                }
            }
        }
        double precision = (tp + fp == 0) ? 0.0 : (double) tp / (tp + fp);
        double recall = (tp + fn == 0) ? 0.0 : (double) tp / (tp + fn);

       if(precision+recall==0){
           return 0.0;
       }

        return 2*(precision*recall)/(precision+recall);
    }
}
