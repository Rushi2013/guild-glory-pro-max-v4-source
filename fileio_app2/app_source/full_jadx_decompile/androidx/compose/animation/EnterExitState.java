package androidx.compose.animation;
/* compiled from: AnimatedVisibility.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/animation/EnterExitState;", "", "(Ljava/lang/String;I)V", "PreEnter", "Visible", "PostExit", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum EnterExitState extends java.lang.Enum<androidx.compose.animation.EnterExitState> {
    private static final /* synthetic */ androidx.compose.animation.EnterExitState[] $VALUES = null;
    public static final androidx.compose.animation.EnterExitState PostExit = null;
    public static final androidx.compose.animation.EnterExitState PreEnter = null;
    public static final androidx.compose.animation.EnterExitState Visible = null;

    private static final /* synthetic */ androidx.compose.animation.EnterExitState[] $values() {
            androidx.compose.animation.EnterExitState r0 = androidx.compose.animation.EnterExitState.PreEnter
            androidx.compose.animation.EnterExitState r1 = androidx.compose.animation.EnterExitState.Visible
            androidx.compose.animation.EnterExitState r2 = androidx.compose.animation.EnterExitState.PostExit
            androidx.compose.animation.EnterExitState[] r0 = new androidx.compose.animation.EnterExitState[]{r0, r1, r2}
            return r0
    }

    static {
            androidx.compose.animation.EnterExitState r0 = new androidx.compose.animation.EnterExitState
            java.lang.String r1 = "PreEnter"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.animation.EnterExitState.PreEnter = r0
            androidx.compose.animation.EnterExitState r0 = new androidx.compose.animation.EnterExitState
            java.lang.String r1 = "Visible"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.animation.EnterExitState.Visible = r0
            androidx.compose.animation.EnterExitState r0 = new androidx.compose.animation.EnterExitState
            java.lang.String r1 = "PostExit"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.animation.EnterExitState.PostExit = r0
            androidx.compose.animation.EnterExitState[] r0 = $values()
            androidx.compose.animation.EnterExitState.$VALUES = r0
            return
    }

    EnterExitState(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.animation.EnterExitState valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.animation.EnterExitState> r0 = androidx.compose.animation.EnterExitState.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.animation.EnterExitState r1 = (androidx.compose.animation.EnterExitState) r1
            return r1
    }

    public static androidx.compose.animation.EnterExitState[] values() {
            androidx.compose.animation.EnterExitState[] r0 = androidx.compose.animation.EnterExitState.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.animation.EnterExitState[] r0 = (androidx.compose.animation.EnterExitState[]) r0
            return r0
    }
}
