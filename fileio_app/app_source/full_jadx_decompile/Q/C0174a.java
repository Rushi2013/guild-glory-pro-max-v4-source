package Q;
/* renamed from: Q.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0174a extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f2602e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2603f;

    public /* synthetic */ C0174a(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f2602e = r1
            r0.f2603f = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f2602e
            switch(r0) {
                case 0: goto L10;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f2603f
            boolean r5 = D1.i.a(r5, r0)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        L10:
            java.lang.Object r0 = r4.f2603f
            int r1 = r0.size()
            r2 = 0
        L17:
            if (r2 >= r1) goto L25
            java.lang.Object r3 = r0.get(r2)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r3.invoke(r5)
            int r2 = r2 + 1
            goto L17
        L25:
            r1.m r5 = r1.C0871m.f7018a
            return r5
    }
}
