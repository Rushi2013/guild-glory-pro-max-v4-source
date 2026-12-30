package com.guild.glory.updated.dbs3;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Sec {
    private static final java.lang.String ENGINE_ANDROID_ID = "914b46ca646043e7";

    private Sec() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.String getString(android.content.ContentResolver r1, java.lang.String r2) {
            java.lang.String r0 = "android_id"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto Lb
            java.lang.String r1 = "914b46ca646043e7"
            return r1
        Lb:
            java.lang.String r1 = android.provider.Settings.Secure.getString(r1, r2)
            return r1
    }
}
