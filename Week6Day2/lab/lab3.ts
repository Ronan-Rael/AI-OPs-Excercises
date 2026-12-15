interface Book {
    id: number;
    title: string;
    author: string;
    price: number;
}

type UpdateBook = Partial<Book>;

const b : Book = {
    id: 232,
    title: "There",
    author: "H.K. Mallard",
    price: 20.00
}

const updateBook : UpdateBook = {
    price: 25.00
};

const updatedBook = {...b, ...updateBook};

console.log(b.price);
console.log(updatedBook.price);