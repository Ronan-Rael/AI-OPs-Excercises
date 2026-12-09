const prompt = require('prompt-sync')({ sigint: true });

const number = parseInt(prompt("Enter number: "));
console.log(number % 2 == 0 ? "Even" : "Odd");