# 1.5-Java-Utils

---
  
# 🎯 Objectives

These exercises aim to develop proficiency in Java file I/O operations, including directory traversal, file reading/writing, and object serialization. Students will learn to work with configuration files to parameterize their applications and implement data security through encryption/decryption using the AES algorithm. The exercises progress from basic file manipulation to advanced concepts like recursive directory listing and cryptographic operations, emphasizing command-line execution and cross-platform compatibility.

The exercises for all 3 levels must be executed from the command line and not only from the editor. Create a file named "readme.txt" to explain the commands to execute for each exercise. These commands must allow compiling Java source files (.java) into Java bytecode files (.class) on one hand, and executing them on the other.

Use Eclipse or IntelliJ for all exercises.
You can build Maven, Gradle, or simply Java projects.
Follow the best practices document detailed in Sprint 0 to comply with the standards for GitHub repository submissions.
Program in English
Use relative paths and not absolute paths.
Use File.separator to ensure portability and compatibility of your code across different operating systems.

---
#Exercises to Perform

## Level 1

###Exercise 1: 

Create a class that lists alphabetically the content of a directory received as a parameter.


###Exercise 2:

Add to the class from the previous exercise, the functionality to list a directory tree with the content of all its levels (recursively) so that they are printed on screen in alphabetical order within each level, also indicating whether it is a directory (D) or a file (F), and its last modification date.


###Exercise 3:

Modify the previous exercise. Now, instead of displaying the result on the screen, save the result in a TXT file.


###Exercise 4:

Add the functionality to read any TXT file and display its content on the console.


###Exercise 5:

Now the program must serialize a Java Object to a .ser file and then deserialize it.

 
## Level 2

### Exercise 1:

Execute exercise 3 from the previous level by parameterizing all methods in a configuration file.
You can use a Java Properties file, or the Apache Commons Configuration library if you prefer.
From the previous exercise, parameterize the following:

Directory to read.
Name and directory of the resulting TXT file.


## Level 3

### Exercise 1:

Create a utility that encrypts and decrypts the resulting files from the previous levels.
Use the AES algorithm in ECB or CBC mode of operation with PKCS5Padding padding method. You can use javax.crypto or org.apache.commons.crypto.

---
# 💻 Technologies Used  

- **Java** → Programming language (used to write applications)
- **IntelliJ** → Software application that provides tools for writing, debugging, and running code.
- **Git** → Version control  

---

## 📋 Requirements  
- Java 19
- IntelliJ or another IDE 
- Git 2.51

---

### 🛠️ Setup

1. Clone the repository:
https://github.com/polserrano8/1.5-Java-Utils
2. Open the project with IntelliJ IDEA.
3. Each exercise can be compiled and executed from the command line using javac and java:
	Compile the code:
	javac -d bin src\s1_5_JavaUtils_Niv1_Ex1\main\java\exerciseResolution\Model\*.java

	Depending on the exercise, the number should be modified in the path (Exercise_2, 	Exercise_3, etc.).

	Execute Main.java adding the desired directory:
	java -cp bin exerciseResolution.Main "src\s1_5_JavaUtils_Niv1_Ex1\main\java\exerciseResolution"

	In the same way as for the compilation, the number should be modified in the path to 	be able to execute the program from the terminal (Exercise_2, Exercise_3, etc.).

	Follow the console prompts to test each feature
	Ensure appropriate read/write permissions for file paths used.
---

## 🔗 Contributions
The project ignores `.idea/`, `.out/`, `.iml`.

1. Fork the repository
2. Create a new branch: `git checkout -b feature/NewFeature`
3. Make your changes and commit them: `git commit -m 'Add New Feature'`
4. Push the changes to your branch: `git push origin feature/NewFeature`
5. Open a pull request
