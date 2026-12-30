package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class X implements M1.InterfaceC0156w {

    /* renamed from: d  reason: collision with root package name */
    public final android.view.View f6720d;

    /* renamed from: e  reason: collision with root package name */
    public final F0.z f6721e;

    /* renamed from: f  reason: collision with root package name */
    public final M1.InterfaceC0156w f6722f;

    /* renamed from: g  reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference f6723g;

    public X(android.view.View r1, F0.z r2, M1.InterfaceC0156w r3) {
            r0 = this;
            r0.<init>()
            r0.f6720d = r1
            r0.f6721e = r2
            r0.f6722f = r3
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            r2 = 0
            r1.<init>(r2)
            r0.f6723g = r1
            return
    }

    public final void a(y.y r6, x1.c r7) {
            r5 = this;
            boolean r0 = r7 instanceof r0.V
            if (r0 == 0) goto L13
            r0 = r7
            r0.V r0 = (r0.V) r0
            int r1 = r0.f6716i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6716i = r1
            goto L18
        L13:
            r0.V r0 = new r0.V
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f6714g
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f6716i
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2b:
            Y.d.o0(r7)
            goto L4f
        L2f:
            Y.d.o0(r7)
            java.util.concurrent.atomic.AtomicReference r7 = r5.f6723g
            A.y r2 = new A.y
            r4 = 28
            r2.<init>(r6, r4, r5)
            r0.W r6 = new r0.W
            r4 = 0
            r6.<init>(r5, r4)
            r0.f6716i = r3
            S.t r3 = new S.t
            r3.<init>(r2, r7, r6, r4)
            java.lang.Object r6 = M1.AbstractC0157x.d(r3, r0)
            if (r6 != r1) goto L4f
            return
        L4f:
            M1.o r6 = new M1.o
            r6.<init>()
            throw r6
    }

    @Override // M1.InterfaceC0156w
    public final v1.i n() {
            r1 = this;
            M1.w r0 = r1.f6722f
            v1.i r0 = r0.n()
            return r0
    }
}
