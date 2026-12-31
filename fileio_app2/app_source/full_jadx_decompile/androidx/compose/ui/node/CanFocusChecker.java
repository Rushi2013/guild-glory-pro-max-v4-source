package androidx.compose.ui.node;
/* compiled from: NodeKind.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u000eR$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/node/CanFocusChecker;", "Landroidx/compose/ui/focus/FocusProperties;", "()V", "value", "", "canFocus", "getCanFocus", "()Z", "setCanFocus", "(Z)V", "canFocusValue", "Ljava/lang/Boolean;", "isCanFocusSet", "reset", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CanFocusChecker implements androidx.compose.ui.focus.FocusProperties {
    public static final androidx.compose.ui.node.CanFocusChecker INSTANCE = null;
    private static java.lang.Boolean canFocusValue;

    static {
            androidx.compose.ui.node.CanFocusChecker r0 = new androidx.compose.ui.node.CanFocusChecker
            r0.<init>()
            androidx.compose.ui.node.CanFocusChecker.INSTANCE = r0
            return
    }

    private CanFocusChecker() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public boolean getCanFocus() {
            r1 = this;
            java.lang.Boolean r0 = androidx.compose.ui.node.CanFocusChecker.canFocusValue
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            java.lang.String r0 = "canFocus is read before it is written"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
    }

    public final boolean isCanFocusSet() {
            r1 = this;
            java.lang.Boolean r0 = androidx.compose.ui.node.CanFocusChecker.canFocusValue
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final void reset() {
            r1 = this;
            r0 = 0
            androidx.compose.ui.node.CanFocusChecker.canFocusValue = r0
            return
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public void setCanFocus(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            androidx.compose.ui.node.CanFocusChecker.canFocusValue = r1
            return
    }
}
