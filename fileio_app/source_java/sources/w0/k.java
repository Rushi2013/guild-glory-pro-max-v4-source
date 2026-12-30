package w0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final G.C0102j0 f7758a;

    public k() {
            r2 = this;
            r2.<init>()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            G.W r1 = G.W.f1429i
            G.j0 r0 = G.C0089d.J(r0, r1)
            r2.f7758a = r0
            return
    }

    public final void a(android.view.View r10, x0.n r11, v1.i r12, java.util.function.Consumer<android.view.ScrollCaptureTarget> r13) {
            r9 = this;
            r0 = 1
            r1 = 0
            I.d r2 = new I.d
            r3 = 16
            w0.l[] r3 = new w0.l[r3]
            r2.<init>(r3)
            x0.m r11 = r11.a()
            w0.j r3 = new w0.j
            r3.<init>(r2)
            Y.f.E(r11, r1, r3)
            r11 = 2
            kotlin.jvm.functions.Function1[] r11 = new kotlin.jvm.functions.Function1[r11]
            w0.d r3 = w0.C0967d.f7738g
            r11[r1] = r3
            w0.d r1 = w0.C0967d.f7739h
            r11[r0] = r1
            u1.a r1 = new u1.a
            r1.<init>(r11)
            r2.p(r1)
            boolean r11 = r2.k()
            if (r11 == 0) goto L32
            r11 = 0
            goto L39
        L32:
            int r11 = r2.f1755f
            int r11 = r11 - r0
            java.lang.Object[] r1 = r2.f1753d
            r11 = r1[r11]
        L39:
            w0.l r11 = (w0.l) r11
            if (r11 != 0) goto L3e
            return
        L3e:
            R1.d r12 = M1.AbstractC0157x.a(r12)
            w0.f r1 = new w0.f
            x0.m r2 = r11.f7759a
            L0.i r3 = r11.f7761c
            r1.<init>(r2, r3, r12, r9)
            q0.Z r11 = r11.f7762d
            o0.p r12 = o0.AbstractC0542S.g(r11)
            Y.e r11 = r12.W(r11, r0)
            int r12 = r3.f1912a
            int r0 = r3.f1913b
            long r4 = a.AbstractC0220a.d(r12, r0)
            float r12 = r11.f3097a
            int r12 = java.lang.Math.round(r12)
            float r0 = r11.f3098b
            int r0 = java.lang.Math.round(r0)
            float r2 = r11.f3099c
            int r2 = java.lang.Math.round(r2)
            float r11 = r11.f3100d
            int r11 = java.lang.Math.round(r11)
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>(r12, r0, r2, r11)
            android.graphics.Point r11 = new android.graphics.Point
            r12 = 32
            long r7 = r4 >> r12
            int r12 = (int) r7
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r7
            int r0 = (int) r4
            r11.<init>(r12, r0)
            android.view.ScrollCaptureTarget r10 = A0.n.d(r10, r6, r11, r1)
            android.graphics.Rect r11 = Z.J.y(r3)
            A0.n.q(r10, r11)
            r13.accept(r10)
            return
    }
}
