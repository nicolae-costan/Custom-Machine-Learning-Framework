package org.example.Data;

import org.example.Core.Instance;

import javax.imageio.IIOException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class DataLoader {

    public static List<Instance<Double, String>> loadCsv(String filePath) {
        try {
            return Files.lines(Paths.get(filePath))
                    .skip(1)
                    .map(line -> {
                        String[] values = line.split(",");
                        List<Double> features = new ArrayList<>();
                        for (int i =0;i<values.length-1; i++) {
                            try {
                                features.add(Double.parseDouble(values[i]));
                            } catch (NumberFormatException e) {
                               //ignora text din dataset
                            }
                        }

                        String label = values[values.length-1].trim();

                        return new Instance<>(features, label);
                    }).collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static class Split {
        public List<Instance<Double, String>> train;
        public List<Instance<Double, String>> test;

        public Split(List<Instance<Double, String>> train, List<Instance<Double, String>> test) {
            this.train = train;
            this.test = test;
        }
    }

    public static Split splitData(List<Instance<Double, String>> allData, double trainRatio) {
        Collections.shuffle(allData);
        int split = (int) (allData.size()*trainRatio);
        List<Instance<Double, String>> train =allData.subList(0, split);
        List<Instance<Double, String>> test = allData.subList(split, allData.size());
        return new Split(train,test);
    }

}
