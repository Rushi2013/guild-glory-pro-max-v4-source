package com.android.apksig.internal.jar;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public abstract class ManifestWriter {
    private static final byte[] CRLF = null;
    private static final int MAX_LINE_LENGTH = 70;

    static {
            r0 = 2
            byte[] r0 = new byte[r0]
            r0 = {x000a: FILL_ARRAY_DATA  , data: [13, 10} // fill-array
            com.android.apksig.internal.jar.ManifestWriter.CRLF = r0
            return
    }

    private ManifestWriter() {
            r0 = this;
            r0.<init>()
            return
    }

    static java.util.SortedMap<java.lang.String, java.lang.String> getAttributesSortedByName(java.util.jar.Attributes r6) {
            java.util.Set r0 = r6.entrySet()
            java.util.TreeMap r1 = new java.util.TreeMap
            r1.<init>()
            java.util.Iterator r2 = r0.iterator()
        Ld:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2d
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.String r4 = r4.toString()
            java.lang.Object r5 = r3.getValue()
            java.lang.String r5 = r5.toString()
            r1.put(r4, r5)
            goto Ld
        L2d:
            return r1
    }

    private static void writeAttribute(java.io.OutputStream r2, java.lang.String r3, java.lang.String r4) throws java.io.IOException {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = ": "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r0 = r0.toString()
            writeLine(r2, r0)
            return
    }

    static void writeAttribute(java.io.OutputStream r1, java.util.jar.Attributes.Name r2, java.lang.String r3) throws java.io.IOException {
            java.lang.String r0 = r2.toString()
            writeAttribute(r1, r0, r3)
            return
    }

    static void writeAttributes(java.io.OutputStream r4, java.util.SortedMap<java.lang.String, java.lang.String> r5) throws java.io.IOException {
            java.util.Set r0 = r5.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L24
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r1.getValue()
            java.lang.String r3 = (java.lang.String) r3
            writeAttribute(r4, r2, r3)
            goto L8
        L24:
            return
    }

    public static void writeIndividualSection(java.io.OutputStream r1, java.lang.String r2, java.util.jar.Attributes r3) throws java.io.IOException {
            java.lang.String r0 = "Name"
            writeAttribute(r1, r0, r2)
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L12
            java.util.SortedMap r0 = getAttributesSortedByName(r3)
            writeAttributes(r1, r0)
        L12:
            writeSectionDelimiter(r1)
            return
    }

    private static void writeLine(java.io.OutputStream r5, java.lang.String r6) throws java.io.IOException {
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r0 = r6.getBytes(r0)
            r1 = 0
            int r2 = r0.length
            r3 = 1
        L9:
            if (r2 <= 0) goto L2b
            if (r3 == 0) goto L14
            r4 = 70
            int r4 = java.lang.Math.min(r2, r4)
            goto L24
        L14:
            byte[] r4 = com.android.apksig.internal.jar.ManifestWriter.CRLF
            r5.write(r4)
            r4 = 32
            r5.write(r4)
            r4 = 69
            int r4 = java.lang.Math.min(r2, r4)
        L24:
            r5.write(r0, r1, r4)
            int r1 = r1 + r4
            int r2 = r2 - r4
            r3 = 0
            goto L9
        L2b:
            byte[] r4 = com.android.apksig.internal.jar.ManifestWriter.CRLF
            r5.write(r4)
            return
    }

    public static void writeMainSection(java.io.OutputStream r4, java.util.jar.Attributes r5) throws java.io.IOException {
            java.util.jar.Attributes$Name r0 = java.util.jar.Attributes.Name.MANIFEST_VERSION
            java.lang.String r0 = r5.getValue(r0)
            if (r0 == 0) goto L28
            java.util.jar.Attributes$Name r1 = java.util.jar.Attributes.Name.MANIFEST_VERSION
            writeAttribute(r4, r1, r0)
            int r1 = r5.size()
            r2 = 1
            if (r1 <= r2) goto L24
            java.util.SortedMap r1 = getAttributesSortedByName(r5)
            java.util.jar.Attributes$Name r2 = java.util.jar.Attributes.Name.MANIFEST_VERSION
            java.lang.String r2 = r2.toString()
            r1.remove(r2)
            writeAttributes(r4, r1)
        L24:
            writeSectionDelimiter(r4)
            return
        L28:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Mandatory "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.util.jar.Attributes$Name r3 = java.util.jar.Attributes.Name.MANIFEST_VERSION
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = " attribute missing"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    static void writeSectionDelimiter(java.io.OutputStream r1) throws java.io.IOException {
            byte[] r0 = com.android.apksig.internal.jar.ManifestWriter.CRLF
            r1.write(r0)
            return
    }
}
