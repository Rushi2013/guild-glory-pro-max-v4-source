package androidx.compose.foundation.text.input;
/* compiled from: TextUndoManager.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB!\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\u000e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0003J\u000e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cR\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\nR/\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u00038B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/text/input/TextUndoManager;", "", "initialStagingUndo", "Landroidx/compose/foundation/text/input/internal/undo/TextUndoOperation;", "undoManager", "Landroidx/compose/foundation/text/input/internal/undo/UndoManager;", "(Landroidx/compose/foundation/text/input/internal/undo/TextUndoOperation;Landroidx/compose/foundation/text/input/internal/undo/UndoManager;)V", "canRedo", "", "getCanRedo", "()Z", "canUndo", "getCanUndo", "<set-?>", "stagingUndo", "getStagingUndo", "()Landroidx/compose/foundation/text/input/internal/undo/TextUndoOperation;", "setStagingUndo", "(Landroidx/compose/foundation/text/input/internal/undo/TextUndoOperation;)V", "stagingUndo$delegate", "Landroidx/compose/runtime/MutableState;", "clearHistory", "", "flush", "record", "op", "redo", "state", "Landroidx/compose/foundation/text/input/TextFieldState;", "undo", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextUndoManager {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.text.input.TextUndoManager.Companion Companion = null;
    private final androidx.compose.runtime.MutableState stagingUndo$delegate;
    private final androidx.compose.foundation.text.input.internal.undo.UndoManager<androidx.compose.foundation.text.input.internal.undo.TextUndoOperation> undoManager;

    /* compiled from: TextUndoManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/text/input/TextUndoManager$Companion;", "", "()V", "Saver", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {

        /* compiled from: TextUndoManager.kt */
        @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016J\u0014\u0010\n\u001a\u00020\u0003*\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0002H\u0016R \u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/text/input/TextUndoManager$Companion$Saver;", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/text/input/TextUndoManager;", "", "()V", "undoManagerSaver", "Landroidx/compose/foundation/text/input/internal/undo/UndoManager;", "Landroidx/compose/foundation/text/input/internal/undo/TextUndoOperation;", "restore", "value", "save", "Landroidx/compose/runtime/saveable/SaverScope;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public static final class Saver implements androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.text.input.TextUndoManager, java.lang.Object> {
            public static final int $stable = 0;
            public static final androidx.compose.foundation.text.input.TextUndoManager.Companion.Saver INSTANCE = null;
            private static final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.text.input.internal.undo.UndoManager<androidx.compose.foundation.text.input.internal.undo.TextUndoOperation>, java.lang.Object> undoManagerSaver = null;

            static {
                    androidx.compose.foundation.text.input.TextUndoManager$Companion$Saver r0 = new androidx.compose.foundation.text.input.TextUndoManager$Companion$Saver
                    r0.<init>()
                    androidx.compose.foundation.text.input.TextUndoManager.Companion.Saver.INSTANCE = r0
                    androidx.compose.foundation.text.input.internal.undo.UndoManager$Companion r0 = androidx.compose.foundation.text.input.internal.undo.UndoManager.Companion
                    androidx.compose.foundation.text.input.internal.undo.TextUndoOperation$Companion r0 = androidx.compose.foundation.text.input.internal.undo.TextUndoOperation.Companion
                    androidx.compose.runtime.saveable.Saver r0 = r0.getSaver()
                    androidx.compose.foundation.text.input.TextUndoManager$Companion$Saver$special$$inlined$createSaver$1 r1 = new androidx.compose.foundation.text.input.TextUndoManager$Companion$Saver$special$$inlined$createSaver$1
                    r1.<init>(r0)
                    androidx.compose.runtime.saveable.Saver r1 = (androidx.compose.runtime.saveable.Saver) r1
                    androidx.compose.foundation.text.input.TextUndoManager.Companion.Saver.undoManagerSaver = r1
                    r0 = 8
                    androidx.compose.foundation.text.input.TextUndoManager.Companion.Saver.$stable = r0
                    return
            }

            private Saver() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // androidx.compose.runtime.saveable.Saver
            public androidx.compose.foundation.text.input.TextUndoManager restore(java.lang.Object r3) {
                    r2 = this;
                    java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.List<*>"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
                    java.util.List r3 = (java.util.List) r3
                    r0 = 0
                    java.lang.Object r0 = r3.get(r0)
                    r1 = 1
                    java.lang.Object r3 = r3.get(r1)
                    if (r0 == 0) goto L20
                    androidx.compose.foundation.text.input.internal.undo.TextUndoOperation$Companion r1 = androidx.compose.foundation.text.input.internal.undo.TextUndoOperation.Companion
                    androidx.compose.runtime.saveable.Saver r1 = r1.getSaver()
                    java.lang.Object r0 = r1.restore(r0)
                    androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r0 = (androidx.compose.foundation.text.input.internal.undo.TextUndoOperation) r0
                    goto L21
                L20:
                    r0 = 0
                L21:
                    androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.text.input.internal.undo.UndoManager<androidx.compose.foundation.text.input.internal.undo.TextUndoOperation>, java.lang.Object> r1 = androidx.compose.foundation.text.input.TextUndoManager.Companion.Saver.undoManagerSaver
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                    java.lang.Object r3 = r1.restore(r3)
                    androidx.compose.foundation.text.input.internal.undo.UndoManager r3 = (androidx.compose.foundation.text.input.internal.undo.UndoManager) r3
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                    androidx.compose.foundation.text.input.TextUndoManager r1 = new androidx.compose.foundation.text.input.TextUndoManager
                    r1.<init>(r0, r3)
                    return r1
            }

            @Override // androidx.compose.runtime.saveable.Saver
            public /* bridge */ /* synthetic */ androidx.compose.foundation.text.input.TextUndoManager restore(java.lang.Object r1) {
                    r0 = this;
                    androidx.compose.foundation.text.input.TextUndoManager r1 = r0.restore(r1)
                    return r1
            }

            /* renamed from: save  reason: avoid collision after fix types in other method */
            public java.lang.Object save2(androidx.compose.runtime.saveable.SaverScope r3, androidx.compose.foundation.text.input.TextUndoManager r4) {
                    r2 = this;
                    androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r0 = androidx.compose.foundation.text.input.TextUndoManager.access$getStagingUndo(r4)
                    if (r0 == 0) goto L11
                    androidx.compose.foundation.text.input.internal.undo.TextUndoOperation$Companion r1 = androidx.compose.foundation.text.input.internal.undo.TextUndoOperation.Companion
                    androidx.compose.runtime.saveable.Saver r1 = r1.getSaver()
                    java.lang.Object r0 = r1.save(r3, r0)
                    goto L12
                L11:
                    r0 = 0
                L12:
                    androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.text.input.internal.undo.UndoManager<androidx.compose.foundation.text.input.internal.undo.TextUndoOperation>, java.lang.Object> r1 = androidx.compose.foundation.text.input.TextUndoManager.Companion.Saver.undoManagerSaver
                    androidx.compose.foundation.text.input.internal.undo.UndoManager r4 = androidx.compose.foundation.text.input.TextUndoManager.access$getUndoManager$p(r4)
                    java.lang.Object r3 = r1.save(r3, r4)
                    java.lang.Object[] r3 = new java.lang.Object[]{r0, r3}
                    java.util.List r3 = kotlin.collections.CollectionsKt.listOf(r3)
                    return r3
            }

            @Override // androidx.compose.runtime.saveable.Saver
            public /* bridge */ /* synthetic */ java.lang.Object save(androidx.compose.runtime.saveable.SaverScope r1, androidx.compose.foundation.text.input.TextUndoManager r2) {
                    r0 = this;
                    androidx.compose.foundation.text.input.TextUndoManager r2 = (androidx.compose.foundation.text.input.TextUndoManager) r2
                    java.lang.Object r1 = r0.save2(r1, r2)
                    return r1
            }
        }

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
    }

    static {
            androidx.compose.foundation.text.input.TextUndoManager$Companion r0 = new androidx.compose.foundation.text.input.TextUndoManager$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.input.TextUndoManager.Companion = r0
            r0 = 8
            androidx.compose.foundation.text.input.TextUndoManager.$stable = r0
            return
    }

    public TextUndoManager() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public TextUndoManager(androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r2, androidx.compose.foundation.text.input.internal.undo.UndoManager<androidx.compose.foundation.text.input.internal.undo.TextUndoOperation> r3) {
            r1 = this;
            r1.<init>()
            r1.undoManager = r3
            r3 = 0
            r0 = 2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r3, r0, r3)
            r1.stagingUndo$delegate = r2
            return
    }

    public /* synthetic */ TextUndoManager(androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r7, androidx.compose.foundation.text.input.internal.undo.UndoManager r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
            r6 = this;
            r10 = r9 & 1
            if (r10 == 0) goto L5
            r7 = 0
        L5:
            r9 = r9 & 2
            if (r9 == 0) goto L15
            androidx.compose.foundation.text.input.internal.undo.UndoManager r8 = new androidx.compose.foundation.text.input.internal.undo.UndoManager
            r4 = 3
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 100
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5)
        L15:
            r6.<init>(r7, r8)
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.undo.TextUndoOperation access$getStagingUndo(androidx.compose.foundation.text.input.TextUndoManager r0) {
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r0 = r0.getStagingUndo()
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.undo.UndoManager access$getUndoManager$p(androidx.compose.foundation.text.input.TextUndoManager r0) {
            androidx.compose.foundation.text.input.internal.undo.UndoManager<androidx.compose.foundation.text.input.internal.undo.TextUndoOperation> r0 = r0.undoManager
            return r0
    }

    private final void flush() {
            r6 = this;
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r1 = r0.getCurrentThreadSnapshot()
            r2 = 0
            if (r1 == 0) goto Le
            kotlin.jvm.functions.Function1 r3 = r1.getReadObserver()
            goto Lf
        Le:
            r3 = r2
        Lf:
            androidx.compose.runtime.snapshots.Snapshot r4 = r0.makeCurrentNonObservable(r1)
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r5 = r6.getStagingUndo()     // Catch: java.lang.Throwable -> L25
            r0.restoreNonObservable(r1, r4, r3)
            if (r5 == 0) goto L21
            androidx.compose.foundation.text.input.internal.undo.UndoManager<androidx.compose.foundation.text.input.internal.undo.TextUndoOperation> r0 = r6.undoManager
            r0.record(r5)
        L21:
            r6.setStagingUndo(r2)
            return
        L25:
            r2 = move-exception
            r0.restoreNonObservable(r1, r4, r3)
            throw r2
    }

    private final androidx.compose.foundation.text.input.internal.undo.TextUndoOperation getStagingUndo() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.stagingUndo$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r0 = (androidx.compose.foundation.text.input.internal.undo.TextUndoOperation) r0
            return r0
    }

    private final void setStagingUndo(androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.stagingUndo$delegate
            r0.setValue(r2)
            return
    }

    public final void clearHistory() {
            r1 = this;
            r0 = 0
            r1.setStagingUndo(r0)
            androidx.compose.foundation.text.input.internal.undo.UndoManager<androidx.compose.foundation.text.input.internal.undo.TextUndoOperation> r0 = r1.undoManager
            r0.clearHistory()
            return
    }

    public final boolean getCanRedo() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.undo.UndoManager<androidx.compose.foundation.text.input.internal.undo.TextUndoOperation> r0 = r1.undoManager
            boolean r0 = r0.getCanRedo$foundation_release()
            if (r0 == 0) goto L10
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r0 = r1.getStagingUndo()
            if (r0 != 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            return r0
    }

    public final boolean getCanUndo() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.undo.UndoManager<androidx.compose.foundation.text.input.internal.undo.TextUndoOperation> r0 = r1.undoManager
            boolean r0 = r0.getCanUndo$foundation_release()
            if (r0 != 0) goto L11
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r0 = r1.getStagingUndo()
            if (r0 == 0) goto Lf
            goto L11
        Lf:
            r0 = 0
            goto L12
        L11:
            r0 = 1
        L12:
            return r0
    }

    public final void record(androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r6) {
            r5 = this;
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r1 = r0.getCurrentThreadSnapshot()
            if (r1 == 0) goto Ld
            kotlin.jvm.functions.Function1 r2 = r1.getReadObserver()
            goto Le
        Ld:
            r2 = 0
        Le:
            androidx.compose.runtime.snapshots.Snapshot r3 = r0.makeCurrentNonObservable(r1)
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r4 = r5.getStagingUndo()     // Catch: java.lang.Throwable -> L30
            r0.restoreNonObservable(r1, r3, r2)
            if (r4 != 0) goto L1f
            r5.setStagingUndo(r6)
            return
        L1f:
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r0 = androidx.compose.foundation.text.input.TextUndoManagerKt.merge(r4, r6)
            if (r0 == 0) goto L29
            r5.setStagingUndo(r0)
            return
        L29:
            r5.flush()
            r5.setStagingUndo(r6)
            return
        L30:
            r6 = move-exception
            r0.restoreNonObservable(r1, r3, r2)
            throw r6
    }

    public final void redo(androidx.compose.foundation.text.input.TextFieldState r2) {
            r1 = this;
            boolean r0 = r1.getCanRedo()
            if (r0 != 0) goto L7
            return
        L7:
            androidx.compose.foundation.text.input.internal.undo.UndoManager<androidx.compose.foundation.text.input.internal.undo.TextUndoOperation> r0 = r1.undoManager
            java.lang.Object r0 = r0.redo()
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r0 = (androidx.compose.foundation.text.input.internal.undo.TextUndoOperation) r0
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperationKt.redo(r2, r0)
            return
    }

    public final void undo(androidx.compose.foundation.text.input.TextFieldState r2) {
            r1 = this;
            boolean r0 = r1.getCanUndo()
            if (r0 != 0) goto L7
            return
        L7:
            r1.flush()
            androidx.compose.foundation.text.input.internal.undo.UndoManager<androidx.compose.foundation.text.input.internal.undo.TextUndoOperation> r0 = r1.undoManager
            java.lang.Object r0 = r0.undo()
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperation r0 = (androidx.compose.foundation.text.input.internal.undo.TextUndoOperation) r0
            androidx.compose.foundation.text.input.internal.undo.TextUndoOperationKt.undo(r2, r0)
            return
    }
}
