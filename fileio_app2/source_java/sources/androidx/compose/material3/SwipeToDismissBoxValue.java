package androidx.compose.material3;
/* compiled from: SwipeToDismissBox.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/SwipeToDismissBoxValue;", "", "(Ljava/lang/String;I)V", "StartToEnd", "EndToStart", "Settled", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum SwipeToDismissBoxValue extends java.lang.Enum<androidx.compose.material3.SwipeToDismissBoxValue> {
    private static final /* synthetic */ androidx.compose.material3.SwipeToDismissBoxValue[] $VALUES = null;
    public static final androidx.compose.material3.SwipeToDismissBoxValue EndToStart = null;
    public static final androidx.compose.material3.SwipeToDismissBoxValue Settled = null;
    public static final androidx.compose.material3.SwipeToDismissBoxValue StartToEnd = null;

    private static final /* synthetic */ androidx.compose.material3.SwipeToDismissBoxValue[] $values() {
            androidx.compose.material3.SwipeToDismissBoxValue r0 = androidx.compose.material3.SwipeToDismissBoxValue.StartToEnd
            androidx.compose.material3.SwipeToDismissBoxValue r1 = androidx.compose.material3.SwipeToDismissBoxValue.EndToStart
            androidx.compose.material3.SwipeToDismissBoxValue r2 = androidx.compose.material3.SwipeToDismissBoxValue.Settled
            androidx.compose.material3.SwipeToDismissBoxValue[] r0 = new androidx.compose.material3.SwipeToDismissBoxValue[]{r0, r1, r2}
            return r0
    }

    static {
            androidx.compose.material3.SwipeToDismissBoxValue r0 = new androidx.compose.material3.SwipeToDismissBoxValue
            java.lang.String r1 = "StartToEnd"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.material3.SwipeToDismissBoxValue.StartToEnd = r0
            androidx.compose.material3.SwipeToDismissBoxValue r0 = new androidx.compose.material3.SwipeToDismissBoxValue
            java.lang.String r1 = "EndToStart"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.material3.SwipeToDismissBoxValue.EndToStart = r0
            androidx.compose.material3.SwipeToDismissBoxValue r0 = new androidx.compose.material3.SwipeToDismissBoxValue
            java.lang.String r1 = "Settled"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.material3.SwipeToDismissBoxValue.Settled = r0
            androidx.compose.material3.SwipeToDismissBoxValue[] r0 = $values()
            androidx.compose.material3.SwipeToDismissBoxValue.$VALUES = r0
            return
    }

    SwipeToDismissBoxValue(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.material3.SwipeToDismissBoxValue valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.material3.SwipeToDismissBoxValue> r0 = androidx.compose.material3.SwipeToDismissBoxValue.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.material3.SwipeToDismissBoxValue r1 = (androidx.compose.material3.SwipeToDismissBoxValue) r1
            return r1
    }

    public static androidx.compose.material3.SwipeToDismissBoxValue[] values() {
            androidx.compose.material3.SwipeToDismissBoxValue[] r0 = androidx.compose.material3.SwipeToDismissBoxValue.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.material3.SwipeToDismissBoxValue[] r0 = (androidx.compose.material3.SwipeToDismissBoxValue[]) r0
            return r0
    }
}
