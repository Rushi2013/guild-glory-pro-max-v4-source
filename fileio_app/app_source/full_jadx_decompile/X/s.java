package X;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public enum s extends java.lang.Enum {

    /* renamed from: d  reason: collision with root package name */
    public static final X.s f3077d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final X.s f3078e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final X.s f3079f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ X.s[] f3080g = null;

    static {
            X.s r0 = new X.s
            java.lang.String r1 = "Active"
            r2 = 0
            r0.<init>(r1, r2)
            X.s.f3077d = r0
            X.s r1 = new X.s
            java.lang.String r2 = "ActiveParent"
            r3 = 1
            r1.<init>(r2, r3)
            X.s.f3078e = r1
            X.s r2 = new X.s
            java.lang.String r3 = "Captured"
            r4 = 2
            r2.<init>(r3, r4)
            X.s r3 = new X.s
            java.lang.String r4 = "Inactive"
            r5 = 3
            r3.<init>(r4, r5)
            X.s.f3079f = r3
            X.s[] r0 = new X.s[]{r0, r1, r2, r3}
            X.s.f3080g = r0
            return
    }

    public static X.s valueOf(java.lang.String r1) {
            java.lang.Class<X.s> r0 = X.s.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            X.s r1 = (X.s) r1
            return r1
    }

    public static X.s[] values() {
            X.s[] r0 = X.s.f3080g
            java.lang.Object r0 = r0.clone()
            X.s[] r0 = (X.s[]) r0
            return r0
    }

    public final boolean a() {
            r3 = this;
            int r0 = r3.ordinal()
            r1 = 1
            if (r0 == 0) goto L17
            if (r0 == r1) goto L16
            r2 = 2
            if (r0 == r2) goto L17
            r1 = 3
            if (r0 != r1) goto L10
            goto L16
        L10:
            M1.o r0 = new M1.o
            r0.<init>()
            throw r0
        L16:
            r1 = 0
        L17:
            return r1
    }
}
