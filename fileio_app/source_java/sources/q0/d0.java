package q0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d0 implements java.util.Comparator {

    /* renamed from: b  reason: collision with root package name */
    public static final q0.d0 f6284b = null;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6285a;

    static {
            q0.d0 r0 = new q0.d0
            r1 = 0
            r0.<init>(r1)
            q0.d0.f6284b = r0
            return
    }

    public /* synthetic */ d0(int r1) {
            r0 = this;
            r0.f6285a = r1
            r0.<init>()
            return
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f6285a
            switch(r0) {
                case 0: goto L21;
                default: goto L5;
            }
        L5:
            q0.D r3 = (q0.C0743D) r3
            q0.D r4 = (q0.C0743D) r4
            int r0 = r3.f6108m
            int r1 = r4.f6108m
            int r0 = D1.i.f(r0, r1)
            if (r0 == 0) goto L14
            goto L20
        L14:
            int r3 = r3.hashCode()
            int r4 = r4.hashCode()
            int r0 = D1.i.f(r3, r4)
        L20:
            return r0
        L21:
            q0.D r3 = (q0.C0743D) r3
            q0.D r4 = (q0.C0743D) r4
            int r0 = r4.f6108m
            int r1 = r3.f6108m
            int r0 = D1.i.f(r0, r1)
            if (r0 == 0) goto L30
            goto L3c
        L30:
            int r3 = r3.hashCode()
            int r4 = r4.hashCode()
            int r0 = D1.i.f(r3, r4)
        L3c:
            return r0
    }
}
