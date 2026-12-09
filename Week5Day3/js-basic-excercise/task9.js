class Student{
    constructor(marks, rollNo, name){
        this.marks = marks;
        this.rollNo = rollNo;
        this.name = name;
    }

    getAverage(){
        return this.marks.length ? this.marks.reduce((sum, num) => sum + num, 0) / this.marks.length : 0;
    }
}

const s = new Student([99, 89, 93], 5, "Deva Chey");

console.log(s.getAverage());