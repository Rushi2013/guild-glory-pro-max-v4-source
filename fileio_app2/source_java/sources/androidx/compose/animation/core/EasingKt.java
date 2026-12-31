package androidx.compose.animation.core;
/* compiled from: Easing.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\"\u0011\u0010\u0006\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0003\"\u0011\u0010\b\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0003¨\u0006\n"}, d2 = {"FastOutLinearInEasing", "Landroidx/compose/animation/core/Easing;", "getFastOutLinearInEasing", "()Landroidx/compose/animation/core/Easing;", "FastOutSlowInEasing", "getFastOutSlowInEasing", "LinearEasing", "getLinearEasing", "LinearOutSlowInEasing", "getLinearOutSlowInEasing", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class EasingKt {
    private static final androidx.compose.animation.core.Easing FastOutLinearInEasing = null;
    private static final androidx.compose.animation.core.Easing FastOutSlowInEasing = null;
    private static final androidx.compose.animation.core.Easing LinearEasing = null;
    private static final androidx.compose.animation.core.Easing LinearOutSlowInEasing = null;

    public static /* synthetic */ float $r8$lambda$mMxEzlbH87hNiWQOEalATwCIuTQ(float r0) {
            float r0 = LinearEasing$lambda$0(r0)
            return r0
    }

    static {
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r1 = 1053609165(0x3ecccccd, float:0.4)
            r2 = 0
            r3 = 1045220557(0x3e4ccccd, float:0.2)
            r4 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r1, r2, r3, r4)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingKt.FastOutSlowInEasing = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r0.<init>(r2, r2, r3, r4)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingKt.LinearOutSlowInEasing = r0
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r0.<init>(r1, r2, r4, r4)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.EasingKt.FastOutLinearInEasing = r0
            androidx.compose.animation.core.EasingKt$$ExternalSyntheticLambda0 r0 = new androidx.compose.animation.core.EasingKt$$ExternalSyntheticLambda0
            r0.<init>()
            androidx.compose.animation.core.EasingKt.LinearEasing = r0
            return
    }

    private static final float LinearEasing$lambda$0(float r0) {
            return r0
    }

    public static final androidx.compose.animation.core.Easing getFastOutLinearInEasing() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingKt.FastOutLinearInEasing
            return r0
    }

    public static final androidx.compose.animation.core.Easing getFastOutSlowInEasing() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingKt.FastOutSlowInEasing
            return r0
    }

    public static final androidx.compose.animation.core.Easing getLinearEasing() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingKt.LinearEasing
            return r0
    }

    public static final androidx.compose.animation.core.Easing getLinearOutSlowInEasing() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingKt.LinearOutSlowInEasing
            return r0
    }
}
