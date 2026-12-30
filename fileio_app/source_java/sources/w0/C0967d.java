package w0;
/* renamed from: w0.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0967d extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: f  reason: collision with root package name */
    public static final w0.C0967d f7737f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final w0.C0967d f7738g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final w0.C0967d f7739h = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f7740e;

    static {
            w0.d r0 = new w0.d
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            w0.C0967d.f7737f = r0
            w0.d r0 = new w0.d
            r1 = 1
            r2 = 1
            r0.<init>(r1, r2)
            w0.C0967d.f7738g = r0
            w0.d r0 = new w0.d
            r1 = 1
            r2 = 2
            r0.<init>(r1, r2)
            w0.C0967d.f7739h = r0
            return
    }

    public /* synthetic */ C0967d(int r1, int r2) {
            r0 = this;
            r0.f7740e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f7740e
            switch(r0) {
                case 0: goto L1b;
                case 1: goto L12;
                default: goto L5;
            }
        L5:
            w0.l r2 = (w0.l) r2
            L0.i r2 = r2.f7761c
            int r2 = r2.a()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L12:
            w0.l r2 = (w0.l) r2
            int r2 = r2.f7760b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L1b:
            java.lang.Number r2 = (java.lang.Number) r2
            r2.longValue()
            r1.m r2 = r1.C0871m.f7018a
            return r2
    }
}
