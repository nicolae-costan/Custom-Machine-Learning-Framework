package org.example.Evaluation;
import org.example.Core.Instance;
import org.example.Evaluation.EvaluationMeasure;

import java.util.List;

public class Accuracy<F, L> implements EvaluationMeasure<L, F> {
    @Override
    public double evaluate(List<Instance<F, L>> testData, List<L> predictions) {
        int counter = 0;

        for (int i = 0; i < predictions.size(); i++) {
            if(testData.get(i).getOutput().equals(predictions.get(i))){
                counter++;
            }
        }

        return counter/(double)predictions.size();
    }

}
