function loadUsers(){

    fetch("https://jsonplaceholder.typicode.com/users")
    .then(response => response.json())
    .then(data => {
        data.forEach((user) => {
        newElement = document.createElement('div');
        newElement.classList.add('card-style');
        newElement.id = "";

        nameDiv = document.createElement('div');
        nameDiv.textContent = user.name;
        newElement.appendChild(nameDiv);

        emailDiv = document.createElement('div');
        emailDiv.textContent = user.email;
        newElement.appendChild(emailDiv);

        cityDiv = document.createElement('div');
        cityDiv.textContent = user.address.city;
        newElement.appendChild(cityDiv);

        document.getElementById("result").appendChild(newElement);})
    })
    .catch((err) => {
        document.getElementById("result").textContent = "Error!" + err;
    });
}

document.getElementById("loadUsers")
.addEventListener("click", (event) =>
{
    event.preventDefault();
    document.getElementById("result").textContent = "Loading...";
    loadUsers();
});