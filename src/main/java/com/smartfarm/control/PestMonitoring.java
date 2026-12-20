package com.smartfarm.control;

public class PestMonitoring {
    public String classify(String detected){
        switch(detected.toLowerCase()){
            case "monkey":case "goat":case "bird":
                return "Animal";
            case "locust":case "aphid":case "caterpillar":
                return "Insect";
            case "none":
                return "None";
            default:
                return "Unknown";
        }
    }
    public void monitor(boolean motion,String camera){
        String type =classify(camera);
        if(type.equals("Animal")){
            System.out.println("WARNING:" + camera +"detected");
            System.out.println("Action: buzzer and flashing lights ON");
        }
        else if(type.equals("Insect")){
            System.out.println("WARNING:"+camera +"detected");
            System.out.println("Action: inspect and treat the affected crops");
        }
        else if(motion){
            System.out.println("WARNING: unkown movement,check the farm");
        }
        else{
            System.out.println("No threats detected");
        }
    }
    
}
