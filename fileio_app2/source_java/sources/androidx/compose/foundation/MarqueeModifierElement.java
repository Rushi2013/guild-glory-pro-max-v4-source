package androidx.compose.foundation;
/* compiled from: BasicMarquee.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\t\u0010\u0010\u001a\u00020\u0004HÂ\u0003J\u0016\u0010\u0011\u001a\u00020\u0006HÂ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0014\u001a\u00020\u0004HÂ\u0003J\t\u0010\u0015\u001a\u00020\u0004HÂ\u0003J\t\u0010\u0016\u001a\u00020\nHÂ\u0003J\u0016\u0010\u0017\u001a\u00020\fHÂ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019JO\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u001d\u001a\u00020\u0002H\u0016J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0004HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0002H\u0016J\f\u0010(\u001a\u00020&*\u00020)H\u0016R\u0016\u0010\u0005\u001a\u00020\u0006X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\u00020\fX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006*"}, d2 = {"Landroidx/compose/foundation/MarqueeModifierElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/MarqueeModifierNode;", "iterations", "", "animationMode", "Landroidx/compose/foundation/MarqueeAnimationMode;", "delayMillis", "initialDelayMillis", "spacing", "Landroidx/compose/foundation/MarqueeSpacing;", "velocity", "Landroidx/compose/ui/unit/Dp;", "(IIIILandroidx/compose/foundation/MarqueeSpacing;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "I", "F", "component1", "component2", "component2-ZbEOnfQ", "()I", "component3", "component4", "component5", "component6", "component6-D9Ej5fM", "()F", "copy", "copy-lWfNwf4", "(IIIILandroidx/compose/foundation/MarqueeSpacing;F)Landroidx/compose/foundation/MarqueeModifierElement;", "create", "equals", "", "other", "", "hashCode", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class MarqueeModifierElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.MarqueeModifierNode> {
    private final int animationMode;
    private final int delayMillis;
    private final int initialDelayMillis;
    private final int iterations;
    private final androidx.compose.foundation.MarqueeSpacing spacing;
    private final float velocity;

    private MarqueeModifierElement(int r1, int r2, int r3, int r4, androidx.compose.foundation.MarqueeSpacing r5, float r6) {
            r0 = this;
            r0.<init>()
            r0.iterations = r1
            r0.animationMode = r2
            r0.delayMillis = r3
            r0.initialDelayMillis = r4
            r0.spacing = r5
            r0.velocity = r6
            return
    }

    public /* synthetic */ MarqueeModifierElement(int r1, int r2, int r3, int r4, androidx.compose.foundation.MarqueeSpacing r5, float r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    private final int component1() {
            r1 = this;
            int r0 = r1.iterations
            return r0
    }

    /* renamed from: component2-ZbEOnfQ  reason: not valid java name */
    private final int m317component2ZbEOnfQ() {
            r1 = this;
            int r0 = r1.animationMode
            return r0
    }

    private final int component3() {
            r1 = this;
            int r0 = r1.delayMillis
            return r0
    }

    private final int component4() {
            r1 = this;
            int r0 = r1.initialDelayMillis
            return r0
    }

    private final androidx.compose.foundation.MarqueeSpacing component5() {
            r1 = this;
            androidx.compose.foundation.MarqueeSpacing r0 = r1.spacing
            return r0
    }

    /* renamed from: component6-D9Ej5fM  reason: not valid java name */
    private final float m318component6D9Ej5fM() {
            r1 = this;
            float r0 = r1.velocity
            return r0
    }

    /* renamed from: copy-lWfNwf4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.MarqueeModifierElement m319copylWfNwf4$default(androidx.compose.foundation.MarqueeModifierElement r4, int r5, int r6, int r7, int r8, androidx.compose.foundation.MarqueeSpacing r9, float r10, int r11, java.lang.Object r12) {
            r12 = r11 & 1
            if (r12 == 0) goto L6
            int r5 = r4.iterations
        L6:
            r12 = r11 & 2
            if (r12 == 0) goto Lc
            int r6 = r4.animationMode
        Lc:
            r12 = r6
            r6 = r11 & 4
            if (r6 == 0) goto L13
            int r7 = r4.delayMillis
        L13:
            r0 = r7
            r6 = r11 & 8
            if (r6 == 0) goto L1a
            int r8 = r4.initialDelayMillis
        L1a:
            r1 = r8
            r6 = r11 & 16
            if (r6 == 0) goto L21
            androidx.compose.foundation.MarqueeSpacing r9 = r4.spacing
        L21:
            r2 = r9
            r6 = r11 & 32
            if (r6 == 0) goto L28
            float r10 = r4.velocity
        L28:
            r3 = r10
            r6 = r4
            r7 = r5
            r8 = r12
            r9 = r0
            r10 = r1
            r11 = r2
            r12 = r3
            androidx.compose.foundation.MarqueeModifierElement r4 = r6.m320copylWfNwf4(r7, r8, r9, r10, r11, r12)
            return r4
    }

    /* renamed from: copy-lWfNwf4  reason: not valid java name */
    public final androidx.compose.foundation.MarqueeModifierElement m320copylWfNwf4(int r10, int r11, int r12, int r13, androidx.compose.foundation.MarqueeSpacing r14, float r15) {
            r9 = this;
            androidx.compose.foundation.MarqueeModifierElement r8 = new androidx.compose.foundation.MarqueeModifierElement
            r7 = 0
            r0 = r8
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.MarqueeModifierNode create() {
            r9 = this;
            androidx.compose.foundation.MarqueeModifierNode r8 = new androidx.compose.foundation.MarqueeModifierNode
            int r1 = r9.iterations
            int r2 = r9.animationMode
            int r3 = r9.delayMillis
            int r4 = r9.initialDelayMillis
            androidx.compose.foundation.MarqueeSpacing r5 = r9.spacing
            float r6 = r9.velocity
            r7 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.MarqueeModifierNode create() {
            r1 = this;
            androidx.compose.foundation.MarqueeModifierNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.MarqueeModifierElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.MarqueeModifierElement r5 = (androidx.compose.foundation.MarqueeModifierElement) r5
            int r1 = r4.iterations
            int r3 = r5.iterations
            if (r1 == r3) goto L13
            return r2
        L13:
            int r1 = r4.animationMode
            int r3 = r5.animationMode
            boolean r1 = androidx.compose.foundation.MarqueeAnimationMode.m310equalsimpl0(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            int r1 = r4.delayMillis
            int r3 = r5.delayMillis
            if (r1 == r3) goto L25
            return r2
        L25:
            int r1 = r4.initialDelayMillis
            int r3 = r5.initialDelayMillis
            if (r1 == r3) goto L2c
            return r2
        L2c:
            androidx.compose.foundation.MarqueeSpacing r1 = r4.spacing
            androidx.compose.foundation.MarqueeSpacing r3 = r5.spacing
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L37
            return r2
        L37:
            float r1 = r4.velocity
            float r5 = r5.velocity
            boolean r5 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r5)
            if (r5 != 0) goto L42
            return r2
        L42:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            int r0 = r2.iterations
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            int r1 = r2.animationMode
            int r1 = androidx.compose.foundation.MarqueeAnimationMode.m311hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.delayMillis
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.initialDelayMillis
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.MarqueeSpacing r1 = r2.spacing
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.velocity
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "basicMarquee"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            int r1 = r3.iterations
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "iterations"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            int r1 = r3.animationMode
            androidx.compose.foundation.MarqueeAnimationMode r1 = androidx.compose.foundation.MarqueeAnimationMode.m307boximpl(r1)
            java.lang.String r2 = "animationMode"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            int r1 = r3.delayMillis
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "delayMillis"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            int r1 = r3.initialDelayMillis
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "initialDelayMillis"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "spacing"
            androidx.compose.foundation.MarqueeSpacing r2 = r3.spacing
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            float r0 = r3.velocity
            androidx.compose.ui.unit.Dp r0 = androidx.compose.ui.unit.Dp.m6297boximpl(r0)
            java.lang.String r1 = "velocity"
            r4.set(r1, r0)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MarqueeModifierElement(iterations="
            r0.<init>(r1)
            int r1 = r2.iterations
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", animationMode="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.animationMode
            java.lang.String r1 = androidx.compose.foundation.MarqueeAnimationMode.m312toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", delayMillis="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.delayMillis
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", initialDelayMillis="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.initialDelayMillis
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", spacing="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.MarqueeSpacing r1 = r2.spacing
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", velocity="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.velocity
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.MarqueeModifierNode r8) {
            r7 = this;
            int r1 = r7.iterations
            int r2 = r7.animationMode
            int r3 = r7.delayMillis
            int r4 = r7.initialDelayMillis
            androidx.compose.foundation.MarqueeSpacing r5 = r7.spacing
            float r6 = r7.velocity
            r0 = r8
            r0.m323updatelWfNwf4(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.MarqueeModifierNode r1) {
            r0 = this;
            androidx.compose.foundation.MarqueeModifierNode r1 = (androidx.compose.foundation.MarqueeModifierNode) r1
            r0.update2(r1)
            return
    }
}
