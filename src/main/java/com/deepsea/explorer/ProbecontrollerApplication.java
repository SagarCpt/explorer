package com.deepsea.explorer;

import com.deepsea.explorer.model.Direction;
import com.deepsea.explorer.model.Grid;
import com.deepsea.explorer.model.Position;
import com.deepsea.explorer.model.Probe;
import com.deepsea.explorer.service.ProbeManager;
import com.deepsea.explorer.service.ProbeService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Set;

@SpringBootApplication
public class ProbecontrollerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProbecontrollerApplication.class, args);
	}
	@Bean
	public Grid grid() {
		return new Grid(10, 10, Set.of()); // Default grid, extensible
	}
	@Bean
	public CommandLineRunner initialize(ProbeService probeService) {
		return args -> probeService.saveProbe("default", new Probe(new Position(0, 0), Direction.NORTH));
	}
}
