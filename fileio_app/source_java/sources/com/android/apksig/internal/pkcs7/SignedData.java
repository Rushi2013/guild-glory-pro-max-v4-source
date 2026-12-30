package com.android.apksig.internal.pkcs7;
@com.android.apksig.internal.asn1.Asn1Class(type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class SignedData {
    @com.android.apksig.internal.asn1.Asn1Field(index = 3, optional = true, tagNumber = 0, tagging = com.android.apksig.internal.asn1.Asn1Tagging.IMPLICIT, type = com.android.apksig.internal.asn1.Asn1Type.SET_OF)
    public java.util.List<com.android.apksig.internal.asn1.Asn1OpaqueObject> certificates;
    @com.android.apksig.internal.asn1.Asn1Field(index = 4, optional = true, tagNumber = 1, tagging = com.android.apksig.internal.asn1.Asn1Tagging.IMPLICIT, type = com.android.apksig.internal.asn1.Asn1Type.SET_OF)
    public java.util.List<java.nio.ByteBuffer> crls;
    @com.android.apksig.internal.asn1.Asn1Field(index = 1, type = com.android.apksig.internal.asn1.Asn1Type.SET_OF)
    public java.util.List<com.android.apksig.internal.pkcs7.AlgorithmIdentifier> digestAlgorithms;
    @com.android.apksig.internal.asn1.Asn1Field(index = 2, type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
    public com.android.apksig.internal.pkcs7.EncapsulatedContentInfo encapContentInfo;
    @com.android.apksig.internal.asn1.Asn1Field(index = 5, type = com.android.apksig.internal.asn1.Asn1Type.SET_OF)
    public java.util.List<com.android.apksig.internal.pkcs7.SignerInfo> signerInfos;
    @com.android.apksig.internal.asn1.Asn1Field(index = 0, type = com.android.apksig.internal.asn1.Asn1Type.INTEGER)
    public int version;

    public SignedData() {
            r0 = this;
            r0.<init>()
            return
    }
}
