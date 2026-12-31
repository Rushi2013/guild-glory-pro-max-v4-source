package androidx.compose.ui.layout;
/* compiled from: Layout.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/layout/IntrinsicWidthHeight;", "", "(Ljava/lang/String;I)V", "Width", "Height", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum IntrinsicWidthHeight extends java.lang.Enum<androidx.compose.ui.layout.IntrinsicWidthHeight> {
    private static final /* synthetic */ androidx.compose.ui.layout.IntrinsicWidthHeight[] $VALUES = null;
    public static final androidx.compose.ui.layout.IntrinsicWidthHeight Height = null;
    public static final androidx.compose.ui.layout.IntrinsicWidthHeight Width = null;

    private static final /* synthetic */ androidx.compose.ui.layout.IntrinsicWidthHeight[] $values() {
            androidx.compose.ui.layout.IntrinsicWidthHeight r0 = androidx.compose.ui.layout.IntrinsicWidthHeight.Width
            androidx.compose.ui.layout.IntrinsicWidthHeight r1 = androidx.compose.ui.layout.IntrinsicWidthHeight.Height
            androidx.compose.ui.layout.IntrinsicWidthHeight[] r0 = new androidx.compose.ui.layout.IntrinsicWidthHeight[]{r0, r1}
            return r0
    }

    static {
            androidx.compose.ui.layout.IntrinsicWidthHeight r0 = new androidx.compose.ui.layout.IntrinsicWidthHeight
            java.lang.String r1 = "Width"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.ui.layout.IntrinsicWidthHeight.Width = r0
            androidx.compose.ui.layout.IntrinsicWidthHeight r0 = new androidx.compose.ui.layout.IntrinsicWidthHeight
            java.lang.String r1 = "Height"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.ui.layout.IntrinsicWidthHeight.Height = r0
            androidx.compose.ui.layout.IntrinsicWidthHeight[] r0 = $values()
            androidx.compose.ui.layout.IntrinsicWidthHeight.$VALUES = r0
            return
    }

    IntrinsicWidthHeight(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.ui.layout.IntrinsicWidthHeight valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.ui.layout.IntrinsicWidthHeight> r0 = androidx.compose.ui.layout.IntrinsicWidthHeight.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.ui.layout.IntrinsicWidthHeight r1 = (androidx.compose.ui.layout.IntrinsicWidthHeight) r1
            return r1
    }

    public static androidx.compose.ui.layout.IntrinsicWidthHeight[] values() {
            androidx.compose.ui.layout.IntrinsicWidthHeight[] r0 = androidx.compose.ui.layout.IntrinsicWidthHeight.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.ui.layout.IntrinsicWidthHeight[] r0 = (androidx.compose.ui.layout.IntrinsicWidthHeight[]) r0
            return r0
    }
}
