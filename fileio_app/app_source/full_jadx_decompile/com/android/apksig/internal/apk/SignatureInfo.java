package com.android.apksig.internal.apk;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class SignatureInfo {
    public final long apkSigningBlockOffset;
    public final long centralDirOffset;
    public final java.nio.ByteBuffer eocd;
    public final long eocdOffset;
    public final java.nio.ByteBuffer signatureBlock;

    public SignatureInfo(java.nio.ByteBuffer r1, long r2, long r4, long r6, java.nio.ByteBuffer r8) {
            r0 = this;
            r0.<init>()
            r0.signatureBlock = r1
            r0.apkSigningBlockOffset = r2
            r0.centralDirOffset = r4
            r0.eocdOffset = r6
            r0.eocd = r8
            return
    }
}
