package androidx.compose.ui.graphics.vector;
/* compiled from: PathParser.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\t\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fJ8\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bJ\u0011\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0082\bJ\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\nJ\u0010\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathParser;", "", "()V", "nodeData", "", "nodes", "Ljava/util/ArrayList;", "Landroidx/compose/ui/graphics/vector/PathNode;", "Lkotlin/collections/ArrayList;", "addPathNodes", "", "clear", "", "parsePathString", "pathData", "", "pathStringToNodes", "resizeNodeData", "dataCount", "", "toNodes", "toPath", "Landroidx/compose/ui/graphics/Path;", "target", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PathParser {
    private float[] nodeData;
    private java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> nodes;

    public PathParser() {
            r1 = this;
            r1.<init>()
            r0 = 64
            float[] r0 = new float[r0]
            r1.nodeData = r0
            return
    }

    public static /* synthetic */ java.util.ArrayList pathStringToNodes$default(androidx.compose.ui.graphics.vector.PathParser r0, java.lang.String r1, java.util.ArrayList r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L9
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L9:
            java.util.ArrayList r0 = r0.pathStringToNodes(r1, r2)
            return r0
    }

    private final void resizeNodeData(int r4) {
            r3 = this;
            float[] r0 = r3.nodeData
            int r1 = r0.length
            if (r4 < r1) goto L10
            int r4 = r4 * 2
            float[] r4 = new float[r4]
            r3.nodeData = r4
            int r1 = r0.length
            r2 = 0
            kotlin.collections.ArraysKt.copyInto(r0, r4, r2, r2, r1)
        L10:
            return
    }

    public static /* synthetic */ androidx.compose.ui.graphics.Path toPath$default(androidx.compose.ui.graphics.vector.PathParser r0, androidx.compose.ui.graphics.Path r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L8
            androidx.compose.ui.graphics.Path r1 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
        L8:
            androidx.compose.ui.graphics.Path r0 = r0.toPath(r1)
            return r0
    }

    public final androidx.compose.ui.graphics.vector.PathParser addPathNodes(java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> r2) {
            r1 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r1.nodes
            if (r0 != 0) goto Lb
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.nodes = r0
        Lb:
            java.util.Collection r2 = (java.util.Collection) r2
            r0.addAll(r2)
            return r1
    }

    public final void clear() {
            r1 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r1.nodes
            if (r0 == 0) goto L7
            r0.clear()
        L7:
            return
    }

    public final androidx.compose.ui.graphics.vector.PathParser parsePathString(java.lang.String r2) {
            r1 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r1.nodes
            if (r0 != 0) goto Lc
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.nodes = r0
            goto Lf
        Lc:
            r0.clear()
        Lf:
            r1.pathStringToNodes(r2, r0)
            return r1
    }

    public final java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> pathStringToNodes(java.lang.String r11, java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r12) {
            r10 = this;
            int r0 = r11.length()
            r1 = 0
            r2 = r1
        L6:
            r3 = 32
            if (r2 >= r0) goto L17
            char r4 = r11.charAt(r2)
            int r4 = kotlin.jvm.internal.Intrinsics.compare(r4, r3)
            if (r4 > 0) goto L17
            int r2 = r2 + 1
            goto L6
        L17:
            if (r0 <= r2) goto L28
            int r4 = r0 + (-1)
            char r4 = r11.charAt(r4)
            int r4 = kotlin.jvm.internal.Intrinsics.compare(r4, r3)
            if (r4 > 0) goto L28
            int r0 = r0 + (-1)
            goto L17
        L28:
            r4 = r1
        L29:
            if (r2 >= r0) goto La8
        L2b:
            int r5 = r2 + 1
            char r2 = r11.charAt(r2)
            r6 = r2 | 32
            int r7 = r6 + (-97)
            int r8 = r6 + (-122)
            int r7 = r7 * r8
            if (r7 > 0) goto L3f
            r7 = 101(0x65, float:1.42E-43)
            if (r6 == r7) goto L3f
            goto L42
        L3f:
            if (r5 < r0) goto La6
            r2 = r1
        L42:
            if (r2 == 0) goto La4
            r6 = r2 | 32
            r7 = 122(0x7a, float:1.71E-43)
            if (r6 == r7) goto L9f
            r4 = r1
        L4b:
            if (r5 >= r0) goto L5a
            char r6 = r11.charAt(r5)
            int r6 = kotlin.jvm.internal.Intrinsics.compare(r6, r3)
            if (r6 > 0) goto L5a
            int r5 = r5 + 1
            goto L4b
        L5a:
            long r5 = androidx.compose.ui.graphics.vector.FastFloatParserKt.nextFloat(r11, r5, r0)
            long r7 = r5 >>> r3
            int r7 = (int) r7
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r8
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            boolean r6 = java.lang.Float.isNaN(r5)
            if (r6 != 0) goto L86
            float[] r6 = r10.nodeData
            int r8 = r4 + 1
            r6[r4] = r5
            int r4 = r6.length
            if (r8 < r4) goto L85
            int r4 = r8 * 2
            float[] r4 = new float[r4]
            r10.nodeData = r4
            int r9 = r6.length
            kotlin.collections.ArraysKt.copyInto(r6, r4, r1, r1, r9)
        L85:
            r4 = r8
        L86:
            if (r7 >= r0) goto L93
            char r6 = r11.charAt(r7)
            r8 = 44
            if (r6 != r8) goto L93
            int r7 = r7 + 1
            goto L86
        L93:
            if (r7 >= r0) goto L9e
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 == 0) goto L9c
            goto L9e
        L9c:
            r5 = r7
            goto L4b
        L9e:
            r5 = r7
        L9f:
            float[] r6 = r10.nodeData
            androidx.compose.ui.graphics.vector.PathNodeKt.addPathNodes(r2, r12, r6, r4)
        La4:
            r2 = r5
            goto L29
        La6:
            r2 = r5
            goto L2b
        La8:
            return r12
    }

    public final java.util.List<androidx.compose.ui.graphics.vector.PathNode> toNodes() {
            r1 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r1.nodes
            if (r0 == 0) goto L7
            java.util.List r0 = (java.util.List) r0
            goto Lb
        L7:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        Lb:
            return r0
    }

    public final androidx.compose.ui.graphics.Path toPath(androidx.compose.ui.graphics.Path r2) {
            r1 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r1.nodes
            if (r0 == 0) goto Lc
            java.util.List r0 = (java.util.List) r0
            androidx.compose.ui.graphics.Path r2 = androidx.compose.ui.graphics.vector.PathParserKt.toPath(r0, r2)
            if (r2 != 0) goto L10
        Lc:
            androidx.compose.ui.graphics.Path r2 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
        L10:
            return r2
    }
}
