package androidx.compose.foundation.text.input.internal;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class LegacyAdaptingPlatformTextInputModifier extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final y.C0981f f3502a;

    /* renamed from: b  reason: collision with root package name */
    public final w.Q f3503b;

    /* renamed from: c  reason: collision with root package name */
    public final A.b0 f3504c;

    public LegacyAdaptingPlatformTextInputModifier(y.C0981f r1, w.Q r2, A.b0 r3) {
            r0 = this;
            r0.<init>()
            r0.f3502a = r1
            r0.f3503b = r2
            r0.f3504c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifier
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifier r5 = (androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifier) r5
            y.f r1 = r5.f3502a
            y.f r3 = r4.f3502a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            w.Q r1 = r4.f3503b
            w.Q r3 = r5.f3503b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            A.b0 r1 = r4.f3504c
            A.b0 r5 = r5.f3504c
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            y.f r0 = r2.f3502a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            w.Q r1 = r2.f3503b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            A.b0 r0 = r2.f3504c
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r4 = this;
            y.u r0 = new y.u
            A.b0 r1 = r4.f3504c
            w.Q r2 = r4.f3503b
            y.f r3 = r4.f3502a
            r0.<init>(r3, r2, r1)
            return r0
    }

    @Override // q0.S
    public final void l(S.p r3) {
            r2 = this;
            y.u r3 = (y.u) r3
            boolean r0 = r3.f2873p
            if (r0 == 0) goto L10
            y.f r0 = r3.f7954q
            r0.f()
            y.f r0 = r3.f7954q
            r0.k(r3)
        L10:
            y.f r0 = r2.f3502a
            r3.f7954q = r0
            boolean r1 = r3.f2873p
            if (r1 == 0) goto L27
            y.u r1 = r0.f7932a
            if (r1 != 0) goto L1f
            r0.f7932a = r3
            goto L27
        L1f:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Expected textInputModifierNode to be null"
            r3.<init>(r0)
            throw r3
        L27:
            w.Q r0 = r2.f3503b
            r3.f7955r = r0
            A.b0 r0 = r2.f3504c
            r3.f7956s = r0
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LegacyAdaptingPlatformTextInputModifier(serviceAdapter="
            r0.<init>(r1)
            y.f r1 = r2.f3502a
            r0.append(r1)
            java.lang.String r1 = ", legacyTextFieldState="
            r0.append(r1)
            w.Q r1 = r2.f3503b
            r0.append(r1)
            java.lang.String r1 = ", textFieldSelectionManager="
            r0.append(r1)
            A.b0 r1 = r2.f3504c
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
