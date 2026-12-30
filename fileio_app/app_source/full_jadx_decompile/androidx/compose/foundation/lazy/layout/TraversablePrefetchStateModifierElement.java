package androidx.compose.foundation.lazy.layout;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class TraversablePrefetchStateModifierElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final t.C0893A f3484a;

    public TraversablePrefetchStateModifierElement(t.C0893A r1) {
            r0 = this;
            r0.<init>()
            r0.f3484a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.foundation.lazy.layout.TraversablePrefetchStateModifierElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.lazy.layout.TraversablePrefetchStateModifierElement r4 = (androidx.compose.foundation.lazy.layout.TraversablePrefetchStateModifierElement) r4
            t.A r1 = r3.f3484a
            t.A r4 = r4.f3484a
            boolean r4 = D1.i.a(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            t.A r0 = r1.f3484a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            t.N r0 = new t.N
            r0.<init>()
            t.A r1 = r2.f3484a
            r0.f7224q = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            t.N r2 = (t.N) r2
            t.A r0 = r1.f3484a
            r2.f7224q = r0
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TraversablePrefetchStateModifierElement(prefetchState="
            r0.<init>(r1)
            t.A r1 = r2.f3484a
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
