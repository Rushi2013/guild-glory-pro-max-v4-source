package O0;
/* renamed from: O0.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0161b extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f2304e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ O0.y f2305f;

    public /* synthetic */ C0161b(O0.y r1, int r2) {
            r0 = this;
            r0.f2304e = r2
            r0.f2305f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f2304e
            switch(r0) {
                case 0: goto L17;
                default: goto L5;
            }
        L5:
            b.x r3 = (b.x) r3
            O0.y r3 = r2.f2305f
            O0.w r0 = r3.f2374h
            boolean r0 = r0.f2366a
            if (r0 == 0) goto L14
            kotlin.jvm.functions.Function0 r3 = r3.f2373g
            r3.invoke()
        L14:
            r1.m r3 = r1.C0871m.f7018a
            return r3
        L17:
            G.I r3 = (G.I) r3
            O0.y r3 = r2.f2305f
            r3.show()
            O0.a r0 = new O0.a
            r1 = 0
            r0.<init>(r1, r3)
            return r0
    }
}
