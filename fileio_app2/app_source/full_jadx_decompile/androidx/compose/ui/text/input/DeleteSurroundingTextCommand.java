package androidx.compose.ui.text.input;
/* compiled from: EditCommand.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/text/input/DeleteSurroundingTextCommand;", "Landroidx/compose/ui/text/input/EditCommand;", "lengthBeforeCursor", "", "lengthAfterCursor", "(II)V", "getLengthAfterCursor", "()I", "getLengthBeforeCursor", "applyTo", "", "buffer", "Landroidx/compose/ui/text/input/EditingBuffer;", "equals", "", "other", "", "hashCode", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DeleteSurroundingTextCommand implements androidx.compose.ui.text.input.EditCommand {
    public static final int $stable = 0;
    private final int lengthAfterCursor;
    private final int lengthBeforeCursor;

    static {
            return
    }

    public DeleteSurroundingTextCommand(int r3, int r4) {
            r2 = this;
            r2.<init>()
            r2.lengthBeforeCursor = r3
            r2.lengthAfterCursor = r4
            if (r3 < 0) goto Lc
            if (r4 < 0) goto Lc
            return
        Lc:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r0 = " and "
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = " respectively."
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public void applyTo(androidx.compose.ui.text.input.EditingBuffer r4) {
            r3 = this;
            int r0 = r4.getSelectionEnd$ui_text_release()
            int r1 = r3.lengthAfterCursor
            int r2 = r0 + r1
            r0 = r0 ^ r2
            r1 = r1 ^ r2
            r0 = r0 & r1
            if (r0 >= 0) goto L11
            int r2 = r4.getLength$ui_text_release()
        L11:
            int r0 = r4.getSelectionEnd$ui_text_release()
            int r1 = r4.getLength$ui_text_release()
            int r1 = java.lang.Math.min(r2, r1)
            r4.delete$ui_text_release(r0, r1)
            int r0 = r4.getSelectionStart$ui_text_release()
            int r1 = r3.lengthBeforeCursor
            int r2 = r0 - r1
            r1 = r1 ^ r0
            r0 = r0 ^ r2
            r0 = r0 & r1
            r1 = 0
            if (r0 >= 0) goto L2f
            r2 = r1
        L2f:
            int r0 = java.lang.Math.max(r1, r2)
            int r1 = r4.getSelectionStart$ui_text_release()
            r4.delete$ui_text_release(r0, r1)
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.text.input.DeleteSurroundingTextCommand
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r4.lengthBeforeCursor
            androidx.compose.ui.text.input.DeleteSurroundingTextCommand r5 = (androidx.compose.ui.text.input.DeleteSurroundingTextCommand) r5
            int r3 = r5.lengthBeforeCursor
            if (r1 == r3) goto L13
            return r2
        L13:
            int r1 = r4.lengthAfterCursor
            int r5 = r5.lengthAfterCursor
            if (r1 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final int getLengthAfterCursor() {
            r1 = this;
            int r0 = r1.lengthAfterCursor
            return r0
    }

    public final int getLengthBeforeCursor() {
            r1 = this;
            int r0 = r1.lengthBeforeCursor
            return r0
    }

    public int hashCode() {
            r2 = this;
            int r0 = r2.lengthBeforeCursor
            int r0 = r0 * 31
            int r1 = r2.lengthAfterCursor
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DeleteSurroundingTextCommand(lengthBeforeCursor="
            r0.<init>(r1)
            int r1 = r2.lengthBeforeCursor
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", lengthAfterCursor="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.lengthAfterCursor
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
