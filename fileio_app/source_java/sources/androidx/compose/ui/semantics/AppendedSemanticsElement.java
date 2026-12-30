package androidx.compose.ui.semantics;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class AppendedSemanticsElement extends q0.S implements S.o {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3585a;

    /* renamed from: b  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f3586b;

    public AppendedSemanticsElement(kotlin.jvm.functions.Function1 r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f3585a = r2
            r0.f3586b = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.semantics.AppendedSemanticsElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.semantics.AppendedSemanticsElement r5 = (androidx.compose.ui.semantics.AppendedSemanticsElement) r5
            boolean r1 = r5.f3585a
            boolean r3 = r4.f3585a
            if (r3 == r1) goto L13
            return r2
        L13:
            kotlin.jvm.functions.Function1 r1 = r4.f3586b
            kotlin.jvm.functions.Function1 r5 = r5.f3586b
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            boolean r0 = r2.f3585a
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            kotlin.jvm.functions.Function1 r1 = r2.f3586b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            x0.c r0 = new x0.c
            r0.<init>()
            boolean r1 = r2.f3585a
            r0.f7789q = r1
            kotlin.jvm.functions.Function1 r1 = r2.f3586b
            r0.f7790r = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            x0.c r2 = (x0.c) r2
            boolean r0 = r1.f3585a
            r2.f7789q = r0
            kotlin.jvm.functions.Function1 r0 = r1.f3586b
            r2.f7790r = r0
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AppendedSemanticsElement(mergeDescendants="
            r0.<init>(r1)
            boolean r1 = r2.f3585a
            r0.append(r1)
            java.lang.String r1 = ", properties="
            r0.append(r1)
            kotlin.jvm.functions.Function1 r1 = r2.f3586b
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
