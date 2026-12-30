package G;
/* renamed from: G.z  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0130z extends G.AbstractC0114p0 {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f1626b;

    /* renamed from: c  reason: collision with root package name */
    public final java.lang.Object f1627c;

    public C0130z() {
            r1 = this;
            r0 = 0
            r1.f1626b = r0
            G.a r0 = G.C0083a.f1434g
            r1.<init>(r0)
            G.A r0 = new G.A
            r0.<init>()
            r1.f1627c = r0
            return
    }

    public C0130z(G.M0 r2, kotlin.jvm.functions.Function0 r3) {
            r1 = this;
            r0 = 1
            r1.f1626b = r0
            r1.<init>(r3)
            r1.f1627c = r2
            return
    }

    @Override // G.AbstractC0114p0
    public final G.C0116q0 a(java.lang.Object r14) {
            r13 = this;
            int r0 = r13.f1626b
            switch(r0) {
                case 0: goto L1b;
                default: goto L5;
            }
        L5:
            G.q0 r0 = new G.q0
            if (r14 != 0) goto Lc
            r1 = 1
        La:
            r4 = r1
            goto Le
        Lc:
            r1 = 0
            goto La
        Le:
            r6 = 1
            java.lang.Object r1 = r13.f1627c
            r5 = r1
            G.M0 r5 = (G.M0) r5
            r1 = r0
            r2 = r13
            r3 = r14
            r1.<init>(r2, r3, r4, r5, r6)
            return r0
        L1b:
            G.q0 r0 = new G.q0
            if (r14 != 0) goto L22
            r1 = 1
        L20:
            r10 = r1
            goto L24
        L22:
            r1 = 0
            goto L20
        L24:
            r12 = 1
            r11 = 0
            r7 = r0
            r8 = r13
            r9 = r14
            r7.<init>(r8, r9, r10, r11, r12)
            return r0
    }

    @Override // G.AbstractC0114p0
    public G.V0 b() {
            r1 = this;
            int r0 = r1.f1626b
            switch(r0) {
                case 0: goto La;
                default: goto L5;
            }
        L5:
            G.V0 r0 = super.b()
            return r0
        La:
            java.lang.Object r0 = r1.f1627c
            G.A r0 = (G.A) r0
            return r0
    }
}
