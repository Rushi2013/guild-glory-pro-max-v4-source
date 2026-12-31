package androidx.compose.foundation;
/* compiled from: Clickable.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0002H\u0016J\u0013\u0010\u0010\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0002H\u0016J\f\u0010\u0017\u001a\u00020\u000b*\u00020\u0018H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/ClickableSemanticsElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/ClickableSemanticsNode;", "enabled", "", "role", "Landroidx/compose/ui/semantics/Role;", "onLongClickLabel", "", "onLongClick", "Lkotlin/Function0;", "", "onClickLabel", "onClick", "(ZLandroidx/compose/ui/semantics/Role;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "create", "equals", "other", "", "hashCode", "", "update", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ClickableSemanticsElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.ClickableSemanticsNode> {
    private final boolean enabled;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onClick;
    private final java.lang.String onClickLabel;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onLongClick;
    private final java.lang.String onLongClickLabel;
    private final androidx.compose.ui.semantics.Role role;

    private ClickableSemanticsElement(boolean r1, androidx.compose.ui.semantics.Role r2, java.lang.String r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4, java.lang.String r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6) {
            r0 = this;
            r0.<init>()
            r0.enabled = r1
            r0.role = r2
            r0.onLongClickLabel = r3
            r0.onLongClick = r4
            r0.onClickLabel = r5
            r0.onClick = r6
            return
    }

    public /* synthetic */ ClickableSemanticsElement(boolean r1, androidx.compose.ui.semantics.Role r2, java.lang.String r3, kotlin.jvm.functions.Function0 r4, java.lang.String r5, kotlin.jvm.functions.Function0 r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.ClickableSemanticsNode create() {
            r9 = this;
            boolean r1 = r9.enabled
            androidx.compose.ui.semantics.Role r3 = r9.role
            java.lang.String r5 = r9.onLongClickLabel
            kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r9.onLongClick
            java.lang.String r2 = r9.onClickLabel
            kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r9.onClick
            androidx.compose.foundation.ClickableSemanticsNode r8 = new androidx.compose.foundation.ClickableSemanticsNode
            r7 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.ClickableSemanticsNode create() {
            r1 = this;
            androidx.compose.foundation.ClickableSemanticsNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.foundation.ClickableSemanticsElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            boolean r1 = r4.enabled
            androidx.compose.foundation.ClickableSemanticsElement r5 = (androidx.compose.foundation.ClickableSemanticsElement) r5
            boolean r3 = r5.enabled
            if (r1 == r3) goto L13
            return r2
        L13:
            androidx.compose.ui.semantics.Role r1 = r4.role
            androidx.compose.ui.semantics.Role r3 = r5.role
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            java.lang.String r1 = r4.onLongClickLabel
            java.lang.String r3 = r5.onLongClickLabel
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r4.onLongClick
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r5.onLongClick
            if (r1 == r3) goto L30
            return r2
        L30:
            java.lang.String r1 = r4.onClickLabel
            java.lang.String r3 = r5.onClickLabel
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L3b
            return r2
        L3b:
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r4.onClick
            kotlin.jvm.functions.Function0<kotlin.Unit> r5 = r5.onClick
            if (r1 == r5) goto L42
            return r2
        L42:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r3 = this;
            boolean r0 = r3.enabled
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            androidx.compose.ui.semantics.Role r1 = r3.role
            r2 = 0
            if (r1 == 0) goto L12
            int r1 = r1.hashCode()
            goto L13
        L12:
            r1 = r2
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.onLongClickLabel
            if (r1 == 0) goto L1f
            int r1 = r1.hashCode()
            goto L20
        L1f:
            r1 = r2
        L20:
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r3.onLongClick
            if (r1 == 0) goto L2c
            int r1 = r1.hashCode()
            goto L2d
        L2c:
            r1 = r2
        L2d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.onClickLabel
            if (r1 == 0) goto L38
            int r2 = r1.hashCode()
        L38:
            int r0 = r0 + r2
            int r0 = r0 * 31
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r3.onClick
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r1) {
            r0 = this;
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.ClickableSemanticsNode r8) {
            r7 = this;
            boolean r1 = r7.enabled
            java.lang.String r2 = r7.onClickLabel
            androidx.compose.ui.semantics.Role r3 = r7.role
            kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r7.onClick
            java.lang.String r5 = r7.onLongClickLabel
            kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r7.onLongClick
            r0 = r8
            r0.m280updateUMe6uN4(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.ClickableSemanticsNode r1) {
            r0 = this;
            androidx.compose.foundation.ClickableSemanticsNode r1 = (androidx.compose.foundation.ClickableSemanticsNode) r1
            r0.update2(r1)
            return
    }
}
