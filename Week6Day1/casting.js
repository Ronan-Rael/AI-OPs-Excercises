"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
const input = "Hello";
const len = input.length; // As-asertation
console.log(len);
console.log(typeof input);
const temp = 40;
const num = temp;
console.log(typeof num);
const raw = "42";
const n = raw;
console.log(typeof n);
console.log(Number(n));
function shout(value) {
    if (typeof value === "string") {
        return value.toUpperCase();
    }
    else {
        return "Not a string";
    }
}
console.log(shout(1));
console.log(shout("Hello"));
const age = 25;
const newAge = age;
console.log(typeof age);
console.log(typeof newAge);
console.log(newAge);
const json = '{"name": "Bee", "email": "buzzbuzz@gmail.com"}';
const user = JSON.parse(json);
console.log(typeof user);
console.log(user.email);
console.log(user.name);
//# sourceMappingURL=casting.js.map