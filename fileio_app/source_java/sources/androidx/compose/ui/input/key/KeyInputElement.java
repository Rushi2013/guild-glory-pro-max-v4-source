package androidx.compose.ui.input.key;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class KeyInputElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f3568a;

    /* renamed from: b  reason: collision with root package name */
    public final D1.j f3569b;

    public KeyInputElement(kotlin.jvm.functions.Function1 r1, kotlin.jvm.functions.Function1 r2) {
            r0 = this;
            r0.<init>()
            r0.f3568a = r1
            D1.j r2 = (D1.j) r2
            r0.f3569b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.input.key.KeyInputElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.input.key.KeyInputElement r5 = (androidx.compose.ui.input.key.KeyInputElement) r5
            kotlin.jvm.functions.Function1 r1 = r5.f3568a
            kotlin.jvm.functions.Function1 r3 = r4.f3568a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            D1.j r1 = r4.f3569b
            D1.j r5 = r5.f3569b
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            kotlin.jvm.functions.Function1 r1 = r3.f3568a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            D1.j r2 = r3.f3569b
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r0 = r2.hashCode()
        L16:
            int r1 = r1 + r0
            return r1
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            i0.e r0 = new i0.e
            r0.<init>()
            kotlin.jvm.functions.Function1 r1 = r2.f3568a
            r0.f4213q = r1
            D1.j r1 = r2.f3569b
            r0.f4214r = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            i0.e r2 = (i0.e) r2
            kotlin.jvm.functions.Function1 r0 = r1.f3568a
            r2.f4213q = r0
            D1.j r0 = r1.f3569b
            r2.f4214r = r0
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "KeyInputElement(onKeyEvent="
            r0.<init>(r1)
            kotlin.jvm.functions.Function1 r1 = r2.f3568a
            r0.append(r1)
            java.lang.String r1 = ", onPreKeyEvent="
            r0.append(r1)
            D1.j r1 = r2.f3569b
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
