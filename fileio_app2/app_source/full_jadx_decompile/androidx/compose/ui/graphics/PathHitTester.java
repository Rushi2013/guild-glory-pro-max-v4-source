package androidx.compose.ui.graphics;
/* compiled from: PathHitTester.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001b\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0003\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/graphics/PathHitTester;", "", "()V", "bounds", "Landroidx/compose/ui/geometry/Rect;", "curves", "", "intervals", "Landroidx/compose/ui/graphics/IntervalTree;", "Landroidx/compose/ui/graphics/PathSegment;", "path", "Landroidx/compose/ui/graphics/Path;", "roots", "tolerance", "", "contains", "", "position", "Landroidx/compose/ui/geometry/Offset;", "contains-k-4lQ0M", "(J)Z", "updatePath", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PathHitTester {
    private androidx.compose.ui.geometry.Rect bounds;
    private final float[] curves;
    private final androidx.compose.ui.graphics.IntervalTree<androidx.compose.ui.graphics.PathSegment> intervals;
    private androidx.compose.ui.graphics.Path path;
    private final float[] roots;
    private float tolerance;

    /* compiled from: PathHitTester.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.graphics.PathSegment$Type[] r0 = androidx.compose.ui.graphics.PathSegment.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Line     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Quadratic     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Cubic     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Done     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.ui.graphics.PathHitTester.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public PathHitTester() {
            r1 = this;
            r1.<init>()
            androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.PathHitTesterKt.access$getEmptyPath$p()
            r1.path = r0
            r0 = 1056964608(0x3f000000, float:0.5)
            r1.tolerance = r0
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r0 = r0.getZero()
            r1.bounds = r0
            androidx.compose.ui.graphics.IntervalTree r0 = new androidx.compose.ui.graphics.IntervalTree
            r0.<init>()
            r1.intervals = r0
            r0 = 20
            float[] r0 = new float[r0]
            r1.curves = r0
            r0 = 2
            float[] r0 = new float[r0]
            r1.roots = r0
            return
    }

    public static /* synthetic */ void updatePath$default(androidx.compose.ui.graphics.PathHitTester r0, androidx.compose.ui.graphics.Path r1, float r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L6
            r2 = 1056964608(0x3f000000, float:0.5)
        L6:
            r0.updatePath(r1, r2)
            return
    }

    /* renamed from: contains-k-4lQ0M  reason: not valid java name */
    public final boolean m4124containsk4lQ0M(long r12) {
            r11 = this;
            androidx.compose.ui.graphics.Path r0 = r11.path
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 != 0) goto Lda
            androidx.compose.ui.geometry.Rect r0 = r11.bounds
            boolean r0 = r0.m3625containsk4lQ0M(r12)
            if (r0 != 0) goto L13
            goto Lda
        L13:
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r12)
            float r12 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r12)
            float[] r13 = r11.curves
            float[] r2 = r11.roots
            androidx.compose.ui.graphics.IntervalTree<androidx.compose.ui.graphics.PathSegment> r3 = r11.intervals
            androidx.compose.ui.graphics.IntervalTree$Node r4 = androidx.compose.ui.graphics.IntervalTree.access$getRoot$p(r3)
            androidx.compose.ui.graphics.IntervalTree$Node r5 = androidx.compose.ui.graphics.IntervalTree.access$getTerminator$p(r3)
            r6 = 1
            if (r4 == r5) goto Lc2
            java.util.ArrayList r4 = androidx.compose.ui.graphics.IntervalTree.access$getStack$p(r3)
            androidx.compose.ui.graphics.IntervalTree$Node r5 = androidx.compose.ui.graphics.IntervalTree.access$getRoot$p(r3)
            r4.add(r5)
            r5 = r1
        L38:
            int r7 = r4.size()
            if (r7 <= 0) goto Lbe
            r7 = r4
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r7 = kotlin.collections.CollectionsKt.removeLast(r7)
            androidx.compose.ui.graphics.IntervalTree$Node r7 = (androidx.compose.ui.graphics.IntervalTree.Node) r7
            boolean r8 = r7.overlaps(r12, r12)
            if (r8 == 0) goto L82
            r8 = r7
            androidx.compose.ui.graphics.Interval r8 = (androidx.compose.ui.graphics.Interval) r8
            java.lang.Object r8 = r8.getData()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            androidx.compose.ui.graphics.PathSegment r8 = (androidx.compose.ui.graphics.PathSegment) r8
            float[] r9 = r8.getPoints()
            androidx.compose.ui.graphics.PathSegment$Type r8 = r8.getType()
            int[] r10 = androidx.compose.ui.graphics.PathHitTester.WhenMappings.$EnumSwitchMapping$0
            int r8 = r8.ordinal()
            r8 = r10[r8]
            if (r8 == r6) goto L7d
            r10 = 2
            if (r8 == r10) goto L78
            r10 = 3
            if (r8 == r10) goto L73
            r9 = 4
            goto L82
        L73:
            int r8 = androidx.compose.ui.graphics.BezierKt.cubicWinding(r9, r0, r12, r13, r2)
            goto L81
        L78:
            int r8 = androidx.compose.ui.graphics.BezierKt.quadraticWinding(r9, r0, r12, r13, r2)
            goto L81
        L7d:
            int r8 = androidx.compose.ui.graphics.BezierKt.lineWinding(r9, r0, r12)
        L81:
            int r5 = r5 + r8
        L82:
            androidx.compose.ui.graphics.IntervalTree$Node r8 = r7.getLeft()
            androidx.compose.ui.graphics.IntervalTree$Node r9 = androidx.compose.ui.graphics.IntervalTree.access$getTerminator$p(r3)
            if (r8 == r9) goto L9f
            androidx.compose.ui.graphics.IntervalTree$Node r8 = r7.getLeft()
            float r8 = r8.getMax()
            int r8 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r8 < 0) goto L9f
            androidx.compose.ui.graphics.IntervalTree$Node r8 = r7.getLeft()
            r4.add(r8)
        L9f:
            androidx.compose.ui.graphics.IntervalTree$Node r8 = r7.getRight()
            androidx.compose.ui.graphics.IntervalTree$Node r9 = androidx.compose.ui.graphics.IntervalTree.access$getTerminator$p(r3)
            if (r8 == r9) goto L38
            androidx.compose.ui.graphics.IntervalTree$Node r8 = r7.getRight()
            float r8 = r8.getMin()
            int r8 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r8 > 0) goto L38
            androidx.compose.ui.graphics.IntervalTree$Node r7 = r7.getRight()
            r4.add(r7)
            goto L38
        Lbe:
            r4.clear()
            goto Lc3
        Lc2:
            r5 = r1
        Lc3:
            androidx.compose.ui.graphics.Path r12 = r11.path
            int r12 = r12.mo3731getFillTypeRgk1Os()
            androidx.compose.ui.graphics.PathFillType$Companion r13 = androidx.compose.ui.graphics.PathFillType.Companion
            int r13 = r13.m4122getEvenOddRgk1Os()
            boolean r12 = androidx.compose.ui.graphics.PathFillType.m4118equalsimpl0(r12, r13)
            if (r12 == 0) goto Ld7
            r5 = r5 & 1
        Ld7:
            if (r5 == 0) goto Lda
            return r6
        Lda:
            return r1
    }

    public final void updatePath(androidx.compose.ui.graphics.Path r6, float r7) {
            r5 = this;
            r5.path = r6
            r5.tolerance = r7
            androidx.compose.ui.geometry.Rect r0 = r6.getBounds()
            r5.bounds = r0
            androidx.compose.ui.graphics.IntervalTree<androidx.compose.ui.graphics.PathSegment> r0 = r5.intervals
            r0.clear()
            androidx.compose.ui.graphics.PathIterator$ConicEvaluation r0 = androidx.compose.ui.graphics.PathIterator.ConicEvaluation.AsQuadratics
            androidx.compose.ui.graphics.PathIterator r6 = r6.iterator(r0, r7)
        L15:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L5a
            androidx.compose.ui.graphics.PathSegment r7 = r6.next()
            androidx.compose.ui.graphics.PathSegment$Type r0 = r7.getType()
            int[] r1 = androidx.compose.ui.graphics.PathHitTester.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            r2 = 4
            if (r0 == r1) goto L38
            r1 = 2
            if (r0 == r1) goto L38
            r1 = 3
            if (r0 == r1) goto L38
            if (r0 == r2) goto L5a
            goto L15
        L38:
            float[] r0 = r5.curves
            r1 = 0
            r3 = 0
            long r0 = androidx.compose.ui.graphics.BezierKt.computeVerticalBounds$default(r7, r0, r1, r2, r3)
            r2 = 32
            long r2 = r0 >> r2
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r3
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            androidx.compose.ui.graphics.IntervalTree<androidx.compose.ui.graphics.PathSegment> r1 = r5.intervals
            r1.addInterval(r2, r0, r7)
            goto L15
        L5a:
            return
    }
}
