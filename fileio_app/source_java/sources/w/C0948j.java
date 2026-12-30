package w;
/* renamed from: w.j  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0948j extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f7579e;

    public C0948j(int r1) {
            r0 = this;
            r0.f7579e = r1
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            G.p r3 = (G.C0113p) r3
            java.lang.Number r4 = (java.lang.Number) r4
            r4.intValue()
            r4 = -1451087197(0xffffffffa9822aa3, float:-5.780556E-14)
            r3.U(r4)
            int r4 = r2.f7579e
            if (r4 == 0) goto L48
            G.z r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3578a
            r3.k(r0)
            G.T0 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3579b
            java.lang.Object r0 = r3.k(r0)
            android.content.Context r0 = (android.content.Context) r0
            android.content.res.Resources r0 = r0.getResources()
            r1 = 1
            if (r4 == r1) goto L3c
            r1 = 2
            if (r4 == r1) goto L38
            r1 = 3
            if (r4 == r1) goto L34
            r1 = 4
            if (r4 != r1) goto L32
            r4 = 17039373(0x104000d, float:2.4244607E-38)
            goto L3f
        L32:
            r3 = 0
            throw r3
        L34:
            r4 = 17039371(0x104000b, float:2.4244602E-38)
            goto L3f
        L38:
            r4 = 17039361(0x1040001, float:2.4244574E-38)
            goto L3f
        L3c:
            r4 = 17039363(0x1040003, float:2.424458E-38)
        L3f:
            java.lang.String r4 = r0.getString(r4)
            r0 = 0
            r3.p(r0)
            return r4
        L48:
            r3 = 0
            throw r3
    }
}
