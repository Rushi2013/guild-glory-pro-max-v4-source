package androidx.compose.foundation;
/* compiled from: EdgeEffectCompat.android.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0012\u0010\u000b\u001a\u00020\f*\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eJ\u001a\u0010\u000f\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004J\u0012\u0010\u0012\u001a\u00020\f*\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0004R\u0015\u0010\u0003\u001a\u00020\u0004*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/EdgeEffectCompat;", "", "()V", "distanceCompat", "", "Landroid/widget/EdgeEffect;", "getDistanceCompat", "(Landroid/widget/EdgeEffect;)F", "create", "context", "Landroid/content/Context;", "onAbsorbCompat", "", "velocity", "", "onPullDistanceCompat", "deltaDistance", "displacement", "onReleaseWithOppositeDelta", "delta", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class EdgeEffectCompat {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.EdgeEffectCompat INSTANCE = null;

    static {
            androidx.compose.foundation.EdgeEffectCompat r0 = new androidx.compose.foundation.EdgeEffectCompat
            r0.<init>()
            androidx.compose.foundation.EdgeEffectCompat.INSTANCE = r0
            return
    }

    private EdgeEffectCompat() {
            r0 = this;
            r0.<init>()
            return
    }

    public final android.widget.EdgeEffect create(android.content.Context r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto Le
            androidx.compose.foundation.Api31Impl r0 = androidx.compose.foundation.Api31Impl.INSTANCE
            r1 = 0
            android.widget.EdgeEffect r3 = r0.create(r3, r1)
            goto L16
        Le:
            androidx.compose.foundation.GlowEdgeEffectCompat r0 = new androidx.compose.foundation.GlowEdgeEffectCompat
            r0.<init>(r3)
            r3 = r0
            android.widget.EdgeEffect r3 = (android.widget.EdgeEffect) r3
        L16:
            return r3
    }

    public final float getDistanceCompat(android.widget.EdgeEffect r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto Ld
            androidx.compose.foundation.Api31Impl r0 = androidx.compose.foundation.Api31Impl.INSTANCE
            float r3 = r0.getDistance(r3)
            goto Le
        Ld:
            r3 = 0
        Le:
            return r3
    }

    public final void onAbsorbCompat(android.widget.EdgeEffect r3, int r4) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto La
            r3.onAbsorb(r4)
            return
        La:
            boolean r0 = r3.isFinished()
            if (r0 == 0) goto L13
            r3.onAbsorb(r4)
        L13:
            return
    }

    public final float onPullDistanceCompat(android.widget.EdgeEffect r3, float r4, float r5) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto Ld
            androidx.compose.foundation.Api31Impl r0 = androidx.compose.foundation.Api31Impl.INSTANCE
            float r3 = r0.onPullDistance(r3, r4, r5)
            return r3
        Ld:
            r3.onPull(r4, r5)
            return r4
    }

    public final void onReleaseWithOppositeDelta(android.widget.EdgeEffect r2, float r3) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.foundation.GlowEdgeEffectCompat
            if (r0 == 0) goto La
            androidx.compose.foundation.GlowEdgeEffectCompat r2 = (androidx.compose.foundation.GlowEdgeEffectCompat) r2
            r2.releaseWithOppositeDelta(r3)
            goto Ld
        La:
            r2.onRelease()
        Ld:
            return
    }
}
