package androidx.compose.ui.focus;
/* compiled from: FocusRestorer.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001J\b\u0010\u000b\u001a\u00020\u0002H\u0016J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0002H\u0016J\f\u0010\u0017\u001a\u00020\u0015*\u00020\u0018H\u0016R\u0019\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/focus/FocusRestorerElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/focus/FocusRestorerNode;", "onRestoreFailed", "Lkotlin/Function0;", "Landroidx/compose/ui/focus/FocusRequester;", "(Lkotlin/jvm/functions/Function0;)V", "getOnRestoreFailed", "()Lkotlin/jvm/functions/Function0;", "component1", "copy", "create", "equals", "", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class FocusRestorerElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.ui.focus.FocusRestorerNode> {
    private final kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> onRestoreFailed;

    public FocusRestorerElement(kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> r1) {
            r0 = this;
            r0.<init>()
            r0.onRestoreFailed = r1
            return
    }

    public static /* synthetic */ androidx.compose.ui.focus.FocusRestorerElement copy$default(androidx.compose.ui.focus.FocusRestorerElement r0, kotlin.jvm.functions.Function0 r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> r1 = r0.onRestoreFailed
        L6:
            androidx.compose.ui.focus.FocusRestorerElement r0 = r0.copy(r1)
            return r0
    }

    public final kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> component1() {
            r1 = this;
            kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> r0 = r1.onRestoreFailed
            return r0
    }

    public final androidx.compose.ui.focus.FocusRestorerElement copy(kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> r2) {
            r1 = this;
            androidx.compose.ui.focus.FocusRestorerElement r0 = new androidx.compose.ui.focus.FocusRestorerElement
            r0.<init>(r2)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.ui.focus.FocusRestorerNode create() {
            r1 = this;
            androidx.compose.ui.focus.FocusRestorerNode r0 = r1.create2()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    /* renamed from: create  reason: avoid collision after fix types in other method */
    public androidx.compose.ui.focus.FocusRestorerNode create2() {
            r2 = this;
            androidx.compose.ui.focus.FocusRestorerNode r0 = new androidx.compose.ui.focus.FocusRestorerNode
            kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> r1 = r2.onRestoreFailed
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
            boolean r1 = r4 instanceof androidx.compose.ui.focus.FocusRestorerElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.focus.FocusRestorerElement r4 = (androidx.compose.ui.focus.FocusRestorerElement) r4
            kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> r1 = r3.onRestoreFailed
            kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> r4 = r4.onRestoreFailed
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> getOnRestoreFailed() {
            r1 = this;
            kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> r0 = r1.onRestoreFailed
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r1 = this;
            kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> r0 = r1.onRestoreFailed
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            int r0 = r0.hashCode()
        La:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r3) {
            r2 = this;
            java.lang.String r0 = "focusRestorer"
            r3.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r3 = r3.getProperties()
            java.lang.String r0 = "onRestoreFailed"
            kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> r1 = r2.onRestoreFailed
            r3.set(r0, r1)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FocusRestorerElement(onRestoreFailed="
            r0.<init>(r1)
            kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> r1 = r2.onRestoreFailed
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.ui.focus.FocusRestorerNode r1) {
            r0 = this;
            androidx.compose.ui.focus.FocusRestorerNode r1 = (androidx.compose.ui.focus.FocusRestorerNode) r1
            r0.update2(r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.ui.focus.FocusRestorerNode r2) {
            r1 = this;
            kotlin.jvm.functions.Function0<androidx.compose.ui.focus.FocusRequester> r0 = r1.onRestoreFailed
            r2.setOnRestoreFailed(r0)
            return
    }
}
