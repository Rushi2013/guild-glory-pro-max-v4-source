package n;
/* renamed from: n.n  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0494n {

    /* renamed from: a  reason: collision with root package name */
    public static final n.C0494n f5067a = null;

    static {
            n.n r0 = new n.n
            r0.<init>()
            n.C0494n.f5067a = r0
            return
    }

    public final android.widget.EdgeEffect a(android.content.Context r2, android.util.AttributeSet r3) {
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

    public final float b(android.widget.EdgeEffect r1) {
            r0 = this;
            float r1 = r1.getDistance()     // Catch: java.lang.Throwable -> L5
            goto L6
        L5:
            r1 = 0
        L6:
            return r1
    }

    public final float c(android.widget.EdgeEffect r1, float r2, float r3) {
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
