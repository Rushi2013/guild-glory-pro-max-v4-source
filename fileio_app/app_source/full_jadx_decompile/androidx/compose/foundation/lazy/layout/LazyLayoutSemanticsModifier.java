package androidx.compose.foundation.lazy.layout;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class LazyLayoutSemanticsModifier extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final J1.c f3479a;

    /* renamed from: b  reason: collision with root package name */
    public final s.C0876d f3480b;

    /* renamed from: c  reason: collision with root package name */
    public final p.EnumC0631N f3481c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f3482d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f3483e;

    public LazyLayoutSemanticsModifier(J1.c r1, s.C0876d r2, p.EnumC0631N r3, boolean r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f3479a = r1
            r0.f3480b = r2
            r0.f3481c = r3
            r0.f3482d = r4
            r0.f3483e = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifier
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifier r5 = (androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifier) r5
            J1.c r1 = r5.f3479a
            J1.c r3 = r4.f3479a
            if (r3 == r1) goto L13
            return r2
        L13:
            s.d r1 = r4.f3480b
            s.d r3 = r5.f3480b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            p.N r1 = r4.f3481c
            p.N r3 = r5.f3481c
            if (r1 == r3) goto L25
            return r2
        L25:
            boolean r1 = r4.f3482d
            boolean r3 = r5.f3482d
            if (r1 == r3) goto L2c
            return r2
        L2c:
            boolean r1 = r4.f3483e
            boolean r5 = r5.f3483e
            if (r1 == r5) goto L33
            return r2
        L33:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            J1.c r0 = r3.f3479a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            s.d r2 = r3.f3480b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            p.N r0 = r3.f3481c
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r3.f3482d
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            boolean r1 = r3.f3483e
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    @Override // q0.S
    public final S.p k() {
            r7 = this;
            t.F r6 = new t.F
            p.N r3 = r7.f3481c
            boolean r4 = r7.f3482d
            boolean r5 = r7.f3483e
            J1.c r1 = r7.f3479a
            s.d r2 = r7.f3480b
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return r6
    }

    @Override // q0.S
    public final void l(S.p r4) {
            r3 = this;
            t.F r4 = (t.C0898F) r4
            J1.c r0 = r3.f3479a
            r4.f7197q = r0
            s.d r0 = r3.f3480b
            r4.f7198r = r0
            p.N r0 = r4.f7199s
            p.N r1 = r3.f3481c
            if (r0 == r1) goto L15
            r4.f7199s = r1
            q0.AbstractC0754f.o(r4)
        L15:
            boolean r0 = r4.f7200t
            boolean r1 = r3.f3482d
            boolean r2 = r3.f3483e
            if (r0 != r1) goto L21
            boolean r0 = r4.f7201u
            if (r0 == r2) goto L2b
        L21:
            r4.f7200t = r1
            r4.f7201u = r2
            r4.w0()
            q0.AbstractC0754f.o(r4)
        L2b:
            return
    }
}
