package androidx.compose.foundation.layout;
/* compiled from: AspectRatio.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\u0010\u001a\u00020\u0011*\u00020\u0012H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0015\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0016H\u0016J\u001c\u0010\u001b\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0016H\u0016J&\u0010\u001d\u001a\u00020\u001e*\u00020\u001f2\u0006\u0010\u0018\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u001c\u0010$\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0016H\u0016J\u001c\u0010%\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0016H\u0016J \u0010&\u001a\u00020\u0011*\u00020\u00122\b\b\u0002\u0010'\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b(\u0010)J \u0010*\u001a\u00020\u0011*\u00020\u00122\b\b\u0002\u0010'\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b+\u0010)J \u0010,\u001a\u00020\u0011*\u00020\u00122\b\b\u0002\u0010'\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010)J \u0010.\u001a\u00020\u0011*\u00020\u00122\b\b\u0002\u0010'\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b/\u0010)R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00060"}, d2 = {"Landroidx/compose/foundation/layout/AspectRatioNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "aspectRatio", "", "matchHeightConstraintsFirst", "", "(FZ)V", "getAspectRatio", "()F", "setAspectRatio", "(F)V", "getMatchHeightConstraintsFirst", "()Z", "setMatchHeightConstraintsFirst", "(Z)V", "findSize", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/unit/Constraints;", "findSize-ToXhtMw", "(J)J", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "tryMaxHeight", "enforceConstraints", "tryMaxHeight-JN-0ABg", "(JZ)J", "tryMaxWidth", "tryMaxWidth-JN-0ABg", "tryMinHeight", "tryMinHeight-JN-0ABg", "tryMinWidth", "tryMinWidth-JN-0ABg", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AspectRatioNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode {
    private float aspectRatio;
    private boolean matchHeightConstraintsFirst;

    public AspectRatioNode(float r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.aspectRatio = r1
            r0.matchHeightConstraintsFirst = r2
            return
    }

    /* renamed from: findSize-ToXhtMw  reason: not valid java name */
    private final long m578findSizeToXhtMw(long r11) {
            r10 = this;
            boolean r0 = r10.matchHeightConstraintsFirst
            r1 = 0
            if (r0 != 0) goto La1
            r6 = 1
            r7 = 0
            r5 = 0
            r2 = r10
            r3 = r11
            long r2 = m582tryMaxWidthJN0ABg$default(r2, r3, r5, r6, r7)
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r0.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r4)
            if (r0 != 0) goto L1b
            return r2
        L1b:
            r8 = 1
            r9 = 0
            r7 = 0
            r4 = r10
            r5 = r11
            long r2 = m580tryMaxHeightJN0ABg$default(r4, r5, r7, r8, r9)
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r0.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r4)
            if (r0 != 0) goto L31
            return r2
        L31:
            r8 = 1
            r9 = 0
            r7 = 0
            r4 = r10
            r5 = r11
            long r2 = m586tryMinWidthJN0ABg$default(r4, r5, r7, r8, r9)
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r0.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r4)
            if (r0 != 0) goto L47
            return r2
        L47:
            r8 = 1
            r9 = 0
            r7 = 0
            r4 = r10
            r5 = r11
            long r2 = m584tryMinHeightJN0ABg$default(r4, r5, r7, r8, r9)
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r0.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r4)
            if (r0 != 0) goto L5d
            return r2
        L5d:
            long r2 = r10.m581tryMaxWidthJN0ABg(r11, r1)
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r0.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r4)
            if (r0 != 0) goto L6e
            return r2
        L6e:
            long r2 = r10.m579tryMaxHeightJN0ABg(r11, r1)
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r0.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r4)
            if (r0 != 0) goto L7f
            return r2
        L7f:
            long r2 = r10.m585tryMinWidthJN0ABg(r11, r1)
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r0.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r4)
            if (r0 != 0) goto L90
            return r2
        L90:
            long r11 = r10.m583tryMinHeightJN0ABg(r11, r1)
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r0 = r0.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r11, r0)
            if (r0 != 0) goto L13d
            return r11
        La1:
            r6 = 1
            r7 = 0
            r5 = 0
            r2 = r10
            r3 = r11
            long r2 = m580tryMaxHeightJN0ABg$default(r2, r3, r5, r6, r7)
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r0.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r4)
            if (r0 != 0) goto Lb7
            return r2
        Lb7:
            r8 = 1
            r9 = 0
            r7 = 0
            r4 = r10
            r5 = r11
            long r2 = m582tryMaxWidthJN0ABg$default(r4, r5, r7, r8, r9)
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r0.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r4)
            if (r0 != 0) goto Lcd
            return r2
        Lcd:
            r8 = 1
            r9 = 0
            r7 = 0
            r4 = r10
            r5 = r11
            long r2 = m584tryMinHeightJN0ABg$default(r4, r5, r7, r8, r9)
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r0.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r4)
            if (r0 != 0) goto Le3
            return r2
        Le3:
            r8 = 1
            r9 = 0
            r7 = 0
            r4 = r10
            r5 = r11
            long r2 = m586tryMinWidthJN0ABg$default(r4, r5, r7, r8, r9)
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r0.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r4)
            if (r0 != 0) goto Lf9
            return r2
        Lf9:
            long r2 = r10.m579tryMaxHeightJN0ABg(r11, r1)
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r0.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r4)
            if (r0 != 0) goto L10a
            return r2
        L10a:
            long r2 = r10.m581tryMaxWidthJN0ABg(r11, r1)
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r0.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r4)
            if (r0 != 0) goto L11b
            return r2
        L11b:
            long r2 = r10.m583tryMinHeightJN0ABg(r11, r1)
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r0.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r4)
            if (r0 != 0) goto L12c
            return r2
        L12c:
            long r11 = r10.m585tryMinWidthJN0ABg(r11, r1)
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r0 = r0.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r11, r0)
            if (r0 != 0) goto L13d
            return r11
        L13d:
            androidx.compose.ui.unit.IntSize$Companion r11 = androidx.compose.ui.unit.IntSize.Companion
            long r11 = r11.m6474getZeroYbymL2g()
            return r11
    }

    /* renamed from: tryMaxHeight-JN-0ABg  reason: not valid java name */
    private final long m579tryMaxHeightJN0ABg(long r4, boolean r6) {
            r3 = this;
            int r0 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r4)
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == r1) goto L20
            float r1 = (float) r0
            float r2 = r3.aspectRatio
            float r1 = r1 * r2
            int r1 = java.lang.Math.round(r1)
            if (r1 <= 0) goto L20
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r1, r0)
            if (r6 == 0) goto L1f
            boolean r4 = androidx.compose.ui.unit.ConstraintsKt.m6270isSatisfiedBy4WqzIAM(r4, r0)
            if (r4 == 0) goto L20
        L1f:
            return r0
        L20:
            androidx.compose.ui.unit.IntSize$Companion r4 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r4.m6474getZeroYbymL2g()
            return r4
    }

    /* renamed from: tryMaxHeight-JN-0ABg$default  reason: not valid java name */
    static /* synthetic */ long m580tryMaxHeightJN0ABg$default(androidx.compose.foundation.layout.AspectRatioNode r0, long r1, boolean r3, int r4, java.lang.Object r5) {
            r5 = 1
            r4 = r4 & r5
            if (r4 == 0) goto L5
            r3 = r5
        L5:
            long r0 = r0.m579tryMaxHeightJN0ABg(r1, r3)
            return r0
    }

    /* renamed from: tryMaxWidth-JN-0ABg  reason: not valid java name */
    private final long m581tryMaxWidthJN0ABg(long r4, boolean r6) {
            r3 = this;
            int r0 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r4)
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == r1) goto L20
            float r1 = (float) r0
            float r2 = r3.aspectRatio
            float r1 = r1 / r2
            int r1 = java.lang.Math.round(r1)
            if (r1 <= 0) goto L20
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r1)
            if (r6 == 0) goto L1f
            boolean r4 = androidx.compose.ui.unit.ConstraintsKt.m6270isSatisfiedBy4WqzIAM(r4, r0)
            if (r4 == 0) goto L20
        L1f:
            return r0
        L20:
            androidx.compose.ui.unit.IntSize$Companion r4 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r4.m6474getZeroYbymL2g()
            return r4
    }

    /* renamed from: tryMaxWidth-JN-0ABg$default  reason: not valid java name */
    static /* synthetic */ long m582tryMaxWidthJN0ABg$default(androidx.compose.foundation.layout.AspectRatioNode r0, long r1, boolean r3, int r4, java.lang.Object r5) {
            r5 = 1
            r4 = r4 & r5
            if (r4 == 0) goto L5
            r3 = r5
        L5:
            long r0 = r0.m581tryMaxWidthJN0ABg(r1, r3)
            return r0
    }

    /* renamed from: tryMinHeight-JN-0ABg  reason: not valid java name */
    private final long m583tryMinHeightJN0ABg(long r4, boolean r6) {
            r3 = this;
            int r0 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r4)
            float r1 = (float) r0
            float r2 = r3.aspectRatio
            float r1 = r1 * r2
            int r1 = java.lang.Math.round(r1)
            if (r1 <= 0) goto L1b
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r1, r0)
            if (r6 == 0) goto L1a
            boolean r4 = androidx.compose.ui.unit.ConstraintsKt.m6270isSatisfiedBy4WqzIAM(r4, r0)
            if (r4 == 0) goto L1b
        L1a:
            return r0
        L1b:
            androidx.compose.ui.unit.IntSize$Companion r4 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r4.m6474getZeroYbymL2g()
            return r4
    }

    /* renamed from: tryMinHeight-JN-0ABg$default  reason: not valid java name */
    static /* synthetic */ long m584tryMinHeightJN0ABg$default(androidx.compose.foundation.layout.AspectRatioNode r0, long r1, boolean r3, int r4, java.lang.Object r5) {
            r5 = 1
            r4 = r4 & r5
            if (r4 == 0) goto L5
            r3 = r5
        L5:
            long r0 = r0.m583tryMinHeightJN0ABg(r1, r3)
            return r0
    }

    /* renamed from: tryMinWidth-JN-0ABg  reason: not valid java name */
    private final long m585tryMinWidthJN0ABg(long r4, boolean r6) {
            r3 = this;
            int r0 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r4)
            float r1 = (float) r0
            float r2 = r3.aspectRatio
            float r1 = r1 / r2
            int r1 = java.lang.Math.round(r1)
            if (r1 <= 0) goto L1b
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r1)
            if (r6 == 0) goto L1a
            boolean r4 = androidx.compose.ui.unit.ConstraintsKt.m6270isSatisfiedBy4WqzIAM(r4, r0)
            if (r4 == 0) goto L1b
        L1a:
            return r0
        L1b:
            androidx.compose.ui.unit.IntSize$Companion r4 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = r4.m6474getZeroYbymL2g()
            return r4
    }

    /* renamed from: tryMinWidth-JN-0ABg$default  reason: not valid java name */
    static /* synthetic */ long m586tryMinWidthJN0ABg$default(androidx.compose.foundation.layout.AspectRatioNode r0, long r1, boolean r3, int r4, java.lang.Object r5) {
            r5 = 1
            r4 = r4 & r5
            if (r4 == 0) goto L5
            r3 = r5
        L5:
            long r0 = r0.m585tryMinWidthJN0ABg(r1, r3)
            return r0
    }

    public final float getAspectRatio() {
            r1 = this;
            float r0 = r1.aspectRatio
            return r0
    }

    public final boolean getMatchHeightConstraintsFirst() {
            r1 = this;
            boolean r0 = r1.matchHeightConstraintsFirst
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == r1) goto Le
            float r1 = (float) r3
            float r2 = r0.aspectRatio
            float r1 = r1 / r2
            int r1 = java.lang.Math.round(r1)
            goto L12
        Le:
            int r1 = r2.maxIntrinsicHeight(r3)
        L12:
            return r1
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == r1) goto Le
            float r1 = (float) r3
            float r2 = r0.aspectRatio
            float r1 = r1 * r2
            int r1 = java.lang.Math.round(r1)
            goto L12
        Le:
            int r1 = r2.maxIntrinsicWidth(r3)
        L12:
            return r1
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r8, androidx.compose.ui.layout.Measurable r9, long r10) {
            r7 = this;
            long r0 = r7.m578findSizeToXhtMw(r10)
            androidx.compose.ui.unit.IntSize$Companion r2 = androidx.compose.ui.unit.IntSize.Companion
            long r2 = r2.m6474getZeroYbymL2g()
            boolean r2 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r0, r2)
            if (r2 != 0) goto L1e
            androidx.compose.ui.unit.Constraints$Companion r10 = androidx.compose.ui.unit.Constraints.Companion
            int r11 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
            int r0 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
            long r10 = r10.m6262fixedJhjzzOo(r11, r0)
        L1e:
            androidx.compose.ui.layout.Placeable r9 = r9.mo5175measureBRTryo0(r10)
            int r1 = r9.getWidth()
            int r2 = r9.getHeight()
            androidx.compose.foundation.layout.AspectRatioNode$measure$1 r10 = new androidx.compose.foundation.layout.AspectRatioNode$measure$1
            r10.<init>(r9)
            r4 = r10
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r8
            androidx.compose.ui.layout.MeasureResult r8 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r8
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == r1) goto Le
            float r1 = (float) r3
            float r2 = r0.aspectRatio
            float r1 = r1 / r2
            int r1 = java.lang.Math.round(r1)
            goto L12
        Le:
            int r1 = r2.minIntrinsicHeight(r3)
        L12:
            return r1
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == r1) goto Le
            float r1 = (float) r3
            float r2 = r0.aspectRatio
            float r1 = r1 * r2
            int r1 = java.lang.Math.round(r1)
            goto L12
        Le:
            int r1 = r2.minIntrinsicWidth(r3)
        L12:
            return r1
    }

    public final void setAspectRatio(float r1) {
            r0 = this;
            r0.aspectRatio = r1
            return
    }

    public final void setMatchHeightConstraintsFirst(boolean r1) {
            r0 = this;
            r0.matchHeightConstraintsFirst = r1
            return
    }
}
