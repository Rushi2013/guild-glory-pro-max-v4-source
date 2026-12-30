package r0;
/* renamed from: r0.n  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0834n extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: f  reason: collision with root package name */
    public static final r0.C0834n f6854f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final r0.C0834n f6855g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final r0.C0834n f6856h = null;

    /* renamed from: i  reason: collision with root package name */
    public static final r0.C0834n f6857i = null;

    /* renamed from: j  reason: collision with root package name */
    public static final r0.C0834n f6858j = null;

    /* renamed from: k  reason: collision with root package name */
    public static final r0.C0834n f6859k = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f6860e;

    static {
            r0.n r0 = new r0.n
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            r0.C0834n.f6854f = r0
            r0.n r0 = new r0.n
            r1 = 1
            r2 = 1
            r0.<init>(r1, r2)
            r0.C0834n.f6855g = r0
            r0.n r0 = new r0.n
            r1 = 1
            r2 = 2
            r0.<init>(r1, r2)
            r0.C0834n.f6856h = r0
            r0.n r0 = new r0.n
            r1 = 1
            r2 = 3
            r0.<init>(r1, r2)
            r0.C0834n.f6857i = r0
            r0.n r0 = new r0.n
            r1 = 1
            r2 = 4
            r0.<init>(r1, r2)
            r0.C0834n.f6858j = r0
            r0.n r0 = new r0.n
            r1 = 1
            r2 = 5
            r0.<init>(r1, r2)
            r0.C0834n.f6859k = r0
            return
    }

    public /* synthetic */ C0834n(int r1, int r2) {
            r0 = this;
            r0.f6860e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f6860e
            switch(r0) {
                case 0: goto L41;
                case 1: goto L3c;
                case 2: goto L37;
                case 3: goto L19;
                case 4: goto L10;
                default: goto L5;
            }
        L5:
            if (r3 != 0) goto La
            r1.m r3 = r1.C0871m.f7018a
            return r3
        La:
            java.lang.ClassCastException r3 = new java.lang.ClassCastException
            r3.<init>()
            throw r3
        L10:
            boolean r3 = r0.Q.c(r3)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
        L19:
            q0.D r3 = (q0.C0743D) r3
            x0.i r3 = r3.o()
            if (r3 == 0) goto L31
            boolean r0 = r3.f7826e
            r1 = 1
            if (r0 != r1) goto L31
            x0.s r0 = x0.p.f7882x
            java.util.LinkedHashMap r3 = r3.f7825d
            boolean r3 = r3.containsKey(r0)
            if (r3 == 0) goto L31
            goto L32
        L31:
            r1 = 0
        L32:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
            return r3
        L37:
            m0.b r3 = (m0.AbstractC0477b) r3
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            return r3
        L3c:
            X.t r3 = (X.t) r3
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            return r3
        L41:
            android.content.res.Configuration r3 = (android.content.res.Configuration) r3
            r1.m r3 = r1.C0871m.f7018a
            return r3
    }
}
