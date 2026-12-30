package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e0 extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ m.h0 f4810e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ float f4811f;

    public e0(m.h0 r1, float r2) {
            r0 = this;
            r0.f4810e = r1
            r0.f4811f = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            java.lang.Number r8 = (java.lang.Number) r8
            long r0 = r8.longValue()
            m.h0 r8 = r7.f4810e
            boolean r2 = r8.g()
            if (r2 != 0) goto L66
            G.h0 r2 = r8.f4832g
            G.K0 r3 = r2.f1463e
            Q.z r3 = Q.p.t(r3, r2)
            G.K0 r3 = (G.K0) r3
            long r3 = r3.f1378c
            r5 = -9223372036854775808
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L2c
            r2.g(r0)
            m.L r3 = r8.f4826a
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            G.j0 r3 = r3.f4678a
            r3.setValue(r4)
        L2c:
            G.K0 r3 = r2.f1463e
            Q.z r2 = Q.p.t(r3, r2)
            G.K0 r2 = (G.K0) r2
            long r2 = r2.f1378c
            long r0 = r0 - r2
            r2 = 0
            float r3 = r7.f4811f
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 != 0) goto L3f
            goto L4c
        L3f:
            double r0 = (double) r0
            double r3 = (double) r3
            double r0 = r0 / r3
            boolean r3 = java.lang.Double.isNaN(r0)
            if (r3 != 0) goto L5e
            long r0 = java.lang.Math.round(r0)
        L4c:
            m.h0 r3 = r8.f4827b
            if (r3 != 0) goto L55
            G.h0 r3 = r8.f4831f
            r3.g(r0)
        L55:
            if (r2 != 0) goto L59
            r2 = 1
            goto L5a
        L59:
            r2 = 0
        L5a:
            r8.h(r0, r2)
            goto L66
        L5e:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Cannot round NaN value."
            r8.<init>(r0)
            throw r8
        L66:
            r1.m r8 = r1.C0871m.f7018a
            return r8
    }
}
