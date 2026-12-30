package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class y implements Q.x {

    /* renamed from: d  reason: collision with root package name */
    public final G.C0091e f2690d;

    public y() {
            r2 = this;
            r2.<init>()
            G.e r0 = new G.e
            r1 = 0
            r0.<init>(r1)
            r2.f2690d = r0
            return
    }

    public final boolean e(int r2) {
            r1 = this;
            G.e r0 = r1.f2690d
            int r0 = r0.get()
            r2 = r2 & r0
            if (r2 == 0) goto Lb
            r2 = 1
            goto Lc
        Lb:
            r2 = 0
        Lc:
            return r2
    }

    public final void f(int r4) {
            r3 = this;
        L0:
            G.e r0 = r3.f2690d
            int r1 = r0.get()
            r2 = r1 & r4
            if (r2 == 0) goto Lb
            return
        Lb:
            r2 = r1 | r4
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L0
            return
    }
}
