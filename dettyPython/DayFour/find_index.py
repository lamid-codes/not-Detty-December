def find_index(find, number):
	for index in range(len(find)):
		if find[index] == number:
			return index
	return -1
newnumber = [1,2,3,4,5]
print(find_index(newnumber,5))