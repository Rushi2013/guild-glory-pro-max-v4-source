package A0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public int f270a;

    /* renamed from: b  reason: collision with root package name */
    public float f271b;

    /* renamed from: c  reason: collision with root package name */
    public final java.lang.Object f272c;

    public q(int r1, w0.e r2) {
            r0 = this;
            r0.<init>()
            r0.f270a = r1
            r0.f272c = r2
            return
    }

    public q(A0.H r1) {
            r0 = this;
            r0.<init>()
            r0.f272c = r1
            r1 = -1
            r0.f270a = r1
            return
    }

    public float a(int r6, boolean r7, boolean r8, boolean r9) {
            r5 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r5.f272c
            A0.H r2 = (A0.H) r2
            if (r7 == 0) goto L1d
            android.text.Layout r3 = r2.f246f
            int r3 = A0.C.c(r3, r6, r7)
            android.text.Layout r4 = r2.f246f
            int r4 = r4.getLineStart(r3)
            int r3 = r2.f(r3)
            if (r6 == r4) goto L1f
            if (r6 != r3) goto L1d
            goto L1f
        L1d:
            r3 = r1
            goto L20
        L1f:
            r3 = r0
        L20:
            int r4 = r6 * 4
            if (r9 == 0) goto L28
            if (r3 == 0) goto L2d
            r0 = r1
            goto L2d
        L28:
            if (r3 == 0) goto L2c
            r0 = 2
            goto L2d
        L2c:
            r0 = 3
        L2d:
            int r4 = r4 + r0
            int r0 = r5.f270a
            if (r0 != r4) goto L35
            float r6 = r5.f271b
            return r6
        L35:
            if (r9 == 0) goto L3c
            float r6 = r2.h(r6, r7)
            goto L40
        L3c:
            float r6 = r2.i(r6, r7)
        L40:
            if (r8 == 0) goto L46
            r5.f270a = r4
            r5.f271b = r6
        L46:
            return r6
    }

    public java.lang.Object b(float r5, x1.c r6) {
            r4 = this;
            boolean r0 = r6 instanceof w0.i
            if (r0 == 0) goto L13
            r0 = r6
            w0.i r0 = (w0.i) r0
            int r1 = r0.f7756j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f7756j = r1
            goto L18
        L13:
            w0.i r0 = new w0.i
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f7754h
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f7756j
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            A0.q r5 = r0.f7753g
            Y.d.o0(r6)
            goto L49
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            Y.d.o0(r6)
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r5)
            r0.f7753g = r4
            r0.f7756j = r3
            java.lang.Object r5 = r4.f272c
            w0.e r5 = (w0.e) r5
            java.lang.Object r6 = r5.invoke(r6, r0)
            if (r6 != r1) goto L48
            return r1
        L48:
            r5 = r4
        L49:
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            float r0 = r5.f271b
            float r0 = r0 + r6
            r5.f271b = r0
            r1.m r5 = r1.C0871m.f7018a
            return r5
    }
}
