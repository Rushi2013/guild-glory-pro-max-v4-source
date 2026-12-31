package androidx.compose.ui.semantics;
/* compiled from: SemanticsModifier.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001e\u0012\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¢\u0006\u0002\u0010\tJ\u001a\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bHÆ\u0003J$\u0010\u0011\u001a\u00020\u00002\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bHÆ\u0001J\b\u0010\u0012\u001a\u00020\u0002H\u0016J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0010\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0002H\u0016J\f\u0010\u001d\u001a\u00020\u0007*\u00020\u001eH\u0016R\"\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/semantics/ClearAndSetSemanticsElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/semantics/CoreSemanticsModifierNode;", "Landroidx/compose/ui/semantics/SemanticsModifier;", "properties", "Lkotlin/Function1;", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;)V", "getProperties", "()Lkotlin/jvm/functions/Function1;", "semanticsConfiguration", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "getSemanticsConfiguration", "()Landroidx/compose/ui/semantics/SemanticsConfiguration;", "component1", "copy", "create", "equals", "", "other", "", "hashCode", "", "toString", "", "update", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ClearAndSetSemanticsElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.ui.semantics.CoreSemanticsModifierNode> implements androidx.compose.ui.semantics.SemanticsModifier {
    public static final int $stable = 0;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> properties;

    static {
            return
    }

    public ClearAndSetSemanticsElement(kotlin.jvm.functions.Function1<? super androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.properties = r1
            return
    }

    public static /* synthetic */ androidx.compose.ui.semantics.ClearAndSetSemanticsElement copy$default(androidx.compose.ui.semantics.ClearAndSetSemanticsElement r0, kotlin.jvm.functions.Function1 r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r1 = r0.properties
        L6:
            androidx.compose.ui.semantics.ClearAndSetSemanticsElement r0 = r0.copy(r1)
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> component1() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r0 = r1.properties
            return r0
    }

    public final androidx.compose.ui.semantics.ClearAndSetSemanticsElement copy(kotlin.jvm.functions.Function1<? super androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.ui.semantics.ClearAndSetSemanticsElement r0 = new androidx.compose.ui.semantics.ClearAndSetSemanticsElement
            r0.<init>(r2)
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
            r1 = 1
            kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r2 = r4.properties
            r3 = 0
            r0.<init>(r3, r1, r2)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.semantics.ClearAndSetSemanticsElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.semantics.ClearAndSetSemanticsElement r4 = (androidx.compose.ui.semantics.ClearAndSetSemanticsElement) r4
            kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r1 = r3.properties
            kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r4 = r4.properties
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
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
            r1 = 0
            r0.setMergingSemanticsOfDescendants(r1)
            r1 = 1
            r0.setClearingSemantics(r1)
            kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r1 = r2.properties
            r1.invoke(r0)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r0 = r1.properties
            int r0 = r0.hashCode()
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r2) {
            r1 = this;
            java.lang.String r0 = "clearAndSetSemantics"
            r2.setName(r0)
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r1.getSemanticsConfiguration()
            androidx.compose.ui.semantics.SemanticsModifierKt.access$addSemanticsPropertiesFrom(r2, r0)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ClearAndSetSemanticsElement(properties="
            r0.<init>(r1)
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
            kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit> r0 = r1.properties
            r2.setProperties(r0)
            return
    }
}
