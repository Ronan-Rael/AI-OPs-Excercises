const prompt = require('prompt-sync')({ sigint: true });

const text = prompt("String: ").toLowerCase();

const matches = text.match(/[aeiou]/g);

console.log(matches.length);