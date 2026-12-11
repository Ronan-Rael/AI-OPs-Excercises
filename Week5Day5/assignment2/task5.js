function login(username){
    return new Promise((resolve, reject) =>{
        setTimeout(() => {
            if(typeof username === "string" && username.trim().length > 0){
                resolve({id:1, name:username});
            }
            else{
                reject("Empty username");
            }
        }, 500);
        
    });
    
}

function getCart(user){
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            resolve(["it1", "it2"]);
        }, 500);
    });
}

function placeOrder(items){
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            resolve("2: 22");
        }, 500);
    });
}

login("username")
    .then((user) => getCart(user))
    .then((items) => placeOrder(items))
    .then((resultString) => console.log(resultString))
    .catch((resultString) => console.log(resultString));
login("")
    .then((user) => getCart(user))
    .then((items) => placeOrder(items))
    .then((resultString) => console.log(resultString))
    .catch((resultString) => console.log(resultString));