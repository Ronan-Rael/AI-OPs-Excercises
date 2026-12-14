"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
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
console.log(Priority.Low);
console.log(Priority.Medium);
console.log(Priority.High);
console.log(HTTPStatus.NotFound);
//# sourceMappingURL=task2.js.map