const stock = {
    pen: 10,
    book: 3,
    bag: 0
}

function checkStock(item, qty){
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            if(stock[item] >= qty){
                resolve(`${qty} ${item}(s) available`);
            }
            else{
                reject(`Out of stock: ${item}`);
            }
        }, 1000);
        
    });
}

console.log("Checking Stock:");
checkStock("pen", 5).then((x) => console.log(x))
    .catch((x) => console.log(x))
    .finally(() => console.log("Stock check complete."));
checkStock("book", 5).then((x) => console.log(x))
    .catch((x) => console.log(x))
    .finally(() => console.log("Stock check complete."));
checkStock("bag", 5).then((x) => console.log(x))
    .catch((x) => console.log(x))
    .finally(() => console.log("Stock check complete."));
    
// They all start at about the same time and all wait the same time, so they finished in order.