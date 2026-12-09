class Employee{
    constructor(name, id, salary){
        this.name = name;
        this.id = id;
        this.salary = salary;
    }
    displayDetails(){
        console.log(`NAME: ${this.name}\n\tSALARY: ${this.salary}\n\tID: ${this.id}`);
    }
}

class PermanentEmployee extends Employee{
    constructor(name, id, salary, bonus){
        super(name, id, salary);
        this.bonus = bonus;
    }
    displayDetails(){
        super.displayDetails();
        console.log(`\tBONUS: ${this.bonus}\n\tTOTAL PAY: ${this.bonus + this.salary}`);
    }
}

const e1 = new Employee("Deva Chey", 666, 999999999);
const e2 = new PermanentEmployee("Roswyn Turnbull", 872, 79000, 9000);

e1.displayDetails();
e2.displayDetails();