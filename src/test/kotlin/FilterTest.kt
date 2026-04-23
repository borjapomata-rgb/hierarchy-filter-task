import kotlin.test.Test
import kotlin.test.assertEquals

class FilterTest {

  @Test
  fun testFilter_basicExample() {
    val unfiltered: Hierarchy = ArrayBasedHierarchy(
      intArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11),
      intArrayOf(0, 1, 2, 3, 1, 0, 1, 0, 1, 1, 2)
    )

    val filteredActual = unfiltered.filter { it % 3 != 0 }

    val filteredExpected: Hierarchy = ArrayBasedHierarchy(
      intArrayOf(1, 2, 5, 8, 10, 11),
      intArrayOf(0, 1, 1, 0, 1, 2)
    )

    assertEquals(filteredExpected.formatString(), filteredActual.formatString())
  }

  @Test
  fun testFilter_allPass() {
    val hierarchy = ArrayBasedHierarchy(
      intArrayOf(1, 2, 3),
      intArrayOf(0, 1, 2)
    )

    val result = hierarchy.filter { true }

    assertEquals(hierarchy.formatString(), result.formatString())
  }

  @Test
  fun testFilter_nonePass() {
    val hierarchy = ArrayBasedHierarchy(
      intArrayOf(1, 2, 3),
      intArrayOf(0, 1, 2)
    )

    val result = hierarchy.filter { false }

    assertEquals("[]", result.formatString())
  }

  @Test
  fun testFilter_parentFails_removesChildren() {
    val hierarchy = ArrayBasedHierarchy(
      intArrayOf(1, 2, 3, 4),
      intArrayOf(0, 1, 2, 1)
    )

    val result = hierarchy.filter { it != 2 }

    val expected = ArrayBasedHierarchy(
      intArrayOf(1, 4),
      intArrayOf(0, 1)
    )

    assertEquals(expected.formatString(), result.formatString())
  }

  @Test
  fun testFilter_rootFails_entireTreeRemoved() {
    val hierarchy = ArrayBasedHierarchy(
      intArrayOf(1, 2, 3),
      intArrayOf(0, 1, 2)
    )

    val result = hierarchy.filter { it != 1 }

    assertEquals("[]", result.formatString())
  }

  @Test
  fun testFilter_multipleRoots() {
    val hierarchy = ArrayBasedHierarchy(
      intArrayOf(1, 2, 3, 4),
      intArrayOf(0, 1, 0, 1)
    )

    val result = hierarchy.filter { it != 2 }

    val expected = ArrayBasedHierarchy(
      intArrayOf(1, 3, 4),
      intArrayOf(0, 0, 1)
    )

    assertEquals(expected.formatString(), result.formatString())
  }
}