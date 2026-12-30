package o0;
/* renamed from: o0.L  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0536L {

    /* renamed from: a  reason: collision with root package name */
    public boolean f5238a;

    public static final void a(o0.AbstractC0536L r1, o0.AbstractC0537M r2) {
            r1.getClass()
            boolean r0 = r2 instanceof q0.T
            if (r0 == 0) goto Le
            q0.T r2 = (q0.T) r2
            boolean r1 = r1.f5238a
            r2.C(r1)
        Le:
            return
    }

    public static void d(o0.AbstractC0536L r2, o0.AbstractC0537M r3, int r4, int r5) {
            r2.getClass()
            long r4 = a.AbstractC0220a.d(r4, r5)
            a(r2, r3)
            long r0 = r3.f5243h
            long r4 = L0.h.c(r4, r0)
            r2 = 0
            r0 = 0
            r3.c0(r4, r2, r0)
            return
    }

    public static void e(o0.AbstractC0536L r2, o0.AbstractC0537M r3, long r4) {
            r2.getClass()
            a(r2, r3)
            long r0 = r3.f5243h
            long r4 = L0.h.c(r4, r0)
            r2 = 0
            r0 = 0
            r3.c0(r4, r0, r2)
            return
    }

    public static void f(o0.AbstractC0536L r6, o0.AbstractC0537M r7, int r8, int r9) {
            long r8 = a.AbstractC0220a.d(r8, r9)
            L0.k r0 = r6.b()
            L0.k r1 = L0.k.f1917d
            r2 = 0
            r3 = 0
            if (r0 == r1) goto L3a
            int r0 = r6.c()
            if (r0 != 0) goto L15
            goto L3a
        L15:
            int r0 = r6.c()
            int r1 = r7.f5239d
            int r0 = r0 - r1
            r1 = 32
            long r4 = r8 >> r1
            int r1 = (int) r4
            int r0 = r0 - r1
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r4
            int r8 = (int) r8
            long r8 = a.AbstractC0220a.d(r0, r8)
            a(r6, r7)
            long r0 = r7.f5243h
            long r8 = L0.h.c(r8, r0)
            r7.c0(r8, r2, r3)
            goto L46
        L3a:
            a(r6, r7)
            long r0 = r7.f5243h
            long r8 = L0.h.c(r8, r0)
            r7.c0(r8, r2, r3)
        L46:
            return
    }

    public static void g(o0.AbstractC0536L r6, o0.AbstractC0537M r7, int r8, int r9) {
            int r0 = o0.AbstractC0539O.f5248b
            o0.N r0 = o0.C0538N.f5244f
            long r8 = a.AbstractC0220a.d(r8, r9)
            L0.k r1 = r6.b()
            L0.k r2 = L0.k.f1917d
            r3 = 0
            if (r1 == r2) goto L3d
            int r1 = r6.c()
            if (r1 != 0) goto L18
            goto L3d
        L18:
            int r1 = r6.c()
            int r2 = r7.f5239d
            int r1 = r1 - r2
            r2 = 32
            long r4 = r8 >> r2
            int r2 = (int) r4
            int r1 = r1 - r2
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r4
            int r8 = (int) r8
            long r8 = a.AbstractC0220a.d(r1, r8)
            a(r6, r7)
            long r1 = r7.f5243h
            long r8 = L0.h.c(r8, r1)
            r7.c0(r8, r3, r0)
            goto L49
        L3d:
            a(r6, r7)
            long r1 = r7.f5243h
            long r8 = L0.h.c(r8, r1)
            r7.c0(r8, r3, r0)
        L49:
            return
    }

    public static void h(o0.AbstractC0536L r4, o0.AbstractC0537M r5, kotlin.jvm.functions.Function1 r6) {
            r4.getClass()
            r0 = 0
            long r0 = a.AbstractC0220a.d(r0, r0)
            a(r4, r5)
            long r2 = r5.f5243h
            long r0 = L0.h.c(r0, r2)
            r4 = 0
            r5.c0(r0, r4, r6)
            return
    }

    public abstract L0.k b();

    public abstract int c();
}
