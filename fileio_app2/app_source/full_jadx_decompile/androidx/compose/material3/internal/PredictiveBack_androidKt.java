package androidx.compose.material3.internal;
/* compiled from: PredictiveBack.android.kt */
@kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0002"}, d2 = {"PredictiveBackEasing", "Landroidx/compose/animation/core/Easing;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PredictiveBack_androidKt {
    private static final androidx.compose.animation.core.Easing PredictiveBackEasing = null;

    static {
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r1 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1036831949(0x3dcccccd, float:0.1)
            r0.<init>(r3, r3, r1, r2)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.material3.internal.PredictiveBack_androidKt.PredictiveBackEasing = r0
            return
    }

    public static final /* synthetic */ androidx.compose.animation.core.Easing access$getPredictiveBackEasing$p() {
            androidx.compose.animation.core.Easing r0 = androidx.compose.material3.internal.PredictiveBack_androidKt.PredictiveBackEasing
            return r0
    }
}
