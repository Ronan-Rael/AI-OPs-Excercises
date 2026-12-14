class Product{
    id: number;
    name: string;
    price: number;
    constructor(id: number, name: string, price: number){
        this.id = id;
        this.name = name;
        this.price = price;
    }

    display(): string{
        return `${this.id} ${this.name} ${this.price}`;
    }
}

let p1 = new Product(1, "Test", 0.99);
console.log(p1.name);
console.log(p1.display());


class BankAccount{
    readonly accountNumber : string = "";
    private balance : number = 0;
    protected bank : string = "USAA";

    constructor(accNum : string){
        this.accountNumber = accNum;
    }

    deposit(amount: number): void{
        if(amount < 0){
            throw new Error("Amount must be positive.");
        }
        else{
            this.balance += amount;
        }
    }

    getBalance(): number{
        return this.balance;
    }
}

const ba = new BankAccount("123");
ba.deposit(99);
//ba.deposit(-1);
console.log(`${ba.getBalance()}`);


class Counter{
    // Static member
    static count : number = 0;

    static increment() : number{
        return Counter.count++;
    }
}

for(var i : number = 0; i < 5; i++){
    console.log(Counter.increment());
}

// inheritance in TS
class Person{
    name: string = "";
    age: number = 0;

    constructor(name: string, age:number){
        this.name = name;
        this.age = age;
    }
    greet() : string{
        return "Hello World";
    }
}

class Student extends Person{
    course : string = "";

    constructor(name: string, age:number, course:string){
        super(name, age);
        this.course = course;
    }

    greet() : string{
        return super.greet() + " I am a student taking " + this.course;
    }
}

let s1 = new Student("Jason", 22, "Killer");

console.log(s1.greet());


abstract class Shape{
    abstract area() : number;

    describe() : string{
        return "This is a shape with area of " + this.area().toFixed(2);
    }
}

class Circle extends Shape{
    radius : number = 0;

    constructor(radius: number){
        super();
        this.radius = radius;
    }

    area() : number {
        return Math.PI * this.radius ** 2;
    }
}

class Rectangle extends Shape{
    width : number = 0;
    height : number = 0;

    constructor(width: number, height : number){
        super();
        this.width = width;
        this.height = height;
    }

    area() : number{
        return this.width * this.height;
    }
}

const shapes : Shape[] = [new Rectangle(1, 2), new Circle(4)];
shapes.forEach(shape => console.log(shape.describe()));


interface Printable{
    print() : string;
}

class Invoice implements Printable{
    id: number;
    total: number;

    constructor(id: number, total: number){
        this.id = id;
        this.total = total;
    }

    print() : string{
        return `ID: ${this.id} | Total: ${this.total}`;
    }
}

let in1 = new Invoice(1, 100);
console.log(in1.print());

// Allows this module to be accessed by other classes
export {};