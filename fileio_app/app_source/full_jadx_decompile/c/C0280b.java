package c;
/* renamed from: c.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0280b extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: f  reason: collision with root package name */
    public static final c.C0280b f3765f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final c.C0280b f3766g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final c.C0280b f3767h = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f3768e;

    static {
            c.b r0 = new c.b
            r1 = 0
            r2 = 0
            r0.<init>(r1, r2)
            c.C0280b.f3765f = r0
            c.b r0 = new c.b
            r1 = 0
            r2 = 1
            r0.<init>(r1, r2)
            c.C0280b.f3766g = r0
            c.b r0 = new c.b
            r1 = 0
            r2 = 2
            r0.<init>(r1, r2)
            c.C0280b.f3767h = r0
            return
    }

    public /* synthetic */ C0280b(int r1, int r2) {
            r0 = this;
            r0.f3768e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f3768e
            switch(r0) {
                case 0: goto L9;
                case 1: goto L7;
                default: goto L5;
            }
        L5:
            r0 = 0
            return r0
        L7:
            r0 = 0
            return r0
        L9:
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r0 = r0.toString()
            return r0
    }
}
