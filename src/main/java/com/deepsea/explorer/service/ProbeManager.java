package com.deepsea.explorer.service;

import com.deepsea.explorer.model.Direction;
import com.deepsea.explorer.model.Position;
import com.deepsea.explorer.model.Probe;
import org.springframework.stereotype.Service;

@Service
public class ProbeManager {
    private final ProbeService probeService;
    public ProbeManager(ProbeService probeService) {
        this.probeService = probeService;
    }
    public void initializeProbe(String id, Position start, Direction direction) {
        Probe probe = new Probe(start, direction);
        probeService.saveProbe(id, probe);
    }
    public Probe getProbe(String id) {
        return probeService.getProbe(id);
    }}