package androidx.compose.foundation.layout;
/* compiled from: RowColumnImpl.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/layout/LayoutOrientation;", "", "(Ljava/lang/String;I)V", "Horizontal", "Vertical", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum LayoutOrientation extends java.lang.Enum<androidx.compose.foundation.layout.LayoutOrientation> {
    private static final /* synthetic */ androidx.compose.foundation.layout.LayoutOrientation[] $VALUES = null;
    public static final androidx.compose.foundation.layout.LayoutOrientation Horizontal = null;
    public static final androidx.compose.foundation.layout.LayoutOrientation Vertical = null;

    private static final /* synthetic */ androidx.compose.foundation.layout.LayoutOrientation[] $values() {
            androidx.compose.foundation.layout.LayoutOrientation r0 = androidx.compose.foundation.layout.LayoutOrientation.Horizontal
            androidx.compose.foundation.layout.LayoutOrientation r1 = androidx.compose.foundation.layout.LayoutOrientation.Vertical
            androidx.compose.foundation.layout.LayoutOrientation[] r0 = new androidx.compose.foundation.layout.LayoutOrientation[]{r0, r1}
            return r0
    }

    static {
            androidx.compose.foundation.layout.LayoutOrientation r0 = new androidx.compose.foundation.layout.LayoutOrientation
            java.lang.String r1 = "Horizontal"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.foundation.layout.LayoutOrientation.Horizontal = r0
            androidx.compose.foundation.layout.LayoutOrientation r0 = new androidx.compose.foundation.layout.LayoutOrientation
            java.lang.String r1 = "Vertical"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.foundation.layout.LayoutOrientation.Vertical = r0
            androidx.compose.foundation.layout.LayoutOrientation[] r0 = $values()
            androidx.compose.foundation.layout.LayoutOrientation.$VALUES = r0
            return
    }

    LayoutOrientation(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.foundation.layout.LayoutOrientation valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.foundation.layout.LayoutOrientation> r0 = androidx.compose.foundation.layout.LayoutOrientation.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.foundation.layout.LayoutOrientation r1 = (androidx.compose.foundation.layout.LayoutOrientation) r1
            return r1
    }

    public static androidx.compose.foundation.layout.LayoutOrientation[] values() {
            androidx.compose.foundation.layout.LayoutOrientation[] r0 = androidx.compose.foundation.layout.LayoutOrientation.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.foundation.layout.LayoutOrientation[] r0 = (androidx.compose.foundation.layout.LayoutOrientation[]) r0
            return r0
    }
}
