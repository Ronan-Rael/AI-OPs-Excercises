// Spread

let marks = [80, 100, 86, 74];

let copiedMarks = [...marks];

console.log(marks);
console.log(copiedMarks);

let arr1 = [1, 2, 3, 4];
let arr2 = [10, 20, 30, 40];
let arr3 = [...arr1, ...arr2];
console.log(arr3);

console.log(Math.max(...arr3));


// Rest

function displayStudent(name, age, ...subjects){
    console.log(`name: ${name}, age: ${age}`);
    console.log(subjects);
}

displayStudent("Eight", 6, 'Math', 'Geography', 'History');

const [first, ...others] = [1, 2, 3, 4, 5];
console.log(first);
console.log(typeof first);
console.log(others);

user = {};