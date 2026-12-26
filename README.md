Date of Resolution: 07 September 2026

## 1) LC1470 - Shuffle the Array

Class: `LC1470_ShuffleTheArray`

### Problem Statement
Given the array `nums` of length `2n`, and integer `n`, return a new array `result` such that:

- `result[0] = nums[0]`
- `result[1] = nums[n]`
- `result[2] = nums[1]`
- `result[3] = nums[n + 1]`
- ...
- `result[2n - 2] = nums[n - 1]`
- `result[2n - 1] = nums[2n - 1]`

In simpler words, the array should be rearranged as:
`[x1, y1, x2, y2, ..., xn, yn]` where `x1...xn` are the first half of the array and `y1...yn` are the second half.

### Example
Input:
`nums = [2,5,1,3,4,7], n = 3`

Output:
`[2,3,5,4,1,7]`

Explanation:
- `x1 = 2, x2 = 5, x3 = 1`
- `y1 = 3, y2 = 4, y3 = 7`
- Final arrangement: `[2,3,5,4,1,7]`

### Approach Used
I created a new array `sol` of the same length as the input array. Then, using a loop from `0` to `n - 1`, I placed:

- `arr[i]` at the next index in the result array
- `arr[i + n]` immediately after it

This produced the required alternating order without disturbing the original data.

### Time and Space Complexity
- Time Complexity: `O(n)`
- Space Complexity: `O(n)`

---

## 2) LC1480 - Running Sum of 1D Array

Class: `LC1480_RunningSum1DArray`

### Problem Statement
Given an array `nums`, we define a running sum as:

- `runningSum[i] = sum(nums[0] ... nums[i])`

Return the running sum of `nums`.

### Example
Input:
`nums = [1,2,3,4]`

Output:
`[1,3,6,10]`

Explanation:
- Running sum is calculated as:
  - `[1]`
  - `[1 + 2]`
  - `[1 + 2 + 3]`
  - `[1 + 2 + 3 + 4]`

### Algorithm Name
Prefix Sum

### Approach Used
I created a result array `sol` of the same length. The first element is assigned directly as `arr[0]`, and then each subsequent element is computed as:

- `sol[i] = sol[i - 1] + arr[i]`

This keeps a cumulative total while traversing the array once.

### Time and Space Complexity
- Time Complexity: `O(n)`
- Space Complexity: `O(n)`

---

## 3) LC1929 - Concatenation of Array

Class: `LC1929_ConcatenationArray`

### Problem Statement
You are given an integer array `nums` of length `n`. You need to create an array `ans` of length `2n` such that:

- `ans[i] == nums[i]` for `0 <= i < n`
- `ans[i + n] == nums[i]` for `0 <= i < n`

In other words, the array is concatenated with itself.

### Example
Input:
`nums = [1,2,1]`

Output:
`[1,2,1,1,2,1]`

### Approach Used
I created a new array `sol` of size `2 * len`. Then, in a single loop, I assigned:

- `sol[i] = arr[i]`
- `sol[i + len] = arr[i]`

This copies each value into both halves of the result array.

### Time and Space Complexity
- Time Complexity: `O(n)`
- Space Complexity: `O(n)`

---

These solutions are implemented in the Java classes located in `src/arrays/basic` and follow an efficient linear traversal approach.
