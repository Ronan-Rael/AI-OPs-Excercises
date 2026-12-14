"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
var Fruits;
(function (Fruits) {
    Fruits["A"] = "Apple";
    Fruits["B"] = "Banana";
})(Fruits || (Fruits = {}));
console.log(Object.keys(Fruits));
let myFruit = Fruits.A;
console.log(myFruit);
myFruit = Fruits.B;
console.log(myFruit);
console.log(Object.values(Fruits));
var UserType;
(function (UserType) {
    UserType["Student"] = "STUDENT";
    UserType["Teacher"] = "TEACHER";
    UserType["LabStaff"] = "LAB STAFF";
    UserType["Management"] = "Management";
})(UserType || (UserType = {}));
function getUserTypeString(type) {
    switch (type) {
        case UserType.Student: return "Student String";
        case UserType.Teacher: return "Teacher String";
        case UserType.LabStaff: return "LabStaff String";
        case UserType.Management: return "Management String";
    }
}
console.log(getUserTypeString(UserType.Student));
const user = {
    name: "Eva",
    type: UserType.Teacher
};
const stringUser = JSON.stringify(user);
console.log(stringUser);
const newUser = JSON.parse(stringUser);
console.log(typeof newUser.type);
//# sourceMappingURL=enum-string.js.map