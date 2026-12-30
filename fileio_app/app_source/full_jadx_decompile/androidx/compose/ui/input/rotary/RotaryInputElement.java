package androidx.compose.ui.input.rotary;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class RotaryInputElement extends q0.S {
    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.input.rotary.RotaryInputElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.input.rotary.RotaryInputElement r4 = (androidx.compose.ui.input.rotary.RotaryInputElement) r4
            r4.getClass()
            r0.n r4 = r0.C0834n.f6856h
            boolean r4 = r4.equals(r4)
            if (r4 != 0) goto L18
            return r2
        L18:
            r4 = 0
            boolean r4 = D1.i.a(r4, r4)
            if (r4 != 0) goto L20
            return r2
        L20:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            r0.n r0 = r0.C0834n.f6856h
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            m0.a r0 = new m0.a
            r0.<init>()
            r0.n r1 = r0.C0834n.f6856h
            r0.f4933q = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            m0.a r2 = (m0.C0476a) r2
            r0.n r0 = r0.C0834n.f6856h
            r2.f4933q = r0
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RotaryInputElement(onRotaryScrollEvent="
            r0.<init>(r1)
            r0.n r1 = r0.C0834n.f6856h
            r0.append(r1)
            java.lang.String r1 = ", onPreRotaryScrollEvent=null)"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
