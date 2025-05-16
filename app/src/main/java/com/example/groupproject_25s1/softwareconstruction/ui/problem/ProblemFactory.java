package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.TrackFragment;

import java.util.Objects;

public class ProblemFactory {

     public static Problem creatProblem(String inTheList){

         switch (Objects.requireNonNull(inTheList)) {
             case "Submit lamp broken": {
                 return new LampBroken();

             }
             case "Submit road problem": {
                 return new RoadProblem();

             }
             case "Submit fitness equipment damage": {
                 return new FitnessEquipmentDamage();

             }
             case "Submit barrier-free facilities damage": {
                 return new BarrierFreeFacilitiesDamage();

             }
             case "Submit public drinking water points damage": {
                 return new PublicDrinkingWaterPointsDamage();

             }
             case "Submit fire-fighting facilities": {
                 return new FireFightingFacilities();

             }
             case "Submit telephone booth damage": {
                 return new TelephoneBoothDamage();

             }
             case "Submit pedestrian paths occupied": {
                 return new PedestrianPathsOccupied();

             }
             case "Submit drainage system blocked": {
                 return new DrainageSystemBlocked();

             }
             case "Submit public green space damage": {
                 return new PublicGreenSpaceDamage();

             }
             case "Submit elevator failure": {
                 return new ElevatorFailure();

             }
             case "Submit bus station damage": {
                 return new BusStationDamage();

             }
             case "Submit littering": {
                 return new Littering();

             }


             case "Submit public toilet problem": {
                 return new PublicToiletProblem();

             }

             case "Submit urban noise": {
                 return new UrbanNoise();

             }

             case "Submit disable equipment damage": {
                 return new DisableEquipmentDamage();

             }

             case "Submit heating damage": {
                 return new HeatingDamage();

             }

             case "Submit electricity support damage": {
                 return new ElectricitySupportDamage();

             }

             case "Submit handrail damage": {
                 return new HandrailDamage();

             }

             case "Submit traffic light damage": {
                 return new TrafficLightDamage();

             }


             case "Submit animal waste not cleaned up": {
                 return new AnimalWasteNotCleanedUp();

             }


             case "Submit public surveillance damage": {
                 return new PublicSurveillanceDamage();

             }


             case "Submit emergency button damage": {
                 return new EmergencyButtonDamage();

             }


             case "Submit vegetation need pruning": {
                 return new VegetationNeedPruning();

             }


             case "Submit water pollution": {
                 return new WaterPollution();

             }

             case "Submit sidewalk damage": {
                 return new SidewalkDamage();

             }


             case "Submit public wifi damage": {
                 return new PublicWifiDamage();

             }


             case "Submit sign damage": {
                 return new SignDamage();
             }



     }
     return null;


 }
}
