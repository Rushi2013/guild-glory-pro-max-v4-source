package com.android.apksig.internal.asn1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class Asn1OpaqueObject {
    private final java.nio.ByteBuffer mEncoded;

    public Asn1OpaqueObject(java.nio.ByteBuffer r2) {
            r1 = this;
            r1.<init>()
            java.nio.ByteBuffer r0 = r2.slice()
            r1.mEncoded = r0
            return
    }

    public Asn1OpaqueObject(byte[] r2) {
            r1 = this;
            r1.<init>()
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r2)
            r1.mEncoded = r0
            return
    }

    public java.nio.ByteBuffer getEncoded() {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.mEncoded
            java.nio.ByteBuffer r0 = r0.slice()
            return r0
    }
}
