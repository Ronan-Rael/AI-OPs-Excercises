var x = 1;

if(true){
    var x = 2;
    console.log(x);
}

console.log(x);

let y = 10;

if(true){
    let y = 11;
    console.log(y);
}

console.log(y);

console.log(y/0);

console.log("jamie"/y);

let str = "Hello";
let str2 = `Hello embedded: ${str}`;
console.log(str2);

let h = undefined;
console.log(h);

console.log(typeof 0);
console.log(typeof str);
console.log(typeof 10n);
console.log(typeof true);
console.log(typeof null);
