const input : unknown = "Hello";
const len = (input as string).length; // As-asertation

console.log(len);
console.log(typeof input);

const temp : unknown = 40;
const num = temp as number;
console.log(typeof num);

const raw: unknown = "42";
const n = raw as number;

console.log(typeof n);
console.log(Number(n));

function shout(value : unknown) : string{
    if(typeof value === "string"){
        return value.toUpperCase();
    }
    else{
        return "Not a string";
    }
}

console.log(shout(1));
console.log(shout("Hello"));

const age = 25;
const newAge = age as unknown as string;
console.log(typeof age);
console.log(typeof newAge);
console.log(newAge);

interface User{
    name: string,
    email: string
}
const json = '{"name": "Bee", "email": "buzzbuzz@gmail.com"}';

const user = JSON.parse(json) as User;
console.log(typeof user);
console.log(user.email);
console.log(user.name);