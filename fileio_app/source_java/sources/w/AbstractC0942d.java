package w;
/* renamed from: w.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0942d {

    /* renamed from: a  reason: collision with root package name */
    public static final float f7489a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    public static final float f7490b = 0.0f;

    static {
            r0 = 25
            float r0 = (float) r0
            w.AbstractC0942d.f7489a = r0
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 * r1
            r1 = 1075479162(0x401a827a, float:2.4142137)
            float r0 = r0 / r1
            w.AbstractC0942d.f7490b = r0
            return
    }

    public static final void a(A.InterfaceC0018o r9, S.q r10, long r11, G.C0113p r13, int r14) {
            r0 = 1776202187(0x69deb1cb, float:3.3652642E25)
            r13.W(r0)
            r0 = r14 & 6
            r1 = 4
            if (r0 != 0) goto L1f
            r0 = r14 & 8
            if (r0 != 0) goto L14
            boolean r0 = r13.f(r9)
            goto L18
        L14:
            boolean r0 = r13.h(r9)
        L18:
            if (r0 == 0) goto L1c
            r0 = r1
            goto L1d
        L1c:
            r0 = 2
        L1d:
            r0 = r0 | r14
            goto L20
        L1f:
            r0 = r14
        L20:
            r2 = r14 & 48
            if (r2 != 0) goto L30
            boolean r2 = r13.f(r10)
            if (r2 == 0) goto L2d
            r2 = 32
            goto L2f
        L2d:
            r2 = 16
        L2f:
            r0 = r0 | r2
        L30:
            r2 = r14 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L36
            r0 = r0 | 128(0x80, float:1.8E-43)
        L36:
            r2 = r0 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 != r3) goto L48
            boolean r2 = r13.B()
            if (r2 != 0) goto L43
            goto L48
        L43:
            r13.P()
        L46:
            r6 = r11
            goto La5
        L48:
            r13.R()
            r2 = r14 & 1
            if (r2 == 0) goto L5c
            boolean r2 = r13.z()
            if (r2 == 0) goto L56
            goto L5c
        L56:
            r13.P()
            r0 = r0 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L63
        L5c:
            r0 = r0 & (-897(0xfffffffffffffc7f, float:NaN))
            r11 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
        L63:
            r13.q()
            r2 = r0 & 14
            if (r2 == r1) goto L77
            r0 = r0 & 8
            if (r0 == 0) goto L75
            boolean r0 = r13.h(r9)
            if (r0 == 0) goto L75
            goto L77
        L75:
            r0 = 0
            goto L78
        L77:
            r0 = 1
        L78:
            java.lang.Object r1 = r13.K()
            if (r0 != 0) goto L82
            G.W r0 = G.C0105l.f1474a
            if (r1 != r0) goto L8b
        L82:
            r0.x0 r1 = new r0.x0
            r0 = 7
            r1.<init>(r0, r9)
            r13.e0(r1)
        L8b:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            S.q r0 = x0.j.a(r10, r1)
            S.i r1 = S.b.f2834e
            D.A r3 = new D.A
            r3.<init>(r11, r0)
            r0 = -1653527038(0xffffffff9d712e02, float:-3.191987E-21)
            O.o r0 = O.t.b(r0, r3, r13)
            r2 = r2 | 432(0x1b0, float:6.05E-43)
            F1.a.c(r9, r1, r0, r13, r2)
            goto L46
        La5:
            G.s0 r11 = r13.t()
            if (r11 == 0) goto Lb6
            E.i r12 = new E.i
            r3 = r12
            r4 = r9
            r5 = r10
            r8 = r14
            r3.<init>(r4, r5, r6, r8)
            r11.f1552d = r12
        Lb6:
            return
    }

    public static final void b(S.q r3, G.C0113p r4, int r5, int r6) {
            r0 = 694251107(0x29616e63, float:5.005578E-14)
            r4.W(r0)
            r0 = r6 & 1
            r1 = 2
            if (r0 == 0) goto Le
            r2 = r5 | 6
            goto L1e
        Le:
            r2 = r5 & 6
            if (r2 != 0) goto L1d
            boolean r2 = r4.f(r3)
            if (r2 == 0) goto L1a
            r2 = 4
            goto L1b
        L1a:
            r2 = r1
        L1b:
            r2 = r2 | r5
            goto L1e
        L1d:
            r2 = r5
        L1e:
            r2 = r2 & 3
            if (r2 != r1) goto L2d
            boolean r1 = r4.B()
            if (r1 != 0) goto L29
            goto L2d
        L29:
            r4.P()
            goto L44
        L2d:
            if (r0 == 0) goto L31
            S.n r3 = S.n.f2860a
        L31:
            float r0 = w.AbstractC0942d.f7490b
            float r1 = w.AbstractC0942d.f7489a
            S.q r0 = androidx.compose.foundation.layout.b.p(r3, r0, r1)
            w.c r1 = w.C0941c.f7487e
            r0.n r2 = r0.C0834n.f6859k
            S.q r0 = S.a.b(r0, r2, r1)
            r.AbstractC0787c.a(r4, r0)
        L44:
            G.s0 r4 = r4.t()
            if (r4 == 0) goto L51
            w.a r0 = new w.a
            r0.<init>(r3, r5, r6)
            r4.f1552d = r0
        L51:
            return
    }
}
