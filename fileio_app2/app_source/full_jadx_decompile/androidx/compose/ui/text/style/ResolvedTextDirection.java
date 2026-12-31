package androidx.compose.ui.text.style;
/* compiled from: ResolvedTextDirection.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/text/style/ResolvedTextDirection;", "", "(Ljava/lang/String;I)V", "Ltr", "Rtl", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum ResolvedTextDirection extends java.lang.Enum<androidx.compose.ui.text.style.ResolvedTextDirection> {
    private static final /* synthetic */ androidx.compose.ui.text.style.ResolvedTextDirection[] $VALUES = null;
    public static final androidx.compose.ui.text.style.ResolvedTextDirection Ltr = null;
    public static final androidx.compose.ui.text.style.ResolvedTextDirection Rtl = null;

    private static final /* synthetic */ androidx.compose.ui.text.style.ResolvedTextDirection[] $values() {
            androidx.compose.ui.text.style.ResolvedTextDirection r0 = androidx.compose.ui.text.style.ResolvedTextDirection.Ltr
            androidx.compose.ui.text.style.ResolvedTextDirection r1 = androidx.compose.ui.text.style.ResolvedTextDirection.Rtl
            androidx.compose.ui.text.style.ResolvedTextDirection[] r0 = new androidx.compose.ui.text.style.ResolvedTextDirection[]{r0, r1}
            return r0
    }

    static {
            androidx.compose.ui.text.style.ResolvedTextDirection r0 = new androidx.compose.ui.text.style.ResolvedTextDirection
            java.lang.String r1 = "Ltr"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.ui.text.style.ResolvedTextDirection.Ltr = r0
            androidx.compose.ui.text.style.ResolvedTextDirection r0 = new androidx.compose.ui.text.style.ResolvedTextDirection
            java.lang.String r1 = "Rtl"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.ui.text.style.ResolvedTextDirection.Rtl = r0
            androidx.compose.ui.text.style.ResolvedTextDirection[] r0 = $values()
            androidx.compose.ui.text.style.ResolvedTextDirection.$VALUES = r0
            return
    }

    ResolvedTextDirection(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.ui.text.style.ResolvedTextDirection valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.ui.text.style.ResolvedTextDirection> r0 = androidx.compose.ui.text.style.ResolvedTextDirection.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.ui.text.style.ResolvedTextDirection r1 = (androidx.compose.ui.text.style.ResolvedTextDirection) r1
            return r1
    }

    public static androidx.compose.ui.text.style.ResolvedTextDirection[] values() {
            androidx.compose.ui.text.style.ResolvedTextDirection[] r0 = androidx.compose.ui.text.style.ResolvedTextDirection.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.ui.text.style.ResolvedTextDirection[] r0 = (androidx.compose.ui.text.style.ResolvedTextDirection[]) r0
            return r0
    }
}
