package customTools;

public class SeatManager {
    private static CustomHashmap<IsSeatAvailable, CustomBinarySearchTree> seatTrees = new CustomHashmap<>();

    private static CustomBinarySearchTree getTree(IsSeatAvailable key) {
        CustomBinarySearchTree tree = seatTrees.get(key);
        if (tree == null) {
            tree = new CustomBinarySearchTree(5);
            seatTrees.put(key, tree);
        }
        return tree;
    }

    public static boolean isAvailable(IsSeatAvailable key, int seatNo) {
        return getTree(key).isAvailable(seatNo);
    }

    public static boolean bookSeat(IsSeatAvailable key, int seatNo) {
        return getTree(key).bookSeat(seatNo);
    }

    public static void releaseSeat(IsSeatAvailable key, int seatNo) {
        getTree(key).releaseSeat(seatNo);
    }
}
