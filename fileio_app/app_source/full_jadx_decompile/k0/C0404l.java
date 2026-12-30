package k0;
/* renamed from: k0.l  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0404l extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f4450e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ D1.t f4451f;

    public /* synthetic */ C0404l(D1.t r1, int r2) {
            r0 = this;
            r0.f4450e = r2
            r0.f4451f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f4450e
            switch(r0) {
                case 0: goto L4d;
                case 1: goto L3a;
                case 2: goto L29;
                default: goto L5;
            }
        L5:
            q0.p0 r4 = (q0.p0) r4
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode"
            D1.i.c(r4, r0)
            t.N r4 = (t.N) r4
            t.A r4 = r4.f7224q
            D1.t r0 = r3.f4451f
            java.lang.Object r1 = r0.f943d
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L1c
            r1.add(r4)
            goto L24
        L1c:
            t.A[] r4 = new t.C0893A[]{r4}
            java.util.ArrayList r1 = s1.m.I(r4)
        L24:
            r0.f943d = r1
            q0.o0 r4 = q0.o0.f6332e
            return r4
        L29:
            k0.m r4 = (k0.C0405m) r4
            boolean r0 = r4.f4452q
            if (r0 == 0) goto L37
            boolean r0 = r4.f4453r
            if (r0 == 0) goto L37
            D1.t r0 = r3.f4451f
            r0.f943d = r4
        L37:
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L3a:
            k0.m r4 = (k0.C0405m) r4
            q0.o0 r0 = q0.o0.f6331d
            boolean r1 = r4.f4453r
            if (r1 == 0) goto L4c
            D1.t r1 = r3.f4451f
            r1.f943d = r4
            boolean r4 = r4.f4452q
            if (r4 == 0) goto L4c
            q0.o0 r0 = q0.o0.f6332e
        L4c:
            return r0
        L4d:
            k0.m r4 = (k0.C0405m) r4
            D1.t r0 = r3.f4451f
            java.lang.Object r1 = r0.f943d
            if (r1 != 0) goto L5c
            boolean r2 = r4.f4453r
            if (r2 == 0) goto L5c
            r0.f943d = r4
            goto L68
        L5c:
            if (r1 == 0) goto L68
            boolean r1 = r4.f4452q
            if (r1 == 0) goto L68
            boolean r1 = r4.f4453r
            if (r1 == 0) goto L68
            r0.f943d = r4
        L68:
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
    }
}
