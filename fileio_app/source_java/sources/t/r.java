package t;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    public final P.c f7266a;

    /* renamed from: b  reason: collision with root package name */
    public final C.v f7267b;

    /* renamed from: c  reason: collision with root package name */
    public final java.util.LinkedHashMap f7268c;

    public r(P.c r1, C.v r2) {
            r0 = this;
            r0.<init>()
            r0.f7266a = r1
            r0.f7267b = r2
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f7268c = r1
            return
    }

    public final kotlin.jvm.functions.Function2 a(java.lang.Object r6, int r7, java.lang.Object r8) {
            r5 = this;
            java.util.LinkedHashMap r0 = r5.f7268c
            java.lang.Object r1 = r0.get(r6)
            t.q r1 = (t.q) r1
            r2 = 1
            r3 = 1403994769(0x53af4291, float:1.5054722E12)
            if (r1 == 0) goto L2f
            int r4 = r1.f7263c
            if (r4 != r7) goto L2f
            java.lang.Object r4 = r1.f7262b
            boolean r4 = D1.i.a(r4, r8)
            if (r4 == 0) goto L2f
            O.o r6 = r1.f7264d
            if (r6 != 0) goto L49
            D.c r6 = new D.c
            t.r r7 = r1.f7265e
            r8 = 5
            r6.<init>(r7, r8, r1)
            O.o r7 = new O.o
            r7.<init>(r3, r6, r2)
            r1.f7264d = r7
        L2d:
            r6 = r7
            goto L49
        L2f:
            t.q r1 = new t.q
            r1.<init>(r5, r7, r6, r8)
            r0.put(r6, r1)
            O.o r6 = r1.f7264d
            if (r6 != 0) goto L49
            D.c r6 = new D.c
            r7 = 5
            r6.<init>(r5, r7, r1)
            O.o r7 = new O.o
            r7.<init>(r3, r6, r2)
            r1.f7264d = r7
            goto L2d
        L49:
            return r6
    }

    public final java.lang.Object b(java.lang.Object r4) {
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            java.util.LinkedHashMap r1 = r3.f7268c
            java.lang.Object r1 = r1.get(r4)
            t.q r1 = (t.q) r1
            if (r1 == 0) goto L11
            java.lang.Object r0 = r1.f7262b
            goto L25
        L11:
            C.v r1 = r3.f7267b
            java.lang.Object r1 = r1.invoke()
            s.h r1 = (s.C0880h) r1
            A.l r2 = r1.f7049d
            int r4 = r2.b(r4)
            r2 = -1
            if (r4 == r2) goto L25
            r1.b(r4)
        L25:
            return r0
    }
}
