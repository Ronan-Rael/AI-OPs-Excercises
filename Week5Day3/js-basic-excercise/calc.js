// Callback functions
function addition(a, b) {
  return a + b;
}

function subtraction(a, b) {
  return a - b;
}

function multiplication(a, b) {
  return a * b;
}

function division(a, b) {
  if (b === 0) {
    return "Error: Division by zero is not allowed";
  }
  return a / b;
}

// Higher-order function
function calculator(a, b, operation) {
  return operation(a, b);
}

// Calling the calculator with each callback
console.log(calculator(20, 10, addition));        // 30
console.log(calculator(20, 10, subtraction));     // 10
console.log(calculator(20, 10, multiplication));  // 200
console.log(calculator(20, 10, division));        // 2
console.log(calculator(20, 0, division));         // Error: Division by zero is not allowed