"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
function displayAny(t) {
    return t;
}
const result1 = displayAny(1);
//console.log(typeof result1);
//console.log(result1);
function display(value) {
    return value;
}
const r1 = display(2);
const r2 = display("Three");
const r3 = display(true);
const r4 = display(2);
// TS infer to the datatype
//console.log(r4);
function getFirst(items) {
    if (items.length == 0) {
        return undefined;
    }
    else {
        return items[0];
    }
}
//console.log(getFirst([1, 2, 3]));
//console.log(getFirst(['E', 'Q', 'R']));
//console.log(getFirst([true, false, false]));
//console.log(getFirst([]));
function combine(first, second) {
    return [first, second];
}
const student = combine("Alice", 20);
const employee = combine(101, "Mike");
//console.log(student);
//console.log(employee);
function getLengthOfParsedArray(arr) {
    return arr.length;
}
//console.log(getLengthOfParsedArray([1, 2, 3, 4]));
//console.log(getLengthOfParsedArray(["A", "B"]));
//console.log(getLengthOfParsedArray([1, "A"]));
function getLongest(first, second) {
    return first.length > second.length ? first : second;
}
//console.log(getLongest("Three", "Two"));
//console.log(getLongest([5, 6, 7, 8], [1, 2, 3]));
// Fails: lacks a length property
//console.log(getLongest(true, false));
class Box {
    value;
    constructor(value) {
        this.value = value;
    }
    getValue() {
        return this.value;
    }
}
const boxedString = new Box("Box");
//console.log(boxedString);
//console.log(boxedString.getValue());
const boxedNum = new Box(4);
//console.log(boxedNum);
//console.log(boxedNum.getValue());
const boxedBool = new Box(true);
//console.log(boxedBool.getValue());
// Stack assignment
class Stack {
    items = [];
    push(item) {
        this.items.push(item);
    }
    pop() {
        return this.items.pop();
    }
    display() {
        return this.items;
    }
}
const numStack = new Stack();
const stringStack = new Stack();
numStack.push(3);
numStack.push(2);
numStack.push(1);
stringStack.push("A");
stringStack.push("B");
stringStack.push("C");
//console.log(numStack.display());
//console.log(stringStack.display());
numStack.pop();
const stringContainer = { value: "someString" };
console.log(stringContainer.value);
const numberContainer = { value: 123 };
console.log(numberContainer.value);
//# sourceMappingURL=generics.js.map