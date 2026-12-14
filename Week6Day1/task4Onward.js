"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
var Direction;
(function (Direction) {
    Direction[Direction["Up"] = 0] = "Up";
    Direction[Direction["Down"] = 1] = "Down";
    Direction[Direction["Left"] = 2] = "Left";
    Direction[Direction["Right"] = 3] = "Right";
})(Direction || (Direction = {}));
;
var Priority;
(function (Priority) {
    Priority[Priority["Low"] = 1] = "Low";
    Priority[Priority["Medium"] = 2] = "Medium";
    Priority[Priority["High"] = 3] = "High";
})(Priority || (Priority = {}));
;
var HTTPStatus;
(function (HTTPStatus) {
    HTTPStatus[HTTPStatus["OK"] = 200] = "OK";
    HTTPStatus[HTTPStatus["NotFound"] = 404] = "NotFound";
    HTTPStatus[HTTPStatus["ServerError"] = 500] = "ServerError";
})(HTTPStatus || (HTTPStatus = {}));
;
function isUrgent(priority) {
    if (priority >= 3) {
        return true;
    }
    else {
        return false;
    }
}
console.log(`4. ${isUrgent(Priority.Low)} ${isUrgent(Priority.High)}`);
//isUrgent("High");
var OrderStatus;
(function (OrderStatus) {
    OrderStatus["Pending"] = "PENDING";
    OrderStatus["Shipped"] = "SHIPPED";
    OrderStatus["Delivered"] = "DELIVERED";
})(OrderStatus || (OrderStatus = {}));
;
var status = OrderStatus.Pending;
status = OrderStatus.Shipped;
console.log("5. " + status);
//status = "SHIPPED";
function getMessage(s) {
    switch (s) {
        case OrderStatus.Pending: return "Your order is being prepared.";
        case OrderStatus.Shipped: return "Your order is on its way.";
        case OrderStatus.Delivered: return "Your order has arrived.";
    }
}
console.log("6. " + getMessage(OrderStatus.Shipped));
console.log("7. " + Object.values(OrderStatus));
console.log("7. " + Object.keys(Direction));
console.log("7. " + Object.keys(Direction).filter(key => isNaN(Number(key))));
function toOrderStatus(input) {
    return OrderStatus[input];
}
console.log(Object.keys(OrderStatus));
console.log(`8. ${toOrderStatus("Delivered")} ${toOrderStatus("LOST")}`);
//# sourceMappingURL=task4Onward.js.map