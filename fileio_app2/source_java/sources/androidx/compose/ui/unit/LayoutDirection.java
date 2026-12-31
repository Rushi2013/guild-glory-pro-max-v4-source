package androidx.compose.ui.unit;
/* compiled from: LayoutDirection.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/unit/LayoutDirection;", "", "(Ljava/lang/String;I)V", "Ltr", "Rtl", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum LayoutDirection extends java.lang.Enum<androidx.compose.ui.unit.LayoutDirection> {
    private static final /* synthetic */ androidx.compose.ui.unit.LayoutDirection[] $VALUES = null;
    public static final androidx.compose.ui.unit.LayoutDirection Ltr = null;
    public static final androidx.compose.ui.unit.LayoutDirection Rtl = null;

    private static final /* synthetic */ androidx.compose.ui.unit.LayoutDirection[] $values() {
            androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.unit.LayoutDirection.Ltr
            androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Rtl
            androidx.compose.ui.unit.LayoutDirection[] r0 = new androidx.compose.ui.unit.LayoutDirection[]{r0, r1}
            return r0
    }

    static {
            androidx.compose.ui.unit.LayoutDirection r0 = new androidx.compose.ui.unit.LayoutDirection
            java.lang.String r1 = "Ltr"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.ui.unit.LayoutDirection.Ltr = r0
            androidx.compose.ui.unit.LayoutDirection r0 = new androidx.compose.ui.unit.LayoutDirection
            java.lang.String r1 = "Rtl"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.ui.unit.LayoutDirection.Rtl = r0
            androidx.compose.ui.unit.LayoutDirection[] r0 = $values()
            androidx.compose.ui.unit.LayoutDirection.$VALUES = r0
            return
    }

    LayoutDirection(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.ui.unit.LayoutDirection valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.ui.unit.LayoutDirection> r0 = androidx.compose.ui.unit.LayoutDirection.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.ui.unit.LayoutDirection r1 = (androidx.compose.ui.unit.LayoutDirection) r1
            return r1
    }

    public static androidx.compose.ui.unit.LayoutDirection[] values() {
            androidx.compose.ui.unit.LayoutDirection[] r0 = androidx.compose.ui.unit.LayoutDirection.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.ui.unit.LayoutDirection[] r0 = (androidx.compose.ui.unit.LayoutDirection[]) r0
            return r0
    }
}
