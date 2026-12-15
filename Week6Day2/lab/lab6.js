"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
function log(originalMethod, context) {
    const methodName = String(context.name);
    return function (...inputs) {
        console.log(`Calling ${methodName} with arguments: ${inputs}`);
        console.log(`Result: ${originalMethod.call(this, ...inputs)}`);
        return originalMethod.apply(this, ...inputs);
    };
}
class Calculator {
    @log
    add(x, y) {
        return x + y;
    }
    @log
    multiply(x, y) {
        return x * y;
    }
}
//# sourceMappingURL=lab6.js.map