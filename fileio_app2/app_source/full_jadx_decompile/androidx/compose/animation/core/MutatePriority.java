package androidx.compose.animation.core;
/* compiled from: InternalMutatorMutex.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/animation/core/MutatePriority;", "", "(Ljava/lang/String;I)V", "Default", "UserInput", "PreventUserInput", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum MutatePriority extends java.lang.Enum<androidx.compose.animation.core.MutatePriority> {
    private static final /* synthetic */ androidx.compose.animation.core.MutatePriority[] $VALUES = null;
    public static final androidx.compose.animation.core.MutatePriority Default = null;
    public static final androidx.compose.animation.core.MutatePriority PreventUserInput = null;
    public static final androidx.compose.animation.core.MutatePriority UserInput = null;

    private static final /* synthetic */ androidx.compose.animation.core.MutatePriority[] $values() {
            androidx.compose.animation.core.MutatePriority r0 = androidx.compose.animation.core.MutatePriority.Default
            androidx.compose.animation.core.MutatePriority r1 = androidx.compose.animation.core.MutatePriority.UserInput
            androidx.compose.animation.core.MutatePriority r2 = androidx.compose.animation.core.MutatePriority.PreventUserInput
            androidx.compose.animation.core.MutatePriority[] r0 = new androidx.compose.animation.core.MutatePriority[]{r0, r1, r2}
            return r0
    }

    static {
            androidx.compose.animation.core.MutatePriority r0 = new androidx.compose.animation.core.MutatePriority
            java.lang.String r1 = "Default"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.animation.core.MutatePriority.Default = r0
            androidx.compose.animation.core.MutatePriority r0 = new androidx.compose.animation.core.MutatePriority
            java.lang.String r1 = "UserInput"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.animation.core.MutatePriority.UserInput = r0
            androidx.compose.animation.core.MutatePriority r0 = new androidx.compose.animation.core.MutatePriority
            java.lang.String r1 = "PreventUserInput"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.animation.core.MutatePriority.PreventUserInput = r0
            androidx.compose.animation.core.MutatePriority[] r0 = $values()
            androidx.compose.animation.core.MutatePriority.$VALUES = r0
            return
    }

    MutatePriority(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.animation.core.MutatePriority valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.animation.core.MutatePriority> r0 = androidx.compose.animation.core.MutatePriority.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.animation.core.MutatePriority r1 = (androidx.compose.animation.core.MutatePriority) r1
            return r1
    }

    public static androidx.compose.animation.core.MutatePriority[] values() {
            androidx.compose.animation.core.MutatePriority[] r0 = androidx.compose.animation.core.MutatePriority.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.animation.core.MutatePriority[] r0 = (androidx.compose.animation.core.MutatePriority[]) r0
            return r0
    }
}
