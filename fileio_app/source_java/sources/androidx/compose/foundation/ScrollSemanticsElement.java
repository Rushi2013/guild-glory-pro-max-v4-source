package androidx.compose.foundation;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class ScrollSemanticsElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final n.o0 f3431a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f3432b;

    /* renamed from: c  reason: collision with root package name */
    public final p.C0657m f3433c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f3434d;

    public ScrollSemanticsElement(n.o0 r1, boolean r2, p.C0657m r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f3431a = r1
            r0.f3432b = r2
            r0.f3433c = r3
            r0.f3434d = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.ScrollSemanticsElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.ScrollSemanticsElement r5 = (androidx.compose.foundation.ScrollSemanticsElement) r5
            n.o0 r1 = r5.f3431a
            n.o0 r3 = r4.f3431a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            boolean r1 = r4.f3432b
            boolean r3 = r5.f3432b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            p.m r1 = r4.f3433c
            p.m r3 = r5.f3433c
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            boolean r1 = r4.f3434d
            boolean r5 = r5.f3434d
            if (r1 == r5) goto L30
            return r2
        L30:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            n.o0 r0 = r3.f3431a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f3432b
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            p.m r2 = r3.f3433c
            if (r2 != 0) goto L15
            r2 = 0
            goto L19
        L15:
            int r2 = r2.hashCode()
        L19:
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r3.f3434d
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            r1 = 1
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            n.l0 r0 = new n.l0
            r0.<init>()
            n.o0 r1 = r2.f3431a
            r0.f5055q = r1
            boolean r1 = r2.f3432b
            r0.f5056r = r1
            r1 = 1
            r0.f5057s = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            n.l0 r2 = (n.l0) r2
            n.o0 r0 = r1.f3431a
            r2.f5055q = r0
            boolean r0 = r1.f3432b
            r2.f5056r = r0
            r0 = 1
            r2.f5057s = r0
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ScrollSemanticsElement(state="
            r0.<init>(r1)
            n.o0 r1 = r2.f3431a
            r0.append(r1)
            java.lang.String r1 = ", reverseScrolling="
            r0.append(r1)
            boolean r1 = r2.f3432b
            r0.append(r1)
            java.lang.String r1 = ", flingBehavior="
            r0.append(r1)
            p.m r1 = r2.f3433c
            r0.append(r1)
            java.lang.String r1 = ", isScrollable="
            r0.append(r1)
            boolean r1 = r2.f3434d
            r0.append(r1)
            java.lang.String r1 = ", isVertical=true)"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
