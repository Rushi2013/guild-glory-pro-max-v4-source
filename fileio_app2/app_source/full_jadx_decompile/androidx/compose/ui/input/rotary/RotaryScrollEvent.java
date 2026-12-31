package androidx.compose.ui.input.rotary;
/* compiled from: RotaryScrollEvent.android.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/input/rotary/RotaryScrollEvent;", "", "verticalScrollPixels", "", "horizontalScrollPixels", "uptimeMillis", "", "inputDeviceId", "", "(FFJI)V", "getHorizontalScrollPixels", "()F", "getInputDeviceId", "()I", "getUptimeMillis", "()J", "getVerticalScrollPixels", "equals", "", "other", "hashCode", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RotaryScrollEvent {
    public static final int $stable = 0;
    private final float horizontalScrollPixels;
    private final int inputDeviceId;
    private final long uptimeMillis;
    private final float verticalScrollPixels;

    static {
            return
    }

    public RotaryScrollEvent(float r1, float r2, long r3, int r5) {
            r0 = this;
            r0.<init>()
            r0.verticalScrollPixels = r1
            r0.horizontalScrollPixels = r2
            r0.uptimeMillis = r3
            r0.inputDeviceId = r5
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.ui.input.rotary.RotaryScrollEvent
            if (r0 == 0) goto L26
            androidx.compose.ui.input.rotary.RotaryScrollEvent r5 = (androidx.compose.ui.input.rotary.RotaryScrollEvent) r5
            float r0 = r5.verticalScrollPixels
            float r1 = r4.verticalScrollPixels
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L26
            float r0 = r5.horizontalScrollPixels
            float r1 = r4.horizontalScrollPixels
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L26
            long r0 = r5.uptimeMillis
            long r2 = r4.uptimeMillis
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L26
            int r5 = r5.inputDeviceId
            int r0 = r4.inputDeviceId
            if (r5 != r0) goto L26
            r5 = 1
            goto L27
        L26:
            r5 = 0
        L27:
            return r5
    }

    public final float getHorizontalScrollPixels() {
            r1 = this;
            float r0 = r1.horizontalScrollPixels
            return r0
    }

    public final int getInputDeviceId() {
            r1 = this;
            int r0 = r1.inputDeviceId
            return r0
    }

    public final long getUptimeMillis() {
            r2 = this;
            long r0 = r2.uptimeMillis
            return r0
    }

    public final float getVerticalScrollPixels() {
            r1 = this;
            float r0 = r1.verticalScrollPixels
            return r0
    }

    public int hashCode() {
            r3 = this;
            float r0 = r3.verticalScrollPixels
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r3.horizontalScrollPixels
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.uptimeMillis
            int r1 = java.lang.Long.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.inputDeviceId
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RotaryScrollEvent(verticalScrollPixels="
            r0.<init>(r1)
            float r1 = r3.verticalScrollPixels
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ",horizontalScrollPixels="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r3.horizontalScrollPixels
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ",uptimeMillis="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.uptimeMillis
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ",deviceId="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.inputDeviceId
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
