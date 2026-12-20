package com.smartfarm.control;

import java.util.ArrayList;
import java.util.List;
public class CropMonitoring {
    private final List<String>reports=new ArrayList<>();

    public boolean isUnhealthy(String leafColor,double soilMoisture){
        return !leafColor.equalsIgnoreCase("green")||soilMoisture < 40;
    }
    public boolean isWeed(String cameraResult){
        return cameraResult.equalsIgnoreCase("weed");
    }
    public void monitor(String crop,String color,double moisture,String camera){
        String report=crop +":"
             +(isUnhealthy(color,moisture)?"Unhealthy":"Healthy")
             +(isWeed(camera)?",weeds detected":",no weeds");
        reports.add(report);
    }
    public void genarateReport(){
        System.out.println("\n===Crop Health Report ===");
        reports.forEach(System.out::println);
    }


    
}
