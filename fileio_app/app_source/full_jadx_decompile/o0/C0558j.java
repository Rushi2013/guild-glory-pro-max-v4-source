package o0;
/* renamed from: o0.j  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0558j implements o0.InterfaceC0528D {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5272d;

    /* renamed from: e  reason: collision with root package name */
    public final o0.InterfaceC0528D f5273e;

    /* renamed from: f  reason: collision with root package name */
    public final int f5274f;

    /* renamed from: g  reason: collision with root package name */
    public final int f5275g;

    public /* synthetic */ C0558j(o0.InterfaceC0528D r1, int r2, int r3, int r4) {
            r0 = this;
            r0.f5272d = r4
            r0.f5273e = r1
            r0.f5274f = r2
            r0.f5275g = r3
            r0.<init>()
            return
    }

    @Override // o0.InterfaceC0528D
    public final int N(int r2) {
            r1 = this;
            int r0 = r1.f5272d
            switch(r0) {
                case 0: goto L13;
                case 1: goto Lc;
                default: goto L5;
            }
        L5:
            o0.D r0 = r1.f5273e
            int r2 = r0.N(r2)
            return r2
        Lc:
            o0.D r0 = r1.f5273e
            int r2 = r0.N(r2)
            return r2
        L13:
            o0.D r0 = r1.f5273e
            int r2 = r0.N(r2)
            return r2
    }

    @Override // o0.InterfaceC0528D
    public final int Q(int r2) {
            r1 = this;
            int r0 = r1.f5272d
            switch(r0) {
                case 0: goto L13;
                case 1: goto Lc;
                default: goto L5;
            }
        L5:
            o0.D r0 = r1.f5273e
            int r2 = r0.Q(r2)
            return r2
        Lc:
            o0.D r0 = r1.f5273e
            int r2 = r0.Q(r2)
            return r2
        L13:
            o0.D r0 = r1.f5273e
            int r2 = r0.Q(r2)
            return r2
    }

    @Override // o0.InterfaceC0528D
    public final int R(int r2) {
            r1 = this;
            int r0 = r1.f5272d
            switch(r0) {
                case 0: goto L13;
                case 1: goto Lc;
                default: goto L5;
            }
        L5:
            o0.D r0 = r1.f5273e
            int r2 = r0.R(r2)
            return r2
        Lc:
            o0.D r0 = r1.f5273e
            int r2 = r0.R(r2)
            return r2
        L13:
            o0.D r0 = r1.f5273e
            int r2 = r0.R(r2)
            return r2
    }

    @Override // o0.InterfaceC0528D
    public final o0.AbstractC0537M a(long r7) {
            r6 = this;
            int r0 = r6.f5272d
            switch(r0) {
                case 0: goto Lad;
                case 1: goto L59;
                default: goto L5;
            }
        L5:
            int r0 = r6.f5275g
            r1 = 1
            r2 = 32767(0x7fff, float:4.5916E-41)
            r3 = 2
            int r4 = r6.f5274f
            o0.D r5 = r6.f5273e
            if (r0 != r1) goto L35
            if (r4 != r3) goto L1c
            int r0 = L0.a.g(r7)
            int r0 = r5.Q(r0)
            goto L24
        L1c:
            int r0 = L0.a.g(r7)
            int r0 = r5.N(r0)
        L24:
            boolean r1 = L0.a.c(r7)
            if (r1 == 0) goto L2e
            int r2 = L0.a.g(r7)
        L2e:
            o0.k r7 = new o0.k
            r8 = 2
            r7.<init>(r0, r2, r8)
            goto L58
        L35:
            if (r4 != r3) goto L40
            int r0 = L0.a.h(r7)
            int r0 = r5.c(r0)
            goto L48
        L40:
            int r0 = L0.a.h(r7)
            int r0 = r5.R(r0)
        L48:
            boolean r1 = L0.a.d(r7)
            if (r1 == 0) goto L52
            int r2 = L0.a.h(r7)
        L52:
            o0.k r7 = new o0.k
            r8 = 2
            r7.<init>(r2, r0, r8)
        L58:
            return r7
        L59:
            int r0 = r6.f5275g
            r1 = 1
            r2 = 32767(0x7fff, float:4.5916E-41)
            r3 = 2
            int r4 = r6.f5274f
            o0.D r5 = r6.f5273e
            if (r0 != r1) goto L89
            if (r4 != r3) goto L70
            int r0 = L0.a.g(r7)
            int r0 = r5.Q(r0)
            goto L78
        L70:
            int r0 = L0.a.g(r7)
            int r0 = r5.N(r0)
        L78:
            boolean r1 = L0.a.c(r7)
            if (r1 == 0) goto L82
            int r2 = L0.a.g(r7)
        L82:
            o0.k r7 = new o0.k
            r8 = 1
            r7.<init>(r0, r2, r8)
            goto Lac
        L89:
            if (r4 != r3) goto L94
            int r0 = L0.a.h(r7)
            int r0 = r5.c(r0)
            goto L9c
        L94:
            int r0 = L0.a.h(r7)
            int r0 = r5.R(r0)
        L9c:
            boolean r1 = L0.a.d(r7)
            if (r1 == 0) goto La6
            int r2 = L0.a.h(r7)
        La6:
            o0.k r7 = new o0.k
            r8 = 1
            r7.<init>(r2, r0, r8)
        Lac:
            return r7
        Lad:
            int r0 = r6.f5275g
            r1 = 1
            r2 = 32767(0x7fff, float:4.5916E-41)
            r3 = 2
            int r4 = r6.f5274f
            o0.D r5 = r6.f5273e
            if (r0 != r1) goto Ldd
            if (r4 != r3) goto Lc4
            int r0 = L0.a.g(r7)
            int r0 = r5.Q(r0)
            goto Lcc
        Lc4:
            int r0 = L0.a.g(r7)
            int r0 = r5.N(r0)
        Lcc:
            boolean r1 = L0.a.c(r7)
            if (r1 == 0) goto Ld6
            int r2 = L0.a.g(r7)
        Ld6:
            o0.k r7 = new o0.k
            r8 = 0
            r7.<init>(r0, r2, r8)
            goto L100
        Ldd:
            if (r4 != r3) goto Le8
            int r0 = L0.a.h(r7)
            int r0 = r5.c(r0)
            goto Lf0
        Le8:
            int r0 = L0.a.h(r7)
            int r0 = r5.R(r0)
        Lf0:
            boolean r1 = L0.a.d(r7)
            if (r1 == 0) goto Lfa
            int r2 = L0.a.h(r7)
        Lfa:
            o0.k r7 = new o0.k
            r8 = 0
            r7.<init>(r2, r0, r8)
        L100:
            return r7
    }

    @Override // o0.InterfaceC0528D
    public final int c(int r2) {
            r1 = this;
            int r0 = r1.f5272d
            switch(r0) {
                case 0: goto L13;
                case 1: goto Lc;
                default: goto L5;
            }
        L5:
            o0.D r0 = r1.f5273e
            int r2 = r0.c(r2)
            return r2
        Lc:
            o0.D r0 = r1.f5273e
            int r2 = r0.c(r2)
            return r2
        L13:
            o0.D r0 = r1.f5273e
            int r2 = r0.c(r2)
            return r2
    }

    @Override // o0.InterfaceC0528D
    public final java.lang.Object t() {
            r1 = this;
            int r0 = r1.f5272d
            switch(r0) {
                case 0: goto L13;
                case 1: goto Lc;
                default: goto L5;
            }
        L5:
            o0.D r0 = r1.f5273e
            java.lang.Object r0 = r0.t()
            return r0
        Lc:
            o0.D r0 = r1.f5273e
            java.lang.Object r0 = r0.t()
            return r0
        L13:
            o0.D r0 = r1.f5273e
            java.lang.Object r0 = r0.t()
            return r0
    }
}
