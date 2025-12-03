package org.example.Evaluation;

import org.example.Core.Instance;

import java.util.List;

public class Precision<L,F> implements EvaluationMeasure<L,F> {
    private F positiveClass;

    public Precision(F positiveClass){
        this.positiveClass = positiveClass;
    }

    @Override
    public double evaluate(List<Instance<L,F>> testData, List<F> predictions) {
        int tp=0;
        int fp=0;

        for(int i=0;i<predictions.size();i++){
            F actual=testData.get(i).getOutput();
            F predicted=predictions.get(i);

            if (predicted.equals(positiveClass)) {
                if (actual.equals(positiveClass)) {
                    tp++;
                } else {
                    fp++;
                }
            }
        }

        if(tp+fp==0){
            return 0.0;
        }
        return (double)tp/(tp+fp);
    }
}
