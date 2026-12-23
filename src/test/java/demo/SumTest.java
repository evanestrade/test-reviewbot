package demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SumTest {
  @Test
  void testSum() {
    assertEquals(3, Sum.sum(new int[]{1, 2}));
  }
}
