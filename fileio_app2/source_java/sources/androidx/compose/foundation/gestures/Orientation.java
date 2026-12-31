package androidx.compose.foundation.gestures;
/* compiled from: Orientation.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/Orientation;", "", "(Ljava/lang/String;I)V", "Vertical", "Horizontal", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum Orientation extends java.lang.Enum<androidx.compose.foundation.gestures.Orientation> {
    private static final /* synthetic */ androidx.compose.foundation.gestures.Orientation[] $VALUES = null;
    public static final androidx.compose.foundation.gestures.Orientation Horizontal = null;
    public static final androidx.compose.foundation.gestures.Orientation Vertical = null;

    private static final /* synthetic */ androidx.compose.foundation.gestures.Orientation[] $values() {
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal
            androidx.compose.foundation.gestures.Orientation[] r0 = new androidx.compose.foundation.gestures.Orientation[]{r0, r1}
            return r0
    }

    static {
            androidx.compose.foundation.gestures.Orientation r0 = new androidx.compose.foundation.gestures.Orientation
            java.lang.String r1 = "Vertical"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.foundation.gestures.Orientation.Vertical = r0
            androidx.compose.foundation.gestures.Orientation r0 = new androidx.compose.foundation.gestures.Orientation
            java.lang.String r1 = "Horizontal"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.foundation.gestures.Orientation.Horizontal = r0
            androidx.compose.foundation.gestures.Orientation[] r0 = $values()
            androidx.compose.foundation.gestures.Orientation.$VALUES = r0
            return
    }

    Orientation(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.foundation.gestures.Orientation valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.foundation.gestures.Orientation> r0 = androidx.compose.foundation.gestures.Orientation.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.foundation.gestures.Orientation r1 = (androidx.compose.foundation.gestures.Orientation) r1
            return r1
    }

    public static androidx.compose.foundation.gestures.Orientation[] values() {
            androidx.compose.foundation.gestures.Orientation[] r0 = androidx.compose.foundation.gestures.Orientation.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.foundation.gestures.Orientation[] r0 = (androidx.compose.foundation.gestures.Orientation[]) r0
            return r0
    }
}
