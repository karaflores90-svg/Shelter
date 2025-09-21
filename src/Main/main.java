
package Main;

import Config.config;
import java.util.Scanner;


public class main {
    public static void viewAdopters() {
        String votersQuery = "SELECT * FROM tbl_adopters";
        String[] votersHeaders = {"ID", "Name", "Phone", "Address","Roles"};
        String[] votersColumns = {"a_id", "a_name", "a_phone", "a_address", "roles"};
        config con = new config();
        con.viewRecords(votersQuery, votersHeaders, votersColumns);
    }
    
    public static void main(String[] args) {
        
        config con = new config();
        con.connectDB();
        Scanner inp = new Scanner (System.in);
        char cont;
        
        do{
       
        System.out.println("WELCOME TO SHELTER ADOPTION SYSTEM");
        System.out.println("1.Adopters");
        System.out.println("2.Pets");
        System.out.println("3.Adoption Records");
        System.out.println("4.Exit ");
        System.out.print("Enter Action:");
        int action = inp.nextInt();
        inp.nextLine();
        
        
         switch (action){
             case 1:
                char subCont;
                 do {
                     
                 
                 System.out.println("1.Add Adopters");
                 System.out.println("2.View Adopters");
                 System.out.println("3.Update Adopters");
                 System.out.println("4.Delete Adopters");
                 System.out.println("5.Back ");
                 System.out.print("Enter Choice: ");
                 int choice = inp. nextInt();
                 inp.nextLine();
       
       
         switch (choice){
            case 1:
                System.out.print("Enter  Name: ");
                String name = inp.nextLine();
                System.out.print("Enter Phone: ");
                String phone = inp.nextLine();
                System.out.print("Enter Address: ");
                String add = inp.nextLine();
                System.out.print("Enter Role: ");
                String role = inp.nextLine();
               
                String sql ="INSERT INTO tbl_adopters(a_name, a_phone, a_address,roles)VALUES(?,?,?,?)";
                con.addRecord(sql, name, phone,add, role );
               
                break;
            case 2:
                viewAdopters();
                break;
            case 3:
                viewAdopters();
                System.out.print("Enter Id to Update:");
                int id = inp.nextInt();
                inp.nextLine();
                System.out.print("Enter New Name:");
                String nme = inp.nextLine();
                System.out.print("Enter New Phone:");
                String ph = inp.nextLine();
                System.out.print("Enter New Address:");
                String ad = inp.nextLine();
                System.out.print("Enter New Roles:");
                String rl = inp.nextLine();
                
                sql="UPDATE tbl_adopters SET a_name = ?, a_phone = ?, a_address = ?, roles = ? WHERE a_id = ?";
                con.updateRecord(sql, nme,ph,ad,rl,id );
                break;
            case 4:
                viewAdopters();
                System.out.print("Enter Id to Delete: ");
                int delId = inp.nextInt();
                sql = "DELETE FROM tbl_adopters WHERE a_id = ?";
                con.deleteRecord(sql, delId);
                break;

            case 5:
                System.out.println("Returning to main menu...");
                subCont = 'n'; 
                continue;

                default:
                System.out.println("Invalid choice!");
                        }

                       
                System.out.print("\nKeep going? (y/n): ");
                subCont = inp.next().charAt(0);

                } while (subCont == 'y' || subCont == 'Y');
                    break;

            case 2:
                System.out.println("Pets menu (to be implemented)");
                break;

            case 3:
                System.out.println("Adoption Records menu (to be implemented)");
                break;

            case 4:
                System.out.println("Exiting system...");
                return;
            }

            
                System.out.print("\nKeep going in main menu? (y/n): ");
                cont = inp.next().charAt(0);

        } while (cont == 'y' || cont == 'Y');

        System.out.println("Thank you for using the system. Goodbye!");
    }
}
                
   
