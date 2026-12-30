package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class E extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public /* synthetic */ float f4659h;

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            m.E r0 = new m.E
            r1 = 2
            r0.<init>(r1, r4)
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r0.f4659h = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r2) {
            r1 = this;
            Y.d.o0(r2)
            float r2 = r1.f4659h
            r0 = 0
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 <= 0) goto Lc
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            v1.d r2 = (v1.d) r2
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            v1.d r1 = r0.b(r1, r2)
            m.E r1 = (m.E) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
