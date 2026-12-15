interface Customer {
    id: number;
    name: string;
    email: string;
    password: string;
}

type SimpleCustomer = Pick<Customer, "name"|"email">;

type PrivateCustomer = Omit<Customer, "password">;

let s : SimpleCustomer = {name: "Drake", email: "josh@joshmail.com"};

let p : PrivateCustomer = {id: 2222222222, name: "Josh", email: "drake@drakemail.com"};

console.log(s);
console.log(p);