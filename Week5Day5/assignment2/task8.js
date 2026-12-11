async function postData(){
    const url = "https://jsonplaceholder.typicode.com/posts";

    let body = {
        title: "AAAAAAA",
        body: "AAAAAAAAAAAAA",
        userId: 1
    };

    try {
        const response = await fetch(url, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(body)
        });

        const newPost = await response.json();
        console.log(newPost);
        console.log(newPost.id);
        console.log(response.status);
        // HTTP code 201 means a successful post
    } catch(e){
        console.error(e);
    }
}

postData();