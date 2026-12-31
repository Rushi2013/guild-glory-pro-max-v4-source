package androidx.compose.foundation.text.selection;
/* compiled from: SelectionLayout.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/selection/CrossStatus;", "", "(Ljava/lang/String;I)V", "CROSSED", "NOT_CROSSED", "COLLAPSED", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum CrossStatus extends java.lang.Enum<androidx.compose.foundation.text.selection.CrossStatus> {
    private static final /* synthetic */ androidx.compose.foundation.text.selection.CrossStatus[] $VALUES = null;
    public static final androidx.compose.foundation.text.selection.CrossStatus COLLAPSED = null;
    public static final androidx.compose.foundation.text.selection.CrossStatus CROSSED = null;
    public static final androidx.compose.foundation.text.selection.CrossStatus NOT_CROSSED = null;

    private static final /* synthetic */ androidx.compose.foundation.text.selection.CrossStatus[] $values() {
            androidx.compose.foundation.text.selection.CrossStatus r0 = androidx.compose.foundation.text.selection.CrossStatus.CROSSED
            androidx.compose.foundation.text.selection.CrossStatus r1 = androidx.compose.foundation.text.selection.CrossStatus.NOT_CROSSED
            androidx.compose.foundation.text.selection.CrossStatus r2 = androidx.compose.foundation.text.selection.CrossStatus.COLLAPSED
            androidx.compose.foundation.text.selection.CrossStatus[] r0 = new androidx.compose.foundation.text.selection.CrossStatus[]{r0, r1, r2}
            return r0
    }

    static {
            androidx.compose.foundation.text.selection.CrossStatus r0 = new androidx.compose.foundation.text.selection.CrossStatus
            java.lang.String r1 = "CROSSED"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.selection.CrossStatus.CROSSED = r0
            androidx.compose.foundation.text.selection.CrossStatus r0 = new androidx.compose.foundation.text.selection.CrossStatus
            java.lang.String r1 = "NOT_CROSSED"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.selection.CrossStatus.NOT_CROSSED = r0
            androidx.compose.foundation.text.selection.CrossStatus r0 = new androidx.compose.foundation.text.selection.CrossStatus
            java.lang.String r1 = "COLLAPSED"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.selection.CrossStatus.COLLAPSED = r0
            androidx.compose.foundation.text.selection.CrossStatus[] r0 = $values()
            androidx.compose.foundation.text.selection.CrossStatus.$VALUES = r0
            return
    }

    CrossStatus(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.foundation.text.selection.CrossStatus valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.foundation.text.selection.CrossStatus> r0 = androidx.compose.foundation.text.selection.CrossStatus.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.foundation.text.selection.CrossStatus r1 = (androidx.compose.foundation.text.selection.CrossStatus) r1
            return r1
    }

    public static androidx.compose.foundation.text.selection.CrossStatus[] values() {
            androidx.compose.foundation.text.selection.CrossStatus[] r0 = androidx.compose.foundation.text.selection.CrossStatus.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.foundation.text.selection.CrossStatus[] r0 = (androidx.compose.foundation.text.selection.CrossStatus[]) r0
            return r0
    }
}
