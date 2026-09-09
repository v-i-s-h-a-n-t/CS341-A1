package fj.usp.cs341.sectiona;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class EmployeeTest {

    //Positive tests for rating and bonus eligibility

    @Test
    @DisplayName("Score of 100 is rated Outstanding")
    void scoreOf100IsOutstanding() {
        Employee e = new Employee("John", 100);
        assertEquals("Outstanding", e.getRating());
        assertTrue(e.isBonusEligible());
    }

    @Test
    @DisplayName("Score of 85 is rated Outstanding")
    void scoreOf85IsOutstanding() {
        Employee e = new Employee("John", 85);
        assertEquals("Outstanding", e.getRating());
        assertTrue(e.isBonusEligible());
    }

    @Test
    @DisplayName("Score of 84 is rated Exceeds Expectations")
    void scoreOf84IsExceedsExpectations() {
        Employee e = new Employee("John", 84);
        assertEquals("Exceeds Expectations", e.getRating());
        assertTrue(e.isBonusEligible());
    }

    @Test
    @DisplayName("Score of 70 is rated Exceeds Expectations")
    void scoreOf70IsExceedsExpectations() {
        Employee e = new Employee("John", 70);
        assertEquals("Exceeds Expectations", e.getRating());
        assertTrue(e.isBonusEligible());
    }

    @Test
    @DisplayName("Score of 69 is rated Meets Expectations")
    void scoreOf69IsMeetsExpectations() {
        Employee e = new Employee("John", 69);
        assertEquals("Meets Expectations", e.getRating());
        assertTrue(e.isBonusEligible());
    }

    @Test
    @DisplayName("Score of 50 is rated Meets Expectations")
    void scoreOf50IsMeetsExpectations() {
        Employee e = new Employee("John", 50);
        assertEquals("Meets Expectations", e.getRating());
        assertTrue(e.isBonusEligible());
    }

    @Test
    @DisplayName("Score of 49 is rated Needs Improvement")
    void scoreOf49IsNeedsImprovement() {
        Employee e = new Employee("John", 49);
        assertEquals("Needs Improvement", e.getRating());
        assertFalse(e.isBonusEligible());
    }

    @Test
    @DisplayName("Score of 0 is rated Needs Improvement")
    void scoreOf0IsNeedsImprovement() {
        Employee e = new Employee("John", 0);
        assertEquals("Needs Improvement", e.getRating());
        assertFalse(e.isBonusEligible());
    }

    //Bonus eligibility positive tests  

    @Test
    @DisplayName("Score of 100 is bonus eligible")
    void scoreOf100IsBonusEligible() {
        Employee e = new Employee("John", 100);
        assertTrue(e.isBonusEligible());
    }

    @Test
    @DisplayName("Score of 50 is bonus eligible")
    void scoreOf50IsBonusEligible() {
        Employee e = new Employee("John", 50);
        assertTrue(e.isBonusEligible());
    }

    @Test
    @DisplayName("Score of 49 is not bonus eligible")
    void scoreOf49IsNotBonusEligible() {
        Employee e = new Employee("John", 49);
        assertFalse(e.isBonusEligible());
    }

    //Boundary Value Analysis tests

    @Test
    @DisplayName("BVA score of 100 is Outstanding (Valid), 101 is an invalid score")
    void bvaScoreAtUpperMostBoundary() {
        Employee above = new Employee("John", 100);
        assertEquals("Outstanding", above.getRating());
        assertTrue(above.isBonusEligible());
        assertThrows(IllegalArgumentException.class, () -> new Employee("John", 101));
    }

    @Test
    @DisplayName("BVA score of 84 is Exceeds Expectations, 85 is Outstanding")
    void bvaScoreOf85IsOutstanding() {
        Employee above = new Employee("John", 85);
        Employee below = new Employee("John", 84);
        assertEquals("Outstanding", above.getRating());
        assertEquals("Exceeds Expectations", below.getRating());
    }

    @Test
    @DisplayName("BVA score of 69 is Meets Expectations, 70 is Exceeds Expectations")
    void bvaScoreOf70IsExceedsExpectations() {
        Employee above = new Employee("John", 70);
        Employee below = new Employee("John", 69);
        assertEquals("Exceeds Expectations", above.getRating());
        assertEquals("Meets Expectations", below.getRating());
    }

    @Test
    @DisplayName("BVA score of 49 is Needs Improvement, 50 is Meets Expectations")
    void bvaScoreOf50IsMeetsExpectations() {
        Employee above = new Employee("John", 50);
        Employee below = new Employee("John", 49);
        assertEquals("Meets Expectations", above.getRating());
        assertEquals("Needs Improvement", below.getRating());
    }

    @Test
    @DisplayName("BVA score of 0 is Needs Improvement (Valid), -1 is an invalid score")
    void bvaScoreAtLowerMostBoundary() {
        Employee below = new Employee("John", 0);
        assertEquals("Needs Improvement", below.getRating());
        assertFalse(below.isBonusEligible());
        assertThrows(IllegalArgumentException.class, () -> new Employee("John", -1));
    }

    //Equivalence Partitioning tests

    @Test
    @DisplayName("EP score of 92 is a valid representative of the Outstanding partition")
    void epScoreOf92IsOutstanding() {
        Employee e = new Employee("John", 92);
        assertEquals("Outstanding", e.getRating());
        assertTrue(e.isBonusEligible());
    }

    @Test
    @DisplayName("EP score of 80 is a valid representative of the Exceeds Expectations partition")
    void epScoreOf80IsExceedsExpectations() {
        Employee e = new Employee("John", 80);
        assertEquals("Exceeds Expectations", e.getRating());
        assertTrue(e.isBonusEligible());
    }

    @Test
    @DisplayName("EP score of 55 is a valid representative of the Meets Expectations partition")
    void epScoreOf55IsMeetsExpectations() {
        Employee e = new Employee("John", 55);
        assertEquals("Meets Expectations", e.getRating());
        assertTrue(e.isBonusEligible());
    }

    @Test
    @DisplayName("EP score of 30 is a valid representative of the Needs Improvement partition")
    void epScoreOf30IsNeedsImprovement() {
        Employee e = new Employee("John", 30);
        assertEquals("Needs Improvement", e.getRating());
        assertFalse(e.isBonusEligible());
    }

    @Test
    @DisplayName("EP score of -1 is an invalid representative of lower most boundary")
    void invalidEpScoreOfLowerMostBoundary() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("John", -1));
    }

    @Test
    @DisplayName("EP score of 101 is an invalid representative of upper most boundary")
    void invalidEpScoreOfUpperMostBoundary() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("John", 101));
    }

    //Negative tests for invalid input

    @Test
    @DisplayName("Null name throws IllegalArgumentException")
    void nullName() {
        assertThrows(IllegalArgumentException.class, () -> new Employee(null, 50));
    }

    @Test
    @DisplayName("Empty name throws IllegalArgumentException")
    void emptyName() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("", 50));
    }

    @Test
    @DisplayName("Whitespace only name throws IllegalArgumentException")
    void whitespaceName() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("   ", 50));
    }

    @Test
    @DisplayName("Score less than 0 throws IllegalArgumentException")
    void negativeScore() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("John", -1));
    }

    @Test
    @DisplayName("Score greater than 100 throws IllegalArgumentException")
    void scoreAbove100() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("John", 101));
    }

    @Test
    @DisplayName("Score of -100 throws IllegalArgumentException")
    void scoreNegative100() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("John", -100));
    }
}