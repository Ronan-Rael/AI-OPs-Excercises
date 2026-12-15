interface LibraryItem {
    id: number;
    title: string;
    author: string;
    copies: number;
    isbn?: string;
}

type NewItem = Omit<LibraryItem, "id">;
type ItemUpdate = Partial<NewItem>;
type ItemSummary = Pick<LibraryItem, "title"|"author">;
type CatalogRecord = Readonly<Required<LibraryItem>>;

type Loan = [itemId: number, borrower: string, days: number];

const inventory: LibraryItem[] = [];
let nextId = 1;

function addItem(item: NewItem){
    inventory.push({id: nextId++, ...item});
}

function updateItem(id: number, changes: ItemUpdate){
    if(typeof inventory[id - 1] == "undefined"){
        throw new Error(`Item ${id} not found!`);
    }
    inventory[id - 1] = {...(inventory[id - 1] as LibraryItem), ...changes};
}

function getField<K extends keyof LibraryItem>(item: LibraryItem, key: K): LibraryItem[K]{
    return item[key];
}

addItem({title: "There and Back Again", author: "Bilbo Baggins", copies: 2});
addItem({title: "Danmaku For Dummies", author: "Marisa Kirisame", copies: 12});

updateItem(2, {copies: 5});

const l1 : Loan = [244, "Marisa Kirisame", Number.POSITIVE_INFINITY];
const l2 : Loan = [612, "Alice Margatroid", 12];

const [l1id, l1name, l1days] = l1;
const [l2id, l2name, l2days] = l2;

console.log(`${l1name} borrowed ID ${l1id} for ${l1days} days.`);
console.log(`${l2name} borrowed ID ${l2id} for ${l2days} days.`);

const r : CatalogRecord = {...(inventory[1] as LibraryItem), isbn: (inventory[1] as LibraryItem).isbn ?? "N/A"};

console.log(`ID: ${r.id} | TITLE: ${r.title} | ISBN: ${r.isbn}`);