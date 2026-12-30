package com.android.apksig.internal.x509;
@com.android.apksig.internal.asn1.Asn1Class(type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class SubjectPublicKeyInfo {
    @com.android.apksig.internal.asn1.Asn1Field(index = 0, type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
    public com.android.apksig.internal.pkcs7.AlgorithmIdentifier algorithmIdentifier;
    @com.android.apksig.internal.asn1.Asn1Field(index = 1, type = com.android.apksig.internal.asn1.Asn1Type.BIT_STRING)
    public java.nio.ByteBuffer subjectPublicKey;

    public SubjectPublicKeyInfo() {
            r0 = this;
            r0.<init>()
            return
    }
}
