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

## Answers to _"In Your README"_
The class has no `setBalance()` to prevent users from setting false balances to their accounts
`getPin()` doesn't exist to prevent unauthorised access to a user's pin

An attacker can see the `balance` of a user without having to enter a pin and can set any amount to `balance`.


## Usage of AI tools
I used AI Overview (from Google Search) as a means to figure out of thrown exception was expected to carry a mandatory message.
I found out that it wasn't required.