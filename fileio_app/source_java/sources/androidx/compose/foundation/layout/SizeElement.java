package androidx.compose.foundation.layout;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class SizeElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final float f3468a;

    /* renamed from: b  reason: collision with root package name */
    public final float f3469b;

    /* renamed from: c  reason: collision with root package name */
    public final float f3470c;

    /* renamed from: d  reason: collision with root package name */
    public final float f3471d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f3472e;

    public /* synthetic */ SizeElement(float r9, float r10, float r11, float r12, int r13) {
            r8 = this;
            r0 = r13 & 1
            r1 = 2143289344(0x7fc00000, float:NaN)
            if (r0 == 0) goto L8
            r3 = r1
            goto L9
        L8:
            r3 = r9
        L9:
            r9 = r13 & 2
            if (r9 == 0) goto Lf
            r4 = r1
            goto L10
        Lf:
            r4 = r10
        L10:
            r9 = r13 & 4
            if (r9 == 0) goto L16
            r5 = r1
            goto L17
        L16:
            r5 = r11
        L17:
            r9 = r13 & 8
            if (r9 == 0) goto L1d
            r6 = r1
            goto L1e
        L1d:
            r6 = r12
        L1e:
            r7 = 1
            r2 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            return
    }

    public SizeElement(float r1, float r2, float r3, float r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f3468a = r1
            r0.f3469b = r2
            r0.f3470c = r3
            r0.f3471d = r4
            r0.f3472e = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.SizeElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.layout.SizeElement r5 = (androidx.compose.foundation.layout.SizeElement) r5
            float r1 = r5.f3468a
            float r3 = r4.f3468a
            boolean r1 = L0.e.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            float r1 = r4.f3469b
            float r3 = r5.f3469b
            boolean r1 = L0.e.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            float r1 = r4.f3470c
            float r3 = r5.f3470c
            boolean r1 = L0.e.a(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            float r1 = r4.f3471d
            float r3 = r5.f3471d
            boolean r1 = L0.e.a(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            boolean r1 = r4.f3472e
            boolean r5 = r5.f3472e
            if (r1 == r5) goto L3f
            return r2
        L3f:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f3468a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f3469b
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r3.f3470c
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r3.f3471d
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            boolean r1 = r3.f3472e
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            r.O r0 = new r.O
            r0.<init>()
            float r1 = r2.f3468a
            r0.f6455q = r1
            float r1 = r2.f3469b
            r0.f6456r = r1
            float r1 = r2.f3470c
            r0.f6457s = r1
            float r1 = r2.f3471d
            r0.f6458t = r1
            boolean r1 = r2.f3472e
            r0.f6459u = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            r.O r2 = (r.O) r2
            float r0 = r1.f3468a
            r2.f6455q = r0
            float r0 = r1.f3469b
            r2.f6456r = r0
            float r0 = r1.f3470c
            r2.f6457s = r0
            float r0 = r1.f3471d
            r2.f6458t = r0
            boolean r0 = r1.f3472e
            r2.f6459u = r0
            return
    }
}
