package androidx.compose.foundation.layout;
/* compiled from: Intrinsic.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/layout/IntrinsicSize;", "", "(Ljava/lang/String;I)V", "Min", "Max", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum IntrinsicSize extends java.lang.Enum<androidx.compose.foundation.layout.IntrinsicSize> {
    private static final /* synthetic */ androidx.compose.foundation.layout.IntrinsicSize[] $VALUES = null;
    public static final androidx.compose.foundation.layout.IntrinsicSize Max = null;
    public static final androidx.compose.foundation.layout.IntrinsicSize Min = null;

    private static final /* synthetic */ androidx.compose.foundation.layout.IntrinsicSize[] $values() {
            androidx.compose.foundation.layout.IntrinsicSize r0 = androidx.compose.foundation.layout.IntrinsicSize.Min
            androidx.compose.foundation.layout.IntrinsicSize r1 = androidx.compose.foundation.layout.IntrinsicSize.Max
            androidx.compose.foundation.layout.IntrinsicSize[] r0 = new androidx.compose.foundation.layout.IntrinsicSize[]{r0, r1}
            return r0
    }

    static {
            androidx.compose.foundation.layout.IntrinsicSize r0 = new androidx.compose.foundation.layout.IntrinsicSize
            java.lang.String r1 = "Min"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.foundation.layout.IntrinsicSize.Min = r0
            androidx.compose.foundation.layout.IntrinsicSize r0 = new androidx.compose.foundation.layout.IntrinsicSize
            java.lang.String r1 = "Max"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.foundation.layout.IntrinsicSize.Max = r0
            androidx.compose.foundation.layout.IntrinsicSize[] r0 = $values()
            androidx.compose.foundation.layout.IntrinsicSize.$VALUES = r0
            return
    }

    IntrinsicSize(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.foundation.layout.IntrinsicSize valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.foundation.layout.IntrinsicSize> r0 = androidx.compose.foundation.layout.IntrinsicSize.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.foundation.layout.IntrinsicSize r1 = (androidx.compose.foundation.layout.IntrinsicSize) r1
            return r1
    }

    public static androidx.compose.foundation.layout.IntrinsicSize[] values() {
            androidx.compose.foundation.layout.IntrinsicSize[] r0 = androidx.compose.foundation.layout.IntrinsicSize.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.foundation.layout.IntrinsicSize[] r0 = (androidx.compose.foundation.layout.IntrinsicSize[]) r0
            return r0
    }
}
