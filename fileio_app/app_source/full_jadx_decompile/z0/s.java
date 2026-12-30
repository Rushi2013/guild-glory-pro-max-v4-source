package z0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class s {

    /* renamed from: a  reason: collision with root package name */
    public static final long f8182a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f8183b = 0;

    static {
            L0.n[] r0 = L0.m.f1921b
            long r0 = L0.m.f1922c
            z0.s.f8182a = r0
            return
    }

    public static final z0.r a(z0.r r14, int r15, int r16, long r17, K0.m r19, z0.t r20, K0.e r21, int r22, int r23, K0.n r24) {
            r0 = r14
            r1 = r15
            r2 = r16
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            boolean r10 = K0.g.a(r15, r9)
            if (r10 != 0) goto L24
            int r10 = r0.f8173a
            boolean r10 = K0.g.a(r15, r10)
            if (r10 == 0) goto L21
            goto L24
        L21:
            r12 = r17
            goto L84
        L24:
            boolean r10 = F1.a.Q(r17)
            if (r10 != 0) goto L35
            long r10 = r0.f8175c
            r12 = r17
            boolean r10 = L0.m.a(r12, r10)
            if (r10 == 0) goto L84
            goto L37
        L35:
            r12 = r17
        L37:
            if (r3 == 0) goto L41
            K0.m r10 = r0.f8176d
            boolean r10 = r3.equals(r10)
            if (r10 == 0) goto L84
        L41:
            boolean r10 = K0.i.a(r2, r9)
            if (r10 != 0) goto L4f
            int r10 = r0.f8174b
            boolean r10 = K0.i.a(r2, r10)
            if (r10 == 0) goto L84
        L4f:
            if (r4 == 0) goto L59
            z0.t r10 = r0.f8177e
            boolean r10 = r4.equals(r10)
            if (r10 == 0) goto L84
        L59:
            if (r5 == 0) goto L63
            K0.e r10 = r0.f8178f
            boolean r10 = r5.equals(r10)
            if (r10 == 0) goto L84
        L63:
            if (r6 != 0) goto L66
            goto L6a
        L66:
            int r10 = r0.f8179g
            if (r6 != r10) goto L84
        L6a:
            boolean r10 = F1.a.F(r7, r9)
            if (r10 != 0) goto L78
            int r10 = r0.f8180h
            boolean r10 = F1.a.F(r7, r10)
            if (r10 == 0) goto L84
        L78:
            if (r8 == 0) goto L83
            K0.n r10 = r0.f8181i
            boolean r10 = r8.equals(r10)
            if (r10 != 0) goto L83
            goto L84
        L83:
            return r0
        L84:
            boolean r10 = F1.a.Q(r17)
            if (r10 == 0) goto L8d
            long r10 = r0.f8175c
            goto L8e
        L8d:
            r10 = r12
        L8e:
            if (r3 != 0) goto L92
            K0.m r3 = r0.f8176d
        L92:
            boolean r12 = K0.g.a(r15, r9)
            if (r12 != 0) goto L99
            goto L9b
        L99:
            int r1 = r0.f8173a
        L9b:
            boolean r12 = K0.i.a(r2, r9)
            if (r12 != 0) goto La2
            goto La4
        La2:
            int r2 = r0.f8174b
        La4:
            z0.t r12 = r0.f8177e
            if (r12 != 0) goto La9
            goto Lac
        La9:
            if (r4 != 0) goto Lac
            r4 = r12
        Lac:
            if (r5 != 0) goto Lb0
            K0.e r5 = r0.f8178f
        Lb0:
            if (r6 != 0) goto Lb4
            int r6 = r0.f8179g
        Lb4:
            boolean r9 = F1.a.F(r7, r9)
            if (r9 != 0) goto Lbb
            goto Lbd
        Lbb:
            int r7 = r0.f8180h
        Lbd:
            if (r8 != 0) goto Lc2
            K0.n r0 = r0.f8181i
            r8 = r0
        Lc2:
            z0.r r0 = new z0.r
            r14 = r0
            r15 = r1
            r16 = r2
            r17 = r10
            r19 = r3
            r20 = r4
            r21 = r5
            r22 = r6
            r23 = r7
            r24 = r8
            r14.<init>(r15, r16, r17, r19, r20, r21, r22, r23, r24)
            return r0
    }
}
