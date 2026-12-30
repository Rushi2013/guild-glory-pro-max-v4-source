package q0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Y extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f6244e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ q0.Z f6245f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ S.p f6246g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ q0.C0752d f6247h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ long f6248i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ q0.r f6249j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ boolean f6250k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ boolean f6251l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ float f6252m;

    public /* synthetic */ Y(q0.Z r1, S.p r2, q0.C0752d r3, long r4, q0.r r6, boolean r7, boolean r8, float r9, int r10) {
            r0 = this;
            r0.f6244e = r10
            r0.f6245f = r1
            r0.f6246g = r2
            r0.f6247h = r3
            r0.f6248i = r4
            r0.f6249j = r6
            r0.f6250k = r7
            r0.f6251l = r8
            r0.f6252m = r9
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r17 = this;
            r0 = r17
            int r1 = r0.f6244e
            switch(r1) {
                case 0: goto L27;
                default: goto L7;
            }
        L7:
            q0.d r1 = r0.f6247h
            int r1 = r1.a()
            S.p r2 = r0.f6246g
            S.p r4 = q0.AbstractC0754f.e(r2, r1)
            q0.r r8 = r0.f6249j
            boolean r9 = r0.f6250k
            q0.Z r3 = r0.f6245f
            q0.d r5 = r0.f6247h
            long r6 = r0.f6248i
            boolean r10 = r0.f6251l
            float r11 = r0.f6252m
            r3.Y0(r4, r5, r6, r8, r9, r10, r11)
            r1.m r1 = r1.C0871m.f7018a
            return r1
        L27:
            q0.d r1 = r0.f6247h
            int r1 = r1.a()
            S.p r2 = r0.f6246g
            S.p r1 = q0.AbstractC0754f.e(r2, r1)
            boolean r14 = r0.f6251l
            q0.Z r2 = r0.f6245f
            q0.d r6 = r0.f6247h
            long r7 = r0.f6248i
            q0.r r15 = r0.f6249j
            boolean r10 = r0.f6250k
            if (r1 != 0) goto L4a
            r3 = r6
            r4 = r7
            r6 = r15
            r7 = r10
            r8 = r14
            r2.N0(r3, r4, r6, r7, r8)
            goto L62
        L4a:
            r2.getClass()
            q0.Y r13 = new q0.Y
            float r12 = r0.f6252m
            r16 = 0
            r3 = r13
            r4 = r2
            r5 = r1
            r9 = r15
            r11 = r14
            r2 = r12
            r0 = r13
            r13 = r16
            r3.<init>(r4, r5, r6, r7, r9, r10, r11, r12, r13)
            r15.b(r1, r2, r14, r0)
        L62:
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
