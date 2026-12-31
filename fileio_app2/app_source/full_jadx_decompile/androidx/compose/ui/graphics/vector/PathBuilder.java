package androidx.compose.ui.graphics.vector;
/* compiled from: PathBuilder.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J>\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rJ>\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\rJ\u0006\u0010\u001a\u001a\u00020\u0000J6\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\rJ6\u0010 \u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\rJ\u000e\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\rJ\u000e\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\rJ\u0016\u0010)\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\r2\u0006\u0010*\u001a\u00020\rJ\u0016\u0010+\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\r2\u0006\u0010,\u001a\u00020\rJ\u0016\u0010-\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\r2\u0006\u0010*\u001a\u00020\rJ\u0016\u0010.\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\r2\u0006\u0010,\u001a\u00020\rJ&\u0010/\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\rJ&\u00100\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\rJ&\u00101\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\rJ&\u00102\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\rJ\u0016\u00103\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rJ\u0016\u00104\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\rJ\u000e\u00105\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\rJ\u000e\u00106\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\rR\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u00067"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathBuilder;", "", "()V", "_nodes", "Ljava/util/ArrayList;", "Landroidx/compose/ui/graphics/vector/PathNode;", "Lkotlin/collections/ArrayList;", "nodes", "", "getNodes", "()Ljava/util/List;", "arcTo", "horizontalEllipseRadius", "", "verticalEllipseRadius", "theta", "isMoreThanHalf", "", "isPositiveArc", "x1", "y1", "arcToRelative", "a", "b", "dx1", "dy1", "close", "curveTo", "x2", "y2", "x3", "y3", "curveToRelative", "dx2", "dy2", "dx3", "dy3", "horizontalLineTo", "x", "horizontalLineToRelative", "dx", "lineTo", "y", "lineToRelative", "dy", "moveTo", "moveToRelative", "quadTo", "quadToRelative", "reflectiveCurveTo", "reflectiveCurveToRelative", "reflectiveQuadTo", "reflectiveQuadToRelative", "verticalLineTo", "verticalLineToRelative", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PathBuilder {
    private final java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> _nodes;

    public PathBuilder() {
            r2 = this;
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 32
            r0.<init>(r1)
            r2._nodes = r0
            return
    }

    public final androidx.compose.ui.graphics.vector.PathBuilder arcTo(float r12, float r13, float r14, boolean r15, boolean r16, float r17, float r18) {
            r11 = this;
            r0 = r11
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r1 = r0._nodes
            androidx.compose.ui.graphics.vector.PathNode$ArcTo r10 = new androidx.compose.ui.graphics.vector.PathNode$ArcTo
            r2 = r10
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r9 = r18
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r1.add(r10)
            return r0
    }

    public final androidx.compose.ui.graphics.vector.PathBuilder arcToRelative(float r12, float r13, float r14, boolean r15, boolean r16, float r17, float r18) {
            r11 = this;
            r0 = r11
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r1 = r0._nodes
            androidx.compose.ui.graphics.vector.PathNode$RelativeArcTo r10 = new androidx.compose.ui.graphics.vector.PathNode$RelativeArcTo
            r2 = r10
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r9 = r18
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r1.add(r10)
            return r0
    }

    public final androidx.compose.ui.graphics.vector.PathBuilder close() {
            r2 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r2._nodes
            androidx.compose.ui.graphics.vector.PathNode$Close r1 = androidx.compose.ui.graphics.vector.PathNode.Close.INSTANCE
            r0.add(r1)
            return r2
    }

    public final androidx.compose.ui.graphics.vector.PathBuilder curveTo(float r10, float r11, float r12, float r13, float r14, float r15) {
            r9 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r9._nodes
            androidx.compose.ui.graphics.vector.PathNode$CurveTo r8 = new androidx.compose.ui.graphics.vector.PathNode$CurveTo
            r1 = r8
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.add(r8)
            return r9
    }

    public final androidx.compose.ui.graphics.vector.PathBuilder curveToRelative(float r10, float r11, float r12, float r13, float r14, float r15) {
            r9 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r9._nodes
            androidx.compose.ui.graphics.vector.PathNode$RelativeCurveTo r8 = new androidx.compose.ui.graphics.vector.PathNode$RelativeCurveTo
            r1 = r8
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.add(r8)
            return r9
    }

    public final java.util.List<androidx.compose.ui.graphics.vector.PathNode> getNodes() {
            r1 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r1._nodes
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public final androidx.compose.ui.graphics.vector.PathBuilder horizontalLineTo(float r3) {
            r2 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r2._nodes
            androidx.compose.ui.graphics.vector.PathNode$HorizontalTo r1 = new androidx.compose.ui.graphics.vector.PathNode$HorizontalTo
            r1.<init>(r3)
            r0.add(r1)
            return r2
    }

    public final androidx.compose.ui.graphics.vector.PathBuilder horizontalLineToRelative(float r3) {
            r2 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r2._nodes
            androidx.compose.ui.graphics.vector.PathNode$RelativeHorizontalTo r1 = new androidx.compose.ui.graphics.vector.PathNode$RelativeHorizontalTo
            r1.<init>(r3)
            r0.add(r1)
            return r2
    }

    public final androidx.compose.ui.graphics.vector.PathBuilder lineTo(float r3, float r4) {
            r2 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r2._nodes
            androidx.compose.ui.graphics.vector.PathNode$LineTo r1 = new androidx.compose.ui.graphics.vector.PathNode$LineTo
            r1.<init>(r3, r4)
            r0.add(r1)
            return r2
    }

    public final androidx.compose.ui.graphics.vector.PathBuilder lineToRelative(float r3, float r4) {
            r2 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r2._nodes
            androidx.compose.ui.graphics.vector.PathNode$RelativeLineTo r1 = new androidx.compose.ui.graphics.vector.PathNode$RelativeLineTo
            r1.<init>(r3, r4)
            r0.add(r1)
            return r2
    }

    public final androidx.compose.ui.graphics.vector.PathBuilder moveTo(float r3, float r4) {
            r2 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r2._nodes
            androidx.compose.ui.graphics.vector.PathNode$MoveTo r1 = new androidx.compose.ui.graphics.vector.PathNode$MoveTo
            r1.<init>(r3, r4)
            r0.add(r1)
            return r2
    }

    public final androidx.compose.ui.graphics.vector.PathBuilder moveToRelative(float r3, float r4) {
            r2 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r2._nodes
            androidx.compose.ui.graphics.vector.PathNode$RelativeMoveTo r1 = new androidx.compose.ui.graphics.vector.PathNode$RelativeMoveTo
            r1.<init>(r3, r4)
            r0.add(r1)
            return r2
    }

    public final androidx.compose.ui.graphics.vector.PathBuilder quadTo(float r3, float r4, float r5, float r6) {
            r2 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r2._nodes
            androidx.compose.ui.graphics.vector.PathNode$QuadTo r1 = new androidx.compose.ui.graphics.vector.PathNode$QuadTo
            r1.<init>(r3, r4, r5, r6)
            r0.add(r1)
            return r2
    }

    public final androidx.compose.ui.graphics.vector.PathBuilder quadToRelative(float r3, float r4, float r5, float r6) {
            r2 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r2._nodes
            androidx.compose.ui.graphics.vector.PathNode$RelativeQuadTo r1 = new androidx.compose.ui.graphics.vector.PathNode$RelativeQuadTo
            r1.<init>(r3, r4, r5, r6)
            r0.add(r1)
            return r2
    }

    public final androidx.compose.ui.graphics.vector.PathBuilder reflectiveCurveTo(float r3, float r4, float r5, float r6) {
            r2 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r2._nodes
            androidx.compose.ui.graphics.vector.PathNode$ReflectiveCurveTo r1 = new androidx.compose.ui.graphics.vector.PathNode$ReflectiveCurveTo
            r1.<init>(r3, r4, r5, r6)
            r0.add(r1)
            return r2
    }

    public final androidx.compose.ui.graphics.vector.PathBuilder reflectiveCurveToRelative(float r3, float r4, float r5, float r6) {
            r2 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r2._nodes
            androidx.compose.ui.graphics.vector.PathNode$RelativeReflectiveCurveTo r1 = new androidx.compose.ui.graphics.vector.PathNode$RelativeReflectiveCurveTo
            r1.<init>(r3, r4, r5, r6)
            r0.add(r1)
            return r2
    }

    public final androidx.compose.ui.graphics.vector.PathBuilder reflectiveQuadTo(float r3, float r4) {
            r2 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r2._nodes
            androidx.compose.ui.graphics.vector.PathNode$ReflectiveQuadTo r1 = new androidx.compose.ui.graphics.vector.PathNode$ReflectiveQuadTo
            r1.<init>(r3, r4)
            r0.add(r1)
            return r2
    }

    public final androidx.compose.ui.graphics.vector.PathBuilder reflectiveQuadToRelative(float r3, float r4) {
            r2 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r2._nodes
            androidx.compose.ui.graphics.vector.PathNode$RelativeReflectiveQuadTo r1 = new androidx.compose.ui.graphics.vector.PathNode$RelativeReflectiveQuadTo
            r1.<init>(r3, r4)
            r0.add(r1)
            return r2
    }

    public final androidx.compose.ui.graphics.vector.PathBuilder verticalLineTo(float r3) {
            r2 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r2._nodes
            androidx.compose.ui.graphics.vector.PathNode$VerticalTo r1 = new androidx.compose.ui.graphics.vector.PathNode$VerticalTo
            r1.<init>(r3)
            r0.add(r1)
            return r2
    }

    public final androidx.compose.ui.graphics.vector.PathBuilder verticalLineToRelative(float r3) {
            r2 = this;
            java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r0 = r2._nodes
            androidx.compose.ui.graphics.vector.PathNode$RelativeVerticalTo r1 = new androidx.compose.ui.graphics.vector.PathNode$RelativeVerticalTo
            r1.<init>(r3)
            r0.add(r1)
            return r2
    }
}
