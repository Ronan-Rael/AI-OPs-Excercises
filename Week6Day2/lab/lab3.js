"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
const b = {
    id: 232,
    title: "There",
    author: "H.K. Mallard",
    price: 20.00
};
const updateBook = {
    price: 25.00
};
const updatedBook = { ...b, ...updateBook };
console.log(b.price);
console.log(updatedBook.price);
//# sourceMappingURL=lab3.js.map