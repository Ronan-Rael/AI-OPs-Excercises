"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
class Product {
    id;
    name;
    price;
    constructor(id, name, price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
    display() {
        return `${this.id} ${this.name} ${this.price}`;
    }
}
let p1 = new Product(1, "Test", 0.99);
console.log(p1.name);
console.log(p1.display());
class BankAccount {
    accountNumber = "";
    balance = 0;
    bank = "USAA";
    constructor(accNum) {
        this.accountNumber = accNum;
    }
    deposit(amount) {
        if (amount < 0) {
            throw new Error("Amount must be positive.");
        }
        else {
            this.balance += amount;
        }
    }
    getBalance() {
        return this.balance;
    }
}
const ba = new BankAccount("123");
ba.deposit(99);
//ba.deposit(-1);
console.log(`${ba.getBalance()}`);
class Counter {
    // Static member
    static count = 0;
    static increment() {
        return Counter.count++;
    }
}
for (var i = 0; i < 5; i++) {
    console.log(Counter.increment());
}
// inheritance in TS
class Person {
    name = "";
    age = 0;
    constructor(name, age) {
        this.name = name;
        this.age = age;
    }
    greet() {
        return "Hello World";
    }
}
class Student extends Person {
    course = "";
    constructor(name, age, course) {
        super(name, age);
        this.course = course;
    }
    greet() {
        return super.greet() + " I am a student taking " + this.course;
    }
}
let s1 = new Student("Jason", 22, "Killer");
console.log(s1.greet());
class Shape {
    describe() {
        return "This is a shape with area of " + this.area().toFixed(2);
    }
}
class Circle extends Shape {
    radius = 0;
    constructor(radius) {
        super();
        this.radius = radius;
    }
    area() {
        return Math.PI * this.radius ** 2;
    }
}
class Rectangle extends Shape {
    width = 0;
    height = 0;
    constructor(width, height) {
        super();
        this.width = width;
        this.height = height;
    }
    area() {
        return this.width * this.height;
    }
}
const shapes = [new Rectangle(1, 2), new Circle(4)];
shapes.forEach(shape => console.log(shape.describe()));
class Invoice {
    id;
    total;
    constructor(id, total) {
        this.id = id;
        this.total = total;
    }
    print() {
        return `ID: ${this.id} | Total: ${this.total}`;
    }
}
let in1 = new Invoice(1, 100);
console.log(in1.print());
//# sourceMappingURL=classes.js.map