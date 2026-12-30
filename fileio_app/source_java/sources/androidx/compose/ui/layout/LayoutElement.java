package androidx.compose.ui.layout;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class LayoutElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final kotlin.jvm.functions.Function3 f3575a;

    public LayoutElement(kotlin.jvm.functions.Function3 r1) {
            r0 = this;
            r0.<init>()
            r0.f3575a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.layout.LayoutElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.layout.LayoutElement r4 = (androidx.compose.ui.layout.LayoutElement) r4
            kotlin.jvm.functions.Function3 r1 = r3.f3575a
            kotlin.jvm.functions.Function3 r4 = r4.f3575a
            boolean r4 = D1.i.a(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            kotlin.jvm.functions.Function3 r0 = r1.f3575a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            o0.r r0 = new o0.r
            r0.<init>()
            kotlin.jvm.functions.Function3 r1 = r2.f3575a
            r0.f5283q = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            o0.r r2 = (o0.C0566r) r2
            kotlin.jvm.functions.Function3 r0 = r1.f3575a
            r2.f5283q = r0
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LayoutElement(measure="
            r0.<init>(r1)
            kotlin.jvm.functions.Function3 r1 = r2.f3575a
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
