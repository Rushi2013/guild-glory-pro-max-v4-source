package androidx.compose.foundation;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class IndicationModifierElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final q.C0735i f3419a;

    /* renamed from: b  reason: collision with root package name */
    public final n.O f3420b;

    public IndicationModifierElement(q.C0735i r1, n.O r2) {
            r0 = this;
            r0.<init>()
            r0.f3419a = r1
            r0.f3420b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.IndicationModifierElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.IndicationModifierElement r5 = (androidx.compose.foundation.IndicationModifierElement) r5
            q.i r1 = r5.f3419a
            q.i r3 = r4.f3419a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            n.O r1 = r4.f3420b
            n.O r5 = r5.f3420b
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            q.i r0 = r2.f3419a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            n.O r1 = r2.f3420b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    @Override // q0.S
    public final S.p k() {
            r3 = this;
            n.N r0 = new n.N
            n.O r1 = r3.f3420b
            q.i r2 = r3.f3419a
            q0.l r1 = r1.a(r2)
            r0.<init>()
            r0.f4959s = r1
            r0.w0(r1)
            return r0
    }

    @Override // q0.S
    public final void l(S.p r3) {
            r2 = this;
            n.N r3 = (n.N) r3
            n.O r0 = r2.f3420b
            q.i r1 = r2.f3419a
            q0.l r0 = r0.a(r1)
            q0.l r1 = r3.f4959s
            r3.x0(r1)
            r3.f4959s = r0
            r3.w0(r0)
            return
    }
}
