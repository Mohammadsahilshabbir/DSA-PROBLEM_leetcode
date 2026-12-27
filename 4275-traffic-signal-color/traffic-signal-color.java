class Solution {
    public String trafficSignal(int timer) {
        if(timer==0){
            System.out.println("Green");
            return "Green";
        }
        if(timer==30){
            System.out.println("Orange");
            return "Orange";
        }
        if(timer>30 && timer<=90){
            System.out.println("Red");
            return "Red";
        }
        
        return "Invalid";
    }
}