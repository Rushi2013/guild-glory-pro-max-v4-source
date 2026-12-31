package androidx.compose.ui.graphics;
/* compiled from: IntervalTree.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\n\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002)*B\u0005¢\u0006\u0002\u0010\u0003J%\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001a\u00020\u000bJ\u0011\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0086\u0002J\u0017\u0010\u0012\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u0016H\u0086\u0002J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rJ\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u0016J:\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00180\u001a2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00180\u001aJ6\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00180\u001a2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u00162\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00180\u001aJ:\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0018\u0010\u001d\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0018\u0012\u0004\u0012\u00020\u000b0\u001eH\u0080\b¢\u0006\u0002\b\u001fJ6\u0010\u001c\u001a\u00020\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u00162\u0018\u0010\u001d\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0018\u0012\u0004\u0012\u00020\u000b0\u001eH\u0080\b¢\u0006\u0002\b\u001fJ\u0015\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00180!H\u0086\u0002J\u0017\u0010\"\u001a\u00020\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0086\u0002J\u001a\u0010#\u001a\u00020\u000b2\u0010\u0010$\u001a\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002J\u001a\u0010%\u001a\u00020\u000b2\u0010\u0010&\u001a\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002J\u001a\u0010'\u001a\u00020\u000b2\u0010\u0010&\u001a\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002J\u001a\u0010(\u001a\u00020\u000b2\u0010\u0010&\u001a\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002R\u0018\u0010\u0004\u001a\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R2\u0010\u0006\u001a&\u0012\u000e\u0012\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u00000\u0007j\u0012\u0012\u000e\u0012\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0000`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\t\u001a\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0000X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Landroidx/compose/ui/graphics/IntervalTree;", "T", "", "()V", "root", "Landroidx/compose/ui/graphics/IntervalTree$Node;", "stack", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "terminator", "addInterval", "", "start", "", "end", "data", "(FFLjava/lang/Object;)V", "clear", "contains", "", "value", "interval", "Lkotlin/ranges/ClosedFloatingPointRange;", "findFirstOverlap", "Landroidx/compose/ui/graphics/Interval;", "findOverlaps", "", "results", "forEach", "block", "Lkotlin/Function1;", "forEach$ui_graphics_release", "iterator", "", "plusAssign", "rebalance", "target", "rotateLeft", "node", "rotateRight", "updateNodeData", "Node", "TreeColor", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IntervalTree<T> {
    private androidx.compose.ui.graphics.IntervalTree<T>.Node root;
    private final java.util.ArrayList<androidx.compose.ui.graphics.IntervalTree<T>.Node> stack;
    private final androidx.compose.ui.graphics.IntervalTree<T>.Node terminator;

    /* compiled from: IntervalTree.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0080\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010!\u001a\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\u000eJ\u0010\u0010\"\u001a\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\u000eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\r\u001a\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R$\u0010\u001b\u001a\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0010\"\u0004\b\u001d\u0010\u0012R$\u0010\u001e\u001a\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012¨\u0006#"}, d2 = {"Landroidx/compose/ui/graphics/IntervalTree$Node;", "Landroidx/compose/ui/graphics/Interval;", "start", "", "end", "data", "color", "Landroidx/compose/ui/graphics/IntervalTree$TreeColor;", "(Landroidx/compose/ui/graphics/IntervalTree;FFLjava/lang/Object;Landroidx/compose/ui/graphics/IntervalTree$TreeColor;)V", "getColor", "()Landroidx/compose/ui/graphics/IntervalTree$TreeColor;", "setColor", "(Landroidx/compose/ui/graphics/IntervalTree$TreeColor;)V", "left", "Landroidx/compose/ui/graphics/IntervalTree;", "getLeft", "()Landroidx/compose/ui/graphics/IntervalTree$Node;", "setLeft", "(Landroidx/compose/ui/graphics/IntervalTree$Node;)V", "max", "getMax", "()F", "setMax", "(F)V", "min", "getMin", "setMin", "parent", "getParent", "setParent", "right", "getRight", "setRight", "lowestNode", "next", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public final class Node extends androidx.compose.ui.graphics.Interval<T> {
        private androidx.compose.ui.graphics.IntervalTree.TreeColor color;
        private androidx.compose.ui.graphics.IntervalTree<T>.Node left;
        private float max;
        private float min;
        private androidx.compose.ui.graphics.IntervalTree<T>.Node parent;
        private androidx.compose.ui.graphics.IntervalTree<T>.Node right;
        final /* synthetic */ androidx.compose.ui.graphics.IntervalTree<T> this$0;

        public Node(androidx.compose.ui.graphics.IntervalTree r1, float r2, float r3, T r4, androidx.compose.ui.graphics.IntervalTree.TreeColor r5) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2, r3, r4)
                r0.color = r5
                r0.min = r2
                r0.max = r3
                androidx.compose.ui.graphics.IntervalTree$Node r2 = androidx.compose.ui.graphics.IntervalTree.access$getTerminator$p(r1)
                r0.left = r2
                androidx.compose.ui.graphics.IntervalTree$Node r2 = androidx.compose.ui.graphics.IntervalTree.access$getTerminator$p(r1)
                r0.right = r2
                androidx.compose.ui.graphics.IntervalTree$Node r1 = androidx.compose.ui.graphics.IntervalTree.access$getTerminator$p(r1)
                r0.parent = r1
                return
        }

        public final androidx.compose.ui.graphics.IntervalTree.TreeColor getColor() {
                r1 = this;
                androidx.compose.ui.graphics.IntervalTree$TreeColor r0 = r1.color
                return r0
        }

        public final androidx.compose.ui.graphics.IntervalTree<T>.Node getLeft() {
                r1 = this;
                androidx.compose.ui.graphics.IntervalTree<T>$Node r0 = r1.left
                return r0
        }

        public final float getMax() {
                r1 = this;
                float r0 = r1.max
                return r0
        }

        public final float getMin() {
                r1 = this;
                float r0 = r1.min
                return r0
        }

        public final androidx.compose.ui.graphics.IntervalTree<T>.Node getParent() {
                r1 = this;
                androidx.compose.ui.graphics.IntervalTree<T>$Node r0 = r1.parent
                return r0
        }

        public final androidx.compose.ui.graphics.IntervalTree<T>.Node getRight() {
                r1 = this;
                androidx.compose.ui.graphics.IntervalTree<T>$Node r0 = r1.right
                return r0
        }

        public final androidx.compose.ui.graphics.IntervalTree<T>.Node lowestNode() {
                r3 = this;
                r0 = r3
            L1:
                androidx.compose.ui.graphics.IntervalTree<T>$Node r1 = r0.left
                androidx.compose.ui.graphics.IntervalTree<T> r2 = r3.this$0
                androidx.compose.ui.graphics.IntervalTree$Node r2 = androidx.compose.ui.graphics.IntervalTree.access$getTerminator$p(r2)
                if (r1 == r2) goto Le
                androidx.compose.ui.graphics.IntervalTree<T>$Node r0 = r0.left
                goto L1
            Le:
                return r0
        }

        public final androidx.compose.ui.graphics.IntervalTree<T>.Node next() {
                r4 = this;
                androidx.compose.ui.graphics.IntervalTree<T>$Node r0 = r4.right
                androidx.compose.ui.graphics.IntervalTree<T> r1 = r4.this$0
                androidx.compose.ui.graphics.IntervalTree$Node r1 = androidx.compose.ui.graphics.IntervalTree.access$getTerminator$p(r1)
                if (r0 == r1) goto L11
                androidx.compose.ui.graphics.IntervalTree<T>$Node r0 = r4.right
                androidx.compose.ui.graphics.IntervalTree$Node r0 = r0.lowestNode()
                return r0
            L11:
                androidx.compose.ui.graphics.IntervalTree<T>$Node r0 = r4.parent
                r1 = r4
            L14:
                androidx.compose.ui.graphics.IntervalTree<T> r2 = r4.this$0
                androidx.compose.ui.graphics.IntervalTree$Node r2 = androidx.compose.ui.graphics.IntervalTree.access$getTerminator$p(r2)
                if (r0 == r2) goto L26
                androidx.compose.ui.graphics.IntervalTree<T>$Node r2 = r0.right
                if (r1 != r2) goto L26
                androidx.compose.ui.graphics.IntervalTree<T>$Node r1 = r0.parent
                r3 = r1
                r1 = r0
                r0 = r3
                goto L14
            L26:
                return r0
        }

        public final void setColor(androidx.compose.ui.graphics.IntervalTree.TreeColor r1) {
                r0 = this;
                r0.color = r1
                return
        }

        public final void setLeft(androidx.compose.ui.graphics.IntervalTree<T>.Node r1) {
                r0 = this;
                r0.left = r1
                return
        }

        public final void setMax(float r1) {
                r0 = this;
                r0.max = r1
                return
        }

        public final void setMin(float r1) {
                r0 = this;
                r0.min = r1
                return
        }

        public final void setParent(androidx.compose.ui.graphics.IntervalTree<T>.Node r1) {
                r0 = this;
                r0.parent = r1
                return
        }

        public final void setRight(androidx.compose.ui.graphics.IntervalTree<T>.Node r1) {
                r0 = this;
                r0.right = r1
                return
        }
    }

    /* compiled from: IntervalTree.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/graphics/IntervalTree$TreeColor;", "", "(Ljava/lang/String;I)V", "Red", "Black", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public enum TreeColor extends java.lang.Enum<androidx.compose.ui.graphics.IntervalTree.TreeColor> {
        private static final /* synthetic */ androidx.compose.ui.graphics.IntervalTree.TreeColor[] $VALUES = null;
        public static final androidx.compose.ui.graphics.IntervalTree.TreeColor Black = null;
        public static final androidx.compose.ui.graphics.IntervalTree.TreeColor Red = null;

        private static final /* synthetic */ androidx.compose.ui.graphics.IntervalTree.TreeColor[] $values() {
                androidx.compose.ui.graphics.IntervalTree$TreeColor r0 = androidx.compose.ui.graphics.IntervalTree.TreeColor.Red
                androidx.compose.ui.graphics.IntervalTree$TreeColor r1 = androidx.compose.ui.graphics.IntervalTree.TreeColor.Black
                androidx.compose.ui.graphics.IntervalTree$TreeColor[] r0 = new androidx.compose.ui.graphics.IntervalTree.TreeColor[]{r0, r1}
                return r0
        }

        static {
                androidx.compose.ui.graphics.IntervalTree$TreeColor r0 = new androidx.compose.ui.graphics.IntervalTree$TreeColor
                java.lang.String r1 = "Red"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.compose.ui.graphics.IntervalTree.TreeColor.Red = r0
                androidx.compose.ui.graphics.IntervalTree$TreeColor r0 = new androidx.compose.ui.graphics.IntervalTree$TreeColor
                java.lang.String r1 = "Black"
                r2 = 1
                r0.<init>(r1, r2)
                androidx.compose.ui.graphics.IntervalTree.TreeColor.Black = r0
                androidx.compose.ui.graphics.IntervalTree$TreeColor[] r0 = $values()
                androidx.compose.ui.graphics.IntervalTree.TreeColor.$VALUES = r0
                return
        }

        TreeColor(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static androidx.compose.ui.graphics.IntervalTree.TreeColor valueOf(java.lang.String r1) {
                java.lang.Class<androidx.compose.ui.graphics.IntervalTree$TreeColor> r0 = androidx.compose.ui.graphics.IntervalTree.TreeColor.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.compose.ui.graphics.IntervalTree$TreeColor r1 = (androidx.compose.ui.graphics.IntervalTree.TreeColor) r1
                return r1
        }

        public static androidx.compose.ui.graphics.IntervalTree.TreeColor[] values() {
                androidx.compose.ui.graphics.IntervalTree$TreeColor[] r0 = androidx.compose.ui.graphics.IntervalTree.TreeColor.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.compose.ui.graphics.IntervalTree$TreeColor[] r0 = (androidx.compose.ui.graphics.IntervalTree.TreeColor[]) r0
                return r0
        }
    }

    public IntervalTree() {
            r7 = this;
            r7.<init>()
            androidx.compose.ui.graphics.IntervalTree$Node r6 = new androidx.compose.ui.graphics.IntervalTree$Node
            r4 = 0
            androidx.compose.ui.graphics.IntervalTree$TreeColor r5 = androidx.compose.ui.graphics.IntervalTree.TreeColor.Black
            r2 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r3 = 1
            r0 = r6
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r7.terminator = r6
            r7.root = r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r7.stack = r0
            return
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.IntervalTree.Node access$getRoot$p(androidx.compose.ui.graphics.IntervalTree r0) {
            androidx.compose.ui.graphics.IntervalTree<T>$Node r0 = r0.root
            return r0
    }

    public static final /* synthetic */ java.util.ArrayList access$getStack$p(androidx.compose.ui.graphics.IntervalTree r0) {
            java.util.ArrayList<androidx.compose.ui.graphics.IntervalTree<T>$Node> r0 = r0.stack
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.IntervalTree.Node access$getTerminator$p(androidx.compose.ui.graphics.IntervalTree r0) {
            androidx.compose.ui.graphics.IntervalTree<T>$Node r0 = r0.terminator
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.graphics.Interval findFirstOverlap$default(androidx.compose.ui.graphics.IntervalTree r0, float r1, float r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = r1
        L5:
            androidx.compose.ui.graphics.Interval r0 = r0.findFirstOverlap(r1, r2)
            return r0
    }

    public static /* synthetic */ java.util.List findOverlaps$default(androidx.compose.ui.graphics.IntervalTree r0, float r1, float r2, java.util.List r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto L5
            r2 = r1
        L5:
            r4 = r4 & 4
            if (r4 == 0) goto L10
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.List r3 = (java.util.List) r3
        L10:
            java.util.List r0 = r0.findOverlaps(r1, r2, r3)
            return r0
    }

    public static /* synthetic */ java.util.List findOverlaps$default(androidx.compose.ui.graphics.IntervalTree r0, kotlin.ranges.ClosedFloatingPointRange r1, java.util.List r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto Lb
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r2 = (java.util.List) r2
        Lb:
            java.util.List r0 = r0.findOverlaps(r1, r2)
            return r0
    }

    public static /* synthetic */ void forEach$ui_graphics_release$default(androidx.compose.ui.graphics.IntervalTree r2, float r3, float r4, kotlin.jvm.functions.Function1 r5, int r6, java.lang.Object r7) {
            r6 = r6 & 2
            if (r6 == 0) goto L5
            r4 = r3
        L5:
            androidx.compose.ui.graphics.IntervalTree$Node r6 = access$getRoot$p(r2)
            androidx.compose.ui.graphics.IntervalTree$Node r7 = access$getTerminator$p(r2)
            if (r6 == r7) goto L70
            java.util.ArrayList r6 = access$getStack$p(r2)
            androidx.compose.ui.graphics.IntervalTree$Node r7 = access$getRoot$p(r2)
            r6.add(r7)
        L1a:
            int r7 = r6.size()
            if (r7 <= 0) goto L6d
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r7 = kotlin.collections.CollectionsKt.removeLast(r7)
            androidx.compose.ui.graphics.IntervalTree$Node r7 = (androidx.compose.ui.graphics.IntervalTree.Node) r7
            boolean r0 = r7.overlaps(r3, r4)
            if (r0 == 0) goto L32
            r5.invoke(r7)
        L32:
            androidx.compose.ui.graphics.IntervalTree$Node r0 = r7.getLeft()
            androidx.compose.ui.graphics.IntervalTree$Node r1 = access$getTerminator$p(r2)
            if (r0 == r1) goto L4f
            androidx.compose.ui.graphics.IntervalTree$Node r0 = r7.getLeft()
            float r0 = r0.getMax()
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 < 0) goto L4f
            androidx.compose.ui.graphics.IntervalTree$Node r0 = r7.getLeft()
            r6.add(r0)
        L4f:
            androidx.compose.ui.graphics.IntervalTree$Node r0 = r7.getRight()
            androidx.compose.ui.graphics.IntervalTree$Node r1 = access$getTerminator$p(r2)
            if (r0 == r1) goto L1a
            androidx.compose.ui.graphics.IntervalTree$Node r0 = r7.getRight()
            float r0 = r0.getMin()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 > 0) goto L1a
            androidx.compose.ui.graphics.IntervalTree$Node r7 = r7.getRight()
            r6.add(r7)
            goto L1a
        L6d:
            r6.clear()
        L70:
            return
    }

    private final void rebalance(androidx.compose.ui.graphics.IntervalTree<T>.Node r5) {
            r4 = this;
        L0:
            androidx.compose.ui.graphics.IntervalTree<T>$Node r0 = r4.root
            if (r5 == r0) goto Lab
            androidx.compose.ui.graphics.IntervalTree$Node r0 = r5.getParent()
            androidx.compose.ui.graphics.IntervalTree$TreeColor r0 = r0.getColor()
            androidx.compose.ui.graphics.IntervalTree$TreeColor r1 = androidx.compose.ui.graphics.IntervalTree.TreeColor.Red
            if (r0 != r1) goto Lab
            androidx.compose.ui.graphics.IntervalTree$Node r0 = r5.getParent()
            androidx.compose.ui.graphics.IntervalTree$Node r0 = r0.getParent()
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r5.getParent()
            androidx.compose.ui.graphics.IntervalTree$Node r2 = r0.getLeft()
            if (r1 != r2) goto L65
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r0.getRight()
            androidx.compose.ui.graphics.IntervalTree$TreeColor r2 = r1.getColor()
            androidx.compose.ui.graphics.IntervalTree$TreeColor r3 = androidx.compose.ui.graphics.IntervalTree.TreeColor.Red
            if (r2 != r3) goto L42
            androidx.compose.ui.graphics.IntervalTree$TreeColor r2 = androidx.compose.ui.graphics.IntervalTree.TreeColor.Black
            r1.setColor(r2)
            androidx.compose.ui.graphics.IntervalTree$Node r5 = r5.getParent()
            androidx.compose.ui.graphics.IntervalTree$TreeColor r1 = androidx.compose.ui.graphics.IntervalTree.TreeColor.Black
            r5.setColor(r1)
            androidx.compose.ui.graphics.IntervalTree$TreeColor r5 = androidx.compose.ui.graphics.IntervalTree.TreeColor.Red
            r0.setColor(r5)
            goto L84
        L42:
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r5.getParent()
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r1.getRight()
            if (r5 != r1) goto L53
            androidx.compose.ui.graphics.IntervalTree$Node r5 = r5.getParent()
            r4.rotateLeft(r5)
        L53:
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r5.getParent()
            androidx.compose.ui.graphics.IntervalTree$TreeColor r2 = androidx.compose.ui.graphics.IntervalTree.TreeColor.Black
            r1.setColor(r2)
            androidx.compose.ui.graphics.IntervalTree$TreeColor r1 = androidx.compose.ui.graphics.IntervalTree.TreeColor.Red
            r0.setColor(r1)
            r4.rotateRight(r0)
            goto L0
        L65:
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r0.getLeft()
            androidx.compose.ui.graphics.IntervalTree$TreeColor r2 = r1.getColor()
            androidx.compose.ui.graphics.IntervalTree$TreeColor r3 = androidx.compose.ui.graphics.IntervalTree.TreeColor.Red
            if (r2 != r3) goto L87
            androidx.compose.ui.graphics.IntervalTree$TreeColor r2 = androidx.compose.ui.graphics.IntervalTree.TreeColor.Black
            r1.setColor(r2)
            androidx.compose.ui.graphics.IntervalTree$Node r5 = r5.getParent()
            androidx.compose.ui.graphics.IntervalTree$TreeColor r1 = androidx.compose.ui.graphics.IntervalTree.TreeColor.Black
            r5.setColor(r1)
            androidx.compose.ui.graphics.IntervalTree$TreeColor r5 = androidx.compose.ui.graphics.IntervalTree.TreeColor.Red
            r0.setColor(r5)
        L84:
            r5 = r0
            goto L0
        L87:
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r5.getParent()
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r1.getLeft()
            if (r5 != r1) goto L98
            androidx.compose.ui.graphics.IntervalTree$Node r5 = r5.getParent()
            r4.rotateRight(r5)
        L98:
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r5.getParent()
            androidx.compose.ui.graphics.IntervalTree$TreeColor r2 = androidx.compose.ui.graphics.IntervalTree.TreeColor.Black
            r1.setColor(r2)
            androidx.compose.ui.graphics.IntervalTree$TreeColor r1 = androidx.compose.ui.graphics.IntervalTree.TreeColor.Red
            r0.setColor(r1)
            r4.rotateLeft(r0)
            goto L0
        Lab:
            androidx.compose.ui.graphics.IntervalTree<T>$Node r5 = r4.root
            androidx.compose.ui.graphics.IntervalTree$TreeColor r0 = androidx.compose.ui.graphics.IntervalTree.TreeColor.Black
            r5.setColor(r0)
            return
    }

    private final void rotateLeft(androidx.compose.ui.graphics.IntervalTree<T>.Node r4) {
            r3 = this;
            androidx.compose.ui.graphics.IntervalTree$Node r0 = r4.getRight()
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r0.getLeft()
            r4.setRight(r1)
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r0.getLeft()
            androidx.compose.ui.graphics.IntervalTree<T>$Node r2 = r3.terminator
            if (r1 == r2) goto L1a
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r0.getLeft()
            r1.setParent(r4)
        L1a:
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r4.getParent()
            r0.setParent(r1)
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r4.getParent()
            androidx.compose.ui.graphics.IntervalTree<T>$Node r2 = r3.terminator
            if (r1 != r2) goto L2c
            r3.root = r0
            goto L45
        L2c:
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r4.getParent()
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r1.getLeft()
            if (r1 != r4) goto L3e
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r4.getParent()
            r1.setLeft(r0)
            goto L45
        L3e:
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r4.getParent()
            r1.setRight(r0)
        L45:
            r0.setLeft(r4)
            r4.setParent(r0)
            r3.updateNodeData(r4)
            return
    }

    private final void rotateRight(androidx.compose.ui.graphics.IntervalTree<T>.Node r4) {
            r3 = this;
            androidx.compose.ui.graphics.IntervalTree$Node r0 = r4.getLeft()
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r0.getRight()
            r4.setLeft(r1)
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r0.getRight()
            androidx.compose.ui.graphics.IntervalTree<T>$Node r2 = r3.terminator
            if (r1 == r2) goto L1a
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r0.getRight()
            r1.setParent(r4)
        L1a:
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r4.getParent()
            r0.setParent(r1)
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r4.getParent()
            androidx.compose.ui.graphics.IntervalTree<T>$Node r2 = r3.terminator
            if (r1 != r2) goto L2c
            r3.root = r0
            goto L45
        L2c:
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r4.getParent()
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r1.getRight()
            if (r1 != r4) goto L3e
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r4.getParent()
            r1.setRight(r0)
            goto L45
        L3e:
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r4.getParent()
            r1.setLeft(r0)
        L45:
            r0.setRight(r4)
            r4.setParent(r0)
            r3.updateNodeData(r4)
            return
    }

    private final void updateNodeData(androidx.compose.ui.graphics.IntervalTree<T>.Node r4) {
            r3 = this;
        L0:
            androidx.compose.ui.graphics.IntervalTree<T>$Node r0 = r3.terminator
            if (r4 == r0) goto L47
            float r0 = r4.getStart()
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r4.getLeft()
            float r1 = r1.getMin()
            androidx.compose.ui.graphics.IntervalTree$Node r2 = r4.getRight()
            float r2 = r2.getMin()
            float r1 = java.lang.Math.min(r1, r2)
            float r0 = java.lang.Math.min(r0, r1)
            r4.setMin(r0)
            float r0 = r4.getEnd()
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r4.getLeft()
            float r1 = r1.getMax()
            androidx.compose.ui.graphics.IntervalTree$Node r2 = r4.getRight()
            float r2 = r2.getMax()
            float r1 = java.lang.Math.max(r1, r2)
            float r0 = java.lang.Math.max(r0, r1)
            r4.setMax(r0)
            androidx.compose.ui.graphics.IntervalTree$Node r4 = r4.getParent()
            goto L0
        L47:
            return
    }

    public final void addInterval(float r9, float r10, T r11) {
            r8 = this;
            androidx.compose.ui.graphics.IntervalTree$Node r6 = new androidx.compose.ui.graphics.IntervalTree$Node
            androidx.compose.ui.graphics.IntervalTree$TreeColor r5 = androidx.compose.ui.graphics.IntervalTree.TreeColor.Red
            r0 = r6
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.ui.graphics.IntervalTree<T>$Node r9 = r8.root
            androidx.compose.ui.graphics.IntervalTree<T>$Node r10 = r8.terminator
        L10:
            androidx.compose.ui.graphics.IntervalTree<T>$Node r11 = r8.terminator
            if (r9 == r11) goto L2d
            float r10 = r6.getStart()
            float r11 = r9.getStart()
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 > 0) goto L25
            androidx.compose.ui.graphics.IntervalTree$Node r10 = r9.getLeft()
            goto L29
        L25:
            androidx.compose.ui.graphics.IntervalTree$Node r10 = r9.getRight()
        L29:
            r7 = r10
            r10 = r9
            r9 = r7
            goto L10
        L2d:
            r6.setParent(r10)
            androidx.compose.ui.graphics.IntervalTree<T>$Node r9 = r8.terminator
            if (r10 != r9) goto L37
            r8.root = r6
            goto L4a
        L37:
            float r9 = r6.getStart()
            float r11 = r10.getStart()
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 > 0) goto L47
            r10.setLeft(r6)
            goto L4a
        L47:
            r10.setRight(r6)
        L4a:
            r8.updateNodeData(r6)
            r8.rebalance(r6)
            return
    }

    public final void clear() {
            r1 = this;
            androidx.compose.ui.graphics.IntervalTree<T>$Node r0 = r1.terminator
            r1.root = r0
            return
    }

    public final boolean contains(float r2) {
            r1 = this;
            androidx.compose.ui.graphics.Interval r2 = r1.findFirstOverlap(r2, r2)
            androidx.compose.ui.graphics.Interval r0 = androidx.compose.ui.graphics.IntervalTreeKt.getEmptyInterval()
            if (r2 == r0) goto Lc
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            return r2
    }

    public final boolean contains(kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r2) {
            r1 = this;
            java.lang.Comparable r0 = r2.getStart()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            java.lang.Comparable r2 = r2.getEndInclusive()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            androidx.compose.ui.graphics.Interval r2 = r1.findFirstOverlap(r0, r2)
            androidx.compose.ui.graphics.Interval r0 = androidx.compose.ui.graphics.IntervalTreeKt.getEmptyInterval()
            if (r2 == r0) goto L20
            r2 = 1
            goto L21
        L20:
            r2 = 0
        L21:
            return r2
    }

    public final androidx.compose.ui.graphics.Interval<T> findFirstOverlap(float r5, float r6) {
            r4 = this;
            androidx.compose.ui.graphics.IntervalTree<T>$Node r0 = r4.root
            androidx.compose.ui.graphics.IntervalTree<T>$Node r1 = r4.terminator
            if (r0 == r1) goto L71
            androidx.compose.ui.graphics.IntervalTree$Node r0 = access$getRoot$p(r4)
            androidx.compose.ui.graphics.IntervalTree$Node r1 = access$getTerminator$p(r4)
            if (r0 == r1) goto L71
            java.util.ArrayList r0 = access$getStack$p(r4)
            androidx.compose.ui.graphics.IntervalTree$Node r1 = access$getRoot$p(r4)
            r0.add(r1)
        L1b:
            int r1 = r0.size()
            if (r1 <= 0) goto L6e
            r1 = r0
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r1 = kotlin.collections.CollectionsKt.removeLast(r1)
            androidx.compose.ui.graphics.IntervalTree$Node r1 = (androidx.compose.ui.graphics.IntervalTree.Node) r1
            boolean r2 = r1.overlaps(r5, r6)
            if (r2 == 0) goto L33
            androidx.compose.ui.graphics.Interval r1 = (androidx.compose.ui.graphics.Interval) r1
            return r1
        L33:
            androidx.compose.ui.graphics.IntervalTree$Node r2 = r1.getLeft()
            androidx.compose.ui.graphics.IntervalTree$Node r3 = access$getTerminator$p(r4)
            if (r2 == r3) goto L50
            androidx.compose.ui.graphics.IntervalTree$Node r2 = r1.getLeft()
            float r2 = r2.getMax()
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 < 0) goto L50
            androidx.compose.ui.graphics.IntervalTree$Node r2 = r1.getLeft()
            r0.add(r2)
        L50:
            androidx.compose.ui.graphics.IntervalTree$Node r2 = r1.getRight()
            androidx.compose.ui.graphics.IntervalTree$Node r3 = access$getTerminator$p(r4)
            if (r2 == r3) goto L1b
            androidx.compose.ui.graphics.IntervalTree$Node r2 = r1.getRight()
            float r2 = r2.getMin()
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 > 0) goto L1b
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r1.getRight()
            r0.add(r1)
            goto L1b
        L6e:
            r0.clear()
        L71:
            androidx.compose.ui.graphics.Interval r5 = androidx.compose.ui.graphics.IntervalTreeKt.getEmptyInterval()
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.ui.graphics.Interval<T of androidx.compose.ui.graphics.IntervalTree>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r6)
            return r5
    }

    public final androidx.compose.ui.graphics.Interval<T> findFirstOverlap(kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r2) {
            r1 = this;
            java.lang.Comparable r0 = r2.getStart()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            java.lang.Comparable r2 = r2.getEndInclusive()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            androidx.compose.ui.graphics.Interval r2 = r1.findFirstOverlap(r0, r2)
            return r2
    }

    public final java.util.List<androidx.compose.ui.graphics.Interval<T>> findOverlaps(float r5, float r6, java.util.List<androidx.compose.ui.graphics.Interval<T>> r7) {
            r4 = this;
            androidx.compose.ui.graphics.IntervalTree$Node r0 = access$getRoot$p(r4)
            androidx.compose.ui.graphics.IntervalTree$Node r1 = access$getTerminator$p(r4)
            if (r0 == r1) goto L6e
            java.util.ArrayList r0 = access$getStack$p(r4)
            androidx.compose.ui.graphics.IntervalTree$Node r1 = access$getRoot$p(r4)
            r0.add(r1)
        L15:
            int r1 = r0.size()
            if (r1 <= 0) goto L6b
            r1 = r0
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r1 = kotlin.collections.CollectionsKt.removeLast(r1)
            androidx.compose.ui.graphics.IntervalTree$Node r1 = (androidx.compose.ui.graphics.IntervalTree.Node) r1
            boolean r2 = r1.overlaps(r5, r6)
            if (r2 == 0) goto L30
            r2 = r1
            androidx.compose.ui.graphics.Interval r2 = (androidx.compose.ui.graphics.Interval) r2
            r7.add(r2)
        L30:
            androidx.compose.ui.graphics.IntervalTree$Node r2 = r1.getLeft()
            androidx.compose.ui.graphics.IntervalTree$Node r3 = access$getTerminator$p(r4)
            if (r2 == r3) goto L4d
            androidx.compose.ui.graphics.IntervalTree$Node r2 = r1.getLeft()
            float r2 = r2.getMax()
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 < 0) goto L4d
            androidx.compose.ui.graphics.IntervalTree$Node r2 = r1.getLeft()
            r0.add(r2)
        L4d:
            androidx.compose.ui.graphics.IntervalTree$Node r2 = r1.getRight()
            androidx.compose.ui.graphics.IntervalTree$Node r3 = access$getTerminator$p(r4)
            if (r2 == r3) goto L15
            androidx.compose.ui.graphics.IntervalTree$Node r2 = r1.getRight()
            float r2 = r2.getMin()
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 > 0) goto L15
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r1.getRight()
            r0.add(r1)
            goto L15
        L6b:
            r0.clear()
        L6e:
            return r7
    }

    public final java.util.List<androidx.compose.ui.graphics.Interval<T>> findOverlaps(kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r2, java.util.List<androidx.compose.ui.graphics.Interval<T>> r3) {
            r1 = this;
            java.lang.Comparable r0 = r2.getStart()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            java.lang.Comparable r2 = r2.getEndInclusive()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            java.util.List r2 = r1.findOverlaps(r0, r2, r3)
            return r2
    }

    public final void forEach$ui_graphics_release(float r5, float r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.Interval<T>, kotlin.Unit> r7) {
            r4 = this;
            androidx.compose.ui.graphics.IntervalTree$Node r0 = access$getRoot$p(r4)
            androidx.compose.ui.graphics.IntervalTree$Node r1 = access$getTerminator$p(r4)
            if (r0 == r1) goto L6b
            java.util.ArrayList r0 = access$getStack$p(r4)
            androidx.compose.ui.graphics.IntervalTree$Node r1 = access$getRoot$p(r4)
            r0.add(r1)
        L15:
            int r1 = r0.size()
            if (r1 <= 0) goto L68
            r1 = r0
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r1 = kotlin.collections.CollectionsKt.removeLast(r1)
            androidx.compose.ui.graphics.IntervalTree$Node r1 = (androidx.compose.ui.graphics.IntervalTree.Node) r1
            boolean r2 = r1.overlaps(r5, r6)
            if (r2 == 0) goto L2d
            r7.invoke(r1)
        L2d:
            androidx.compose.ui.graphics.IntervalTree$Node r2 = r1.getLeft()
            androidx.compose.ui.graphics.IntervalTree$Node r3 = access$getTerminator$p(r4)
            if (r2 == r3) goto L4a
            androidx.compose.ui.graphics.IntervalTree$Node r2 = r1.getLeft()
            float r2 = r2.getMax()
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 < 0) goto L4a
            androidx.compose.ui.graphics.IntervalTree$Node r2 = r1.getLeft()
            r0.add(r2)
        L4a:
            androidx.compose.ui.graphics.IntervalTree$Node r2 = r1.getRight()
            androidx.compose.ui.graphics.IntervalTree$Node r3 = access$getTerminator$p(r4)
            if (r2 == r3) goto L15
            androidx.compose.ui.graphics.IntervalTree$Node r2 = r1.getRight()
            float r2 = r2.getMin()
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 > 0) goto L15
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r1.getRight()
            r0.add(r1)
            goto L15
        L68:
            r0.clear()
        L6b:
            return
    }

    public final void forEach$ui_graphics_release(kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.Interval<T>, kotlin.Unit> r7) {
            r5 = this;
            java.lang.Comparable r0 = r6.getStart()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            java.lang.Comparable r6 = r6.getEndInclusive()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            androidx.compose.ui.graphics.IntervalTree$Node r1 = access$getRoot$p(r5)
            androidx.compose.ui.graphics.IntervalTree$Node r2 = access$getTerminator$p(r5)
            if (r1 == r2) goto L7f
            java.util.ArrayList r1 = access$getStack$p(r5)
            androidx.compose.ui.graphics.IntervalTree$Node r2 = access$getRoot$p(r5)
            r1.add(r2)
        L29:
            int r2 = r1.size()
            if (r2 <= 0) goto L7c
            r2 = r1
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r2 = kotlin.collections.CollectionsKt.removeLast(r2)
            androidx.compose.ui.graphics.IntervalTree$Node r2 = (androidx.compose.ui.graphics.IntervalTree.Node) r2
            boolean r3 = r2.overlaps(r0, r6)
            if (r3 == 0) goto L41
            r7.invoke(r2)
        L41:
            androidx.compose.ui.graphics.IntervalTree$Node r3 = r2.getLeft()
            androidx.compose.ui.graphics.IntervalTree$Node r4 = access$getTerminator$p(r5)
            if (r3 == r4) goto L5e
            androidx.compose.ui.graphics.IntervalTree$Node r3 = r2.getLeft()
            float r3 = r3.getMax()
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 < 0) goto L5e
            androidx.compose.ui.graphics.IntervalTree$Node r3 = r2.getLeft()
            r1.add(r3)
        L5e:
            androidx.compose.ui.graphics.IntervalTree$Node r3 = r2.getRight()
            androidx.compose.ui.graphics.IntervalTree$Node r4 = access$getTerminator$p(r5)
            if (r3 == r4) goto L29
            androidx.compose.ui.graphics.IntervalTree$Node r3 = r2.getRight()
            float r3 = r3.getMin()
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 > 0) goto L29
            androidx.compose.ui.graphics.IntervalTree$Node r2 = r2.getRight()
            r1.add(r2)
            goto L29
        L7c:
            r1.clear()
        L7f:
            return
    }

    public final java.util.Iterator<androidx.compose.ui.graphics.Interval<T>> iterator() {
            r1 = this;
            androidx.compose.ui.graphics.IntervalTree$iterator$1 r0 = new androidx.compose.ui.graphics.IntervalTree$iterator$1
            r0.<init>(r1)
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }

    public final void plusAssign(androidx.compose.ui.graphics.Interval<T> r3) {
            r2 = this;
            float r0 = r3.getStart()
            float r1 = r3.getEnd()
            java.lang.Object r3 = r3.getData()
            r2.addInterval(r0, r1, r3)
            return
    }
}
