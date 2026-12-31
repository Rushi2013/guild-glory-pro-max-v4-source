package androidx.compose.material3;
/* compiled from: Switch.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0006\u0010\u001c\u001a\u00020\u001bJ&\u0010\u001d\u001a\u00020\u001e*\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016ø\u0001\u0000¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, d2 = {"Landroidx/compose/material3/ThumbNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "checked", "", "(Landroidx/compose/foundation/interaction/InteractionSource;Z)V", "getChecked", "()Z", "setChecked", "(Z)V", "initialOffset", "", "initialSize", "getInteractionSource", "()Landroidx/compose/foundation/interaction/InteractionSource;", "setInteractionSource", "(Landroidx/compose/foundation/interaction/InteractionSource;)V", "isPressed", "offsetAnim", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "shouldAutoInvalidate", "getShouldAutoInvalidate", "sizeAnim", "onAttach", "", "update", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ThumbNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode {
    private boolean checked;
    private float initialOffset;
    private float initialSize;
    private androidx.compose.foundation.interaction.InteractionSource interactionSource;
    private boolean isPressed;
    private androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> offsetAnim;
    private androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> sizeAnim;

    public ThumbNode(androidx.compose.foundation.interaction.InteractionSource r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.interactionSource = r1
            r0.checked = r2
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.initialOffset = r1
            r0.initialSize = r1
            return
    }

    public static final /* synthetic */ androidx.compose.animation.core.Animatable access$getOffsetAnim$p(androidx.compose.material3.ThumbNode r0) {
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r0.offsetAnim
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.Animatable access$getSizeAnim$p(androidx.compose.material3.ThumbNode r0) {
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r0.sizeAnim
            return r0
    }

    public static final /* synthetic */ boolean access$isPressed$p(androidx.compose.material3.ThumbNode r0) {
            boolean r0 = r0.isPressed
            return r0
    }

    public static final /* synthetic */ void access$setPressed$p(androidx.compose.material3.ThumbNode r0, boolean r1) {
            r0.isPressed = r1
            return
    }

    public final boolean getChecked() {
            r1 = this;
            boolean r0 = r1.checked
            return r0
    }

    public final androidx.compose.foundation.interaction.InteractionSource getInteractionSource() {
            r1 = this;
            androidx.compose.foundation.interaction.InteractionSource r0 = r1.interactionSource
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r10, androidx.compose.ui.layout.Measurable r11, long r12) {
            r9 = this;
            int r0 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r12)
            int r0 = r11.maxIntrinsicHeight(r0)
            if (r0 == 0) goto L16
            int r12 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r12)
            int r12 = r11.maxIntrinsicWidth(r12)
            if (r12 == 0) goto L16
            r12 = 1
            goto L17
        L16:
            r12 = 0
        L17:
            boolean r13 = r9.isPressed
            if (r13 == 0) goto L22
            androidx.compose.material3.tokens.SwitchTokens r12 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r12 = r12.m3199getPressedHandleWidthD9Ej5fM()
            goto L32
        L22:
            if (r12 != 0) goto L2e
            boolean r12 = r9.checked
            if (r12 == 0) goto L29
            goto L2e
        L29:
            float r12 = androidx.compose.material3.SwitchKt.getUncheckedThumbDiameter()
            goto L32
        L2e:
            float r12 = androidx.compose.material3.SwitchKt.getThumbDiameter()
        L32:
            float r12 = r10.mo373toPx0680j_4(r12)
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r13 = r9.sizeAnim
            if (r13 == 0) goto L45
            java.lang.Object r13 = r13.getValue()
            java.lang.Number r13 = (java.lang.Number) r13
            float r13 = r13.floatValue()
            goto L46
        L45:
            r13 = r12
        L46:
            int r2 = (int) r13
            androidx.compose.ui.unit.Constraints$Companion r13 = androidx.compose.ui.unit.Constraints.Companion
            long r0 = r13.m6262fixedJhjzzOo(r2, r2)
            androidx.compose.ui.layout.Placeable r11 = r11.mo5175measureBRTryo0(r0)
            float r13 = androidx.compose.material3.SwitchKt.access$getSwitchHeight$p()
            float r0 = r10.mo369toDpu2uoSUM(r12)
            float r13 = r13 - r0
            float r13 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r13)
            r0 = 1073741824(0x40000000, float:2.0)
            float r13 = r13 / r0
            float r13 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r13)
            float r13 = r10.mo373toPx0680j_4(r13)
            float r0 = androidx.compose.material3.SwitchKt.access$getSwitchWidth$p()
            float r1 = androidx.compose.material3.SwitchKt.getThumbDiameter()
            float r0 = r0 - r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r1 = androidx.compose.material3.SwitchKt.access$getThumbPadding$p()
            float r0 = r0 - r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r0 = r10.mo373toPx0680j_4(r0)
            boolean r1 = r9.isPressed
            if (r1 == 0) goto L98
            boolean r3 = r9.checked
            if (r3 == 0) goto L98
            androidx.compose.material3.tokens.SwitchTokens r13 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r13 = r13.m3205getTrackOutlineWidthD9Ej5fM()
            float r13 = r10.mo373toPx0680j_4(r13)
            float r13 = r0 - r13
            goto Lae
        L98:
            if (r1 == 0) goto La9
            boolean r1 = r9.checked
            if (r1 != 0) goto La9
            androidx.compose.material3.tokens.SwitchTokens r13 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r13 = r13.m3205getTrackOutlineWidthD9Ej5fM()
            float r13 = r10.mo373toPx0680j_4(r13)
            goto Lae
        La9:
            boolean r1 = r9.checked
            if (r1 == 0) goto Lae
            r13 = r0
        Lae:
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r9.sizeAnim
            r1 = 0
            if (r0 == 0) goto Lba
            java.lang.Object r0 = r0.getTargetValue()
            java.lang.Float r0 = (java.lang.Float) r0
            goto Lbb
        Lba:
            r0 = r1
        Lbb:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r12)
            if (r0 != 0) goto Ld4
            kotlinx.coroutines.CoroutineScope r3 = r9.getCoroutineScope()
            androidx.compose.material3.ThumbNode$measure$1 r0 = new androidx.compose.material3.ThumbNode$measure$1
            r0.<init>(r9, r12, r1)
            r6 = r0
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
        Ld4:
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r9.offsetAnim
            if (r0 == 0) goto Ldf
            java.lang.Object r0 = r0.getTargetValue()
            java.lang.Float r0 = (java.lang.Float) r0
            goto Le0
        Ldf:
            r0 = r1
        Le0:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r13)
            if (r0 != 0) goto Lf9
            kotlinx.coroutines.CoroutineScope r3 = r9.getCoroutineScope()
            androidx.compose.material3.ThumbNode$measure$2 r0 = new androidx.compose.material3.ThumbNode$measure$2
            r0.<init>(r9, r13, r1)
            r6 = r0
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
        Lf9:
            float r0 = r9.initialSize
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L10d
            float r0 = r9.initialOffset
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L10d
            r9.initialSize = r12
            r9.initialOffset = r13
        L10d:
            androidx.compose.material3.ThumbNode$measure$3 r12 = new androidx.compose.material3.ThumbNode$measure$3
            r12.<init>(r11, r9, r13)
            r4 = r12
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r10
            r1 = r2
            androidx.compose.ui.layout.MeasureResult r10 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r10
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r6 = this;
            kotlinx.coroutines.CoroutineScope r0 = r6.getCoroutineScope()
            androidx.compose.material3.ThumbNode$onAttach$1 r1 = new androidx.compose.material3.ThumbNode$onAttach$1
            r2 = 0
            r1.<init>(r6, r2)
            r3 = r1
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = 3
            r5 = 0
            r1 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            return
    }

    public final void setChecked(boolean r1) {
            r0 = this;
            r0.checked = r1
            return
    }

    public final void setInteractionSource(androidx.compose.foundation.interaction.InteractionSource r1) {
            r0 = this;
            r0.interactionSource = r1
            return
    }

    public final void update() {
            r4 = this;
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r4.sizeAnim
            r1 = 0
            r2 = 2
            r3 = 0
            if (r0 != 0) goto L17
            float r0 = r4.initialSize
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L17
            float r0 = r4.initialSize
            androidx.compose.animation.core.Animatable r0 = androidx.compose.animation.core.AnimatableKt.Animatable$default(r0, r3, r2, r1)
            r4.sizeAnim = r0
        L17:
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r4.offsetAnim
            if (r0 != 0) goto L2b
            float r0 = r4.initialOffset
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L2b
            float r0 = r4.initialOffset
            androidx.compose.animation.core.Animatable r0 = androidx.compose.animation.core.AnimatableKt.Animatable$default(r0, r3, r2, r1)
            r4.offsetAnim = r0
        L2b:
            return
    }
}
