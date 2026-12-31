package androidx.compose.ui.platform;
/* compiled from: TextToolbarStatus.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/platform/TextToolbarStatus;", "", "(Ljava/lang/String;I)V", "Shown", "Hidden", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum TextToolbarStatus extends java.lang.Enum<androidx.compose.ui.platform.TextToolbarStatus> {
    private static final /* synthetic */ androidx.compose.ui.platform.TextToolbarStatus[] $VALUES = null;
    public static final androidx.compose.ui.platform.TextToolbarStatus Hidden = null;
    public static final androidx.compose.ui.platform.TextToolbarStatus Shown = null;

    private static final /* synthetic */ androidx.compose.ui.platform.TextToolbarStatus[] $values() {
            androidx.compose.ui.platform.TextToolbarStatus r0 = androidx.compose.ui.platform.TextToolbarStatus.Shown
            androidx.compose.ui.platform.TextToolbarStatus r1 = androidx.compose.ui.platform.TextToolbarStatus.Hidden
            androidx.compose.ui.platform.TextToolbarStatus[] r0 = new androidx.compose.ui.platform.TextToolbarStatus[]{r0, r1}
            return r0
    }

    static {
            androidx.compose.ui.platform.TextToolbarStatus r0 = new androidx.compose.ui.platform.TextToolbarStatus
            java.lang.String r1 = "Shown"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.ui.platform.TextToolbarStatus.Shown = r0
            androidx.compose.ui.platform.TextToolbarStatus r0 = new androidx.compose.ui.platform.TextToolbarStatus
            java.lang.String r1 = "Hidden"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.ui.platform.TextToolbarStatus.Hidden = r0
            androidx.compose.ui.platform.TextToolbarStatus[] r0 = $values()
            androidx.compose.ui.platform.TextToolbarStatus.$VALUES = r0
            return
    }

    TextToolbarStatus(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.ui.platform.TextToolbarStatus valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.ui.platform.TextToolbarStatus> r0 = androidx.compose.ui.platform.TextToolbarStatus.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.ui.platform.TextToolbarStatus r1 = (androidx.compose.ui.platform.TextToolbarStatus) r1
            return r1
    }

    public static androidx.compose.ui.platform.TextToolbarStatus[] values() {
            androidx.compose.ui.platform.TextToolbarStatus[] r0 = androidx.compose.ui.platform.TextToolbarStatus.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.ui.platform.TextToolbarStatus[] r0 = (androidx.compose.ui.platform.TextToolbarStatus[]) r0
            return r0
    }
}
