package androidx.compose.ui.state;
/* compiled from: ToggleableState.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/state/ToggleableState;", "", "(Ljava/lang/String;I)V", "On", "Off", "Indeterminate", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum ToggleableState extends java.lang.Enum<androidx.compose.ui.state.ToggleableState> {
    private static final /* synthetic */ androidx.compose.ui.state.ToggleableState[] $VALUES = null;
    public static final androidx.compose.ui.state.ToggleableState Indeterminate = null;
    public static final androidx.compose.ui.state.ToggleableState Off = null;
    public static final androidx.compose.ui.state.ToggleableState On = null;

    private static final /* synthetic */ androidx.compose.ui.state.ToggleableState[] $values() {
            androidx.compose.ui.state.ToggleableState r0 = androidx.compose.ui.state.ToggleableState.On
            androidx.compose.ui.state.ToggleableState r1 = androidx.compose.ui.state.ToggleableState.Off
            androidx.compose.ui.state.ToggleableState r2 = androidx.compose.ui.state.ToggleableState.Indeterminate
            androidx.compose.ui.state.ToggleableState[] r0 = new androidx.compose.ui.state.ToggleableState[]{r0, r1, r2}
            return r0
    }

    static {
            androidx.compose.ui.state.ToggleableState r0 = new androidx.compose.ui.state.ToggleableState
            java.lang.String r1 = "On"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.ui.state.ToggleableState.On = r0
            androidx.compose.ui.state.ToggleableState r0 = new androidx.compose.ui.state.ToggleableState
            java.lang.String r1 = "Off"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.ui.state.ToggleableState.Off = r0
            androidx.compose.ui.state.ToggleableState r0 = new androidx.compose.ui.state.ToggleableState
            java.lang.String r1 = "Indeterminate"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.ui.state.ToggleableState.Indeterminate = r0
            androidx.compose.ui.state.ToggleableState[] r0 = $values()
            androidx.compose.ui.state.ToggleableState.$VALUES = r0
            return
    }

    ToggleableState(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.ui.state.ToggleableState valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.ui.state.ToggleableState> r0 = androidx.compose.ui.state.ToggleableState.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.ui.state.ToggleableState r1 = (androidx.compose.ui.state.ToggleableState) r1
            return r1
    }

    public static androidx.compose.ui.state.ToggleableState[] values() {
            androidx.compose.ui.state.ToggleableState[] r0 = androidx.compose.ui.state.ToggleableState.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.ui.state.ToggleableState[] r0 = (androidx.compose.ui.state.ToggleableState[]) r0
            return r0
    }
}
