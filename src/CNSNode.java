public class CNSNode {
   String node;
   String subSystem;
   String function;

    public CNSNode(String node, String subSystem, String function) {
        this.node = node;
        this.function = function;
    }

    public CNSNode(String node, String subSystem) {
        this.node = node;
        this.subSystem = subSystem;
    }

    public String getSubSystem() {
        return subSystem;
    }

    @Override
    public String toString() {
        if (subSystem != null)
            return node + "\n(" + subSystem + ")";
        else
            return node;
    }
}
