package androidx.compose.runtime.snapshots;
/* compiled from: SnapshotIdSet.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0015\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¨\u0006\u0004"}, d2 = {"binarySearch", "", "", "value", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SnapshotIdSetKt {
    public static final int binarySearch(int[] r4, int r5) {
            int r0 = r4.length
            int r0 = r0 + (-1)
            r1 = 0
        L4:
            if (r1 > r0) goto L17
            int r2 = r1 + r0
            int r2 = r2 >>> 1
            r3 = r4[r2]
            if (r5 <= r3) goto L11
            int r1 = r2 + 1
            goto L4
        L11:
            if (r5 >= r3) goto L16
            int r0 = r2 + (-1)
            goto L4
        L16:
            return r2
        L17:
            int r1 = r1 + 1
            int r4 = -r1
            return r4
    }
}
