package P1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class n extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public /* synthetic */ int f2544h;

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            P1.n r0 = new P1.n
            r1 = 2
            r0.<init>(r1, r4)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r0.f2544h = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r1) {
            r0 = this;
            Y.d.o0(r1)
            int r1 = r0.f2544h
            if (r1 <= 0) goto L9
            r1 = 1
            goto La
        L9:
            r1 = 0
        La:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            v1.d r2 = (v1.d) r2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            v1.d r1 = r0.b(r1, r2)
            P1.n r1 = (P1.n) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
