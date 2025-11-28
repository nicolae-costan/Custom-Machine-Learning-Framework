package org.example.Core;

import java.util.List;

public class Instance<F, L> {
    private List<F> input;

    private L output;

    public Instance(List<F> input, L output) {
        this.input = input;
        this.output = output;
    }

    public List<F> getInput() {
        return this.input;
    }

    public L getOutput() {
        return this.output;
    }

}
