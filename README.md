# dcit201-assignment1-java-22473285
## ADZIKA ROSE AFI - 22473285
Link to public repository _  https://github.com/Rose1star/dcit201-assignment1-java-22473285

# ENCAPSULATION - MOBILE MONEY WALLET
## Steps - How to run
 1. Create the q1-encapsulation folder, mark as directory
 2. Create the MoMoWallet class
 3. Created a test file(WalletTest) for the folder.
 4. Use the javac *.java to compile the Source code
 5. Use java WalletTest to run the compiled program
    

## Output:
Creating 2 WALLETS.
Wallet is created.

Validating the DEPOSIT:
Valid: 
true
Invalid:
false

SUCCESSFUL WITHDRAWAL :
true
true

Withdrawal with INVALID PIN:
false

TRANSFER between 2 Wallets Successful:
true

Insufficient BALANCE:
false

Daily Limit Test:
false

Change PIN
true

Invalid Phone Number:
Test successful! _ Invalid phone number rejected.

PRINTING WALLETS:
Rose Afi (020****466): GHS 6285.00
Bernice Naa (055****474): GHS 1467.00



### Explanation to why no setBalance() and getPin() 
For setBalance(); Anyone could increase their wallet without depositing any money.
For getPin(); a foreigner can access the secret pin and withdraw money or take any malicious action. 



# INHERITANCE - TRANSPORT FARES

### How to Run

It models a transport company with four vehicle types: Trotro,
Taxi, IntercityBus and VipBus. Shared data and behavior are
written once in the Vehicle class.

1. Create the Vehicle class with the parameter
2. Created Subclass Trotro which adds route
3. Created Taxi, with a fixed capacity and a 20% increase for having air    conditioning
4. Created IntercityBus which adds a company name
5. Created VipBus, which extends from IntercityBus, adds Wi-F and charges   1.5 times he Intercity fare.
6. Wrote a Vehicle testcase to store one of each vehicle in a Vehicle[]
   array and print its details and fare for 20 km.
   

## Text Diagram
Vehicle
   |_____ Trotro
   |_____ Taxi
   |_____ IntercityBus
               |____ VipBus


## OUTPUT
PS C:\dcit201-assignment1-java-22473285\q2-inheritance> java VehicleTest.java
Reg: GE-1245-23| Capacity: 15. | Route  Kaneshie - Dansoman
Fare for 20km - GHS36.0

Reg: TF-2378-20| Capacity: 4. |Air Conditioned: No
Fare for 20km - GHS81.5

Reg: GE-7903-26| Capacity: 35. | Company: Honda
Fare for 20km - GHS701.5

Reg: ZR-5789-27| Capacity: 100. | Company: Tesla | Wi-Fi: Available
Fare for 20km - GHS3002.25




## README CHECK: Error Message
Taxi.java:31: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public final String getRegistrationNumber(){
^
overridden method is final
1 error

### Explanation:
The method has been declared final in the parent class, Vehicle. Therefore, when a child class tries to override it (write a different version), the compiler reports an error.


## How to Run

cd q2-inheritance
javac *.java
java VehicleTest


# POLYMORPHISM - STAFF PAYROLL

## What it does
 Payroll code treats everyone as an Employee, but each object calculates its own pay and reports its own role.

1. Created the Employee parent class with the private parameters: name, staffId and monthlySalary; initialized them and created methods: calculatePay() and getRole().

2. Override toString() in the parent class.

3. Created HourlyEmployee class with 2 additional parameters and a boolean that increases payment by 1.5 of the rate if workhours exceeded 160 hours.

4. Created CommissionEmployee and adds base salary, sales total and commission rate.

5. Intern class is also created with a fixed stipend of GHS 1,200

6. Payroll Class with static methods. It is a helper class that works with employees: it totals their pay, calculates bonuses and describes each person. It holds no data of its own. 


## Answer for README

1. Compile-time polymorphism is shown by the two overloaded calculateBonus() methods in Payroll. They have the same name but different parameters, so the compiler chooses which one to call from the arguments.
   
2. Run-time polymorphism is shown by method overriding. HourlyEmployee and CommissionEmployee override calculatePay(), while HourlyEmployee, CommissionEmployee and Intern override getRole().

3. Each employee prints the correct role even though the array type is Employee[] because the array holds references to the actual subclass objects. Java chooses the version of getRole() at run time based on the object, not on the type of the array. This is called dynamic method dispatch.


## OUTPUT
PS C:\dcit201-assignment1-java-22473285\q3-polymorphism> java PayrollTest.java
22 Bernard Salaried 45000.0
22278459 Eugenia Sarfo Hourly 2200.0
22473285 Adzika Rose Commission 2000.0
11856902 Yvonne Adams Intern 1200.0

Total payroll: GHS 50400.0

10% bonus: GHS 220.0
20% bonus: GHS 440.0

Bernard has a fixed amount
Eugenia Sarfo worked 200.0 hours
Adzika Rose sold GHS 20000.0
Yvonne Adams has a fixed amount

### ABSTRACTION - STUDENT NOTIFICATION SERVICE
## Step to Run
1. Created an abstract class; Notification.
2. An interface, Schedulable was created.
3. Implementation of Notification
4. Implementation of email Notification
5. Implementation of push Notification
6. Development of the Notification Service
7. Testing the application
8. Compilation and Execution.


### Compilation Error
PS C:\dcit201-assignment1-java-22473285\q4-abstraction>  javac NotificationTest.java
NotificationTest.java:6: error: Notification is abstract; cannot be instantiated
Notification n = new Notification("0505687924", "Test");
^
1 error

### Reason for Error
This is because Notification is incomplete. It's marked abstract, and Java doesn't allow you to create an object from an abstract class with new.

## OUTPUT
PS C:\dcit201-assignment1-java-22473285\q4-abstraction> java NotificationTest.java
SENDING NOTIFICATIONS
SMS to 0505687924: Your lecture starts at 7:30 AM...(GHS 0.05).
SMS to 0505687924: Dear University of Ghana commu...(GHS 0.1).
Email to bvnornenyo@gmail.com: Your examination timetable is ...(GHS 0.0).
Push to tok_56879204: You have a new announcement! (GHS 0.0).
Failed: Invalid recipient 0505682

Total Cost: GHS 0.15

SCHEDULING NOTIFICATIONS
SMS scheduled for 2027-07-13 03:00 to 0505687924
SMS scheduled for 2027-07-13 03:00 to 0505687924
Email scheduled for 2027-07-13 03:00 to bvnornenyo@gmail.com

## Statement on Use of AI
I used AI in this work to get understanding to some implementations and reasons why some things are done. The aspects of the code I encountered difficulties were explained and I wrote the code myself with no direct AI use.