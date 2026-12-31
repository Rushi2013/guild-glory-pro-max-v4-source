package androidx.compose.foundation.text.input.internal;
/* compiled from: TransformedTextFieldState.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/text/input/internal/WedgeAffinity;", "", "(Ljava/lang/String;I)V", "Start", "End", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum WedgeAffinity extends java.lang.Enum<androidx.compose.foundation.text.input.internal.WedgeAffinity> {
    private static final /* synthetic */ androidx.compose.foundation.text.input.internal.WedgeAffinity[] $VALUES = null;
    public static final androidx.compose.foundation.text.input.internal.WedgeAffinity End = null;
    public static final androidx.compose.foundation.text.input.internal.WedgeAffinity Start = null;

    private static final /* synthetic */ androidx.compose.foundation.text.input.internal.WedgeAffinity[] $values() {
            androidx.compose.foundation.text.input.internal.WedgeAffinity r0 = androidx.compose.foundation.text.input.internal.WedgeAffinity.Start
            androidx.compose.foundation.text.input.internal.WedgeAffinity r1 = androidx.compose.foundation.text.input.internal.WedgeAffinity.End
            androidx.compose.foundation.text.input.internal.WedgeAffinity[] r0 = new androidx.compose.foundation.text.input.internal.WedgeAffinity[]{r0, r1}
            return r0
    }

    static {
            androidx.compose.foundation.text.input.internal.WedgeAffinity r0 = new androidx.compose.foundation.text.input.internal.WedgeAffinity
            java.lang.String r1 = "Start"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.input.internal.WedgeAffinity.Start = r0
            androidx.compose.foundation.text.input.internal.WedgeAffinity r0 = new androidx.compose.foundation.text.input.internal.WedgeAffinity
            java.lang.String r1 = "End"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.input.internal.WedgeAffinity.End = r0
            androidx.compose.foundation.text.input.internal.WedgeAffinity[] r0 = $values()
            androidx.compose.foundation.text.input.internal.WedgeAffinity.$VALUES = r0
            return
    }

    WedgeAffinity(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.foundation.text.input.internal.WedgeAffinity valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.foundation.text.input.internal.WedgeAffinity> r0 = androidx.compose.foundation.text.input.internal.WedgeAffinity.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.foundation.text.input.internal.WedgeAffinity r1 = (androidx.compose.foundation.text.input.internal.WedgeAffinity) r1
            return r1
    }

    public static androidx.compose.foundation.text.input.internal.WedgeAffinity[] values() {
            androidx.compose.foundation.text.input.internal.WedgeAffinity[] r0 = androidx.compose.foundation.text.input.internal.WedgeAffinity.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.foundation.text.input.internal.WedgeAffinity[] r0 = (androidx.compose.foundation.text.input.internal.WedgeAffinity[]) r0
            return r0
    }
}
