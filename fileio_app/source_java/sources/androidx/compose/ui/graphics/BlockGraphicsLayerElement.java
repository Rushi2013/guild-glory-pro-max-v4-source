package androidx.compose.ui.graphics;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class BlockGraphicsLayerElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f3551a;

    public BlockGraphicsLayerElement(kotlin.jvm.functions.Function1 r1) {
            r0 = this;
            r0.<init>()
            r0.f3551a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.graphics.BlockGraphicsLayerElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.graphics.BlockGraphicsLayerElement r4 = (androidx.compose.ui.graphics.BlockGraphicsLayerElement) r4
            kotlin.jvm.functions.Function1 r1 = r3.f3551a
            kotlin.jvm.functions.Function1 r4 = r4.f3551a
            boolean r4 = D1.i.a(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            kotlin.jvm.functions.Function1 r0 = r1.f3551a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            Z.n r0 = new Z.n
            kotlin.jvm.functions.Function1 r1 = r2.f3551a
            r0.<init>(r1)
            return r0
    }

    @Override // q0.S
    public final void l(S.p r3) {
            r2 = this;
            Z.n r3 = (Z.C0213n) r3
            kotlin.jvm.functions.Function1 r0 = r2.f3551a
            r3.f3279q = r0
            r0 = 2
            q0.Z r0 = q0.AbstractC0754f.r(r3, r0)
            q0.Z r0 = r0.f6265p
            if (r0 == 0) goto L15
            kotlin.jvm.functions.Function1 r3 = r3.f3279q
            r1 = 1
            r0.d1(r3, r1)
        L15:
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BlockGraphicsLayerElement(block="
            r0.<init>(r1)
            kotlin.jvm.functions.Function1 r1 = r2.f3551a
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
