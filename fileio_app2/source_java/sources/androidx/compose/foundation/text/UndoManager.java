package androidx.compose.foundation.text;
/* compiled from: UndoManager.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0019B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\b\u0010\u0015\u001a\u00020\u0010H\u0002J\u0018\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\bJ\b\u0010\u0018\u001a\u0004\u0018\u00010\u0013R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/text/UndoManager;", "", "maxStoredCharacters", "", "(I)V", "forceNextSnapshot", "", "lastSnapshot", "", "Ljava/lang/Long;", "getMaxStoredCharacters", "()I", "redoStack", "Landroidx/compose/foundation/text/UndoManager$Entry;", "storedCharacters", "undoStack", "", "makeSnapshot", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "redo", "removeLastUndo", "snapshotIfNeeded", "now", "undo", "Entry", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class UndoManager {
    public static final int $stable = 8;
    private boolean forceNextSnapshot;
    private java.lang.Long lastSnapshot;
    private final int maxStoredCharacters;
    private androidx.compose.foundation.text.UndoManager.Entry redoStack;
    private int storedCharacters;
    private androidx.compose.foundation.text.UndoManager.Entry undoStack;

    /* compiled from: UndoManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/text/UndoManager$Entry;", "", "next", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "(Landroidx/compose/foundation/text/UndoManager$Entry;Landroidx/compose/ui/text/input/TextFieldValue;)V", "getNext", "()Landroidx/compose/foundation/text/UndoManager$Entry;", "setNext", "(Landroidx/compose/foundation/text/UndoManager$Entry;)V", "getValue", "()Landroidx/compose/ui/text/input/TextFieldValue;", "setValue", "(Landroidx/compose/ui/text/input/TextFieldValue;)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class Entry {
        private androidx.compose.foundation.text.UndoManager.Entry next;
        private androidx.compose.ui.text.input.TextFieldValue value;

        public Entry(androidx.compose.foundation.text.UndoManager.Entry r1, androidx.compose.ui.text.input.TextFieldValue r2) {
                r0 = this;
                r0.<init>()
                r0.next = r1
                r0.value = r2
                return
        }

        public /* synthetic */ Entry(androidx.compose.foundation.text.UndoManager.Entry r1, androidx.compose.ui.text.input.TextFieldValue r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
                r0 = this;
                r3 = r3 & 1
                if (r3 == 0) goto L5
                r1 = 0
            L5:
                r0.<init>(r1, r2)
                return
        }

        public final androidx.compose.foundation.text.UndoManager.Entry getNext() {
                r1 = this;
                androidx.compose.foundation.text.UndoManager$Entry r0 = r1.next
                return r0
        }

        public final androidx.compose.ui.text.input.TextFieldValue getValue() {
                r1 = this;
                androidx.compose.ui.text.input.TextFieldValue r0 = r1.value
                return r0
        }

        public final void setNext(androidx.compose.foundation.text.UndoManager.Entry r1) {
                r0 = this;
                r0.next = r1
                return
        }

        public final void setValue(androidx.compose.ui.text.input.TextFieldValue r1) {
                r0 = this;
                r0.value = r1
                return
        }
    }

    static {
            return
    }

    public UndoManager() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            return
    }

    public UndoManager(int r1) {
            r0 = this;
            r0.<init>()
            r0.maxStoredCharacters = r1
            return
    }

    public /* synthetic */ UndoManager(int r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L7
            r1 = 100000(0x186a0, float:1.4013E-40)
        L7:
            r0.<init>(r1)
            return
    }

    private final void removeLastUndo() {
            r3 = this;
            androidx.compose.foundation.text.UndoManager$Entry r0 = r3.undoStack
            r1 = 0
            if (r0 == 0) goto La
            androidx.compose.foundation.text.UndoManager$Entry r2 = r0.getNext()
            goto Lb
        La:
            r2 = r1
        Lb:
            if (r2 != 0) goto Le
            return
        Le:
            if (r0 == 0) goto L1b
            androidx.compose.foundation.text.UndoManager$Entry r2 = r0.getNext()
            if (r2 == 0) goto L1b
            androidx.compose.foundation.text.UndoManager$Entry r2 = r2.getNext()
            goto L1c
        L1b:
            r2 = r1
        L1c:
            if (r2 == 0) goto L23
            androidx.compose.foundation.text.UndoManager$Entry r0 = r0.getNext()
            goto Le
        L23:
            if (r0 != 0) goto L26
            goto L29
        L26:
            r0.setNext(r1)
        L29:
            return
    }

    public static /* synthetic */ void snapshotIfNeeded$default(androidx.compose.foundation.text.UndoManager r0, androidx.compose.ui.text.input.TextFieldValue r1, long r2, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L8
            long r2 = androidx.compose.foundation.text.UndoManager_jvmKt.timeNowMillis()
        L8:
            r0.snapshotIfNeeded(r1, r2)
            return
    }

    public final void forceNextSnapshot() {
            r1 = this;
            r0 = 1
            r1.forceNextSnapshot = r0
            return
    }

    public final int getMaxStoredCharacters() {
            r1 = this;
            int r0 = r1.maxStoredCharacters
            return r0
    }

    public final void makeSnapshot(androidx.compose.ui.text.input.TextFieldValue r4) {
            r3 = this;
            r0 = 0
            r3.forceNextSnapshot = r0
            androidx.compose.foundation.text.UndoManager$Entry r0 = r3.undoStack
            r1 = 0
            if (r0 == 0) goto Ld
            androidx.compose.ui.text.input.TextFieldValue r0 = r0.getValue()
            goto Le
        Ld:
            r0 = r1
        Le:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L15
            return
        L15:
            java.lang.String r0 = r4.getText()
            androidx.compose.foundation.text.UndoManager$Entry r2 = r3.undoStack
            if (r2 == 0) goto L28
            androidx.compose.ui.text.input.TextFieldValue r2 = r2.getValue()
            if (r2 == 0) goto L28
            java.lang.String r2 = r2.getText()
            goto L29
        L28:
            r2 = r1
        L29:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L38
            androidx.compose.foundation.text.UndoManager$Entry r0 = r3.undoStack
            if (r0 != 0) goto L34
            goto L37
        L34:
            r0.setValue(r4)
        L37:
            return
        L38:
            androidx.compose.foundation.text.UndoManager$Entry r0 = r3.undoStack
            androidx.compose.foundation.text.UndoManager$Entry r2 = new androidx.compose.foundation.text.UndoManager$Entry
            r2.<init>(r0, r4)
            r3.undoStack = r2
            r3.redoStack = r1
            int r0 = r3.storedCharacters
            java.lang.String r4 = r4.getText()
            int r4 = r4.length()
            int r0 = r0 + r4
            r3.storedCharacters = r0
            int r4 = r3.maxStoredCharacters
            if (r0 <= r4) goto L57
            r3.removeLastUndo()
        L57:
            return
    }

    public final androidx.compose.ui.text.input.TextFieldValue redo() {
            r4 = this;
            androidx.compose.foundation.text.UndoManager$Entry r0 = r4.redoStack
            if (r0 == 0) goto L2d
            androidx.compose.foundation.text.UndoManager$Entry r1 = r0.getNext()
            r4.redoStack = r1
            androidx.compose.ui.text.input.TextFieldValue r1 = r0.getValue()
            androidx.compose.foundation.text.UndoManager$Entry r2 = r4.undoStack
            androidx.compose.foundation.text.UndoManager$Entry r3 = new androidx.compose.foundation.text.UndoManager$Entry
            r3.<init>(r2, r1)
            r4.undoStack = r3
            int r1 = r4.storedCharacters
            androidx.compose.ui.text.input.TextFieldValue r2 = r0.getValue()
            java.lang.String r2 = r2.getText()
            int r2 = r2.length()
            int r1 = r1 + r2
            r4.storedCharacters = r1
            androidx.compose.ui.text.input.TextFieldValue r0 = r0.getValue()
            goto L2e
        L2d:
            r0 = 0
        L2e:
            return r0
    }

    public final void snapshotIfNeeded(androidx.compose.ui.text.input.TextFieldValue r5, long r6) {
            r4 = this;
            boolean r0 = r4.forceNextSnapshot
            if (r0 != 0) goto L19
            java.lang.Long r0 = r4.lastSnapshot
            if (r0 == 0) goto Ld
            long r0 = r0.longValue()
            goto Lf
        Ld:
            r0 = 0
        Lf:
            int r2 = androidx.compose.foundation.text.UndoManagerKt.getSNAPSHOTS_INTERVAL_MILLIS()
            long r2 = (long) r2
            long r0 = r0 + r2
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 <= 0) goto L22
        L19:
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            r4.lastSnapshot = r6
            r4.makeSnapshot(r5)
        L22:
            return
    }

    public final androidx.compose.ui.text.input.TextFieldValue undo() {
            r4 = this;
            androidx.compose.foundation.text.UndoManager$Entry r0 = r4.undoStack
            r1 = 0
            if (r0 == 0) goto L30
            androidx.compose.foundation.text.UndoManager$Entry r2 = r0.getNext()
            if (r2 == 0) goto L30
            r4.undoStack = r2
            int r1 = r4.storedCharacters
            androidx.compose.ui.text.input.TextFieldValue r3 = r0.getValue()
            java.lang.String r3 = r3.getText()
            int r3 = r3.length()
            int r1 = r1 - r3
            r4.storedCharacters = r1
            androidx.compose.ui.text.input.TextFieldValue r0 = r0.getValue()
            androidx.compose.foundation.text.UndoManager$Entry r1 = r4.redoStack
            androidx.compose.foundation.text.UndoManager$Entry r3 = new androidx.compose.foundation.text.UndoManager$Entry
            r3.<init>(r1, r0)
            r4.redoStack = r3
            androidx.compose.ui.text.input.TextFieldValue r0 = r2.getValue()
            r1 = r0
        L30:
            return r1
    }
}
