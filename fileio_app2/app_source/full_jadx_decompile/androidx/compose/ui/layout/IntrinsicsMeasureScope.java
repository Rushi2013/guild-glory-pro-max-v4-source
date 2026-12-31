package androidx.compose.ui.layout;
/* compiled from: Layout.kt */
@kotlin.Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J`\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00150\u00182\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001b¢\u0006\u0002\b\u001e2\u0017\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001d0\u001b¢\u0006\u0002\b\u001eH\u0016J\u0017\u0010!\u001a\u00020\u0015*\u00020\"H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u0017\u0010!\u001a\u00020\u0015*\u00020%H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\"*\u00020%H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\u001a\u0010(\u001a\u00020\"*\u00020\bH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u001a\u0010(\u001a\u00020\"*\u00020\u0015H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b+\u0010-J\u0017\u0010.\u001a\u00020/*\u000200H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\b*\u00020\"H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b4\u0010,J\u0017\u00103\u001a\u00020\b*\u00020%H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b5\u0010*J\r\u00106\u001a\u000207*\u000208H\u0097\u0001J\u0017\u00109\u001a\u000200*\u00020/H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b:\u00102J\u0017\u0010;\u001a\u00020%*\u00020\"H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b<\u0010=J\u001a\u0010;\u001a\u00020%*\u00020\bH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b>\u0010=J\u001a\u0010;\u001a\u00020%*\u00020\u0015H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0007\u001a\u00020\b8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006@"}, d2 = {"Landroidx/compose/ui/layout/IntrinsicsMeasureScope;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "intrinsicMeasureScope", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/unit/LayoutDirection;)V", "density", "", "getDensity", "()F", "fontScale", "getFontScale", "isLookingAhead", "", "()Z", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "layout", "Landroidx/compose/ui/layout/MeasureResult;", "width", "", "height", "alignmentLines", "", "Landroidx/compose/ui/layout/AlignmentLine;", "rulers", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/RulerScope;", "", "Lkotlin/ExtensionFunctionType;", "placementBlock", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "roundToPx", "Landroidx/compose/ui/unit/Dp;", "roundToPx-0680j_4", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "roundToPx--R2X_6o", "(J)I", "toDp", "toDp-GaN1DYA", "(J)F", "toDp-u2uoSUM", "(F)F", "(I)F", "toDpSize", "Landroidx/compose/ui/unit/DpSize;", "Landroidx/compose/ui/geometry/Size;", "toDpSize-k-rfVVM", "(J)J", "toPx", "toPx-0680j_4", "toPx--R2X_6o", "toRect", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/unit/DpRect;", "toSize", "toSize-XkaWNTQ", "toSp", "toSp-0xMU5do", "(F)J", "toSp-kPz2Gy4", "(I)J", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IntrinsicsMeasureScope implements androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.IntrinsicMeasureScope {
    public static final int $stable = 0;
    private final /* synthetic */ androidx.compose.ui.layout.IntrinsicMeasureScope $$delegate_0;
    private final androidx.compose.ui.unit.LayoutDirection layoutDirection;

    static {
            return
    }

    public IntrinsicsMeasureScope(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.unit.LayoutDirection r2) {
            r0 = this;
            r0.<init>()
            r0.layoutDirection = r2
            r0.$$delegate_0 = r1
            return
    }

    @Override // androidx.compose.ui.unit.Density
    public float getDensity() {
            r1 = this;
            androidx.compose.ui.layout.IntrinsicMeasureScope r0 = r1.$$delegate_0
            float r0 = r0.getDensity()
            return r0
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
            r1 = this;
            androidx.compose.ui.layout.IntrinsicMeasureScope r0 = r1.$$delegate_0
            float r0 = r0.getFontScale()
            return r0
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
            r1 = this;
            androidx.compose.ui.unit.LayoutDirection r0 = r1.layoutDirection
            return r0
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public boolean isLookingAhead() {
            r1 = this;
            androidx.compose.ui.layout.IntrinsicMeasureScope r0 = r1.$$delegate_0
            boolean r0 = r0.isLookingAhead()
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureScope
    public androidx.compose.ui.layout.MeasureResult layout(int r3, int r4, java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r5, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.RulerScope, kotlin.Unit> r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit> r7) {
            r2 = this;
            r7 = 0
            int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r7)
            int r4 = kotlin.ranges.RangesKt.coerceAtLeast(r4, r7)
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1 = r3 & r0
            if (r1 != 0) goto L13
            r0 = r0 & r4
            if (r0 != 0) goto L13
            r7 = 1
        L13:
            if (r7 != 0) goto L37
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Size("
            r7.<init>(r0)
            java.lang.StringBuilder r7 = r7.append(r3)
            java.lang.String r0 = " x "
            java.lang.StringBuilder r7 = r7.append(r0)
            java.lang.StringBuilder r7 = r7.append(r4)
            java.lang.String r0 = ") is out of range. Each dimension must be between 0 and 16777215."
            java.lang.StringBuilder r7 = r7.append(r0)
            java.lang.String r7 = r7.toString()
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r7)
        L37:
            androidx.compose.ui.layout.IntrinsicsMeasureScope$layout$1 r7 = new androidx.compose.ui.layout.IntrinsicsMeasureScope$layout$1
            r7.<init>(r3, r4, r5, r6)
            androidx.compose.ui.layout.MeasureResult r7 = (androidx.compose.ui.layout.MeasureResult) r7
            return r7
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: roundToPx--R2X_6o */
    public int mo366roundToPxR2X_6o(long r2) {
            r1 = this;
            androidx.compose.ui.layout.IntrinsicMeasureScope r0 = r1.$$delegate_0
            int r2 = r0.mo366roundToPxR2X_6o(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: roundToPx-0680j_4 */
    public int mo367roundToPx0680j_4(float r2) {
            r1 = this;
            androidx.compose.ui.layout.IntrinsicMeasureScope r0 = r1.$$delegate_0
            int r2 = r0.mo367roundToPx0680j_4(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toDp-GaN1DYA */
    public float mo368toDpGaN1DYA(long r2) {
            r1 = this;
            androidx.compose.ui.layout.IntrinsicMeasureScope r0 = r1.$$delegate_0
            float r2 = r0.mo368toDpGaN1DYA(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    public float mo369toDpu2uoSUM(float r2) {
            r1 = this;
            androidx.compose.ui.layout.IntrinsicMeasureScope r0 = r1.$$delegate_0
            float r2 = r0.mo369toDpu2uoSUM(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    public float mo370toDpu2uoSUM(int r2) {
            r1 = this;
            androidx.compose.ui.layout.IntrinsicMeasureScope r0 = r1.$$delegate_0
            float r2 = r0.mo370toDpu2uoSUM(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDpSize-k-rfVVM */
    public long mo371toDpSizekrfVVM(long r2) {
            r1 = this;
            androidx.compose.ui.layout.IntrinsicMeasureScope r0 = r1.$$delegate_0
            long r2 = r0.mo371toDpSizekrfVVM(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx--R2X_6o */
    public float mo372toPxR2X_6o(long r2) {
            r1 = this;
            androidx.compose.ui.layout.IntrinsicMeasureScope r0 = r1.$$delegate_0
            float r2 = r0.mo372toPxR2X_6o(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx-0680j_4 */
    public float mo373toPx0680j_4(float r2) {
            r1 = this;
            androidx.compose.ui.layout.IntrinsicMeasureScope r0 = r1.$$delegate_0
            float r2 = r0.mo373toPx0680j_4(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    public androidx.compose.ui.geometry.Rect toRect(androidx.compose.ui.unit.DpRect r2) {
            r1 = this;
            androidx.compose.ui.layout.IntrinsicMeasureScope r0 = r1.$$delegate_0
            androidx.compose.ui.geometry.Rect r2 = r0.toRect(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSize-XkaWNTQ */
    public long mo374toSizeXkaWNTQ(long r2) {
            r1 = this;
            androidx.compose.ui.layout.IntrinsicMeasureScope r0 = r1.$$delegate_0
            long r2 = r0.mo374toSizeXkaWNTQ(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toSp-0xMU5do */
    public long mo375toSp0xMU5do(float r3) {
            r2 = this;
            androidx.compose.ui.layout.IntrinsicMeasureScope r0 = r2.$$delegate_0
            long r0 = r0.mo375toSp0xMU5do(r3)
            return r0
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSp-kPz2Gy4 */
    public long mo376toSpkPz2Gy4(float r3) {
            r2 = this;
            androidx.compose.ui.layout.IntrinsicMeasureScope r0 = r2.$$delegate_0
            long r0 = r0.mo376toSpkPz2Gy4(r3)
            return r0
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSp-kPz2Gy4 */
    public long mo377toSpkPz2Gy4(int r3) {
            r2 = this;
            androidx.compose.ui.layout.IntrinsicMeasureScope r0 = r2.$$delegate_0
            long r0 = r0.mo377toSpkPz2Gy4(r3)
            return r0
    }
}
