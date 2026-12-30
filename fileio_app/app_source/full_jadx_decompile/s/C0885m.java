package s;
/* renamed from: s.m  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0885m {

    /* renamed from: a  reason: collision with root package name */
    public final int f7097a;

    /* renamed from: b  reason: collision with root package name */
    public final java.util.List f7098b;

    /* renamed from: c  reason: collision with root package name */
    public final S.c f7099c;

    /* renamed from: d  reason: collision with root package name */
    public final L0.k f7100d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f7101e;

    /* renamed from: f  reason: collision with root package name */
    public final int f7102f;

    /* renamed from: g  reason: collision with root package name */
    public final long f7103g;

    /* renamed from: h  reason: collision with root package name */
    public final java.lang.Object f7104h;

    /* renamed from: i  reason: collision with root package name */
    public final java.lang.Object f7105i;

    /* renamed from: j  reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.a f7106j;

    /* renamed from: k  reason: collision with root package name */
    public int f7107k;

    /* renamed from: l  reason: collision with root package name */
    public final int f7108l;

    /* renamed from: m  reason: collision with root package name */
    public final int f7109m;

    /* renamed from: n  reason: collision with root package name */
    public final int f7110n;

    /* renamed from: o  reason: collision with root package name */
    public int f7111o;

    /* renamed from: p  reason: collision with root package name */
    public final int[] f7112p;

    public C0885m(int r10, java.util.List r11, S.c r12, S.h r13, L0.k r14, boolean r15, int r16, int r17, int r18, long r19, java.lang.Object r21, java.lang.Object r22, androidx.compose.foundation.lazy.layout.a r23, long r24) {
            r9 = this;
            r0 = r9
            r1 = r11
            r9.<init>()
            r2 = r10
            r0.f7097a = r2
            r0.f7098b = r1
            r2 = r12
            r0.f7099c = r2
            r2 = r14
            r0.f7100d = r2
            r2 = r15
            r0.f7101e = r2
            r2 = r18
            r0.f7102f = r2
            r2 = r19
            r0.f7103g = r2
            r2 = r21
            r0.f7104h = r2
            r2 = r22
            r0.f7105i = r2
            r2 = r23
            r0.f7106j = r2
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.f7111o = r2
            int r2 = r11.size()
            r3 = 0
            r4 = r3
            r5 = r4
            r6 = r5
        L33:
            if (r4 >= r2) goto L47
            java.lang.Object r7 = r11.get(r4)
            o0.M r7 = (o0.AbstractC0537M) r7
            int r8 = r7.f5240e
            int r5 = r5 + r8
            int r7 = r7.f5239d
            int r6 = java.lang.Math.max(r6, r7)
            int r4 = r4 + 1
            goto L33
        L47:
            r0.f7108l = r5
            int r1 = r0.f7102f
            int r5 = r5 + r1
            if (r5 >= 0) goto L4f
            goto L50
        L4f:
            r3 = r5
        L50:
            r0.f7109m = r3
            r0.f7110n = r6
            java.util.List r1 = r0.f7098b
            int r1 = r1.size()
            int r1 = r1 * 2
            int[] r1 = new int[r1]
            r0.f7112p = r1
            return
    }

    public final long a(int r3) {
            r2 = this;
            int r3 = r3 * 2
            int[] r0 = r2.f7112p
            r1 = r0[r3]
            int r3 = r3 + 1
            r3 = r0[r3]
            long r0 = a.AbstractC0220a.d(r1, r3)
            return r0
    }

    public final void b(o0.AbstractC0536L r10) {
            r9 = this;
            int r0 = r9.f7111o
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r1) goto L60
            java.util.List r0 = r9.f7098b
            int r1 = r0.size()
            r2 = 0
        Ld:
            if (r2 >= r1) goto L5f
            java.lang.Object r3 = r0.get(r2)
            o0.M r3 = (o0.AbstractC0537M) r3
            int r4 = r3.f5240e
            long r4 = r9.a(r2)
            java.lang.Object r6 = r9.f7104h
            androidx.compose.foundation.lazy.layout.a r7 = r9.f7106j
            j.z r7 = r7.f3485a
            java.lang.Object r6 = r7.e(r6)
            A.AbstractC0016m.m(r6)
            boolean r6 = r9.f7101e
            if (r6 == 0) goto L42
            r6 = 32
            long r6 = r4 >> r6
            int r6 = (int) r6
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r7
            int r4 = (int) r4
            int r5 = r9.f7111o
            int r5 = r5 - r4
            int r4 = r3.f5240e
            int r5 = r5 - r4
            long r4 = a.AbstractC0220a.d(r6, r5)
        L42:
            long r6 = r9.f7103g
            long r4 = L0.h.c(r4, r6)
            o0.N r6 = o0.C0538N.f5244f
            int r7 = o0.AbstractC0539O.f5248b
            r10.getClass()
            o0.AbstractC0536L.a(r10, r3)
            long r7 = r3.f5243h
            long r4 = L0.h.c(r4, r7)
            r7 = 0
            r3.c0(r4, r7, r6)
            int r2 = r2 + 1
            goto Ld
        L5f:
            return
        L60:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "position() should be called first"
            r10.<init>(r0)
            throw r10
    }

    public final void c(int r8, int r9, int r10) {
            r7 = this;
            r7.f7107k = r8
            r7.f7111o = r10
            java.util.List r10 = r7.f7098b
            int r0 = r10.size()
            r1 = 0
        Lb:
            if (r1 >= r0) goto L37
            java.lang.Object r2 = r10.get(r1)
            o0.M r2 = (o0.AbstractC0537M) r2
            int r3 = r1 * 2
            S.c r4 = r7.f7099c
            if (r4 == 0) goto L2f
            int r5 = r2.f5239d
            L0.k r6 = r7.f7100d
            int r4 = r4.a(r5, r9, r6)
            int[] r5 = r7.f7112p
            r5[r3] = r4
            int r3 = r3 + 1
            r5[r3] = r8
            int r2 = r2.f5240e
            int r8 = r8 + r2
            int r1 = r1 + 1
            goto Lb
        L2f:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "null horizontalAlignment when isVertical == true"
            r8.<init>(r9)
            throw r8
        L37:
            return
    }
}
