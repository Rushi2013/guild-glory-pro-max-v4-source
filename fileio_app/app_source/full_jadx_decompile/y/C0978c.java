package y;
/* renamed from: y.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0978c extends D1.g implements kotlin.jvm.functions.Function1 {

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ y.u f7920l;

    public C0978c(y.u r7) {
            r6 = this;
            r6.f7920l = r7
            java.lang.Class<D1.h> r2 = D1.h.class
            java.lang.String r3 = "localToScreen"
            r1 = 1
            java.lang.String r4 = "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V"
            r5 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            Z.D r3 = (Z.D) r3
            float[] r3 = r3.f3198a
            y.u r0 = r2.f7920l
            G.j0 r0 = r0.f7957t
            java.lang.Object r0 = r0.getValue()
            o0.p r0 = (o0.InterfaceC0564p) r0
            if (r0 == 0) goto L1e
            boolean r1 = r0.r()
            if (r1 == 0) goto L17
            goto L18
        L17:
            r0 = 0
        L18:
            if (r0 != 0) goto L1b
            goto L1e
        L1b:
            r0.w(r3)
        L1e:
            r1.m r3 = r1.C0871m.f7018a
            return r3
    }
}
