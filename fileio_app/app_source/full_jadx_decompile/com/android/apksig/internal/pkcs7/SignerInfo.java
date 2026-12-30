package com.android.apksig.internal.pkcs7;
@com.android.apksig.internal.asn1.Asn1Class(type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class SignerInfo {
    @com.android.apksig.internal.asn1.Asn1Field(index = 2, type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
    public com.android.apksig.internal.pkcs7.AlgorithmIdentifier digestAlgorithm;
    @com.android.apksig.internal.asn1.Asn1Field(index = 1, type = com.android.apksig.internal.asn1.Asn1Type.CHOICE)
    public com.android.apksig.internal.pkcs7.SignerIdentifier sid;
    @com.android.apksig.internal.asn1.Asn1Field(index = 5, type = com.android.apksig.internal.asn1.Asn1Type.OCTET_STRING)
    public java.nio.ByteBuffer signature;
    @com.android.apksig.internal.asn1.Asn1Field(index = 4, type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
    public com.android.apksig.internal.pkcs7.AlgorithmIdentifier signatureAlgorithm;
    @com.android.apksig.internal.asn1.Asn1Field(index = 3, optional = true, tagNumber = 0, tagging = com.android.apksig.internal.asn1.Asn1Tagging.IMPLICIT, type = com.android.apksig.internal.asn1.Asn1Type.SET_OF)
    public com.android.apksig.internal.asn1.Asn1OpaqueObject signedAttrs;
    @com.android.apksig.internal.asn1.Asn1Field(index = 6, optional = true, tagNumber = 1, tagging = com.android.apksig.internal.asn1.Asn1Tagging.IMPLICIT, type = com.android.apksig.internal.asn1.Asn1Type.SET_OF)
    public java.util.List<com.android.apksig.internal.pkcs7.Attribute> unsignedAttrs;
    @com.android.apksig.internal.asn1.Asn1Field(index = 0, type = com.android.apksig.internal.asn1.Asn1Type.INTEGER)
    public int version;

    public SignerInfo() {
            r0 = this;
            r0.<init>()
            return
    }
}
