let myArray = [1, 2, 3];
console.log(myArray);
myArray.push(4);
console.log(myArray);

myArray.pop();
console.log(myArray);

myArray.shift();
console.log(myArray);

myArray.unshift(0);
console.log(myArray);

myArray.splice(1, 1, 5, 5);
console.log(myArray);

myArray.sort((a, b) => a - b);
console.log(myArray);

myArray.reverse();
console.log(myArray);


// Now, non-mutating array functions

let myArray1 = [1, 2, 3];

let doubledArray = myArray1.map((x) => x*2);
console.log(doubledArray);
console.log(myArray1);

console.log(myArray1.filter((x) => (x % 2) === 0));

console.log(myArray1.slice(1, 3))

console.log(myArray1.concat(myArray));

console.log(myArray1.find((x) => x > 2))

console.log(myArray1.reduce((sum, x) => sum + x,0))

let myArray2 = [9, 4, 9, 21, 4872, 26, 2]
console.log(myArray2.toSorted((x, y) => x - y));
console.log(myArray2);