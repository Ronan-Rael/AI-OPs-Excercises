function isValidJSON(text){
    try{
        JSON.parse(text);
        return true;
    }
    catch (err){
        return false;
    }
}

const testList = ['{"name": "Asha", "age": 25}',
"{'name': 'Asha'}",
'{"name": "Asha", "age": 25,}',
'[1, 2, 3]',
'{name: "Asha"}'
];

testList.map(isValidJSON).forEach(result => 
    console.log(result)
);