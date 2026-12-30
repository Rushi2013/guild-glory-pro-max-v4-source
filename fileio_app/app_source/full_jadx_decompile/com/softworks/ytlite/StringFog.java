package com.softworks.ytlite;
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class StringFog {
    private static final com.github.megatronking.stringfog.xor.StringFogImpl IMPL = null;

    static {
            com.github.megatronking.stringfog.xor.StringFogImpl r0 = new com.github.megatronking.stringfog.xor.StringFogImpl
            r0.<init>()
            com.softworks.ytlite.StringFog.IMPL = r0
            return
    }

    public StringFog() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.String decrypt(byte[] r1, byte[] r2) {
            com.github.megatronking.stringfog.xor.StringFogImpl r0 = com.softworks.ytlite.StringFog.IMPL
            java.lang.String r0 = r0.decrypt(r1, r2)
            return r0
    }
}
