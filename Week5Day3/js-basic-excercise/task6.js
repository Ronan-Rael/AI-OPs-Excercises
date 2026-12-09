const prompt = require('prompt-sync')({ sigint: true });

const reverser = (x) => x.split("").reverse().join("");

console.log(reverser(prompt("To reverse: ")));