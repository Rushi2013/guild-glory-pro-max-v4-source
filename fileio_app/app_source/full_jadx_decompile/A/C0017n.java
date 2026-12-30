package A;
/* renamed from: A.n  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0017n implements O0.E {

    /* renamed from: a  reason: collision with root package name */
    public final S.d f172a;

    /* renamed from: b  reason: collision with root package name */
    public final A.InterfaceC0018o f173b;

    /* renamed from: c  reason: collision with root package name */
    public long f174c;

    public C0017n(S.d r1, A.InterfaceC0018o r2) {
            r0 = this;
            r0.<init>()
            r0.f172a = r1
            r0.f173b = r2
            r1 = 0
            r0.f174c = r1
            return
    }

    @Override // O0.E
    public final long a(L0.i r7, long r8, L0.k r10, long r11) {
            r6 = this;
            A.o r8 = r6.f173b
            long r8 = r8.a()
            boolean r0 = Y.d.b0(r8)
            if (r0 == 0) goto Ld
            goto Lf
        Ld:
            long r8 = r6.f174c
        Lf:
            r6.f174c = r8
            S.d r0 = r6.f172a
            r3 = 0
            r1 = r11
            r5 = r10
            long r10 = r0.a(r1, r3, r5)
            int r12 = r7.f1912a
            int r7 = r7.f1913b
            long r0 = a.AbstractC0220a.d(r12, r7)
            long r7 = a.AbstractC0220a.K(r8)
            long r7 = L0.h.c(r0, r7)
            long r7 = L0.h.c(r7, r10)
            return r7
    }
}
