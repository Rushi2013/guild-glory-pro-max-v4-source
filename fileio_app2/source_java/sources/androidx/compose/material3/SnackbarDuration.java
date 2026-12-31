package androidx.compose.material3;
/* compiled from: SnackbarHost.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/SnackbarDuration;", "", "(Ljava/lang/String;I)V", "Short", "Long", "Indefinite", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum SnackbarDuration extends java.lang.Enum<androidx.compose.material3.SnackbarDuration> {
    private static final /* synthetic */ androidx.compose.material3.SnackbarDuration[] $VALUES = null;
    public static final androidx.compose.material3.SnackbarDuration Indefinite = null;
    public static final androidx.compose.material3.SnackbarDuration Long = null;
    public static final androidx.compose.material3.SnackbarDuration Short = null;

    private static final /* synthetic */ androidx.compose.material3.SnackbarDuration[] $values() {
            androidx.compose.material3.SnackbarDuration r0 = androidx.compose.material3.SnackbarDuration.Short
            androidx.compose.material3.SnackbarDuration r1 = androidx.compose.material3.SnackbarDuration.Long
            androidx.compose.material3.SnackbarDuration r2 = androidx.compose.material3.SnackbarDuration.Indefinite
            androidx.compose.material3.SnackbarDuration[] r0 = new androidx.compose.material3.SnackbarDuration[]{r0, r1, r2}
            return r0
    }

    static {
            androidx.compose.material3.SnackbarDuration r0 = new androidx.compose.material3.SnackbarDuration
            java.lang.String r1 = "Short"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.material3.SnackbarDuration.Short = r0
            androidx.compose.material3.SnackbarDuration r0 = new androidx.compose.material3.SnackbarDuration
            java.lang.String r1 = "Long"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.material3.SnackbarDuration.Long = r0
            androidx.compose.material3.SnackbarDuration r0 = new androidx.compose.material3.SnackbarDuration
            java.lang.String r1 = "Indefinite"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.material3.SnackbarDuration.Indefinite = r0
            androidx.compose.material3.SnackbarDuration[] r0 = $values()
            androidx.compose.material3.SnackbarDuration.$VALUES = r0
            return
    }

    SnackbarDuration(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.material3.SnackbarDuration valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.material3.SnackbarDuration> r0 = androidx.compose.material3.SnackbarDuration.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.material3.SnackbarDuration r1 = (androidx.compose.material3.SnackbarDuration) r1
            return r1
    }

    public static androidx.compose.material3.SnackbarDuration[] values() {
            androidx.compose.material3.SnackbarDuration[] r0 = androidx.compose.material3.SnackbarDuration.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.material3.SnackbarDuration[] r0 = (androidx.compose.material3.SnackbarDuration[]) r0
            return r0
    }
}
