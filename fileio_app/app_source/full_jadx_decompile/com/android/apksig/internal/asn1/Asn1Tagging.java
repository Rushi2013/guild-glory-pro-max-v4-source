package com.android.apksig.internal.asn1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public enum Asn1Tagging extends java.lang.Enum<com.android.apksig.internal.asn1.Asn1Tagging> {
    private static final /* synthetic */ com.android.apksig.internal.asn1.Asn1Tagging[] $VALUES = null;
    public static final com.android.apksig.internal.asn1.Asn1Tagging EXPLICIT = null;
    public static final com.android.apksig.internal.asn1.Asn1Tagging IMPLICIT = null;
    public static final com.android.apksig.internal.asn1.Asn1Tagging NORMAL = null;

    private static /* synthetic */ com.android.apksig.internal.asn1.Asn1Tagging[] $values() {
            com.android.apksig.internal.asn1.Asn1Tagging r0 = com.android.apksig.internal.asn1.Asn1Tagging.NORMAL
            com.android.apksig.internal.asn1.Asn1Tagging r1 = com.android.apksig.internal.asn1.Asn1Tagging.EXPLICIT
            com.android.apksig.internal.asn1.Asn1Tagging r2 = com.android.apksig.internal.asn1.Asn1Tagging.IMPLICIT
            com.android.apksig.internal.asn1.Asn1Tagging[] r0 = new com.android.apksig.internal.asn1.Asn1Tagging[]{r0, r1, r2}
            return r0
    }

    static {
            com.android.apksig.internal.asn1.Asn1Tagging r0 = new com.android.apksig.internal.asn1.Asn1Tagging
            java.lang.String r1 = "NORMAL"
            r2 = 0
            r0.<init>(r1, r2)
            com.android.apksig.internal.asn1.Asn1Tagging.NORMAL = r0
            com.android.apksig.internal.asn1.Asn1Tagging r0 = new com.android.apksig.internal.asn1.Asn1Tagging
            java.lang.String r1 = "EXPLICIT"
            r2 = 1
            r0.<init>(r1, r2)
            com.android.apksig.internal.asn1.Asn1Tagging.EXPLICIT = r0
            com.android.apksig.internal.asn1.Asn1Tagging r0 = new com.android.apksig.internal.asn1.Asn1Tagging
            java.lang.String r1 = "IMPLICIT"
            r2 = 2
            r0.<init>(r1, r2)
            com.android.apksig.internal.asn1.Asn1Tagging.IMPLICIT = r0
            com.android.apksig.internal.asn1.Asn1Tagging[] r0 = $values()
            com.android.apksig.internal.asn1.Asn1Tagging.$VALUES = r0
            return
    }

    Asn1Tagging(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static com.android.apksig.internal.asn1.Asn1Tagging valueOf(java.lang.String r1) {
            java.lang.Class<com.android.apksig.internal.asn1.Asn1Tagging> r0 = com.android.apksig.internal.asn1.Asn1Tagging.class
            java.lang.Enum r0 = java.lang.Enum.valueOf(r0, r1)
            com.android.apksig.internal.asn1.Asn1Tagging r0 = (com.android.apksig.internal.asn1.Asn1Tagging) r0
            return r0
    }

    public static com.android.apksig.internal.asn1.Asn1Tagging[] values() {
            com.android.apksig.internal.asn1.Asn1Tagging[] r0 = com.android.apksig.internal.asn1.Asn1Tagging.$VALUES
            java.lang.Object r0 = r0.clone()
            com.android.apksig.internal.asn1.Asn1Tagging[] r0 = (com.android.apksig.internal.asn1.Asn1Tagging[]) r0
            return r0
    }
}
