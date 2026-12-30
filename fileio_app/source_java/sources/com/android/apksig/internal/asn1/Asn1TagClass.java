package com.android.apksig.internal.asn1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public enum Asn1TagClass extends java.lang.Enum<com.android.apksig.internal.asn1.Asn1TagClass> {
    private static final /* synthetic */ com.android.apksig.internal.asn1.Asn1TagClass[] $VALUES = null;
    public static final com.android.apksig.internal.asn1.Asn1TagClass APPLICATION = null;
    public static final com.android.apksig.internal.asn1.Asn1TagClass AUTOMATIC = null;
    public static final com.android.apksig.internal.asn1.Asn1TagClass CONTEXT_SPECIFIC = null;
    public static final com.android.apksig.internal.asn1.Asn1TagClass PRIVATE = null;
    public static final com.android.apksig.internal.asn1.Asn1TagClass UNIVERSAL = null;

    private static /* synthetic */ com.android.apksig.internal.asn1.Asn1TagClass[] $values() {
            com.android.apksig.internal.asn1.Asn1TagClass r0 = com.android.apksig.internal.asn1.Asn1TagClass.UNIVERSAL
            com.android.apksig.internal.asn1.Asn1TagClass r1 = com.android.apksig.internal.asn1.Asn1TagClass.APPLICATION
            com.android.apksig.internal.asn1.Asn1TagClass r2 = com.android.apksig.internal.asn1.Asn1TagClass.CONTEXT_SPECIFIC
            com.android.apksig.internal.asn1.Asn1TagClass r3 = com.android.apksig.internal.asn1.Asn1TagClass.PRIVATE
            com.android.apksig.internal.asn1.Asn1TagClass r4 = com.android.apksig.internal.asn1.Asn1TagClass.AUTOMATIC
            com.android.apksig.internal.asn1.Asn1TagClass[] r0 = new com.android.apksig.internal.asn1.Asn1TagClass[]{r0, r1, r2, r3, r4}
            return r0
    }

    static {
            com.android.apksig.internal.asn1.Asn1TagClass r0 = new com.android.apksig.internal.asn1.Asn1TagClass
            java.lang.String r1 = "UNIVERSAL"
            r2 = 0
            r0.<init>(r1, r2)
            com.android.apksig.internal.asn1.Asn1TagClass.UNIVERSAL = r0
            com.android.apksig.internal.asn1.Asn1TagClass r0 = new com.android.apksig.internal.asn1.Asn1TagClass
            java.lang.String r1 = "APPLICATION"
            r2 = 1
            r0.<init>(r1, r2)
            com.android.apksig.internal.asn1.Asn1TagClass.APPLICATION = r0
            com.android.apksig.internal.asn1.Asn1TagClass r0 = new com.android.apksig.internal.asn1.Asn1TagClass
            java.lang.String r1 = "CONTEXT_SPECIFIC"
            r2 = 2
            r0.<init>(r1, r2)
            com.android.apksig.internal.asn1.Asn1TagClass.CONTEXT_SPECIFIC = r0
            com.android.apksig.internal.asn1.Asn1TagClass r0 = new com.android.apksig.internal.asn1.Asn1TagClass
            java.lang.String r1 = "PRIVATE"
            r2 = 3
            r0.<init>(r1, r2)
            com.android.apksig.internal.asn1.Asn1TagClass.PRIVATE = r0
            com.android.apksig.internal.asn1.Asn1TagClass r0 = new com.android.apksig.internal.asn1.Asn1TagClass
            java.lang.String r1 = "AUTOMATIC"
            r2 = 4
            r0.<init>(r1, r2)
            com.android.apksig.internal.asn1.Asn1TagClass.AUTOMATIC = r0
            com.android.apksig.internal.asn1.Asn1TagClass[] r0 = $values()
            com.android.apksig.internal.asn1.Asn1TagClass.$VALUES = r0
            return
    }

    Asn1TagClass(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static com.android.apksig.internal.asn1.Asn1TagClass valueOf(java.lang.String r1) {
            java.lang.Class<com.android.apksig.internal.asn1.Asn1TagClass> r0 = com.android.apksig.internal.asn1.Asn1TagClass.class
            java.lang.Enum r0 = java.lang.Enum.valueOf(r0, r1)
            com.android.apksig.internal.asn1.Asn1TagClass r0 = (com.android.apksig.internal.asn1.Asn1TagClass) r0
            return r0
    }

    public static com.android.apksig.internal.asn1.Asn1TagClass[] values() {
            com.android.apksig.internal.asn1.Asn1TagClass[] r0 = com.android.apksig.internal.asn1.Asn1TagClass.$VALUES
            java.lang.Object r0 = r0.clone()
            com.android.apksig.internal.asn1.Asn1TagClass[] r0 = (com.android.apksig.internal.asn1.Asn1TagClass[]) r0
            return r0
    }
}
