function myFunc(a, b){
    return a/b;
}

const myFuncVal = myFunc(10, 20);
console.log(myFuncVal);

// Function as an expression
const square = function(x){
    return x * x;
}
console.log(square(2));

const s1 = (x) => x(5);

function toCelsius(farenheit){
    return (farenheit - 32) * 5 / 9;
}

console.log(s1(toCelsius));
console.log(s1(square));

const s2 = myFunc(square, square);
console.log(s2);

const s3 = (x) => myFunc(square(x), 2);
console.log(s3);
console.log(s3(5));