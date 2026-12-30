package t;
/* renamed from: t.D  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0896D extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f7192e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ t.C0898F f7193f;

    public /* synthetic */ C0896D(t.C0898F r1, int r2) {
            r0 = this;
            r0.f7192e = r2
            r0.f7193f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f7192e
            switch(r0) {
                case 0: goto L51;
                default: goto L5;
            }
        L5:
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            t.F r0 = r4.f7193f
            J1.c r1 = r0.f7197q
            java.lang.Object r1 = r1.invoke()
            s.h r1 = (s.C0880h) r1
            if (r5 < 0) goto L2f
            int r2 = r1.c()
            if (r5 >= r2) goto L2f
            M1.w r1 = r0.k0()
            t.E r2 = new t.E
            r3 = 0
            r2.<init>(r0, r5, r3)
            r5 = 3
            r0 = 0
            M1.AbstractC0157x.p(r1, r3, r0, r2, r5)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        L2f:
            java.lang.String r0 = "Can't scroll to index "
            java.lang.String r2 = ", it is out of bounds [0, "
            java.lang.StringBuilder r5 = A.AbstractC0016m.h(r0, r5, r2)
            int r0 = r1.c()
            r5.append(r0)
            r0 = 41
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
        L51:
            t.F r0 = r4.f7193f
            J1.c r0 = r0.f7197q
            java.lang.Object r0 = r0.invoke()
            s.h r0 = (s.C0880h) r0
            int r1 = r0.c()
            r2 = 0
        L60:
            if (r2 >= r1) goto L70
            java.lang.Object r3 = r0.d(r2)
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L6d
            goto L71
        L6d:
            int r2 = r2 + 1
            goto L60
        L70:
            r2 = -1
        L71:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            return r5
    }
}
