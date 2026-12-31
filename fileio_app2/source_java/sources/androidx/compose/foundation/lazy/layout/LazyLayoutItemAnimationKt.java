package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutItemAnimation.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0003"}, d2 = {"InterruptionSpec", "Landroidx/compose/animation/core/SpringSpec;", "Landroidx/compose/ui/unit/IntOffset;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutItemAnimationKt {
    private static final androidx.compose.animation.core.SpringSpec<androidx.compose.ui.unit.IntOffset> InterruptionSpec = null;

    static {
            androidx.compose.ui.unit.IntOffset$Companion r0 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r0)
            androidx.compose.ui.unit.IntOffset r0 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r0)
            r1 = 1
            r2 = 0
            r3 = 0
            r4 = 1137180672(0x43c80000, float:400.0)
            androidx.compose.animation.core.SpringSpec r0 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r3, r4, r0, r1, r2)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimationKt.InterruptionSpec = r0
            return
    }

    public static final /* synthetic */ androidx.compose.animation.core.SpringSpec access$getInterruptionSpec$p() {
            androidx.compose.animation.core.SpringSpec<androidx.compose.ui.unit.IntOffset> r0 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimationKt.InterruptionSpec
            return r0
    }
}
