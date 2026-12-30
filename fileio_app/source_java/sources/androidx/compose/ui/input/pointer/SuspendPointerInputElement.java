package androidx.compose.ui.input.pointer;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class SuspendPointerInputElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.Object f3571a;

    /* renamed from: b  reason: collision with root package name */
    public final java.lang.Object f3572b;

    /* renamed from: c  reason: collision with root package name */
    public final java.lang.Object[] f3573c;

    /* renamed from: d  reason: collision with root package name */
    public final kotlin.jvm.functions.Function2 f3574d;

    public SuspendPointerInputElement(java.lang.Object r2, w.Z r3, kotlin.jvm.functions.Function2 r4, int r5) {
            r1 = this;
            r5 = r5 & 2
            r0 = 0
            if (r5 == 0) goto L6
            r3 = r0
        L6:
            r1.<init>()
            r1.f3571a = r2
            r1.f3572b = r3
            r1.f3573c = r0
            r1.f3574d = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.input.pointer.SuspendPointerInputElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.input.pointer.SuspendPointerInputElement r5 = (androidx.compose.ui.input.pointer.SuspendPointerInputElement) r5
            java.lang.Object r1 = r5.f3571a
            java.lang.Object r3 = r4.f3571a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Object r1 = r4.f3572b
            java.lang.Object r3 = r5.f3572b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.Object[] r1 = r4.f3573c
            if (r1 == 0) goto L32
            java.lang.Object[] r3 = r5.f3573c
            if (r3 != 0) goto L2b
            return r2
        L2b:
            boolean r1 = java.util.Arrays.equals(r1, r3)
            if (r1 != 0) goto L37
            return r2
        L32:
            java.lang.Object[] r1 = r5.f3573c
            if (r1 == 0) goto L37
            return r2
        L37:
            kotlin.jvm.functions.Function2 r1 = r4.f3574d
            kotlin.jvm.functions.Function2 r5 = r5.f3574d
            if (r1 != r5) goto L3e
            goto L3f
        L3e:
            r0 = r2
        L3f:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            java.lang.Object r1 = r3.f3571a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            int r1 = r1 * 31
            java.lang.Object r2 = r3.f3572b
            if (r2 == 0) goto L16
            int r2 = r2.hashCode()
            goto L17
        L16:
            r2 = r0
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.Object[] r2 = r3.f3573c
            if (r2 == 0) goto L22
            int r0 = java.util.Arrays.hashCode(r2)
        L22:
            int r1 = r1 + r0
            int r1 = r1 * 31
            kotlin.jvm.functions.Function2 r0 = r3.f3574d
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r5 = this;
            k0.C r0 = new k0.C
            java.lang.Object[] r1 = r5.f3573c
            kotlin.jvm.functions.Function2 r2 = r5.f3574d
            java.lang.Object r3 = r5.f3571a
            java.lang.Object r4 = r5.f3572b
            r0.<init>(r3, r4, r1, r2)
            return r0
    }

    @Override // q0.S
    public final void l(S.p r5) {
            r4 = this;
            k0.C r5 = (k0.C0392C) r5
            java.lang.Object r0 = r5.f4410q
            java.lang.Object r1 = r4.f3571a
            boolean r0 = D1.i.a(r0, r1)
            r2 = 1
            r0 = r0 ^ r2
            r5.f4410q = r1
            java.lang.Object r1 = r5.f4411r
            java.lang.Object r3 = r4.f3572b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L19
            r0 = r2
        L19:
            r5.f4411r = r3
            java.lang.Object[] r1 = r5.f4412s
            java.lang.Object[] r3 = r4.f3573c
            if (r1 == 0) goto L24
            if (r3 != 0) goto L24
            r0 = r2
        L24:
            if (r1 != 0) goto L29
            if (r3 == 0) goto L29
            r0 = r2
        L29:
            if (r1 == 0) goto L34
            if (r3 == 0) goto L34
            boolean r1 = java.util.Arrays.equals(r3, r1)
            if (r1 != 0) goto L34
            goto L35
        L34:
            r2 = r0
        L35:
            r5.f4412s = r3
            if (r2 == 0) goto L3c
            r5.y0()
        L3c:
            kotlin.jvm.functions.Function2 r0 = r4.f3574d
            r5.f4413t = r0
            return
    }
}
