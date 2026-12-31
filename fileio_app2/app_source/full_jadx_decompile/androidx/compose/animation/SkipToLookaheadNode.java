package androidx.compose.animation;
/* compiled from: SharedTransitionScope.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ&\u0010\u001a\u001a\u00020\u001b*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b \u0010!R7\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u0005\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R/\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, d2 = {"Landroidx/compose/animation/SkipToLookaheadNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "scaleToBounds", "Landroidx/compose/animation/ScaleToBoundsImpl;", "isEnabled", "Lkotlin/Function0;", "", "(Landroidx/compose/animation/ScaleToBoundsImpl;Lkotlin/jvm/functions/Function0;)V", "<set-?>", "()Lkotlin/jvm/functions/Function0;", "setEnabled", "(Lkotlin/jvm/functions/Function0;)V", "isEnabled$delegate", "Landroidx/compose/runtime/MutableState;", "lookaheadConstraints", "Landroidx/compose/ui/unit/Constraints;", "getLookaheadConstraints-DWUhwKw", "()Landroidx/compose/ui/unit/Constraints;", "setLookaheadConstraints-_Sx5XlM", "(Landroidx/compose/ui/unit/Constraints;)V", "getScaleToBounds", "()Landroidx/compose/animation/ScaleToBoundsImpl;", "setScaleToBounds", "(Landroidx/compose/animation/ScaleToBoundsImpl;)V", "scaleToBounds$delegate", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SkipToLookaheadNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode {
    private final androidx.compose.runtime.MutableState isEnabled$delegate;
    private androidx.compose.ui.unit.Constraints lookaheadConstraints;
    private final androidx.compose.runtime.MutableState scaleToBounds$delegate;

    public SkipToLookaheadNode(androidx.compose.animation.ScaleToBoundsImpl r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r1 = 2
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r0, r1, r0)
            r2.scaleToBounds$delegate = r3
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r0, r1, r0)
            r2.isEnabled$delegate = r3
            return
    }

    /* renamed from: getLookaheadConstraints-DWUhwKw  reason: not valid java name */
    public final androidx.compose.ui.unit.Constraints m124getLookaheadConstraintsDWUhwKw() {
            r1 = this;
            androidx.compose.ui.unit.Constraints r0 = r1.lookaheadConstraints
            return r0
    }

    public final androidx.compose.animation.ScaleToBoundsImpl getScaleToBounds() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.scaleToBounds$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.animation.ScaleToBoundsImpl r0 = (androidx.compose.animation.ScaleToBoundsImpl) r0
            return r0
    }

    public final kotlin.jvm.functions.Function0<java.lang.Boolean> isEnabled() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isEnabled$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r17, androidx.compose.ui.layout.Measurable r18, long r19) {
            r16 = this;
            r8 = r16
            boolean r0 = r17.isLookingAhead()
            if (r0 == 0) goto Le
            androidx.compose.ui.unit.Constraints r0 = androidx.compose.ui.unit.Constraints.m6240boximpl(r19)
            r8.lookaheadConstraints = r0
        Le:
            androidx.compose.ui.unit.Constraints r0 = r8.lookaheadConstraints
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            long r0 = r0.m6258unboximpl()
            r2 = r18
            androidx.compose.ui.layout.Placeable r2 = r2.mo5175measureBRTryo0(r0)
            int r0 = r2.getWidth()
            int r1 = r2.getHeight()
            long r3 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r1)
            r0 = r19
            long r5 = androidx.compose.ui.unit.ConstraintsKt.m6266constrain4WqzIAM(r0, r3)
            int r10 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r5)
            int r11 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r5)
            androidx.compose.animation.SkipToLookaheadNode$measure$1 r9 = new androidx.compose.animation.SkipToLookaheadNode$measure$1
            r0 = r9
            r1 = r16
            r7 = r17
            r0.<init>(r1, r2, r3, r5, r7)
            r13 = r9
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r14 = 4
            r15 = 0
            r12 = 0
            r9 = r17
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r9, r10, r11, r12, r13, r14, r15)
            return r0
    }

    public final void setEnabled(kotlin.jvm.functions.Function0<java.lang.Boolean> r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isEnabled$delegate
            r0.setValue(r2)
            return
    }

    /* renamed from: setLookaheadConstraints-_Sx5XlM  reason: not valid java name */
    public final void m125setLookaheadConstraints_Sx5XlM(androidx.compose.ui.unit.Constraints r1) {
            r0 = this;
            r0.lookaheadConstraints = r1
            return
    }

    public final void setScaleToBounds(androidx.compose.animation.ScaleToBoundsImpl r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.scaleToBounds$delegate
            r0.setValue(r2)
            return
    }
}
