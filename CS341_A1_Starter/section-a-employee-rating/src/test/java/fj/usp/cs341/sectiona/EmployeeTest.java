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
        Employee employee = new Employee("Anav", 100);
        assertEquals("Outstanding", employee.getRating());
        assertTrue(employee.isBonusEligible());
    }

    @Test
    @DisplayName("Score of 85 is rated Outstanding")
    void scoreOf85IsOutstanding() {
        Employee employee = new Employee("Vishant", 85);
        assertEquals("Outstanding", employee.getRating());
        assertTrue(employee.isBonusEligible());
    }

    @Test
    @DisplayName("Score of 84 is rated Exceeds Expectations")
    void scoreOf84IsExceedsExpectations() {
        Employee employee = new Employee("Anav", 84);
        assertEquals("Exceeds Expectations", employee.getRating());
        assertTrue(employee.isBonusEligible());
    }

    @Test
    @DisplayName("Score of 70 is rated Exceeds Expectations")
    void scoreOf70IsExceedsExpectations() {
        Employee employee = new Employee("Vishant", 70);
        assertEquals("Exceeds Expectations", employee.getRating());
        assertTrue(employee.isBonusEligible());
    }

    @Test
    @DisplayName("Score of 69 is rated Meets Expectations")
    void scoreOf69IsMeetsExpectations() {
        Employee employee = new Employee("Anav", 69);
        assertEquals("Meets Expectations", employee.getRating());
        assertTrue(employee.isBonusEligible());
    }

    @Test
    @DisplayName("Score of 50 is rated Meets Expectations")
    void scoreOf50IsMeetsExpectations() {
        Employee employee = new Employee("Vishant", 50);
        assertEquals("Meets Expectations", employee.getRating());
        assertTrue(employee.isBonusEligible());
    }

    @Test
    @DisplayName("Score of 49 is rated Needs Improvement")
    void scoreOf49IsNeedsImprovement() {
        Employee employee = new Employee("Anav", 49);
        assertEquals("Needs Improvement", employee.getRating());
        assertFalse(employee.isBonusEligible());
    }

    @Test
    @DisplayName("Score of 0 is rated Needs Improvement")
    void scoreOf0IsNeedsImprovement() {
        Employee employee = new Employee("Vishant", 0);
        assertEquals("Needs Improvement", employee.getRating());
        assertFalse(employee.isBonusEligible());
    }

    //Boundary Value Analysis tests

    @Test
    @DisplayName("BVA score of 100 is Outstanding (Valid), 101 is an invalid score")
    void bvaScoreAtUpperMostBoundary() {
        Employee employeeAbove = new Employee("Anav", 100);
        assertEquals("Outstanding", employeeAbove.getRating());
        assertTrue(employeeAbove.isBonusEligible());
        assertThrows(IllegalArgumentException.class, () -> new Employee("Anav", 101));
    }

    @Test
    @DisplayName("BVA score of 84 is Exceeds Expectations, 85 is Outstanding")
    void bvaScoreOf85IsOutstanding() {
        Employee employeeAbove = new Employee("Vishant", 85);
        Employee employeeBelow = new Employee("Anav", 84);
        assertEquals("Outstanding", employeeAbove.getRating());
        assertEquals("Exceeds Expectations", employeeBelow.getRating());
    }

    @Test
    @DisplayName("BVA score of 69 is Meets Expectations, 70 is Exceeds Expectations")
    void bvaScoreOf70IsExceedsExpectations() {
        Employee employeeAbove = new Employee("Vishant", 70);
        Employee employeeBelow = new Employee("Anav", 69);
        assertEquals("Exceeds Expectations", employeeAbove.getRating());
        assertEquals("Meets Expectations", employeeBelow.getRating());
    }

    @Test
    @DisplayName("BVA score of 49 is Needs Improvement, 50 is Meets Expectations")
    void bvaScoreOf50IsMeetsExpectations() {
        Employee employeeAbove = new Employee("Vishant", 50);
        Employee employeeBelow = new Employee("Anav", 49);
        assertEquals("Meets Expectations", employeeAbove.getRating());
        assertEquals("Needs Improvement", employeeBelow.getRating());
    }

    @Test
    @DisplayName("BVA score of 0 is Needs Improvement (Valid), -1 is an invalid score")
    void bvaScoreAtLowerMostBoundary() {
        Employee employeeBelow = new Employee("Vishant", 0);
        assertEquals("Needs Improvement", employeeBelow.getRating());
        assertFalse(employeeBelow.isBonusEligible());
        assertThrows(IllegalArgumentException.class, () -> new Employee("Vishant", -1));
    }

    //Equivalence Partitioning tests

    @Test
    @DisplayName("EP score of 92 falls in the Outstanding partition")
    void epScoreOf92IsOutstanding() {
        Employee employee = new Employee("Anav", 92);
        assertEquals("Outstanding", employee.getRating());
        assertTrue(employee.isBonusEligible());
    }

    @Test
    @DisplayName("EP score of 80 falls in the Exceeds Expectations partition")
    void epScoreOf80IsExceedsExpectations() {
        Employee employee = new Employee("Vishant", 80);
        assertEquals("Exceeds Expectations", employee.getRating());
        assertTrue(employee.isBonusEligible());
    }

    @Test
    @DisplayName("EP score of 55 falls in the Meets Expectations partition")
    void epScoreOf55IsMeetsExpectations() {
        Employee employee = new Employee("Anav", 55);
        assertEquals("Meets Expectations", employee.getRating());
        assertTrue(employee.isBonusEligible());
    }

    @Test
    @DisplayName("EP score of 30 falls in the Needs Improvement partition")
    void epScoreOf30IsNeedsImprovement() {
        Employee employee = new Employee("Vishant", 30);
        assertEquals("Needs Improvement", employee.getRating());
        assertFalse(employee.isBonusEligible());
    }

    @Test
    @DisplayName("EP score of -10 falls in the score below 0 partition")
    void invalidEpScoreBelow0() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Anav", -10));
    }

    @Test
    @DisplayName("EP score of 110 falls in the score above 100 partition")
    void invalidEpScoreAbove100() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Anav", 110));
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
    void scoreBelow0() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Vishant", -1));
    }

    @Test
    @DisplayName("Score greater than 100 throws IllegalArgumentException")
    void scoreAbove100() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Vishant", 101));
    }

    //Accessor and summary method tests

    @Test
    @DisplayName("getName method returns the trimmed name")
    void getName() {
        Employee employee = new Employee("  Vishant  ", 80);
        assertEquals("Vishant", employee.getName());
    }

    @Test
    @DisplayName("getScore method returns score")
    void getScore() {
        Employee employee = new Employee("Anav", 80);
        assertEquals(80, employee.getScore());
    }

    @Test
    @DisplayName("getSummary method for a bonus eligible employee")
    void getBonusEligibleSummary() {
        Employee employee = new Employee("Vishant", 80);
        assertEquals("Vishant - Exceeds Expectations - Bonus Eligible", employee.getSummary());
    }

    @Test
    @DisplayName("getSummary method for a non bonus eligible employee")
    void getNotBonusEligibleSummary() {
        Employee employee = new Employee("Anav", 49);
        assertEquals("Anav - Needs Improvement - Not Bonus Eligible", employee.getSummary());
    }
}