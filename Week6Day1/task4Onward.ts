enum Direction{
    Up,
    Down,
    Left,
    Right
};
enum Priority{
    Low = 1,
    Medium,
    High
};
enum HTTPStatus{
    OK = 200,
    NotFound = 404,
    ServerError = 500
};

function isUrgent(priority : Priority): boolean{
    if(priority >= 3){
        return true;
    }
    else{
        return false;
    }
}

console.log(`4. ${isUrgent(Priority.Low)} ${isUrgent(Priority.High)}`);
//isUrgent("High");

enum OrderStatus{
    Pending = "PENDING",
    Shipped = "SHIPPED",
    Delivered = "DELIVERED"
};
var status : OrderStatus = OrderStatus.Pending;
status = OrderStatus.Shipped;
console.log("5. " + status);
//status = "SHIPPED";

function getMessage(s: OrderStatus): String{
    switch(s){
        case OrderStatus.Pending: return "Your order is being prepared.";
        case OrderStatus.Shipped: return "Your order is on its way.";
        case OrderStatus.Delivered: return "Your order has arrived.";
    }
}

console.log("6. " + getMessage(OrderStatus.Shipped));

console.log("7. " + Object.values(OrderStatus));
console.log("7. " + Object.keys(Direction));
console.log("7. " + Object.keys(Direction).filter(key => isNaN(Number(key))));

function toOrderStatus(input: string) : OrderStatus | undefined{
    return OrderStatus[input as keyof typeof OrderStatus];
}

console.log(Object.keys(OrderStatus));

console.log(`8. ${toOrderStatus("Delivered")} ${toOrderStatus("LOST")}`);