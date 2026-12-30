package com.android.apksig.internal.asn1;
@java.lang.annotation.Target({java.lang.annotation.ElementType.FIELD})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public @interface Asn1Field {
    com.android.apksig.internal.asn1.Asn1TagClass cls() default com.android.apksig.internal.asn1.Asn1TagClass.AUTOMATIC;

    com.android.apksig.internal.asn1.Asn1Type elementType() default com.android.apksig.internal.asn1.Asn1Type.ANY;

    int index() default 0;

    boolean optional() default false;

    int tagNumber() default -1;

    com.android.apksig.internal.asn1.Asn1Tagging tagging() default com.android.apksig.internal.asn1.Asn1Tagging.NORMAL;

    com.android.apksig.internal.asn1.Asn1Type type();
}
