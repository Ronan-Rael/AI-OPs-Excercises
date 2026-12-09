const prompt = require('prompt-sync')({ sigint: true });

const p = parseFloat(prompt("Principal: "));
const r = parseFloat(prompt("Rate of Interest: "));
const t = parseFloat(prompt("Time Period: "));

const si = p * r * t / 100;

console.log(`Simple Interest: ${si}`);
console.log(`Total Amount: ${p + si}`);