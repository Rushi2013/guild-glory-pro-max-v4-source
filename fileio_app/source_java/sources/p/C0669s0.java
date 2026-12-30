package p;
/* renamed from: p.s0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0669s0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public long f5858h;

    /* renamed from: i  reason: collision with root package name */
    public int f5859i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ long f5860j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ p.C0673u0 f5861k;

    public C0669s0(p.C0673u0 r1, v1.d r2) {
            r0 = this;
            r0.f5861k = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            p.s0 r0 = new p.s0
            p.u0 r1 = r2.f5861k
            r0.<init>(r1, r4)
            L0.o r3 = (L0.o) r3
            long r3 = r3.f1925a
            r0.f5860j = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r12) {
            r11 = this;
            w1.a r6 = w1.a.f7763d
            int r0 = r11.f5859i
            r1 = 3
            r2 = 2
            r3 = 1
            p.u0 r4 = r11.f5861k
            if (r0 == 0) goto L33
            if (r0 == r3) goto L2c
            if (r0 == r2) goto L23
            if (r0 != r1) goto L1b
            long r0 = r11.f5858h
            long r2 = r11.f5860j
            Y.d.o0(r12)
            r9 = r0
            r0 = r12
            goto L76
        L1b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L23:
            long r2 = r11.f5858h
            long r7 = r11.f5860j
            Y.d.o0(r12)
            r0 = r12
            goto L5b
        L2c:
            long r7 = r11.f5860j
            Y.d.o0(r12)
            r0 = r12
            goto L45
        L33:
            Y.d.o0(r12)
            long r7 = r11.f5860j
            F0.n r0 = r4.f5873f
            r11.f5860j = r7
            r11.f5859i = r3
            java.lang.Object r0 = r0.e(r7, r11)
            if (r0 != r6) goto L45
            return r6
        L45:
            L0.o r0 = (L0.o) r0
            long r9 = r0.f1925a
            long r9 = L0.o.d(r7, r9)
            r11.f5860j = r7
            r11.f5858h = r9
            r11.f5859i = r2
            java.lang.Object r0 = r4.b(r9, r11)
            if (r0 != r6) goto L5a
            return r6
        L5a:
            r2 = r9
        L5b:
            L0.o r0 = (L0.o) r0
            long r9 = r0.f1925a
            F0.n r0 = r4.f5873f
            long r2 = L0.o.d(r2, r9)
            r11.f5860j = r7
            r11.f5858h = r9
            r11.f5859i = r1
            r1 = r2
            r3 = r9
            r5 = r11
            java.lang.Object r0 = r0.d(r1, r3, r5)
            if (r0 != r6) goto L75
            return r6
        L75:
            r2 = r7
        L76:
            L0.o r0 = (L0.o) r0
            long r0 = r0.f1925a
            long r0 = L0.o.d(r9, r0)
            long r0 = L0.o.d(r2, r0)
            L0.o r2 = new L0.o
            r2.<init>(r0)
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            L0.o r4 = (L0.o) r4
            long r0 = r4.f1925a
            v1.d r5 = (v1.d) r5
            p.s0 r4 = new p.s0
            p.u0 r2 = r3.f5861k
            r4.<init>(r2, r5)
            r4.f5860j = r0
            r1.m r5 = r1.C0871m.f7018a
            java.lang.Object r4 = r4.d(r5)
            return r4
    }
}
