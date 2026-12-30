package androidx.compose.ui.layout;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class OnGloballyPositionedElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f3576a;

    public OnGloballyPositionedElement(kotlin.jvm.functions.Function1 r1) {
            r0 = this;
            r0.<init>()
            r0.f3576a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.layout.OnGloballyPositionedElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.layout.OnGloballyPositionedElement r4 = (androidx.compose.ui.layout.OnGloballyPositionedElement) r4
            kotlin.jvm.functions.Function1 r4 = r4.f3576a
            kotlin.jvm.functions.Function1 r1 = r3.f3576a
            if (r1 != r4) goto L13
            goto L14
        L13:
            r0 = r2
        L14:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            kotlin.jvm.functions.Function1 r0 = r1.f3576a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            o0.I r0 = new o0.I
            r0.<init>()
            kotlin.jvm.functions.Function1 r1 = r2.f3576a
            r0.f5234q = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            o0.I r2 = (o0.C0533I) r2
            kotlin.jvm.functions.Function1 r0 = r1.f3576a
            r2.f5234q = r0
            return
    }
}
