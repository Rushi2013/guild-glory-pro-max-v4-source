package s;
/* renamed from: s.k  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0883k extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: f  reason: collision with root package name */
    public static final s.C0883k f7077f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final s.C0883k f7078g = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f7079e;

    static {
            s.k r0 = new s.k
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            s.C0883k.f7077f = r0
            s.k r0 = new s.k
            r1 = 1
            r2 = 1
            r0.<init>(r1, r2)
            s.C0883k.f7078g = r0
            return
    }

    public /* synthetic */ C0883k(int r1, int r2) {
            r0 = this;
            r0.f7079e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f7079e
            switch(r0) {
                case 0: goto L23;
                default: goto L5;
            }
        L5:
            java.util.List r4 = (java.util.List) r4
            s.u r0 = new s.u
            r1 = 0
            java.lang.Object r1 = r4.get(r1)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r2 = 1
            java.lang.Object r4 = r4.get(r2)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r0.<init>(r1, r4)
            return r0
        L23:
            o0.L r4 = (o0.AbstractC0536L) r4
            r1.m r4 = r1.C0871m.f7018a
            return r4
    }
}
