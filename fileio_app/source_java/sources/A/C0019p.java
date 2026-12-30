package A;
/* renamed from: A.p  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0019p {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f175a;

    /* renamed from: b  reason: collision with root package name */
    public int f176b;

    /* renamed from: c  reason: collision with root package name */
    public int f177c;

    /* renamed from: d  reason: collision with root package name */
    public int f178d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Object f179e;

    public /* synthetic */ C0019p() {
            r1 = this;
            r0 = 1
            r1.f175a = r0
            r1.<init>()
            return
    }

    public C0019p(int r2, int r3, int r4, z0.C1000D r5) {
            r1 = this;
            r0 = 0
            r1.f175a = r0
            r1.<init>()
            r1.f176b = r2
            r1.f177c = r3
            r1.f178d = r4
            r1.f179e = r5
            return
    }

    public C0019p(H.D r2) {
            r1 = this;
            r0 = 2
            r1.f175a = r0
            r1.<init>()
            r1.f179e = r2
            return
    }

    public A.C0020q a(int r5) {
            r4 = this;
            A.q r0 = new A.q
            java.lang.Object r1 = r4.f179e
            z0.D r1 = (z0.C1000D) r1
            K0.f r1 = a.AbstractC0220a.F(r1, r5)
            r2 = 1
            r0.<init>(r1, r5, r2)
            return r0
    }

    public int b() {
            r2 = this;
            int r0 = r2.f178d
            int r1 = r2.f177c
            int r0 = r0 - r1
            return r0
    }

    public int c(int r3) {
            r2 = this;
            java.lang.Object r0 = r2.f179e
            H.D r0 = (H.D) r0
            int[] r0 = r0.f1666k
            int r1 = r2.f177c
            int r1 = r1 + r3
            r3 = r0[r1]
            return r3
    }

    public java.lang.Object d(int r3) {
            r2 = this;
            java.lang.Object r0 = r2.f179e
            H.D r0 = (H.D) r0
            java.lang.Object[] r0 = r0.f1668m
            int r1 = r2.f178d
            int r1 = r1 + r3
            r3 = r0[r1]
            return r3
    }

    public java.lang.String toString() {
            r4 = this;
            int r0 = r4.f175a
            switch(r0) {
                case 0: goto Ld;
                case 1: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = super.toString()
            return r0
        La:
            java.lang.String r0 = ""
            return r0
        Ld:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SelectionInfo(id=1, range=("
            r0.<init>(r1)
            int r1 = r4.f176b
            r0.append(r1)
            r2 = 45
            r0.append(r2)
            java.lang.Object r3 = r4.f179e
            z0.D r3 = (z0.C1000D) r3
            K0.f r1 = a.AbstractC0220a.F(r3, r1)
            r0.append(r1)
            r1 = 44
            r0.append(r1)
            int r1 = r4.f177c
            r0.append(r1)
            r0.append(r2)
            K0.f r1 = a.AbstractC0220a.F(r3, r1)
            r0.append(r1)
            java.lang.String r1 = "), prevOffset="
            r0.append(r1)
            int r1 = r4.f178d
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
