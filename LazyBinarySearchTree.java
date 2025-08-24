/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Class that allows the implementation of a lazy binary search tree
 * 
 * @author cooper brice ctb220006
 */
public class LazyBinarySearchTree {
    
    //a reference to the overall root node in the tree
    private TreeNode root;
    
    private class TreeNode {

        int key;
        TreeNode leftChild, rightChild;
        boolean deleted;

        public TreeNode(int val) {
            key = val;
            leftChild = rightChild = null;
        }
    } 
    
    /**
     * Class constructor.
     * Creates a lazy binary search tree, and sets the root to null.
     */
    public LazyBinarySearchTree()
    {
        root = null;
    }

    /**
     * Inserts a new element as a leaf node.
     * If key is a duplicate of a non-deleted element, does nothing
     * If key is duplicate of deleted element, un-delete element.
     * If key is not a duplicate of an element, physically insert a new element.
     * 
     * @param key of element to be inserted
     * @return true if element is logically inserted
     *         false if otherwise.
     */
    public boolean insert(int key)
    {
        if(key < 1 || key > 99)
        {
            throw new IllegalArgumentException("Key is out of bound [1, 99]");
        }
        else if(root == null)
        {
            root = new TreeNode(key);
            return true;
        }
        else
            return insert(key, root);
    }
    
    //helper function for insert
    private boolean insert(int key, TreeNode node)
    {
        if(node.key > key) 
        {
            if(node.leftChild == null)
            {
                node.leftChild = new TreeNode(key);
                return true;
            }
            else
                return insert(key, node.leftChild);
        }
        else if(node.key < key)
        {
            if(node.rightChild == null)
            {
                node.rightChild = new TreeNode(key);
                return true;
            }
            else
                return insert(key, node.rightChild);
        }
        else if(node.deleted)
        {
            node.deleted = false;
            return true;
        }
        return false;//Does nothing if key is equal to a non-deleted element already in tree.
    }
    
    /**
     * Marks an element as deleted from the tree.
     * Does nothing if the element is already deleted or not in tree.
     * 
     * @param key of element to be deleted
     * @return true if an element has been logically deleted
     *         false if otherwise
     */
    public boolean delete(int key)
    {
        if(key < 1 || key > 99)
        {
            throw new IllegalArgumentException("Key is out of bound [1, 99]");
        }
        if(root.key == key)
        {
            root.deleted = true;
            return true;
        }
        return delete(key, root);
    }

    private boolean delete(int key, TreeNode node)
    {
        if(node.key > key)
        {
            if(node.leftChild != null)
            {
                return delete(key, node.leftChild);
            }
            else
                return false;
        }
        else if(node.key < key)
        {
            if(node.rightChild != null)
            {
                return delete(key, node.rightChild);
            }
            else
                return false;
        }
        
        //else node.key == n
        boolean temp = !node.deleted; //temp is true if node is to be deleted, but false if node is already deleted
        node.deleted = true;
        return temp;
    }
    
    /**
     * Finds the smallest (left-most) non-deleted element
     * Returns -1 no such element.
     * 
     * @return key of smallest node.
     */
    public int findMin()
    {
        if(root == null)
            return -1;
        return findMin(root);
    }
    
    private int findMin(TreeNode node)
    {
        int min = -1;
        if(node.leftChild != null)
            min = findMin(node.leftChild);
        if(min == -1)
        {
            if(!node.deleted)
                return node.key;
            
            //else (everything at current node and to the left is deleted)
            if(node.rightChild != null)
                min = findMin(node.rightChild); //need to find min to right of current node
        }        
        return min;
    }
    
    /**
     * Finds the largest (right-most) non-deleted element.
     * Returns -1 if no such element exists
     * 
     * @return key of largest element.
     */
    public int findMax()
    {
        if(root == null)
            return -1;
        return findMax(root);
    }
    
    private int findMax(TreeNode node)
    {
        int max = -1;
        if(node.rightChild != null)
            max = findMax(node.rightChild);
        if(max == -1)
        {
            if(!node.deleted)
                return node.key;
            
            //else (everything at current node and to the right is deleted)
            if(node.leftChild != null)
                max = findMin(node.leftChild); //nedd to find max on left of current node
        }        
        return max;
    }

    /**
     * Determines if the given key is in the tree and non-deleted.
     * 
     * @param key of element to find.
     * @return true if element is in tree and not deleted.
     *         false if otherwise.
     */
    public boolean contains(int key)
    {
        if(key < 1 || key > 99)
        {
            throw new IllegalArgumentException("Key is out of bound [1, 99]");
        }
        return contains(key, root);
    }
    
    private boolean contains(int key, TreeNode node)
    {
        if(node == null)
            return false;
        if(node.key < key)
            return contains(key, node.rightChild);
        if(node.key > key)
            return contains(key, node.leftChild);
        //else current node is key
        return !node.deleted; //return true if node is not deleted
    }

    /**
     * Prints pre-order traversal of tree.
     * Elements marked as deleted a preceded by an asterisk
     * 
     * @return String of tree in pre-order traversal.
     */
    public String toString()
    {
        if(root == null)
            return "";
        String tree = "";
        if(root.deleted)
            tree = tree += "*";
        tree = "" + root.key;
        tree = tree + toString(root.leftChild);
        return tree + toString(root.rightChild);
    }
    
    private String toString(TreeNode node)
    {
        if(node == null)
            return "";
        String tree = " ";
        if(node.deleted)
            tree = tree += "*";
        tree = tree + node.key;
        tree = tree + toString(node.leftChild);
        return tree + toString(node.rightChild);
    }

    /**
     * Finds the height of the tree. Includes deleted elements.
     * 
     * @return height of tree, including "deleted" elements.
     */
    public int height()
    {
        if(root == null)
            return 0;
        return height(root);
    }
    
    private int height(TreeNode node)
    {
        if(node == null)
            return -1;
        //returns the height of the taller subtree + 1
        return Math.max(height(node.leftChild), height(node.rightChild)) + 1;
    }

    /**
     * Finds count of elements in the tree. Includes deleted elements.
     * 
     * @return count of elements in the tree, including "deleted" elements
     */
    public int size()
    {
        return size(root);
    }
    
    private int size(TreeNode node)
    {
        if(node == null)
            return 0;
        //returns the height of the taller subtree + 1
        return size(node.leftChild) + size(node.rightChild) + 1;
    }
}
