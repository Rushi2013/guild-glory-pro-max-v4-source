package com.android.apksig.internal.x509;
@com.android.apksig.internal.asn1.Asn1Class(type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class TBSCertificate {
    @com.android.apksig.internal.asn1.Asn1Field(index = 9, optional = true, tagNumber = 3, tagging = com.android.apksig.internal.asn1.Asn1Tagging.EXPLICIT, type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE_OF)
    public java.util.List<com.android.apksig.internal.x509.Extension> extensions;
    @com.android.apksig.internal.asn1.Asn1Field(index = 3, type = com.android.apksig.internal.asn1.Asn1Type.CHOICE)
    public com.android.apksig.internal.x509.Name issuer;
    @com.android.apksig.internal.asn1.Asn1Field(index = 7, optional = true, tagNumber = 1, tagging = com.android.apksig.internal.asn1.Asn1Tagging.IMPLICIT, type = com.android.apksig.internal.asn1.Asn1Type.BIT_STRING)
    public java.nio.ByteBuffer issuerUniqueID;
    @com.android.apksig.internal.asn1.Asn1Field(index = 1, type = com.android.apksig.internal.asn1.Asn1Type.INTEGER)
    public java.math.BigInteger serialNumber;
    @com.android.apksig.internal.asn1.Asn1Field(index = 2, type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
    public com.android.apksig.internal.pkcs7.AlgorithmIdentifier signatureAlgorithm;
    @com.android.apksig.internal.asn1.Asn1Field(index = 5, type = com.android.apksig.internal.asn1.Asn1Type.CHOICE)
    public com.android.apksig.internal.x509.Name subject;
    @com.android.apksig.internal.asn1.Asn1Field(index = 6, type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
    public com.android.apksig.internal.x509.SubjectPublicKeyInfo subjectPublicKeyInfo;
    @com.android.apksig.internal.asn1.Asn1Field(index = 8, optional = true, tagNumber = 2, tagging = com.android.apksig.internal.asn1.Asn1Tagging.IMPLICIT, type = com.android.apksig.internal.asn1.Asn1Type.BIT_STRING)
    public java.nio.ByteBuffer subjectUniqueID;
    @com.android.apksig.internal.asn1.Asn1Field(index = 4, type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
    public com.android.apksig.internal.x509.Validity validity;
    @com.android.apksig.internal.asn1.Asn1Field(index = 0, tagNumber = 0, tagging = com.android.apksig.internal.asn1.Asn1Tagging.EXPLICIT, type = com.android.apksig.internal.asn1.Asn1Type.INTEGER)
    public int version;

    public TBSCertificate() {
            r0 = this;
            r0.<init>()
            return
    }
}
