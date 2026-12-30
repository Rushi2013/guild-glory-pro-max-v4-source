package w;
/* renamed from: w.w  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0960w extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f7704e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f7705f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ w.Q f7706g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ F0.y f7707h;

    public C0960w(boolean r1, boolean r2, w.Q r3, x0.i r4, F0.y r5) {
            r0 = this;
            r0.f7704e = r1
            r0.f7705f = r2
            r0.f7706g = r3
            r0.f7707h = r5
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r10) {
            r9 = this;
            r0 = 0
            r1 = 1
            z0.f r10 = (z0.C1011f) r10
            boolean r2 = r9.f7704e
            if (r2 != 0) goto Lad
            boolean r2 = r9.f7705f
            if (r2 != 0) goto Le
            goto Lad
        Le:
            w.Q r2 = r9.f7706g
            F0.E r3 = r2.f7408e
            w.r r4 = r2.f7423t
            r5 = 0
            if (r3 == 0) goto L3a
            F0.k r6 = new F0.k
            r6.<init>()
            F0.a r7 = new F0.a
            r7.<init>(r10, r1)
            r8 = 2
            F0.i[] r8 = new F0.i[r8]
            r8[r0] = r6
            r8[r1] = r7
            java.util.List r1 = s1.m.H(r8)
            y.s r2 = r2.f7407d
            F0.y r1 = r2.p(r1)
            r3.a(r5, r1)
            r4.invoke(r1)
            r1.m r5 = r1.C0871m.f7018a
        L3a:
            if (r5 != 0) goto Laa
            F0.y r1 = r9.f7707h
            z0.f r2 = r1.f1289a
            java.lang.String r2 = r2.f8132a
            int r3 = z0.C1002F.f8106c
            long r5 = r1.f1290b
            r1 = 32
            long r7 = r5 >> r1
            int r1 = (int) r7
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r7
            int r3 = (int) r5
            java.lang.String r5 = "<this>"
            D1.i.e(r2, r5)
            java.lang.String r5 = "replacement"
            D1.i.e(r10, r5)
            if (r3 < r1) goto L89
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r2, r0, r1)
            r5.append(r10)
            int r0 = r2.length()
            r5.append(r2, r3, r0)
            java.lang.String r0 = r5.toString()
            java.lang.String r10 = r10.f8132a
            int r10 = r10.length()
            int r10 = r10 + r1
            long r1 = Y.f.e(r10, r10)
            F0.y r10 = new F0.y
            r3 = 4
            r10.<init>(r0, r1, r3)
            r4.invoke(r10)
            goto Laa
        L89:
            java.lang.IndexOutOfBoundsException r10 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "End index ("
            r0.<init>(r2)
            r0.append(r3)
            java.lang.String r2 = ") is less than start index ("
            r0.append(r2)
            r0.append(r1)
            java.lang.String r1 = ")."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        Laa:
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            goto Laf
        Lad:
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
        Laf:
            return r10
    }
}
