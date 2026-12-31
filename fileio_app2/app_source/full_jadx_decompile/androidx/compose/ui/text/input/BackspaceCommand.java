package androidx.compose.ui.text.input;
/* compiled from: EditCommand.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/text/input/BackspaceCommand;", "Landroidx/compose/ui/text/input/EditCommand;", "()V", "applyTo", "", "buffer", "Landroidx/compose/ui/text/input/EditingBuffer;", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BackspaceCommand implements androidx.compose.ui.text.input.EditCommand {
    public static final int $stable = 0;

    static {
            return
    }

    public BackspaceCommand() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public void applyTo(androidx.compose.ui.text.input.EditingBuffer r4) {
            r3 = this;
            boolean r0 = r4.hasComposition$ui_text_release()
            if (r0 == 0) goto L12
            int r0 = r4.getCompositionStart$ui_text_release()
            int r1 = r4.getCompositionEnd$ui_text_release()
            r4.delete$ui_text_release(r0, r1)
            return
        L12:
            int r0 = r4.getCursor$ui_text_release()
            r1 = -1
            if (r0 != r1) goto L2c
            int r0 = r4.getSelectionStart$ui_text_release()
            int r1 = r4.getSelectionEnd$ui_text_release()
            int r2 = r4.getSelectionStart$ui_text_release()
            r4.setCursor$ui_text_release(r2)
            r4.delete$ui_text_release(r0, r1)
            return
        L2c:
            int r0 = r4.getCursor$ui_text_release()
            if (r0 != 0) goto L33
            return
        L33:
            java.lang.String r0 = r4.toString()
            int r1 = r4.getCursor$ui_text_release()
            int r0 = androidx.compose.ui.text.JvmCharHelpers_androidKt.findPrecedingBreak(r0, r1)
            int r1 = r4.getCursor$ui_text_release()
            r4.delete$ui_text_release(r0, r1)
            return
    }

    public boolean equals(java.lang.Object r1) {
            r0 = this;
            boolean r1 = r1 instanceof androidx.compose.ui.text.input.BackspaceCommand
            return r1
    }

    public int hashCode() {
            r1 = this;
            java.lang.Class r0 = r1.getClass()
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = "BackspaceCommand()"
            return r0
    }
}
