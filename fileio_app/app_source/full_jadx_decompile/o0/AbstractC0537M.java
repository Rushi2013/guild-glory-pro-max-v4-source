package o0;
/* renamed from: o0.M  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0537M {

    /* renamed from: d  reason: collision with root package name */
    public int f5239d;

    /* renamed from: e  reason: collision with root package name */
    public int f5240e;

    /* renamed from: f  reason: collision with root package name */
    public long f5241f;

    /* renamed from: g  reason: collision with root package name */
    public long f5242g;

    /* renamed from: h  reason: collision with root package name */
    public long f5243h;

    public AbstractC0537M() {
            r2 = this;
            r2.<init>()
            r0 = 0
            long r0 = i0.c.c(r0, r0)
            r2.f5241f = r0
            long r0 = o0.AbstractC0539O.f5247a
            r2.f5242g = r0
            r0 = 0
            r2.f5243h = r0
            return
    }

    public final int Z() {
            r3 = this;
            long r0 = r3.f5241f
            r2 = 32
            long r0 = r0 >> r2
            int r0 = (int) r0
            return r0
    }

    public final void a0() {
            r9 = this;
            long r0 = r9.f5241f
            r2 = 32
            long r0 = r0 >> r2
            int r0 = (int) r0
            long r3 = r9.f5242g
            int r1 = L0.a.j(r3)
            long r3 = r9.f5242g
            int r3 = L0.a.h(r3)
            int r0 = a.AbstractC0220a.u(r0, r1, r3)
            r9.f5239d = r0
            long r0 = r9.f5241f
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r3
            int r0 = (int) r0
            long r5 = r9.f5242g
            int r1 = L0.a.i(r5)
            long r5 = r9.f5242g
            int r5 = L0.a.g(r5)
            int r0 = a.AbstractC0220a.u(r0, r1, r5)
            r9.f5240e = r0
            int r1 = r9.f5239d
            long r5 = r9.f5241f
            long r7 = r5 >> r2
            int r2 = (int) r7
            int r1 = r1 - r2
            int r1 = r1 / 2
            long r2 = r5 & r3
            int r2 = (int) r2
            int r0 = r0 - r2
            int r0 = r0 / 2
            long r0 = a.AbstractC0220a.d(r1, r0)
            r9.f5243h = r0
            return
    }

    public abstract void c0(long r1, float r3, kotlin.jvm.functions.Function1 r4);

    public final void g0(long r3) {
            r2 = this;
            long r0 = r2.f5241f
            boolean r0 = L0.j.a(r0, r3)
            if (r0 != 0) goto Ld
            r2.f5241f = r3
            r2.a0()
        Ld:
            return
    }

    public final void h0(long r3) {
            r2 = this;
            long r0 = r2.f5242g
            boolean r0 = L0.a.b(r0, r3)
            if (r0 != 0) goto Ld
            r2.f5242g = r3
            r2.a0()
        Ld:
            return
    }

    public java.lang.Object t() {
            r1 = this;
            r0 = 0
            return r0
    }
}
