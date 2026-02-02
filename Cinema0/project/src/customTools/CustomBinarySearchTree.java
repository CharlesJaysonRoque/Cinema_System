package customTools;

public class CustomBinarySearchTree {
    private class Node {
        int seatNo;
        boolean booked;
        Node left, right;
        Node(int seatNo) { this.seatNo = seatNo; }
    }

    private Node root;

    public CustomBinarySearchTree(int totalSeats) {
        for (int i = 1; i <= totalSeats; i++) {
            root = insert(root, i);
        }
    }

    private Node insert(Node node, int seatNo) {
        if (node == null) return new Node(seatNo);
        if (seatNo < node.seatNo) node.left = insert(node.left, seatNo);
        else if (seatNo > node.seatNo) node.right = insert(node.right, seatNo);
        return node;
    }

    public boolean bookSeat(int seatNo) {
        Node node = search(root, seatNo);
        if (node != null && !node.booked) {
            node.booked = true;
            return true;
        }
        return false;
    }

    public void releaseSeat(int seatNo) {
        Node node = search(root, seatNo);
        if (node != null) {
            node.booked = false;
        }
    }

    public boolean isAvailable(int seatNo) {
        Node node = search(root, seatNo);
        return node != null && !node.booked;
    }

    private Node search(Node node, int seatNo) {
        if (node == null) return null;
        if (seatNo == node.seatNo) return node;
        if (seatNo < node.seatNo) return search(node.left, seatNo);
        return search(node.right, seatNo);
    }
}
