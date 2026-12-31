package androidx.compose.material3.internal;
/* compiled from: TextFieldImpl.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/internal/InputPhase;", "", "(Ljava/lang/String;I)V", "Focused", "UnfocusedEmpty", "UnfocusedNotEmpty", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
enum InputPhase extends java.lang.Enum<androidx.compose.material3.internal.InputPhase> {
    private static final /* synthetic */ androidx.compose.material3.internal.InputPhase[] $VALUES = null;
    public static final androidx.compose.material3.internal.InputPhase Focused = null;
    public static final androidx.compose.material3.internal.InputPhase UnfocusedEmpty = null;
    public static final androidx.compose.material3.internal.InputPhase UnfocusedNotEmpty = null;

    private static final /* synthetic */ androidx.compose.material3.internal.InputPhase[] $values() {
            androidx.compose.material3.internal.InputPhase r0 = androidx.compose.material3.internal.InputPhase.Focused
            androidx.compose.material3.internal.InputPhase r1 = androidx.compose.material3.internal.InputPhase.UnfocusedEmpty
            androidx.compose.material3.internal.InputPhase r2 = androidx.compose.material3.internal.InputPhase.UnfocusedNotEmpty
            androidx.compose.material3.internal.InputPhase[] r0 = new androidx.compose.material3.internal.InputPhase[]{r0, r1, r2}
            return r0
    }

    static {
            androidx.compose.material3.internal.InputPhase r0 = new androidx.compose.material3.internal.InputPhase
            java.lang.String r1 = "Focused"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.material3.internal.InputPhase.Focused = r0
            androidx.compose.material3.internal.InputPhase r0 = new androidx.compose.material3.internal.InputPhase
            java.lang.String r1 = "UnfocusedEmpty"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.material3.internal.InputPhase.UnfocusedEmpty = r0
            androidx.compose.material3.internal.InputPhase r0 = new androidx.compose.material3.internal.InputPhase
            java.lang.String r1 = "UnfocusedNotEmpty"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.material3.internal.InputPhase.UnfocusedNotEmpty = r0
            androidx.compose.material3.internal.InputPhase[] r0 = $values()
            androidx.compose.material3.internal.InputPhase.$VALUES = r0
            return
    }

    InputPhase(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.material3.internal.InputPhase valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.material3.internal.InputPhase> r0 = androidx.compose.material3.internal.InputPhase.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.material3.internal.InputPhase r1 = (androidx.compose.material3.internal.InputPhase) r1
            return r1
    }

    public static androidx.compose.material3.internal.InputPhase[] values() {
            androidx.compose.material3.internal.InputPhase[] r0 = androidx.compose.material3.internal.InputPhase.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.material3.internal.InputPhase[] r0 = (androidx.compose.material3.internal.InputPhase[]) r0
            return r0
    }
}
