package org.example.Evaluation;

import org.example.Core.Instance;

import java.util.List;

public class MatthewsCorrelationCoefficient <L,F> implements EvaluationMeasure<L,F>{
    private F positiveClass;

    public MatthewsCorrelationCoefficient(F positiveClass){
        this.positiveClass = positiveClass;
    }

    @Override
    public double evaluate(List<Instance<L, F>> testData, List<F> predictions) {
        long tp=0;
        long tn=0;
        long fp=0;
        long fn=0;

        for(int i=0;i<testData.size();i++){
            F actual=testData.get(i).getOutput();
            F predicted=predictions.get(i);

            if (actual.equals(positiveClass)) {
                if (predicted.equals(positiveClass))
                    tp++;
                else
                    fn++;
            } else {
                if (predicted.equals(positiveClass))
                    fp++;
                else
                    tn++;
            }
        }
        double numerator=(double) tp*tn-(double)fp*fn;
        double denominator = Math.sqrt((tp + fp) * (tp + fn) * (tn + fp) * (tn + fn));

        if(denominator==0){
            return 0.0;
        }
        return numerator/denominator;
    }
}
