package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class E {

    /* renamed from: a  reason: collision with root package name */
    public Y0.D f3122a;

    public E(int r3, android.view.animation.Interpolator r4, long r5) {
            r2 = this;
            r2.<init>()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L15
            Y0.C r0 = new Y0.C
            android.view.WindowInsetsAnimation r3 = A0.l.h(r3, r4, r5)
            r0.<init>(r3)
            r2.f3122a = r0
            goto L1c
        L15:
            Y0.A r3 = new Y0.A
            r3.<init>(r4, r5)
            r2.f3122a = r3
        L1c:
            return
    }
}
