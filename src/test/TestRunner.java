package test;

import java.lang.reflect.Array;
import java.util.Objects;

import main.medium.AddTwoNumbers.ListNode;

/**
 * Lightweight, dependency-free testing utility for LeetCode solutions. Test
 * results, formats inputs and outputs, and prints a color-coded result to the
 * console.
 * 
 * For now, it supports simple structures such as:
 * int, Integer, boolean, Boolean, String, int[], boolean[], String[], int[][],
 * Object[]
 * 
 * More complex structures such as Linked Lists and Binary Trees may need custom
 * comparison methods
 * 
 * @version 2.0
 */
@SuppressWarnings({ "java:S1118", "java:S106" })
public class TestRunner {

	private static final String GREEN = "\u001B[32m";
	private static final String RED = "\u001B[31m";
	private static final String RESET = "\u001B[0m";

	public static void run(Object input, Object expected, Object output) {

		boolean passed = deepEquals(output, expected);

		String status = passed
				? GREEN + "PASSED" + RESET
				: RED + "FAILED" + RESET;

		System.out.printf(
				"[%s] Input: %s | Output: %s | Expected: %s%n",
				status,
				format(input),
				format(output),
				format(expected));
	}

	@SuppressWarnings("java:S3776")
	private static boolean deepEquals(Object a, Object b) {

		if (a == b) {
			return true;
		}

		if (a == null || b == null) {
			return false;
		}

		// Compare linked lists by their contents
		if (a instanceof ListNode nodeA && b instanceof ListNode nodeB) {

			while (nodeA != null && nodeB != null) {

				if (nodeA.val != nodeB.val) {
					return false;
				}

				nodeA = nodeA.next;
				nodeB = nodeB.next;
			}

			return nodeA == null && nodeB == null;
		}

		// Compare arrays, including nested arrays
		if (a.getClass().isArray() && b.getClass().isArray()) {

			int length = Array.getLength(a);

			if (length != Array.getLength(b)) {
				return false;
			}

			for (int i = 0; i < length; i++) {

				if (!deepEquals(Array.get(a, i), Array.get(b, i))) {
					return false;
				}
			}

			return true;
		}

		return Objects.equals(a, b);
	}

	private static String format(Object value) {

		if (value == null) {
			return "null";
		}

		// Format linked lists
		if (value instanceof ListNode node) {

			StringBuilder sb = new StringBuilder();

			while (node != null) {

				sb.append(node.val);

				if (node.next != null) {
					sb.append(" -> ");
				}

				node = node.next;
			}

			return sb.toString();
		}

		// Format arrays, including nested arrays
		if (value.getClass().isArray()) {

			StringBuilder sb = new StringBuilder("[");
			int length = Array.getLength(value);

			for (int i = 0; i < length; i++) {

				if (i > 0) {
					sb.append(", ");
				}

				sb.append(format(Array.get(value, i)));
			}

			return sb.append("]").toString();
		}

		return value.toString();
	}
}