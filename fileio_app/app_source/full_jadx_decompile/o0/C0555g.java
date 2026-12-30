package o0;
/* renamed from: o0.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0555g extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public static final o0.C0555g f5269e = null;

    static {
            o0.g r0 = new o0.g
            r1 = 2
            r0.<init>(r1)
            o0.C0555g.f5269e = r0
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            G.p r2 = (G.C0113p) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r3 = r3 & 3
            r0 = 2
            if (r3 != r0) goto L17
            boolean r3 = r2.B()
            if (r3 != 0) goto L14
            goto L17
        L14:
            r2.P()
        L17:
            r1.m r2 = r1.C0871m.f7018a
            return r2
    }
}
