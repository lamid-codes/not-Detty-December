function IndexFind(find, number){
	for (let index = 0; index < find.length; index++){
		if (find[index] == number){
			return index;
		}
	}
	return -1;
}
let newnumber = [1,2,3,4,5];
console.log(IndexFind(newnumber,5));