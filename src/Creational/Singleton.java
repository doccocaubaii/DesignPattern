package Creational;//
// public class DatabaseConnection {
//   // 1. Biến static để giữ thể hiện duy nhất
//   private static volatile DatabaseConnection instance;
//
//   // 2. Constructor là PRIVATE -> Bên ngoài không thể new DatabaseConnection()
//   private DatabaseConnection() {
//   }
//
//   // 3. Phương thức public static để lấy instance
//   public static DatabaseConnection getInstance() {
//     if (instance == null) {                 // Check 1 (no lock)
//       synchronized (DatabaseConnection.class) {
//         if (instance == null) {             // Check 2 (with lock)
//           instance = new DatabaseConnection();
//         }
//       }
//     }
//     return instance;
//   }
// }

public class Singleton {
  private Singleton() {
  }

  private static class Holder {
    private static final Singleton INSTANCE = new Singleton();
  }

  public static Singleton getInstance() {
    return Holder.INSTANCE;
  }
}