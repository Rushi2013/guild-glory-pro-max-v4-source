package com.android.apksig.internal.pkcs7;
@com.android.apksig.internal.asn1.Asn1Class(type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class IssuerAndSerialNumber {
    @com.android.apksig.internal.asn1.Asn1Field(index = 1, type = com.android.apksig.internal.asn1.Asn1Type.INTEGER)
    public java.math.BigInteger certificateSerialNumber;
    @com.android.apksig.internal.asn1.Asn1Field(index = 0, type = com.android.apksig.internal.asn1.Asn1Type.ANY)
    public com.android.apksig.internal.asn1.Asn1OpaqueObject issuer;

    public IssuerAndSerialNumber() {
            r0 = this;
            r0.<init>()
            return
    }

    public IssuerAndSerialNumber(com.android.apksig.internal.asn1.Asn1OpaqueObject r1, java.math.BigInteger r2) {
            r0 = this;
            r0.<init>()
            r0.issuer = r1
            r0.certificateSerialNumber = r2
            return
    }
}
