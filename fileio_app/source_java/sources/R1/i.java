package R1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class i extends D1.o implements J1.c {

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ int f2798k;

    public /* synthetic */ i(int r7, int r8, java.lang.Class r9, java.lang.Object r10, java.lang.String r11, java.lang.String r12) {
            r6 = this;
            r6.f2798k = r8
            r0 = r6
            r1 = r10
            r2 = r9
            r3 = r11
            r4 = r12
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    @Override // D1.c
    public final J1.a b() {
            r1 = this;
            D1.v r0 = D1.u.f944a
            r0.getClass()
            return r1
    }

    @Override // J1.c
    public final java.lang.Object get() {
            r1 = this;
            int r0 = r1.f2798k
            switch(r0) {
                case 0: goto Le;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r1.f924e
            G.S0 r0 = (G.S0) r0
            java.lang.Object r0 = r0.getValue()
            return r0
        Le:
            java.lang.Object r0 = r1.f924e
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            return r0
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r1 = this;
            java.lang.Object r0 = r1.get()
            return r0
    }
}
