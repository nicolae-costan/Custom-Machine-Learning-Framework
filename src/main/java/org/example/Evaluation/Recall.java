package org.example.Evaluation;

import org.example.Core.Instance;

import java.util.List;

public class Recall <L,F> implements EvaluationMeasure<L,F>{
    private F positiveClass;

    public Recall(F positiveClass){
        this.positiveClass=positiveClass;
    }

    @Override
    public double evaluate(List<Instance<L, F>> testData, List<F> predictions) {
       int tp=0;
       int fn=0;

       for (int i=0;i<testData.size();i++) {
           F actual=testData.get(i).getOutput();
           F predicted=predictions.get(i);

           if(actual.equals(positiveClass))
           {if(predicted.equals(positiveClass)){
                   tp++;
               }else{
                   fn++;
               }
       }
       }
       if(tp+fn==0){
           return 0.0;
       }
        return (double) tp/(tp+ fn);
    }
}
