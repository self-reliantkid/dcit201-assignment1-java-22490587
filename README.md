### Senanu Yao Folikumah
### 22490587
### [Public repo link](https://github.com/self-reliantkid/dcit201-assignment1-java-22490587)



## How to Run

### Project
For HTTPS: 
``git clone https://github.com/self-reliantkid/dcit201-assignment1-java-22490587.git``

For SSH: ``git clone git@github.com:self-reliantkid/dcit201-assignment1-java-22490587.git``

and then,
``cd dcit201-assignment1-java-22490587``

### Question 1
```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2
```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3
```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4
```
cd q4-abstraction
javac *.java
java NotificationTest
```



## Output of Questions

### Question 1
```
Deposit 6000 to sena: true
Deposit -200 to rose: false
Withdraw from sena with wrong pin: false
Withdraw from sena with right pin: true
Transfer from sena to rose: true
Withdraw from rose: false
Withdraw from sena above limit: false
Change pin for rose: true
Invalid phone number caught
Senanu Folikumah (023****955): GHS 5450.00
Rosemary Folikumah (024****663): GHS 300.00
```

### Question 2
```
Reg: GT-1246-26 | Capacity: 15 | Route: Tema
Fare for 20km trip: 18.5

Reg: AK-2313-25 | Capacity: 4 | A/C: true
Fare for 20km trip: 54.0

Reg: GR-2908-22 | Capacity: 50 | Company: STC
Fare for 20km trip: 200.0

Reg: GN-3455-25 | Capacity: 70 | Company: VIP | Wi-Fi: true
Fare for 20km trip: 345.0
```

### Question 3
```
Staff ID: 34689, Name: Baaba, Role: Salaried, Pay: 4000.0
Staff ID: 22345, Name: Silas, Role: Hourly, Pay: 8750.0
Staff ID: 12467, Name: Hannah, Role: Commission, Pay: 8691.0
Staff ID: 23455, Name: Sam, Role: Intern, Pay: 1200.0

Total Payroll: 22641.0
Regular bonus for Silas: 875.0
12% bonus for Silas: 1050.0
Baaba is on a fixed amount.
Silas worked for 170.0 hours.
Hannah sold 23455.0 worth of items.
Sam is on a fixed amount.
```

### Question 4
```
Channel: SMS
Recipient: 0246778991
Message: Hello
Cost: 0.05

Channel: Email
Recipient: del@gmail.com
Message: Glad to reach you
Cost: 0.0

Channel: Push
Recipient: tok_234678954
Message: This is a test push notificati...
Cost: 0.0

Couldn't send message

Channel: SMS
Recipient: 0256793891
Message: Write an abstract class Notifi...
Cost: 0.45

Total cost: 0.5
SMS to 0246778991 scheduled for 25/12/2026 23:03
Email to del@gmail.com scheduled for 25/12/2026 23:03
SMS to 0256793891 scheduled for 25/12/2026 23:03
```



## Answers to _"In Your README"_
### Question 1
The class has no `setBalance()` to prevent users from setting false balances to their accounts
`getPin()` doesn't exist to prevent unauthorized access to a user's pin.
An attacker can see the `balance` of a user without having to enter a pin and can set any amount to `balance`.


### Question 2
**Class Hierarchy**
```
                    Vehicle 
                      |
     -------------------------------------
     |                |                  |
   Trotro           Taxi            IntercityBus
                                         |
                                       VipBus
```

**Override to `getRegistrationNumber()`**
```
java: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```
The `getRegistrationNumber()` method in the `Vehicle` class is final and cannot be overridden in the subclass Taxi. 


### Question 3
**Compile-time polymorphism:** The two `calculateBonus()` methods in the `Payroll` class

**Run-time polymorphism:** `toString()`, `calculatePay()` and `getRole()` used across the other classes.

Each employee object prints the correct role due to dynamic method dispatch. This occurs when the method is run from the object and not the type of the variable (`Employee`).


### Question 4
```
java: Notification is abstract; cannot be instantiated
```
Abstract classes hold implementation details and cannot be used to create objects because some of its methods have no body.

`Notification` is an abstract class because all the three classes share essential methods, but `Schedulable` is an interface because only `SmsNotification` and `EmailNotification` need to be scheduled.


## Usage of AI tools
### AI Overview (from Google Search) 
- I used it as a means to figure out if a thrown exception was expected to carry a mandatory message.
I found out that it wasn't required.
- I also used it to get the syntax for a foreach loop in Java.
- I used it to find the syntax for `List` and `ArrayList`.

### Claude
- To review my code and spot bugs.
- Explain concepts such as `matches()` and `substring()`.
- To understand compile-time polymorphism and run-time polymorphism.