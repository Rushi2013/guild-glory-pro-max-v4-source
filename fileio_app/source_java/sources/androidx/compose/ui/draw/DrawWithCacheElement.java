package androidx.compose.ui.draw;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class DrawWithCacheElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f3524a;

    public DrawWithCacheElement(kotlin.jvm.functions.Function1 r1) {
            r0 = this;
            r0.<init>()
            r0.f3524a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.draw.DrawWithCacheElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.draw.DrawWithCacheElement r4 = (androidx.compose.ui.draw.DrawWithCacheElement) r4
            kotlin.jvm.functions.Function1 r1 = r3.f3524a
            kotlin.jvm.functions.Function1 r4 = r4.f3524a
            boolean r4 = D1.i.a(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            kotlin.jvm.functions.Function1 r0 = r1.f3524a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r3 = this;
            W.b r0 = new W.b
            W.c r1 = new W.c
            r1.<init>()
            W.g r2 = W.g.f3015d
            r1.f3011d = r2
            kotlin.jvm.functions.Function1 r2 = r3.f3524a
            r0.<init>(r1, r2)
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            W.b r2 = (W.b) r2
            kotlin.jvm.functions.Function1 r0 = r1.f3524a
            r2.f3010t = r0
            r2.w0()
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DrawWithCacheElement(onBuildDrawCache="
            r0.<init>(r1)
            kotlin.jvm.functions.Function1 r1 = r2.f3524a
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
