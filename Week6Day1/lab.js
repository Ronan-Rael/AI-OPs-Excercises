"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
class Book {
    title = "";
    author = "";
    constructor(title, author) {
        this.title = title;
        this.author = author;
    }
    getInfo() {
        return `${this.title} by ${this.author}`;
    }
}
const newBook = new Book("The Hobbit", "J.R.R. Tolkein");
console.log("1. " + newBook.getInfo());
class LibraryMember {
    memberId = "";
    borrowedCount = 0;
    constructor(memberId) {
        this.memberId = memberId;
    }
    borrow() {
        if (this.borrowedCount >= 3) {
            console.log("2. Limit reached: You can only borrow 3 books.");
        }
        else {
            this.borrowedCount++;
        }
    }
    getBorrowedCount() {
        return this.borrowedCount;
    }
}
const libMem = new LibraryMember("I240");
libMem.borrow();
libMem.borrow();
libMem.borrow();
libMem.borrow();
console.log("2. " + libMem.getBorrowedCount());
// libMem.memberId = "J922";
// console.log(libMem.borrowedCount);
class Laptop {
    brand = "";
    price = 0;
    constructor(brand, price) {
        this.brand = brand;
        this.price = price;
    }
    priceAfterDiscount(percent) {
        return this.price * ((100 - percent) / 100);
    }
}
const dell = new Laptop("Dell", 50000);
console.log("3. " + dell.priceAfterDiscount(10));
class Result {
    _score = 0;
    set score(value) {
        if (value < 0 || value > 100) {
            console.log(`4. Invalid score: ${value}`);
        }
        else {
            this._score = value;
        }
    }
    get grade() {
        if (this._score < 50) {
            return "F";
        }
        else if (this._score < 75) {
            return "C";
        }
        else if (this._score < 90) {
            return "B";
        }
        else {
            return "A";
        }
    }
}
const r = new Result();
r.score = 120;
r.score = 80;
console.log("4. " + r.grade);
class IdGenerator {
    static nextId = 1;
    static generate() {
        return `EMP-${this.nextId++}`;
    }
}
console.log(`5. ${IdGenerator.generate()} ${IdGenerator.generate()} ${IdGenerator.generate()}`);
class Employee {
    name = "";
    salary = 0;
    constructor(name, salary) {
        this.name = name;
        this.salary = salary;
    }
    describe() {
        return `${this.name} earns ${this.salary.toFixed(2)}`;
    }
}
class Manager extends Employee {
    teamSize = 0;
    constructor(name, salary, teamSize) {
        super(name, salary);
        this.teamSize = teamSize;
    }
    describe() {
        return super.describe() + ` and manages ${this.teamSize} people`;
    }
}
const emp1 = new Employee("Harry", 99999);
const man1 = new Manager("Anza", 200000, 12);
console.log("6. " + emp1.describe());
console.log("6. " + man1.describe());
class Vehicle {
    name = "";
    constructor(name) {
        this.name = name;
    }
    info() {
        return `${this.name} has ${this.wheels()} wheels`;
    }
}
class Car extends Vehicle {
    constructor(name) {
        super(name);
    }
    wheels() {
        return 4;
    }
}
class Bike extends Vehicle {
    constructor(name) {
        super(name);
    }
    wheels() {
        return 2;
    }
}
const vs = [new Car("Jeep"), new Bike("Yatsuhashi")];
vs.forEach(v => console.log("7. " + v.info()));
class UpiPayment {
    upiID = "";
    constructor(upiID) {
        this.upiID = upiID;
    }
    pay(amount) {
        return `Paid ${amount} using UPI (${this.upiID})`;
    }
}
class CardPayment {
    cardDigits = 0;
    constructor(cardDigits) {
        this.cardDigits = cardDigits;
    }
    pay(amount) {
        return `Paid ${amount} using card ending in ${this.cardDigits}`;
    }
}
const ps = [new UpiPayment("jskq@usaa"), new CardPayment(8164)];
ps.forEach(p => console.log("8. " + p.pay(500)));
//# sourceMappingURL=lab.js.map