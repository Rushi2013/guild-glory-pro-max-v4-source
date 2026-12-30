package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class G implements java.util.Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6592a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ java.util.Comparator f6593b;

    public G(java.util.Comparator r2) {
            r1 = this;
            r0 = 0
            r1.f6592a = r0
            r1.<init>()
            r1.f6593b = r2
            return
    }

    public G(r0.G r2) {
            r1 = this;
            r0 = 1
            r1.f6592a = r0
            r1.<init>()
            r1.f6593b = r2
            return
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f6592a
            switch(r0) {
                case 0: goto L25;
                default: goto L5;
            }
        L5:
            java.util.Comparator r0 = r1.f6593b
            r0.G r0 = (r0.G) r0
            int r0 = r0.compare(r2, r3)
            if (r0 == 0) goto L10
            goto L24
        L10:
            x0.m r2 = (x0.m) r2
            int r2 = r2.f7837g
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            x0.m r3 = (x0.m) r3
            int r3 = r3.f7837g
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r0 = Y.h.k(r2, r3)
        L24:
            return r0
        L25:
            java.util.Comparator r0 = r1.f6593b
            int r0 = r0.compare(r2, r3)
            if (r0 == 0) goto L2e
            goto L3c
        L2e:
            x0.m r2 = (x0.m) r2
            q0.D r2 = r2.f7833c
            x0.m r3 = (x0.m) r3
            q0.D r3 = r3.f7833c
            A0.v r0 = q0.C0743D.f6090L
            int r0 = r0.compare(r2, r3)
        L3c:
            return r0
    }
}
