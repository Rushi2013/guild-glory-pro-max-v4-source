package com.android.apksig.internal.x509;
@com.android.apksig.internal.asn1.Asn1Class(type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class Extension {
    @com.android.apksig.internal.asn1.Asn1Field(index = 0, type = com.android.apksig.internal.asn1.Asn1Type.OBJECT_IDENTIFIER)
    public java.lang.String extensionID;
    @com.android.apksig.internal.asn1.Asn1Field(index = 2, type = com.android.apksig.internal.asn1.Asn1Type.OCTET_STRING)
    public java.nio.ByteBuffer extensionValue;
    @com.android.apksig.internal.asn1.Asn1Field(index = 1, optional = true, type = com.android.apksig.internal.asn1.Asn1Type.BOOLEAN)
    public boolean isCritial;

    public Extension() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.isCritial = r0
            return
    }
}
