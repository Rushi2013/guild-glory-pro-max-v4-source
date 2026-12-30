package p;
/* renamed from: p.c0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0638c0 {

    /* renamed from: a  reason: collision with root package name */
    public final p.C0673u0 f5742a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f5743b;

    public C0638c0(p.C0673u0 r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f5742a = r1
            r0.f5743b = r2
            return
    }

    public final java.lang.Object a(long r3, long r5, x1.c r7) {
            r2 = this;
            boolean r3 = r7 instanceof p.C0636b0
            if (r3 == 0) goto L13
            r3 = r7
            p.b0 r3 = (p.C0636b0) r3
            int r4 = r3.f5738j
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r4 & r0
            if (r1 == 0) goto L13
            int r4 = r4 - r0
            r3.f5738j = r4
            goto L18
        L13:
            p.b0 r3 = new p.b0
            r3.<init>(r2, r7)
        L18:
            java.lang.Object r4 = r3.f5736h
            w1.a r7 = w1.a.f7763d
            int r0 = r3.f5738j
            r1 = 1
            if (r0 == 0) goto L31
            if (r0 != r1) goto L29
            long r5 = r3.f5735g
            Y.d.o0(r4)
            goto L45
        L29:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L31:
            Y.d.o0(r4)
            boolean r4 = r2.f5743b
            if (r4 == 0) goto L4e
            r3.f5735g = r5
            r3.f5738j = r1
            p.u0 r4 = r2.f5742a
            java.lang.Object r4 = r4.b(r5, r3)
            if (r4 != r7) goto L45
            return r7
        L45:
            L0.o r4 = (L0.o) r4
            long r3 = r4.f1925a
            long r3 = L0.o.d(r5, r3)
            goto L50
        L4e:
            r3 = 0
        L50:
            L0.o r5 = new L0.o
            r5.<init>(r3)
            return r5
    }
}
