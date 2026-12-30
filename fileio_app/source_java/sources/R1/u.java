package R1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class u implements c1.o {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f2817d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.String f2818e;

    public /* synthetic */ u(java.lang.String r1, int r2) {
            r0 = this;
            r0.f2817d = r2
            r0.f2818e = r1
            r0.<init>()
            return
    }

    @Override // c1.o
    public java.lang.Object a() {
            r0 = this;
            return r0
    }

    @Override // c1.o
    public boolean d(java.lang.CharSequence r1, int r2, int r3, c1.u r4) {
            r0 = this;
            java.lang.CharSequence r1 = r1.subSequence(r2, r3)
            java.lang.String r2 = r0.f2818e
            boolean r1 = android.text.TextUtils.equals(r1, r2)
            if (r1 == 0) goto L16
            int r1 = r4.f3951c
            r1 = r1 & 3
            r1 = r1 | 4
            r4.f3951c = r1
            r1 = 0
            return r1
        L16:
            r1 = 1
            return r1
    }

    public java.lang.String toString() {
            r2 = this;
            int r0 = r2.f2817d
            switch(r0) {
                case 0: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = super.toString()
            return r0
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "<"
            r0.<init>(r1)
            java.lang.String r1 = r2.f2818e
            r0.append(r1)
            r1 = 62
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
