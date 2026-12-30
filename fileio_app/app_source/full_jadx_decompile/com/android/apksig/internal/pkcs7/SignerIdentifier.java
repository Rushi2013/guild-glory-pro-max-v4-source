package com.android.apksig.internal.pkcs7;
@com.android.apksig.internal.asn1.Asn1Class(type = com.android.apksig.internal.asn1.Asn1Type.CHOICE)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class SignerIdentifier {
    @com.android.apksig.internal.asn1.Asn1Field(type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
    public com.android.apksig.internal.pkcs7.IssuerAndSerialNumber issuerAndSerialNumber;
    @com.android.apksig.internal.asn1.Asn1Field(tagNumber = 0, tagging = com.android.apksig.internal.asn1.Asn1Tagging.IMPLICIT, type = com.android.apksig.internal.asn1.Asn1Type.OCTET_STRING)
    public java.nio.ByteBuffer subjectKeyIdentifier;

    public SignerIdentifier() {
            r0 = this;
            r0.<init>()
            return
    }

    public SignerIdentifier(com.android.apksig.internal.pkcs7.IssuerAndSerialNumber r1) {
            r0 = this;
            r0.<init>()
            r0.issuerAndSerialNumber = r1
            return
    }
}
