package androidx.compose.ui.text.input;
/* compiled from: EditCommand.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0015\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/text/input/SetComposingTextCommand;", "Landroidx/compose/ui/text/input/EditCommand;", "text", "", "newCursorPosition", "", "(Ljava/lang/String;I)V", "annotatedString", "Landroidx/compose/ui/text/AnnotatedString;", "(Landroidx/compose/ui/text/AnnotatedString;I)V", "getAnnotatedString", "()Landroidx/compose/ui/text/AnnotatedString;", "getNewCursorPosition", "()I", "getText", "()Ljava/lang/String;", "applyTo", "", "buffer", "Landroidx/compose/ui/text/input/EditingBuffer;", "equals", "", "other", "", "hashCode", "toString", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SetComposingTextCommand implements androidx.compose.ui.text.input.EditCommand {
    public static final int $stable = 0;
    private final androidx.compose.ui.text.AnnotatedString annotatedString;
    private final int newCursorPosition;

    static {
            return
    }

    public SetComposingTextCommand(androidx.compose.ui.text.AnnotatedString r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.annotatedString = r1
            r0.newCursorPosition = r2
            return
    }

    public SetComposingTextCommand(java.lang.String r8, int r9) {
            r7 = this;
            androidx.compose.ui.text.AnnotatedString r6 = new androidx.compose.ui.text.AnnotatedString
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r7.<init>(r6, r9)
            return
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public void applyTo(androidx.compose.ui.text.input.EditingBuffer r5) {
            r4 = this;
            boolean r0 = r5.hasComposition$ui_text_release()
            if (r0 == 0) goto L32
            int r0 = r5.getCompositionStart$ui_text_release()
            int r1 = r5.getCompositionStart$ui_text_release()
            int r2 = r5.getCompositionEnd$ui_text_release()
            java.lang.String r3 = r4.getText()
            r5.replace$ui_text_release(r1, r2, r3)
            java.lang.String r1 = r4.getText()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L5d
            java.lang.String r1 = r4.getText()
            int r1 = r1.length()
            int r1 = r1 + r0
            r5.setComposition$ui_text_release(r0, r1)
            goto L5d
        L32:
            int r0 = r5.getSelectionStart$ui_text_release()
            int r1 = r5.getSelectionStart$ui_text_release()
            int r2 = r5.getSelectionEnd$ui_text_release()
            java.lang.String r3 = r4.getText()
            r5.replace$ui_text_release(r1, r2, r3)
            java.lang.String r1 = r4.getText()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L5d
            java.lang.String r1 = r4.getText()
            int r1 = r1.length()
            int r1 = r1 + r0
            r5.setComposition$ui_text_release(r0, r1)
        L5d:
            int r0 = r5.getCursor$ui_text_release()
            int r1 = r4.newCursorPosition
            if (r1 <= 0) goto L69
            int r0 = r0 + r1
            int r0 = r0 + (-1)
            goto L73
        L69:
            int r0 = r0 + r1
            java.lang.String r1 = r4.getText()
            int r1 = r1.length()
            int r0 = r0 - r1
        L73:
            r1 = 0
            int r2 = r5.getLength$ui_text_release()
            int r0 = kotlin.ranges.RangesKt.coerceIn(r0, r1, r2)
            r5.setCursor$ui_text_release(r0)
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.text.input.SetComposingTextCommand
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.lang.String r1 = r4.getText()
            androidx.compose.ui.text.input.SetComposingTextCommand r5 = (androidx.compose.ui.text.input.SetComposingTextCommand) r5
            java.lang.String r3 = r5.getText()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L1b
            return r2
        L1b:
            int r1 = r4.newCursorPosition
            int r5 = r5.newCursorPosition
            if (r1 == r5) goto L22
            return r2
        L22:
            return r0
    }

    public final androidx.compose.ui.text.AnnotatedString getAnnotatedString() {
            r1 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r1.annotatedString
            return r0
    }

    public final int getNewCursorPosition() {
            r1 = this;
            int r0 = r1.newCursorPosition
            return r0
    }

    public final java.lang.String getText() {
            r1 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r1.annotatedString
            java.lang.String r0 = r0.getText()
            return r0
    }

    public int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.getText()
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r1 = r2.newCursorPosition
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SetComposingTextCommand(text='"
            r0.<init>(r1)
            java.lang.String r1 = r2.getText()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "', newCursorPosition="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.newCursorPosition
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
