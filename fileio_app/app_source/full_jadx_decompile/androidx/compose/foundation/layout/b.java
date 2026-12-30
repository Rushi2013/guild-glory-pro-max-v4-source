package androidx.compose.foundation.layout;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static final androidx.compose.foundation.layout.FillElement f3476a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final androidx.compose.foundation.layout.FillElement f3477b = null;

    static {
            androidx.compose.foundation.layout.FillElement r0 = new androidx.compose.foundation.layout.FillElement
            r1 = 2
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r2, r1)
            androidx.compose.foundation.layout.b.f3476a = r0
            androidx.compose.foundation.layout.FillElement r0 = new androidx.compose.foundation.layout.FillElement
            r1 = 3
            r0.<init>(r2, r1)
            androidx.compose.foundation.layout.b.f3477b = r0
            return
    }

    public static final r.H a(float r1, float r2, float r3, float r4) {
            r.H r0 = new r.H
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static r.H b(float r4) {
            r0 = 0
            float r1 = (float) r0
            float r2 = (float) r0
            float r0 = (float) r0
            r.H r3 = new r.H
            r3.<init>(r1, r2, r0, r4)
            return r3
    }

    public static final S.q c(float r1, float r2) {
            androidx.compose.foundation.layout.UnspecifiedConstraintsElement r0 = new androidx.compose.foundation.layout.UnspecifiedConstraintsElement
            r0.<init>(r1, r2)
            return r0
    }

    public static S.q d(float r2) {
            androidx.compose.foundation.layout.UnspecifiedConstraintsElement r0 = new androidx.compose.foundation.layout.UnspecifiedConstraintsElement
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.<init>(r2, r1)
            return r0
    }

    public static S.q e(S.q r1) {
            androidx.compose.foundation.layout.FillElement r0 = androidx.compose.foundation.layout.b.f3476a
            S.q r1 = r1.i(r0)
            return r1
    }

    public static final S.q f(S.q r7, float r8) {
            androidx.compose.foundation.layout.SizeElement r6 = new androidx.compose.foundation.layout.SizeElement
            r1 = 0
            r3 = 0
            r5 = 5
            r0 = r6
            r2 = r8
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            S.q r7 = r7.i(r6)
            return r7
    }

    public static final S.q g(float r7, float r8) {
            androidx.compose.foundation.layout.SizeElement r6 = new androidx.compose.foundation.layout.SizeElement
            r1 = 0
            r3 = 0
            r5 = 5
            r0 = r6
            r2 = r7
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r6
    }

    public static final S.q h(S.q r4, r.H r5) {
            androidx.compose.foundation.layout.PaddingValuesElement r0 = new androidx.compose.foundation.layout.PaddingValuesElement
            r.l r1 = new r.l
            r2 = 1
            r3 = 6
            r1.<init>(r2, r3)
            r0.<init>(r5, r1)
            S.q r4 = r4.i(r0)
            return r4
    }

    public static final S.q i(S.q r7, float r8) {
            androidx.compose.foundation.layout.PaddingElement r6 = new androidx.compose.foundation.layout.PaddingElement
            r.l r5 = new r.l
            r0 = 1
            r1 = 5
            r5.<init>(r0, r1)
            r0 = r6
            r1 = r8
            r2 = r8
            r3 = r8
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            S.q r7 = r7.i(r6)
            return r7
    }

    public static final S.q j(S.q r7, float r8, float r9) {
            androidx.compose.foundation.layout.PaddingElement r6 = new androidx.compose.foundation.layout.PaddingElement
            r.l r5 = new r.l
            r0 = 1
            r1 = 4
            r5.<init>(r0, r1)
            r0 = r6
            r1 = r8
            r2 = r9
            r3 = r8
            r4 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            S.q r7 = r7.i(r6)
            return r7
    }

    public static S.q k(S.q r2, float r3, float r4, int r5) {
            r0 = r5 & 1
            r1 = 0
            if (r0 == 0) goto L6
            float r3 = (float) r1
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lb
            float r4 = (float) r1
        Lb:
            S.q r2 = j(r2, r3, r4)
            return r2
    }

    public static final S.q l(S.q r7, float r8, float r9, float r10, float r11) {
            androidx.compose.foundation.layout.PaddingElement r6 = new androidx.compose.foundation.layout.PaddingElement
            r.l r5 = new r.l
            r0 = 1
            r1 = 3
            r5.<init>(r0, r1)
            r0 = r6
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            S.q r7 = r7.i(r6)
            return r7
    }

    public static S.q m(S.q r2, float r3, float r4, float r5, float r6, int r7) {
            r0 = r7 & 1
            r1 = 0
            if (r0 == 0) goto L6
            float r3 = (float) r1
        L6:
            r0 = r7 & 2
            if (r0 == 0) goto Lb
            float r4 = (float) r1
        Lb:
            r0 = r7 & 4
            if (r0 == 0) goto L10
            float r5 = (float) r1
        L10:
            r7 = r7 & 8
            if (r7 == 0) goto L15
            float r6 = (float) r1
        L15:
            S.q r2 = l(r2, r3, r4, r5, r6)
            return r2
    }

    public static S.q n(S.q r8, float r9, float r10, float r11, float r12, int r13) {
            r0 = r13 & 2
            r1 = 2143289344(0x7fc00000, float:NaN)
            if (r0 == 0) goto L8
            r4 = r1
            goto L9
        L8:
            r4 = r10
        L9:
            r10 = r13 & 4
            if (r10 == 0) goto Lf
            r5 = r1
            goto L10
        Lf:
            r5 = r11
        L10:
            r10 = r13 & 8
            if (r10 == 0) goto L16
            r6 = r1
            goto L17
        L16:
            r6 = r12
        L17:
            androidx.compose.foundation.layout.SizeElement r10 = new androidx.compose.foundation.layout.SizeElement
            r7 = 0
            r2 = r10
            r3 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            S.q r8 = r8.i(r10)
            return r8
    }

    public static final S.q o(S.q r7, float r8) {
            androidx.compose.foundation.layout.SizeElement r6 = new androidx.compose.foundation.layout.SizeElement
            r5 = 1
            r0 = r6
            r1 = r8
            r2 = r8
            r3 = r8
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            S.q r7 = r7.i(r6)
            return r7
    }

    public static final S.q p(S.q r7, float r8, float r9) {
            androidx.compose.foundation.layout.SizeElement r6 = new androidx.compose.foundation.layout.SizeElement
            r5 = 1
            r0 = r6
            r1 = r8
            r2 = r9
            r3 = r8
            r4 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            S.q r7 = r7.i(r6)
            return r7
    }

    public static final S.q q(S.q r7, float r8, float r9, float r10, float r11) {
            androidx.compose.foundation.layout.SizeElement r6 = new androidx.compose.foundation.layout.SizeElement
            r5 = 1
            r0 = r6
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            S.q r7 = r7.i(r6)
            return r7
    }

    public static /* synthetic */ S.q r(S.q r1, float r2, float r3, float r4, int r5) {
            r5 = r5 & 2
            r0 = 2143289344(0x7fc00000, float:NaN)
            if (r5 == 0) goto L7
            r3 = r0
        L7:
            S.q r1 = q(r1, r2, r3, r4, r0)
            return r1
    }

    public static final S.q s(S.q r1) {
            androidx.compose.foundation.layout.IntrinsicWidthElement r0 = new androidx.compose.foundation.layout.IntrinsicWidthElement
            r0.<init>()
            S.q r1 = r1.i(r0)
            return r1
    }

    public static final S.q t(float r7) {
            androidx.compose.foundation.layout.SizeElement r6 = new androidx.compose.foundation.layout.SizeElement
            r2 = 0
            r4 = 0
            r5 = 10
            r0 = r6
            r1 = r7
            r3 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r6
    }
}
