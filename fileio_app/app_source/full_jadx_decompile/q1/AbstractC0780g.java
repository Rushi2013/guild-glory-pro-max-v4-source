package q1;
/* renamed from: q1.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0780g {

    /* renamed from: a  reason: collision with root package name */
    public static final java.util.List f6377a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final java.util.List f6378b = null;

    static {
            java.lang.String r10 = "SAC"
            java.lang.String r11 = "US"
            java.lang.String r0 = "IND"
            java.lang.String r1 = "BD"
            java.lang.String r2 = "SG"
            java.lang.String r3 = "ID"
            java.lang.String r4 = "PK"
            java.lang.String r5 = "VN"
            java.lang.String r6 = "TH"
            java.lang.String r7 = "ME"
            java.lang.String r8 = "BR"
            java.lang.String r9 = "NA"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11}
            java.util.List r0 = s1.m.H(r0)
            q1.AbstractC0780g.f6377a = r0
            r1.g r0 = new r1.g
            java.lang.String r1 = "BR_RANK"
            java.lang.String r2 = "BR Ranked"
            r0.<init>(r1, r2)
            r1.g r1 = new r1.g
            java.lang.String r2 = "BR_CLASSIC"
            java.lang.String r3 = "BR Classic"
            r1.<init>(r2, r3)
            r1.g[] r0 = new r1.C0865g[]{r0, r1}
            java.util.List r0 = s1.m.H(r0)
            q1.AbstractC0780g.f6378b = r0
            return
    }

    public static final java.lang.String a(java.lang.String r1) {
            java.lang.String r0 = "mode"
            D1.i.e(r1, r0)
            java.lang.String r0 = "BR_CLASSIC"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L10
            java.lang.String r1 = "BR Classic"
            goto L12
        L10:
            java.lang.String r1 = "BR Ranked"
        L12:
            return r1
    }

    public static final int b(int r2) {
            r0 = 4
            if (r2 > r0) goto L4
            return r0
        L4:
            r1 = 40
            if (r2 < r1) goto L9
            return r1
        L9:
            int r2 = r2 + 2
            int r2 = r2 / r0
            int r2 = r2 * r0
            int r2 = a.AbstractC0220a.u(r2, r0, r1)
            return r2
    }

    public static final java.lang.String c(java.lang.String r1) {
            java.lang.String r0 = "value"
            D1.i.e(r1, r0)
            java.lang.String r0 = "BR_CLASSIC"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto Le
            goto L10
        Le:
            java.lang.String r0 = "BR_RANK"
        L10:
            return r0
    }
}
