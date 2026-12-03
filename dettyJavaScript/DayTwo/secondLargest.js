const prompt = require("prompt-sync")();
let number = []
        for (let index = 0; index < numbers.length; index++) {
            number[index] = prompt("Enter numbers: ")        }
        let largest = numbers[0];
        for (let count = 1; count < number.length; count++) {
            if (number[count] > largest) {
                largest = numbers[count];
            }
        }
        let secondLargest = numbers[0];
        if (secondLargest == largest) {
            secondLargest = numbers[1];
        }
        for (let incount = 0; incount < number.length; incount++) {
            if (numbers[incount] != largest && numbers[incount] > secondLargest) {
                secondLargest = numbers[incount];
            }
        }
        console.log("The Second largest number is " + secondLargest);
    }
}