package dwd_eist;


public class Tree {
    // Data stored in the node:
    private Entry entry;

    private Tree leftChild, rightChild;


    public Tree(int stationId) {
        this.entry = new Entry(stationId);
    }

    public Tree(Entry entry) {
        this.entry = entry;
    }

    public String toString() {
        return "(" + this.getEntry().getId() + "," + this.getEntry().getValues() + ")" + " " + (this.getLeftChild() != null ? this.getLeftChild().toString() : "") + " " + (this.getLeftChild() != null ? this.getRightChild().toString() : "");
    }

    public void putTemperature(int stationId, double temperature) {
        if (entry == null) {
            entry = new Entry(stationId);
            entry.addTemperature(temperature);
        }
        if (entry.getId() == stationId) {
            entry.addTemperature(temperature);
            return;
        }

        if (stationId < entry.getId()) {
            if (leftChild == null) {
                leftChild = new Tree(stationId);
            }

            leftChild.putTemperature(stationId, temperature);
        }
        else {
            if (rightChild == null) {
                rightChild = new Tree(stationId);
            }
            rightChild.putTemperature(stationId, temperature);
        }
    }

    public Tree getTreeNode(int stationId) {
        // TODO: part 2.2.
    	if (entry == null) {
            return null;
        }

        if (stationId < entry.getId()) {
            return leftChild.getTreeNode(stationId);
        } else if (stationId > entry.getId()) {
            return rightChild.getTreeNode(stationId);
        } else {
            return this;
        }
    }

    public Tree getParentNode(int stationId) {
        // TODO: part 2.3.
    	if (leftChild.getEntry().getId() == stationId || rightChild.getEntry().getId() == stationId) {
            return this;
        }

        if (stationId < entry.getId()) {
            if (leftChild == null) {
                return null;
            }
            return leftChild.getParentNode(stationId);
        }
        else {
            if (rightChild == null) {
                return null;
            }
            return rightChild.getParentNode(stationId);
        }
    }

    /**
     * Important methods for testing. Do NOT remove them, otherwise you WILL lose significant number of points.
     */
    public Entry getEntry() {
        return entry;
    }

    public Tree getLeftChild() {
        return leftChild;
    }

    public Tree getRightChild() {
        return rightChild;
    }

    public void setLeftChild(Tree leftChild) {
        this.leftChild = leftChild;
    }

    public void setRightChild(Tree rightChild) {
        this.rightChild = rightChild;
    }

    public int getId() {
        return entry.getId();
    }
}
