package androidx.compose.animation.core;
/* compiled from: AnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/animation/core/RepeatMode;", "", "(Ljava/lang/String;I)V", "Restart", "Reverse", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum RepeatMode extends java.lang.Enum<androidx.compose.animation.core.RepeatMode> {
    private static final /* synthetic */ androidx.compose.animation.core.RepeatMode[] $VALUES = null;
    public static final androidx.compose.animation.core.RepeatMode Restart = null;
    public static final androidx.compose.animation.core.RepeatMode Reverse = null;

    private static final /* synthetic */ androidx.compose.animation.core.RepeatMode[] $values() {
            androidx.compose.animation.core.RepeatMode r0 = androidx.compose.animation.core.RepeatMode.Restart
            androidx.compose.animation.core.RepeatMode r1 = androidx.compose.animation.core.RepeatMode.Reverse
            androidx.compose.animation.core.RepeatMode[] r0 = new androidx.compose.animation.core.RepeatMode[]{r0, r1}
            return r0
    }

    static {
            androidx.compose.animation.core.RepeatMode r0 = new androidx.compose.animation.core.RepeatMode
            java.lang.String r1 = "Restart"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.animation.core.RepeatMode.Restart = r0
            androidx.compose.animation.core.RepeatMode r0 = new androidx.compose.animation.core.RepeatMode
            java.lang.String r1 = "Reverse"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.animation.core.RepeatMode.Reverse = r0
            androidx.compose.animation.core.RepeatMode[] r0 = $values()
            androidx.compose.animation.core.RepeatMode.$VALUES = r0
            return
    }

    RepeatMode(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.animation.core.RepeatMode valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.animation.core.RepeatMode> r0 = androidx.compose.animation.core.RepeatMode.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.animation.core.RepeatMode r1 = (androidx.compose.animation.core.RepeatMode) r1
            return r1
    }

    public static androidx.compose.animation.core.RepeatMode[] values() {
            androidx.compose.animation.core.RepeatMode[] r0 = androidx.compose.animation.core.RepeatMode.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.animation.core.RepeatMode[] r0 = (androidx.compose.animation.core.RepeatMode[]) r0
            return r0
    }
}
