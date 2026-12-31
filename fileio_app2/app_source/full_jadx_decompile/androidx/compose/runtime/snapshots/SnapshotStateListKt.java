package androidx.compose.runtime.snapshots;
/* compiled from: SnapshotStateList.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\b\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\b\u0010\u0004\u001a\u00020\u0003H\u0002\u001a\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"sync", "", "invalidIteratorSet", "", "modificationError", "validateRange", "", "index", "", "size", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SnapshotStateListKt {
    private static final java.lang.Object sync = null;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            androidx.compose.runtime.snapshots.SnapshotStateListKt.sync = r0
            return
    }

    public static final /* synthetic */ java.lang.Object access$getSync$p() {
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotStateListKt.sync
            return r0
    }

    public static final /* synthetic */ java.lang.Void access$invalidIteratorSet() {
            java.lang.Void r0 = invalidIteratorSet()
            return r0
    }

    public static final /* synthetic */ java.lang.Void access$modificationError() {
            java.lang.Void r0 = modificationError()
            return r0
    }

    public static final /* synthetic */ void access$validateRange(int r0, int r1) {
            validateRange(r0, r1)
            return
    }

    private static final java.lang.Void invalidIteratorSet() {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    private static final java.lang.Void modificationError() {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot modify a state list through an iterator"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    private static final void validateRange(int r3, int r4) {
            if (r3 < 0) goto L5
            if (r3 >= r4) goto L5
            return
        L5:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "index ("
            r1.<init>(r2)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r1 = ") is out of bound of [0, "
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.StringBuilder r3 = r3.append(r4)
            r4 = 41
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }
}
