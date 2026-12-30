package r;
/* renamed from: r.i  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0793i extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public static final r.C0793i f6501e = null;

    static {
            r.i r0 = new r.i
            r1 = 2
            r0.<init>(r1)
            r.C0793i.f6501e = r0
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            L0.k r4 = (L0.k) r4
            float r3 = (float) r3
            r0 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r0
            L0.k r0 = L0.k.f1917d
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r4 != r0) goto L13
            goto L16
        L13:
            r4 = -1
            float r4 = (float) r4
            float r1 = r1 * r4
        L16:
            r4 = 1
            float r4 = (float) r4
            float r4 = r4 + r1
            float r4 = r4 * r3
            int r3 = java.lang.Math.round(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            return r3
    }
}
