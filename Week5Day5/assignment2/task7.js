const newDiv = document.createElement("div");
const parent = document.getElementById("result");
const inputField = document.getElementById("postId");
parent.appendChild(newDiv);

async function getPost(id){
    const res = await fetch(`https://jsonplaceholder.typicode.com/posts/${id}`);
    if(res.ok){
        const post = await res.json();
        newDiv.innerHTML = `<h1>${post.title}</h1><p>${post.body}</p>`;
    } else{
        newDiv.innerHTML = "<h1>NO GOOD!</h1>";
        throw new Error(res.status);
    }
}

document.getElementById("getPost")
.addEventListener("click", (event) => {
    event.preventDefault();
    parent.innerHTML = "<h2>Loading...</h2>";
    getPost(inputField.value);
});

// Because it is a user error and should be handled by the programmer, it simply passes back the problem that occured.