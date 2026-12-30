package t;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class p implements java.util.Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7259a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ A.C0015l f7260b;

    public /* synthetic */ p(A.C0015l r1, int r2) {
            r0 = this;
            r0.f7259a = r2
            r0.f7260b = r1
            r0.<init>()
            return
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f7259a
            switch(r0) {
                case 0: goto L24;
                default: goto L5;
            }
        L5:
            s.m r3 = (s.C0885m) r3
            java.lang.Object r3 = r3.f7104h
            A.l r0 = r1.f7260b
            int r3 = r0.b(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            s.m r2 = (s.C0885m) r2
            java.lang.Object r2 = r2.f7104h
            int r2 = r0.b(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r2 = Y.h.k(r3, r2)
            return r2
        L24:
            s.m r2 = (s.C0885m) r2
            java.lang.Object r2 = r2.f7104h
            A.l r0 = r1.f7260b
            int r2 = r0.b(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            s.m r3 = (s.C0885m) r3
            java.lang.Object r3 = r3.f7104h
            int r3 = r0.b(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r2 = Y.h.k(r2, r3)
            return r2
    }
}
