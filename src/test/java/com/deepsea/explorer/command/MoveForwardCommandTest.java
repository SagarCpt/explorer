package com.deepsea.explorer.command;

import com.deepsea.explorer.model.Direction;
import com.deepsea.explorer.model.Grid;
import com.deepsea.explorer.model.Position;
import com.deepsea.explorer.model.Probe;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class MoveForwardCommandTest {
    @Test
    void movesForwardWhenPossible() {
        // Given a probe at (0,0) facing NORTH on a clear grid
        Probe probe = new Probe(new Position(0, 0), Direction.NORTH);
        Grid grid = new Grid(10, 10, Set.of());
        Command command = new MoveForwardCommand();

        // When executing move forward
        command.execute(probe, grid);

        // Then probe moves to (0,1) and tracks visit
        assertThat(probe.getPosition()).isEqualTo(new Position(0, 1));
        assertThat(probe.getVisitedPositions()).contains(new Position(0, 1));
    }

    @Test
    void doesNotMoveIntoObstacle() {
        // Given a probe at (0,0) facing EAST with obstacle at (1,0)
        Probe probe = new Probe(new Position(0, 0), Direction.EAST);
        Grid grid = new Grid(10, 10, Set.of(new Position(1, 0)));
        Command command = new MoveForwardCommand();

        // When executing move forward
        command.execute(probe, grid);

        // Then probe stays at (0,0)
        assertThat(probe.getPosition()).isEqualTo(new Position(0, 0));
    }
}