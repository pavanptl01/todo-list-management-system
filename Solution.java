import java.util.Scanner;

/* ============================
   FREEZE: Interfaces & Driver
   ============================ */

// FREEZE CODE BEGINS
/**
 * The ListItem interface defines the basic information that any item
 * (such as a TaskItem) must have in this project.
 */
interface ListItem {
	String getId();
	String getDescription();
	String getDueDate();
	int getPriority();
	String toString();
}

/**
 * The IarrayList interface describes the basic operations for a simple
 * resizable (dynamic) list structure.
 */
interface IarrayList<T> {
	void add(T item);
	T get(int index);
	void set(int index, T item);
	T removeAt(int index);
	int size();
	boolean isEmpty();
}

/**
 * The IlinkedList interface describes the basic operations for a simple
 * singly linked list.
 */
interface IlinkedList<T> {
	void addFirst(T item);
	void addLast(T item);
	T removeFirst();
	int size();
	boolean isEmpty();
}

/**
 * The AbstractListManager class defines the complete set of operations
 * that any task-management system must support.
 */
abstract class AbstractListManager<T extends ListItem> {

	public abstract void addItem(T item);
	public abstract void removeItem(String taskID);
	public abstract void updateItem(String idtaskID, T newItem);
	public abstract boolean completeTask(String id);
	public abstract void removeCompletedTasks();
	public abstract T searchById(String taskID);
	public abstract TaskList<T> searchByDescription(String keyword);
	public abstract TaskList<T> getTasksByStatusSortedByPriority(String status);
	public abstract TaskList<T> getAllTasks();
	public abstract void sortByDescription();
	public abstract void sortByDueDate();
	public abstract void sortByPriority();
	public abstract void undo();
	public abstract void redo();
	public abstract boolean scheduleTask(String taskID);
	public abstract void scheduleTask(T task);
	public abstract ListItem processNextScheduledTask();
	public abstract void traverseBSTDFS();
	public abstract void traverseBSTBFS();
	public abstract T getNextHighPriorityTask();
	public abstract void displayHeap();
}

/**
 * The Solution class runs the To-Do List program.
 */
public class Solution {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ToDoListManager<TaskItem> manager = new ToDoListManager<>();

		while (sc.hasNextLine()) {
			String line = sc.nextLine();
			if (line == null) break;
			line = line.trim();
			if (line.isEmpty()) continue;

			String[] p = line.split(";", -1);
			String cmd = p[0];

			try {
				switch (cmd) {

				case "ADD":
					manager.addItem(new TaskItem(p[1], p[2], p[3], Integer.parseInt(p[4])));
					System.out.println("TASK ADDED");
					break;

				case "UPDATE":
					manager.updateItem(p[1], new TaskItem(p[1], p[2], p[3], Integer.parseInt(p[4])));
					System.out.println("TASK UPDATED");
					break;

				case "REMOVE":
					manager.removeItem(p[1]);
					System.out.println("TASK REMOVED");
					break;

				case "DISPLAY":
					TaskList<? extends ListItem> all = manager.getAllTasks();
					if (all.size() == 0) System.out.println("NOT FOUND");
					else for (int i = 0; i < all.size(); i++) System.out.println(all.get(i).toString());
					break;

				case "SEARCH_ID":
					ListItem found = manager.searchById(p[1]);
					System.out.println(found == null ? "NOT FOUND" : found.toString());
					break;

				case "SEARCH_DESC":
					TaskList<? extends ListItem> res = manager.searchByDescription(p[1]);
					if (res.size() == 0) System.out.println("NOT FOUND");
					else for (int i = 0; i < res.size(); i++) System.out.println(res.get(i).toString());
					break;

				case "SORT_DESC":
					manager.sortByDescription();
					System.out.println("SORTED");
					break;

				case "SORT_DUE":
					manager.sortByDueDate();
					System.out.println("SORTED");
					break;

				case "SORT_PRIO":
					manager.sortByPriority();
					System.out.println("SORTED");
					break;

				case "UNDO":
					manager.undo();
					System.out.println("UNDO");
					break;

				case "REDO":
					manager.redo();
					System.out.println("REDO");
					break;

				case "COMPLETE":
					boolean done = manager.completeTask(p[1]);
					System.out.println(done ? "TASK COMPLETED" : "NOT FOUND");
					break;

				case "REMOVE_COMPLETED":
					manager.removeCompletedTasks();
					System.out.println("COMPLETED REMOVED");
					break;

				case "GET_STATUS":
					TaskList<TaskItem> filtered = manager.getTasksByStatusSortedByPriority(p[1]);
					if (filtered.size() == 0) System.out.println("NOT FOUND");
					else for (int i = 0; i < filtered.size(); i++) System.out.println(filtered.get(i).toString());
					break;

				case "BST_DFS":
					manager.traverseBSTDFS();
					break;

				case "BST_BFS":
					manager.traverseBSTBFS();
					break;

				case "SCHEDULE_ID":
					System.out.println(manager.scheduleTask(p[1]) ? "TASK SCHEDULED" : "NOT FOUND");
					break;

				case "SCHEDULE":
					manager.scheduleTask(new TaskItem(p[1], p[2], p[3], Integer.parseInt(p[4])));
					System.out.println("NEW TASK SCHEDULED");
					break;

				case "PROCESS_NEXT":
					TaskItem next = manager.processNextScheduledTask();
					System.out.println(next == null ? "NOT FOUND" : next.toString());
					break;

				case "GET_NEXT_PRIORITY":
					TaskItem top = manager.getNextHighPriorityTask();
					System.out.println(top == null ? "NOT FOUND" : top.toString());
					break;

				case "DISPLAY_HEAP":
					manager.displayHeap();
					break;

				case "EXIT":
					System.out.println("GOODBYE");
					sc.close();
					return;

				default:
					System.out.println("UNKNOWN COMMAND");
				}

			} catch (Exception ex) {
				System.out.println("ERROR: " + ex.getMessage());
			}
		}

		sc.close();
	}
}

// FREEZE CODE ENDS


// ------------------------------
// TaskItem
// ------------------------------

class TaskItem implements ListItem, Comparable<TaskItem> {
	private String id;
	private String description;
	private String dueDate;
	private int priority;
	private String status;

	public TaskItem(String id, String description, String dueDate, int priority) {
		this(id, description, dueDate, priority, "TODO");
	}

	public TaskItem(String id, String description, String dueDate, int priority, String status) {
		this.id = id;
		this.description = description;
		this.dueDate = dueDate;
		this.priority = priority;
		setStatus(status);
	}

	public String getStatus()      { return status; }
	public String getId()          { return id; }
	public String getDueDate()     { return dueDate; }
	public int getPriority()       { return priority; }
	public String getDescription() { return description; }

	public void setPriority(int p)       { this.priority = p; }
	public void setDescription(String d) { this.description = d; }
	public void setDueDate(String dd)    { this.dueDate = dd; }

	public void setStatus(String status) {
		if (status == null) { this.status = "TODO"; return; }
		status = status.toUpperCase();
		if (!status.equals("TODO") && !status.equals("SCHEDULED") && !status.equals("DONE")) {
			status = "TODO";
		}
		this.status = status;
	}

	@Override
	public int compareTo(TaskItem other) {
		int cmp = this.description.compareToIgnoreCase(other.description);
		if (cmp != 0) return cmp;
		return this.id.compareToIgnoreCase(other.id);
	}

	@Override
	public String toString() {
		return "ID:" + id
			+ ", Desc:" + description
			+ ", Due:" + dueDate
			+ ", Priority:" + priority
			+ ", Status:" + status;
	}
}


// ------------------------------
// TaskList
// ------------------------------

class TaskList<T> implements IarrayList<T> {
	private T[] input;
	private int size;

	@SuppressWarnings("unchecked")
	public TaskList() {
		input = (T[]) new Object[10];
		size = 0;
	}

	@Override public int size()    { return size; }
	@Override public boolean isEmpty() { return size == 0; }

	@Override
	public void set(int index, T item) {
		checkIndex(index);
		input[index] = item;
	}

	@Override
	public T get(int index) {
		checkIndex(index);
		return input[index];
	}

	@Override
	public void add(T item) {
		ensureCapacity(size + 1);
		input[size++] = item;
	}

	@Override
	public T removeAt(int index) {
		checkIndex(index);
		T removed = input[index];
		for (int i = index; i < size - 1; i++) {
			input[i] = input[i + 1];
		}
		input[size - 1] = null;
		size--;
		return removed;
	}

	@SuppressWarnings("unchecked")
	private void ensureCapacity(int minCapacity) {
		if (minCapacity <= input.length) return;
		int newCap = Math.max(input.length * 2, minCapacity);
		T[] newArr = (T[]) new Object[newCap];
		for (int i = 0; i < size; i++) newArr[i] = input[i];
		input = newArr;
	}

	private void checkIndex(int index) {
		if (index < 0 || index >= size)
			throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
	}
}


// ------------------------------
// TaskLinkedList
// ------------------------------

class TaskLinkedList<T> implements IlinkedList<T> {
	private static class Node<E> {
		E data;
		Node<E> next;
		Node(E data) { this.data = data; this.next = null; }
	}

	private Node<T> first;
	private Node<T> last;
	private int size;

	public TaskLinkedList() { first = null; last = null; size = 0; }

	@Override public int size()        { return size; }
	@Override public boolean isEmpty() { return size == 0; }

	@Override
	public void addFirst(T item) {
		Node<T> node = new Node<>(item);
		node.next = first;
		first = node;
		if (last == null) last = node;
		size++;
	}

	@Override
	public void addLast(T item) {
		Node<T> node = new Node<>(item);
		if (last == null) { first = last = node; }
		else { last.next = node; last = node; }
		size++;
	}

	@Override
	public T removeFirst() {
		if (first == null) throw new java.util.NoSuchElementException("Empty List");
		T value = first.data;
		first = first.next;
		if (first == null) last = null;
		size--;
		return value;
	}

	public T peekF() { return first == null ? null : first.data; }
}


// ------------------------------
// Scheduler
// ------------------------------

class Scheduler<T> {
	private TaskLinkedList<T> queue;

	public Scheduler()          { this.queue = new TaskLinkedList<>(); }
	public boolean isEmpty()    { return queue.isEmpty(); }
	public int size()           { return queue.size(); }

	public void scheduleTask(T t) { queue.addLast(t); }

	public T nextTask() {
		if (queue.isEmpty()) return null;
		return queue.removeFirst();
	}

	public T NextT() {
		if (queue.isEmpty()) return null;
		return queue.peekF();
	}
}


// ------------------------------
// UndoRedoManager
// ------------------------------

class UndoRedoManager<T> {
	private TaskLinkedList<T> stack;

	public UndoRedoManager()   { this.stack = new TaskLinkedList<>(); }
	public boolean isEmpty()   { return stack.isEmpty(); }
	public int size()          { return stack.size(); }
	public T peek()            { return stack.peekF(); }

	public void push(T item)   { stack.addFirst(item); }

	public T pop() {
		if (stack.isEmpty()) return null;
		return stack.removeFirst();
	}

	public void remove() {
		while (!stack.isEmpty()) stack.removeFirst();
	}
}


// ------------------------------
// PriorityTaskManager
// ------------------------------

class PriorityTaskManager<T extends TaskItem> {
	private TaskList<T> heap;

	public PriorityTaskManager() { this.heap = new TaskList<>(); }

	public void insert(T task) {
		if (!"TODO".equalsIgnoreCase(task.getStatus())) return;
		heap.add(task);
		siftUp(heap.size() - 1);
	}

	public T extractMax() {
		if (heap == null || heap.isEmpty()) return null;
		int n = heap.size();
		T max = heap.get(0);
		T last = heap.removeAt(n - 1);
		if (!heap.isEmpty()) {
			heap.set(0, last);
			siftDown(0);
		}
		return max;
	}

	public void buildHeap(TaskList<T> tasks) {
		TaskList<T> newHeap = new TaskList<>();
		for (int i = 0; i < tasks.size(); i++) {
			T task = tasks.get(i);
			if ("TODO".equalsIgnoreCase(task.getStatus())) newHeap.add(task);
		}
		heap = newHeap;
		int n = heap.size();
		for (int i = n / 2 - 1; i >= 0; i--) siftDown(i);
	}

	public T maxValue() {
		if (heap == null || heap.isEmpty()) return null;
		return heap.get(0);
	}

	public void displayHeap() {
		if (heap == null || heap.isEmpty()) { System.out.println("NOT FOUND"); return; }
		for (int i = 0; i < heap.size(); i++) System.out.println(heap.get(i).toString());
	}

	private boolean higherPriority(T a, T b) { return a.getPriority() > b.getPriority(); }

	private void siftUp(int index) {
		while (index > 0) {
			int parent = (index - 1) / 2;
			if (!higherPriority(heap.get(index), heap.get(parent))) break;
			swap(index, parent);
			index = parent;
		}
	}

	private void siftDown(int index) {
		int n = heap.size();
		while (true) {
			int left = 2 * index + 1, right = 2 * index + 2, largest = index;
			if (left < n && higherPriority(heap.get(left), heap.get(largest))) largest = left;
			if (right < n && higherPriority(heap.get(right), heap.get(largest))) largest = right;
			if (largest == index) break;
			swap(index, largest);
			index = largest;
		}
	}

	private void swap(int i, int j) {
		T a = heap.get(i), b = heap.get(j);
		heap.set(i, b);
		heap.set(j, a);
	}
}


// ------------------------------
// TaskTree (BST)
// ------------------------------

class TaskTree<T extends TaskItem> {
	class TreeNode {
		T val;
		TreeNode left, right;
		TreeNode(T v) { val = v; left = right = null; }
	}

	TreeNode root;

	public TaskTree() { root = null; }

	public void buildTree(TaskList<T> tasks) {
		root = null;
		for (int i = 0; i < tasks.size(); i++) insert(tasks.get(i));
	}

	public void insert(T task) { root = insertRec(root, task); }

	private TreeNode insertRec(TreeNode node, T task) {
		if (node == null) return new TreeNode(task);
		int cmp = task.getDescription().compareToIgnoreCase(node.val.getDescription());
		if (cmp < 0) node.left  = insertRec(node.left, task);
		else         node.right = insertRec(node.right, task);
		return node;
	}

	public void dfsPrint() {
		if (root == null) { System.out.println("NOT FOUND"); return; }
		dfs(root);
	}

	private void dfs(TreeNode node) {
		if (node == null) return;
		dfs(node.left);
		System.out.println(node.val.getDescription());
		dfs(node.right);
	}

	public void bfsPrint() {
		if (root == null) { System.out.println("NOT FOUND"); return; }
		TaskLinkedList<TreeNode> q = new TaskLinkedList<>();
		q.addLast(root);
		while (!q.isEmpty()) {
			TreeNode cur = q.removeFirst();
			System.out.println(cur.val.getDescription());
			if (cur.left  != null) q.addLast(cur.left);
			if (cur.right != null) q.addLast(cur.right);
		}
	}
}


// ------------------------------
// ToDoListManager
// ------------------------------

class ToDoListManager<T extends TaskItem> extends AbstractListManager<T> {

	private TaskList<T> taskList;
	private UndoRedoManager<TaskList<T>> undoHistory;
	private UndoRedoManager<TaskList<T>> redoHistory;
	private Scheduler<T> scheduledTasks;
	private PriorityTaskManager<T> highPriorityTasks;
	private TaskTree<T> taskTree;

	public ToDoListManager() {
		taskList          = new TaskList<>();
		undoHistory       = new UndoRedoManager<>();
		redoHistory       = new UndoRedoManager<>();
		scheduledTasks    = new Scheduler<>();
		highPriorityTasks = new PriorityTaskManager<>();
		taskTree          = new TaskTree<>();
	}

	private TaskList<T> copyTaskList(TaskList<T> src) {
		TaskList<T> copy = new TaskList<>();
		for (int i = 0; i < src.size(); i++) copy.add(src.get(i));
		return copy;
	}

	private void resetStructures() {
		highPriorityTasks.buildHeap(taskList);
		taskTree.buildTree(taskList);
	}

	private void rebuildTreeOnly() { taskTree.buildTree(taskList); }

	private void saveStateForUndo() {
		undoHistory.push(copyTaskList(taskList));
		redoHistory.remove();
	}

	private int findId(String id) {
		for (int i = 0; i < taskList.size(); i++)
			if (taskList.get(i).getId().equals(id)) return i;
		return -1;
	}

	@Override
	public void addItem(T item) {
		saveStateForUndo();
		taskList.add(item);
		resetStructures();
	}

	@Override
	public void removeItem(String taskID) {
		int idx = findId(taskID);
		if (idx == -1) return;
		saveStateForUndo();
		taskList.removeAt(idx);
		resetStructures();
	}

	@Override
	public void updateItem(String idtaskID, T newItem) {
		int idx = findId(idtaskID);
		if (idx == -1) return;
		newItem.setStatus(taskList.get(idx).getStatus());
		taskList.set(idx, newItem);
		resetStructures();
	}

	@Override
	public boolean completeTask(String id) {
		int idx = findId(id);
		if (idx == -1) return false;
		taskList.get(idx).setStatus("DONE");
		resetStructures();
		return true;
	}

	@Override
	public void removeCompletedTasks() {
		saveStateForUndo();
		int i = 0;
		while (i < taskList.size()) {
			if ("DONE".equalsIgnoreCase(taskList.get(i).getStatus())) taskList.removeAt(i);
			else i++;
		}
		resetStructures();
	}

	@Override
	public T searchById(String taskID) {
		int idx = findId(taskID);
		return idx == -1 ? null : taskList.get(idx);
	}

	@Override
	public TaskList<T> searchByDescription(String keyword) {
		TaskList<T> result = new TaskList<>();
		if (keyword == null) return result;
		String kw = keyword.toLowerCase();
		for (int i = 0; i < taskList.size(); i++) {
			T t = taskList.get(i);
			if (t.getDescription().toLowerCase().contains(kw)) result.add(t);
		}
		return result;
	}

	@Override
	public TaskList<T> getAllTasks() { return taskList; }

	@Override
	public TaskList<T> getTasksByStatusSortedByPriority(String status) {
		TaskList<T> filtered = new TaskList<>();
		if (status == null) return filtered;
		for (int i = 0; i < taskList.size(); i++) {
			T t = taskList.get(i);
			if (status.equalsIgnoreCase(t.getStatus())) filtered.add(t);
		}
		// Bubble sort descending by priority
		for (int i = 0; i < filtered.size(); i++)
			for (int j = 0; j < filtered.size() - 1 - i; j++) {
				T a = filtered.get(j), b = filtered.get(j + 1);
				if (a.getPriority() < b.getPriority()) { filtered.set(j, b); filtered.set(j + 1, a); }
			}
		return filtered;
	}

	@Override
	public void sortByPriority() {
		int n = taskList.size();
		for (int i = 0; i < n; i++)
			for (int j = 0; j < n - 1 - i; j++) {
				T a = taskList.get(j), b = taskList.get(j + 1);
				if (a.getPriority() > b.getPriority()) { taskList.set(j, b); taskList.set(j + 1, a); }
			}
		rebuildTreeOnly();
	}

	@Override
	public void sortByDueDate() {
		int n = taskList.size();
		for (int i = 0; i < n; i++)
			for (int j = 0; j < n - 1 - i; j++) {
				T a = taskList.get(j), b = taskList.get(j + 1);
				if (a.getDueDate().compareTo(b.getDueDate()) > 0) { taskList.set(j, b); taskList.set(j + 1, a); }
			}
		rebuildTreeOnly();
	}

	@Override
	public void sortByDescription() {
		int n = taskList.size();
		for (int i = 0; i < n; i++)
			for (int j = 0; j < n - 1 - i; j++) {
				T a = taskList.get(j), b = taskList.get(j + 1);
				if (a.getDescription().compareToIgnoreCase(b.getDescription()) > 0) { taskList.set(j, b); taskList.set(j + 1, a); }
			}
		rebuildTreeOnly();
	}

	@Override
	public void undo() {
		if (undoHistory.isEmpty()) return;
		redoHistory.push(copyTaskList(taskList));
		taskList = undoHistory.pop();
		resetStructures();
	}

	@Override
	public void redo() {
		if (redoHistory.isEmpty()) return;
		undoHistory.push(copyTaskList(taskList));
		taskList = redoHistory.pop();
		resetStructures();
	}

	@Override
	public void scheduleTask(T task) {
		task.setStatus("SCHEDULED");
		taskList.add(task);
		scheduledTasks.scheduleTask(task);
		resetStructures();
	}

	@Override
	public T processNextScheduledTask() {
		T task = scheduledTasks.nextTask();
		if (task == null) return null;
		task.setStatus("DONE");
		resetStructures();
		return task;
	}

	@Override
	public boolean scheduleTask(String taskID) {
		int idx = findId(taskID);
		if (idx == -1) return false;
		T task = taskList.get(idx);
		if (!"TODO".equalsIgnoreCase(task.getStatus())) return false;
		task.setStatus("SCHEDULED");
		scheduledTasks.scheduleTask(task);
		resetStructures();
		return true;
	}

	@Override
	public void traverseBSTBFS() { taskTree.buildTree(taskList); taskTree.bfsPrint(); }

	@Override
	public void traverseBSTDFS() { taskTree.buildTree(taskList); taskTree.dfsPrint(); }

	@Override
	public T getNextHighPriorityTask() {
		highPriorityTasks.buildHeap(taskList);
		return highPriorityTasks.maxValue();
	}

	@Override
	public void displayHeap() { highPriorityTasks.displayHeap(); }
}
