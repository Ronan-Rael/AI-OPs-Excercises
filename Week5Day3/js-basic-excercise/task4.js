const prompt = require('prompt-sync')({ sigint: true });

const marks = parseFloat(prompt("Enter Marks: "));

switch(true){
    case (marks < 50):
        console.log("Fail");
        break;
    case (marks < 75):
        console.log("C");
        break;
    case (marks < 90):
        console.log("B");
        break;
    default:
        console.log("A");
        break;
}