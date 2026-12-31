package androidx.compose.ui.input.pointer.util;
/* compiled from: VelocityTracker.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/input/pointer/util/DataPointAtTime;", "", "time", "", "dataPoint", "", "(JF)V", "getDataPoint", "()F", "setDataPoint", "(F)V", "getTime", "()J", "setTime", "(J)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DataPointAtTime {
    public static final int $stable = 8;
    private float dataPoint;
    private long time;

    static {
            return
    }

    public DataPointAtTime(long r1, float r3) {
            r0 = this;
            r0.<init>()
            r0.time = r1
            r0.dataPoint = r3
            return
    }

    public static /* synthetic */ androidx.compose.ui.input.pointer.util.DataPointAtTime copy$default(androidx.compose.ui.input.pointer.util.DataPointAtTime r0, long r1, float r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            long r1 = r0.time
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lc
            float r3 = r0.dataPoint
        Lc:
            androidx.compose.ui.input.pointer.util.DataPointAtTime r0 = r0.copy(r1, r3)
            return r0
    }

    public final long component1() {
            r2 = this;
            long r0 = r2.time
            return r0
    }

    public final float component2() {
            r1 = this;
            float r0 = r1.dataPoint
            return r0
    }

    public final androidx.compose.ui.input.pointer.util.DataPointAtTime copy(long r2, float r4) {
            r1 = this;
            androidx.compose.ui.input.pointer.util.DataPointAtTime r0 = new androidx.compose.ui.input.pointer.util.DataPointAtTime
            r0.<init>(r2, r4)
            return r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.input.pointer.util.DataPointAtTime
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.input.pointer.util.DataPointAtTime r8 = (androidx.compose.ui.input.pointer.util.DataPointAtTime) r8
            long r3 = r7.time
            long r5 = r8.time
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L15
            return r2
        L15:
            float r1 = r7.dataPoint
            float r8 = r8.dataPoint
            int r8 = java.lang.Float.compare(r1, r8)
            if (r8 == 0) goto L20
            return r2
        L20:
            return r0
    }

    public final float getDataPoint() {
            r1 = this;
            float r0 = r1.dataPoint
            return r0
    }

    public final long getTime() {
            r2 = this;
            long r0 = r2.time
            return r0
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.time
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.dataPoint
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public final void setDataPoint(float r1) {
            r0 = this;
            r0.dataPoint = r1
            return
    }

    public final void setTime(long r1) {
            r0 = this;
            r0.time = r1
            return
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DataPointAtTime(time="
            r0.<init>(r1)
            long r1 = r3.time
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", dataPoint="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r3.dataPoint
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
