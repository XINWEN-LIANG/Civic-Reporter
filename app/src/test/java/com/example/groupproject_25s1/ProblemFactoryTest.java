package com.example.groupproject_25s1;

import com.example.groupproject_25s1.softwareconstruction.ui.problem.BarrierFreeFacilitiesDamage;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.BusStationDamage;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.DrainageSystemBlocked;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.ElectricitySupportDamage;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.FireFightingFacilities;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.FitnessEquipmentDamage;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.HandrailDamage;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.LampBroken;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.PedestrianPathsOccupied;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.PublicDrinkingWaterPointsDamage;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.PublicGreenSpaceDamage;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.PublicSurveillanceDamage;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.PublicToiletProblem;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.PublicWifiDamage;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.RoadProblem;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.TelephoneBoothDamage;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.TrafficLightDamage;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.UrbanNoise;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.VegetationNeedPruning;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.WaterPollution;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.Littering;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.DisableEquipmentDamage;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.HeatingDamage;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.Problem;
import com.example.groupproject_25s1.softwareconstruction.ui.problem.ProblemFactory;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertNull;


public class ProblemFactoryTest {




    @Test
    // Valid input "Submit lamp broken" should produce a LampBroken instance.
    public void createProblemLampBroken() {
        Problem p = ProblemFactory.creatProblem("Submit lamp broken");
        assertNotNull(p);
        assertTrue("Should be LampBroken", p instanceof LampBroken);
    }


    @Test
    // Valid input "Submit fire-fighting facilities" should create a FireFightingFacilities instance
    public void testCreateFireFightingFacilities() {
        Problem p = ProblemFactory.creatProblem("Submit fire-fighting facilities");
        assertNotNull(p);
        assertTrue("Expected FireFightingFacilities", p instanceof FireFightingFacilities);
    }

    @Test
    // Valid input "Submit handrail damage" should produce a HandrailDamage instance
    public void testCreateHandrailDamage() {
        Problem p = ProblemFactory.creatProblem("Submit handrail damage");
        assertNotNull(p);
        assertTrue(p instanceof HandrailDamage);
    }


    //Valid input "Submit bus station damage" should produce a BusStationDamage instance
    @Test
    public void testCreateBusStationDamage() {
        Problem p = ProblemFactory.creatProblem("Submit bus station damage");
        assertNotNull(p);
        assertTrue(p instanceof BusStationDamage);
    }

    @Test
    // Valid input "Submit water pollution" should produce a WaterPollution instance
    public void testCreateWaterPollution() {
        Problem p = ProblemFactory.creatProblem("Submit water pollution");
        assertNotNull(p);
        assertTrue(p instanceof WaterPollution);
    }


    @Test
    // Valid input "Submit road problem" should produce a RoadProblem instance.
    public void createProblemRoadProblem() {
        Problem p = ProblemFactory.creatProblem("Submit road problem");
        assertNotNull(p);
        assertTrue(p instanceof RoadProblem);
    }


    @Test
    // Valid input "Submit fitness equipment damage" should produce FitnessEquipmentDamage.
    public void createProblemFitnessEquipmentDamage() {
        Problem p = ProblemFactory.creatProblem("Submit fitness equipment damage");
        assertNotNull(p);
        assertTrue(p instanceof FitnessEquipmentDamage);
    }


    @Test
    // Valid input "Submit barrier-free facilities damage" should produce BarrierFreeFacilitiesDamage.
    public void createProblemBarrierFreeFacilitiesDamage() {
        Problem p = ProblemFactory.creatProblem("Submit barrier-free facilities damage");
        assertNotNull(p);
        assertTrue(p instanceof BarrierFreeFacilitiesDamage);
    }


    @Test
    // Valid input "Submit public wifi damage" should produce PublicWifiDamage.
    public void createProblemPublicWifiDamage() {
        Problem p = ProblemFactory.creatProblem("Submit public wifi damage");
        assertNotNull(p);
        assertTrue(p instanceof PublicWifiDamage);
    }


    @Test
    // Unknown input should return null.
    public void createProblemUnknownString() {
        Problem p = ProblemFactory.creatProblem("Submit something else");
        assertNull("Unexpected input should yield null", p);
    }



    // Null input trigger NullPointerException.
    @Test(expected = NullPointerException.class)
    public void createProblemNullInput() {
        ProblemFactory.creatProblem(null);
    }


}
