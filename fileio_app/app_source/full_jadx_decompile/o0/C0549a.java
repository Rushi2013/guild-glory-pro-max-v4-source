package o0;
/* renamed from: o0.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0549a extends D1.g implements kotlin.jvm.functions.Function2 {

    /* renamed from: l  reason: collision with root package name */
    public static final o0.C0549a f5261l = null;

    static {
            o0.a r6 = new o0.a
            java.lang.String r4 = "min(II)I"
            r5 = 1
            r1 = 2
            java.lang.Class<F1.a> r2 = F1.a.class
            java.lang.String r3 = "min"
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            o0.C0549a.f5261l = r6
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int r1 = java.lang.Math.min(r1, r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
    }
}
