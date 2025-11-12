package com.deepsea.explorer.command;

import com.deepsea.explorer.model.Grid;
import com.deepsea.explorer.model.Probe;

public interface Command {
    void execute(Probe probe, Grid grid);
}