"use strict";

class Account{
    static bankName = "CitiBank";

    static numOfAccounts = 0;

    #balance;

    constructor(owner, initialBalance = 0){
        this.#balance = initialBalance;
        this.owner = owner;
        Account.numOfAccounts++;
    }

    get balance(){
        return this.#balance;
    }

    deposit(amount){
        if( amount <= 0){
            console.log("Invalid deposit amount.");
        } else{
            console.log("Amount deposit successfully.");
            this.#balance += amount;
        }
    }

    withdraw(amount){
        if(amount <= 0){
            console.log("Invalid withdrawl amount");
        }
        else if(amount > this.#balance){
            console.log("Insufficient balance")
        }
        else{
            console.log("Withdrawl successful");
            this.#balance -= amount;
        }
    }

    displayDetails(){
        console.log(`Bank Name ${Account.bankName} | Account Number ${Account.numOfAccounts} | Balance ${this.#balance}`);
    }
}

class SavingsAccount extends Account{
    #rate;
    constructor(owner, initialBalance = 0, initialRate){
        super(owner, initialBalance);
        this.#rate = initialRate;
    }

    addInterest(){
        let interest = this.balance * this.#rate;
        this.deposit(interest);
    }

    displayDetails(){
        super.displayDetails();
        console.log(`Interest Rate: ${this.#rate}`);
    }
}

let acc = new SavingsAccount("Koishi", 400, 0.03);
let acc1 = new SavingsAccount("Orin", 9472.92);

acc.displayDetails();
while(acc.balance < 1050){
    acc.addInterest();
}
acc.displayDetails();