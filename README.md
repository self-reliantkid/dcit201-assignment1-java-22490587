### Senanu Yao Folikumah
### 22490587
### [Public repo link](https://github.com/self-reliantkid/dcit201-assignment1-java-22490587)

## How to Run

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

## Answers to _"In Your README"_
### Question 1
The class has no `setBalance()` to prevent users from setting false balances to their accounts
`getPin()` doesn't exist to prevent unauthorised access to a user's pin.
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
The getRegistrationNumber() method in the Vehicle class is final and cannot be overriden in the subclass Taxi. 


## Usage of AI tools
### AI Overview (from Google Search) 
- I used it as a means to figure out of thrown exception was expected to carry a mandatory message.
I found out that it wasn't required.
- I also used it to get the syntax for a foreach loop in Java

### Claude
- To review my code and spot bugs
- Explain concepts such as `matches()` and `substring()`