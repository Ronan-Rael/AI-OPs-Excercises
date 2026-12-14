export {};

class Book{
    title: string = "";
    author: string = "";

    constructor(title: string, author: string){
        this.title = title;
        this.author = author;
    }

    getInfo(): string{
        return `${this.title} by ${this.author}`;
    }
}

const newBook = new Book("The Hobbit", "J.R.R. Tolkein");
console.log("1. " + newBook.getInfo());

class LibraryMember{
    readonly memberId: string = "";
    private borrowedCount: number = 0;

    constructor(memberId: string){
        this.memberId = memberId;
    }

    borrow(){
        if(this.borrowedCount >= 3){
            console.log("2. Limit reached: You can only borrow 3 books.");
        }
        else{
            this.borrowedCount++;
        }
    }
    getBorrowedCount() : number{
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

class Laptop{
    public brand : string = "";
    private price: number = 0;

    constructor(brand : string, price : number){
        this.brand = brand;
        this.price = price;
    }

    priceAfterDiscount(percent: number){
        return this.price * ((100 - percent )/ 100);
    }
}

const dell = new Laptop("Dell", 50000);
console.log("3. " + dell.priceAfterDiscount(10));


class Result{
    private _score : number = 0;

    set score(value : number){
        if(value < 0 || value > 100){
            console.log(`4. Invalid score: ${value}`);
        }
        else{
            this._score = value;
        }
        
    }
    get grade(): string{
        if(this._score < 50){
            return "F";
        }
        else if(this._score < 75){
            return "C";
        }
        else if(this._score < 90){
            return "B";
        }
        else{
            return "A";
        }
    }
}

const r = new Result();
r.score = 120;
r.score = 80;
console.log("4. " + r.grade);


class IdGenerator{
    static nextId = 1;
    static generate(): string{
        return `EMP-${this.nextId++}`;
    }
}

console.log(`5. ${IdGenerator.generate()} ${IdGenerator.generate()} ${IdGenerator.generate()}`);


class Employee{
    name : string = "";
    salary : number = 0;

    constructor(name: string, salary: number){
        this.name = name;
        this.salary = salary;
    }

    describe() : string{
        return `${this.name} earns ${this.salary.toFixed(2)}`;
    }
}

class Manager extends Employee{
    teamSize : number = 0;
    constructor(name: string, salary: number, teamSize:number){
        super(name, salary);
        this.teamSize = teamSize;
    }
    describe(): string{
        return super.describe() + ` and manages ${this.teamSize} people`;
    }
}

const emp1 = new Employee("Harry", 99999);
const man1 = new Manager("Anza", 200000, 12);
console.log("6. " + emp1.describe());
console.log("6. " + man1.describe());


abstract class Vehicle{
    name : string = "";

    constructor(name : string){
        this.name = name;
    }

    info(): string{
        return `${this.name} has ${this.wheels()} wheels`;
    }

    abstract wheels(): number;
}

class Car extends Vehicle{
    constructor(name : string){
        super(name);
    }
    wheels() : number{
        return 4;
    }
}

class Bike extends Vehicle{
    constructor(name : string){
        super(name);
    }
    wheels() : number{
        return 2;
    }
}

const vs : Vehicle[] = [new Car("Jeep"), new Bike("Yatsuhashi")];
vs.forEach(v => console.log("7. " + v.info()));

//const badV = new Vehicle("test");


interface Payable {
  pay(amount: number): string;
}
class UpiPayment implements Payable{
    upiID : string = "";
    constructor(upiID : string){
        this.upiID = upiID;
    }
    pay(amount: number): string{
        return `Paid ${amount} using UPI (${this.upiID})`;
    }
}
class CardPayment implements Payable{
    cardDigits : number = 0;
    constructor(cardDigits : number){
        this.cardDigits = cardDigits;
    }
    pay(amount: number): string{
        return `Paid ${amount} using card ending in ${this.cardDigits}`;
    }
}

const ps : Payable[] = [new UpiPayment("jskq@usaa"), new CardPayment(8164)];
ps.forEach(p => console.log("8. " + p.pay(500)));