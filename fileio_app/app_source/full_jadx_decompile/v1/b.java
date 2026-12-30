package v1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public static final v1.b f7348f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final v1.b f7349g = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f7350e;

    static {
            v1.b r0 = new v1.b
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2)
            v1.b.f7348f = r0
            v1.b r0 = new v1.b
            r1 = 2
            r2 = 1
            r0.<init>(r1, r2)
            v1.b.f7349g = r0
            return
    }

    public /* synthetic */ b(int r1, int r2) {
            r0 = this;
            r0.f7350e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f7350e
            switch(r0) {
                case 0: goto L4a;
                default: goto L5;
            }
        L5:
            v1.i r4 = (v1.i) r4
            v1.g r5 = (v1.g) r5
            java.lang.String r0 = "acc"
            D1.i.e(r4, r0)
            java.lang.String r0 = "element"
            D1.i.e(r5, r0)
            v1.h r0 = r5.getKey()
            v1.i r4 = r4.d(r0)
            v1.j r0 = v1.j.f7354d
            if (r4 != r0) goto L20
            goto L49
        L20:
            v1.e r1 = v1.e.f7353d
            v1.g r2 = r4.j(r1)
            v1.f r2 = (v1.f) r2
            if (r2 != 0) goto L31
            v1.c r0 = new v1.c
            r0.<init>(r5, r4)
        L2f:
            r5 = r0
            goto L49
        L31:
            v1.i r4 = r4.d(r1)
            if (r4 != r0) goto L3e
            v1.c r4 = new v1.c
            r4.<init>(r2, r5)
            r5 = r4
            goto L49
        L3e:
            v1.c r0 = new v1.c
            v1.c r1 = new v1.c
            r1.<init>(r5, r4)
            r0.<init>(r2, r1)
            goto L2f
        L49:
            return r5
        L4a:
            java.lang.String r4 = (java.lang.String) r4
            v1.g r5 = (v1.g) r5
            java.lang.String r0 = "acc"
            D1.i.e(r4, r0)
            java.lang.String r0 = "element"
            D1.i.e(r5, r0)
            int r0 = r4.length()
            if (r0 != 0) goto L63
            java.lang.String r4 = r5.toString()
            goto L77
        L63:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            java.lang.String r4 = ", "
            r0.append(r4)
            r0.append(r5)
            java.lang.String r4 = r0.toString()
        L77:
            return r4
    }
}
