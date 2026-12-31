package androidx.compose.foundation.layout;
/* compiled from: Size.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/layout/Direction;", "", "(Ljava/lang/String;I)V", "Vertical", "Horizontal", "Both", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum Direction extends java.lang.Enum<androidx.compose.foundation.layout.Direction> {
    private static final /* synthetic */ androidx.compose.foundation.layout.Direction[] $VALUES = null;
    public static final androidx.compose.foundation.layout.Direction Both = null;
    public static final androidx.compose.foundation.layout.Direction Horizontal = null;
    public static final androidx.compose.foundation.layout.Direction Vertical = null;

    private static final /* synthetic */ androidx.compose.foundation.layout.Direction[] $values() {
            androidx.compose.foundation.layout.Direction r0 = androidx.compose.foundation.layout.Direction.Vertical
            androidx.compose.foundation.layout.Direction r1 = androidx.compose.foundation.layout.Direction.Horizontal
            androidx.compose.foundation.layout.Direction r2 = androidx.compose.foundation.layout.Direction.Both
            androidx.compose.foundation.layout.Direction[] r0 = new androidx.compose.foundation.layout.Direction[]{r0, r1, r2}
            return r0
    }

    static {
            androidx.compose.foundation.layout.Direction r0 = new androidx.compose.foundation.layout.Direction
            java.lang.String r1 = "Vertical"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.foundation.layout.Direction.Vertical = r0
            androidx.compose.foundation.layout.Direction r0 = new androidx.compose.foundation.layout.Direction
            java.lang.String r1 = "Horizontal"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.foundation.layout.Direction.Horizontal = r0
            androidx.compose.foundation.layout.Direction r0 = new androidx.compose.foundation.layout.Direction
            java.lang.String r1 = "Both"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.foundation.layout.Direction.Both = r0
            androidx.compose.foundation.layout.Direction[] r0 = $values()
            androidx.compose.foundation.layout.Direction.$VALUES = r0
            return
    }

    Direction(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.foundation.layout.Direction valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.foundation.layout.Direction> r0 = androidx.compose.foundation.layout.Direction.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.foundation.layout.Direction r1 = (androidx.compose.foundation.layout.Direction) r1
            return r1
    }

    public static androidx.compose.foundation.layout.Direction[] values() {
            androidx.compose.foundation.layout.Direction[] r0 = androidx.compose.foundation.layout.Direction.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.foundation.layout.Direction[] r0 = (androidx.compose.foundation.layout.Direction[]) r0
            return r0
    }
}
