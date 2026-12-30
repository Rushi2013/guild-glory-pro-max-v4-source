package com.guild.glory.updated.dbs3.engine;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class NativeVault {
    public static final int $stable = 0;
    public static final com.guild.glory.updated.dbs3.engine.NativeVault INSTANCE = null;

    static {
            com.guild.glory.updated.dbs3.engine.NativeVault r0 = new com.guild.glory.updated.dbs3.engine.NativeVault
            r0.<init>()
            com.guild.glory.updated.dbs3.engine.NativeVault.INSTANCE = r0
            java.lang.String r0 = "dbsvault"
            java.lang.System.loadLibrary(r0)
            return
    }

    private NativeVault() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final native byte[] decrypt(byte[] r0, java.lang.String r1);
}
