function getExperienceIf(experience){
    if (experience < 1){
        return "Beginner";
    }
    else if( experience < 3){
        return "Intermediate";
    }
    else if (experience < 5){
        return "Experienced";
    }
    else{
        return "Expert";
    }
}

function getExperienceSwitch(experince){
    switch(true){
        case(experince < 1):
            return "Beginner";
        case(experince < 3):
            return "Intermediate";
        case(experince < 5):
            return "Experienced";
        default:
            return "Expert";
    }
}

console.log(getExperienceIf(0));
console.log(getExperienceIf(1));
console.log(getExperienceIf(4));
console.log(getExperienceIf(6));

console.log(getExperienceSwitch(0));
console.log(getExperienceSwitch(1));
console.log(getExperienceSwitch(4));
console.log(getExperienceSwitch(6));

for(i = 0; i < 5; i++){
    console.log(i);
}

let j = 0;
while(j < 5){
    console.log(`j ${j++}`);
}