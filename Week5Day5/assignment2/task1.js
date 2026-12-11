class Product{
    constructor(id, name, price, inStock, tags, createdOn, discount){
        this.id = id;
        this.name = name;
        this.price = price;
        this.inStock = inStock;
        this.tags = tags;
        this.createdOn = createdOn;
        this.discount = discount;
    }
    getLabel(){

    }
}

const p = new Product(101, "Hold", 99.99, true, ["Reinforced", "Metalwork"], new Date(), undefined);

const pString = JSON.stringify(p);
console.log(pString);
console.log(JSON.parse(pString));

// undefined and methods do not get stored in JSONs, and createdOn was turned into a plain string, with its unique parser not called on it when it got converted back