const orderJSON = '{"orderId": 1042, "customer": {"name": "Ravi", "city": "Pune"},"items": [{"item": "Pen", "price": 20, "qty": 5},{"item": "Book", "price": 350, "qty": 2},{"item": "Bag", "price": 900, "qty": 1}]}';

const orderObject = JSON.parse(orderJSON);

console.log(orderObject.customer.name);
console.log(orderObject.customer.city);

let prices = [];

orderObject.items.map((i) => {
    let t = i.qty * i.price;
    console.log(`${i.item} x ${i.qty} = ${t}G`);
    prices.push(t);
});

console.log(prices.reduce((sum, x) => sum + x, 0) + "G");

orderObject.placed = true;

console.log(JSON.stringify(orderObject));
