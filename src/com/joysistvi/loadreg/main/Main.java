
package com.joysistvi.loadreg.main;

import java.util.Scanner;

public class Main {
        static Scanner scanner = new Scanner(System.in);
    static double loadBalance = 100.0;
    
    
    public static void main(String[] args) {
        // clearScreen  
        validateUssdCode();
         
         while (true) {
             
             try {
                 clearScreen();
                 mainMenu();
                 
             } catch (Exception e) {
                 System.out.println("Invalid Input! Please enter a number");
                 scanner.nextLine();
             }
             
         }
         
    }
    
    
   public static void validateUssdCode() {
        System.out.println("Dial *123# to access Sun Services ");
       System.out.println("Enter USSD Code:  ");
       String ussdCode = scanner.nextLine();
       
       // validation
       if (ussdCode.isEmpty() || !ussdCode.equals("*123#")) {
           System.out.println("Invalid USSD Code. Exiting...");
           System.exit(0); // 
       }
       
       mainMenu();
       
       
   } 
    public static  void mainMenu() {
       try {
        System.out.println("**   Load Registration   **");
        System.out.println("   [1] Power of All Promos");
        System.out.println("   [2] Magic Data Promos");
        System.out.println("   [3] All Data Promos");
        System.out.println("   [4] Giga Promos");
        System.out.println("   [5] High Volume Magic Data Promos");
        System.out.println("   [6] Power Share Promos");
        System.out.println("   [7] Magic Calls Promos");
        System.out.println("   [8] Triple Data Promos");
        System.out.println("   [9] Double Giga Promos");
        System.out.println("   [10] Roam Lite Promos");
        System.out.println("   [11] Check Balance");
        System.out.println("   [12] Exit");
        System.out.print("Enter Your Choice: ");
        
        int mainMenuChoice = scanner.nextInt();
        
        switch(mainMenuChoice) {
            case 1:
                PowerofAllPromo();
                break;
             
            case 2:
               MagicDataPromo();
                break;
                
            case 3:
                AllDataPromo();
                break;
                
            case 4: 
                GigaPromo();
                break;
            
            case 5:
                HighVolumeMagicDataPromo();
                break;
                
            case 6:
               PowerSharePromo();
                break;
                
            case 7:
                MagicCallsPromo();
                break;
                
            case 8:
                TripleDataPromo();
                break;
                
            case 9:
                DoubleGigaPromo();
                break;
                
            case 10:
                RoamLitePromo();
                break;
                
            case 11:
                checkBalance();
                break;
               
            default: 
                System.out.println("Invalid Choice!");
        }
        
       } catch (Exception e) {
           System.out.println("Invalid input! Please enter a number.");
           scanner.nextLine();
        
    }
    }
    
    
    public static void PowerofAllPromo() { 
        try {
        System.out.println("   Enjoy Power All Promos!");
        System.out.println("    [1] 7 Day for P99 | 8 GB open-access data + Unlimited TikTok everyday + Unli Texts to All Networks.");
        System.out.println("    [2] 7 Days for P149 | 12 GB open-access data + Unlimited TikTok everyday + Unli Calls & Texts to All Networks.");
        System.out.println("    [3] Back");
        int PowerofAllPromo = scanner.nextInt();
        
        System.out.print("Enter Your Choice: ");
        
        switch (PowerofAllPromo) {
            case 1:
                SubscriptionConfirmation (
                "Power ALL 99",
                        "7 Days",
                        99
                ) ;
                break;
             
            case 2:
                SubscriptionConfirmation (
                      "Power ALL 149",
                        "7 Days",
                        149
                );
                break;
                
            case 3:
                mainMenu();
                break;
                   
            default:
                System.out.println("Invalid Choice!");
        }
        } catch (Exception e) {
            System.out.println("Invalid Input! Please enter a number");
            scanner.nextLine();
    }
    }
    
    
    public static void MagicDataPromo() {
      try {
        System.out.println("   Enjoy Magic Data Promo! (No Expiry Data) ");
        System.out.println("   [1] 7 for P99 | 2 GB open-access data.");
        System.out.println("   [2] 15 for P149 | 2 GB open-access data + 50 mins All-Net Calls + 50 All-Net Texts. | 24 GB open-access data.");
        System.out.println("   [3] 15 for P149 | 24 GB open-access data.");
        System.out.println("   [4] Back");
        int MagicDataPromo = scanner.nextInt();
        
        System.out.print("Enter your Choice: ");
        
        switch (MagicDataPromo) {
            case 1: 
                 SubscriptionConfirmation (
                         "Magic Data 99",
                         "7 Days",
                         99
                 );
                         
                break;
                
            case 2:
                 SubscriptionConfirmation (
                         "Magic Data 149",
                         "15 Days",
                         149
                 );
                break;
                
            case 3:
                 SubscriptionConfirmation (
                         "Magic Data 149",
                         "15 Days",
                         149
                 );
                break;
                
            case 4:
                mainMenu();
                break;
                
            default:
                System.out.println("Invalid Choice");
        }
      } catch (Exception e) {
          System.out.println("Invalid Input! Please enter a number");
          scanner.nextLine();
    }
    }
    
    public static void AllDataPromo() {
        try {
        System.out.println("     Enjoy All Data Promo!");
        System.out.println("      [1] 7 Days for P99 | 6 GB shareable data for all sites.");
        System.out.println("      [2] 7 Days for 149 | 6 GB shareable data for all sites + Unlimited Calls & Texts to All Networks.");
        System.out.println("      [3] Back");
        int AllDataPromo = scanner.nextInt();
        
        System.out.print("Enter Your Choice: ");
        
        switch (AllDataPromo) {
            case 1:
                 SubscriptionConfirmation (
                         "All Data 99",
                         "7 Days",
                         99
                 );
                break;
                
            case 2:
                 SubscriptionConfirmation (
                         "All Data 149",
                         "7 Days",
                         149
                 );
                break;
                
            case 3:
                mainMenu();
                break;
                
            default:
                System.out.println("Invalid Choice");
        }
        
        } catch (Exception e) {
            System.out.println("Invalid Input! Please enter a number");
            scanner.nextLine();
    }
    }

    public static void GigaPromo() {
        try {
        System.out.println("        Enjoy Giga Promos!");
        System.out.println("        [1] Giga video 99 for 7 Days | 2 GB open-access data + 1 GB every day for YouTube, Netflix, and Smart Livestream.");
        System.out.println("        [2] Giga Stories 99 for 7 Days | 2 GB open-access data + 1 GB every day for TikTok, Instagram, Facebook, and X (Twitter)");
        System.out.println("        [3] Back");
        int GigaPromo = scanner.nextInt();
        
        System.out.print("Enter Your Choice: ");
        
        switch (GigaPromo) {
            case 1:
                 SubscriptionConfirmation (
                         "Giga video 99",
                         "7 Days",
                         99
                 );
                break;
                
            case 2:
                 SubscriptionConfirmation (
                         "Giga stories 99",
                         "7 Days",
                         99
                 );
                break;
                
            case 3:
                mainMenu();
                break;
                
            default:
                System.out.println("Invalid Choice!");
        }
        } catch (Exception e) {
            System.out.println("Invalid Input! Please enter your number");
            scanner.nextLine();
        }
    }
   
    public static void HighVolumeMagicDataPromo() {
        try {
        System.out.println("      Enjoy High Volume Magic Data Promos");
        System.out.println("      [1] Magic Data 499 | No Expiry! | 36 GB open-access data.");
        System.out.println("      [2] Magic Data 599 | No Expiry | 48 GB open-access data.");
        System.out.println("      [3] Magic Data +749 | No Expiry! | 48 GB open-access data + 300 mins All-Net Calls + 300 All-Net Texts.");
        System.out.println("      [4] Back");
        int HighVolumeMagicDataPromo = scanner.nextInt();
        
        System.out.print("Enter Your Choice: ");
        
        switch (HighVolumeMagicDataPromo) {
            case 1:
                 SubscriptionConfirmation (
                         "High volume Magic Data 499",
                         "No Expiry",
                         499
                 );
                break;
                
            case 2:
                 SubscriptionConfirmation (
                         "High volume Magic Data 599",
                         "No Expiry",
                         599
                 );
                         
                break;
                
            case 3:
                 SubscriptionConfirmation (
                         "High volume Magic Data 749",
                         "No Expiry",
                         749
                 );
                break;
                
            case 4:
                mainMenu();
                break;
                
            default:
                System.out.println("Invalid Choice!");
                
        }
        } catch (Exception e) {
            System.out.println("Invalid Input! Please enter your number");
            scanner.nextLine();
        }
        }
        
    
    public static void PowerSharePromo() {
        try {
        System.out.println("         Enjoy Power Share Promo!");
        System.out.println("         [1] Power Share 10 for 30 minutes! | Unli TikTok, Facebook and Instagram access ");
        System.out.println("         [2] Power Share 20 for 60 minutes! | Unli TikTok, Facebook and Instagram access");
        System.out.println("         [3] Power Share 40 for 120 minutes! | Unli TikTok, Facebook and Instagram access");
        System.out.println("         [4] Back");
        int PowerSharePromo = scanner.nextInt();
        
        System.out.println("Enter Your Choice: ");
        
        switch (PowerSharePromo) {
            case 1:
                 SubscriptionConfirmation (
                         "Power Share 10",
                         "30 minutes",
                         10
                 );
        
            case 2:
             SubscriptionConfirmation ( 
             "Power Share 20",
             "60 minutes",
             20
             );
             
            case 3:
                 SubscriptionConfirmation (
                         "Power Share 40",
                         "120 minutes",
                         40
                 );
                 
            case 4:
                mainMenu();
                
            default:
                System.out.println("Invalid Choice!");
                
   
        }
        } catch (Exception e) {
            System.out.println("Invalid Input! Please enter your number");
        }
    }
    
    
  public static void MagicCallsPromo() {
      try {
        System.out.println("        Enjoy Magic Calls Promo!");
        System.out.println("       [1] Magic calls for 99 | No Expiry | 50 minutes all-net calls and landline calls");
        System.out.println("       [2] Magic calls for 199 | No Expiry | 150 minutes all-net calls and landline calls");
        System.out.println("       [3] Back");
        int MagicCallsPromo = scanner.nextInt();
        
        System.out.println("Enter your choice");
        
        switch (MagicCallsPromo) {
            case 1:
                SubscriptionConfirmation (
                "Magic Calls 99",
                        "No Expiry",
                        99
           );
            
            case 2:
                SubscriptionConfirmation (
                "Magic Calls 199",
                        "No Expiry",
                        199
                        );
                
            case 3:
               mainMenu();
               
            default:
                System.out.println("Invalid Choice");
            
            
                
        }
    } catch (Exception e) {
            System.out.println("Invalid Input! Please enter your number");
            scanner.nextLine();
  }
  
  public static void TripleDataPromo() {    
      try {
        System.out.println("       Enjoy Triple Data Promos!");
        System.out.println("       [1] Triple Data 75 for 3 Days! | 4GB data for all sites and apps, 1GB data per day for TikTok, IG, FB, X and Kumu, Unli calls, Unli texts" );
        System.out.println("       [2] Triple Data 149 for 7 Days! | 8GB data for all sites and apps, 1GB data per day for TikTok, IG, FB, X and Kumu, Unli calls, Unli text");
        System.out.println("       [3] Triple Data 449 for 30 Days | 12GB data for all sites and apps, 1GB data per day for TikTok, IG, FB, X and Kumu, Unli calls, Unli texts");
        System.out.println("       [4] Back");
        int TripleDataPromo = scanner.nextInt();
        
        System.out.println("Enter your choice: ");
        
        switch (TripleDataPromo) {
            case 1:
                SubscriptionConfirmation (
                "Triple Data 75",
                        "3 Days",
                        75
                        );
                break;
                
            case 2:
                SubscriptionConfirmation (
                "Triple Data 149",
                        "7 Days",
                        149
                );
                break;
            case 3:
                SubscriptionConfirmation (
                "Triple Data 449",
                        "7 Days",
                        449
                );
                break;
            case 4:
                mainMenu();
                break;
            default:
               System.out.println("Invalid Choice!");
        }
    } catch (Exception e) {
        System.out.println("Invalid Input! Please enter your number");
        scanner.nextLine();
    }
  }

     public static void DoubleGigaPromo() {
        try {
         System.out.println("        Enjoy Double Giga Promos!");
        System.out.println("        [1] Double Giga 75 for 3 Days | 3GB data for all sites and apps, 2GB data per day for YouTube, Netflix, Smart Livestream and iWantTFC, Unli calls, Unli texts");
        System.out.println("        [2] Double Giga 149 for 7 Days | 6GB data for all sites and apps, 2GB data per day for YouTube, Netflix, Smart Livestream and iWantTFC, Unli calls, Unli texts");
        System.out.println("        [3] Double Giga 449 for 28 Days | 	14GB data for all sites and apps, 2GB data per day for YouTube, Netflix, Smart Livestream and iWantTFC, Unli calls, Unli texts");
        System.out.println("        [4] Double Giga 899 for 60 Days | 	18GB data for all sites and apps, 2GB data per day for YouTube, Netflix, Smart Livestream and iWantTFC, Unli calls, Unli texts");
        System.out.println("        [5] Doible Giga 1349 for 90 Days | 	12GB data for all sites and apps, 2GB data per day for YouTube, Netflix, Smart Livestream and iWantTFC, Unli calls, Unli texts");
        System.out.println("        [6] Back");
        int DoubleGigaPromo = scanner.nextInt();
        
        System.out.println("Enter your choice: ");
        
        switch (DoubleGigaPromo) {
            case 1: 
                SubscriptionConfirmation (
                "Double Giga 75",
                        "3 Days",
                        75
                        );
                
            case 2: 
                SubscriptionConfirmation (
                "Double Giga 149",
                        "7 Days",
                        149
                );
                
            case 3:
                SubscriptionConfirmation (
                "Double Giga 449",
                        "28 Days",
                        449
                );
                
            case 4: 
                SubscriptionConfirmation (
                "Double Giga 899",
                        "60 Days",
                        889
                );
                
            case 5:
                SubscriptionConfirmation (
                "Double Giga 1349",
                        "90 Days",
                        1349
                );
                
            case 6:
                mainMenu();
                
            default:
                System.out.println("Invalid Choice!");
        }
    } catch (Exception e) {
        System.out.println("Invalid Input! Please enter your number");
        scanner.nextLine();
    }
     }
     
    public static void RoamLitePromo() {
        try {
        System.out.println("      Enjoy Roam Lite Promos!");
        System.out.println("      [1] Roam Lite 150 for 1 Day | 100MB roaming data for all sites and apps" );
        System.out.println("      [2] Roam Lite 250 for 3 Days | 200MB roaming data for all sites and apps");
        System.out.println("      [3] Back");
        int RoamLitePromo = scanner.nextInt();
        
        System.out.println("Enter Your Choice: ");
        
        switch (RoamLitePromo) {
            case 1:
                SubscriptionConfirmation (
                "Roam Lite 150",
                        "1 Day",
                        150
                );
                
            case 2:
                SubscriptionConfirmation (
                "Roam Lite 250",
                        "3 Days",
                        250
                );
                
            case 3:
                mainMenu();
                
            default:
                System.out.println("Invalid Choice!");
               
                
        }
    } catch (Exception e) {
        System.out.println("Invalid Input! Please enter your number");
        scanner.nextLine();
    }
    }
     
     
     public static void SubscriptionConfirmation(String promo, String validity, int price) {
        try {
         System.out.println("-> Get " + promo + "good for" + validity + "Day/s for " + price);
        System.out.println("      [1] Subscribe");
        System.out.println("      [2] Back");
        System.out.println("      [3] Exit");
        System.out.println("Enter Your Choice: ");
        int ConfirmationChoice = scanner.nextInt();
        
        if (ConfirmationChoice == 1) {
            if (loadBalance >= price) {
                loadBalance -= price;
               
                System.out.println("You have enough balance!");
                
                System.out.println("Remaining Balance: P" + loadBalance);
                
            } else {
            System.out.println("Insufficient Load Balance");
            }
        } else if (ConfirmationChoice == 2) {
            mainMenu();
        } else if (ConfirmationChoice == 3) {
            System.out.println("Thank you for using this!");
            System.exit(0);
        } else {
            System.out.println("Invalid Choice!");
        }
        
        
       
    } catch (Exception e) {
        System.out.println("Invalid Input! Please enter your number");
        scanner.nextLine();
    }
     }
     
     
public static void checkBalance() {
            System.out.println("Your current load balance is P" + loadBalance);
           
                
            }
public static void clearScreen() {
   System.out.print("\033[H\033[2J");
    System.out.flush();
}

}

 

  //  Dial Code 
    /*  Main Menu 
       Balance 
       Text Only
       Call Only
        Combo
       Go Surf
    
      */  
