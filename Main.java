interface GPS {
    void navigate();
}

interface musicplayer{
    void playmusic();
}

class Car implements GPS,musicplayer{
    public void navigate(){
        System.out.println("GPS Navigation started");
    }
    public void playmusic(){
        System.out.println("Music is playing");
    }
}

public class Main {
    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.navigate();
        myCar.playmusic();
    }
}
