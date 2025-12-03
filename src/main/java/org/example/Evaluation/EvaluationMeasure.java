package org.example.Evaluation;
import org.example.Core.Instance;
import java.util.List;

public interface EvaluationMeasure<L,F> {

    double evaluate(List<Instance<L,F>>testData, List<F> predictions);

}
