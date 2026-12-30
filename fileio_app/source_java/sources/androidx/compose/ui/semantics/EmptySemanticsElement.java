package androidx.compose.ui.semantics;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class EmptySemanticsElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final x0.d f3587a;

    public EmptySemanticsElement(x0.d r1) {
            r0 = this;
            r0.<init>()
            r0.f3587a = r1
            return
    }

    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            if (r1 != r0) goto L4
            r1 = 1
            goto L5
        L4:
            r1 = 0
        L5:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            int r0 = java.lang.System.identityHashCode(r1)
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r1 = this;
            x0.d r0 = r1.f3587a
            return r0
    }

    @Override // q0.S
    public final /* bridge */ /* synthetic */ void l(S.p r1) {
            r0 = this;
            x0.d r1 = (x0.d) r1
            return
    }
}
