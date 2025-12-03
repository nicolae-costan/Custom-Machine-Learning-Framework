package org.example.Evaluation;

import org.example.Core.Instance;

import java.util.List;

public class ConfusionMatrix {
    private int tp=0;
    private int tn=0;
    private int fp=0;
    private int fn=0;

    public ConfusionMatrix(List<Instance<Double, String>> testData,List<String> predictions, String positiveLabel) {
        for(int i=0;i<testData.size();i++){
            String actual=testData.get(i).getOutput();
            String predicted=predictions.get(i);

            if(actual.equals(positiveLabel)){
                if(predicted.equals(positiveLabel)){
                    tp++;
                }
                else{
                    fn++;
                }
            }else{
                if(predicted.equals(positiveLabel)){
                    fp++;
                }else{
                    tn++;
                }
            }

        }
    }
    @Override
    public String toString() {
        return String.format(
                "Confusion Matrix:\n" +
                        "                Predicted Pos    Predicted Neg\n" +
                        "Actual Pos      %5d (TP)      %5d (FN)\n" +
                        "Actual Neg      %5d (FP)      %5d (TN)\n",
                tp, fn, fp, tn
        );
    }
}
