package com.android.apksig.internal.pkcs7;
@com.android.apksig.internal.asn1.Asn1Class(type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class EncapsulatedContentInfo {
    @com.android.apksig.internal.asn1.Asn1Field(index = 1, optional = true, tagNumber = 0, tagging = com.android.apksig.internal.asn1.Asn1Tagging.EXPLICIT, type = com.android.apksig.internal.asn1.Asn1Type.OCTET_STRING)
    public java.nio.ByteBuffer content;
    @com.android.apksig.internal.asn1.Asn1Field(index = 0, type = com.android.apksig.internal.asn1.Asn1Type.OBJECT_IDENTIFIER)
    public java.lang.String contentType;

    public EncapsulatedContentInfo() {
            r0 = this;
            r0.<init>()
            return
    }

    public EncapsulatedContentInfo(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.contentType = r1
            return
    }
}
