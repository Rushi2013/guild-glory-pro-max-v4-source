package com.android.apksig.internal.pkcs7;
@com.android.apksig.internal.asn1.Asn1Class(type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class ContentInfo {
    @com.android.apksig.internal.asn1.Asn1Field(index = 2, tagNumber = 0, tagging = com.android.apksig.internal.asn1.Asn1Tagging.EXPLICIT, type = com.android.apksig.internal.asn1.Asn1Type.ANY)
    public com.android.apksig.internal.asn1.Asn1OpaqueObject content;
    @com.android.apksig.internal.asn1.Asn1Field(index = 1, type = com.android.apksig.internal.asn1.Asn1Type.OBJECT_IDENTIFIER)
    public java.lang.String contentType;

    public ContentInfo() {
            r0 = this;
            r0.<init>()
            return
    }
}
