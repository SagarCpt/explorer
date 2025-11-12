package com.deepsea.explorer.service;

import com.deepsea.explorer.command.MoveForwardCommand;
import com.deepsea.explorer.model.Direction;
import com.deepsea.explorer.model.Grid;
import com.deepsea.explorer.model.Position;
import com.deepsea.explorer.model.Probe;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ProbeServiceTest {
    @Mock
    private Grid grid;

    private ProbeService probeService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        probeService = new ProbeService(grid);
    }

    @Test
    void executesCommandsOnExistingProbe() {
        // Given a probe saved in service
        Probe probe = new Probe(new Position(0, 0), Direction.NORTH);
        probeService.saveProbe("test", probe);

        // When executing forward command
        Probe updated = probeService.executeCommands("test", List.of(new MoveForwardCommand()));

        // Then probe has moved
        assertThat(updated.getPosition()).isEqualTo(new Position(0, 1));
    }

    @Test
    void throwsExceptionForNonExistentProbe() {
        // When executing on unknown probe
        assertThatThrownBy(() -> probeService.executeCommands("unknown", List.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Probe not found: unknown");
    }
}