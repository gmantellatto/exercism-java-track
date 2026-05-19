class NeedForSpeed {
    private int speed;
    private int batteryDrain;
    private int battery;
    private int distanceDriven;
    
    NeedForSpeed(int speed, int batteryDrain) {
        this.distanceDriven = 0;
        this.battery = 100;
        this.speed = speed;
        this.batteryDrain = batteryDrain;
    }

    public boolean batteryDrained() {
        return (this.battery < this.batteryDrain);
    }

    public int distanceDriven() {
        return this.distanceDriven;
    }

    public int getSpeed() {
        return this.speed;
    }

    public int getBattery() {
        return this.battery;
    }

    public int getBatteryDrain() {
        return this.batteryDrain;
    }

    public void drive() {
        if(this.battery >= this.batteryDrain) {
            this.distanceDriven += this.speed;
            this.battery -= this.batteryDrain;
        } 
    }

    public static NeedForSpeed nitro() {
        return new NeedForSpeed(50, 4);
    }
}

class RaceTrack {
    private int distance;
    
    RaceTrack(int distance) {
        this.distance = distance;
    }

    public boolean canFinishRace(NeedForSpeed car) {
        double times =  Math.ceil((double) this.distance / car.getSpeed());
        double batteryNeeded = times * car.getBatteryDrain();
        return (car.getBattery() >= batteryNeeded);
    }
}
