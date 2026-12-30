package p;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Y0 {

    /* renamed from: f  reason: collision with root package name */
    public static final m.C0461k f5719f = null;

    /* renamed from: a  reason: collision with root package name */
    public final m.o0 f5720a;

    /* renamed from: b  reason: collision with root package name */
    public long f5721b;

    /* renamed from: c  reason: collision with root package name */
    public m.C0461k f5722c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f5723d;

    /* renamed from: e  reason: collision with root package name */
    public float f5724e;

    static {
            m.k r0 = new m.k
            r1 = 0
            r0.<init>(r1)
            p.Y0.f5719f = r0
            return
    }

    public Y0(m.InterfaceC0459i r3) {
            r2 = this;
            r2.<init>()
            y.s r0 = m.n0.f4862a
            m.o0 r3 = r3.a(r0)
            r2.f5720a = r3
            r0 = -9223372036854775808
            r2.f5721b = r0
            m.k r3 = p.Y0.f5719f
            r2.f5722c = r3
            return
    }

    public final java.lang.Object a(P.h r18, n.C0495o r19, x1.c r20) {
            r17 = this;
            r1 = r17
            r0 = r20
            boolean r2 = r0 instanceof p.W0
            if (r2 == 0) goto L17
            r2 = r0
            p.W0 r2 = (p.W0) r2
            int r3 = r2.f5714m
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f5714m = r3
            goto L1c
        L17:
            p.W0 r2 = new p.W0
            r2.<init>(r1, r0)
        L1c:
            java.lang.Object r0 = r2.f5712k
            w1.a r3 = w1.a.f7763d
            int r4 = r2.f5714m
            m.k r5 = p.Y0.f5719f
            r6 = -9223372036854775808
            r8 = 0
            r9 = 2
            r10 = 0
            r11 = 1
            if (r4 == 0) goto L60
            if (r4 == r11) goto L46
            if (r4 != r9) goto L3e
            r1.c r3 = r2.f5709h
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            p.Y0 r2 = r2.f5708g
            Y.d.o0(r0)     // Catch: java.lang.Throwable -> L3b
            goto Lec
        L3b:
            r0 = move-exception
            goto Lfa
        L3e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L46:
            float r4 = r2.f5711j
            kotlin.jvm.functions.Function0 r12 = r2.f5710i
            r1.c r13 = r2.f5709h
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            p.Y0 r14 = r2.f5708g
            Y.d.o0(r0)     // Catch: java.lang.Throwable -> L5c
            r0 = r13
            r13 = r4
            r4 = r14
            r16 = r12
            r12 = r2
            r2 = r16
            goto Lb8
        L5c:
            r0 = move-exception
            r2 = r14
            goto Lfa
        L60:
            Y.d.o0(r0)
            boolean r0 = r1.f5723d
            if (r0 != 0) goto L101
            v1.i r0 = r2.f7892e
            D1.i.b(r0)
            S.b r4 = S.b.f2848s
            v1.g r0 = r0.j(r4)
            S.r r0 = (S.r) r0
            if (r0 == 0) goto L7b
            float r0 = r0.q()
            goto L7d
        L7b:
            r0 = 1065353216(0x3f800000, float:1.0)
        L7d:
            r1.f5723d = r11
            r13 = r0
            r4 = r1
            r12 = r2
            r0 = r18
            r2 = r19
        L86:
            float r14 = r4.f5724e     // Catch: java.lang.Throwable -> Lf8
            float r14 = java.lang.Math.abs(r14)     // Catch: java.lang.Throwable -> Lf8
            r15 = 1008981770(0x3c23d70a, float:0.01)
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            if (r14 >= 0) goto L99
        L93:
            r16 = r4
            r4 = r2
            r2 = r16
            goto Lc0
        L99:
            p.X0 r14 = new p.X0     // Catch: java.lang.Throwable -> Lf8
            r14.<init>(r4, r13, r0)     // Catch: java.lang.Throwable -> Lf8
            r12.f5708g = r4     // Catch: java.lang.Throwable -> Lf8
            r12.f5709h = r0     // Catch: java.lang.Throwable -> Lf8
            r12.f5710i = r2     // Catch: java.lang.Throwable -> Lf8
            r12.f5711j = r13     // Catch: java.lang.Throwable -> Lf8
            r12.f5714m = r11     // Catch: java.lang.Throwable -> Lf8
            v1.i r15 = r12.f7892e     // Catch: java.lang.Throwable -> Lf8
            D1.i.b(r15)     // Catch: java.lang.Throwable -> Lf8
            G.X r15 = G.C0089d.E(r15)     // Catch: java.lang.Throwable -> Lf8
            java.lang.Object r14 = r15.v(r14, r12)     // Catch: java.lang.Throwable -> Lf8
            if (r14 != r3) goto Lb8
            return r3
        Lb8:
            r2.invoke()     // Catch: java.lang.Throwable -> Lf8
            int r14 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r14 != 0) goto L86
            goto L93
        Lc0:
            float r11 = r2.f5724e     // Catch: java.lang.Throwable -> L3b
            float r11 = java.lang.Math.abs(r11)     // Catch: java.lang.Throwable -> L3b
            int r8 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r8 != 0) goto Lcb
            goto Lef
        Lcb:
            A.y r8 = new A.y     // Catch: java.lang.Throwable -> L3b
            r11 = 24
            r8.<init>(r2, r11, r0)     // Catch: java.lang.Throwable -> L3b
            r12.f5708g = r2     // Catch: java.lang.Throwable -> L3b
            r12.f5709h = r4     // Catch: java.lang.Throwable -> L3b
            r0 = 0
            r12.f5710i = r0     // Catch: java.lang.Throwable -> L3b
            r12.f5714m = r9     // Catch: java.lang.Throwable -> L3b
            v1.i r0 = r12.f7892e     // Catch: java.lang.Throwable -> L3b
            D1.i.b(r0)     // Catch: java.lang.Throwable -> L3b
            G.X r0 = G.C0089d.E(r0)     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r0 = r0.v(r8, r12)     // Catch: java.lang.Throwable -> L3b
            if (r0 != r3) goto Leb
            return r3
        Leb:
            r3 = r4
        Lec:
            r3.invoke()     // Catch: java.lang.Throwable -> L3b
        Lef:
            r2.f5721b = r6
            r2.f5722c = r5
            r2.f5723d = r10
            r1.m r0 = r1.C0871m.f7018a
            return r0
        Lf8:
            r0 = move-exception
            r2 = r4
        Lfa:
            r2.f5721b = r6
            r2.f5722c = r5
            r2.f5723d = r10
            throw r0
        L101:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "animateToZero called while previous animation is running"
            r0.<init>(r2)
            throw r0
    }
}
