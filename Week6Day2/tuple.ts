//export {};

// Tuple creation and typing
let person: [string, number] = ["Walter", 44];

// Destructuring of tuple
const [name, age] = person;

//console.log(typeof person);
//console.log(name.toUpperCase());
//console.log(age * 2);

// Error: Wrong order
//person = [240, "Patchoulli"];

type Point = readonly [x: number, y: number];
let origin : Point = [0,0];

console.log(origin);

// Error: Read only property cannot be changed
// origin[0] = 1;