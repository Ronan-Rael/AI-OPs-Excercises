class Person{
    name : string = "";
    age : number = 0;

    displayDetails() : void {
        console.log(this.name);
    }
}

let p : Person = new Person();
p.name = "Alice";
p.age = 30;

console.log(p);

p.name = "Charlie";
p.age = 20;
console.log(p);

//p.phoneNumber = 9999999999;
// Not allowed, property does not exist.

console.log(p["age"]);

p.displayDetails();

let product : {
    productId: number,
    productName: string,
    price: number
} = {
    productId: 100,
    productName: "Jar",
    price: 1000.00
};
console.log(product);

// Function using union type
function displayBlank(input : number | string) : number | string{
    if(typeof input == "number"){
        return 0;
    } else{
        return "X";
    }
}

