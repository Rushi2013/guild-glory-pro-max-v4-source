package androidx.compose.foundation.shape;
/* compiled from: CornerSize.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u001a\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0010\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u000bH\u0007\u001a\u0012\u0010\u0006\u001a\u00020\u00012\b\b\u0001\u0010\f\u001a\u00020\rH\u0007\"\u001c\u0010\u0000\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000e"}, d2 = {"ZeroCornerSize", "Landroidx/compose/foundation/shape/CornerSize;", "getZeroCornerSize$annotations", "()V", "getZeroCornerSize", "()Landroidx/compose/foundation/shape/CornerSize;", "CornerSize", "size", "Landroidx/compose/ui/unit/Dp;", "CornerSize-0680j_4", "(F)Landroidx/compose/foundation/shape/CornerSize;", "", "percent", "", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CornerSizeKt {
    private static final androidx.compose.foundation.shape.CornerSize ZeroCornerSize = null;

    static {
            androidx.compose.foundation.shape.CornerSizeKt$ZeroCornerSize$1 r0 = new androidx.compose.foundation.shape.CornerSizeKt$ZeroCornerSize$1
            r0.<init>()
            androidx.compose.foundation.shape.CornerSize r0 = (androidx.compose.foundation.shape.CornerSize) r0
            androidx.compose.foundation.shape.CornerSizeKt.ZeroCornerSize = r0
            return
    }

    public static final androidx.compose.foundation.shape.CornerSize CornerSize(float r1) {
            androidx.compose.foundation.shape.PxCornerSize r0 = new androidx.compose.foundation.shape.PxCornerSize
            r0.<init>(r1)
            androidx.compose.foundation.shape.CornerSize r0 = (androidx.compose.foundation.shape.CornerSize) r0
            return r0
    }

    public static final androidx.compose.foundation.shape.CornerSize CornerSize(int r1) {
            androidx.compose.foundation.shape.PercentCornerSize r0 = new androidx.compose.foundation.shape.PercentCornerSize
            float r1 = (float) r1
            r0.<init>(r1)
            androidx.compose.foundation.shape.CornerSize r0 = (androidx.compose.foundation.shape.CornerSize) r0
            return r0
    }

    /* renamed from: CornerSize-0680j_4  reason: not valid java name */
    public static final androidx.compose.foundation.shape.CornerSize m956CornerSize0680j_4(float r2) {
            androidx.compose.foundation.shape.DpCornerSize r0 = new androidx.compose.foundation.shape.DpCornerSize
            r1 = 0
            r0.<init>(r2, r1)
            androidx.compose.foundation.shape.CornerSize r0 = (androidx.compose.foundation.shape.CornerSize) r0
            return r0
    }

    public static final androidx.compose.foundation.shape.CornerSize getZeroCornerSize() {
            androidx.compose.foundation.shape.CornerSize r0 = androidx.compose.foundation.shape.CornerSizeKt.ZeroCornerSize
            return r0
    }

    public static /* synthetic */ void getZeroCornerSize$annotations() {
            return
    }
}
