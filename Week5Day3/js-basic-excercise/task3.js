const prompt = require('prompt-sync')({ sigint: true });

const threeNumbers = [parseInt(prompt("First: ")), 
    parseInt(prompt("Second: ")), 
    parseInt(prompt("Third: "))];

console.log(Math.max(...threeNumbers));