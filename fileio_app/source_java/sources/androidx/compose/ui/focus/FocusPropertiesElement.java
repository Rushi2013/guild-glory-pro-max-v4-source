package androidx.compose.ui.focus;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class FocusPropertiesElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final X.m f3539a;

    public FocusPropertiesElement(X.m r1) {
            r0 = this;
            r0.<init>()
            r0.f3539a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.focus.FocusPropertiesElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.focus.FocusPropertiesElement r4 = (androidx.compose.ui.focus.FocusPropertiesElement) r4
            X.m r1 = r3.f3539a
            X.m r4 = r4.f3539a
            boolean r4 = D1.i.a(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            X.i r0 = X.i.f3053f
            int r0 = r0.hashCode()
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            X.o r0 = new X.o
            r0.<init>()
            X.m r1 = r2.f3539a
            r0.f3072q = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            X.o r2 = (X.o) r2
            X.m r0 = r1.f3539a
            r2.f3072q = r0
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FocusPropertiesElement(scope="
            r0.<init>(r1)
            X.m r1 = r2.f3539a
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
