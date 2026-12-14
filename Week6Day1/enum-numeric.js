"use strict";
var HTTPStatusCode;
(function (HTTPStatusCode) {
    HTTPStatusCode[HTTPStatusCode["OK"] = 200] = "OK";
    HTTPStatusCode[HTTPStatusCode["Error"] = 300] = "Error";
})(HTTPStatusCode || (HTTPStatusCode = {}));
const i = HTTPStatusCode.Error;
console.log(i);
