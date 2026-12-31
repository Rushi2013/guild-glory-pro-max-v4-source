package androidx.compose.ui.layout;
/* compiled from: LayoutId.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0004HÂ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\b\u0010\b\u001a\u00020\u0002H\u0016J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0002H\u0016J\f\u0010\u0013\u001a\u00020\u0011*\u00020\u0014H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/layout/LayoutIdElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/layout/LayoutIdModifier;", "layoutId", "", "(Ljava/lang/Object;)V", "component1", "copy", "create", "equals", "", "other", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LayoutIdElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.ui.layout.LayoutIdModifier> {
    private final java.lang.Object layoutId;

    public LayoutIdElement(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0.layoutId = r1
            return
    }

    private final java.lang.Object component1() {
            r1 = this;
            java.lang.Object r0 = r1.layoutId
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.layout.LayoutIdElement copy$default(androidx.compose.ui.layout.LayoutIdElement r0, java.lang.Object r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            java.lang.Object r1 = r0.layoutId
        L6:
            androidx.compose.ui.layout.LayoutIdElement r0 = r0.copy(r1)
            return r0
    }

    public final androidx.compose.ui.layout.LayoutIdElement copy(java.lang.Object r2) {
            r1 = this;
            androidx.compose.ui.layout.LayoutIdElement r0 = new androidx.compose.ui.layout.LayoutIdElement
            r0.<init>(r2)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.ui.layout.LayoutIdModifier create() {
            r1 = this;
            androidx.compose.ui.layout.LayoutIdModifier r0 = r1.create2()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    /* renamed from: create  reason: avoid collision after fix types in other method */
    public androidx.compose.ui.layout.LayoutIdModifier create2() {
            r2 = this;
            androidx.compose.ui.layout.LayoutIdModifier r0 = new androidx.compose.ui.layout.LayoutIdModifier
            java.lang.Object r1 = r2.layoutId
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
            boolean r1 = r4 instanceof androidx.compose.ui.layout.LayoutIdElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.layout.LayoutIdElement r4 = (androidx.compose.ui.layout.LayoutIdElement) r4
            java.lang.Object r1 = r3.layoutId
            java.lang.Object r4 = r4.layoutId
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r1 = this;
            java.lang.Object r0 = r1.layoutId
            int r0 = r0.hashCode()
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r2) {
            r1 = this;
            java.lang.String r0 = "layoutId"
            r2.setName(r0)
            java.lang.Object r0 = r1.layoutId
            r2.setValue(r0)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LayoutIdElement(layoutId="
            r0.<init>(r1)
            java.lang.Object r1 = r2.layoutId
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.ui.layout.LayoutIdModifier r1) {
            r0 = this;
            androidx.compose.ui.layout.LayoutIdModifier r1 = (androidx.compose.ui.layout.LayoutIdModifier) r1
            r0.update2(r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.ui.layout.LayoutIdModifier r2) {
            r1 = this;
            java.lang.Object r0 = r1.layoutId
            r2.setLayoutId$ui_release(r0)
            return
    }
}
