package L1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d extends s1.e {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ F0.n f1937d;

    public d(F0.n r1) {
            r0 = this;
            r0.f1937d = r1
            r0.<init>()
            return
    }

    @Override // s1.a
    public final int a() {
            r1 = this;
            F0.n r0 = r1.f1937d
            java.lang.Object r0 = r0.f1269b
            java.util.regex.Matcher r0 = (java.util.regex.Matcher) r0
            int r0 = r0.groupCount()
            int r0 = r0 + 1
            return r0
    }

    @Override // s1.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.String
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = super.contains(r2)
            return r2
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            F0.n r0 = r1.f1937d
            java.lang.Object r0 = r0.f1269b
            java.util.regex.Matcher r0 = (java.util.regex.Matcher) r0
            java.lang.String r2 = r0.group(r2)
            if (r2 != 0) goto Le
            java.lang.String r2 = ""
        Le:
            return r2
    }

    @Override // s1.e, java.util.List
    public final /* bridge */ int indexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.String
            if (r0 != 0) goto L6
            r2 = -1
            return r2
        L6:
            java.lang.String r2 = (java.lang.String) r2
            int r2 = super.indexOf(r2)
            return r2
    }

    @Override // s1.e, java.util.List
    public final /* bridge */ int lastIndexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.String
            if (r0 != 0) goto L6
            r2 = -1
            return r2
        L6:
            java.lang.String r2 = (java.lang.String) r2
            int r2 = super.lastIndexOf(r2)
            return r2
    }
}
