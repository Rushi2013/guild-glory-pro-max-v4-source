package y;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public static final y.q f7946a = null;

    static {
            y.q r0 = new y.q
            r0.<init>()
            y.q.f7946a = r0
            return
    }

    private final void C(w.Q r4, android.view.inputmethod.SelectGesture r5, A.b0 r6) {
            r3 = this;
            if (r6 == 0) goto L37
            android.graphics.RectF r0 = y.o.h(r5)
            Y.e r0 = Z.J.D(r0)
            int r5 = y.o.b(r5)
            int r5 = r3.G(r5)
            long r4 = Y.d.W(r4, r0, r5)
            w.Q r0 = r6.f94d
            if (r0 != 0) goto L1b
            goto L1e
        L1b:
            r0.f(r4)
        L1e:
            w.Q r0 = r6.f94d
            if (r0 != 0) goto L23
            goto L28
        L23:
            long r1 = z0.C1002F.f8105b
            r0.e(r1)
        L28:
            boolean r4 = z0.C1002F.b(r4)
            if (r4 != 0) goto L37
            r4 = 0
            r6.p(r4)
            w.G r4 = w.EnumC0936G.f7374d
            r6.n(r4)
        L37:
            return
    }

    private final void D(y.AbstractC0975C r1, android.view.inputmethod.SelectGesture r2, y.AbstractC0974B r3) {
            r0 = this;
            android.graphics.RectF r1 = y.o.h(r2)
            Z.J.D(r1)
            int r1 = y.o.b(r2)
            r0.G(r1)
            r1 = 0
            throw r1
    }

    private final void E(w.Q r4, android.view.inputmethod.SelectRangeGesture r5, A.b0 r6) {
            r3 = this;
            if (r6 == 0) goto L3f
            android.graphics.RectF r0 = A0.AbstractC0029a.d(r5)
            Y.e r0 = Z.J.D(r0)
            android.graphics.RectF r1 = A0.AbstractC0029a.t(r5)
            Y.e r1 = Z.J.D(r1)
            int r5 = y.o.c(r5)
            int r5 = r3.G(r5)
            long r4 = Y.d.K(r4, r0, r1, r5)
            w.Q r0 = r6.f94d
            if (r0 != 0) goto L23
            goto L26
        L23:
            r0.f(r4)
        L26:
            w.Q r0 = r6.f94d
            if (r0 != 0) goto L2b
            goto L30
        L2b:
            long r1 = z0.C1002F.f8105b
            r0.e(r1)
        L30:
            boolean r4 = z0.C1002F.b(r4)
            if (r4 != 0) goto L3f
            r4 = 0
            r6.p(r4)
            w.G r4 = w.EnumC0936G.f7374d
            r6.n(r4)
        L3f:
            return
    }

    private final void F(y.AbstractC0975C r1, android.view.inputmethod.SelectRangeGesture r2, y.AbstractC0974B r3) {
            r0 = this;
            android.graphics.RectF r1 = A0.AbstractC0029a.d(r2)
            Z.J.D(r1)
            android.graphics.RectF r1 = A0.AbstractC0029a.t(r2)
            Z.J.D(r1)
            int r1 = y.o.c(r2)
            r0.G(r1)
            r1 = 0
            throw r1
    }

    private final int G(int r2) {
            r1 = this;
            r0 = 1
            if (r2 == r0) goto L4
            r0 = 0
        L4:
            return r0
    }

    private final int a(y.AbstractC0975C r1, android.view.inputmethod.HandwritingGesture r2) {
            r0 = this;
            r1 = 0
            throw r1
    }

    private final int b(android.view.inputmethod.HandwritingGesture r3, kotlin.jvm.functions.Function1<? super F0.i, r1.C0871m> r4) {
            r2 = this;
            java.lang.String r3 = y.o.l(r3)
            if (r3 != 0) goto L8
            r3 = 3
            return r3
        L8:
            F0.a r0 = new F0.a
            r1 = 1
            r0.<init>(r3, r1)
            r4.invoke(r0)
            r3 = 5
            return r3
    }

    private final int c(w.Q r9, android.view.inputmethod.DeleteGesture r10, z0.C1011f r11, kotlin.jvm.functions.Function1<? super F0.i, r1.C0871m> r12) {
            r8 = this;
            int r0 = A0.AbstractC0029a.b(r10)
            int r0 = r8.G(r0)
            android.graphics.RectF r1 = A0.AbstractC0029a.c(r10)
            Y.e r1 = Z.J.D(r1)
            long r3 = Y.d.W(r9, r1, r0)
            boolean r9 = z0.C1002F.b(r3)
            if (r9 == 0) goto L25
            y.q r9 = y.q.f7946a
            android.view.inputmethod.HandwritingGesture r10 = y.o.i(r10)
            int r9 = r9.b(r10, r12)
            return r9
        L25:
            r9 = 1
            if (r0 != r9) goto L2a
            r6 = r9
            goto L2c
        L2a:
            r10 = 0
            r6 = r10
        L2c:
            r2 = r8
            r5 = r11
            r7 = r12
            r2.h(r3, r5, r6, r7)
            return r9
    }

    private final int d(y.AbstractC0975C r1, android.view.inputmethod.DeleteGesture r2, y.AbstractC0974B r3) {
            r0 = this;
            int r1 = A0.AbstractC0029a.b(r2)
            r0.G(r1)
            android.graphics.RectF r1 = A0.AbstractC0029a.c(r2)
            Z.J.D(r1)
            r1 = 0
            throw r1
    }

    private final int e(w.Q r10, android.view.inputmethod.DeleteRangeGesture r11, z0.C1011f r12, kotlin.jvm.functions.Function1<? super F0.i, r1.C0871m> r13) {
            r9 = this;
            int r0 = y.o.a(r11)
            int r0 = r9.G(r0)
            android.graphics.RectF r1 = y.o.g(r11)
            Y.e r1 = Z.J.D(r1)
            android.graphics.RectF r2 = y.o.p(r11)
            Y.e r2 = Z.J.D(r2)
            long r4 = Y.d.K(r10, r1, r2, r0)
            boolean r10 = z0.C1002F.b(r4)
            if (r10 == 0) goto L2d
            y.q r10 = y.q.f7946a
            android.view.inputmethod.HandwritingGesture r11 = y.o.i(r11)
            int r10 = r10.b(r11, r13)
            return r10
        L2d:
            r10 = 1
            if (r0 != r10) goto L32
            r7 = r10
            goto L34
        L32:
            r11 = 0
            r7 = r11
        L34:
            r3 = r9
            r6 = r12
            r8 = r13
            r3.h(r4, r6, r7, r8)
            return r10
    }

    private final int f(y.AbstractC0975C r1, android.view.inputmethod.DeleteRangeGesture r2, y.AbstractC0974B r3) {
            r0 = this;
            int r1 = y.o.a(r2)
            r0.G(r1)
            android.graphics.RectF r1 = y.o.g(r2)
            Z.J.D(r1)
            android.graphics.RectF r1 = y.o.p(r2)
            Z.J.D(r1)
            r1 = 0
            throw r1
    }

    private final void g(y.AbstractC0975C r1, long r2, boolean r4) {
            r0 = this;
            r1 = 0
            if (r4 == 0) goto L4
            throw r1
        L4:
            throw r1
    }

    private final void h(long r8, z0.C1011f r10, boolean r11, kotlin.jvm.functions.Function1<? super F0.i, r1.C0871m> r12) {
            r7 = this;
            r0 = 0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r11 == 0) goto L7d
            int r11 = z0.C1002F.f8106c
            r11 = 32
            long r3 = r8 >> r11
            int r11 = (int) r3
            long r3 = r8 & r1
            int r3 = (int) r3
            r4 = 10
            if (r11 <= 0) goto L1b
            int r5 = java.lang.Character.codePointBefore(r10, r11)
            goto L1c
        L1b:
            r5 = r4
        L1c:
            java.lang.String r6 = r10.f8132a
            int r6 = r6.length()
            if (r3 >= r6) goto L28
            int r4 = java.lang.Character.codePointAt(r10, r3)
        L28:
            boolean r6 = Y.d.e0(r5)
            if (r6 == 0) goto L50
            boolean r6 = Y.d.d0(r4)
            if (r6 != 0) goto L3a
            boolean r6 = Y.d.a0(r4)
            if (r6 == 0) goto L50
        L3a:
            int r8 = java.lang.Character.charCount(r5)
            int r11 = r11 - r8
            if (r11 == 0) goto L4b
            int r5 = java.lang.Character.codePointBefore(r10, r11)
            boolean r8 = Y.d.e0(r5)
            if (r8 != 0) goto L3a
        L4b:
            long r8 = Y.f.e(r11, r3)
            goto L7d
        L50:
            boolean r6 = Y.d.e0(r4)
            if (r6 == 0) goto L7d
            boolean r6 = Y.d.d0(r5)
            if (r6 != 0) goto L62
            boolean r5 = Y.d.a0(r5)
            if (r5 == 0) goto L7d
        L62:
            int r8 = java.lang.Character.charCount(r4)
            int r3 = r3 + r8
            java.lang.String r8 = r10.f8132a
            int r8 = r8.length()
            if (r3 == r8) goto L79
            int r4 = java.lang.Character.codePointAt(r10, r3)
            boolean r8 = Y.d.e0(r4)
            if (r8 != 0) goto L62
        L79:
            long r8 = Y.f.e(r11, r3)
        L7d:
            F0.x r10 = new F0.x
            long r1 = r1 & r8
            int r11 = (int) r1
            r10.<init>(r11, r11)
            int r8 = z0.C1002F.c(r8)
            F0.g r9 = new F0.g
            r9.<init>(r8, r0)
            r8 = 2
            F0.i[] r8 = new F0.i[r8]
            r8[r0] = r10
            r10 = 1
            r8[r10] = r9
            y.r r9 = new y.r
            r9.<init>(r8)
            r12.invoke(r9)
            return
    }

    private final int k(w.Q r7, android.view.inputmethod.InsertGesture r8, r0.W0 r9, kotlin.jvm.functions.Function1<? super F0.i, r1.C0871m> r10) {
            r6 = this;
            if (r9 != 0) goto Lb
            android.view.inputmethod.HandwritingGesture r7 = y.o.i(r8)
            int r7 = r6.b(r7, r10)
            return r7
        Lb:
            android.graphics.PointF r0 = y.o.d(r8)
            float r1 = r0.x
            float r0 = r0.y
            long r0 = Y.d.z(r1, r0)
            w.p0 r2 = r7.d()
            r3 = 1
            r4 = -1
            if (r2 == 0) goto L49
            z0.D r2 = r2.f7642a
            z0.m r2 = r2.f8096b
            o0.p r5 = r7.c()
            if (r5 == 0) goto L49
            long r0 = r5.n(r0)
            int r9 = Y.d.V(r2, r0, r9)
            if (r9 != r4) goto L34
            goto L49
        L34:
            float r5 = r2.d(r9)
            float r9 = r2.b(r9)
            float r9 = r9 + r5
            r5 = 1073741824(0x40000000, float:2.0)
            float r9 = r9 / r5
            long r0 = Y.c.a(r0, r9, r3)
            int r9 = r2.e(r0)
            goto L4a
        L49:
            r9 = r4
        L4a:
            if (r9 == r4) goto L63
            w.p0 r7 = r7.d()
            if (r7 == 0) goto L5b
            z0.D r7 = r7.f7642a
            boolean r7 = Y.d.L(r7, r9)
            if (r7 != r3) goto L5b
            goto L63
        L5b:
            java.lang.String r7 = y.o.m(r8)
            r6.m(r9, r7, r10)
            return r3
        L63:
            android.view.inputmethod.HandwritingGesture r7 = y.o.i(r8)
            int r7 = r6.b(r7, r10)
            return r7
    }

    private final int l(y.AbstractC0975C r1, android.view.inputmethod.InsertGesture r2, y.AbstractC0974B r3, r0.W0 r4) {
            r0 = this;
            android.graphics.PointF r1 = y.o.d(r2)
            float r2 = r1.x
            float r1 = r1.y
            Y.d.z(r2, r1)
            r1 = 0
            throw r1
    }

    private final void m(int r4, java.lang.String r5, kotlin.jvm.functions.Function1<? super F0.i, r1.C0871m> r6) {
            r3 = this;
            F0.x r0 = new F0.x
            r0.<init>(r4, r4)
            F0.a r4 = new F0.a
            r1 = 1
            r4.<init>(r5, r1)
            r5 = 2
            F0.i[] r5 = new F0.i[r5]
            r2 = 0
            r5[r2] = r0
            r5[r1] = r4
            y.r r4 = new y.r
            r4.<init>(r5)
            r6.invoke(r4)
            return
    }

    private final int n(w.Q r11, android.view.inputmethod.JoinOrSplitGesture r12, z0.C1011f r13, r0.W0 r14, kotlin.jvm.functions.Function1<? super F0.i, r1.C0871m> r15) {
            r10 = this;
            if (r14 != 0) goto Lb
            android.view.inputmethod.HandwritingGesture r11 = y.o.i(r12)
            int r11 = r10.b(r11, r15)
            return r11
        Lb:
            android.graphics.PointF r0 = y.o.e(r12)
            float r1 = r0.x
            float r0 = r0.y
            long r0 = Y.d.z(r1, r0)
            w.p0 r2 = r11.d()
            r3 = 1
            r4 = -1
            if (r2 == 0) goto L49
            z0.D r2 = r2.f7642a
            z0.m r2 = r2.f8096b
            o0.p r5 = r11.c()
            if (r5 == 0) goto L49
            long r0 = r5.n(r0)
            int r14 = Y.d.V(r2, r0, r14)
            if (r14 != r4) goto L34
            goto L49
        L34:
            float r5 = r2.d(r14)
            float r14 = r2.b(r14)
            float r14 = r14 + r5
            r5 = 1073741824(0x40000000, float:2.0)
            float r14 = r14 / r5
            long r0 = Y.c.a(r0, r14, r3)
            int r14 = r2.e(r0)
            goto L4a
        L49:
            r14 = r4
        L4a:
            if (r14 == r4) goto La5
            w.p0 r11 = r11.d()
            if (r11 == 0) goto L5b
            z0.D r11 = r11.f7642a
            boolean r11 = Y.d.L(r11, r14)
            if (r11 != r3) goto L5b
            goto La5
        L5b:
            r11 = r14
        L5c:
            if (r11 <= 0) goto L6f
            int r12 = java.lang.Character.codePointBefore(r13, r11)
            boolean r0 = Y.d.d0(r12)
            if (r0 != 0) goto L69
            goto L6f
        L69:
            int r12 = java.lang.Character.charCount(r12)
            int r11 = r11 - r12
            goto L5c
        L6f:
            java.lang.String r12 = r13.f8132a
            int r12 = r12.length()
            if (r14 >= r12) goto L88
            int r12 = java.lang.Character.codePointAt(r13, r14)
            boolean r0 = Y.d.d0(r12)
            if (r0 != 0) goto L82
            goto L88
        L82:
            int r12 = java.lang.Character.charCount(r12)
            int r14 = r14 + r12
            goto L6f
        L88:
            long r5 = Y.f.e(r11, r14)
            boolean r11 = z0.C1002F.b(r5)
            if (r11 == 0) goto L9d
            r11 = 32
            long r11 = r5 >> r11
            int r11 = (int) r11
            java.lang.String r12 = " "
            r10.m(r11, r12, r15)
            goto La4
        L9d:
            r8 = 0
            r4 = r10
            r7 = r13
            r9 = r15
            r4.h(r5, r7, r8, r9)
        La4:
            return r3
        La5:
            android.view.inputmethod.HandwritingGesture r11 = y.o.i(r12)
            int r11 = r10.b(r11, r15)
            return r11
    }

    private final int o(y.AbstractC0975C r1, android.view.inputmethod.JoinOrSplitGesture r2, y.AbstractC0974B r3, r0.W0 r4) {
            r0 = this;
            r1 = 0
            throw r1
    }

    private final int p(w.Q r18, android.view.inputmethod.RemoveSpaceGesture r19, z0.C1011f r20, r0.W0 r21, kotlin.jvm.functions.Function1<? super F0.i, r1.C0871m> r22) {
            r17 = this;
            r0 = r21
            r1 = r22
            r2 = 1
            r3 = 2
            r4 = 0
            w.p0 r5 = r18.d()
            if (r5 == 0) goto L10
            z0.D r5 = r5.f7642a
            goto L11
        L10:
            r5 = 0
        L11:
            android.graphics.PointF r7 = y.o.f(r19)
            float r8 = r7.x
            float r7 = r7.y
            long r7 = Y.d.z(r8, r7)
            android.graphics.PointF r9 = y.o.o(r19)
            float r10 = r9.x
            float r9 = r9.y
            long r9 = Y.d.z(r10, r9)
            o0.p r11 = r18.c()
            r12 = -1
            if (r5 == 0) goto L89
            if (r11 != 0) goto L33
            goto L89
        L33:
            long r7 = r11.n(r7)
            long r9 = r11.n(r9)
            z0.m r5 = r5.f8096b
            int r11 = Y.d.V(r5, r7, r0)
            int r0 = Y.d.V(r5, r9, r0)
            if (r11 != r12) goto L4c
            if (r0 != r12) goto L54
            long r7 = z0.C1002F.f8105b
            goto L8b
        L4c:
            if (r0 != r12) goto L4f
            goto L53
        L4f:
            int r11 = java.lang.Math.min(r11, r0)
        L53:
            r0 = r11
        L54:
            float r11 = r5.d(r0)
            float r0 = r5.b(r0)
            float r0 = r0 + r11
            float r11 = (float) r3
            float r0 = r0 / r11
            Y.e r11 = new Y.e
            float r13 = Y.c.d(r7)
            float r14 = Y.c.d(r9)
            float r13 = java.lang.Math.min(r13, r14)
            r14 = 1036831949(0x3dcccccd, float:0.1)
            float r15 = r0 - r14
            float r7 = Y.c.d(r7)
            float r8 = Y.c.d(r9)
            float r7 = java.lang.Math.max(r7, r8)
            float r0 = r0 + r14
            r11.<init>(r13, r15, r7, r0)
            A.s r0 = z0.C0998B.f8083a
            long r7 = r5.f(r11, r4, r0)
            goto L8b
        L89:
            long r7 = z0.C1002F.f8105b
        L8b:
            boolean r0 = z0.C1002F.b(r7)
            if (r0 == 0) goto L9c
            y.q r0 = y.q.f7946a
            android.view.inputmethod.HandwritingGesture r2 = y.o.i(r19)
            int r0 = r0.b(r2, r1)
            return r0
        L9c:
            int r0 = z0.C1002F.e(r7)
            int r5 = z0.C1002F.d(r7)
            r9 = r20
            z0.f r0 = r9.b(r0, r5)
            L1.e r5 = new L1.e
            java.lang.String r9 = "\\s+"
            r5.<init>(r9)
            java.lang.String r9 = "input"
            java.lang.String r0 = r0.f8132a
            D1.i.e(r0, r9)
            F0.n r5 = L1.e.a(r5, r0)
            if (r5 != 0) goto Lc6
            java.lang.String r0 = r0.toString()
            r11 = r12
            r13 = r11
            goto L149
        Lc6:
            int r9 = r0.length()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r9)
            r11 = r4
            r13 = r12
        Ld1:
            I1.d r14 = r5.o()
            int r14 = r14.f1770d
            r10.append(r0, r11, r14)
            if (r13 != r12) goto Le2
            I1.d r11 = r5.o()
            int r13 = r11.f1770d
        Le2:
            I1.d r11 = r5.o()
            int r11 = r11.f1771e
            int r11 = r11 + r2
            java.lang.String r14 = ""
            r10.append(r14)
            I1.d r14 = r5.o()
            int r14 = r14.f1771e
            int r14 = r14 + r2
            java.lang.Object r15 = r5.f1269b
            java.util.regex.Matcher r15 = (java.util.regex.Matcher) r15
            int r16 = r15.end()
            int r6 = r15.end()
            int r4 = r15.start()
            if (r6 != r4) goto L109
            r4 = r2
            goto L10a
        L109:
            r4 = 0
        L10a:
            int r4 = r16 + r4
            java.lang.Object r5 = r5.f1268a
            java.lang.String r5 = (java.lang.String) r5
            int r6 = r5.length()
            if (r4 > r6) goto L132
            java.util.regex.Pattern r6 = r15.pattern()
            java.util.regex.Matcher r6 = r6.matcher(r5)
            java.lang.String r15 = "matcher(...)"
            D1.i.d(r6, r15)
            boolean r4 = r6.find(r4)
            if (r4 != 0) goto L12b
            r4 = 0
            goto L130
        L12b:
            F0.n r4 = new F0.n
            r4.<init>(r6, r5)
        L130:
            r5 = r4
            goto L133
        L132:
            r5 = 0
        L133:
            if (r14 >= r9) goto L13b
            if (r5 != 0) goto L138
            goto L13b
        L138:
            r11 = r14
            r4 = 0
            goto Ld1
        L13b:
            if (r14 >= r9) goto L140
            r10.append(r0, r14, r9)
        L140:
            java.lang.String r0 = r10.toString()
            java.lang.String r4 = "toString(...)"
            D1.i.d(r0, r4)
        L149:
            if (r13 == r12) goto L183
            if (r11 != r12) goto L14e
            goto L183
        L14e:
            r4 = 32
            long r4 = r7 >> r4
            int r4 = (int) r4
            int r5 = r4 + r13
            int r4 = r4 + r11
            int r6 = r0.length()
            int r7 = z0.C1002F.c(r7)
            int r7 = r7 - r11
            int r6 = r6 - r7
            java.lang.String r0 = r0.substring(r13, r6)
            java.lang.String r6 = "this as java.lang.String…ing(startIndex, endIndex)"
            D1.i.d(r0, r6)
            F0.x r6 = new F0.x
            r6.<init>(r5, r4)
            F0.a r4 = new F0.a
            r4.<init>(r0, r2)
            F0.i[] r0 = new F0.i[r3]
            r3 = 0
            r0[r3] = r6
            r0[r2] = r4
            y.r r3 = new y.r
            r3.<init>(r0)
            r1.invoke(r3)
            return r2
        L183:
            android.view.inputmethod.HandwritingGesture r0 = y.o.i(r19)
            r2 = r17
            int r0 = r2.b(r0, r1)
            return r0
    }

    private final int q(y.AbstractC0975C r1, android.view.inputmethod.RemoveSpaceGesture r2, y.AbstractC0974B r3, r0.W0 r4) {
            r0 = this;
            r1 = 0
            throw r1
    }

    private final int r(w.Q r3, android.view.inputmethod.SelectGesture r4, A.b0 r5, kotlin.jvm.functions.Function1<? super F0.i, r1.C0871m> r6) {
            r2 = this;
            android.graphics.RectF r0 = y.o.h(r4)
            Y.e r0 = Z.J.D(r0)
            int r1 = y.o.b(r4)
            int r1 = r2.G(r1)
            long r0 = Y.d.W(r3, r0, r1)
            boolean r3 = z0.C1002F.b(r0)
            if (r3 == 0) goto L25
            y.q r3 = y.q.f7946a
            android.view.inputmethod.HandwritingGesture r4 = y.o.i(r4)
            int r3 = r3.b(r4, r6)
            return r3
        L25:
            r2.v(r0, r5, r6)
            r3 = 1
            return r3
    }

    private final int s(y.AbstractC0975C r1, android.view.inputmethod.SelectGesture r2, y.AbstractC0974B r3) {
            r0 = this;
            android.graphics.RectF r1 = y.o.h(r2)
            Z.J.D(r1)
            int r1 = y.o.b(r2)
            r0.G(r1)
            r1 = 0
            throw r1
    }

    private final int t(w.Q r4, android.view.inputmethod.SelectRangeGesture r5, A.b0 r6, kotlin.jvm.functions.Function1<? super F0.i, r1.C0871m> r7) {
            r3 = this;
            android.graphics.RectF r0 = A0.AbstractC0029a.d(r5)
            Y.e r0 = Z.J.D(r0)
            android.graphics.RectF r1 = A0.AbstractC0029a.t(r5)
            Y.e r1 = Z.J.D(r1)
            int r2 = y.o.c(r5)
            int r2 = r3.G(r2)
            long r0 = Y.d.K(r4, r0, r1, r2)
            boolean r4 = z0.C1002F.b(r0)
            if (r4 == 0) goto L2d
            y.q r4 = y.q.f7946a
            android.view.inputmethod.HandwritingGesture r5 = y.o.i(r5)
            int r4 = r4.b(r5, r7)
            return r4
        L2d:
            r3.v(r0, r6, r7)
            r4 = 1
            return r4
    }

    private final int u(y.AbstractC0975C r1, android.view.inputmethod.SelectRangeGesture r2, y.AbstractC0974B r3) {
            r0 = this;
            android.graphics.RectF r1 = A0.AbstractC0029a.d(r2)
            Z.J.D(r1)
            android.graphics.RectF r1 = A0.AbstractC0029a.t(r2)
            Z.J.D(r1)
            int r1 = y.o.c(r2)
            r0.G(r1)
            r1 = 0
            throw r1
    }

    private final void v(long r5, A.b0 r7, kotlin.jvm.functions.Function1<? super F0.i, r1.C0871m> r8) {
            r4 = this;
            F0.x r0 = new F0.x
            int r1 = z0.C1002F.f8106c
            r1 = 32
            long r1 = r5 >> r1
            int r1 = (int) r1
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r2
            int r5 = (int) r5
            r0.<init>(r1, r5)
            r8.invoke(r0)
            if (r7 == 0) goto L1c
            r5 = 1
            r7.f(r5)
        L1c:
            return
    }

    private final void w(w.Q r4, android.view.inputmethod.DeleteGesture r5, A.b0 r6) {
            r3 = this;
            if (r6 == 0) goto L37
            android.graphics.RectF r0 = A0.AbstractC0029a.c(r5)
            Y.e r0 = Z.J.D(r0)
            int r5 = A0.AbstractC0029a.b(r5)
            int r5 = r3.G(r5)
            long r4 = Y.d.W(r4, r0, r5)
            w.Q r0 = r6.f94d
            if (r0 != 0) goto L1b
            goto L1e
        L1b:
            r0.e(r4)
        L1e:
            w.Q r0 = r6.f94d
            if (r0 != 0) goto L23
            goto L28
        L23:
            long r1 = z0.C1002F.f8105b
            r0.f(r1)
        L28:
            boolean r4 = z0.C1002F.b(r4)
            if (r4 != 0) goto L37
            r4 = 0
            r6.p(r4)
            w.G r4 = w.EnumC0936G.f7374d
            r6.n(r4)
        L37:
            return
    }

    private final void x(y.AbstractC0975C r1, android.view.inputmethod.DeleteGesture r2, y.AbstractC0974B r3) {
            r0 = this;
            android.graphics.RectF r1 = A0.AbstractC0029a.c(r2)
            Z.J.D(r1)
            int r1 = A0.AbstractC0029a.b(r2)
            r0.G(r1)
            r1 = 0
            throw r1
    }

    private final void y(w.Q r4, android.view.inputmethod.DeleteRangeGesture r5, A.b0 r6) {
            r3 = this;
            if (r6 == 0) goto L3f
            android.graphics.RectF r0 = y.o.g(r5)
            Y.e r0 = Z.J.D(r0)
            android.graphics.RectF r1 = y.o.p(r5)
            Y.e r1 = Z.J.D(r1)
            int r5 = y.o.a(r5)
            int r5 = r3.G(r5)
            long r4 = Y.d.K(r4, r0, r1, r5)
            w.Q r0 = r6.f94d
            if (r0 != 0) goto L23
            goto L26
        L23:
            r0.e(r4)
        L26:
            w.Q r0 = r6.f94d
            if (r0 != 0) goto L2b
            goto L30
        L2b:
            long r1 = z0.C1002F.f8105b
            r0.f(r1)
        L30:
            boolean r4 = z0.C1002F.b(r4)
            if (r4 != 0) goto L3f
            r4 = 0
            r6.p(r4)
            w.G r4 = w.EnumC0936G.f7374d
            r6.n(r4)
        L3f:
            return
    }

    private final void z(y.AbstractC0975C r1, android.view.inputmethod.DeleteRangeGesture r2, y.AbstractC0974B r3) {
            r0 = this;
            android.graphics.RectF r1 = y.o.g(r2)
            Z.J.D(r1)
            android.graphics.RectF r1 = y.o.p(r2)
            Z.J.D(r1)
            int r1 = y.o.a(r2)
            r0.G(r1)
            r1 = 0
            throw r1
    }

    public final boolean A(w.Q r4, android.view.inputmethod.PreviewableHandwritingGesture r5, A.b0 r6, android.os.CancellationSignal r7) {
            r3 = this;
            z0.f r0 = r4.f7413j
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            w.p0 r2 = r4.d()
            if (r2 == 0) goto L15
            z0.D r2 = r2.f7642a
            z0.C r2 = r2.f8095a
            if (r2 == 0) goto L15
            z0.f r2 = r2.f8085a
            goto L16
        L15:
            r2 = 0
        L16:
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L1d
            return r1
        L1d:
            boolean r0 = y.o.q(r5)
            if (r0 == 0) goto L2b
            android.view.inputmethod.SelectGesture r5 = y.o.k(r5)
            r3.C(r4, r5, r6)
            goto L54
        L2b:
            boolean r0 = A0.AbstractC0029a.q(r5)
            if (r0 == 0) goto L39
            android.view.inputmethod.DeleteGesture r5 = A0.AbstractC0029a.g(r5)
            r3.w(r4, r5, r6)
            goto L54
        L39:
            boolean r0 = A0.AbstractC0029a.v(r5)
            if (r0 == 0) goto L47
            android.view.inputmethod.SelectRangeGesture r5 = A0.AbstractC0029a.k(r5)
            r3.E(r4, r5, r6)
            goto L54
        L47:
            boolean r0 = A0.AbstractC0029a.x(r5)
            if (r0 == 0) goto L61
            android.view.inputmethod.DeleteRangeGesture r5 = A0.AbstractC0029a.h(r5)
            r3.y(r4, r5, r6)
        L54:
            if (r7 == 0) goto L5f
            w0.g r4 = new w0.g
            r5 = 1
            r4.<init>(r5, r6)
            r7.setOnCancelListener(r4)
        L5f:
            r4 = 1
            return r4
        L61:
            return r1
    }

    public final boolean B(y.AbstractC0975C r2, android.view.inputmethod.PreviewableHandwritingGesture r3, y.AbstractC0974B r4, android.os.CancellationSignal r5) {
            r1 = this;
            boolean r0 = y.o.q(r3)
            if (r0 == 0) goto Le
            android.view.inputmethod.SelectGesture r3 = y.o.k(r3)
            r1.D(r2, r3, r4)
            goto L37
        Le:
            boolean r0 = A0.AbstractC0029a.q(r3)
            if (r0 == 0) goto L1c
            android.view.inputmethod.DeleteGesture r3 = A0.AbstractC0029a.g(r3)
            r1.x(r2, r3, r4)
            goto L37
        L1c:
            boolean r0 = A0.AbstractC0029a.v(r3)
            if (r0 == 0) goto L2a
            android.view.inputmethod.SelectRangeGesture r3 = A0.AbstractC0029a.k(r3)
            r1.F(r2, r3, r4)
            goto L37
        L2a:
            boolean r0 = A0.AbstractC0029a.x(r3)
            if (r0 == 0) goto L43
            android.view.inputmethod.DeleteRangeGesture r3 = A0.AbstractC0029a.h(r3)
            r1.z(r2, r3, r4)
        L37:
            if (r5 == 0) goto L41
            y.p r2 = new y.p
            r2.<init>()
            r5.setOnCancelListener(r2)
        L41:
            r2 = 1
            return r2
        L43:
            r2 = 0
            return r2
    }

    public final int i(w.Q r7, android.view.inputmethod.HandwritingGesture r8, A.b0 r9, r0.W0 r10, kotlin.jvm.functions.Function1<? super F0.i, r1.C0871m> r11) {
            r6 = this;
            z0.f r3 = r7.f7413j
            r0 = 3
            if (r3 != 0) goto L6
            return r0
        L6:
            w.p0 r1 = r7.d()
            if (r1 == 0) goto L15
            z0.D r1 = r1.f7642a
            z0.C r1 = r1.f8095a
            if (r1 == 0) goto L15
            z0.f r1 = r1.f8085a
            goto L16
        L15:
            r1 = 0
        L16:
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L1d
            return r0
        L1d:
            boolean r0 = y.o.q(r8)
            if (r0 == 0) goto L2d
            android.view.inputmethod.SelectGesture r8 = y.o.k(r8)
            int r7 = r6.r(r7, r8, r9, r11)
            goto L90
        L2d:
            boolean r0 = A0.AbstractC0029a.q(r8)
            if (r0 == 0) goto L3c
            android.view.inputmethod.DeleteGesture r8 = A0.AbstractC0029a.g(r8)
            int r7 = r6.c(r7, r8, r3, r11)
            goto L90
        L3c:
            boolean r0 = A0.AbstractC0029a.v(r8)
            if (r0 == 0) goto L4b
            android.view.inputmethod.SelectRangeGesture r8 = A0.AbstractC0029a.k(r8)
            int r7 = r6.t(r7, r8, r9, r11)
            goto L90
        L4b:
            boolean r9 = A0.AbstractC0029a.x(r8)
            if (r9 == 0) goto L5a
            android.view.inputmethod.DeleteRangeGesture r8 = A0.AbstractC0029a.h(r8)
            int r7 = r6.e(r7, r8, r3, r11)
            goto L90
        L5a:
            boolean r9 = y.o.n(r8)
            if (r9 == 0) goto L6d
            android.view.inputmethod.JoinOrSplitGesture r2 = y.o.j(r8)
            r0 = r6
            r1 = r7
            r4 = r10
            r5 = r11
            int r7 = r0.n(r1, r2, r3, r4, r5)
            goto L90
        L6d:
            boolean r9 = A0.AbstractC0029a.z(r8)
            if (r9 == 0) goto L7c
            android.view.inputmethod.InsertGesture r8 = A0.AbstractC0029a.i(r8)
            int r7 = r6.k(r7, r8, r10, r11)
            goto L90
        L7c:
            boolean r9 = A0.AbstractC0029a.B(r8)
            if (r9 == 0) goto L8f
            android.view.inputmethod.RemoveSpaceGesture r2 = A0.AbstractC0029a.j(r8)
            r0 = r6
            r1 = r7
            r4 = r10
            r5 = r11
            int r7 = r0.p(r1, r2, r3, r4, r5)
            goto L90
        L8f:
            r7 = 2
        L90:
            return r7
    }

    public final int j(y.AbstractC0975C r2, android.view.inputmethod.HandwritingGesture r3, y.AbstractC0974B r4, r0.W0 r5) {
            r1 = this;
            boolean r0 = y.o.q(r3)
            if (r0 == 0) goto Lf
            android.view.inputmethod.SelectGesture r3 = y.o.k(r3)
            int r2 = r1.s(r2, r3, r4)
            goto L6a
        Lf:
            boolean r0 = A0.AbstractC0029a.q(r3)
            if (r0 == 0) goto L1e
            android.view.inputmethod.DeleteGesture r3 = A0.AbstractC0029a.g(r3)
            int r2 = r1.d(r2, r3, r4)
            goto L6a
        L1e:
            boolean r0 = A0.AbstractC0029a.v(r3)
            if (r0 == 0) goto L2d
            android.view.inputmethod.SelectRangeGesture r3 = A0.AbstractC0029a.k(r3)
            int r2 = r1.u(r2, r3, r4)
            goto L6a
        L2d:
            boolean r0 = A0.AbstractC0029a.x(r3)
            if (r0 == 0) goto L3c
            android.view.inputmethod.DeleteRangeGesture r3 = A0.AbstractC0029a.h(r3)
            int r2 = r1.f(r2, r3, r4)
            goto L6a
        L3c:
            boolean r0 = y.o.n(r3)
            if (r0 == 0) goto L4b
            android.view.inputmethod.JoinOrSplitGesture r3 = y.o.j(r3)
            int r2 = r1.o(r2, r3, r4, r5)
            goto L6a
        L4b:
            boolean r0 = A0.AbstractC0029a.z(r3)
            if (r0 == 0) goto L5a
            android.view.inputmethod.InsertGesture r3 = A0.AbstractC0029a.i(r3)
            int r2 = r1.l(r2, r3, r4, r5)
            goto L6a
        L5a:
            boolean r0 = A0.AbstractC0029a.B(r3)
            if (r0 == 0) goto L69
            android.view.inputmethod.RemoveSpaceGesture r3 = A0.AbstractC0029a.j(r3)
            int r2 = r1.q(r2, r3, r4, r5)
            goto L6a
        L69:
            r2 = 2
        L6a:
            return r2
    }
}
