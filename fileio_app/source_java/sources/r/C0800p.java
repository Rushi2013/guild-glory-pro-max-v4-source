package r;
/* renamed from: r.p  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0800p extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ o0.AbstractC0537M[] f6524e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.util.List f6525f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ o0.InterfaceC0531G f6526g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ D1.r f6527h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ D1.r f6528i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ r.C0801q f6529j;

    public C0800p(o0.AbstractC0537M[] r1, java.util.List r2, o0.InterfaceC0531G r3, D1.r r4, D1.r r5, r.C0801q r6) {
            r0 = this;
            r0.f6524e = r1
            r0.f6525f = r2
            r0.f6526g = r3
            r0.f6527h = r4
            r0.f6528i = r5
            r0.f6529j = r6
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            o0.L r12 = (o0.AbstractC0536L) r12
            o0.M[] r7 = r11.f6524e
            int r8 = r7.length
            r0 = 0
            r9 = r0
        L7:
            if (r9 >= r8) goto L35
            r1 = r7[r9]
            int r10 = r0 + 1
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable"
            D1.i.c(r1, r2)
            java.util.List r2 = r11.f6525f
            java.lang.Object r0 = r2.get(r0)
            r2 = r0
            o0.D r2 = (o0.InterfaceC0528D) r2
            o0.G r0 = r11.f6526g
            L0.k r3 = r0.getLayoutDirection()
            D1.r r0 = r11.f6527h
            int r4 = r0.f941d
            D1.r r0 = r11.f6528i
            int r5 = r0.f941d
            r.q r0 = r11.f6529j
            S.i r6 = r0.f6530a
            r0 = r12
            r.AbstractC0798n.b(r0, r1, r2, r3, r4, r5, r6)
            int r9 = r9 + 1
            r0 = r10
            goto L7
        L35:
            r1.m r12 = r1.C0871m.f7018a
            return r12
    }
}
