package test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.pathfinder.FileGraphLoader;
import software.ulpgc.pathfinder.GraphContainer;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FileGraphLoaderTest {

	@TempDir
	Path tmp;

	private GraphContainer load(String... lines) throws IOException {
		File file = tmp.resolve("graph.csv").toFile();
		Files.write(file.toPath(), List.of(lines));
		return new FileGraphLoader(file).load();
	}

	@Test
	void loadsWeightedEdgesFromFile() throws IOException {
		GraphContainer graph = load("A,B,1.0", "B,C,2.0", "A,C,5.0");
		assertEquals(List.of("A", "B", "C"), graph.shortestPathBetween("A", "C"));
		assertEquals(3.0, graph.pathWeightBetween("A", "C"));
	}

	@Test
	void skipsLinesWithWrongNumberOfFields() throws IOException {
		GraphContainer graph = load("A,B,1.0", "linea incorrecta", "B,C");
		assertEquals(1.0, graph.pathWeightBetween("A", "B"));
		assertThrows(IllegalArgumentException.class, () -> graph.pathWeightBetween("A", "C"));
	}

	@Test
	void skipsLinesWithNonNumericWeight() throws IOException {
		GraphContainer graph = load("A,B,1.0", "B,C,peso");
		assertThrows(IllegalArgumentException.class, () -> graph.shortestPathBetween("A", "C"));
	}

	@Test
	void missingFileThrowsIOException() {
		File missing = tmp.resolve("no-existe.csv").toFile();
		assertThrows(IOException.class, () -> new FileGraphLoader(missing).load());
	}
}
