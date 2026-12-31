package androidx.compose.ui.semantics;
/* compiled from: SemanticsModifier.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B&\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001a\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nHÆ\u0003J.\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0019\b\u0002\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nHÆ\u0001J\b\u0010\u0017\u001a\u00020\u0002H\u0016J\u0013\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\u0010\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0002H\u0016J\f\u0010!\u001a\u00020\t*\u00020\"H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\"\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Landroidx/compose/ui/semantics/AppendedSemanticsElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/semantics/CoreSemanticsModifierNode;", "Landroidx/compose/ui/semantics/SemanticsModifier;", "mergeDescendants", "", "properties", "Lkotlin/Function1;", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "", "Lkotlin/ExtensionFunctionType;", "(ZLkotlin/jvm/functions/Function1;)V", "getMergeDescendants", "()Z", "getProperties", "()Lkotlin/jvm/functions/Function1;", "semanticsConfiguration", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "getSemanticsConfiguration", "()Landroidx/compose/ui/semantics/SemanticsConfiguration;", "component1", "component2", "copy", "create", "equals", "other", "", "hashCode", "", "toString", "", "update", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AppendedSemanticsElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.ui.semantics.CoreSemanticsModifierNode> implements androidx.compose.ui.semantics.SemanticsModifier {
    public static final int $stable = 0;
    private final boolean mergeDescendants;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> properties;

    static {
            return
    }

    public AppendedSemanticsElement(boolean r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r2) {
            r0 = this;
            r0.<init>()
            r0.mergeDescendants = r1
            r0.properties = r2
            return
    }

    public static /* synthetic */ androidx.compose.ui.semantics.AppendedSemanticsElement copy$default(androidx.compose.ui.semantics.AppendedSemanticsElement r0, boolean r1, kotlin.jvm.functions.Function1 r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            boolean r1 = r0.mergeDescendants
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r2 = r0.properties
        Lc:
            androidx.compose.ui.semantics.AppendedSemanticsElement r0 = r0.copy(r1, r2)
            return r0
    }

    public final boolean component1() {
            r1 = this;
            boolean r0 = r1.mergeDescendants
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> component2() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r0 = r1.properties
            return r0
    }

    public final androidx.compose.ui.semantics.AppendedSemanticsElement copy(boolean r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r3) {
            r1 = this;
            androidx.compose.ui.semantics.AppendedSemanticsElement r0 = new androidx.compose.ui.semantics.AppendedSemanticsElement
            r0.<init>(r2, r3)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.ui.semantics.CoreSemanticsModifierNode create() {
            r1 = this;
            androidx.compose.ui.semantics.CoreSemanticsModifierNode r0 = r1.create2()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    /* renamed from: create  reason: avoid collision after fix types in other method */
    public androidx.compose.ui.semantics.CoreSemanticsModifierNode create2() {
            r4 = this;
            androidx.compose.ui.semantics.CoreSemanticsModifierNode r0 = new androidx.compose.ui.semantics.CoreSemanticsModifierNode
            boolean r1 = r4.mergeDescendants
            r2 = 0
            kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r3 = r4.properties
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.semantics.AppendedSemanticsElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.semantics.AppendedSemanticsElement r5 = (androidx.compose.ui.semantics.AppendedSemanticsElement) r5
            boolean r1 = r4.mergeDescendants
            boolean r3 = r5.mergeDescendants
            if (r1 == r3) goto L13
            return r2
        L13:
            kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r1 = r4.properties
            kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r5 = r5.properties
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L1e
            return r2
        L1e:
            return r0
    }

    public final boolean getMergeDescendants() {
            r1 = this;
            boolean r0 = r1.mergeDescendants
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> getProperties() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r0 = r1.properties
            return r0
    }

    @Override // androidx.compose.ui.semantics.SemanticsModifier
    public androidx.compose.ui.semantics.SemanticsConfiguration getSemanticsConfiguration() {
            r2 = this;
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = new androidx.compose.ui.semantics.SemanticsConfiguration
            r0.<init>()
            boolean r1 = r2.mergeDescendants
            r0.setMergingSemanticsOfDescendants(r1)
            kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r1 = r2.properties
            r1.invoke(r0)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            boolean r0 = r2.mergeDescendants
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r1 = r2.properties
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "semantics"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            boolean r1 = r3.mergeDescendants
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "mergeDescendants"
            r0.set(r2, r1)
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r3.getSemanticsConfiguration()
            androidx.compose.ui.semantics.SemanticsModifierKt.access$addSemanticsPropertiesFrom(r4, r0)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AppendedSemanticsElement(mergeDescendants="
            r0.<init>(r1)
            boolean r1 = r2.mergeDescendants
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", properties="
            java.lang.StringBuilder r0 = r0.append(r1)
            kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r1 = r2.properties
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.ui.semantics.CoreSemanticsModifierNode r1) {
            r0 = this;
            androidx.compose.ui.semantics.CoreSemanticsModifierNode r1 = (androidx.compose.ui.semantics.CoreSemanticsModifierNode) r1
            r0.update2(r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.ui.semantics.CoreSemanticsModifierNode r2) {
            r1 = this;
            boolean r0 = r1.mergeDescendants
            r2.setMergeDescendants(r0)
            kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r0 = r1.properties
            r2.setProperties(r0)
            return
    }
}
