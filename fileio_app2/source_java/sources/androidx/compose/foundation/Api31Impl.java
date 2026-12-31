package androidx.compose.foundation;
/* compiled from: EdgeEffectCompat.android.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J \u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0007¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/Api31Impl;", "", "()V", "create", "Landroid/widget/EdgeEffect;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "getDistance", "", "edgeEffect", "onPullDistance", "deltaDistance", "displacement", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class Api31Impl {
    public static final androidx.compose.foundation.Api31Impl INSTANCE = null;

    static {
            androidx.compose.foundation.Api31Impl r0 = new androidx.compose.foundation.Api31Impl
            r0.<init>()
            androidx.compose.foundation.Api31Impl.INSTANCE = r0
            return
    }

    private Api31Impl() {
            r0 = this;
            r0.<init>()
            return
    }

    public final android.widget.EdgeEffect create(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            android.widget.EdgeEffect r0 = new android.widget.EdgeEffect     // Catch: java.lang.Throwable -> L6
            r0.<init>(r2, r3)     // Catch: java.lang.Throwable -> L6
            goto Lb
        L6:
            android.widget.EdgeEffect r0 = new android.widget.EdgeEffect
            r0.<init>(r2)
        Lb:
            return r0
    }

    public final float getDistance(android.widget.EdgeEffect r1) {
            r0 = this;
            float r1 = r1.getDistance()     // Catch: java.lang.Throwable -> L5
            goto L6
        L5:
            r1 = 0
        L6:
            return r1
    }

    public final float onPullDistance(android.widget.EdgeEffect r1, float r2, float r3) {
            r0 = this;
            float r1 = r1.onPullDistance(r2, r3)     // Catch: java.lang.Throwable -> L5
            goto L9
        L5:
            r1.onPull(r2, r3)
            r1 = 0
        L9:
            return r1
    }
}
