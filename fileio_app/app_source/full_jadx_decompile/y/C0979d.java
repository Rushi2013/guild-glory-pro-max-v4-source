package y;
/* renamed from: y.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0979d extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7921h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f7922i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ r0.X f7923j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ O0.g f7924k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ y.C0981f f7925l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ y.u f7926m;

    public C0979d(r0.X r1, O0.g r2, y.C0981f r3, y.u r4, v1.d r5) {
            r0 = this;
            r0.f7923j = r1
            r0.f7924k = r2
            r0.f7925l = r3
            r0.f7926m = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r8, v1.d r9) {
            r7 = this;
            y.d r6 = new y.d
            r0.X r1 = r7.f7923j
            O0.g r2 = r7.f7924k
            y.f r3 = r7.f7925l
            y.u r4 = r7.f7926m
            r0 = r6
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f7922i = r8
            return r6
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r11) {
            r10 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r10.f7921h
            r2 = 0
            r3 = 1
            y.f r4 = r10.f7925l
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L14
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L14:
            Y.d.o0(r11)     // Catch: java.lang.Throwable -> L1d
            M1.o r11 = new M1.o     // Catch: java.lang.Throwable -> L1d
            r11.<init>()     // Catch: java.lang.Throwable -> L1d
            throw r11     // Catch: java.lang.Throwable -> L1d
        L1d:
            r11 = move-exception
            goto L5f
        L1f:
            Y.d.o0(r11)
            java.lang.Object r11 = r10.f7922i
            M1.w r11 = (M1.InterfaceC0156w) r11
            y.w r1 = y.x.f7976a
            r0.X r5 = r10.f7923j
            android.view.View r6 = r5.f6720d
            r1.getClass()
            y.s r1 = new y.s
            r1.<init>(r6)
            y.y r6 = new y.y
            android.view.View r7 = r5.f6720d
            y.c r8 = new y.c
            y.u r9 = r10.f7926m
            r8.<init>(r9)
            r6.<init>(r7, r8, r1)
            boolean r7 = x.AbstractC0971d.f7784a
            if (r7 == 0) goto L50
            y.b r7 = new y.b
            r7.<init>(r4, r1, r2)
            r1 = 3
            r8 = 0
            M1.AbstractC0157x.p(r11, r2, r8, r7, r1)
        L50:
            O0.g r11 = r10.f7924k
            if (r11 == 0) goto L57
            r11.invoke(r6)
        L57:
            r4.f7934c = r6
            r10.f7921h = r3     // Catch: java.lang.Throwable -> L1d
            r5.a(r6, r10)     // Catch: java.lang.Throwable -> L1d
            return r0
        L5f:
            r4.f7934c = r2
            throw r11
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            y.d r1 = (y.C0979d) r1
            r1.m r2 = r1.C0871m.f7018a
            r1.d(r2)
            w1.a r1 = w1.a.f7763d
            return r1
    }
}
