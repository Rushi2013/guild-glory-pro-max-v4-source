package androidx.compose.foundation.text;
/* compiled from: CoreTextField.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/HandleState;", "", "(Ljava/lang/String;I)V", "None", "Selection", "Cursor", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum HandleState extends java.lang.Enum<androidx.compose.foundation.text.HandleState> {
    private static final /* synthetic */ androidx.compose.foundation.text.HandleState[] $VALUES = null;
    public static final androidx.compose.foundation.text.HandleState Cursor = null;
    public static final androidx.compose.foundation.text.HandleState None = null;
    public static final androidx.compose.foundation.text.HandleState Selection = null;

    private static final /* synthetic */ androidx.compose.foundation.text.HandleState[] $values() {
            androidx.compose.foundation.text.HandleState r0 = androidx.compose.foundation.text.HandleState.None
            androidx.compose.foundation.text.HandleState r1 = androidx.compose.foundation.text.HandleState.Selection
            androidx.compose.foundation.text.HandleState r2 = androidx.compose.foundation.text.HandleState.Cursor
            androidx.compose.foundation.text.HandleState[] r0 = new androidx.compose.foundation.text.HandleState[]{r0, r1, r2}
            return r0
    }

    static {
            androidx.compose.foundation.text.HandleState r0 = new androidx.compose.foundation.text.HandleState
            java.lang.String r1 = "None"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.HandleState.None = r0
            androidx.compose.foundation.text.HandleState r0 = new androidx.compose.foundation.text.HandleState
            java.lang.String r1 = "Selection"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.HandleState.Selection = r0
            androidx.compose.foundation.text.HandleState r0 = new androidx.compose.foundation.text.HandleState
            java.lang.String r1 = "Cursor"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.HandleState.Cursor = r0
            androidx.compose.foundation.text.HandleState[] r0 = $values()
            androidx.compose.foundation.text.HandleState.$VALUES = r0
            return
    }

    HandleState(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.foundation.text.HandleState valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.foundation.text.HandleState> r0 = androidx.compose.foundation.text.HandleState.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.foundation.text.HandleState r1 = (androidx.compose.foundation.text.HandleState) r1
            return r1
    }

    public static androidx.compose.foundation.text.HandleState[] values() {
            androidx.compose.foundation.text.HandleState[] r0 = androidx.compose.foundation.text.HandleState.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.foundation.text.HandleState[] r0 = (androidx.compose.foundation.text.HandleState[]) r0
            return r0
    }
}
