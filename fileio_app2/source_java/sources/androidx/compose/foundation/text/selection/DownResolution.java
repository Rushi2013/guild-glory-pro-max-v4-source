package androidx.compose.foundation.text.selection;
/* compiled from: SelectionGestures.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/selection/DownResolution;", "", "(Ljava/lang/String;I)V", "Up", "Drag", "Timeout", "Cancel", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
enum DownResolution extends java.lang.Enum<androidx.compose.foundation.text.selection.DownResolution> {
    private static final /* synthetic */ androidx.compose.foundation.text.selection.DownResolution[] $VALUES = null;
    public static final androidx.compose.foundation.text.selection.DownResolution Cancel = null;
    public static final androidx.compose.foundation.text.selection.DownResolution Drag = null;
    public static final androidx.compose.foundation.text.selection.DownResolution Timeout = null;
    public static final androidx.compose.foundation.text.selection.DownResolution Up = null;

    private static final /* synthetic */ androidx.compose.foundation.text.selection.DownResolution[] $values() {
            androidx.compose.foundation.text.selection.DownResolution r0 = androidx.compose.foundation.text.selection.DownResolution.Up
            androidx.compose.foundation.text.selection.DownResolution r1 = androidx.compose.foundation.text.selection.DownResolution.Drag
            androidx.compose.foundation.text.selection.DownResolution r2 = androidx.compose.foundation.text.selection.DownResolution.Timeout
            androidx.compose.foundation.text.selection.DownResolution r3 = androidx.compose.foundation.text.selection.DownResolution.Cancel
            androidx.compose.foundation.text.selection.DownResolution[] r0 = new androidx.compose.foundation.text.selection.DownResolution[]{r0, r1, r2, r3}
            return r0
    }

    static {
            androidx.compose.foundation.text.selection.DownResolution r0 = new androidx.compose.foundation.text.selection.DownResolution
            java.lang.String r1 = "Up"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.selection.DownResolution.Up = r0
            androidx.compose.foundation.text.selection.DownResolution r0 = new androidx.compose.foundation.text.selection.DownResolution
            java.lang.String r1 = "Drag"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.selection.DownResolution.Drag = r0
            androidx.compose.foundation.text.selection.DownResolution r0 = new androidx.compose.foundation.text.selection.DownResolution
            java.lang.String r1 = "Timeout"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.selection.DownResolution.Timeout = r0
            androidx.compose.foundation.text.selection.DownResolution r0 = new androidx.compose.foundation.text.selection.DownResolution
            java.lang.String r1 = "Cancel"
            r2 = 3
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.selection.DownResolution.Cancel = r0
            androidx.compose.foundation.text.selection.DownResolution[] r0 = $values()
            androidx.compose.foundation.text.selection.DownResolution.$VALUES = r0
            return
    }

    DownResolution(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.foundation.text.selection.DownResolution valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.foundation.text.selection.DownResolution> r0 = androidx.compose.foundation.text.selection.DownResolution.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.foundation.text.selection.DownResolution r1 = (androidx.compose.foundation.text.selection.DownResolution) r1
            return r1
    }

    public static androidx.compose.foundation.text.selection.DownResolution[] values() {
            androidx.compose.foundation.text.selection.DownResolution[] r0 = androidx.compose.foundation.text.selection.DownResolution.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.foundation.text.selection.DownResolution[] r0 = (androidx.compose.foundation.text.selection.DownResolution[]) r0
            return r0
    }
}
