const prompt = require('prompt-sync')({ sigint: true });

const numbers = prompt("Enter numbers, seperated by commas: ").split(",").map(Number);

console.log(numbers.reduce((max, x) => x > max ? x : max, Number.MIN_SAFE_INTEGER));
console.log(numbers.reduce((sum, x) => sum + x, 0));
console.log(numbers.filter((x) => x % 2 == 0));

