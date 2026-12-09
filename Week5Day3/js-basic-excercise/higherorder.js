// PROMPT: Write a simple javascript function displaying a higher-order function operating on two arithmetic functions.

// Two simple arithmetic functions
const double = (x) => x * 2;
const square = (x) => x * x;

// Higher-order function: takes two functions and returns a new function
// that applies the first, then feeds the result into the second
function compose(f, g) {
  return function (x) {
    return g(f(x));
  };
}

// Create new functions by combining the two
const doubleThenSquare = compose(double, square);
const squareThenDouble = compose(square, double);

console.log(doubleThenSquare(3)); // square(double(3)) = square(6) = 36
console.log(squareThenDouble(3)); // double(square(3)) = double(9) = 18