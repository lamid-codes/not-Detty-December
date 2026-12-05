sentence = "pineapple"
count = ""
for char in range(len(sentence)):
	if char % 2 == 0:
		count += sentence[char]
print(count)