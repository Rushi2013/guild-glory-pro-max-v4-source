package androidx.compose.ui.text.input;
/* compiled from: EditCommand.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/input/MoveCursorCommand;", "Landroidx/compose/ui/text/input/EditCommand;", "amount", "", "(I)V", "getAmount", "()I", "applyTo", "", "buffer", "Landroidx/compose/ui/text/input/EditingBuffer;", "equals", "", "other", "", "hashCode", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MoveCursorCommand implements androidx.compose.ui.text.input.EditCommand {
    public static final int $stable = 0;
    private final int amount;

    static {
            return
    }

    public MoveCursorCommand(int r1) {
            r0 = this;
            r0.<init>()
            r0.amount = r1
            return
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public void applyTo(androidx.compose.ui.text.input.EditingBuffer r7) {
            r6 = this;
            int r0 = r7.getCursor$ui_text_release()
            r1 = -1
            if (r0 != r1) goto Le
            int r0 = r7.getSelectionStart$ui_text_release()
            r7.setCursor$ui_text_release(r0)
        Le:
            int r0 = r7.getSelectionStart$ui_text_release()
            java.lang.String r2 = r7.toString()
            int r3 = r6.amount
            r4 = 0
            if (r3 <= 0) goto L27
        L1b:
            if (r4 >= r3) goto L34
            int r5 = androidx.compose.ui.text.JvmCharHelpers_androidKt.findFollowingBreak(r2, r0)
            if (r5 == r1) goto L34
            int r4 = r4 + 1
            r0 = r5
            goto L1b
        L27:
            int r3 = -r3
        L28:
            if (r4 >= r3) goto L34
            int r5 = androidx.compose.ui.text.JvmCharHelpers_androidKt.findPrecedingBreak(r2, r0)
            if (r5 == r1) goto L34
            int r4 = r4 + 1
            r0 = r5
            goto L28
        L34:
            r7.setCursor$ui_text_release(r0)
            return
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.text.input.MoveCursorCommand
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r3.amount
            androidx.compose.ui.text.input.MoveCursorCommand r4 = (androidx.compose.ui.text.input.MoveCursorCommand) r4
            int r4 = r4.amount
            if (r1 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int getAmount() {
            r1 = this;
            int r0 = r1.amount
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.amount
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MoveCursorCommand(amount="
            r0.<init>(r1)
            int r1 = r2.amount
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
