package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class o1 {

    /* renamed from: a  reason: collision with root package name */
    public static final java.util.LinkedHashMap f6863a = null;

    static {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r0.o1.f6863a = r0
            return
    }

    public static final P1.E a(android.content.Context r9) {
            java.util.LinkedHashMap r0 = r0.o1.f6863a
            monitor-enter(r0)
            java.lang.Object r1 = r0.get(r9)     // Catch: java.lang.Throwable -> L6b
            if (r1 != 0) goto L6d
            android.content.ContentResolver r3 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L6b
            java.lang.String r1 = "animator_duration_scale"
            android.net.Uri r4 = android.provider.Settings.Global.getUriFor(r1)     // Catch: java.lang.Throwable -> L6b
            r1 = 6
            r2 = 0
            r5 = -1
            O1.b r6 = O1.i.a(r5, r2, r1)     // Catch: java.lang.Throwable -> L6b
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L6b
            android.os.Handler r1 = F1.a.A(r1)     // Catch: java.lang.Throwable -> L6b
            r0.n1 r5 = new r0.n1     // Catch: java.lang.Throwable -> L6b
            r5.<init>(r6, r1)     // Catch: java.lang.Throwable -> L6b
            r0.m1 r1 = new r0.m1     // Catch: java.lang.Throwable -> L6b
            r8 = 0
            r2 = r1
            r7 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L6b
            A.Z r2 = new A.Z     // Catch: java.lang.Throwable -> L6b
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L6b
            R1.d r1 = new R1.d     // Catch: java.lang.Throwable -> L6b
            M1.l0 r3 = new M1.l0     // Catch: java.lang.Throwable -> L6b
            r4 = 0
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L6b
            T1.d r4 = M1.D.f1955a     // Catch: java.lang.Throwable -> L6b
            N1.d r4 = R1.n.f2811a     // Catch: java.lang.Throwable -> L6b
            v1.i r3 = Y.d.g0(r3, r4)     // Catch: java.lang.Throwable -> L6b
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L6b
            P1.D r3 = new P1.D     // Catch: java.lang.Throwable -> L6b
            r4 = 0
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r3.<init>(r4, r6)     // Catch: java.lang.Throwable -> L6b
            android.content.ContentResolver r4 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L6b
            java.lang.String r5 = "animator_duration_scale"
            r6 = 1065353216(0x3f800000, float:1.0)
            float r4 = android.provider.Settings.Global.getFloat(r4, r5, r6)     // Catch: java.lang.Throwable -> L6b
            java.lang.Float r4 = java.lang.Float.valueOf(r4)     // Catch: java.lang.Throwable -> L6b
            P1.s r1 = P1.w.f(r2, r1, r3, r4)     // Catch: java.lang.Throwable -> L6b
            r0.put(r9, r1)     // Catch: java.lang.Throwable -> L6b
            goto L6d
        L6b:
            r9 = move-exception
            goto L71
        L6d:
            P1.E r1 = (P1.E) r1     // Catch: java.lang.Throwable -> L6b
            monitor-exit(r0)
            return r1
        L71:
            monitor-exit(r0)
            throw r9
    }

    public static final G.r b(android.view.View r1) {
            r0 = 2131034150(0x7f050026, float:1.767881E38)
            java.lang.Object r1 = r1.getTag(r0)
            boolean r0 = r1 instanceof G.r
            if (r0 == 0) goto Le
            G.r r1 = (G.r) r1
            goto Lf
        Le:
            r1 = 0
        Lf:
            return r1
    }
}
