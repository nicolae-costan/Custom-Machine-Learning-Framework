package org.example.Core;

import java.io.Serializable;
import java.util.List;

public interface Model<F,L> extends Serializable {

    void train(List<Instance<F, L>> instances);

    List<L> test(List<Instance<F, L>> instances);
}
