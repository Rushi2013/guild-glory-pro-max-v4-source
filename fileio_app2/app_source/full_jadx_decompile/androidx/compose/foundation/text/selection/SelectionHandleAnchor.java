package androidx.compose.foundation.text.selection;
/* compiled from: SelectionHandles.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionHandleAnchor;", "", "(Ljava/lang/String;I)V", "Left", "Middle", "Right", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum SelectionHandleAnchor extends java.lang.Enum<androidx.compose.foundation.text.selection.SelectionHandleAnchor> {
    private static final /* synthetic */ androidx.compose.foundation.text.selection.SelectionHandleAnchor[] $VALUES = null;
    public static final androidx.compose.foundation.text.selection.SelectionHandleAnchor Left = null;
    public static final androidx.compose.foundation.text.selection.SelectionHandleAnchor Middle = null;
    public static final androidx.compose.foundation.text.selection.SelectionHandleAnchor Right = null;

    private static final /* synthetic */ androidx.compose.foundation.text.selection.SelectionHandleAnchor[] $values() {
            androidx.compose.foundation.text.selection.SelectionHandleAnchor r0 = androidx.compose.foundation.text.selection.SelectionHandleAnchor.Left
            androidx.compose.foundation.text.selection.SelectionHandleAnchor r1 = androidx.compose.foundation.text.selection.SelectionHandleAnchor.Middle
            androidx.compose.foundation.text.selection.SelectionHandleAnchor r2 = androidx.compose.foundation.text.selection.SelectionHandleAnchor.Right
            androidx.compose.foundation.text.selection.SelectionHandleAnchor[] r0 = new androidx.compose.foundation.text.selection.SelectionHandleAnchor[]{r0, r1, r2}
            return r0
    }

    static {
            androidx.compose.foundation.text.selection.SelectionHandleAnchor r0 = new androidx.compose.foundation.text.selection.SelectionHandleAnchor
            java.lang.String r1 = "Left"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.selection.SelectionHandleAnchor.Left = r0
            androidx.compose.foundation.text.selection.SelectionHandleAnchor r0 = new androidx.compose.foundation.text.selection.SelectionHandleAnchor
            java.lang.String r1 = "Middle"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.selection.SelectionHandleAnchor.Middle = r0
            androidx.compose.foundation.text.selection.SelectionHandleAnchor r0 = new androidx.compose.foundation.text.selection.SelectionHandleAnchor
            java.lang.String r1 = "Right"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.selection.SelectionHandleAnchor.Right = r0
            androidx.compose.foundation.text.selection.SelectionHandleAnchor[] r0 = $values()
            androidx.compose.foundation.text.selection.SelectionHandleAnchor.$VALUES = r0
            return
    }

    SelectionHandleAnchor(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.foundation.text.selection.SelectionHandleAnchor valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.foundation.text.selection.SelectionHandleAnchor> r0 = androidx.compose.foundation.text.selection.SelectionHandleAnchor.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.foundation.text.selection.SelectionHandleAnchor r1 = (androidx.compose.foundation.text.selection.SelectionHandleAnchor) r1
            return r1
    }

    public static androidx.compose.foundation.text.selection.SelectionHandleAnchor[] values() {
            androidx.compose.foundation.text.selection.SelectionHandleAnchor[] r0 = androidx.compose.foundation.text.selection.SelectionHandleAnchor.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.foundation.text.selection.SelectionHandleAnchor[] r0 = (androidx.compose.foundation.text.selection.SelectionHandleAnchor[]) r0
            return r0
    }
}
