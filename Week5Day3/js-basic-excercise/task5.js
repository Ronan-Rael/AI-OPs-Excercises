const prompt = require('prompt-sync')({ sigint: true });

function factorial(x){
    if(x > 0){
        return x * factorial(x-1);
    }
    return 1;
}

console.log(factorial(parseInt(prompt("gib number: "))));