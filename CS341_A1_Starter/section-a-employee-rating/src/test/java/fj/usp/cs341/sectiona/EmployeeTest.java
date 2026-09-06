package fj.usp.cs341.sectiona;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class EmployeeTest {

    //Positive tests for rating and bonus eligibility

    @Test
    @DisplayName("Positive: perfect score 100 is rated Outstanding")
    void scoreOf100IsOutstanding() {
        Employee e = new Employee("John", 100);
        assertEquals("Outstanding", e.getRating());
        assertEquals(true, e.isBonusEligible());
    }

    @Test
    @DisplayName("Positive: score 85 is rated Outstanding")
    void scoreOf85IsOutstanding() {
        Employee e = new Employee("John", 85);
        assertEquals("Outstanding", e.getRating());
        assertEquals(true, e.isBonusEligible());
    }

    @Test
    @DisplayName("Positive: score 84 is rated Exceeds Expectations")
    void scoreOf84IsExceedsExpectations() {
        Employee e = new Employee("John", 84);
        assertEquals("Exceeds Expectations", e.getRating());
        assertEquals(true, e.isBonusEligible());
    }

    @Test
    @DisplayName("Positive: score 70 is rated Exceeds Expectations")
    void scoreOf70IsExceedsExpectations() {
        Employee e = new Employee("John", 70);
        assertEquals("Exceeds Expectations", e.getRating());
        assertEquals(true, e.isBonusEligible());
    }

    @Test
    @DisplayName("Positive: score 69 is rated Meets Expectations")
    void scoreOf69IsMeetsExpectations() {
        Employee e = new Employee("John", 69);
        assertEquals("Meets Expectations", e.getRating());
        assertEquals(true, e.isBonusEligible());
    }

    @Test
    @DisplayName("Positive: score 50 is rated Meets Expectations")
    void scoreOf50IsMeetsExpectations() {
        Employee e = new Employee("John", 50);
        assertEquals("Meets Expectations", e.getRating());
        assertEquals(true, e.isBonusEligible());
    }

    @Test
    @DisplayName("Positive: score 0 is rated Needs Improvement")
    void scoreOf0IsNeedsImprovement() {
        Employee e = new Employee("John", 0);
        assertEquals("Needs Improvement", e.getRating());
        assertEquals(false, e.isBonusEligible());
    }

    @Test
    @DisplayName("Positive: score 49 is rated Needs Improvement")
    void scoreOf49IsNeedsImprovement() {
        Employee e = new Employee("John", 49);
        assertEquals("Needs Improvement", e.getRating());
        assertEquals(false, e.isBonusEligible());
    }

    //Bonus eligibility positive tests  

    @Test
    @DisplayName("Positive: score 100 is bonus eligible")
    void scoreOf100IsBonusEligible() {
        Employee e = new Employee("John", 100);
        assertEquals(true, e.isBonusEligible());
    }

    @Test
    @DisplayName("Positive: score 50 is bonus eligible")
    void scoreOf50IsBonusEligible() {
        Employee e = new Employee("John", 50);
        assertEquals(true, e.isBonusEligible());
    }

    @Test
    @DisplayName("Positive: score 49 is not bonus eligible")
    void scoreOf49IsNotBonusEligible() {
        Employee e = new Employee("John", 49);
        assertEquals(false, e.isBonusEligible());
    }

    //Boundary Value Analysis tests

    @Test
    @DisplayName("BVA: score 84 is Exceeds Expectations, 85 is Outstanding")
    void bvaScoreOf85IsOutstanding() {
        Employee above = new Employee("John", 85);
        Employee below = new Employee("John", 84);
        assertEquals("Outstanding", above.getRating());
        assertEquals("Exceeds Expectations", below.getRating());
    }

    @Test
    @DisplayName("BVA: score 69 is Meets Expectations, 70 is Exceeds Expectations")
    void bvaScoreOf70IsExceedsExpectations() {
        Employee above = new Employee("John", 70);
        Employee below = new Employee("John", 69);
        assertEquals("Exceeds Expectations", above.getRating());
        assertEquals("Meets Expectations", below.getRating());
    }

    @Test
    @DisplayName("BVA: score 49 is Needs Improvement, 50 is Meets Expectations")
    void bvaScoreOf50IsMeetsExpectations() {
        Employee above = new Employee("John", 50);
        Employee below = new Employee("John", 49);
        assertEquals("Meets Expectations", above.getRating());
        assertEquals("Needs Improvement", below.getRating());
    }

    //Equivalence Partitioning tests

    @Test
    @DisplayName("EP: score 25 is valid representative of Needs Improvement partition")
    void epScoreOf25IsNeedsImprovement() {
        Employee e = new Employee("John", 25);
        assertEquals("Needs Improvement", e.getRating());
        assertEquals(false, e.isBonusEligible());
    }

    @Test
    @DisplayName("EP: score 60 is valid representative of Meets Expectations partition")
    void epScoreOf60IsMeetsExpectations() {
        Employee e = new Employee("John", 60);
        assertEquals("Meets Expectations", e.getRating());
        assertEquals(true, e.isBonusEligible());
    }

    @Test
    @DisplayName("EP: score 75 is valid representative of Exceeds Expectations partition")
    void epScoreOf75IsExceedsExpectations() {
        Employee e = new Employee("John", 75);
        assertEquals("Exceeds Expectations", e.getRating());
        assertEquals(true, e.isBonusEligible());
    }

    @Test
    @DisplayName("EP: score 90 is valid representative of Outstanding partition")
    void epScoreOf90IsOutstanding() {
        Employee e = new Employee("John", 90);
        assertEquals("Outstanding", e.getRating());
        assertEquals(true, e.isBonusEligible());
    }

    //Negative tests for invalid input

    @Test
    @DisplayName("Negative: null name throws IllegalArgumentException")
    void nameNullThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Employee(null, 50));
    }

    @Test
    @DisplayName("Negative: empty name throws IllegalArgumentException")
    void nameEmptyThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("", 50));
    }

    @Test
    @DisplayName("Negative: whitespace-only name throws IllegalArgumentException")
    void nameWhitespaceThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("   ", 50));
    }

    @Test
    @DisplayName("Negative: score -1 throws IllegalArgumentException")
    void scoreNegativeThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("John", -1));
    }

    @Test
    @DisplayName("Negative: score 101 throws IllegalArgumentException")
    void scoreAbove100ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("John", 101));
    }

    @Test
    @DisplayName("Negative: score -100 throws IllegalArgumentException")
    void scoreNegative100ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("John", -100));
    }

    //Utility method tests

    @Test
    @DisplayName("Utility: getName returns employee name")
    void getNameReturnsEmployeeName() {
        Employee e = new Employee("Alice", 80);
        assertEquals("Alice", e.getName());
    }

    @Test
    @DisplayName("Utility: getScore returns employee score")
    void getScoreReturnsEmployeeScore() {
        Employee e = new Employee("Bob", 75);
        assertEquals(75, e.getScore());
    }

    @Test
    @DisplayName("Utility: getSummary returns formatted string")
    void getSummaryReturnsFormattedString() {
        Employee e = new Employee("Carol", 95);
        assertEquals("Carol - Outstanding - Bonus Eligible", e.getSummary());
    }

    @Test
    @DisplayName("Utility: getSummary with non-bonus eligible score")
    void getSummaryScoreBelow50() {
        Employee e = new Employee("Dave", 40);
        assertEquals("Dave - Needs Improvement - Not Bonus Eligible", e.getSummary());
    }
}