const newDiv = document.createElement("div");
const parent = document.getElementById("result");
const inputField = document.getElementById("postId");
parent.appendChild(newDiv);

async function getPost(id){
    try{
        const res = await fetch(`https://jsonplaceholder.typicode.com/posts/${id}`);
        if(res.ok){
            const post = await res.json();
            newDiv.innerHTML = `<h1>${post.title}</h1><p>${post.body}</p>`;
        } else{
            newDiv.innerHTML = "<h1>NO GOOD!</h1>";
            throw new Error(res.status);
        }
    } catch(e){
        console.error(e);
    } finally{
        // No need?
    }

}

document.getElementById("getPost")
.addEventListener("click", (event) => {
    event.preventDefault();
    parent.innerHTML = "<h2>Loading...</h2>";
    getPost(inputField.value);
});

const sleep = (ms) => new Promise((resolve) => setTimeout(resolve, ms));

async function loopPosts(){
    let i = 0;
    while(true){
        i = (i % 3) + 1;
        await sleep(2000);
        await getPost(i);
    }
}

loopPosts();