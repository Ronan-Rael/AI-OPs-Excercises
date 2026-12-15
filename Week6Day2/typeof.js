"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
let key1 = "id";
let key2 = "name";
let key3 = "salary";
let key4 = "department";
// Error: EmployeeKey does not have "not in it" in its range
//let key5 : EmployeeKey = "not in it";
console.log(`${key1} ${key2} ${key3} ${key4}`);
function displayEmployeeProperty(key) {
    console.log(key);
}
displayEmployeeProperty("name");
displayEmployeeProperty("salary");
displayEmployeeProperty("department");
// keyof Employee does not have this as a valid value
//displayEmployeeProperty("does not exist");
//# sourceMappingURL=typeof.js.map