package androidx.compose.runtime.snapshots;
/* compiled from: Snapshot.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/snapshots/StateObject;", "", "firstStateRecord", "Landroidx/compose/runtime/snapshots/StateRecord;", "getFirstStateRecord", "()Landroidx/compose/runtime/snapshots/StateRecord;", "mergeRecords", "previous", "current", "applied", "prependStateRecord", "", "value", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface StateObject {

    /* compiled from: Snapshot.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static androidx.compose.runtime.snapshots.StateRecord mergeRecords(androidx.compose.runtime.snapshots.StateObject r0, androidx.compose.runtime.snapshots.StateRecord r1, androidx.compose.runtime.snapshots.StateRecord r2, androidx.compose.runtime.snapshots.StateRecord r3) {
                androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.StateObject.access$mergeRecords$jd(r0, r1, r2, r3)
                return r0
        }
    }

    static /* synthetic */ androidx.compose.runtime.snapshots.StateRecord access$mergeRecords$jd(androidx.compose.runtime.snapshots.StateObject r0, androidx.compose.runtime.snapshots.StateRecord r1, androidx.compose.runtime.snapshots.StateRecord r2, androidx.compose.runtime.snapshots.StateRecord r3) {
            androidx.compose.runtime.snapshots.StateRecord r0 = super.mergeRecords(r1, r2, r3)
            return r0
    }

    androidx.compose.runtime.snapshots.StateRecord getFirstStateRecord();

    default androidx.compose.runtime.snapshots.StateRecord mergeRecords(androidx.compose.runtime.snapshots.StateRecord r1, androidx.compose.runtime.snapshots.StateRecord r2, androidx.compose.runtime.snapshots.StateRecord r3) {
            r0 = this;
            r1 = 0
            return r1
    }

    void prependStateRecord(androidx.compose.runtime.snapshots.StateRecord r1);
}
