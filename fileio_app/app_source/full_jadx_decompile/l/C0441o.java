package l;
/* renamed from: l.o  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0441o extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f4590e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ m.h0 f4591f;

    public /* synthetic */ C0441o(m.h0 r1, int r2) {
            r0 = this;
            r0.f4590e = r2
            r0.f4591f = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f4590e
            switch(r0) {
                case 0: goto L10;
                default: goto L5;
            }
        L5:
            m.h0 r0 = r3.f4591f
            long r0 = r0.b()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            return r0
        L10:
            m.h0 r0 = r3.f4591f
            java.lang.Object r1 = r0.c()
            l.u r2 = l.u.f4604f
            if (r1 != r2) goto L24
            G.j0 r0 = r0.f4829d
            java.lang.Object r0 = r0.getValue()
            if (r0 != r2) goto L24
            r0 = 1
            goto L25
        L24:
            r0 = 0
        L25:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
