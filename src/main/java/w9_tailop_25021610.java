class TreeNode
{
    int data;
    int parent;
    int firstChild;
    int nextSibling;

    public TreeNode(int data)
    {
        this.data = data;
        this.parent = -1;
        this.firstChild = -1;
        this.nextSibling = -1;
    }
}

public class w9_tailop_25021610 {
    private TreeNode[] nodes;
    private int size;
    private int capacity;

    public w9_tailop_25021610(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.nodes = new TreeNode[capacity];
    }

    public int addRoot(int data)
    {
        if (size == 0)
        {
            nodes[0] = new TreeNode(data);
            size ++;
            return 0;
        }
        return -1;
    }

    public int addChild(int parentIndex, int data) {
        if (size >= capacity || parentIndex < 0 || parentIndex >= size) {
            return -1;
        }

        int childIndex = size;
        nodes[childIndex] = new TreeNode(data);
        nodes[childIndex].parent = parentIndex; // Cập nhật node bố

        if (nodes[parentIndex].firstChild == -1) {
            nodes[parentIndex].firstChild = childIndex;
        } else {
            int current = nodes[parentIndex].firstChild;
            while (nodes[current].nextSibling != -1) {
                current = nodes[current].nextSibling;
            }
            nodes[current].nextSibling = childIndex;
        }

        size++;
        return childIndex;
    }

    public int findParent(int nodeIndex) {
        if (nodeIndex >= 0 && nodeIndex < size) {
            return nodes[nodeIndex].parent;
        }
        return -1;
    }

    // Phép toán 2: Tìm con trưởng
    public int findFirstChild(int nodeIndex) {
        if (nodeIndex >= 0 && nodeIndex < size) {
            return nodes[nodeIndex].firstChild;
        }
        return -1;
    }

    public int findNextSibling(int nodeIndex) {
        if (nodeIndex >= 0 && nodeIndex < size) {
            return nodes[nodeIndex].nextSibling;
        }
        return -1;
    }

    public void printNodeInfo(int index) {
        if (index == -1 || index >= size) {
            System.out.println("Node không tồn tại!");
            return;
        }
        TreeNode n = nodes[index];
        System.out.printf("Node[%d] - Data: %d | Bố: %d | Con trưởng: %d | Em kề: %d%n",
                index, n.data, n.parent, n.firstChild, n.nextSibling);
    }
}
