interface Vehicle {
    id?: number;
    brand?: string;
    model?: string;
}

type Car = Required<Vehicle>;

type OldCar = Readonly<Car>;

let c : OldCar = {id: 101, brand: "Pontiac", model: "Firebird"};

console.log(c);

//c.brand = "Chevy";