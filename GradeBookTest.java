import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GradeBookTest {
private GradeBook g1;
 private GradeBook g2;
	@BeforeEach
	void setUp() throws Exception {
		g1= new GradeBook(5);
		g1.addScore(1);
		g1.addScore(2);
		g1.addScore(1);
	
		g2= new GradeBook(5);
		g2.addScore(3);
		g2.addScore(4);
		
	}

	@AfterEach
	void tearDown() throws Exception {
		g1 = null;
		g2=null;
	}

	@Test
	void testAddScore() {
		
		assertTrue("Scores  1.0 2.0 1.0 ".equals(g1.toString()));
		assertTrue("Scores  3.0 4.0 ".equals(g2.toString()));
		assertEquals(3,g1.getScoreSize());
		assertEquals(2,g2.getScoreSize());
	}
	@Test
	void testSum() {
		assertEquals(4,g1.sum());
		assertEquals(7,g2.sum());
	}

	@Test
	void testMinimum() {
		assertEquals(1,g1.minimum());
		assertEquals(3,g2.minimum());
	}

	@Test
	void testFinalScore() {
	assertEquals(3,g1.finalScore());
	assertEquals(4,g2.finalScore());
	}

	@Test
	void testGetScoreSize() {
		fail("Not yet implemented");
	}

	@Test
	void testToString() {
		fail("Not yet implemented");
	}

}
