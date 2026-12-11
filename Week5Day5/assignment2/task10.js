const parent = document.getElementById("result");
const newDiv = document.createElement("div");
const inputField = document.getElementById("userId");
parent.appendChild(newDiv);

const nameCompany = document.createElement("div");
const postInfo = document.createElement("div");
const todoInfo = document.createElement("div");
newDiv.appendChild(nameCompany);
newDiv.appendChild(postInfo);
newDiv.appendChild(todoInfo);

async function fetchDashboard(id){
    try{
        console.time("A");
        const [user, posts, todos] = await Promise.all([
            fetch(`https://jsonplaceholder.typicode.com/users/${id}`).then(res => res.json()),
            fetch(`https://jsonplaceholder.typicode.com/posts?userId=${id}`).then(res => res.json()),
            fetch(`https://jsonplaceholder.typicode.com/todos?userId=${id}`).then(res => res.json())
        ]);
        console.timeEnd("A");

        nameCompany.innerHTML = `<h1>${user.name}</h1><h2>${user.company.name}</h2>`;
        postInfo.innerHTML = `<h2>Post Count: ${posts.length}</h2>`;
        for(i = 0; i < 3; i++){
            postInfo.innerHTML += `<h3>${posts[i].title}</h3>`;
        }
        todoInfo.innerHTML = `${todos.filter((todo)=>todo.completed).length} of ${todos.length} completed.`;
    } catch(e){
        console.error(e);
    }
}
document.getElementById("showDash")
.addEventListener("click", (event) => {
    event.preventDefault();
    nameCompany.innerHTML = "<h2>Loading...</h2>";
    fetchDashboard(inputField.value);
});