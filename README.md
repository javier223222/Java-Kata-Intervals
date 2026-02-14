# Merge Intervals Kata (Java 17)

This kata implements a function that **merges overlapping (or touching) intervals** into a minimal set of non-overlapping ranges.

Intervals are merged when they:
- **overlap** (e.g., `(1,3)` and `(2,6)`)
- **touch** (e.g., `(1,2)` and `(2,3)`)

After merging, the output is returned as a list of intervals sorted by `start`.

---

## Function Signature

- `List<Interval> merge(List<Interval> intervals)`

Where:

- `Interval` is represented as: `Interval(start, end)` (e.g., a Java `record`)

---

## Rules

1. Sort intervals by `start` (and by `end` if needed).
2. Merge any intervals that overlap or touch.
3. Return the merged list in ascending order by `start`.

---

## Example

**Input**
`[(1,3), (2,6), (8,10), (15,18)]`

**Output**
`[(1,6), (8,10), (15,18)]`

---

## Edge Cases Covered

- Empty input list
- Unsorted input intervals
- Duplicate intervals
- Nested intervals (one interval fully inside another)
- Negative ranges
- Single-point intervals like `(5,5)`