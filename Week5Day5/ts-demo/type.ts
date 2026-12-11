let username: string = "john";
let age: number = 25;

console.log(username);
console.log(age);

// Throws an exception: Cannot change data type
//username = 25;

let flag: boolean = true;
console.log(`Flag: ${flag}`);

function addNums(a: number, b: number){
    return a+b;
}

let result: number = addNums(5,6);
console.log(result);

let data : any = 100;
data = "Hello TS";

console.log(data);

let value : unknown = "welcome to chaos";
console.log(value);
console.log(typeof value);
value = 10;
console.log(typeof value);

function display() : void{
    console.log("Displaying");
}
display();

let n : null = null;
//n = "e";
// Denied, type mismatch

//let uName : string = null;
// Denied, type mismatch

// Of string OR null datatype
// Union type
let uName: string | null = null;
console.log(typeof uName);
uName = "Hello";
console.log(typeof uName);


let newAge : number | undefined;
console.log(newAge);
newAge = 14;
console.log(newAge);

// Datatype NEVER: Never completed normally

function throwError(s : string) : never{
    throw new Error(s);
}

throwError("Oh- Oh- Oh- Oh HELL naw.");