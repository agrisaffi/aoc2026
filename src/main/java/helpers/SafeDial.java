package helpers;

public class SafeDial {
    static final int START = 50;
    static final int MAX = 99;
    int currentLocation;
    int password =0;

    public SafeDial(){
        currentLocation = START;
    }

    public void moveRight(String num){
        int i = Integer.parseInt(num);
        while(i > 0){
            currentLocation++;
            i--;
            if(currentLocation > MAX){
                currentLocation = 0;
            }
            if(currentLocation == 0){
                password++;
            }
        }
//        if(currentLocation == 0){
//            password++;
//        }
    }

    public void moveLeft(String num) {
        int i = Integer.parseInt(num);
        while (i > 0) {
            currentLocation--;
            i--;
            if (currentLocation < 0) {
                currentLocation = MAX;
            }
            if(currentLocation == 0){
                password++;
            }
        }
//        if(currentLocation == 0){
//            password++;
//        }
    }

    public int getPassword(){return this.password;
    }
}
