let applicationStatus = "ACTIVE";
console.log(typeof applicationStatus);
applicationStatus = "DENIED";

console.log(applicationStatus);

const env = "prod";
console.log(env);
console.log(typeof env);

const config = {
    env: "prod",
    retry: 5
} as const;

console.log(typeof config);
console.log(config);

// Error: cannot assign to a read-only property
// as const makes the type of config readonly and its property literal type
//  config.env = "dev";
console.log(typeof config.env);