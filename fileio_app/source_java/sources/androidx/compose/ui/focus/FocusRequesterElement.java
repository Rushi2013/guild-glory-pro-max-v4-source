package androidx.compose.ui.focus;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class FocusRequesterElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final X.p f3540a;

    public FocusRequesterElement(X.p r1) {
            r0 = this;
            r0.<init>()
            r0.f3540a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.focus.FocusRequesterElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.focus.FocusRequesterElement r4 = (androidx.compose.ui.focus.FocusRequesterElement) r4
            X.p r1 = r3.f3540a
            X.p r4 = r4.f3540a
            boolean r4 = D1.i.a(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            X.p r0 = r1.f3540a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            X.r r0 = new X.r
            r0.<init>()
            X.p r1 = r2.f3540a
            r0.f3076q = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            X.r r2 = (X.r) r2
            X.p r0 = r2.f3076q
            I.d r0 = r0.f3075a
            r0.m(r2)
            X.p r0 = r1.f3540a
            r2.f3076q = r0
            I.d r0 = r0.f3075a
            r0.b(r2)
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FocusRequesterElement(focusRequester="
            r0.<init>(r1)
            X.p r1 = r2.f3540a
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
