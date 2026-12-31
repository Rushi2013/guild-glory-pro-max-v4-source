package androidx.compose.foundation.text.input.internal.undo;
/* compiled from: UndoManager.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u001d*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u001dB/\u0012\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00028\u0000¢\u0006\u0002\u0010\u0019J\u000b\u0010\u001a\u001a\u00028\u0000¢\u0006\u0002\u0010\u001bJ\u000b\u0010\u001c\u001a\u00028\u0000¢\u0006\u0002\u0010\u001bR\u0014\u0010\t\u001a\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/text/input/internal/undo/UndoManager;", "T", "", "initialUndoStack", "", "initialRedoStack", "capacity", "", "(Ljava/util/List;Ljava/util/List;I)V", "canRedo", "", "getCanRedo$foundation_release", "()Z", "canUndo", "getCanUndo$foundation_release", "redoStack", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "size", "getSize", "()I", "undoStack", "clearHistory", "", "record", "undoableAction", "(Ljava/lang/Object;)V", "redo", "()Ljava/lang/Object;", "undo", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class UndoManager<T> {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.text.input.internal.undo.UndoManager.Companion Companion = null;
    private final int capacity;
    private androidx.compose.runtime.snapshots.SnapshotStateList<T> redoStack;
    private androidx.compose.runtime.snapshots.SnapshotStateList<T> undoStack;

    /* compiled from: UndoManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J7\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\u0005\u0012\u0004\u0012\u00020\u00010\u0004\"\u0006\b\u0001\u0010\u0006\u0018\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/text/input/internal/undo/UndoManager$Companion;", "", "()V", "createSaver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/text/input/internal/undo/UndoManager;", "T", "itemSaver", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final /* synthetic */ <T> androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.text.input.internal.undo.UndoManager<T>, java.lang.Object> createSaver(androidx.compose.runtime.saveable.Saver<T, java.lang.Object> r2) {
                r1 = this;
                kotlin.jvm.internal.Intrinsics.needClassReification()
                androidx.compose.foundation.text.input.internal.undo.UndoManager$Companion$createSaver$1 r0 = new androidx.compose.foundation.text.input.internal.undo.UndoManager$Companion$createSaver$1
                r0.<init>(r2)
                androidx.compose.runtime.saveable.Saver r0 = (androidx.compose.runtime.saveable.Saver) r0
                return r0
        }
    }

    static {
            androidx.compose.foundation.text.input.internal.undo.UndoManager$Companion r0 = new androidx.compose.foundation.text.input.internal.undo.UndoManager$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.input.internal.undo.UndoManager.Companion = r0
            r0 = 8
            androidx.compose.foundation.text.input.internal.undo.UndoManager.$stable = r0
            return
    }

    public UndoManager() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public UndoManager(java.util.List<? extends T> r2, java.util.List<? extends T> r3, int r4) {
            r1 = this;
            r1.<init>()
            r1.capacity = r4
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = new androidx.compose.runtime.snapshots.SnapshotStateList
            r0.<init>()
            java.util.Collection r2 = (java.util.Collection) r2
            r0.addAll(r2)
            r1.undoStack = r0
            androidx.compose.runtime.snapshots.SnapshotStateList r2 = new androidx.compose.runtime.snapshots.SnapshotStateList
            r2.<init>()
            java.util.Collection r3 = (java.util.Collection) r3
            r2.addAll(r3)
            r1.redoStack = r2
            if (r4 < 0) goto L53
            int r2 = r1.getSize()
            if (r2 > r4) goto L26
            return
        L26:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Initial list of undo and redo operations have a size=("
            r2.<init>(r3)
            int r3 = r1.getSize()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = ") greater than the given capacity=("
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r3 = ")."
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L53:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Capacity must be a positive integer"
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    public /* synthetic */ UndoManager(java.util.List r1, java.util.List r2, int r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r5 = r4 & 1
            if (r5 == 0) goto L8
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L8:
            r5 = r4 & 2
            if (r5 == 0) goto L10
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L10:
            r4 = r4 & 4
            if (r4 == 0) goto L16
            r3 = 100
        L16:
            r0.<init>(r1, r2, r3)
            return
    }

    public static final /* synthetic */ int access$getCapacity$p(androidx.compose.foundation.text.input.internal.undo.UndoManager r0) {
            int r0 = r0.capacity
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.snapshots.SnapshotStateList access$getRedoStack$p(androidx.compose.foundation.text.input.internal.undo.UndoManager r0) {
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r0.redoStack
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.snapshots.SnapshotStateList access$getUndoStack$p(androidx.compose.foundation.text.input.internal.undo.UndoManager r0) {
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r0.undoStack
            return r0
    }

    public final void clearHistory() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r1.undoStack
            r0.clear()
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r1.redoStack
            r0.clear()
            return
    }

    public final boolean getCanRedo$foundation_release() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r1.redoStack
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    public final boolean getCanUndo$foundation_release() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r1.undoStack
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    public final int getSize() {
            r2 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r2.undoStack
            int r0 = r0.size()
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r1 = r2.redoStack
            int r1 = r1.size()
            int r0 = r0 + r1
            return r0
    }

    public final void record(T r3) {
            r2 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r2.redoStack
            r0.clear()
        L5:
            int r0 = r2.getSize()
            int r1 = r2.capacity
            int r1 = r1 + (-1)
            if (r0 <= r1) goto L17
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r2.undoStack
            java.util.List r0 = (java.util.List) r0
            kotlin.collections.CollectionsKt.removeFirst(r0)
            goto L5
        L17:
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r2.undoStack
            r0.add(r3)
            return
    }

    public final T redo() {
            r2 = this;
            boolean r0 = r2.getCanRedo$foundation_release()
            if (r0 == 0) goto L14
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r2.redoStack
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r0 = kotlin.collections.CollectionsKt.removeLast(r0)
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r1 = r2.undoStack
            r1.add(r0)
            return r0
        L14:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "It's an error to call redo while there is nothing to redo. Please first check `canRedo` value before calling the `redo` function."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final T undo() {
            r2 = this;
            boolean r0 = r2.getCanUndo$foundation_release()
            if (r0 == 0) goto L14
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r0 = r2.undoStack
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r0 = kotlin.collections.CollectionsKt.removeLast(r0)
            androidx.compose.runtime.snapshots.SnapshotStateList<T> r1 = r2.redoStack
            r1.add(r0)
            return r0
        L14:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "It's an error to call undo while there is nothing to undo. Please first check `canUndo` value before calling the `undo` function."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }
}
