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

		TestRunner.run(
				new ListNode[] { createList(2, 4, 3), createList(5, 6, 4) },
				createList(7, 0, 8),
				solution.addTwoNumbers(createList(2, 4, 3), createList(5, 6, 4)));

		TestRunner.run(
				new ListNode[] { createList(0), createList(0) },
				createList(0),
				solution.addTwoNumbers(createList(0), createList(0)));

		TestRunner.run(
				new ListNode[] { createList(9, 9, 9, 9, 9, 9, 9), createList(9, 9, 9, 9) },
				createList(8, 9, 9, 9, 0, 0, 1),
				solution.addTwoNumbers(createList(9, 9, 9, 9, 9, 9, 9), createList(9, 9, 9, 9)));

		TestRunner.run(
				new ListNode[] { createList(1), createList(9) },
				createList(0, 1),
				solution.addTwoNumbers(createList(1), createList(9)));

		TestRunner.run(
				new ListNode[] { createList(9, 9), createList(1) },
				createList(0, 0, 1),
				solution.addTwoNumbers(createList(9, 9), createList(1)));

		TestRunner.run(
				new ListNode[] { createList(1, 8), createList(0) },
				createList(1, 8),
				solution.addTwoNumbers(createList(1, 8), createList(0)));
				
		TestRunner.run(
				new ListNode[] { createList(5), createList(5) },
				createList(0, 1),
				solution.addTwoNumbers(createList(5), createList(5)));

		TestRunner.run(
				new ListNode[] { createList(9, 9, 9), createList(9, 9, 9) },
				createList(8, 9, 9, 1),
				solution.addTwoNumbers(createList(9, 9, 9), createList(9, 9, 9)));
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
