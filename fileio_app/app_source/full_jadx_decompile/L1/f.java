package L1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public enum f extends java.lang.Enum {

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ L1.f[] f1939d = null;

    static {
            L1.f r0 = new L1.f
            java.lang.String r1 = "IGNORE_CASE"
            r2 = 0
            r3 = 2
            r0.<init>(r1, r2, r3)
            L1.f r1 = new L1.f
            r2 = 8
            java.lang.String r4 = "MULTILINE"
            r5 = 1
            r1.<init>(r4, r5, r2)
            L1.f r2 = new L1.f
            java.lang.String r4 = "LITERAL"
            r6 = 16
            r2.<init>(r4, r3, r6)
            L1.f r3 = new L1.f
            java.lang.String r4 = "UNIX_LINES"
            r6 = 3
            r3.<init>(r4, r6, r5)
            L1.f r4 = new L1.f
            java.lang.String r5 = "COMMENTS"
            r6 = 4
            r4.<init>(r5, r6, r6)
            L1.f r5 = new L1.f
            r6 = 5
            r7 = 32
            java.lang.String r8 = "DOT_MATCHES_ALL"
            r5.<init>(r8, r6, r7)
            L1.f r6 = new L1.f
            r7 = 6
            r8 = 128(0x80, float:1.8E-43)
            java.lang.String r9 = "CANON_EQ"
            r6.<init>(r9, r7, r8)
            L1.f[] r0 = new L1.f[]{r0, r1, r2, r3, r4, r5, r6}
            L1.f.f1939d = r0
            return
    }

    f(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static L1.f valueOf(java.lang.String r1) {
            java.lang.Class<L1.f> r0 = L1.f.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            L1.f r1 = (L1.f) r1
            return r1
    }

    public static L1.f[] values() {
            L1.f[] r0 = L1.f.f1939d
            java.lang.Object r0 = r0.clone()
            L1.f[] r0 = (L1.f[]) r0
            return r0
    }
}
