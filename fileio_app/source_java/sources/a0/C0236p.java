package a0;
/* renamed from: a0.p  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0236p extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f3377e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ a0.C0237q f3378f;

    public /* synthetic */ C0236p(a0.C0237q r1, int r2) {
            r0 = this;
            r0.f3377e = r2
            r0.f3378f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r10) {
            r9 = this;
            int r0 = r9.f3377e
            switch(r0) {
                case 0: goto L22;
                default: goto L5;
            }
        L5:
            java.lang.Number r10 = (java.lang.Number) r10
            double r0 = r10.doubleValue()
            a0.q r10 = r9.f3378f
            a0.i r2 = r10.f3387k
            double r3 = r2.b(r0)
            float r0 = r10.f3381e
            double r5 = (double) r0
            float r10 = r10.f3382f
            double r7 = (double) r10
            double r0 = a.AbstractC0220a.s(r3, r5, r7)
            java.lang.Double r10 = java.lang.Double.valueOf(r0)
            return r10
        L22:
            java.lang.Number r10 = (java.lang.Number) r10
            double r0 = r10.doubleValue()
            a0.q r10 = r9.f3378f
            a0.i r6 = r10.f3390n
            float r2 = r10.f3381e
            double r2 = (double) r2
            float r10 = r10.f3382f
            double r4 = (double) r10
            double r0 = a.AbstractC0220a.s(r0, r2, r4)
            double r0 = r6.b(r0)
            java.lang.Double r10 = java.lang.Double.valueOf(r0)
            return r10
    }
}
