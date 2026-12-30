package t;
/* renamed from: t.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0902d implements S.o {

    /* renamed from: a  reason: collision with root package name */
    public boolean f7237a;

    /* renamed from: b  reason: collision with root package name */
    public v1.k f7238b;

    public final java.lang.Object k(x1.c r6) {
            r5 = this;
            boolean r0 = r6 instanceof t.C0901c
            if (r0 == 0) goto L13
            r0 = r6
            t.c r0 = (t.C0901c) r0
            int r1 = r0.f7236j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f7236j = r1
            goto L18
        L13:
            t.c r0 = new t.c
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f7234h
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f7236j
            r1.m r3 = r1.C0871m.f7018a
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2b
            v1.k r0 = r0.f7233g
            Y.d.o0(r6)
            goto L55
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L33:
            Y.d.o0(r6)
            boolean r6 = r5.f7237a
            if (r6 != 0) goto L5a
            v1.k r6 = r5.f7238b
            r0.f7233g = r6
            r0.f7236j = r4
            v1.k r2 = new v1.k
            v1.d r0 = Y.h.w(r0)
            w1.a r4 = w1.a.f7764e
            r2.<init>(r0, r4)
            r5.f7238b = r2
            java.lang.Object r0 = r2.a()
            if (r0 != r1) goto L54
            return r1
        L54:
            r0 = r6
        L55:
            if (r0 == 0) goto L5a
            r0.r(r3)
        L5a:
            return r3
    }
}
