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

console.log(Priority.Low);
console.log(Priority.Medium);
console.log(Priority.High);

console.log(HTTPStatus.NotFound);