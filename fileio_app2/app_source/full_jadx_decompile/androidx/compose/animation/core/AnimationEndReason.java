package androidx.compose.animation.core;
/* compiled from: AnimationEndReason.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/animation/core/AnimationEndReason;", "", "(Ljava/lang/String;I)V", "BoundReached", "Finished", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum AnimationEndReason extends java.lang.Enum<androidx.compose.animation.core.AnimationEndReason> {
    private static final /* synthetic */ androidx.compose.animation.core.AnimationEndReason[] $VALUES = null;
    public static final androidx.compose.animation.core.AnimationEndReason BoundReached = null;
    public static final androidx.compose.animation.core.AnimationEndReason Finished = null;

    private static final /* synthetic */ androidx.compose.animation.core.AnimationEndReason[] $values() {
            androidx.compose.animation.core.AnimationEndReason r0 = androidx.compose.animation.core.AnimationEndReason.BoundReached
            androidx.compose.animation.core.AnimationEndReason r1 = androidx.compose.animation.core.AnimationEndReason.Finished
            androidx.compose.animation.core.AnimationEndReason[] r0 = new androidx.compose.animation.core.AnimationEndReason[]{r0, r1}
            return r0
    }

    static {
            androidx.compose.animation.core.AnimationEndReason r0 = new androidx.compose.animation.core.AnimationEndReason
            java.lang.String r1 = "BoundReached"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.animation.core.AnimationEndReason.BoundReached = r0
            androidx.compose.animation.core.AnimationEndReason r0 = new androidx.compose.animation.core.AnimationEndReason
            java.lang.String r1 = "Finished"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.animation.core.AnimationEndReason.Finished = r0
            androidx.compose.animation.core.AnimationEndReason[] r0 = $values()
            androidx.compose.animation.core.AnimationEndReason.$VALUES = r0
            return
    }

    AnimationEndReason(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.animation.core.AnimationEndReason valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.animation.core.AnimationEndReason> r0 = androidx.compose.animation.core.AnimationEndReason.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.animation.core.AnimationEndReason r1 = (androidx.compose.animation.core.AnimationEndReason) r1
            return r1
    }

    public static androidx.compose.animation.core.AnimationEndReason[] values() {
            androidx.compose.animation.core.AnimationEndReason[] r0 = androidx.compose.animation.core.AnimationEndReason.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.animation.core.AnimationEndReason[] r0 = (androidx.compose.animation.core.AnimationEndReason[]) r0
            return r0
    }
}
