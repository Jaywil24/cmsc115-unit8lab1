# Lab Reflection: Git Version Control + Debugging (BuggyProgram)

## Student Name
Justin Wilson.

## GitHub Repository URL
(https://github.com/Jaywil24/cmsc115-unit8lab1).

---

# Commit 1: Initial Commit

## What did you include in this commit?
-the starter program, the three JUnit test files and the README

## What was the purpose of this commit?
-saving the original code as a baseline before making changes

---

# Commit 2: Task 1 (getGrade)

## Which tests in Task1Test were failing before your fix?
-highScoreExceeds, midScoreMeets, eightyIsMeets, eightyNineIsMeets

## What was the issue in the code?
-"Meets" and "Exceeds" were swapped, and > left out the boundary scores of 90 and 80

## What change did you make to fix it?
-swapped the two return values and changed > to >=

## How did the tests help guide your fix?
-the failures showed the expected and actual grade for each score, which pointed to the swapped labels and the boundaries

---

# Commit 3: Task 2 (sumEvenNumbers)

## Which tests in Task2Test were failing before your fix?
-All five: mixedValues, allOdd, allEven, emptyArray, and negativeEvens. Each one crashed with an ArrayIndexOutOfBoundsException.

## What was the issue in the code?
- The loop condition used <= values.length, so it ran one step past the end of the array. The sum also started at 1 instead of 0, which would have made every result 1 too high.

## What change did you make to fix it?
-Changed the loop condition from <= to < and started sum at 0.

## How did the tests help guide your fix?
-The exception pointed to line 21 and showed the index going out of bounds, which led me to the loop condition. The expected values in the tests also showed the sum had to start at 0.

---

# Commit 4: Task 3 (sumRange)

## Which tests in Task3Test were failing before your fix?
-None. All four tests (oneToFive, singleNumber, zeroToTen, negativeRange) passed on the first run.

## What was the issue in the code?
-No logical issue was found. The loop already starts at start, uses <= end so the end value is included, and starts sum at 0.

## What change did you make to fix it?
-No code change was needed. I verified the method with the tests and documented the result.


## How did the tests help guide your fix?
-Because every test passed, the tests confirmed the method was already correct and showed I shouldn't change code that works.

---

# Overall Reflection

## Which task was the easiest to fix? Why?
-

## Which task was the most difficult? Why?
-

## How did Git help you track your progress through the debugging process?
-

## Why is it important to make small, frequent commits when debugging code?
-

## What did you learn about using JUnit tests to guide debugging?
-

---

# Commit 5: Final Reflection

## What did you complete or update before making this final commit?
-

## Why is it useful to document your work after completing a programming task?
-