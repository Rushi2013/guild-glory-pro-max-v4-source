package D;
/* renamed from: D.e0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0055e0 extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f679e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ S.q f680f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ long f681g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ long f682h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ int f683i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ float f684j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ int f685k;

    public C0055e0(S.q r2, long r3, float r5, long r6, int r8, int r9) {
            r1 = this;
            r0 = 0
            r1.f679e = r0
            r1.f680f = r2
            r1.f681g = r3
            r1.f684j = r5
            r1.f682h = r6
            r1.f683i = r8
            r1.f685k = r9
            r2 = 2
            r1.<init>(r2)
            return
    }

    public C0055e0(S.q r2, long r3, long r5, int r7, float r8, int r9) {
            r1 = this;
            r0 = 1
            r1.f679e = r0
            r1.f680f = r2
            r1.f681g = r3
            r1.f682h = r5
            r1.f683i = r7
            r1.f684j = r8
            r1.f685k = r9
            r2 = 2
            r1.<init>(r2)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r11, java.lang.Object r12) {
            r10 = this;
            int r0 = r10.f679e
            switch(r0) {
                case 0: goto L25;
                default: goto L5;
            }
        L5:
            r8 = r11
            G.p r8 = (G.C0113p) r8
            java.lang.Number r12 = (java.lang.Number) r12
            r12.intValue()
            int r11 = r10.f685k
            r11 = r11 | 1
            int r3 = G.C0089d.T(r11)
            long r4 = r10.f681g
            long r6 = r10.f682h
            S.q r9 = r10.f680f
            int r2 = r10.f683i
            float r1 = r10.f684j
            D.i0.b(r1, r2, r3, r4, r6, r8, r9)
            r1.m r11 = r1.C0871m.f7018a
            return r11
        L25:
            r7 = r11
            G.p r7 = (G.C0113p) r7
            java.lang.Number r12 = (java.lang.Number) r12
            r12.intValue()
            int r11 = r10.f685k
            r11 = r11 | 1
            int r2 = G.C0089d.T(r11)
            long r3 = r10.f681g
            float r0 = r10.f684j
            S.q r8 = r10.f680f
            long r5 = r10.f682h
            int r1 = r10.f683i
            D.i0.a(r0, r1, r2, r3, r5, r7, r8)
            r1.m r11 = r1.C0871m.f7018a
            return r11
    }
}
