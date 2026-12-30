package com.android.apksig.internal.x509;
@com.android.apksig.internal.asn1.Asn1Class(type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class AttributeTypeAndValue {
    @com.android.apksig.internal.asn1.Asn1Field(index = 0, type = com.android.apksig.internal.asn1.Asn1Type.OBJECT_IDENTIFIER)
    public java.lang.String attrType;
    @com.android.apksig.internal.asn1.Asn1Field(index = 1, type = com.android.apksig.internal.asn1.Asn1Type.ANY)
    public com.android.apksig.internal.asn1.Asn1OpaqueObject attrValue;

    public AttributeTypeAndValue() {
            r0 = this;
            r0.<init>()
            return
    }
}
