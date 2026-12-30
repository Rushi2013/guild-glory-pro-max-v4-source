package com.android.apksig.internal.jar;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public abstract class SignatureFileWriter {
    private SignatureFileWriter() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void writeIndividualSection(java.io.OutputStream r0, java.lang.String r1, java.util.jar.Attributes r2) throws java.io.IOException {
            com.android.apksig.internal.jar.ManifestWriter.writeIndividualSection(r0, r1, r2)
            return
    }

    public static void writeMainSection(java.io.OutputStream r4, java.util.jar.Attributes r5) throws java.io.IOException {
            java.util.jar.Attributes$Name r0 = java.util.jar.Attributes.Name.SIGNATURE_VERSION
            java.lang.String r0 = r5.getValue(r0)
            if (r0 == 0) goto L29
            java.util.jar.Attributes$Name r1 = java.util.jar.Attributes.Name.SIGNATURE_VERSION
            com.android.apksig.internal.jar.ManifestWriter.writeAttribute(r4, r1, r0)
            int r1 = r5.size()
            r2 = 1
            if (r1 <= r2) goto L25
        L15:
            java.util.SortedMap r1 = com.android.apksig.internal.jar.ManifestWriter.getAttributesSortedByName(r5)
            java.util.jar.Attributes$Name r2 = java.util.jar.Attributes.Name.SIGNATURE_VERSION
            java.lang.String r2 = r2.toString()
            r1.remove(r2)
            com.android.apksig.internal.jar.ManifestWriter.writeAttributes(r4, r1)
        L25:
            writeSectionDelimiter(r4)
            return
        L29:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Mandatory "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.util.jar.Attributes$Name r3 = java.util.jar.Attributes.Name.SIGNATURE_VERSION
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = " attribute missing"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public static void writeSectionDelimiter(java.io.OutputStream r0) throws java.io.IOException {
            com.android.apksig.internal.jar.ManifestWriter.writeSectionDelimiter(r0)
            return
    }
}
