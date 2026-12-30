package R1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class w extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public static final R1.w f2820f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final R1.w f2821g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final R1.w f2822h = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f2823e;

    static {
            R1.w r0 = new R1.w
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2)
            R1.w.f2820f = r0
            R1.w r0 = new R1.w
            r1 = 2
            r2 = 1
            r0.<init>(r1, r2)
            R1.w.f2821g = r0
            R1.w r0 = new R1.w
            r1 = 2
            r2 = 2
            r0.<init>(r1, r2)
            R1.w.f2822h = r0
            return
    }

    public /* synthetic */ w(int r1, int r2) {
            r0 = this;
            r0.f2823e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f2823e
            switch(r0) {
                case 0: goto L1b;
                case 1: goto La;
                default: goto L5;
            }
        L5:
            R1.y r2 = (R1.y) r2
            v1.g r3 = (v1.g) r3
            return r2
        La:
            M1.m0 r2 = (M1.m0) r2
            v1.g r3 = (v1.g) r3
            if (r2 == 0) goto L11
            goto L1a
        L11:
            boolean r2 = r3 instanceof M1.m0
            if (r2 == 0) goto L19
            M1.m0 r3 = (M1.m0) r3
            r2 = r3
            goto L1a
        L19:
            r2 = 0
        L1a:
            return r2
        L1b:
            v1.g r3 = (v1.g) r3
            boolean r0 = r3 instanceof M1.m0
            if (r0 == 0) goto L3b
            boolean r0 = r2 instanceof java.lang.Integer
            if (r0 == 0) goto L28
            java.lang.Integer r2 = (java.lang.Integer) r2
            goto L29
        L28:
            r2 = 0
        L29:
            r0 = 1
            if (r2 == 0) goto L31
            int r2 = r2.intValue()
            goto L32
        L31:
            r2 = r0
        L32:
            if (r2 != 0) goto L36
            r2 = r3
            goto L3b
        L36:
            int r2 = r2 + r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L3b:
            return r2
    }
}
