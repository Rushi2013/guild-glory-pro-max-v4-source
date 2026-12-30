package com.android.apksig.apk;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class CodenameMinSdkVersionException extends com.android.apksig.apk.MinSdkVersionException {
    private static final long serialVersionUID = 1;
    private final java.lang.String mCodename;

    public CodenameMinSdkVersionException(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>(r1)
            r0.mCodename = r2
            return
    }

    public java.lang.String getCodename() {
            r1 = this;
            java.lang.String r0 = r1.mCodename
            return r0
    }
}
