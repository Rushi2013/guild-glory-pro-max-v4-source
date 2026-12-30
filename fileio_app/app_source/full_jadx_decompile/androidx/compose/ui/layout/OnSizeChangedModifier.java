package androidx.compose.ui.layout;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class OnSizeChangedModifier extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f3577a;

    public OnSizeChangedModifier(kotlin.jvm.functions.Function1 r1) {
            r0 = this;
            r0.<init>()
            r0.f3577a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.layout.OnSizeChangedModifier
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.layout.OnSizeChangedModifier r4 = (androidx.compose.ui.layout.OnSizeChangedModifier) r4
            kotlin.jvm.functions.Function1 r4 = r4.f3577a
            kotlin.jvm.functions.Function1 r1 = r3.f3577a
            if (r1 != r4) goto L13
            goto L14
        L13:
            r0 = r2
        L14:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            kotlin.jvm.functions.Function1 r0 = r1.f3577a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r3 = this;
            o0.J r0 = new o0.J
            r0.<init>()
            kotlin.jvm.functions.Function1 r1 = r3.f3577a
            r0.f5235q = r1
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            long r1 = i0.c.c(r1, r1)
            r0.f5236r = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r3) {
            r2 = this;
            o0.J r3 = (o0.C0534J) r3
            kotlin.jvm.functions.Function1 r0 = r2.f3577a
            r3.f5235q = r0
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            long r0 = i0.c.c(r0, r0)
            r3.f5236r = r0
            return
    }
}
