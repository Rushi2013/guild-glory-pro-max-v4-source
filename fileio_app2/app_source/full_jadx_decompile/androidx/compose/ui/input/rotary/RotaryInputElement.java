package androidx.compose.ui.input.rotary;
/* compiled from: RotaryInputModifier.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0002\u0010\bJ\u0017\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004HÆ\u0003J\u0017\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004HÆ\u0003J9\u0010\u000e\u001a\u00020\u00002\u0016\b\u0002\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004HÆ\u0001J\b\u0010\u000f\u001a\u00020\u0002H\u0016J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0002H\u0016J\f\u0010\u001a\u001a\u00020\u0018*\u00020\u001bH\u0016R\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001f\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/input/rotary/RotaryInputElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/input/rotary/RotaryInputNode;", "onRotaryScrollEvent", "Lkotlin/Function1;", "Landroidx/compose/ui/input/rotary/RotaryScrollEvent;", "", "onPreRotaryScrollEvent", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getOnPreRotaryScrollEvent", "()Lkotlin/jvm/functions/Function1;", "getOnRotaryScrollEvent", "component1", "component2", "copy", "create", "equals", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class RotaryInputElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.ui.input.rotary.RotaryInputNode> {
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> onPreRotaryScrollEvent;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> onRotaryScrollEvent;

    public RotaryInputElement(kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r2) {
            r0 = this;
            r0.<init>()
            r0.onRotaryScrollEvent = r1
            r0.onPreRotaryScrollEvent = r2
            return
    }

    public static /* synthetic */ androidx.compose.ui.input.rotary.RotaryInputElement copy$default(androidx.compose.ui.input.rotary.RotaryInputElement r0, kotlin.jvm.functions.Function1 r1, kotlin.jvm.functions.Function1 r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r1 = r0.onRotaryScrollEvent
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r2 = r0.onPreRotaryScrollEvent
        Lc:
            androidx.compose.ui.input.rotary.RotaryInputElement r0 = r0.copy(r1, r2)
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> component1() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r0 = r1.onRotaryScrollEvent
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> component2() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r0 = r1.onPreRotaryScrollEvent
            return r0
    }

    public final androidx.compose.ui.input.rotary.RotaryInputElement copy(kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r3) {
            r1 = this;
            androidx.compose.ui.input.rotary.RotaryInputElement r0 = new androidx.compose.ui.input.rotary.RotaryInputElement
            r0.<init>(r2, r3)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.ui.input.rotary.RotaryInputNode create() {
            r1 = this;
            androidx.compose.ui.input.rotary.RotaryInputNode r0 = r1.create2()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    /* renamed from: create  reason: avoid collision after fix types in other method */
    public androidx.compose.ui.input.rotary.RotaryInputNode create2() {
            r3 = this;
            androidx.compose.ui.input.rotary.RotaryInputNode r0 = new androidx.compose.ui.input.rotary.RotaryInputNode
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r1 = r3.onRotaryScrollEvent
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r2 = r3.onPreRotaryScrollEvent
            r0.<init>(r1, r2)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.input.rotary.RotaryInputElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.input.rotary.RotaryInputElement r5 = (androidx.compose.ui.input.rotary.RotaryInputElement) r5
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r1 = r4.onRotaryScrollEvent
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r3 = r5.onRotaryScrollEvent
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r1 = r4.onPreRotaryScrollEvent
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r5 = r5.onPreRotaryScrollEvent
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> getOnPreRotaryScrollEvent() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r0 = r1.onPreRotaryScrollEvent
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> getOnRotaryScrollEvent() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r0 = r1.onRotaryScrollEvent
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r3 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r0 = r3.onRotaryScrollEvent
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r2 = r3.onPreRotaryScrollEvent
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r1 = r2.hashCode()
        L16:
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r0 = r3.onRotaryScrollEvent
            if (r0 == 0) goto L10
            java.lang.String r1 = "onRotaryScrollEvent"
            r4.setName(r1)
            androidx.compose.ui.platform.ValueElementSequence r2 = r4.getProperties()
            r2.set(r1, r0)
        L10:
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r0 = r3.onPreRotaryScrollEvent
            if (r0 == 0) goto L20
            java.lang.String r1 = "onPreRotaryScrollEvent"
            r4.setName(r1)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            r4.set(r1, r0)
        L20:
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RotaryInputElement(onRotaryScrollEvent="
            r0.<init>(r1)
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r1 = r2.onRotaryScrollEvent
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", onPreRotaryScrollEvent="
            java.lang.StringBuilder r0 = r0.append(r1)
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r1 = r2.onPreRotaryScrollEvent
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.ui.input.rotary.RotaryInputNode r1) {
            r0 = this;
            androidx.compose.ui.input.rotary.RotaryInputNode r1 = (androidx.compose.ui.input.rotary.RotaryInputNode) r1
            r0.update2(r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.ui.input.rotary.RotaryInputNode r2) {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r0 = r1.onRotaryScrollEvent
            r2.setOnEvent(r0)
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.rotary.RotaryScrollEvent, java.lang.Boolean> r0 = r1.onPreRotaryScrollEvent
            r2.setOnPreEvent(r0)
            return
    }
}
