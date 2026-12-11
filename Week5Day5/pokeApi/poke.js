const API = "https://pokeapi.co/api/v2/pokemon/";

const form = document.querySelector("#myForm");

const cardDiv = document.querySelector("#card");

form.addEventListener('submit', (event) => {
    event.preventDefault();

    const formData = new FormData(event.target);

    const pokeName = formData.get('pokeName');

    getPokemon(pokeName).then(response => toCard(response))
    .then((item) =>
        {cardDiv.innerHTML = item;}
    );
});

async function getPokemon(name) {
  const res = await fetch(API + name);
  if (!res.ok) throw new Error("Not found");
  return res.json();
}

function toCard(p) {
  const types = p.types
    .map(t => t.type.name).join(", ");
  return `<img src="${p.sprites.front_default}">
    <h3>${p.name}</h3><p>${types}</p>`;
}
