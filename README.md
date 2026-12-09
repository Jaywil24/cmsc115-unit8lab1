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
-The reverse-order test (sumRange(5, 1)) failed. It expected 15 but got 0. My original tests only checked normal ranges and all passed, so I missed this case at first.

## What was the issue in the code?
-When start was greater than end, the loop condition (i <= end) was false from the beginning, so the loop never ran and the method returned 0.

## What change did you make to fix it?
-Added a check at the start of the method that swaps start and end if they are in reverse order, so the loop always runs from the smaller number to the larger one.


## How did the tests help guide your fix?
-The failing test showed the exact input and the expected result, which pointed to the missing reverse-order case. It also showed that passing tests aren't enough if the tests don't cover every case.
---

# Overall Reflection

## Which task was the easiest to fix? Why?
-Task 1 (getGrade). The failing tests showed the expected and actual grade side by side, so it was easy to see the labels were swapped and the boundaries were off.

## Which task was the most difficult? Why?
-Task 2 (sumEvenNumbers). There were two separate bugs, and the crash from the loop condition hid the second bug (sum starting at 1) until the first was fixed.

## How did Git help you track your progress through the debugging process?
-Each fix got its own commit, so GitHub shows a clear history of what changed and when. I could also go back to the original version if a fix broke something.

## Why is it important to make small, frequent commits when debugging code?
-Small commits keep each change separate, which makes it easier to find which change caused a problem and to undo just that change without losing other work.

## What did you learn about using JUnit tests to guide debugging?
-The tests show exactly which inputs fail and what the result should be, so you fix the actual problem instead of guessing. Re-running them after each fix confirms it worked.

---

# Commit 5: Final Reflection

## What did you complete or update before making this final commit?
-I completed the Overall Reflection and reviewed the README to confirm my name, repository URL, and all task sections were filled in.

## Why is it useful to document your work after completing a programming task?
-It explains what was changed and why, so other developers, or I later, can understand the code and the decisions behind it.