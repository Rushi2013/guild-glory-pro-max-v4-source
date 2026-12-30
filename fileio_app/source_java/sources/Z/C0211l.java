package Z;
/* renamed from: Z.l  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0211l {

    /* renamed from: a  reason: collision with root package name */
    public final android.graphics.ColorFilter f3275a;

    /* renamed from: b  reason: collision with root package name */
    public final long f3276b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3277c;

    public C0211l(long r1, int r3, android.graphics.ColorFilter r4) {
            r0 = this;
            r0.<init>()
            r0.f3275a = r4
            r0.f3276b = r1
            r0.f3277c = r3
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof Z.C0211l
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Z.l r8 = (Z.C0211l) r8
            long r3 = r8.f3276b
            long r5 = r7.f3276b
            boolean r1 = Z.C0218t.c(r5, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r7.f3277c
            int r8 = r8.f3277c
            boolean r8 = Z.J.m(r1, r8)
            if (r8 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = Z.C0218t.f3289h
            long r0 = r2.f3276b
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 * 31
            int r1 = r2.f3277c
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BlendModeColorFilter(color="
            r0.<init>(r1)
            long r1 = r4.f3276b
            java.lang.String r3 = ", blendMode="
            A.AbstractC0016m.l(r1, r0, r3)
            int r1 = r4.f3277c
            r2 = 0
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L1b
            java.lang.String r1 = "Clear"
            goto L15d
        L1b:
            r2 = 1
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L26
            java.lang.String r1 = "Src"
            goto L15d
        L26:
            r2 = 2
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L31
            java.lang.String r1 = "Dst"
            goto L15d
        L31:
            r2 = 3
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L3c
            java.lang.String r1 = "SrcOver"
            goto L15d
        L3c:
            r2 = 4
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L47
            java.lang.String r1 = "DstOver"
            goto L15d
        L47:
            r2 = 5
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L52
            java.lang.String r1 = "SrcIn"
            goto L15d
        L52:
            r2 = 6
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L5d
            java.lang.String r1 = "DstIn"
            goto L15d
        L5d:
            r2 = 7
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L68
            java.lang.String r1 = "SrcOut"
            goto L15d
        L68:
            r2 = 8
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L74
            java.lang.String r1 = "DstOut"
            goto L15d
        L74:
            r2 = 9
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L80
            java.lang.String r1 = "SrcAtop"
            goto L15d
        L80:
            r2 = 10
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L8c
            java.lang.String r1 = "DstAtop"
            goto L15d
        L8c:
            r2 = 11
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L98
            java.lang.String r1 = "Xor"
            goto L15d
        L98:
            r2 = 12
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto La4
            java.lang.String r1 = "Plus"
            goto L15d
        La4:
            r2 = 13
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto Lb0
            java.lang.String r1 = "Modulate"
            goto L15d
        Lb0:
            r2 = 14
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto Lbc
            java.lang.String r1 = "Screen"
            goto L15d
        Lbc:
            r2 = 15
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto Lc8
            java.lang.String r1 = "Overlay"
            goto L15d
        Lc8:
            r2 = 16
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto Ld4
            java.lang.String r1 = "Darken"
            goto L15d
        Ld4:
            r2 = 17
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto Le0
            java.lang.String r1 = "Lighten"
            goto L15d
        Le0:
            r2 = 18
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto Lec
            java.lang.String r1 = "ColorDodge"
            goto L15d
        Lec:
            r2 = 19
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto Lf8
            java.lang.String r1 = "ColorBurn"
            goto L15d
        Lf8:
            r2 = 20
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L103
            java.lang.String r1 = "HardLight"
            goto L15d
        L103:
            r2 = 21
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L10e
            java.lang.String r1 = "Softlight"
            goto L15d
        L10e:
            r2 = 22
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L119
            java.lang.String r1 = "Difference"
            goto L15d
        L119:
            r2 = 23
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L124
            java.lang.String r1 = "Exclusion"
            goto L15d
        L124:
            r2 = 24
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L12f
            java.lang.String r1 = "Multiply"
            goto L15d
        L12f:
            r2 = 25
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L13a
            java.lang.String r1 = "Hue"
            goto L15d
        L13a:
            r2 = 26
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L145
            java.lang.String r1 = "Saturation"
            goto L15d
        L145:
            r2 = 27
            boolean r2 = Z.J.m(r1, r2)
            if (r2 == 0) goto L150
            java.lang.String r1 = "Color"
            goto L15d
        L150:
            r2 = 28
            boolean r1 = Z.J.m(r1, r2)
            if (r1 == 0) goto L15b
            java.lang.String r1 = "Luminosity"
            goto L15d
        L15b:
            java.lang.String r1 = "Unknown"
        L15d:
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
