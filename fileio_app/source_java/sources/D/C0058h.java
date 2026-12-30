package D;
/* renamed from: D.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0058h extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f695e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ O.o f696f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f697g;

    public C0058h(O.o r2, int r3, int r4) {
            r1 = this;
            r0 = 2
            r1.f695e = r4
            switch(r4) {
                case 1: goto L12;
                default: goto L6;
            }
        L6:
            float r4 = D.AbstractC0064n.f765a
            float r4 = D.AbstractC0064n.f765a
            r1.f696f = r2
            r1.f697g = r3
            r1.<init>(r0)
            return
        L12:
            r1.f696f = r2
            r1.f697g = r3
            r1.<init>(r0)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            r1.m r0 = r1.C0871m.f7018a
            O.o r1 = r4.f696f
            int r2 = r4.f697g
            int r3 = r4.f695e
            G.p r5 = (G.C0113p) r5
            java.lang.Number r6 = (java.lang.Number) r6
            r6.intValue()
            switch(r3) {
                case 0: goto L1c;
                default: goto L12;
            }
        L12:
            r6 = r2 | 1
            int r6 = G.C0089d.T(r6)
            Y.f.c(r1, r5, r6)
            return r0
        L1c:
            r6 = r2 | 1
            int r6 = G.C0089d.T(r6)
            float r2 = D.AbstractC0064n.f765a
            float r2 = D.AbstractC0064n.f765a
            D.AbstractC0064n.b(r1, r5, r6)
            return r0
    }
}
