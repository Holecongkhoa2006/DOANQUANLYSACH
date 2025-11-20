
package Quanlysach;
import Quanlysach.login;
public class Main {
    public static void main(String[] args) {
        new login().setVisible(true); 
        Database.Database.getConnection();
    }
}
