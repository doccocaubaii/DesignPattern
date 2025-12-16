package Creational;

abstract class Transport {
  public abstract void deliver();
}

class Truck extends Transport{
  public Truck() {
  }
  public void deliver() {
    System.out.println( "Giao bằng xe tải");
  }
}

class Ship extends Transport {
  public Ship() {
  }
  public void deliver() {
    System.out.println( "Giao bằng tàu");
  }
}

class Plane extends Transport {
  public Plane() {
  }
  public void deliver() {
    System.out.println( "Giao bằng máy bay");
  }
}

abstract class Logistics {
  public abstract Transport createTransport();

  public void planDelivery() {
    Transport transport = createTransport();
    transport.deliver();
  }
}

class RoadLogistics extends Logistics{
  public Transport createTransport() {
    return new Truck();
  }
}

class SeaLogistics extends Logistics{
  public Transport createTransport() {
    return new Ship();
  }
}

class AirLogistics extends Logistics{
  public Transport createTransport() {
    return new Plane();
  }
}

// class Common {
//   public Creational.Logistics getLogistic (String type) {
//     // if (type.equals("truck")) {
//     //  return new Creational.RoadLogistics();
//     // } else
//     // if (type.equals("sea")) {
//     //   return new Creational.SeaLogistics();
//     // } else if (type.equals("air")) {
//     //   return new Creational.AirLogistics();
//     // }
//     // return null;
//
//     try {
//       // String className = readConfigFile("config.txt"); // Giả sử trả về "Creational.SeaLogistics"
//       String className = type; // Giả sử trả về "Creational.SeaLogistics"
//       return (Creational.Logistics) Class.forName(className).getDeclaredConstructor().newInstance();
//     } catch (Exception e) {
//       return null;
//     }
//   }
// }
public class FactoryMethod {

  public static void main(String[] args) {
    String type = args[0];
    // Creational.Logistics logistics = new Common().getLogistic(type);
    // logistics.planDelivery();
    SeaLogistics logistics = new SeaLogistics();
    logistics.planDelivery();

    RoadLogistics roadLogistics = new RoadLogistics();
    roadLogistics.planDelivery();

  }
}
/*** Factory Method
 *
 * */

