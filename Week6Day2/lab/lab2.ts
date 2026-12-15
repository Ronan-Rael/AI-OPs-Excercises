interface Product{
    id: number;
    name: string;
    price: number;
    category: string;
};

type ProductKey = keyof Product;

function displayProductProperty(p: Product, k: ProductKey){
    console.log(p[k]);
};

let prod : Product = {id: 500, name: "Reclining Chair", price: 99.99, category: "Furniture"};

displayProductProperty(prod, "category");