package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C implements java.util.Comparator {

    /* renamed from: b  reason: collision with root package name */
    public static final r0.C f6557b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final r0.C f6558c = null;

    /* renamed from: d  reason: collision with root package name */
    public static final r0.C f6559d = null;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6560a;

    static {
            r0.C r0 = new r0.C
            r1 = 0
            r0.<init>(r1)
            r0.C.f6557b = r0
            r0.C r0 = new r0.C
            r1 = 1
            r0.<init>(r1)
            r0.C.f6558c = r0
            r0.C r0 = new r0.C
            r1 = 2
            r0.<init>(r1)
            r0.C.f6559d = r0
            return
    }

    public /* synthetic */ C(int r1) {
            r0 = this;
            r0.f6560a = r1
            r0.<init>()
            return
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f6560a
            switch(r0) {
                case 0: goto L63;
                case 1: goto L2d;
                default: goto L5;
            }
        L5:
            r1.g r3 = (r1.C0865g) r3
            r1.g r4 = (r1.C0865g) r4
            java.lang.Object r0 = r3.f7011d
            Y.e r0 = (Y.e) r0
            float r0 = r0.f3098b
            java.lang.Object r1 = r4.f7011d
            Y.e r1 = (Y.e) r1
            float r1 = r1.f3098b
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L1c
            goto L2c
        L1c:
            java.lang.Object r3 = r3.f7011d
            Y.e r3 = (Y.e) r3
            float r3 = r3.f3100d
            java.lang.Object r4 = r4.f7011d
            Y.e r4 = (Y.e) r4
            float r4 = r4.f3100d
            int r0 = java.lang.Float.compare(r3, r4)
        L2c:
            return r0
        L2d:
            x0.m r3 = (x0.m) r3
            x0.m r4 = (x0.m) r4
            Y.e r3 = r3.f()
            Y.e r4 = r4.f()
            float r0 = r4.f3099c
            float r1 = r3.f3099c
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L44
            goto L62
        L44:
            float r0 = r3.f3098b
            float r1 = r4.f3098b
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L4f
            goto L62
        L4f:
            float r0 = r3.f3100d
            float r1 = r4.f3100d
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L5a
            goto L62
        L5a:
            float r4 = r4.f3097a
            float r3 = r3.f3097a
            int r0 = java.lang.Float.compare(r4, r3)
        L62:
            return r0
        L63:
            x0.m r3 = (x0.m) r3
            x0.m r4 = (x0.m) r4
            Y.e r3 = r3.f()
            Y.e r4 = r4.f()
            float r0 = r3.f3097a
            float r1 = r4.f3097a
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L7a
            goto L98
        L7a:
            float r0 = r3.f3098b
            float r1 = r4.f3098b
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L85
            goto L98
        L85:
            float r0 = r3.f3100d
            float r1 = r4.f3100d
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L90
            goto L98
        L90:
            float r3 = r3.f3099c
            float r4 = r4.f3099c
            int r0 = java.lang.Float.compare(r3, r4)
        L98:
            return r0
    }
}
