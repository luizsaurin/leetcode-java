package main.medium;

import test.TestRunner;

/**
 * @see https://leetcode.com/problems/add-two-numbers/
 */
public class AddTwoNumbers {

	public static class ListNode {
		public int val;
		public ListNode next;

		ListNode() {
		}

		ListNode(int val) {
			this.val = val;
		}

		ListNode(int val, ListNode next) {
			this.val = val;
			this.next = next;
		}
	}

	public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
		return null;
	}

	@SuppressWarnings("java:S1172")
	public static void main(String[] args) {

		AddTwoNumbers solution = new AddTwoNumbers();

		ListNode l1 = createList(2, 4, 3);
		ListNode l2 = createList(5, 6, 4);
		ListNode expected1 = createList(7, 0, 8);

		TestRunner.run(new ListNode[] { l1, l2 }, expected1, solution.addTwoNumbers(l1, l2));

		ListNode l3 = createList(0);
		ListNode l4 = createList(0);
		ListNode expected2 = createList(0);

		TestRunner.run(new ListNode[] { l3, l4 }, expected2, solution.addTwoNumbers(l3, l4));

		ListNode l5 = createList(9, 9, 9, 9, 9, 9, 9);
		ListNode l6 = createList(9, 9, 9, 9);
		ListNode expected3 = createList(8, 9, 9, 9, 0, 0, 1);

		TestRunner.run(new ListNode[] { l5, l6 }, expected3, solution.addTwoNumbers(l5, l6));
	}

	private static ListNode createList(int... values) {

		ListNode dummy = new ListNode(0);
		ListNode current = dummy;

		for (int value : values) {
			current.next = new ListNode(value);
			current = current.next;
		}

		return dummy.next;
	}

}
