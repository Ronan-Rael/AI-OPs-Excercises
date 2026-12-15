function log(originalMethod: any, context: ClassMethodDecoratorContext) {
    const methodName = String(context.name);

    return function (this: any, ...inputs: any[]){
        console.log(`Calling ${methodName} with arguments: ${inputs}`);
        console.log(`Result: ${originalMethod.call(this, ...inputs)}`);
        return originalMethod.apply(this, ...inputs);
    }
}


class Calculator{
    @log
    static add(x: number, y: number){
        return x + y;
    }

    @log
    static multiply(x: number, y: number){
        return x * y;
    }
}

Calculator.add(10, 20);
Calculator.multiply(4, 5);