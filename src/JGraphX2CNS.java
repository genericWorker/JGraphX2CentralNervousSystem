import com.mxgraph.layout.hierarchical.mxHierarchicalLayout;
import com.mxgraph.swing.mxGraphComponent;
import com.mxgraph.util.mxPoint;
import com.mxgraph.view.mxGraph;

import javax.swing.*;
import java.util.Arrays;

public class JGraphX2CNS extends JFrame {
    private static final long serialVersionUID = -2707712944901661771L;

    // Use the root field properly to avoid creating the tree multiple times
    SimpleTreeNode<CNSNode> root = createSimpleTreeNode();

    public void fillGraphFromModel(mxGraph graph) {
        Object parent = graph.getDefaultParent();
        graph.getModel().beginUpdate();
        try {
            // Use root.getData() and a specific style for the top-level node
            Object vRoot = graph.insertVertex(parent, null, root.getData(), 80, 0, 140, 70, getCustomStyleRed());

            // Pass the root to start the recursion
            CreateGraphPoints(graph, parent, vRoot, root);

            mxHierarchicalLayout layout = new mxHierarchicalLayout(graph);
            layout.setUseBoundingBox(false);
            layout.execute(parent);
        } finally {
            graph.getModel().endUpdate();
        }
    }

    private String getCustomStyleRed() {
        return "rounded=true;fontColor=red;fillColor=yellow;strokeColor=orange;strokeWidth=2;";
    }

    public void CreateGraphPoints(mxGraph graph, Object parent, Object vRoot, SimpleTreeNode<CNSNode> parentNode) {
        for (SimpleTreeNode<CNSNode> child : parentNode.getChildren()) {
            // FIX 1: Corrected type to String and passing the whole CNSNode object
            String nodeStyle = getStyleForType(child.getData());

            // FIX 2: Width adjusted to 160 to accommodate longer text
            Object meRoot = graph.insertVertex(parent, null, child.getData(), 100, 0, 160, 60, nodeStyle);

            graph.insertEdge(parent, null, "", vRoot, meRoot);

            if (child.childCount() > 0) {
                CreateGraphPoints(graph, parent, meRoot, child);
            }
        }
    }

    private String getStyleForType(CNSNode node) {
        String sub = node.getSubSystem();
        String color = switch (sub == null ? "" : sub) {
            case "Basal Ganglia" -> "#90EE90";
            case "Limbic System" -> "#FA8072";
            case "Cerebral Cortex" -> "#EE82EE";
            case "Primary Vesicles" -> "#ADD8E6";
            case "Secondary Vesicles" -> "#B0FBAD";
            case "Tertiary Vesicles" -> "#FFD700";
            default -> "#CCFD7F";
        };
        return "rounded=true;fontColor=black;strokeColor=#333333;strokeWidth=1;fontSize=12;fillColor=" + color + ";";
    }

    public SimpleTreeNode<CNSNode> createSimpleTreeNode() {
        SimpleTreeNode<CNSNode> rootNode = new SimpleTreeNode<>(new CNSNode("Central Nervous System", null));

        SimpleTreeNode<CNSNode> brain = new SimpleTreeNode<>(new CNSNode("Brain", null));
        SimpleTreeNode<CNSNode> spinalCord = new SimpleTreeNode<>(new CNSNode("Spinal Cord", null));
        rootNode.addChildren(Arrays.asList(brain, spinalCord));

        // Primary
        SimpleTreeNode<CNSNode> forebrain = new SimpleTreeNode<>(new CNSNode("Forebrain", "Primary Vesicles"));
        SimpleTreeNode<CNSNode> midbrain = new SimpleTreeNode<>(new CNSNode("Midbrain", "Primary Vesicles"));
        SimpleTreeNode<CNSNode> hindbrain = new SimpleTreeNode<>(new CNSNode("Hindbrain", "Primary Vesicles"));
        brain.addChildren(Arrays.asList(forebrain, midbrain, hindbrain));

        // Secondary
        SimpleTreeNode<CNSNode> telencephalon = new SimpleTreeNode<>(new CNSNode("Telencephalon", "Secondary Vesicles"));
        SimpleTreeNode<CNSNode> diencephalon = new SimpleTreeNode<>(new CNSNode("Diencephalon", "Secondary Vesicles"));
        SimpleTreeNode<CNSNode> mesencephalon = new SimpleTreeNode<>(new CNSNode("Mesencephalon", "Secondary Vesicles"));
        SimpleTreeNode<CNSNode> metencephalon = new SimpleTreeNode<>(new CNSNode("Metencephalon", "Secondary Vesicles"));
        SimpleTreeNode<CNSNode> myelencephalon = new SimpleTreeNode<>(new CNSNode("Myelencephalon", "Secondary Vesicles"));

        forebrain.addChildren(Arrays.asList(telencephalon, diencephalon));
        midbrain.addChild(mesencephalon);
        hindbrain.addChildren(Arrays.asList(metencephalon, myelencephalon));

        // Tertiary / Specific Structures
        SimpleTreeNode<CNSNode> cerebrum = new SimpleTreeNode<>(new CNSNode("Cerebrum", "Tertiary Vesicles"));
        telencephalon.addChild(cerebrum);

        SimpleTreeNode<CNSNode> thalamus = new SimpleTreeNode<>(new CNSNode("Thalamus", "Tertiary Vesicles"));
        SimpleTreeNode<CNSNode> hypothalamus = new SimpleTreeNode<>(new CNSNode("Hypothalamus", "Tertiary Vesicles"));
        diencephalon.addChildren(Arrays.asList(thalamus, hypothalamus));

        // Subsystems
        SimpleTreeNode<CNSNode> cerebralCortex = new SimpleTreeNode<>(new CNSNode("Cerebral Cortex", "Cerebral Cortex"));
        SimpleTreeNode<CNSNode> limbicSystem = new SimpleTreeNode<>(new CNSNode("Limbic System", "Limbic System"));
        SimpleTreeNode<CNSNode> basalGanglia = new SimpleTreeNode<>(new CNSNode("Basal Ganglia", null));
        cerebrum.addChildren(Arrays.asList(cerebralCortex, limbicSystem, basalGanglia));

        // Detailed Layers
        cerebralCortex.addChildren(Arrays.asList(
                new SimpleTreeNode<>(new CNSNode("Frontal Lobe", "Cerebral Cortex")),
                new SimpleTreeNode<>(new CNSNode("Temporal Lobe", "Cerebral Cortex")),
                new SimpleTreeNode<>(new CNSNode("Parietal Lobe", "Cerebral Cortex")),
                new SimpleTreeNode<>(new CNSNode("Occipital Lobe", "Cerebral Cortex"))
        ));

        limbicSystem.addChildren(Arrays.asList(
                new SimpleTreeNode<>(new CNSNode("Cingulate Cortex", "Limbic System")),
                new SimpleTreeNode<>(new CNSNode("Hippocampus", "Limbic System")),
                new SimpleTreeNode<>(new CNSNode("Amygdala", "Limbic System"))
        ));

        return rootNode;
    }


    public JGraphX2CNS() {
        super("Central Nervous System Developmental Hierarchy");
        mxGraph graph = new mxGraph();
        fillGraphFromModel(graph);
        mxGraphComponent graphComponent = new mxGraphComponent(graph);
        // Follwoing moves the Graph towards down and to the center from default left-top
        graph.getView().setTranslate(new mxPoint(40, 40));
        getContentPane().add(graphComponent);
    }

    public static void main(String[] args) {
        JGraphX2CNS frame = new JGraphX2CNS();
      // Print the text version to the console
        System.out.println("Central Nervous System Hierarchy:");
        System.out.println("=================================");
        frame.root.printTree("");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1400, 900);
        frame.setVisible(true);
    }
}