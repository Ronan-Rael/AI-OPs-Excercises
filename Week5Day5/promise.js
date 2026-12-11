let myPromise = new Promise(function(resolve, reject){
    let payment = false;
    if(payment){
        resolve("Payment successful!");
    } else{
        reject("Payment failed.");
    }
});

myPromise.then(function(value){
    console.log(value);
})
.catch(function(value){
    console.log(value);
});

console.log("Payment in Process.");