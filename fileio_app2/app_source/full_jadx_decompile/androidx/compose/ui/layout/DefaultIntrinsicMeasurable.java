package androidx.compose.ui.layout;
/* compiled from: Layout.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/layout/DefaultIntrinsicMeasurable;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "minMax", "Landroidx/compose/ui/layout/IntrinsicMinMax;", "widthHeight", "Landroidx/compose/ui/layout/IntrinsicWidthHeight;", "(Landroidx/compose/ui/layout/IntrinsicMeasurable;Landroidx/compose/ui/layout/IntrinsicMinMax;Landroidx/compose/ui/layout/IntrinsicWidthHeight;)V", "getMeasurable", "()Landroidx/compose/ui/layout/IntrinsicMeasurable;", "parentData", "", "getParentData", "()Ljava/lang/Object;", "maxIntrinsicHeight", "", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/Placeable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-BRTryo0", "(J)Landroidx/compose/ui/layout/Placeable;", "minIntrinsicHeight", "minIntrinsicWidth", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DefaultIntrinsicMeasurable implements androidx.compose.ui.layout.Measurable {
    public static final int $stable = 8;
    private final androidx.compose.ui.layout.IntrinsicMeasurable measurable;
    private final androidx.compose.ui.layout.IntrinsicMinMax minMax;
    private final androidx.compose.ui.layout.IntrinsicWidthHeight widthHeight;

    static {
            return
    }

    public DefaultIntrinsicMeasurable(androidx.compose.ui.layout.IntrinsicMeasurable r1, androidx.compose.ui.layout.IntrinsicMinMax r2, androidx.compose.ui.layout.IntrinsicWidthHeight r3) {
            r0 = this;
            r0.<init>()
            r0.measurable = r1
            r0.minMax = r2
            r0.widthHeight = r3
            return
    }

    public final androidx.compose.ui.layout.IntrinsicMeasurable getMeasurable() {
            r1 = this;
            androidx.compose.ui.layout.IntrinsicMeasurable r0 = r1.measurable
            return r0
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public java.lang.Object getParentData() {
            r1 = this;
            androidx.compose.ui.layout.IntrinsicMeasurable r0 = r1.measurable
            java.lang.Object r0 = r0.getParentData()
            return r0
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public int maxIntrinsicHeight(int r2) {
            r1 = this;
            androidx.compose.ui.layout.IntrinsicMeasurable r0 = r1.measurable
            int r2 = r0.maxIntrinsicHeight(r2)
            return r2
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public int maxIntrinsicWidth(int r2) {
            r1 = this;
            androidx.compose.ui.layout.IntrinsicMeasurable r0 = r1.measurable
            int r2 = r0.maxIntrinsicWidth(r2)
            return r2
    }

    @Override // androidx.compose.ui.layout.Measurable
    /* renamed from: measure-BRTryo0  reason: not valid java name */
    public androidx.compose.ui.layout.Placeable mo5175measureBRTryo0(long r4) {
            r3 = this;
            androidx.compose.ui.layout.IntrinsicWidthHeight r0 = r3.widthHeight
            androidx.compose.ui.layout.IntrinsicWidthHeight r1 = androidx.compose.ui.layout.IntrinsicWidthHeight.Width
            r2 = 32767(0x7fff, float:4.5916E-41)
            if (r0 != r1) goto L35
            androidx.compose.ui.layout.IntrinsicMinMax r0 = r3.minMax
            androidx.compose.ui.layout.IntrinsicMinMax r1 = androidx.compose.ui.layout.IntrinsicMinMax.Max
            if (r0 != r1) goto L19
            androidx.compose.ui.layout.IntrinsicMeasurable r0 = r3.measurable
            int r1 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r4)
            int r0 = r0.maxIntrinsicWidth(r1)
            goto L23
        L19:
            androidx.compose.ui.layout.IntrinsicMeasurable r0 = r3.measurable
            int r1 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r4)
            int r0 = r0.minIntrinsicWidth(r1)
        L23:
            boolean r1 = androidx.compose.ui.unit.Constraints.m6247getHasBoundedHeightimpl(r4)
            if (r1 == 0) goto L2d
            int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r4)
        L2d:
            androidx.compose.ui.layout.FixedSizeIntrinsicsPlaceable r4 = new androidx.compose.ui.layout.FixedSizeIntrinsicsPlaceable
            r4.<init>(r0, r2)
            androidx.compose.ui.layout.Placeable r4 = (androidx.compose.ui.layout.Placeable) r4
            return r4
        L35:
            androidx.compose.ui.layout.IntrinsicMinMax r0 = r3.minMax
            androidx.compose.ui.layout.IntrinsicMinMax r1 = androidx.compose.ui.layout.IntrinsicMinMax.Max
            if (r0 != r1) goto L46
            androidx.compose.ui.layout.IntrinsicMeasurable r0 = r3.measurable
            int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r4)
            int r0 = r0.maxIntrinsicHeight(r1)
            goto L50
        L46:
            androidx.compose.ui.layout.IntrinsicMeasurable r0 = r3.measurable
            int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r4)
            int r0 = r0.minIntrinsicHeight(r1)
        L50:
            boolean r1 = androidx.compose.ui.unit.Constraints.m6248getHasBoundedWidthimpl(r4)
            if (r1 == 0) goto L5a
            int r2 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r4)
        L5a:
            androidx.compose.ui.layout.FixedSizeIntrinsicsPlaceable r4 = new androidx.compose.ui.layout.FixedSizeIntrinsicsPlaceable
            r4.<init>(r2, r0)
            androidx.compose.ui.layout.Placeable r4 = (androidx.compose.ui.layout.Placeable) r4
            return r4
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public int minIntrinsicHeight(int r2) {
            r1 = this;
            androidx.compose.ui.layout.IntrinsicMeasurable r0 = r1.measurable
            int r2 = r0.minIntrinsicHeight(r2)
            return r2
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public int minIntrinsicWidth(int r2) {
            r1 = this;
            androidx.compose.ui.layout.IntrinsicMeasurable r0 = r1.measurable
            int r2 = r0.minIntrinsicWidth(r2)
            return r2
    }
}
