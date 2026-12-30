package com.android.apksig.internal.pkcs7;
@com.android.apksig.internal.asn1.Asn1Class(type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class Attribute {
    @com.android.apksig.internal.asn1.Asn1Field(index = 0, type = com.android.apksig.internal.asn1.Asn1Type.OBJECT_IDENTIFIER)
    public java.lang.String attrType;
    @com.android.apksig.internal.asn1.Asn1Field(index = 1, type = com.android.apksig.internal.asn1.Asn1Type.SET_OF)
    public java.util.List<com.android.apksig.internal.asn1.Asn1OpaqueObject> attrValues;

    public Attribute() {
            r0 = this;
            r0.<init>()
            return
    }
}
