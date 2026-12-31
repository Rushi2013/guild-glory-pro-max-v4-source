package androidx.compose.foundation.shape;
/* compiled from: CornerBasedShape.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003J0\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H&J(\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018JB\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0014H&ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/shape/CornerBasedShape;", "Landroidx/compose/ui/graphics/Shape;", "topStart", "Landroidx/compose/foundation/shape/CornerSize;", "topEnd", "bottomEnd", "bottomStart", "(Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;)V", "getBottomEnd", "()Landroidx/compose/foundation/shape/CornerSize;", "getBottomStart", "getTopEnd", "getTopStart", "copy", "all", "createOutline", "Landroidx/compose/ui/graphics/Outline;", "size", "Landroidx/compose/ui/geometry/Size;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "density", "Landroidx/compose/ui/unit/Density;", "createOutline-Pq9zytI", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)Landroidx/compose/ui/graphics/Outline;", "", "createOutline-LjSzlW0", "(JFFFFLandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/graphics/Outline;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class CornerBasedShape implements androidx.compose.ui.graphics.Shape {
    public static final int $stable = 0;
    private final androidx.compose.foundation.shape.CornerSize bottomEnd;
    private final androidx.compose.foundation.shape.CornerSize bottomStart;
    private final androidx.compose.foundation.shape.CornerSize topEnd;
    private final androidx.compose.foundation.shape.CornerSize topStart;

    static {
            return
    }

    public CornerBasedShape(androidx.compose.foundation.shape.CornerSize r1, androidx.compose.foundation.shape.CornerSize r2, androidx.compose.foundation.shape.CornerSize r3, androidx.compose.foundation.shape.CornerSize r4) {
            r0 = this;
            r0.<init>()
            r0.topStart = r1
            r0.topEnd = r2
            r0.bottomEnd = r3
            r0.bottomStart = r4
            return
    }

    public static /* synthetic */ androidx.compose.foundation.shape.CornerBasedShape copy$default(androidx.compose.foundation.shape.CornerBasedShape r0, androidx.compose.foundation.shape.CornerSize r1, androidx.compose.foundation.shape.CornerSize r2, androidx.compose.foundation.shape.CornerSize r3, androidx.compose.foundation.shape.CornerSize r4, int r5, java.lang.Object r6) {
            if (r6 != 0) goto L1f
            r6 = r5 & 1
            if (r6 == 0) goto L8
            androidx.compose.foundation.shape.CornerSize r1 = r0.topStart
        L8:
            r6 = r5 & 2
            if (r6 == 0) goto Le
            androidx.compose.foundation.shape.CornerSize r2 = r0.topEnd
        Le:
            r6 = r5 & 4
            if (r6 == 0) goto L14
            androidx.compose.foundation.shape.CornerSize r3 = r0.bottomEnd
        L14:
            r5 = r5 & 8
            if (r5 == 0) goto L1a
            androidx.compose.foundation.shape.CornerSize r4 = r0.bottomStart
        L1a:
            androidx.compose.foundation.shape.CornerBasedShape r0 = r0.copy(r1, r2, r3, r4)
            return r0
        L1f:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: copy"
            r0.<init>(r1)
            throw r0
    }

    public final androidx.compose.foundation.shape.CornerBasedShape copy(androidx.compose.foundation.shape.CornerSize r1) {
            r0 = this;
            androidx.compose.foundation.shape.CornerBasedShape r1 = r0.copy(r1, r1, r1, r1)
            return r1
    }

    public abstract androidx.compose.foundation.shape.CornerBasedShape copy(androidx.compose.foundation.shape.CornerSize r1, androidx.compose.foundation.shape.CornerSize r2, androidx.compose.foundation.shape.CornerSize r3, androidx.compose.foundation.shape.CornerSize r4);

    /* renamed from: createOutline-LjSzlW0 */
    public abstract androidx.compose.ui.graphics.Outline mo947createOutlineLjSzlW0(long r1, float r3, float r4, float r5, float r6, androidx.compose.ui.unit.LayoutDirection r7);

    @Override // androidx.compose.ui.graphics.Shape
    /* renamed from: createOutline-Pq9zytI */
    public final androidx.compose.ui.graphics.Outline mo284createOutlinePq9zytI(long r10, androidx.compose.ui.unit.LayoutDirection r12, androidx.compose.ui.unit.Density r13) {
            r9 = this;
            androidx.compose.foundation.shape.CornerSize r3 = r9.topStart
            float r3 = r3.mo955toPxTmRCtEA(r10, r13)
            androidx.compose.foundation.shape.CornerSize r4 = r9.topEnd
            float r4 = r4.mo955toPxTmRCtEA(r10, r13)
            androidx.compose.foundation.shape.CornerSize r5 = r9.bottomEnd
            float r5 = r5.mo955toPxTmRCtEA(r10, r13)
            androidx.compose.foundation.shape.CornerSize r6 = r9.bottomStart
            float r0 = r6.mo955toPxTmRCtEA(r10, r13)
            float r6 = androidx.compose.ui.geometry.Size.m3667getMinDimensionimpl(r10)
            float r7 = r3 + r0
            int r8 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r8 <= 0) goto L26
            float r7 = r6 / r7
            float r3 = r3 * r7
            float r0 = r0 * r7
        L26:
            r7 = r0
            float r0 = r4 + r5
            int r8 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r8 <= 0) goto L30
            float r6 = r6 / r0
            float r4 = r4 * r6
            float r5 = r5 * r6
        L30:
            r0 = 0
            int r6 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r6 < 0) goto L4a
            int r6 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r6 < 0) goto L4a
            int r6 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r6 < 0) goto L4a
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 < 0) goto L4a
            r0 = r9
            r1 = r10
            r6 = r7
            r7 = r12
            androidx.compose.ui.graphics.Outline r0 = r0.mo947createOutlineLjSzlW0(r1, r3, r4, r5, r6, r7)
            return r0
        L4a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Corner size in Px can't be negative(topStart = "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = ", topEnd = "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r1 = ", bottomEnd = "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r1 = ", bottomStart = "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.String r1 = ")!"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    public final androidx.compose.foundation.shape.CornerSize getBottomEnd() {
            r1 = this;
            androidx.compose.foundation.shape.CornerSize r0 = r1.bottomEnd
            return r0
    }

    public final androidx.compose.foundation.shape.CornerSize getBottomStart() {
            r1 = this;
            androidx.compose.foundation.shape.CornerSize r0 = r1.bottomStart
            return r0
    }

    public final androidx.compose.foundation.shape.CornerSize getTopEnd() {
            r1 = this;
            androidx.compose.foundation.shape.CornerSize r0 = r1.topEnd
            return r0
    }

    public final androidx.compose.foundation.shape.CornerSize getTopStart() {
            r1 = this;
            androidx.compose.foundation.shape.CornerSize r0 = r1.topStart
            return r0
    }
}
