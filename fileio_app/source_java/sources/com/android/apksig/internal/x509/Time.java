package com.android.apksig.internal.x509;
@com.android.apksig.internal.asn1.Asn1Class(type = com.android.apksig.internal.asn1.Asn1Type.CHOICE)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class Time {
    @com.android.apksig.internal.asn1.Asn1Field(type = com.android.apksig.internal.asn1.Asn1Type.GENERALIZED_TIME)
    public java.lang.String generalizedTime;
    @com.android.apksig.internal.asn1.Asn1Field(type = com.android.apksig.internal.asn1.Asn1Type.UTC_TIME)
    public java.lang.String utcTime;

    public Time() {
            r0 = this;
            r0.<init>()
            return
    }
}
