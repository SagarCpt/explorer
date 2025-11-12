package com.deepsea.explorer.command;

import com.deepsea.explorer.model.Grid;
import com.deepsea.explorer.model.Probe;

public class TurnRightCommand implements Command {
    @Override
    public void execute(Probe probe, Grid grid) {
        probe.turnRight();
    }
}
