package org.example.Core;

import java.util.List;

public interface Model<F,L> {

    void train(List<Instance<F, L>> instance);

    List<L> test(List<Instance<F, L>> instance);
}
