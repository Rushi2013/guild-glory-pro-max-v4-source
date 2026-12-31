package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutMeasureScope.kt */
@kotlin.Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007Je\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u00192\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00190\"2\u001b\b\u0002\u0010$\u001a\u0015\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0018\u00010%¢\u0006\u0002\b(2\u0017\u0010)\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020'0%¢\u0006\u0002\b(H\u0096\u0001JH\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u00192\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00190\"2\u0017\u0010)\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020'0%¢\u0006\u0002\b(H\u0096\u0001J(\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010,\u001a\u00020\u00192\u0006\u0010-\u001a\u00020.H\u0016ø\u0001\u0000¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u0019*\u000202H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b3\u00104J\u0017\u00101\u001a\u00020\u0019*\u000205H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b6\u00107J\u0016\u00108\u001a\u000202*\u000205H\u0016ø\u0001\u0000¢\u0006\u0004\b9\u0010:J\u0019\u00108\u001a\u000202*\u00020\tH\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b;\u0010<J\u0019\u00108\u001a\u000202*\u00020\u0019H\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b;\u0010=J\u0016\u0010>\u001a\u00020?*\u00020@H\u0016ø\u0001\u0000¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\t*\u000202H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bD\u0010<J\u0017\u0010C\u001a\u00020\t*\u000205H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bE\u0010:J\r\u0010F\u001a\u00020G*\u00020HH\u0097\u0001J\u0016\u0010I\u001a\u00020@*\u00020?H\u0016ø\u0001\u0000¢\u0006\u0004\bJ\u0010BJ\u0016\u0010K\u001a\u000205*\u000202H\u0016ø\u0001\u0000¢\u0006\u0004\bL\u0010MJ\u0019\u0010K\u001a\u000205*\u00020\tH\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bN\u0010MJ\u0019\u0010K\u001a\u000205*\u00020\u0019H\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bN\u0010OR\u0014\u0010\b\u001a\u00020\t8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u00020\u0014X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R6\u0010\u0017\u001a*\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0018j\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a`\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006P"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScopeImpl;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/layout/MeasureScope;", "itemContentFactory", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory;", "subcomposeMeasureScope", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory;Landroidx/compose/ui/layout/SubcomposeMeasureScope;)V", "density", "", "getDensity", "()F", "fontScale", "getFontScale", "isLookingAhead", "", "()Z", "itemProvider", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "placeablesCache", "Ljava/util/HashMap;", "", "", "Landroidx/compose/ui/layout/Placeable;", "Lkotlin/collections/HashMap;", "layout", "Landroidx/compose/ui/layout/MeasureResult;", "width", "height", "alignmentLines", "", "Landroidx/compose/ui/layout/AlignmentLine;", "rulers", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/RulerScope;", "", "Lkotlin/ExtensionFunctionType;", "placementBlock", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "measure", "index", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-0kLqBqw", "(IJ)Ljava/util/List;", "roundToPx", "Landroidx/compose/ui/unit/Dp;", "roundToPx-0680j_4", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "roundToPx--R2X_6o", "(J)I", "toDp", "toDp-GaN1DYA", "(J)F", "toDp-u2uoSUM", "(F)F", "(I)F", "toDpSize", "Landroidx/compose/ui/unit/DpSize;", "Landroidx/compose/ui/geometry/Size;", "toDpSize-k-rfVVM", "(J)J", "toPx", "toPx-0680j_4", "toPx--R2X_6o", "toRect", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/unit/DpRect;", "toSize", "toSize-XkaWNTQ", "toSp", "toSp-0xMU5do", "(F)J", "toSp-kPz2Gy4", "(I)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutMeasureScopeImpl implements androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.layout.MeasureScope {
    public static final int $stable = 0;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory itemContentFactory;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider itemProvider;
    private final java.util.HashMap<java.lang.Integer, java.util.List<androidx.compose.ui.layout.Placeable>> placeablesCache;
    private final androidx.compose.ui.layout.SubcomposeMeasureScope subcomposeMeasureScope;

    static {
            return
    }

    public LazyLayoutMeasureScopeImpl(androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory r1, androidx.compose.ui.layout.SubcomposeMeasureScope r2) {
            r0 = this;
            r0.<init>()
            r0.itemContentFactory = r1
            r0.subcomposeMeasureScope = r2
            kotlin.jvm.functions.Function0 r1 = r1.getItemProvider()
            java.lang.Object r1 = r1.invoke()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r1 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider) r1
            r0.itemProvider = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.placeablesCache = r1
            return
    }

    @Override // androidx.compose.ui.unit.Density
    public float getDensity() {
            r1 = this;
            androidx.compose.ui.layout.SubcomposeMeasureScope r0 = r1.subcomposeMeasureScope
            float r0 = r0.getDensity()
            return r0
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
            r1 = this;
            androidx.compose.ui.layout.SubcomposeMeasureScope r0 = r1.subcomposeMeasureScope
            float r0 = r0.getFontScale()
            return r0
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
            r1 = this;
            androidx.compose.ui.layout.SubcomposeMeasureScope r0 = r1.subcomposeMeasureScope
            androidx.compose.ui.unit.LayoutDirection r0 = r0.getLayoutDirection()
            return r0
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public boolean isLookingAhead() {
            r1 = this;
            androidx.compose.ui.layout.SubcomposeMeasureScope r0 = r1.subcomposeMeasureScope
            boolean r0 = r0.isLookingAhead()
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureScope
    public androidx.compose.ui.layout.MeasureResult layout(int r2, int r3, java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit> r5) {
            r1 = this;
            androidx.compose.ui.layout.SubcomposeMeasureScope r0 = r1.subcomposeMeasureScope
            androidx.compose.ui.layout.MeasureResult r2 = r0.layout(r2, r3, r4, r5)
            return r2
    }

    @Override // androidx.compose.ui.layout.MeasureScope
    public androidx.compose.ui.layout.MeasureResult layout(int r7, int r8, java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r9, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.RulerScope, kotlin.Unit> r10, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit> r11) {
            r6 = this;
            androidx.compose.ui.layout.SubcomposeMeasureScope r0 = r6.subcomposeMeasureScope
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            androidx.compose.ui.layout.MeasureResult r7 = r0.layout(r1, r2, r3, r4, r5)
            return r7
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope
    /* renamed from: measure-0kLqBqw */
    public java.util.List<androidx.compose.ui.layout.Placeable> mo852measure0kLqBqw(int r6, long r7) {
            r5 = this;
            java.util.HashMap<java.lang.Integer, java.util.List<androidx.compose.ui.layout.Placeable>> r0 = r5.placeablesCache
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            java.lang.Object r0 = r0.get(r1)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto Lf
            goto L51
        Lf:
            androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r0 = r5.itemProvider
            java.lang.Object r0 = r0.getKey(r6)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r1 = r5.itemProvider
            java.lang.Object r1 = r1.getContentType(r6)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory r2 = r5.itemContentFactory
            kotlin.jvm.functions.Function2 r1 = r2.getContent(r6, r0, r1)
            androidx.compose.ui.layout.SubcomposeMeasureScope r2 = r5.subcomposeMeasureScope
            java.util.List r0 = r2.subcompose(r0, r1)
            int r1 = r0.size()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r1)
            r3 = 0
        L31:
            if (r3 >= r1) goto L43
            java.lang.Object r4 = r0.get(r3)
            androidx.compose.ui.layout.Measurable r4 = (androidx.compose.ui.layout.Measurable) r4
            androidx.compose.ui.layout.Placeable r4 = r4.mo5175measureBRTryo0(r7)
            r2.add(r4)
            int r3 = r3 + 1
            goto L31
        L43:
            r0 = r2
            java.util.List r0 = (java.util.List) r0
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.util.HashMap<java.lang.Integer, java.util.List<androidx.compose.ui.layout.Placeable>> r7 = r5.placeablesCache
            java.util.Map r7 = (java.util.Map) r7
            r7.put(r6, r0)
        L51:
            return r0
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: roundToPx--R2X_6o */
    public int mo366roundToPxR2X_6o(long r2) {
            r1 = this;
            androidx.compose.ui.layout.SubcomposeMeasureScope r0 = r1.subcomposeMeasureScope
            int r2 = r0.mo366roundToPxR2X_6o(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: roundToPx-0680j_4 */
    public int mo367roundToPx0680j_4(float r2) {
            r1 = this;
            androidx.compose.ui.layout.SubcomposeMeasureScope r0 = r1.subcomposeMeasureScope
            int r2 = r0.mo367roundToPx0680j_4(r2)
            return r2
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.FontScaling
    /* renamed from: toDp-GaN1DYA */
    public float mo368toDpGaN1DYA(long r2) {
            r1 = this;
            androidx.compose.ui.layout.SubcomposeMeasureScope r0 = r1.subcomposeMeasureScope
            float r2 = r0.mo368toDpGaN1DYA(r2)
            return r2
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    public float mo369toDpu2uoSUM(float r2) {
            r1 = this;
            androidx.compose.ui.layout.SubcomposeMeasureScope r0 = r1.subcomposeMeasureScope
            float r2 = r0.mo369toDpu2uoSUM(r2)
            return r2
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    public float mo370toDpu2uoSUM(int r2) {
            r1 = this;
            androidx.compose.ui.layout.SubcomposeMeasureScope r0 = r1.subcomposeMeasureScope
            float r2 = r0.mo370toDpu2uoSUM(r2)
            return r2
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Density
    /* renamed from: toDpSize-k-rfVVM */
    public long mo371toDpSizekrfVVM(long r2) {
            r1 = this;
            androidx.compose.ui.layout.SubcomposeMeasureScope r0 = r1.subcomposeMeasureScope
            long r2 = r0.mo371toDpSizekrfVVM(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx--R2X_6o */
    public float mo372toPxR2X_6o(long r2) {
            r1 = this;
            androidx.compose.ui.layout.SubcomposeMeasureScope r0 = r1.subcomposeMeasureScope
            float r2 = r0.mo372toPxR2X_6o(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx-0680j_4 */
    public float mo373toPx0680j_4(float r2) {
            r1 = this;
            androidx.compose.ui.layout.SubcomposeMeasureScope r0 = r1.subcomposeMeasureScope
            float r2 = r0.mo373toPx0680j_4(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    public androidx.compose.ui.geometry.Rect toRect(androidx.compose.ui.unit.DpRect r2) {
            r1 = this;
            androidx.compose.ui.layout.SubcomposeMeasureScope r0 = r1.subcomposeMeasureScope
            androidx.compose.ui.geometry.Rect r2 = r0.toRect(r2)
            return r2
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Density
    /* renamed from: toSize-XkaWNTQ */
    public long mo374toSizeXkaWNTQ(long r2) {
            r1 = this;
            androidx.compose.ui.layout.SubcomposeMeasureScope r0 = r1.subcomposeMeasureScope
            long r2 = r0.mo374toSizeXkaWNTQ(r2)
            return r2
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.FontScaling
    /* renamed from: toSp-0xMU5do */
    public long mo375toSp0xMU5do(float r3) {
            r2 = this;
            androidx.compose.ui.layout.SubcomposeMeasureScope r0 = r2.subcomposeMeasureScope
            long r0 = r0.mo375toSp0xMU5do(r3)
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Density
    /* renamed from: toSp-kPz2Gy4 */
    public long mo376toSpkPz2Gy4(float r3) {
            r2 = this;
            androidx.compose.ui.layout.SubcomposeMeasureScope r0 = r2.subcomposeMeasureScope
            long r0 = r0.mo376toSpkPz2Gy4(r3)
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Density
    /* renamed from: toSp-kPz2Gy4 */
    public long mo377toSpkPz2Gy4(int r3) {
            r2 = this;
            androidx.compose.ui.layout.SubcomposeMeasureScope r0 = r2.subcomposeMeasureScope
            long r0 = r0.mo377toSpkPz2Gy4(r3)
            return r0
    }
}
