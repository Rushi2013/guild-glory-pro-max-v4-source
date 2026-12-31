package androidx.compose.ui.focus;
/* compiled from: FocusRequesterModifier.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\b\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\b\u0010\n\u001a\u00020\u0002H\u0016J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0002H\u0016J\f\u0010\u0016\u001a\u00020\u0014*\u00020\u0017H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/focus/FocusRequesterElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/focus/FocusRequesterNode;", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "(Landroidx/compose/ui/focus/FocusRequester;)V", "getFocusRequester", "()Landroidx/compose/ui/focus/FocusRequester;", "component1", "copy", "create", "equals", "", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class FocusRequesterElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.ui.focus.FocusRequesterNode> {
    private final androidx.compose.ui.focus.FocusRequester focusRequester;

    public FocusRequesterElement(androidx.compose.ui.focus.FocusRequester r1) {
            r0 = this;
            r0.<init>()
            r0.focusRequester = r1
            return
    }

    public static /* synthetic */ androidx.compose.ui.focus.FocusRequesterElement copy$default(androidx.compose.ui.focus.FocusRequesterElement r0, androidx.compose.ui.focus.FocusRequester r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            androidx.compose.ui.focus.FocusRequester r1 = r0.focusRequester
        L6:
            androidx.compose.ui.focus.FocusRequesterElement r0 = r0.copy(r1)
            return r0
    }

    public final androidx.compose.ui.focus.FocusRequester component1() {
            r1 = this;
            androidx.compose.ui.focus.FocusRequester r0 = r1.focusRequester
            return r0
    }

    public final androidx.compose.ui.focus.FocusRequesterElement copy(androidx.compose.ui.focus.FocusRequester r2) {
            r1 = this;
            androidx.compose.ui.focus.FocusRequesterElement r0 = new androidx.compose.ui.focus.FocusRequesterElement
            r0.<init>(r2)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.ui.focus.FocusRequesterNode create() {
            r1 = this;
            androidx.compose.ui.focus.FocusRequesterNode r0 = r1.create2()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    /* renamed from: create  reason: avoid collision after fix types in other method */
    public androidx.compose.ui.focus.FocusRequesterNode create2() {
            r2 = this;
            androidx.compose.ui.focus.FocusRequesterNode r0 = new androidx.compose.ui.focus.FocusRequesterNode
            androidx.compose.ui.focus.FocusRequester r1 = r2.focusRequester
            r0.<init>(r1)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.focus.FocusRequesterElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.focus.FocusRequesterElement r4 = (androidx.compose.ui.focus.FocusRequesterElement) r4
            androidx.compose.ui.focus.FocusRequester r1 = r3.focusRequester
            androidx.compose.ui.focus.FocusRequester r4 = r4.focusRequester
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final androidx.compose.ui.focus.FocusRequester getFocusRequester() {
            r1 = this;
            androidx.compose.ui.focus.FocusRequester r0 = r1.focusRequester
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r1 = this;
            androidx.compose.ui.focus.FocusRequester r0 = r1.focusRequester
            int r0 = r0.hashCode()
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r3) {
            r2 = this;
            java.lang.String r0 = "focusRequester"
            r3.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r3 = r3.getProperties()
            androidx.compose.ui.focus.FocusRequester r1 = r2.focusRequester
            r3.set(r0, r1)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FocusRequesterElement(focusRequester="
            r0.<init>(r1)
            androidx.compose.ui.focus.FocusRequester r1 = r2.focusRequester
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.ui.focus.FocusRequesterNode r1) {
            r0 = this;
            androidx.compose.ui.focus.FocusRequesterNode r1 = (androidx.compose.ui.focus.FocusRequesterNode) r1
            r0.update2(r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.ui.focus.FocusRequesterNode r2) {
            r1 = this;
            androidx.compose.ui.focus.FocusRequester r0 = r2.getFocusRequester()
            androidx.compose.runtime.collection.MutableVector r0 = r0.getFocusRequesterNodes$ui_release()
            r0.remove(r2)
            androidx.compose.ui.focus.FocusRequester r0 = r1.focusRequester
            r2.setFocusRequester(r0)
            androidx.compose.ui.focus.FocusRequester r0 = r2.getFocusRequester()
            androidx.compose.runtime.collection.MutableVector r0 = r0.getFocusRequesterNodes$ui_release()
            r0.add(r2)
            return
    }
}
