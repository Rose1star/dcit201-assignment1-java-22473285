public class WalletTest {
   public static void main(String[] args) {

       //1. creating 2 wallets
       System.out.println("\n Creating 2 WALLETS:");
       MoMoWallet Wallet1 = new MoMoWallet("Rose Afi", "0205819466", "2305");
       MoMoWallet Wallet2 = new MoMoWallet("Bernice Naa", "0554279474", "3545");
       System.out.println("Wallet is created.");


        //2. Checking for valid and invalid deposit.
       System.out.println("\n Validating the DEPOSIT:");
       System.out.println(Wallet1.deposit(5000));
       System.out.println(Wallet2.deposit(0));



       //3. Success in withdrawal
       System.out.println("\n SUCCESSFUL WITHDRAWAL:");
       System.out.println(Wallet1.deposit(2345));
       System.out.println(Wallet2.deposit(407));



       //4. withdrawal with wrong pin.
       System.out.println("\n Withdrawal with INVALID PIN:");
       System.out.println(Wallet1.withdraw( 23, "2005"));


       //5. transfer between the wallets
       System.out.println("\n TRANSFER between 2 Wallets Successful:");
       System.out.println(Wallet1.transfer(Wallet2, 1060, "2305"));


       //6. withdrawal > balance
       System.out.println("\n Insufficient BALANCE:");
       System.out.println(Wallet1.withdraw(506000, "2305"));



       //7. withdrawal that breaks the daily limit.
       System.out.println("\n Daily Limit Test:");
       System.out.println(Wallet1.withdraw(40000, "2305"));
       System.out.println(Wallet1.withdraw( 40, "2305"));


       //8. a pin change
       System.out.println("\n Change PIN:");
       System.out.println(Wallet1.changePin("2305","7789"));


       //9. invalid phone number check
       System.out.println("\n Invalid Phone Number.");
       try {
           MoMoWallet invalidWallet = new MoMoWallet("Test User", "34786", "2305");

           System.out.println(" Test failed: Invalid phoneNumber input.");
       }
       catch (IllegalArgumentException error) {
           System.out.println(" Test successful! _ Invalid phone number rejected.");
       }

       // 10. Print both wallets.
       System.out.println("\n  PRINTING WALLETS: " );
       System.out.println(Wallet1);
       System.out.println(Wallet2);






   }


}