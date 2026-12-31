package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutPinnableItem.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010)\u001a\u00020*J\b\u0010+\u001a\u00020\u0002H\u0016J\b\u0010,\u001a\u00020*H\u0016R/\u0010\n\u001a\u0004\u0018\u00010\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00118V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR/\u0010\u001b\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u0010\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010\"\u001a\u0004\u0018\u00010\u00012\b\u0010!\u001a\u0004\u0018\u00010\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010%\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00118B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010\u0018\u001a\u0004\b&\u0010\u0014\"\u0004\b'\u0010\u0016¨\u0006-"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItem;", "Landroidx/compose/ui/layout/PinnableContainer;", "Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList$PinnedItem;", "key", "", "pinnedItemList", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "(Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;)V", "<set-?>", "_parentPinnableContainer", "get_parentPinnableContainer", "()Landroidx/compose/ui/layout/PinnableContainer;", "set_parentPinnableContainer", "(Landroidx/compose/ui/layout/PinnableContainer;)V", "_parentPinnableContainer$delegate", "Landroidx/compose/runtime/MutableState;", "", "index", "getIndex", "()I", "setIndex", "(I)V", "index$delegate", "Landroidx/compose/runtime/MutableIntState;", "getKey", "()Ljava/lang/Object;", "parentHandle", "getParentHandle", "()Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", "setParentHandle", "(Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;)V", "parentHandle$delegate", "value", "parentPinnableContainer", "getParentPinnableContainer", "setParentPinnableContainer", "pinsCount", "getPinsCount", "setPinsCount", "pinsCount$delegate", "onDisposed", "", "pin", "release", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LazyLayoutPinnableItem implements androidx.compose.ui.layout.PinnableContainer, androidx.compose.ui.layout.PinnableContainer.PinnedHandle, androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem {
    private final androidx.compose.runtime.MutableState _parentPinnableContainer$delegate;
    private final androidx.compose.runtime.MutableIntState index$delegate;
    private final java.lang.Object key;
    private final androidx.compose.runtime.MutableState parentHandle$delegate;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList pinnedItemList;
    private final androidx.compose.runtime.MutableIntState pinsCount$delegate;

    public LazyLayoutPinnableItem(java.lang.Object r2, androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList r3) {
            r1 = this;
            r1.<init>()
            r1.key = r2
            r1.pinnedItemList = r3
            r2 = -1
            androidx.compose.runtime.MutableIntState r2 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r2)
            r1.index$delegate = r2
            r2 = 0
            androidx.compose.runtime.MutableIntState r2 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r2)
            r1.pinsCount$delegate = r2
            r2 = 0
            r3 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r2, r3, r2)
            r1.parentHandle$delegate = r0
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r2, r3, r2)
            r1._parentPinnableContainer$delegate = r2
            return
    }

    private final androidx.compose.ui.layout.PinnableContainer.PinnedHandle getParentHandle() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.parentHandle$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.layout.PinnableContainer$PinnedHandle r0 = (androidx.compose.ui.layout.PinnableContainer.PinnedHandle) r0
            return r0
    }

    private final int getPinsCount() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.pinsCount$delegate
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    private final androidx.compose.ui.layout.PinnableContainer get_parentPinnableContainer() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1._parentPinnableContainer$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.layout.PinnableContainer r0 = (androidx.compose.ui.layout.PinnableContainer) r0
            return r0
    }

    private final void setParentHandle(androidx.compose.ui.layout.PinnableContainer.PinnedHandle r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.parentHandle$delegate
            r0.setValue(r2)
            return
    }

    private final void setPinsCount(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.pinsCount$delegate
            r0.setIntValue(r2)
            return
    }

    private final void set_parentPinnableContainer(androidx.compose.ui.layout.PinnableContainer r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1._parentPinnableContainer$delegate
            r0.setValue(r2)
            return
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem
    public int getIndex() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.index$delegate
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem
    public java.lang.Object getKey() {
            r1 = this;
            java.lang.Object r0 = r1.key
            return r0
    }

    public final androidx.compose.ui.layout.PinnableContainer getParentPinnableContainer() {
            r1 = this;
            androidx.compose.ui.layout.PinnableContainer r0 = r1.get_parentPinnableContainer()
            return r0
    }

    public final void onDisposed() {
            r2 = this;
            int r0 = r2.getPinsCount()
            r1 = 0
        L5:
            if (r1 >= r0) goto Ld
            r2.release()
            int r1 = r1 + 1
            goto L5
        Ld:
            return
    }

    @Override // androidx.compose.ui.layout.PinnableContainer
    public androidx.compose.ui.layout.PinnableContainer.PinnedHandle pin() {
            r2 = this;
            int r0 = r2.getPinsCount()
            if (r0 != 0) goto L1d
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList r0 = r2.pinnedItemList
            r1 = r2
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem r1 = (androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem) r1
            r0.pin$foundation_release(r1)
            androidx.compose.ui.layout.PinnableContainer r0 = r2.getParentPinnableContainer()
            if (r0 == 0) goto L19
            androidx.compose.ui.layout.PinnableContainer$PinnedHandle r0 = r0.pin()
            goto L1a
        L19:
            r0 = 0
        L1a:
            r2.setParentHandle(r0)
        L1d:
            int r0 = r2.getPinsCount()
            int r0 = r0 + 1
            r2.setPinsCount(r0)
            r0 = r2
            androidx.compose.ui.layout.PinnableContainer$PinnedHandle r0 = (androidx.compose.ui.layout.PinnableContainer.PinnedHandle) r0
            return r0
    }

    @Override // androidx.compose.ui.layout.PinnableContainer.PinnedHandle
    public void release() {
            r2 = this;
            int r0 = r2.getPinsCount()
            if (r0 <= 0) goto L2b
            int r0 = r2.getPinsCount()
            int r0 = r0 + (-1)
            r2.setPinsCount(r0)
            int r0 = r2.getPinsCount()
            if (r0 != 0) goto L2a
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList r0 = r2.pinnedItemList
            r1 = r2
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList$PinnedItem r1 = (androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem) r1
            r0.release$foundation_release(r1)
            androidx.compose.ui.layout.PinnableContainer$PinnedHandle r0 = r2.getParentHandle()
            if (r0 == 0) goto L26
            r0.release()
        L26:
            r0 = 0
            r2.setParentHandle(r0)
        L2a:
            return
        L2b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Release should only be called once"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public void setIndex(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.index$delegate
            r0.setIntValue(r2)
            return
    }

    public final void setParentPinnableContainer(androidx.compose.ui.layout.PinnableContainer r7) {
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
            androidx.compose.ui.layout.PinnableContainer r5 = r6.get_parentPinnableContainer()     // Catch: java.lang.Throwable -> L3a
            if (r7 == r5) goto L34
            r6.set_parentPinnableContainer(r7)     // Catch: java.lang.Throwable -> L3a
            int r5 = r6.getPinsCount()     // Catch: java.lang.Throwable -> L3a
            if (r5 <= 0) goto L34
            androidx.compose.ui.layout.PinnableContainer$PinnedHandle r5 = r6.getParentHandle()     // Catch: java.lang.Throwable -> L3a
            if (r5 == 0) goto L2b
            r5.release()     // Catch: java.lang.Throwable -> L3a
        L2b:
            if (r7 == 0) goto L31
            androidx.compose.ui.layout.PinnableContainer$PinnedHandle r2 = r7.pin()     // Catch: java.lang.Throwable -> L3a
        L31:
            r6.setParentHandle(r2)     // Catch: java.lang.Throwable -> L3a
        L34:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3a
            r0.restoreNonObservable(r1, r4, r3)
            return
        L3a:
            r7 = move-exception
            r0.restoreNonObservable(r1, r4, r3)
            throw r7
    }
}
