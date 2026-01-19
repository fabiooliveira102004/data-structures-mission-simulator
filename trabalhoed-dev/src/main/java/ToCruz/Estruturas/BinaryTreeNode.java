package ToCruz.Estruturas;

import ToCruz.Estruturas.Array.ArrayUnorderedList;
import ToCruz.Estruturas.BinaryTree.BinaryTreeADT;
import ToCruz.Estruturas.Exceptions.ElementNotFoundException;
import ToCruz.Estruturas.Exceptions.EmptyListException;
import ToCruz.Estruturas.Queue.LinkedQueue;

import java.util.Iterator;

/**
 * BinaryTreeNode class represents a node in a binary tree.
 *
 * @param <T> The type of element stored in the node.
 */
public class BinaryTreeNode<T> {

    /**
     * The element stored in the node.
     */
    protected T element;

    /**
     * References to the left and right children of the node.
     */
    protected BinaryTreeNode<T> left, right;

    /**
     * Reference to the parent of the node.
     */
    protected BinaryTreeNode<T> parent;

    /**
     * Height of the node for balancing purposes.
     */
    protected int height;

    /**
     * Balance factor of the node for balancing purposes.
     */
    protected int balance;

    /**
     * Constructs a BinaryTreeNode with the specified element.
     *
     * @param element The element to be stored in the node.
     */
    public BinaryTreeNode(T element) {
        this(element, null, null);
    }

    /**
     * Constructs a BinaryTreeNode with the specified element and child nodes.
     *
     * @param element The element to be stored in the node.
     * @param left    The left child of the node.
     * @param right   The right child of the node.
     */
    public BinaryTreeNode(T element, BinaryTreeNode<T> left, BinaryTreeNode<T> right) {
        this.element = element;
        this.left = left;
        this.right = right;
        this.height = 1;
        this.balance = balance;
        this.parent = parent;
    }

    /**
     * Returns the number of children of this node.
     *
     * @return The number of children of this node.
     */
    public int numChildren() {
        int children = 0;
        if (left != null)
            children = 1 + left.numChildren();
        if (right != null)
            children = children + 1 + right.numChildren();
        return children;
    }

    /**
     * LinkedBinaryTree class represents a linked implementation of a binary tree.
     *
     * @param <T> The type of element stored in the tree.
     */
    public static class LinkedBinaryTree<T> implements BinaryTreeADT<T> {

        /**
         * The number of elements in the tree.
         */
        protected int count;

        /**
         * The root node of the tree.
         */
        protected BinaryTreeNode<T> root;

        /**
         * Constructs an empty LinkedBinaryTree.
         */
        public LinkedBinaryTree() {
            count = 0;
            root = null;
        }

        /**
         * Constructs a LinkedBinaryTree with the specified root element.
         *
         * @param element The element to be stored at the root of the tree.
         */
        public LinkedBinaryTree(T element) {
            count = 1;
            root = new BinaryTreeNode<T>(element);
        }

        /**
         * Returns the root element of the tree.
         *
         * @return The root element of the tree.
         */
        @Override
        public T getRoot() {
            return root.element;
        }

        /**
         * Checks if the tree is empty.
         *
         * @return True if the tree is empty, false otherwise.
         */
        @Override
        public boolean isEmpty() {
            return count == 0;
        }

        /**
         * Returns the number of elements in the tree.
         *
         * @return The size of the tree.
         */
        @Override
        public int size() {
            return count;
        }

        /**
         * Checks if the tree contains the specified target element.
         *
         * @param targetElement The element to check for.
         * @return True if the element is found, false otherwise.
         */
        @Override
        public boolean contains(T targetElement) {
            try {
                find(targetElement);
                return true;
            } catch (ElementNotFoundException e) {
                System.out.println(e);
                return false;
            }
        }

        /**
         * Finds the specified element in the tree.
         *
         * @param targetElement The element to find.
         * @return The found element.
         * @throws ElementNotFoundException If the element is not found in the tree.
         */
        @Override
        public T find(T targetElement) throws ElementNotFoundException {
            BinaryTreeNode<T> current = findAgain(targetElement, root);

            if (current == null)
                throw new ElementNotFoundException("binary tree");

            return current.element;
        }

        private BinaryTreeNode<T> findAgain(T targetElement, BinaryTreeNode<T> next) {
            if (next == null)
                return null;

            if (next.element.equals(targetElement))
                return next;

            BinaryTreeNode<T> temp = findAgain(targetElement, next.left);

            if (temp == null)
                temp = findAgain(targetElement, next.right);

            return temp;
        }

        /**
         * Returns an iterator for in-order traversal of the tree.
         *
         * @return An iterator for in-order traversal.
         */
        @Override
        public Iterator<T> iteratorInOrder() {
            ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
            inorder(root, tempList);

            return tempList.iterator();
        }

        protected void inorder(BinaryTreeNode<T> node, ArrayUnorderedList<T> tempList) {
            if (node != null) {
                inorder(node.left, tempList);
                tempList.addToRear(node.element);
                inorder(node.right, tempList);
            }
        }

        /**
         * Returns an iterator for pre-order traversal of the tree.
         *
         * @return An iterator for pre-order traversal.
         */
        @Override
        public Iterator<T> iteratorPreOrder() {
            ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
            preOrder(root, tempList);

            return tempList.iterator();
        }

        protected void preOrder(BinaryTreeNode<T> node, ArrayUnorderedList<T> tempList) {
            if (node != null) {
                tempList.addToRear(node.element);
                preOrder(node.left, tempList);
                preOrder(node.right, tempList);
            }
        }

        /**
         * Returns an iterator for post-order traversal of the tree.
         *
         * @return An iterator for post-order traversal.
         */
        @Override
        public Iterator<T> iteratorPostOrder() {
            ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
            postOrder(root, tempList);

            return tempList.iterator();
        }

        protected void postOrder(BinaryTreeNode<T> node, ArrayUnorderedList<T> tempList) {
            if (node != null) {
                postOrder(node.left, tempList);
                postOrder(node.right, tempList);
                tempList.addToRear(node.element);
            }
        }

        /**
         * Returns an iterator for level-order traversal of the tree.
         *
         * @return An iterator for level-order traversal.
         */
        @Override
        public Iterator<T> iteratorLevelOrder() {
            ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
            try {
                levelOrder(root, tempList);
            } catch (EmptyListException e) {
                return null;
            }

            return tempList.iterator();
        }

        protected void levelOrder(BinaryTreeNode<T> node, ArrayUnorderedList<T> tempList) throws EmptyListException {

            LinkedQueue<BinaryTreeNode<T>> nodes = new LinkedQueue<BinaryTreeNode<T>>();

            if (node != null) {
                nodes.enqueue(node);
            }
            while (!nodes.isEmpty()) {
                BinaryTreeNode<T> tree = nodes.dequeue();
                tempList.addToRear(tree.element);
                if (tree.left != null) {
                    nodes.enqueue(tree.left);
                }
                if (tree.right != null) {
                    nodes.enqueue(tree.right);
                }
            }
        }
    }
}
