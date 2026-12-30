package c;
/* renamed from: c.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0281c extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f3769e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f3770f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3771g;

    public C0281c(c.C0283e r2, boolean r3) {
            r1 = this;
            r0 = 0
            r1.f3769e = r0
            r1.f3771g = r2
            r1.f3770f = r3
            r2 = 0
            r1.<init>(r2)
            return
    }

    public C0281c(kotlin.jvm.functions.Function0 r2, boolean r3) {
            r1 = this;
            r0 = 1
            r1.f3769e = r0
            r1.f3770f = r3
            D1.j r2 = (D1.j) r2
            r1.f3771g = r2
            r2 = 0
            r1.<init>(r2)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f3769e
            switch(r0) {
                case 0: goto L13;
                default: goto L5;
            }
        L5:
            boolean r0 = r2.f3770f
            if (r0 == 0) goto L10
            java.lang.Object r0 = r2.f3771g
            D1.j r0 = (D1.j) r0
            r0.invoke()
        L10:
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L13:
            java.lang.Object r0 = r2.f3771g
            c.e r0 = (c.C0283e) r0
            boolean r1 = r2.f3770f
            r0.f3742a = r1
            D1.g r0 = r0.f3744c
            if (r0 == 0) goto L22
            r0.invoke()
        L22:
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
