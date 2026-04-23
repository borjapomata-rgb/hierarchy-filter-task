import kotlin.IntArray

/**
 * A `Hierarchy` stores an arbitrary forest using DFS order + depths.
 */
interface Hierarchy {
  val size: Int

  fun nodeId(index: Int): Int
  fun depth(index: Int): Int

  fun formatString(): String {
    return (0 until size).joinToString(
      separator = ", ",
      prefix = "[",
      postfix = "]"
    ) { i -> "${nodeId(i)}:${depth(i)}" }
  }
}

/**
 * A node is present in the filtered hierarchy iff:
 * - it passes the predicate
 * - AND all its ancestors pass
 */
fun Hierarchy.filter(nodeIdPredicate: (Int) -> Boolean): Hierarchy {
  if (size == 0) return ArrayBasedHierarchy(IntArray(0), IntArray(0))

  val resultIds = mutableListOf<Int>()
  val resultDepths = mutableListOf<Int>()

  // Tracks whether node at each depth is valid
  val validAtDepth = mutableListOf<Boolean>()

  for (i in 0 until size) {
    val id = nodeId(i)
    val depth = depth(i)

    // Ensure list can hold current depth
    if (validAtDepth.size <= depth) {
      validAtDepth.add(true)
    }

    val passes = nodeIdPredicate(id)
    val parentValid = if (depth == 0) true else validAtDepth[depth - 1]

    val isValid = passes && parentValid
    validAtDepth[depth] = isValid

    if (isValid) {
      resultIds.add(id)
      resultDepths.add(depth)
    }
  }

  return ArrayBasedHierarchy(resultIds.toIntArray(), resultDepths.toIntArray())
}

class ArrayBasedHierarchy(
  private val myNodeIds: IntArray,
  private val myDepths: IntArray,
) : Hierarchy {

  override val size: Int = myDepths.size

  override fun nodeId(index: Int): Int = myNodeIds[index]

  override fun depth(index: Int): Int = myDepths[index]
}