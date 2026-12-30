package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class G extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public static final D.G f564f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final D.G f565g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final D.G f566h = null;

    /* renamed from: i  reason: collision with root package name */
    public static final D.G f567i = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f568e;

    static {
            D.G r0 = new D.G
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2)
            D.G.f564f = r0
            D.G r0 = new D.G
            r1 = 2
            r2 = 1
            r0.<init>(r1, r2)
            D.G.f565g = r0
            D.G r0 = new D.G
            r1 = 2
            r2 = 2
            r0.<init>(r1, r2)
            D.G.f566h = r0
            D.G r0 = new D.G
            r1 = 2
            r2 = 3
            r0.<init>(r1, r2)
            D.G.f567i = r0
            return
    }

    public /* synthetic */ G(int r1, int r2) {
            r0 = this;
            r0.f568e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f568e
            switch(r0) {
                case 0: goto L53;
                case 1: goto L39;
                case 2: goto L1f;
                default: goto L5;
            }
        L5:
            G.p r2 = (G.C0113p) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r3 = r3 & 3
            r0 = 2
            if (r3 != r0) goto L1c
            boolean r3 = r2.B()
            if (r3 != 0) goto L19
            goto L1c
        L19:
            r2.P()
        L1c:
            r1.m r2 = r1.C0871m.f7018a
            return r2
        L1f:
            G.p r2 = (G.C0113p) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r3 = r3 & 3
            r0 = 2
            if (r3 != r0) goto L36
            boolean r3 = r2.B()
            if (r3 != 0) goto L33
            goto L36
        L33:
            r2.P()
        L36:
            r1.m r2 = r1.C0871m.f7018a
            return r2
        L39:
            G.p r2 = (G.C0113p) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r3 = r3 & 3
            r0 = 2
            if (r3 != r0) goto L50
            boolean r3 = r2.B()
            if (r3 != 0) goto L4d
            goto L50
        L4d:
            r2.P()
        L50:
            r1.m r2 = r1.C0871m.f7018a
            return r2
        L53:
            G.p r2 = (G.C0113p) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r3 = r3 & 3
            r0 = 2
            if (r3 != r0) goto L6a
            boolean r3 = r2.B()
            if (r3 != 0) goto L67
            goto L6a
        L67:
            r2.P()
        L6a:
            r1.m r2 = r1.C0871m.f7018a
            return r2
    }
}
