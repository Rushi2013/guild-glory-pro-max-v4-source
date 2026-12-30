package B1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g extends s1.b {

    /* renamed from: f  reason: collision with root package name */
    public final java.util.ArrayDeque f311f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ B1.i f312g;

    public g(B1.i r3) {
            r2 = this;
            r2.<init>()
            r2.f312g = r3
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r2.f311f = r0
            java.lang.Object r1 = r3.f315b
            java.io.File r1 = (java.io.File) r1
            boolean r1 = r1.isDirectory()
            java.lang.Object r3 = r3.f315b
            java.io.File r3 = (java.io.File) r3
            if (r1 == 0) goto L22
            B1.c r3 = r2.b(r3)
            r0.push(r3)
            goto L34
        L22:
            boolean r1 = r3.isFile()
            if (r1 == 0) goto L31
            B1.e r1 = new B1.e
            r1.<init>(r3)
            r0.push(r1)
            goto L34
        L31:
            r3 = 2
            r2.f7156d = r3
        L34:
            return
    }

    @Override // s1.b
    public final void a() {
            r4 = this;
        L0:
            java.util.ArrayDeque r0 = r4.f311f
            java.lang.Object r1 = r0.peek()
            B1.h r1 = (B1.h) r1
            if (r1 != 0) goto Lc
            r0 = 0
            goto L3c
        Lc:
            java.io.File r2 = r1.a()
            if (r2 != 0) goto L16
            r0.pop()
            goto L0
        L16:
            java.io.File r1 = r1.f313a
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L3b
            boolean r1 = r2.isDirectory()
            if (r1 == 0) goto L3b
            int r1 = r0.size()
            B1.i r3 = r4.f312g
            r3.getClass()
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r1 < r3) goto L33
            goto L3b
        L33:
            B1.c r1 = r4.b(r2)
            r0.push(r1)
            goto L0
        L3b:
            r0 = r2
        L3c:
            if (r0 == 0) goto L44
            r4.f7157e = r0
            r0 = 1
            r4.f7156d = r0
            goto L47
        L44:
            r0 = 2
            r4.f7156d = r0
        L47:
            return
    }

    public final B1.c b(java.io.File r3) {
            r2 = this;
            B1.i r0 = r2.f312g
            java.lang.Object r0 = r0.f316c
            B1.j r0 = (B1.j) r0
            int r0 = r0.ordinal()
            if (r0 == 0) goto L1b
            r1 = 1
            if (r0 != r1) goto L15
            B1.d r0 = new B1.d
            r0.<init>(r2, r3)
            goto L20
        L15:
            M1.o r3 = new M1.o
            r3.<init>()
            throw r3
        L1b:
            B1.f r0 = new B1.f
            r0.<init>(r2, r3)
        L20:
            return r0
    }
}
