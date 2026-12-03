function countingNegative(numbers) {
    let negative = 0;
    for (let index = 0; index < numbers.length; index++) {
        if (numbers[index] < 0) {
            negative += 1;
        }
    }
    return negative;
}
let newNumber = [1,-2,3,-4,-5];
console.log(countingNegative(newNumber));