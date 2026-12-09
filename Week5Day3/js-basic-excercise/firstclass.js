// PROMPT: Write a simple javascript script displaying how functions are first-class objects in the language.

// 1. Assign a function to a variable
const greet = function (name) {
  return `Hello, ${name}!`;
};
console.log(greet("Ada")); // Hello, Ada!

// 2. Store functions in data structures
const operations = {
  add: (a, b) => a + b,
  multiply: (a, b) => a * b,
};
console.log(operations.add(2, 3));      // 5
console.log(operations.multiply(2, 3)); // 6

const pipeline = [(x) => x + 1, (x) => x * 2, (x) => x - 3];
console.log(pipeline.map((fn) => fn(10))); // [11, 20, 7]

// 3. Pass a function as an argument
function applyTwice(fn, value) {
  return fn(fn(value));
}
console.log(applyTwice((x) => x * 3, 2)); // 18

// 4. Return a function from a function
function makeMultiplier(factor) {
  return (x) => x * factor;
}
const triple = makeMultiplier(3);
console.log(triple(5)); // 15

// 5. Functions are objects: they can have properties
function counter() {
  counter.count = (counter.count || 0) + 1;
  return counter.count;
}
counter();
counter();
console.log(counter.count); // 2

// 6. Functions have methods and can be inspected like any object
console.log(typeof greet);        // "function"
console.log(greet instanceof Object); // true
console.log(greet.name, greet.length); // "greet" 1
console.log(greet.call(null, "Grace")); // Hello, Grace!