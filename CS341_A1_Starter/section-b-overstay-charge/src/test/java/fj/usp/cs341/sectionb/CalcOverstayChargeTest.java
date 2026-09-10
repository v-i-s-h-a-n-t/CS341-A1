package fj.usp.cs341.sectionb;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CalcOverstayChargeTest {

    private static final double DELTA = 0.001;

    // ---- BVA: hours boundaries, Car Visitor ----

    @Test
    @DisplayName("TC-01 [BVA] Invalid hours below minimum (0, 1, 1) -> -1")
    void tc01_InvalidHoursBelowMinimum() {
        assertEquals(-1, CalcOverstayCharge.computeOverstayCharge(0, 1, 1), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(0, 1, 1));
    }

    @Test
    @DisplayName("TC-02 [BVA] Minimum valid hours, Car Visitor Tier 1 (1, 1, 1) -> 2")
    void tc02_MinimumValidHoursCarVisitorTier1() {
        assertEquals(2, CalcOverstayCharge.computeOverstayCharge(1, 1, 1), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(1, 1, 1));
    }

    @Test
    @DisplayName("TC-03 [BVA] Just above minimum, Car Visitor Tier 1 (2, 1, 1) -> 4")
    void tc03_JustAboveMinimumCarVisitorTier1() {
        assertEquals(4, CalcOverstayCharge.computeOverstayCharge(2, 1, 1), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(2, 1, 1));
    }

    @Test
    @DisplayName("TC-04 [BVA] Upper limit, Car Visitor Tier 1 (4, 1, 1) -> 8")
    void tc04_UpperLimitCarVisitorTier1() {
        assertEquals(8, CalcOverstayCharge.computeOverstayCharge(4, 1, 1), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(4, 1, 1));
    }

    @Test
    @DisplayName("TC-05 [BVA] Lower limit, Car Visitor Tier 2 (5, 1, 1) -> 20")
    void tc05_LowerLimitCarVisitorTier2() {
        assertEquals(20, CalcOverstayCharge.computeOverstayCharge(5, 1, 1), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(5, 1, 1));
    }

    @Test
    @DisplayName("TC-06 [BVA] Just above lower limit, Car Visitor Tier 2 (6, 1, 1) -> 24")
    void tc06_JustAboveLowerLimitCarVisitorTier2() {
        assertEquals(24, CalcOverstayCharge.computeOverstayCharge(6, 1, 1), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(6, 1, 1));
    }

    @Test
    @DisplayName("TC-07 [BVA] Just below upper limit, Car Visitor Tier 2 (11, 1, 1) -> 44")
    void tc07_JustBelowUpperLimitCarVisitorTier2() {
        assertEquals(44, CalcOverstayCharge.computeOverstayCharge(11, 1, 1), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(11, 1, 1));
    }

    @Test
    @DisplayName("TC-08 [BVA] Upper limit, Car Visitor Tier 2 (12, 1, 1) -> 48")
    void tc08_UpperLimitCarVisitorTier2() {
        assertEquals(48, CalcOverstayCharge.computeOverstayCharge(12, 1, 1), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(12, 1, 1));
    }

    @Test
    @DisplayName("TC-09 [BVA] Lower limit, Car Visitor Tier 3 with clamp (13, 1, 1) -> 104 + flagged")
    void tc09_LowerLimitCarVisitorTier3WithClamp() {
        assertEquals(104.0, CalcOverstayCharge.computeOverstayCharge(13, 1, 1), DELTA);
        assertTrue(CalcOverstayCharge.isFlaggedForClamping(13, 1, 1));
    }

    @Test
    @DisplayName("TC-10 [BVA] Just above lower limit, Car Visitor Tier 3 with clamp (14, 1, 1) -> 112 + flagged")
    void tc10_JustAboveLowerLimitCarVisitorTier3WithClamp() {
        assertEquals(112.0, CalcOverstayCharge.computeOverstayCharge(14, 1, 1), DELTA);
        assertTrue(CalcOverstayCharge.isFlaggedForClamping(14, 1, 1));
    }

    @Test
    @DisplayName("TC-11 [BVA] Just below maximum, Car Visitor Tier 3 with clamp (47, 1, 1) -> 376 + flagged")
    void tc11_JustBelowMaximumCarVisitorTier3WithClamp() {
        assertEquals(376.0, CalcOverstayCharge.computeOverstayCharge(47, 1, 1), DELTA);
        assertTrue(CalcOverstayCharge.isFlaggedForClamping(47, 1, 1));
    }

    @Test
    @DisplayName("TC-12 [BVA] Maximum valid hours, Car Visitor Tier 3 with clamp (48, 1, 1) -> 384 + flagged")
    void tc12_MaximumValidHoursCarVisitorTier3WithClamp() {
        assertEquals(384.0, CalcOverstayCharge.computeOverstayCharge(48, 1, 1), DELTA);
        assertTrue(CalcOverstayCharge.isFlaggedForClamping(48, 1, 1));
    }

    @Test
    @DisplayName("TC-13 [BVA] Hours above maximum, invalid (49, 1, 1) -> -1")
    void tc13_HoursAboveMaximumInvalid() {
        assertEquals(-1, CalcOverstayCharge.computeOverstayCharge(49, 1, 1), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(49, 1, 1));
    }

    // ---- BVA: Car Resident boundaries ----

    @Test
    @DisplayName("TC-14 [BVA] Minimum valid hours, Car Resident Tier 1 (1, 1, 2) -> 1")
    void tc14_MinimumValidHoursCarResidentTier1() {
        assertEquals(1, CalcOverstayCharge.computeOverstayCharge(1, 1, 2), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(1, 1, 2));
    }

    @Test
    @DisplayName("TC-15 [BVA] Upper limit, Car Resident Tier 1 (12, 1, 2) -> 12")
    void tc15_UpperLimitCarResidentTier1() {
        assertEquals(12, CalcOverstayCharge.computeOverstayCharge(12, 1, 2), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(12, 1, 2));
    }

    @Test
    @DisplayName("TC-16 [BVA] Lower limit, Car Resident Tier 2 (13, 1, 2) -> 39")
    void tc16_LowerLimitCarResidentTier2() {
        assertEquals(39, CalcOverstayCharge.computeOverstayCharge(13, 1, 2), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(13, 1, 2));
    }

    @Test
    @DisplayName("TC-17 [BVA] Maximum valid hours, Car Resident Tier 2 (48, 1, 2) -> 144")
    void tc17_MaximumValidHoursCarResidentTier2() {
        assertEquals(144, CalcOverstayCharge.computeOverstayCharge(48, 1, 2), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(48, 1, 2));
    }

    // ---- BVA: Truck boundaries ----

    @Test
    @DisplayName("TC-18 [BVA] Minimum valid hours, Truck Visitor (1, 2, 1) -> 15")
    void tc18_MinimumValidHoursTruckVisitor() {
        assertEquals(15, CalcOverstayCharge.computeOverstayCharge(1, 2, 1), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(1, 2, 1));
    }

    @Test
    @DisplayName("TC-19 [BVA] Boundary 12h, Truck Visitor (12, 2, 1) -> 180")
    void tc19_Boundary12hTruckVisitor() {
        assertEquals(180, CalcOverstayCharge.computeOverstayCharge(12, 2, 1), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(12, 2, 1));
    }

    @Test
    @DisplayName("TC-20 [BVA] Boundary 13h, Truck Resident (13, 2, 2) -> 195")
    void tc20_Boundary13hTruckResident() {
        assertEquals(195, CalcOverstayCharge.computeOverstayCharge(13, 2, 2), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(13, 2, 2));
    }

    @Test
    @DisplayName("TC-21 [BVA] Maximum valid hours, Truck (48, 2, 1) -> 720")
    void tc21_MaximumValidHoursTruck() {
        assertEquals(720, CalcOverstayCharge.computeOverstayCharge(48, 2, 1), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(48, 2, 1));
    }

    // ---- BVA: invalid vehicle / permit types ----

    @Test
    @DisplayName("TC-22 [BVA] Invalid vehicle type below range (5, 0, 1) -> -1")
    void tc22_InvalidVehicleTypeBelowRange() {
        assertEquals(-1, CalcOverstayCharge.computeOverstayCharge(5, 0, 1), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(5, 0, 1));
    }

    @Test
    @DisplayName("TC-23 [BVA] Invalid vehicle type above range (5, 3, 1) -> -1")
    void tc23_InvalidVehicleTypeAboveRange() {
        assertEquals(-1, CalcOverstayCharge.computeOverstayCharge(5, 3, 1), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(5, 3, 1));
    }

    @Test
    @DisplayName("TC-24 [BVA] Invalid permit type below range (5, 1, 0) -> -1")
    void tc24_InvalidPermitTypeBelowRange() {
        assertEquals(-1, CalcOverstayCharge.computeOverstayCharge(5, 1, 0), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(5, 1, 0));
    }

    @Test
    @DisplayName("TC-25 [BVA] Invalid permit type above range (5, 1, 3) -> -1")
    void tc25_InvalidPermitTypeAboveRange() {
        assertEquals(-1, CalcOverstayCharge.computeOverstayCharge(5, 1, 3), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(5, 1, 3));
    }

    // ---- EP: mid-range valid partitions ----

    @Test
    @DisplayName("TC-26 [EP] Mid-range, Car Visitor Tier 1 (3, 1, 1) -> 6")
    void tc26_MidRangeCarVisitorTier1() {
        assertEquals(6, CalcOverstayCharge.computeOverstayCharge(3, 1, 1), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(3, 1, 1));
    }

    @Test
    @DisplayName("TC-27 [EP] Mid-range, Car Visitor Tier 2 (8, 1, 1) -> 32")
    void tc27_MidRangeCarVisitorTier2() {
        assertEquals(32, CalcOverstayCharge.computeOverstayCharge(8, 1, 1), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(8, 1, 1));
    }

    @Test
    @DisplayName("TC-28 [EP] Mid-range, Car Visitor Tier 3 with clamp (30, 1, 1) -> 240 + flagged")
    void tc28_MidRangeCarVisitorTier3WithClamp() {
        assertEquals(240.0, CalcOverstayCharge.computeOverstayCharge(30, 1, 1), DELTA);
        assertTrue(CalcOverstayCharge.isFlaggedForClamping(30, 1, 1));
    }

    @Test
    @DisplayName("TC-29 [EP] Mid-range, Car Resident Tier 1 (6, 1, 2) -> 6")
    void tc29_MidRangeCarResidentTier1() {
        assertEquals(6, CalcOverstayCharge.computeOverstayCharge(6, 1, 2), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(6, 1, 2));
    }

    @Test
    @DisplayName("TC-30 [EP] Mid-range, Car Resident Tier 2 (20, 1, 2) -> 60")
    void tc30_MidRangeCarResidentTier2() {
        assertEquals(60, CalcOverstayCharge.computeOverstayCharge(20, 1, 2), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(20, 1, 2));
    }

    @Test
    @DisplayName("TC-31 [EP] Mid-range, Truck (10, 2, 2) -> 150")
    void tc31_MidRangeTruck() {
        assertEquals(150, CalcOverstayCharge.computeOverstayCharge(10, 2, 2), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(10, 2, 2));
    }

    // ---- EP: invalid partitions ----

    @Test
    @DisplayName("TC-32 [EP] Negative hours, invalid (-5, 1, 1) -> -1")
    void tc32_NegativeHoursInvalid() {
        assertEquals(-1, CalcOverstayCharge.computeOverstayCharge(-5, 1, 1), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(-5, 1, 1));
    }

    @Test
    @DisplayName("TC-33 [EP] Excessive hours, invalid (100, 1, 1) -> -1")
    void tc33_ExcessiveHoursInvalid() {
        assertEquals(-1, CalcOverstayCharge.computeOverstayCharge(100, 1, 1), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(100, 1, 1));
    }

    @Test
    @DisplayName("TC-34 [BVA] Invalid permit below range, Truck (5, 2, 0) -> -1")
    void tc34_InvalidPermitBelowRangeTruck() {
        assertEquals(-1, CalcOverstayCharge.computeOverstayCharge(5, 2, 0), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(5, 2, 0));
    }

    @Test
    @DisplayName("TC-35 [BVA] Invalid permit above range, Truck (5, 2, 3) -> -1")
    void tc35_InvalidPermitAboveRangeTruck() {
        assertEquals(-1, CalcOverstayCharge.computeOverstayCharge(5, 2, 3), DELTA);
        assertFalse(CalcOverstayCharge.isFlaggedForClamping(5, 2, 3));
    }

    @Test
    @DisplayName("Coverage-only: exercise implicit constructor (not part of UTP)")
    void coverDefaultConstructor() {
        assertDoesNotThrow(CalcOverstayCharge::new);
    }
}
