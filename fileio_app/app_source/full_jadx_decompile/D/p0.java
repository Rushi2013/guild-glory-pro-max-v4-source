package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class p0 extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f814e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f815f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f816g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f817h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ D.N f818i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ int f819j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ int f820k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ r.T f821l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ o0.InterfaceC0546W f822m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ int f823n;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ int f824o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer f825p;

    /* renamed from: q  reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f826q;

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer f827r;

    public p0(java.util.ArrayList r1, java.util.ArrayList r2, java.util.ArrayList r3, java.util.ArrayList r4, D.N r5, int r6, int r7, r.T r8, o0.InterfaceC0546W r9, int r10, int r11, java.lang.Integer r12, java.util.ArrayList r13, java.lang.Integer r14) {
            r0 = this;
            r0.f814e = r1
            r0.f815f = r2
            r0.f816g = r3
            r0.f817h = r4
            r0.f818i = r5
            r0.f819j = r6
            r0.f820k = r7
            r0.f821l = r8
            r0.f822m = r9
            r0.f823n = r10
            r0.f824o = r11
            r0.f825p = r12
            r0.f826q = r13
            r0.f827r = r14
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r11) {
            r10 = this;
            o0.L r11 = (o0.AbstractC0536L) r11
            java.util.ArrayList r0 = r10.f814e
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r1) goto L18
            java.lang.Object r4 = r0.get(r3)
            o0.M r4 = (o0.AbstractC0537M) r4
            o0.AbstractC0536L.d(r11, r4, r2, r2)
            int r3 = r3 + 1
            goto La
        L18:
            java.util.ArrayList r0 = r10.f815f
            int r1 = r0.size()
            r3 = r2
        L1f:
            if (r3 >= r1) goto L2d
            java.lang.Object r4 = r0.get(r3)
            o0.M r4 = (o0.AbstractC0537M) r4
            o0.AbstractC0536L.d(r11, r4, r2, r2)
            int r3 = r3 + 1
            goto L1f
        L2d:
            java.util.ArrayList r0 = r10.f816g
            int r1 = r0.size()
            r3 = r2
        L34:
            int r4 = r10.f823n
            if (r3 >= r1) goto L5b
            java.lang.Object r5 = r0.get(r3)
            o0.M r5 = (o0.AbstractC0537M) r5
            int r6 = r10.f819j
            int r7 = r10.f820k
            int r6 = r6 - r7
            int r6 = r6 / 2
            o0.W r7 = r10.f822m
            L0.k r8 = r7.getLayoutDirection()
            r.T r9 = r10.f821l
            int r7 = r9.b(r7, r8)
            int r7 = r7 + r6
            int r6 = r10.f824o
            int r4 = r4 - r6
            o0.AbstractC0536L.d(r11, r5, r7, r4)
            int r3 = r3 + 1
            goto L34
        L5b:
            java.util.ArrayList r0 = r10.f817h
            int r1 = r0.size()
            r3 = r2
        L62:
            if (r3 >= r1) goto L7c
            java.lang.Object r5 = r0.get(r3)
            o0.M r5 = (o0.AbstractC0537M) r5
            java.lang.Integer r6 = r10.f825p
            if (r6 == 0) goto L73
            int r6 = r6.intValue()
            goto L74
        L73:
            r6 = r2
        L74:
            int r6 = r4 - r6
            o0.AbstractC0536L.d(r11, r5, r2, r6)
            int r3 = r3 + 1
            goto L62
        L7c:
            D.N r0 = r10.f818i
            if (r0 == 0) goto La1
            java.util.ArrayList r1 = r10.f826q
            int r3 = r1.size()
        L86:
            if (r2 >= r3) goto La1
            java.lang.Object r5 = r1.get(r2)
            o0.M r5 = (o0.AbstractC0537M) r5
            java.lang.Integer r6 = r10.f827r
            D1.i.b(r6)
            int r6 = r6.intValue()
            int r6 = r4 - r6
            int r7 = r0.f587a
            o0.AbstractC0536L.d(r11, r5, r7, r6)
            int r2 = r2 + 1
            goto L86
        La1:
            r1.m r11 = r1.C0871m.f7018a
            return r11
    }
}
