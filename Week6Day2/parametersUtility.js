"use strict";
// Parameters<T> extracts the parameters of a function, returning a tuple of those parameter's types
Object.defineProperty(exports, "__esModule", { value: true });
function employeeDetails(id, name, salary, department) {
    console.log(`ID: ${id} | NAME: ${name} | SALARY: ${salary} | DEPARTMENT: ${department}`);
}
// Error; must be assigned in order
//let empParam : EmployeeParameter = [99, 2400000, "Emily", "Administration"];
let empParam = [99, "Emily", 240000, "Administration"];
console.log(empParam);
//# sourceMappingURL=parametersUtility.js.map