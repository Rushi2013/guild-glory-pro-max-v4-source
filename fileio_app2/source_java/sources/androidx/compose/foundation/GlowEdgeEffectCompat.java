package androidx.compose.foundation;
/* compiled from: EdgeEffectCompat.android.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0006H\u0016J\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0016J\b\u0010\u000f\u001a\u00020\tH\u0016J\u000e\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/GlowEdgeEffectCompat;", "Landroid/widget/EdgeEffect;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "oppositeReleaseDelta", "", "oppositeReleaseDeltaThreshold", "onAbsorb", "", "velocity", "", "onPull", "deltaDistance", "displacement", "onRelease", "releaseWithOppositeDelta", "delta", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class GlowEdgeEffectCompat extends android.widget.EdgeEffect {
    private float oppositeReleaseDelta;
    private final float oppositeReleaseDeltaThreshold;

    public GlowEdgeEffectCompat(android.content.Context r2) {
            r1 = this;
            r1.<init>(r2)
            androidx.compose.ui.unit.Density r2 = androidx.compose.ui.unit.AndroidDensity_androidKt.Density(r2)
            r0 = 1
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r2 = r2.mo373toPx0680j_4(r0)
            r1.oppositeReleaseDeltaThreshold = r2
            return
    }

    @Override // android.widget.EdgeEffect
    public void onAbsorb(int r2) {
            r1 = this;
            r0 = 0
            r1.oppositeReleaseDelta = r0
            super.onAbsorb(r2)
            return
    }

    @Override // android.widget.EdgeEffect
    public void onPull(float r2) {
            r1 = this;
            r0 = 0
            r1.oppositeReleaseDelta = r0
            super.onPull(r2)
            return
    }

    @Override // android.widget.EdgeEffect
    public void onPull(float r2, float r3) {
            r1 = this;
            r0 = 0
            r1.oppositeReleaseDelta = r0
            super.onPull(r2, r3)
            return
    }

    @Override // android.widget.EdgeEffect
    public void onRelease() {
            r1 = this;
            r0 = 0
            r1.oppositeReleaseDelta = r0
            super.onRelease()
            return
    }

    public final void releaseWithOppositeDelta(float r2) {
            r1 = this;
            float r0 = r1.oppositeReleaseDelta
            float r0 = r0 + r2
            r1.oppositeReleaseDelta = r0
            float r2 = java.lang.Math.abs(r0)
            float r0 = r1.oppositeReleaseDeltaThreshold
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 <= 0) goto L12
            r1.onRelease()
        L12:
            return
    }
}
