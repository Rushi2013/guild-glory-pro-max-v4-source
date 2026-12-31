package androidx.compose.material3;
/* compiled from: TabRow.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ&\u0010\u001f\u001a\u00020 *\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016ø\u0001\u0000¢\u0006\u0004\b&\u0010'R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R&\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006("}, d2 = {"Landroidx/compose/material3/TabIndicatorOffsetNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "tabPositionsState", "Landroidx/compose/runtime/State;", "", "Landroidx/compose/material3/TabPosition;", "selectedTabIndex", "", "followContentSize", "", "(Landroidx/compose/runtime/State;IZ)V", "getFollowContentSize", "()Z", "setFollowContentSize", "(Z)V", "initialOffset", "Landroidx/compose/ui/unit/Dp;", "initialWidth", "offsetAnimatable", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "getSelectedTabIndex", "()I", "setSelectedTabIndex", "(I)V", "getTabPositionsState", "()Landroidx/compose/runtime/State;", "setTabPositionsState", "(Landroidx/compose/runtime/State;)V", "widthAnimatable", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TabIndicatorOffsetNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode {
    public static final int $stable = 8;
    private boolean followContentSize;
    private androidx.compose.ui.unit.Dp initialOffset;
    private androidx.compose.ui.unit.Dp initialWidth;
    private androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.Dp, androidx.compose.animation.core.AnimationVector1D> offsetAnimatable;
    private int selectedTabIndex;
    private androidx.compose.runtime.State<? extends java.util.List<androidx.compose.material3.TabPosition>> tabPositionsState;
    private androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.Dp, androidx.compose.animation.core.AnimationVector1D> widthAnimatable;

    static {
            return
    }

    public TabIndicatorOffsetNode(androidx.compose.runtime.State<? extends java.util.List<androidx.compose.material3.TabPosition>> r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.tabPositionsState = r1
            r0.selectedTabIndex = r2
            r0.followContentSize = r3
            return
    }

    public final boolean getFollowContentSize() {
            r1 = this;
            boolean r0 = r1.followContentSize
            return r0
    }

    public final int getSelectedTabIndex() {
            r1 = this;
            int r0 = r1.selectedTabIndex
            return r0
    }

    public final androidx.compose.runtime.State<java.util.List<androidx.compose.material3.TabPosition>> getTabPositionsState() {
            r1 = this;
            androidx.compose.runtime.State<? extends java.util.List<androidx.compose.material3.TabPosition>> r0 = r1.tabPositionsState
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r12, androidx.compose.ui.layout.Measurable r13, long r14) {
            r11 = this;
            androidx.compose.runtime.State<? extends java.util.List<androidx.compose.material3.TabPosition>> r0 = r11.tabPositionsState
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1e
            androidx.compose.material3.TabIndicatorOffsetNode$measure$1 r13 = androidx.compose.material3.TabIndicatorOffsetNode$measure$1.INSTANCE
            r4 = r13
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r12
            androidx.compose.ui.layout.MeasureResult r12 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r12
        L1e:
            boolean r0 = r11.followContentSize
            if (r0 == 0) goto L37
            androidx.compose.runtime.State<? extends java.util.List<androidx.compose.material3.TabPosition>> r0 = r11.tabPositionsState
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            int r1 = r11.selectedTabIndex
            java.lang.Object r0 = r0.get(r1)
            androidx.compose.material3.TabPosition r0 = (androidx.compose.material3.TabPosition) r0
            float r0 = r0.m2262getContentWidthD9Ej5fM()
            goto L4b
        L37:
            androidx.compose.runtime.State<? extends java.util.List<androidx.compose.material3.TabPosition>> r0 = r11.tabPositionsState
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            int r1 = r11.selectedTabIndex
            java.lang.Object r0 = r0.get(r1)
            androidx.compose.material3.TabPosition r0 = (androidx.compose.material3.TabPosition) r0
            float r0 = r0.m2265getWidthD9Ej5fM()
        L4b:
            androidx.compose.ui.unit.Dp r1 = r11.initialWidth
            r2 = 0
            if (r1 == 0) goto L90
            androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.Dp, androidx.compose.animation.core.AnimationVector1D> r1 = r11.widthAnimatable
            if (r1 != 0) goto L6c
            androidx.compose.animation.core.Animatable r1 = new androidx.compose.animation.core.Animatable
            androidx.compose.ui.unit.Dp r4 = r11.initialWidth
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            androidx.compose.ui.unit.Dp$Companion r3 = androidx.compose.ui.unit.Dp.Companion
            androidx.compose.animation.core.TwoWayConverter r5 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r3)
            r8 = 12
            r9 = 0
            r6 = 0
            r7 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r11.widthAnimatable = r1
        L6c:
            java.lang.Object r3 = r1.getTargetValue()
            androidx.compose.ui.unit.Dp r3 = (androidx.compose.ui.unit.Dp) r3
            float r3 = r3.m6313unboximpl()
            boolean r3 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r0, r3)
            if (r3 != 0) goto L96
            kotlinx.coroutines.CoroutineScope r4 = r11.getCoroutineScope()
            androidx.compose.material3.TabIndicatorOffsetNode$measure$2 r3 = new androidx.compose.material3.TabIndicatorOffsetNode$measure$2
            r3.<init>(r1, r0, r2)
            r7 = r3
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
            goto L96
        L90:
            androidx.compose.ui.unit.Dp r1 = androidx.compose.ui.unit.Dp.m6297boximpl(r0)
            r11.initialWidth = r1
        L96:
            androidx.compose.runtime.State<? extends java.util.List<androidx.compose.material3.TabPosition>> r1 = r11.tabPositionsState
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            int r3 = r11.selectedTabIndex
            java.lang.Object r1 = r1.get(r3)
            androidx.compose.material3.TabPosition r1 = (androidx.compose.material3.TabPosition) r1
            float r1 = r1.m2263getLeftD9Ej5fM()
            androidx.compose.ui.unit.Dp r3 = r11.initialOffset
            if (r3 == 0) goto Lee
            androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.Dp, androidx.compose.animation.core.AnimationVector1D> r3 = r11.offsetAnimatable
            if (r3 != 0) goto Lca
            androidx.compose.animation.core.Animatable r3 = new androidx.compose.animation.core.Animatable
            androidx.compose.ui.unit.Dp r5 = r11.initialOffset
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            androidx.compose.ui.unit.Dp$Companion r4 = androidx.compose.ui.unit.Dp.Companion
            androidx.compose.animation.core.TwoWayConverter r6 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r4)
            r9 = 12
            r10 = 0
            r7 = 0
            r8 = 0
            r4 = r3
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r11.offsetAnimatable = r3
        Lca:
            java.lang.Object r4 = r3.getTargetValue()
            androidx.compose.ui.unit.Dp r4 = (androidx.compose.ui.unit.Dp) r4
            float r4 = r4.m6313unboximpl()
            boolean r4 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r4)
            if (r4 != 0) goto Lf4
            kotlinx.coroutines.CoroutineScope r5 = r11.getCoroutineScope()
            androidx.compose.material3.TabIndicatorOffsetNode$measure$3 r4 = new androidx.compose.material3.TabIndicatorOffsetNode$measure$3
            r4.<init>(r3, r1, r2)
            r8 = r4
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r9 = 3
            r10 = 0
            r6 = 0
            r7 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
            goto Lf4
        Lee:
            androidx.compose.ui.unit.Dp r2 = androidx.compose.ui.unit.Dp.m6297boximpl(r1)
            r11.initialOffset = r2
        Lf4:
            androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.Dp, androidx.compose.animation.core.AnimationVector1D> r2 = r11.offsetAnimatable
            if (r2 == 0) goto L102
            java.lang.Object r1 = r2.getValue()
            androidx.compose.ui.unit.Dp r1 = (androidx.compose.ui.unit.Dp) r1
            float r1 = r1.m6313unboximpl()
        L102:
            androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.Dp, androidx.compose.animation.core.AnimationVector1D> r2 = r11.widthAnimatable
            if (r2 == 0) goto L110
            java.lang.Object r0 = r2.getValue()
            androidx.compose.ui.unit.Dp r0 = (androidx.compose.ui.unit.Dp) r0
            float r0 = r0.m6313unboximpl()
        L110:
            int r4 = r12.mo367roundToPx0680j_4(r0)
            int r5 = r12.mo367roundToPx0680j_4(r0)
            r8 = 12
            r9 = 0
            r6 = 0
            r7 = 0
            r2 = r14
            long r14 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r2, r4, r5, r6, r7, r8, r9)
            androidx.compose.ui.layout.Placeable r13 = r13.mo5175measureBRTryo0(r14)
            int r3 = r13.getWidth()
            int r4 = r13.getHeight()
            androidx.compose.material3.TabIndicatorOffsetNode$measure$4 r14 = new androidx.compose.material3.TabIndicatorOffsetNode$measure$4
            r14.<init>(r13, r12, r1)
            r6 = r14
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r7 = 4
            r8 = 0
            r5 = 0
            r2 = r12
            androidx.compose.ui.layout.MeasureResult r12 = androidx.compose.ui.layout.MeasureScope.layout$default(r2, r3, r4, r5, r6, r7, r8)
            return r12
    }

    public final void setFollowContentSize(boolean r1) {
            r0 = this;
            r0.followContentSize = r1
            return
    }

    public final void setSelectedTabIndex(int r1) {
            r0 = this;
            r0.selectedTabIndex = r1
            return
    }

    public final void setTabPositionsState(androidx.compose.runtime.State<? extends java.util.List<androidx.compose.material3.TabPosition>> r1) {
            r0 = this;
            r0.tabPositionsState = r1
            return
    }
}
