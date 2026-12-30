package z0;
/* renamed from: z0.D  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C1000D {

    /* renamed from: a  reason: collision with root package name */
    public final z0.C0999C f8095a;

    /* renamed from: b  reason: collision with root package name */
    public final z0.C1018m f8096b;

    /* renamed from: c  reason: collision with root package name */
    public final long f8097c;

    /* renamed from: d  reason: collision with root package name */
    public final float f8098d;

    /* renamed from: e  reason: collision with root package name */
    public final float f8099e;

    /* renamed from: f  reason: collision with root package name */
    public final java.util.ArrayList f8100f;

    public C1000D(z0.C0999C r2, z0.C1018m r3, long r4) {
            r1 = this;
            r1.<init>()
            r1.f8095a = r2
            r1.f8096b = r3
            r1.f8097c = r4
            java.util.ArrayList r2 = r3.f8160h
            boolean r4 = r2.isEmpty()
            r5 = 0
            if (r4 == 0) goto L14
            r4 = r5
            goto L23
        L14:
            r4 = 0
            java.lang.Object r0 = r2.get(r4)
            z0.o r0 = (z0.o) r0
            z0.a r0 = r0.f8163a
            A0.H r0 = r0.f8117d
            float r4 = r0.d(r4)
        L23:
            r1.f8098d = r4
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L2c
            goto L42
        L2c:
            java.lang.Object r2 = s1.l.V(r2)
            z0.o r2 = (z0.o) r2
            z0.a r4 = r2.f8163a
            A0.H r4 = r4.f8117d
            int r5 = r4.f247g
            int r5 = r5 + (-1)
            float r4 = r4.d(r5)
            float r2 = r2.f8168f
            float r5 = r4 + r2
        L42:
            r1.f8099e = r5
            java.util.ArrayList r2 = r3.f8159g
            r1.f8100f = r2
            return
    }

    public final K0.f a(int r3) {
            r2 = this;
            z0.m r0 = r2.f8096b
            r0.j(r3)
            A0.t r1 = r0.f8153a
            java.lang.Object r1 = r1.f278b
            z0.f r1 = (z0.C1011f) r1
            java.lang.String r1 = r1.f8132a
            int r1 = r1.length()
            java.util.ArrayList r0 = r0.f8160h
            if (r3 != r1) goto L1a
            int r1 = s1.m.G(r0)
            goto L1e
        L1a:
            int r1 = Y.h.p(r3, r0)
        L1e:
            java.lang.Object r0 = r0.get(r1)
            z0.o r0 = (z0.o) r0
            z0.a r1 = r0.f8163a
            int r3 = r0.b(r3)
            A0.H r0 = r1.f8117d
            android.text.Layout r0 = r0.f246f
            boolean r3 = r0.isRtlCharAt(r3)
            if (r3 == 0) goto L37
            K0.f r3 = K0.f.f1827e
            goto L39
        L37:
            K0.f r3 = K0.f.f1826d
        L39:
            return r3
    }

    public final Y.e b(int r10) {
            r9 = this;
            z0.m r0 = r9.f8096b
            r0.i(r10)
            java.util.ArrayList r0 = r0.f8160h
            int r1 = Y.h.p(r10, r0)
            java.lang.Object r0 = r0.get(r1)
            z0.o r0 = (z0.o) r0
            z0.a r1 = r0.f8163a
            int r10 = r0.b(r10)
            java.lang.CharSequence r2 = r1.f8118e
            if (r10 < 0) goto La2
            int r3 = r2.length()
            if (r10 >= r3) goto La2
            A0.H r1 = r1.f8117d
            android.text.Layout r2 = r1.f246f
            int r3 = r2.getLineForOffset(r10)
            float r4 = r1.g(r3)
            float r5 = r1.e(r3)
            int r3 = r2.getParagraphDirection(r3)
            r6 = 0
            r7 = 1
            if (r3 != r7) goto L3b
            r3 = r7
            goto L3c
        L3b:
            r3 = r6
        L3c:
            boolean r2 = r2.isRtlCharAt(r10)
            if (r3 == 0) goto L4e
            if (r2 != 0) goto L4e
            float r2 = r1.h(r10, r6)
            int r10 = r10 + r7
            float r10 = r1.h(r10, r7)
            goto L74
        L4e:
            if (r3 == 0) goto L5f
            if (r2 == 0) goto L5f
            float r2 = r1.i(r10, r6)
            int r10 = r10 + r7
            float r10 = r1.i(r10, r7)
        L5b:
            r8 = r2
            r2 = r10
            r10 = r8
            goto L74
        L5f:
            if (r2 == 0) goto L6b
            float r2 = r1.h(r10, r6)
            int r10 = r10 + r7
            float r10 = r1.h(r10, r7)
            goto L5b
        L6b:
            float r2 = r1.i(r10, r6)
            int r10 = r10 + r7
            float r10 = r1.i(r10, r7)
        L74:
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>(r2, r4, r10, r5)
            float r10 = r1.left
            float r2 = r1.top
            float r3 = r1.right
            float r1 = r1.bottom
            r4 = 0
            float r0 = r0.f8168f
            long r4 = Y.d.z(r4, r0)
            Y.e r0 = new Y.e
            float r6 = Y.c.d(r4)
            float r6 = r6 + r10
            float r10 = Y.c.e(r4)
            float r10 = r10 + r2
            float r2 = Y.c.d(r4)
            float r2 = r2 + r3
            float r3 = Y.c.e(r4)
            float r3 = r3 + r1
            r0.<init>(r6, r10, r2, r3)
            return r0
        La2:
            java.lang.String r0 = "offset("
            java.lang.String r1 = ") is out of bounds [0,"
            java.lang.StringBuilder r10 = A.AbstractC0016m.h(r0, r10, r1)
            int r0 = r2.length()
            r10.append(r0)
            r0 = 41
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r10 = r10.toString()
            r0.<init>(r10)
            throw r0
    }

    public final Y.e c(int r8) {
            r7 = this;
            z0.m r0 = r7.f8096b
            r0.j(r8)
            A0.t r1 = r0.f8153a
            java.lang.Object r1 = r1.f278b
            z0.f r1 = (z0.C1011f) r1
            java.lang.String r1 = r1.f8132a
            int r1 = r1.length()
            java.util.ArrayList r0 = r0.f8160h
            if (r8 != r1) goto L1a
            int r1 = s1.m.G(r0)
            goto L1e
        L1a:
            int r1 = Y.h.p(r8, r0)
        L1e:
            java.lang.Object r0 = r0.get(r1)
            z0.o r0 = (z0.o) r0
            z0.a r1 = r0.f8163a
            int r8 = r0.b(r8)
            java.lang.CharSequence r2 = r1.f8118e
            if (r8 < 0) goto L6a
            int r3 = r2.length()
            if (r8 > r3) goto L6a
            r2 = 0
            A0.H r1 = r1.f8117d
            float r2 = r1.h(r8, r2)
            android.text.Layout r3 = r1.f246f
            int r8 = r3.getLineForOffset(r8)
            float r3 = r1.g(r8)
            float r8 = r1.e(r8)
            r1 = 0
            float r0 = r0.f8168f
            long r0 = Y.d.z(r1, r0)
            Y.e r4 = new Y.e
            float r5 = Y.c.d(r0)
            float r5 = r5 + r2
            float r6 = Y.c.e(r0)
            float r6 = r6 + r3
            float r3 = Y.c.d(r0)
            float r3 = r3 + r2
            float r0 = Y.c.e(r0)
            float r0 = r0 + r8
            r4.<init>(r5, r6, r3, r0)
            return r4
        L6a:
            java.lang.String r0 = "offset("
            java.lang.String r1 = ") is out of bounds [0,"
            java.lang.StringBuilder r8 = A.AbstractC0016m.h(r0, r8, r1)
            int r0 = r2.length()
            r8.append(r0)
            r0 = 93
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.toString()
            r0.<init>(r8)
            throw r0
    }

    public final int d(int r4, boolean r5) {
            r3 = this;
            z0.m r0 = r3.f8096b
            r0.k(r4)
            java.util.ArrayList r0 = r0.f8160h
            int r1 = Y.h.q(r4, r0)
            java.lang.Object r0 = r0.get(r1)
            z0.o r0 = (z0.o) r0
            z0.a r1 = r0.f8163a
            int r2 = r0.f8166d
            int r4 = r4 - r2
            A0.H r1 = r1.f8117d
            if (r5 == 0) goto L41
            android.text.Layout r5 = r1.f246f
            int r2 = r5.getEllipsisStart(r4)
            if (r2 != 0) goto L37
            A0.t r5 = r1.c()
            java.lang.Object r1 = r5.f278b
            android.text.Layout r1 = (android.text.Layout) r1
            int r2 = r1.getLineEnd(r4)
            int r4 = r1.getLineStart(r4)
            int r4 = r5.i(r2, r4)
            goto L45
        L37:
            int r1 = r5.getLineStart(r4)
            int r4 = r5.getEllipsisStart(r4)
            int r4 = r4 + r1
            goto L45
        L41:
            int r4 = r1.f(r4)
        L45:
            int r5 = r0.f8164b
            int r4 = r4 + r5
            return r4
    }

    public final int e(int r3) {
            r2 = this;
            z0.m r0 = r2.f8096b
            A0.t r1 = r0.f8153a
            java.lang.Object r1 = r1.f278b
            z0.f r1 = (z0.C1011f) r1
            java.lang.String r1 = r1.f8132a
            int r1 = r1.length()
            java.util.ArrayList r0 = r0.f8160h
            if (r3 < r1) goto L17
            int r1 = s1.m.G(r0)
            goto L1f
        L17:
            if (r3 >= 0) goto L1b
            r1 = 0
            goto L1f
        L1b:
            int r1 = Y.h.p(r3, r0)
        L1f:
            java.lang.Object r0 = r0.get(r1)
            z0.o r0 = (z0.o) r0
            z0.a r1 = r0.f8163a
            int r3 = r0.b(r3)
            A0.H r1 = r1.f8117d
            android.text.Layout r1 = r1.f246f
            int r3 = r1.getLineForOffset(r3)
            int r0 = r0.f8166d
            int r3 = r3 + r0
            return r3
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof z0.C1000D
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z0.D r8 = (z0.C1000D) r8
            z0.C r1 = r8.f8095a
            z0.C r3 = r7.f8095a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            z0.m r1 = r7.f8096b
            z0.m r3 = r8.f8096b
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            long r3 = r7.f8097c
            long r5 = r8.f8097c
            boolean r1 = L0.j.a(r3, r5)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            float r1 = r7.f8098d
            float r3 = r8.f8098d
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L49
            float r1 = r7.f8099e
            float r3 = r8.f8099e
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L49
            java.util.ArrayList r1 = r7.f8100f
            java.util.ArrayList r8 = r8.f8100f
            boolean r8 = D1.i.a(r1, r8)
            if (r8 != 0) goto L48
            return r2
        L48:
            return r0
        L49:
            return r2
    }

    public final float f(int r4) {
            r3 = this;
            z0.m r0 = r3.f8096b
            r0.k(r4)
            java.util.ArrayList r0 = r0.f8160h
            int r1 = Y.h.q(r4, r0)
            java.lang.Object r0 = r0.get(r1)
            z0.o r0 = (z0.o) r0
            z0.a r1 = r0.f8163a
            int r0 = r0.f8166d
            int r4 = r4 - r0
            A0.H r0 = r1.f8117d
            android.text.Layout r1 = r0.f246f
            float r1 = r1.getLineLeft(r4)
            int r2 = r0.f247g
            int r2 = r2 + (-1)
            if (r4 != r2) goto L27
            float r4 = r0.f250j
            goto L28
        L27:
            r4 = 0
        L28:
            float r1 = r1 + r4
            return r1
    }

    public final float g(int r4) {
            r3 = this;
            z0.m r0 = r3.f8096b
            r0.k(r4)
            java.util.ArrayList r0 = r0.f8160h
            int r1 = Y.h.q(r4, r0)
            java.lang.Object r0 = r0.get(r1)
            z0.o r0 = (z0.o) r0
            z0.a r1 = r0.f8163a
            int r0 = r0.f8166d
            int r4 = r4 - r0
            A0.H r0 = r1.f8117d
            android.text.Layout r1 = r0.f246f
            float r1 = r1.getLineRight(r4)
            int r2 = r0.f247g
            int r2 = r2 + (-1)
            if (r4 != r2) goto L27
            float r4 = r0.f251k
            goto L28
        L27:
            r4 = 0
        L28:
            float r1 = r1 + r4
            return r1
    }

    public final int h(int r4) {
            r3 = this;
            z0.m r0 = r3.f8096b
            r0.k(r4)
            java.util.ArrayList r0 = r0.f8160h
            int r1 = Y.h.q(r4, r0)
            java.lang.Object r0 = r0.get(r1)
            z0.o r0 = (z0.o) r0
            z0.a r1 = r0.f8163a
            int r2 = r0.f8166d
            int r4 = r4 - r2
            A0.H r1 = r1.f8117d
            android.text.Layout r1 = r1.f246f
            int r4 = r1.getLineStart(r4)
            int r0 = r0.f8164b
            int r4 = r4 + r0
            return r4
    }

    public final int hashCode() {
            r5 = this;
            z0.C r0 = r5.f8095a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            z0.m r2 = r5.f8096b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            long r3 = r5.f8097c
            int r0 = A.AbstractC0016m.b(r2, r1, r3)
            float r2 = r5.f8098d
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r5.f8099e
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            java.util.ArrayList r1 = r5.f8100f
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final K0.f i(int r3) {
            r2 = this;
            z0.m r0 = r2.f8096b
            r0.j(r3)
            A0.t r1 = r0.f8153a
            java.lang.Object r1 = r1.f278b
            z0.f r1 = (z0.C1011f) r1
            java.lang.String r1 = r1.f8132a
            int r1 = r1.length()
            java.util.ArrayList r0 = r0.f8160h
            if (r3 != r1) goto L1a
            int r1 = s1.m.G(r0)
            goto L1e
        L1a:
            int r1 = Y.h.p(r3, r0)
        L1e:
            java.lang.Object r0 = r0.get(r1)
            z0.o r0 = (z0.o) r0
            z0.a r1 = r0.f8163a
            int r3 = r0.b(r3)
            A0.H r0 = r1.f8117d
            android.text.Layout r1 = r0.f246f
            int r3 = r1.getLineForOffset(r3)
            android.text.Layout r0 = r0.f246f
            int r3 = r0.getParagraphDirection(r3)
            r0 = 1
            if (r3 != r0) goto L3e
            K0.f r3 = K0.f.f1826d
            goto L40
        L3e:
            K0.f r3 = K0.f.f1827e
        L40:
            return r3
    }

    public final Z.C0208i j(int r7, int r8) {
            r6 = this;
            z0.m r0 = r6.f8096b
            A0.t r1 = r0.f8153a
            java.lang.Object r1 = r1.f278b
            z0.f r1 = (z0.C1011f) r1
            if (r7 < 0) goto L30
            if (r7 > r8) goto L30
            java.lang.String r2 = r1.f8132a
            int r2 = r2.length()
            if (r8 > r2) goto L30
            if (r7 != r8) goto L1b
            Z.i r7 = Z.J.h()
            goto L2f
        L1b:
            Z.i r1 = Z.J.h()
            java.util.ArrayList r0 = r0.f8160h
            long r2 = Y.f.e(r7, r8)
            D.a0 r4 = new D.a0
            r5 = 3
            r4.<init>(r1, r7, r8, r5)
            Y.h.s(r0, r2, r4)
            r7 = r1
        L2f:
            return r7
        L30:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Start("
            r0.<init>(r2)
            r0.append(r7)
            java.lang.String r7 = ") or End("
            r0.append(r7)
            r0.append(r8)
            java.lang.String r7 = ") is out of range [0.."
            r0.append(r7)
            java.lang.String r7 = r1.f8132a
            int r7 = r7.length()
            r0.append(r7)
            java.lang.String r7 = "), or start > end!"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
    }

    public final long k(int r8) {
            r7 = this;
            z0.m r0 = r7.f8096b
            r0.j(r8)
            A0.t r1 = r0.f8153a
            java.lang.Object r1 = r1.f278b
            z0.f r1 = (z0.C1011f) r1
            java.lang.String r1 = r1.f8132a
            int r1 = r1.length()
            java.util.ArrayList r0 = r0.f8160h
            if (r8 != r1) goto L1a
            int r1 = s1.m.G(r0)
            goto L1e
        L1a:
            int r1 = Y.h.p(r8, r0)
        L1e:
            java.lang.Object r0 = r0.get(r1)
            z0.o r0 = (z0.o) r0
            z0.a r1 = r0.f8163a
            int r8 = r0.b(r8)
            A0.H r1 = r1.f8117d
            B0.f r1 = r1.j()
            r1.a(r8)
            java.lang.Object r2 = r1.f300e
            java.text.BreakIterator r2 = (java.text.BreakIterator) r2
            int r3 = r2.preceding(r8)
            boolean r3 = r1.f(r3)
            r4 = -1
            if (r3 == 0) goto L5d
            r1.a(r8)
            r3 = r8
        L46:
            if (r3 == r4) goto L86
            boolean r5 = r1.f(r3)
            if (r5 == 0) goto L55
            boolean r5 = r1.d(r3)
            if (r5 != 0) goto L55
            goto L86
        L55:
            r1.a(r3)
            int r3 = r2.preceding(r3)
            goto L46
        L5d:
            r1.a(r8)
            boolean r3 = r1.e(r8)
            if (r3 == 0) goto L7a
            boolean r3 = r2.isBoundary(r8)
            if (r3 == 0) goto L75
            boolean r3 = r1.c(r8)
            if (r3 == 0) goto L73
            goto L75
        L73:
            r3 = r8
            goto L86
        L75:
            int r3 = r2.preceding(r8)
            goto L86
        L7a:
            boolean r3 = r1.c(r8)
            if (r3 == 0) goto L85
            int r3 = r2.preceding(r8)
            goto L86
        L85:
            r3 = r4
        L86:
            if (r3 != r4) goto L89
            r3 = r8
        L89:
            r1.a(r8)
            int r5 = r2.following(r8)
            boolean r5 = r1.d(r5)
            if (r5 == 0) goto Lb1
            r1.a(r8)
            r5 = r8
        L9a:
            if (r5 == r4) goto Ldb
            boolean r6 = r1.f(r5)
            if (r6 != 0) goto La9
            boolean r6 = r1.d(r5)
            if (r6 == 0) goto La9
            goto Ldb
        La9:
            r1.a(r5)
            int r5 = r2.following(r5)
            goto L9a
        Lb1:
            r1.a(r8)
            boolean r5 = r1.c(r8)
            if (r5 == 0) goto Lcf
            boolean r5 = r2.isBoundary(r8)
            if (r5 == 0) goto Lc9
            boolean r1 = r1.e(r8)
            if (r1 == 0) goto Lc7
            goto Lc9
        Lc7:
            r1 = r8
            goto Lcd
        Lc9:
            int r1 = r2.following(r8)
        Lcd:
            r5 = r1
            goto Ldb
        Lcf:
            boolean r1 = r1.e(r8)
            if (r1 == 0) goto Lda
            int r1 = r2.following(r8)
            goto Lcd
        Lda:
            r5 = r4
        Ldb:
            if (r5 != r4) goto Lde
            goto Ldf
        Lde:
            r8 = r5
        Ldf:
            long r1 = Y.f.e(r3, r8)
            r8 = 0
            long r0 = r0.a(r1, r8)
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextLayoutResult(layoutInput="
            r0.<init>(r1)
            z0.C r1 = r3.f8095a
            r0.append(r1)
            java.lang.String r1 = ", multiParagraph="
            r0.append(r1)
            z0.m r1 = r3.f8096b
            r0.append(r1)
            java.lang.String r1 = ", size="
            r0.append(r1)
            long r1 = r3.f8097c
            java.lang.String r1 = L0.j.d(r1)
            r0.append(r1)
            java.lang.String r1 = ", firstBaseline="
            r0.append(r1)
            float r1 = r3.f8098d
            r0.append(r1)
            java.lang.String r1 = ", lastBaseline="
            r0.append(r1)
            float r1 = r3.f8099e
            r0.append(r1)
            java.lang.String r1 = ", placeholderRects="
            r0.append(r1)
            java.util.ArrayList r1 = r3.f8100f
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
