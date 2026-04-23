# Hierarchy Filter Task

## Overview
Implements a filter operation on a DFS-based hierarchy structure.

Each node is included only if:
- it passes the predicate
- AND all its ancestors pass

## Approach
- Single pass (O(n))
- Tracks ancestor validity using depth
- No recursion (safe for deep trees)

## Structure
- `Hierarchy.kt` → implementation
- `FilterTest.kt` → test cases

## Test Coverage
- Basic example
- All nodes pass
- No nodes pass
- Parent removal cascades to children
- Root removal removes entire subtree
- Multiple roots (forest)

## Notes
Focus on correctness, efficiency, and clarity.