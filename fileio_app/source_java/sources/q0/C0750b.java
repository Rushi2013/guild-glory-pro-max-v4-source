package q0;
/* renamed from: q0.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0750b extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f6277e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ q0.C0751c f6278f;

    public /* synthetic */ C0750b(q0.C0751c r1, int r2) {
            r0 = this;
            r0.f6277e = r2
            r0.f6278f = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f6277e
            switch(r0) {
                case 0: goto L16;
                default: goto L5;
            }
        L5:
            q0.c r0 = r3.f6278f
            S.o r1 = r0.f6279q
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer"
            D1.i.c(r1, r2)
            p0.c r1 = (p0.InterfaceC0685c) r1
            r1.j(r0)
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L16:
            q0.c r0 = r3.f6278f
            r0.y0()
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
