let student: [number, string, number] = [1002, "Chen", 502];

console.log(`Student ID: ${student[0]}`);
console.log(`Student Name: ${student[1]}`);
console.log(`Marks: ${student[2]}`);

const [id, name, marks] = student;

console.log(`Student Name In Uppercase: ${name.toUpperCase()}`);