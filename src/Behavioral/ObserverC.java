package Behavioral;

import java.util.ArrayList;
import java.util.List;

interface Observer {
  public void update(String mesage);
}

class Subject {
  private List<Observer> observers = new ArrayList<Observer>();
  public void attach(Observer observer) {
    observers.add(observer);
  }
  public void detach(Observer observer) {
    observers.remove(observer);
  }
  public void notifyChange(String message) {
    for(Observer observer : observers) {
      observer.update(message);
    }
  }
}

public class ObserverC {
  public static void main(String[] args) {
    Subject subject = new Subject();
    Observer observer1 = new Observer() {
      public void update(String message) {
        System.out.println("Message 1 changed: " + message);
      }
    };
    subject.attach(observer1);
    Observer observer2 = new Observer() {
      public void update(String message) {
        System.out.println("Message 2 changed: " + message);
      }
    };
    subject.attach(observer2);
    subject.notifyChange("Test change state 1");
    subject.detach(observer1);
    subject.notifyChange("Test change state 2");
  }
}


