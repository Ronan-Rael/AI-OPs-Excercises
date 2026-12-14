enum Fruits {
    A = "Apple",
    B = "Banana"
}

console.log(Object.keys(Fruits));

let myFruit : Fruits = Fruits.A;

console.log(myFruit);

myFruit = Fruits.B;

console.log(myFruit);

console.log(Object.values(Fruits));

enum UserType{
    Student = "STUDENT",
    Teacher = "TEACHER",
    LabStaff = "LAB STAFF",
    Management = "Management"
}

function getUserTypeString(type : UserType) : String {
   switch(type){
    case UserType.Student:return "Student String";
    case UserType.Teacher:return "Teacher String";
    case UserType.LabStaff:return "LabStaff String";
    case UserType.Management:return "Management String";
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