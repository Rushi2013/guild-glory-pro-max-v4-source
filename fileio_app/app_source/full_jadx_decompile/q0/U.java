package q0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class U {

    /* renamed from: a  reason: collision with root package name */
    public S.p f6230a;

    /* renamed from: b  reason: collision with root package name */
    public int f6231b;

    /* renamed from: c  reason: collision with root package name */
    public I.d f6232c;

    /* renamed from: d  reason: collision with root package name */
    public I.d f6233d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f6234e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ G.C0120t f6235f;

    public U(G.C0120t r1, S.p r2, int r3, I.d r4, I.d r5, boolean r6) {
            r0 = this;
            r0.<init>()
            r0.f6235f = r1
            r0.f6230a = r2
            r0.f6231b = r3
            r0.f6232c = r4
            r0.f6233d = r5
            r0.f6234e = r6
            return
    }

    public final boolean a(int r3, int r4) {
            r2 = this;
            I.d r0 = r2.f6232c
            int r1 = r2.f6231b
            int r3 = r3 + r1
            java.lang.Object[] r0 = r0.f1753d
            r3 = r0[r3]
            S.o r3 = (S.o) r3
            I.d r0 = r2.f6233d
            int r1 = r1 + r4
            java.lang.Object[] r4 = r0.f1753d
            r4 = r4[r1]
            S.o r4 = (S.o) r4
            q0.V r0 = q0.W.f6236a
            boolean r0 = D1.i.a(r3, r4)
            if (r0 == 0) goto L1d
            goto L23
        L1d:
            boolean r3 = S.a.a(r3, r4)
            if (r3 == 0) goto L25
        L23:
            r3 = 1
            goto L26
        L25:
            r3 = 0
        L26:
            return r3
    }
}
