package p1;
/* renamed from: p1.v  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0722v extends android.content.res.Resources {
    @Override // android.content.res.Resources
    public final int getIdentifier(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "app_name"
            boolean r0 = D1.i.a(r2, r0)
            if (r0 == 0) goto Lc
            r2 = 2131296257(0x7f090001, float:1.8210426E38)
            return r2
        Lc:
            int r2 = super.getIdentifier(r2, r3, r4)
            return r2
    }

    @Override // android.content.res.Resources
    public final java.lang.String getString(int r2) {
            r1 = this;
            r0 = 2131296257(0x7f090001, float:1.8210426E38)
            if (r2 != r0) goto L8
            java.lang.String r2 = "MR. OPPY"
            return r2
        L8:
            java.lang.String r2 = super.getString(r2)
            java.lang.String r0 = "getString(...)"
            D1.i.d(r2, r0)
            return r2
    }
}
