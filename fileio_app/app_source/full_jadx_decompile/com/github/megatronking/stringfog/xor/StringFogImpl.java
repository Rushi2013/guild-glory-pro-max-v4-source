package com.github.megatronking.stringfog.xor;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public final class StringFogImpl implements com.github.megatronking.stringfog.IStringFog {
    public StringFogImpl() {
            r0 = this;
            r0.<init>()
            return
    }

    private static byte[] xor(byte[] r6, byte[] r7) {
            int r0 = r6.length
            int r1 = r7.length
            r2 = 0
            r3 = 0
        L4:
            if (r2 >= r0) goto L16
            if (r3 < r1) goto L9
            r3 = 0
        L9:
            r4 = r6[r2]
            r5 = r7[r3]
            r4 = r4 ^ r5
            byte r4 = (byte) r4
            r6[r2] = r4
            int r2 = r2 + 1
            int r3 = r3 + 1
            goto L4
        L16:
            return r6
    }

    @Override // com.github.megatronking.stringfog.IStringFog
    public java.lang.String decrypt(byte[] r4, byte[] r5) {
            r3 = this;
            java.lang.String r0 = new java.lang.String
            byte[] r1 = xor(r4, r5)
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8
            r0.<init>(r1, r2)
            return r0
    }

    @Override // com.github.megatronking.stringfog.IStringFog
    public byte[] encrypt(java.lang.String r2, byte[] r3) {
            r1 = this;
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r0 = r2.getBytes(r0)
            byte[] r0 = xor(r0, r3)
            return r0
    }

    @Override // com.github.megatronking.stringfog.IStringFog
    public boolean shouldFog(java.lang.String r2) {
            r1 = this;
            r0 = 1
            return r0
    }
}
