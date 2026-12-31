package androidx.compose.animation;
/* compiled from: FlingCalculator.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\u001a\u0018\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"DecelerationRate", "", "GravityEarth", "InchesPerMeter", "computeDeceleration", "friction", "density", "animation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FlingCalculatorKt {
    private static final float DecelerationRate = 0.0f;
    private static final float GravityEarth = 9.80665f;
    private static final float InchesPerMeter = 39.37f;

    static {
            r0 = 4605200834963974390(0x3fe8f5c28f5c28f6, double:0.78)
            double r0 = java.lang.Math.log(r0)
            r2 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
            double r2 = java.lang.Math.log(r2)
            double r0 = r0 / r2
            float r0 = (float) r0
            androidx.compose.animation.FlingCalculatorKt.DecelerationRate = r0
            return
    }

    public static final /* synthetic */ float access$computeDeceleration(float r0, float r1) {
            float r0 = computeDeceleration(r0, r1)
            return r0
    }

    public static final /* synthetic */ float access$getDecelerationRate$p() {
            float r0 = androidx.compose.animation.FlingCalculatorKt.DecelerationRate
            return r0
    }

    private static final float computeDeceleration(float r1, float r2) {
            r0 = 1136724797(0x43c10b3d, float:386.0878)
            float r2 = r2 * r0
            r0 = 1126170624(0x43200000, float:160.0)
            float r2 = r2 * r0
            float r2 = r2 * r1
            return r2
    }
}
