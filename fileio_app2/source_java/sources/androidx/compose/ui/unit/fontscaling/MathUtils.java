package androidx.compose.ui.unit.fontscaling;
/* compiled from: MathUtils.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004J\u001e\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004J\u001e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/unit/fontscaling/MathUtils;", "", "()V", "constrainedMap", "", "rangeMin", "rangeMax", "valueMin", "valueMax", "value", "lerp", "start", "stop", "amount", "lerpInv", "a", "b", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MathUtils {
    public static final int $stable = 0;
    public static final androidx.compose.ui.unit.fontscaling.MathUtils INSTANCE = null;

    static {
            androidx.compose.ui.unit.fontscaling.MathUtils r0 = new androidx.compose.ui.unit.fontscaling.MathUtils
            r0.<init>()
            androidx.compose.ui.unit.fontscaling.MathUtils.INSTANCE = r0
            return
    }

    private MathUtils() {
            r0 = this;
            r0.<init>()
            return
    }

    public final float constrainedMap(float r2, float r3, float r4, float r5, float r6) {
            r1 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            float r4 = r1.lerpInv(r4, r5, r6)
            float r4 = java.lang.Math.min(r0, r4)
            r5 = 0
            float r4 = java.lang.Math.max(r5, r4)
            float r2 = r1.lerp(r2, r3, r4)
            return r2
    }

    public final float lerp(float r1, float r2, float r3) {
            r0 = this;
            float r2 = r2 - r1
            float r2 = r2 * r3
            float r1 = r1 + r2
            return r1
    }

    public final float lerpInv(float r2, float r3, float r4) {
            r1 = this;
            int r0 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r0 != 0) goto L6
            r2 = 0
            goto La
        L6:
            float r4 = r4 - r2
            float r3 = r3 - r2
            float r2 = r4 / r3
        La:
            return r2
    }
}
