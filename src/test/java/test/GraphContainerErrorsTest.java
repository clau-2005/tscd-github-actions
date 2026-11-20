package test;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleWeightedGraph;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import software.ulpgc.pathfinder.GraphContainer;

import static org.junit.jupiter.api.Assertions.*;

public class GraphContainerErrorsTest {
	private GraphContainer container;

	@BeforeEach
	void setUp() {
		Graph<String, DefaultEdge> graph = new SimpleWeightedGraph<>(DefaultEdge.class);
		graph.addVertex("A");
		graph.addVertex("B");
		graph.addVertex("AISLADO");
		graph.addEdge("A", "B");
		graph.setEdgeWeight("A", "B", 2.5);
		container = new GraphContainer(graph);
	}

	@Test
	void weightBetweenConnectedVertices() {
		assertEquals(2.5, container.pathWeightBetween("A", "B"));
	}

	@Test
	void weightWithUnknownVertexFails() {
		assertThrows(IllegalArgumentException.class, () -> container.pathWeightBetween("A", "Z"));
		assertThrows(IllegalArgumentException.class, () -> container.pathWeightBetween("Z", "A"));
	}

	@Test
	void pathWithUnknownSourceFails() {
		assertThrows(IllegalArgumentException.class, () -> container.shortestPathBetween("Z", "A"));
	}

	@Test
	void noPathBetweenDisconnectedVertices() {
		IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class,
				() -> container.shortestPathBetween("A", "AISLADO"));
		assertTrue(e1.getMessage().contains("No path"));
		IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class,
				() -> container.pathWeightBetween("A", "AISLADO"));
		assertTrue(e2.getMessage().contains("No path"));
	}
}
