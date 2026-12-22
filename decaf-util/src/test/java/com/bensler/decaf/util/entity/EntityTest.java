package com.bensler.decaf.util.entity;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Objects;

import org.junit.jupiter.api.Test;

class EntityTest {

  static class SomethingA extends Entity {

    SomethingA(Integer id) {
      super(id);
    }

  }

  static class SomethingB extends Entity {

    SomethingB(Integer id) {
      super(id);
    }

  }

  @Test
  void entityEquality() {
    final SomethingA somethingA1 = new SomethingA(1);
    final SomethingA somethingA2 = new SomethingA(2);
    final SomethingB somethingB1 = new SomethingB(1);

    assertFalse(Objects.equals(somethingA1, somethingA2));
    assertFalse(Objects.equals(somethingA2, somethingA1));
    assertTrue(Objects.equals(somethingA1, somethingA1));
    assertTrue(Objects.equals(somethingA1, new SomethingA(1)));

    assertFalse(Objects.equals(somethingA1, somethingB1));
    assertFalse(Objects.equals(somethingA2, somethingA1));
  }

  @Test
  void entityReferenceEquality() {
    final SomethingA somethingA1 = new SomethingA(1);
    final EntityReference<SomethingA> refA1 = new EntityReference<>(somethingA1);
    final SomethingA somethingA2 = new SomethingA(2);
    final SomethingB somethingB1 = new SomethingB(1);

    assertFalse(Objects.equals(somethingA1, refA1));
    assertFalse(Objects.equals(somethingA2, refA1));

    assertTrue(Objects.equals(new EntityReference<>(somethingB1), new EntityReference<>(SomethingB.class, somethingB1.getId())));
  }

}
