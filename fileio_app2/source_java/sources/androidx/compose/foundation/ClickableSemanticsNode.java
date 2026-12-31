package androidx.compose.foundation;
/* compiled from: Clickable.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002BI\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\u0010\u000eJR\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nø\u0001\u0000¢\u0006\u0002\b\u0013J\f\u0010\u0014\u001a\u00020\u000b*\u00020\u0015H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/ClickableSemanticsNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "enabled", "", "onClickLabel", "", "role", "Landroidx/compose/ui/semantics/Role;", "onClick", "Lkotlin/Function0;", "", "onLongClickLabel", "onLongClick", "(ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "shouldMergeDescendantSemantics", "getShouldMergeDescendantSemantics", "()Z", "update", "update-UMe6uN4", "applySemantics", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ClickableSemanticsNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.SemanticsModifierNode {
    private boolean enabled;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onClick;
    private java.lang.String onClickLabel;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onLongClick;
    private java.lang.String onLongClickLabel;
    private androidx.compose.ui.semantics.Role role;

    private ClickableSemanticsNode(boolean r1, java.lang.String r2, androidx.compose.ui.semantics.Role r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4, java.lang.String r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6) {
            r0 = this;
            r0.<init>()
            r0.enabled = r1
            r0.onClickLabel = r2
            r0.role = r3
            r0.onClick = r4
            r0.onLongClickLabel = r5
            r0.onLongClick = r6
            return
    }

    public /* synthetic */ ClickableSemanticsNode(boolean r1, java.lang.String r2, androidx.compose.ui.semantics.Role r3, kotlin.jvm.functions.Function0 r4, java.lang.String r5, kotlin.jvm.functions.Function0 r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function0 access$getOnClick$p(androidx.compose.foundation.ClickableSemanticsNode r0) {
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.onClick
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function0 access$getOnLongClick$p(androidx.compose.foundation.ClickableSemanticsNode r0) {
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.onLongClick
            return r0
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            r2 = this;
            androidx.compose.ui.semantics.Role r0 = r2.role
            if (r0 == 0) goto Le
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.m5593unboximpl()
            androidx.compose.ui.semantics.SemanticsPropertiesKt.m5613setRolekuIjeqM(r3, r0)
        Le:
            java.lang.String r0 = r2.onClickLabel
            androidx.compose.foundation.ClickableSemanticsNode$applySemantics$1 r1 = new androidx.compose.foundation.ClickableSemanticsNode$applySemantics$1
            r1.<init>(r2)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.ui.semantics.SemanticsPropertiesKt.onClick(r3, r0, r1)
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r2.onLongClick
            if (r0 == 0) goto L2a
            java.lang.String r0 = r2.onLongClickLabel
            androidx.compose.foundation.ClickableSemanticsNode$applySemantics$2 r1 = new androidx.compose.foundation.ClickableSemanticsNode$applySemantics$2
            r1.<init>(r2)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.ui.semantics.SemanticsPropertiesKt.onLongClick(r3, r0, r1)
        L2a:
            boolean r0 = r2.enabled
            if (r0 != 0) goto L31
            androidx.compose.ui.semantics.SemanticsPropertiesKt.disabled(r3)
        L31:
            return
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public boolean getShouldMergeDescendantSemantics() {
            r1 = this;
            r0 = 1
            return r0
    }

    /* renamed from: update-UMe6uN4  reason: not valid java name */
    public final void m280updateUMe6uN4(boolean r1, java.lang.String r2, androidx.compose.ui.semantics.Role r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4, java.lang.String r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6) {
            r0 = this;
            r0.enabled = r1
            r0.onClickLabel = r2
            r0.role = r3
            r0.onClick = r4
            r0.onLongClickLabel = r5
            r0.onLongClick = r6
            return
    }
}
