package a0;
/* renamed from: a0.m  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0233m implements a0.InterfaceC0229i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3371a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a0.C0237q f3372b;

    public /* synthetic */ C0233m(a0.C0237q r1, int r2) {
            r0 = this;
            r0.f3371a = r2
            r0.f3372b = r1
            r0.<init>()
            return
    }

    @Override // a0.InterfaceC0229i
    public final double b(double r10) {
            r9 = this;
            int r0 = r9.f3371a
            switch(r0) {
                case 0: goto L19;
                default: goto L5;
            }
        L5:
            a0.q r0 = r9.f3372b
            a0.i r1 = r0.f3390n
            float r2 = r0.f3381e
            double r5 = (double) r2
            float r0 = r0.f3382f
            double r7 = (double) r0
            r3 = r10
            double r10 = a.AbstractC0220a.s(r3, r5, r7)
            double r10 = r1.b(r10)
            return r10
        L19:
            a0.q r0 = r9.f3372b
            a0.i r1 = r0.f3387k
            double r2 = r1.b(r10)
            float r10 = r0.f3381e
            double r4 = (double) r10
            float r10 = r0.f3382f
            double r6 = (double) r10
            double r10 = a.AbstractC0220a.s(r2, r4, r6)
            return r10
    }
}
