package androidx.compose.ui.text.input;
/* compiled from: EditCommand.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/text/input/SetComposingRegionCommand;", "Landroidx/compose/ui/text/input/EditCommand;", "start", "", "end", "(II)V", "getEnd", "()I", "getStart", "applyTo", "", "buffer", "Landroidx/compose/ui/text/input/EditingBuffer;", "equals", "", "other", "", "hashCode", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SetComposingRegionCommand implements androidx.compose.ui.text.input.EditCommand {
    public static final int $stable = 0;
    private final int end;
    private final int start;

    static {
            return
    }

    public SetComposingRegionCommand(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.start = r1
            r0.end = r2
            return
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public void applyTo(androidx.compose.ui.text.input.EditingBuffer r5) {
            r4 = this;
            boolean r0 = r5.hasComposition$ui_text_release()
            if (r0 == 0) goto L9
            r5.commitComposition$ui_text_release()
        L9:
            int r0 = r4.start
            int r1 = r5.getLength$ui_text_release()
            r2 = 0
            int r0 = kotlin.ranges.RangesKt.coerceIn(r0, r2, r1)
            int r1 = r4.end
            int r3 = r5.getLength$ui_text_release()
            int r1 = kotlin.ranges.RangesKt.coerceIn(r1, r2, r3)
            if (r0 == r1) goto L29
            if (r0 >= r1) goto L26
            r5.setComposition$ui_text_release(r0, r1)
            goto L29
        L26:
            r5.setComposition$ui_text_release(r1, r0)
        L29:
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.text.input.SetComposingRegionCommand
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r4.start
            androidx.compose.ui.text.input.SetComposingRegionCommand r5 = (androidx.compose.ui.text.input.SetComposingRegionCommand) r5
            int r3 = r5.start
            if (r1 == r3) goto L13
            return r2
        L13:
            int r1 = r4.end
            int r5 = r5.end
            if (r1 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final int getEnd() {
            r1 = this;
            int r0 = r1.end
            return r0
    }

    public final int getStart() {
            r1 = this;
            int r0 = r1.start
            return r0
    }

    public int hashCode() {
            r2 = this;
            int r0 = r2.start
            int r0 = r0 * 31
            int r1 = r2.end
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SetComposingRegionCommand(start="
            r0.<init>(r1)
            int r1 = r2.start
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", end="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.end
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
