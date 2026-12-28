package extends1.ex3;

/*
모든 차량에 openDoor()기능을 추가해야 한다.
새로운 HybrogenCar를 추가해야한다.
HybrogenCar는 fillHydrogen() 기능을 통해 수소차를 충전할 수 있다.
*/

public class CarMain {
    static void main(String[] args) {
        ElectricCar eCar = new ElectricCar();
        eCar.charge();
        eCar.move(); //상속으로 처리
        eCar.openDoor(); //상속으로 처리

        GasCar gCar = new GasCar();
        gCar.move(); //상속으로 처리
        gCar.fillUp();
        gCar.openDoor(); //상속으로 처리

        HydrogenCar hCar = new HydrogenCar();
        hCar.move(); //상속으로 처리
        hCar.fillHydrogen();
        hCar.openDoor(); //상속으로 처리
    }
}
