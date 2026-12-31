package androidx.compose.material3.internal;
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/material3/internal/AnchoredDraggableDefaults;", "", "()V", "AnimationSpec", "Landroidx/compose/animation/core/SpringSpec;", "", "getAnimationSpec", "()Landroidx/compose/animation/core/SpringSpec;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnchoredDraggableDefaults {
    public static final int $stable = 0;
    private static final androidx.compose.animation.core.SpringSpec<java.lang.Float> AnimationSpec = null;
    public static final androidx.compose.material3.internal.AnchoredDraggableDefaults INSTANCE = null;

    static {
            androidx.compose.material3.internal.AnchoredDraggableDefaults r0 = new androidx.compose.material3.internal.AnchoredDraggableDefaults
            r0.<init>()
            androidx.compose.material3.internal.AnchoredDraggableDefaults.INSTANCE = r0
            androidx.compose.animation.core.SpringSpec r0 = new androidx.compose.animation.core.SpringSpec
            r5 = 7
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            androidx.compose.material3.internal.AnchoredDraggableDefaults.AnimationSpec = r0
            return
    }

    private AnchoredDraggableDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.animation.core.SpringSpec<java.lang.Float> getAnimationSpec() {
            r1 = this;
            androidx.compose.animation.core.SpringSpec<java.lang.Float> r0 = androidx.compose.material3.internal.AnchoredDraggableDefaults.AnimationSpec
            return r0
    }
}
