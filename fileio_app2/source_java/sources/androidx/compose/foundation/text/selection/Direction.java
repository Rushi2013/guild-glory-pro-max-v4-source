package androidx.compose.foundation.text.selection;
/* compiled from: SelectionLayout.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/selection/Direction;", "", "(Ljava/lang/String;I)V", "BEFORE", "ON", "AFTER", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum Direction extends java.lang.Enum<androidx.compose.foundation.text.selection.Direction> {
    private static final /* synthetic */ androidx.compose.foundation.text.selection.Direction[] $VALUES = null;
    public static final androidx.compose.foundation.text.selection.Direction AFTER = null;
    public static final androidx.compose.foundation.text.selection.Direction BEFORE = null;
    public static final androidx.compose.foundation.text.selection.Direction ON = null;

    private static final /* synthetic */ androidx.compose.foundation.text.selection.Direction[] $values() {
            androidx.compose.foundation.text.selection.Direction r0 = androidx.compose.foundation.text.selection.Direction.BEFORE
            androidx.compose.foundation.text.selection.Direction r1 = androidx.compose.foundation.text.selection.Direction.ON
            androidx.compose.foundation.text.selection.Direction r2 = androidx.compose.foundation.text.selection.Direction.AFTER
            androidx.compose.foundation.text.selection.Direction[] r0 = new androidx.compose.foundation.text.selection.Direction[]{r0, r1, r2}
            return r0
    }

    static {
            androidx.compose.foundation.text.selection.Direction r0 = new androidx.compose.foundation.text.selection.Direction
            java.lang.String r1 = "BEFORE"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.selection.Direction.BEFORE = r0
            androidx.compose.foundation.text.selection.Direction r0 = new androidx.compose.foundation.text.selection.Direction
            java.lang.String r1 = "ON"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.selection.Direction.ON = r0
            androidx.compose.foundation.text.selection.Direction r0 = new androidx.compose.foundation.text.selection.Direction
            java.lang.String r1 = "AFTER"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.selection.Direction.AFTER = r0
            androidx.compose.foundation.text.selection.Direction[] r0 = $values()
            androidx.compose.foundation.text.selection.Direction.$VALUES = r0
            return
    }

    Direction(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.foundation.text.selection.Direction valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.foundation.text.selection.Direction> r0 = androidx.compose.foundation.text.selection.Direction.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.foundation.text.selection.Direction r1 = (androidx.compose.foundation.text.selection.Direction) r1
            return r1
    }

    public static androidx.compose.foundation.text.selection.Direction[] values() {
            androidx.compose.foundation.text.selection.Direction[] r0 = androidx.compose.foundation.text.selection.Direction.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.foundation.text.selection.Direction[] r0 = (androidx.compose.foundation.text.selection.Direction[]) r0
            return r0
    }
}
