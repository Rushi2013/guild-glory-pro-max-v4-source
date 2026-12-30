package com.android.apksig.internal.jar;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class ManifestParser {
    private static final byte[] EMPTY_BYTE_ARRAY = null;
    private byte[] mBufferedLine;
    private int mEndOffset;
    private final byte[] mManifest;
    private int mOffset;

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class Attribute {
        private final java.lang.String mName;
        private final java.lang.String mValue;

        public Attribute(java.lang.String r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.mName = r1
                r0.mValue = r2
                return
        }

        public java.lang.String getName() {
                r1 = this;
                java.lang.String r0 = r1.mName
                return r0
        }

        public java.lang.String getValue() {
                r1 = this;
                java.lang.String r0 = r1.mValue
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class Section {
        private final java.util.List<com.android.apksig.internal.jar.ManifestParser.Attribute> mAttributes;
        private final java.lang.String mName;
        private final int mSizeBytes;
        private final int mStartOffset;

        public Section(int r5, int r6, java.util.List<com.android.apksig.internal.jar.ManifestParser.Attribute> r7) {
                r4 = this;
                r4.<init>()
                r4.mStartOffset = r5
                r4.mSizeBytes = r6
                r0 = 0
                boolean r1 = r7.isEmpty()
                if (r1 != 0) goto L25
                r1 = 0
                java.lang.Object r1 = r7.get(r1)
                com.android.apksig.internal.jar.ManifestParser$Attribute r1 = (com.android.apksig.internal.jar.ManifestParser.Attribute) r1
                java.lang.String r2 = "Name"
                java.lang.String r3 = r1.getName()
                boolean r2 = r2.equalsIgnoreCase(r3)
                if (r2 == 0) goto L25
                java.lang.String r0 = r1.getValue()
            L25:
                r4.mName = r0
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>(r7)
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                r4.mAttributes = r1
                return
        }

        public java.lang.String getAttributeValue(java.lang.String r4) {
                r3 = this;
                java.util.List<com.android.apksig.internal.jar.ManifestParser$Attribute> r0 = r3.mAttributes
                java.util.Iterator r0 = r0.iterator()
            L6:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L22
                java.lang.Object r1 = r0.next()
                com.android.apksig.internal.jar.ManifestParser$Attribute r1 = (com.android.apksig.internal.jar.ManifestParser.Attribute) r1
                java.lang.String r2 = r1.getName()
                boolean r2 = r2.equalsIgnoreCase(r4)
                if (r2 == 0) goto L21
                java.lang.String r0 = r1.getValue()
                return r0
            L21:
                goto L6
            L22:
                r0 = 0
                return r0
        }

        public java.lang.String getAttributeValue(java.util.jar.Attributes.Name r2) {
                r1 = this;
                java.lang.String r0 = r2.toString()
                java.lang.String r0 = r1.getAttributeValue(r0)
                return r0
        }

        public java.util.List<com.android.apksig.internal.jar.ManifestParser.Attribute> getAttributes() {
                r1 = this;
                java.util.List<com.android.apksig.internal.jar.ManifestParser$Attribute> r0 = r1.mAttributes
                return r0
        }

        public java.lang.String getName() {
                r1 = this;
                java.lang.String r0 = r1.mName
                return r0
        }

        public int getSizeBytes() {
                r1 = this;
                int r0 = r1.mSizeBytes
                return r0
        }

        public int getStartOffset() {
                r1 = this;
                int r0 = r1.mStartOffset
                return r0
        }
    }

    static {
            r0 = 0
            byte[] r0 = new byte[r0]
            com.android.apksig.internal.jar.ManifestParser.EMPTY_BYTE_ARRAY = r0
            return
    }

    public ManifestParser(byte[] r3) {
            r2 = this;
            r0 = 0
            int r1 = r3.length
            r2.<init>(r3, r0, r1)
            return
    }

    public ManifestParser(byte[] r2, int r3, int r4) {
            r1 = this;
            r1.<init>()
            r1.mManifest = r2
            r1.mOffset = r3
            int r0 = r3 + r4
            r1.mEndOffset = r0
            return
    }

    private static byte[] concat(byte[] r3, byte[] r4, int r5, int r6) {
            int r0 = r3.length
            int r0 = r0 + r6
            byte[] r0 = new byte[r0]
            r1 = 0
            int r2 = r3.length
            java.lang.System.arraycopy(r3, r1, r0, r1, r2)
            int r1 = r3.length
            java.lang.System.arraycopy(r4, r5, r0, r1, r6)
            return r0
    }

    private static com.android.apksig.internal.jar.ManifestParser.Attribute parseAttr(java.lang.String r4) {
            java.lang.String r0 = ": "
            int r1 = r4.indexOf(r0)
            r2 = -1
            if (r1 != r2) goto L11
            com.android.apksig.internal.jar.ManifestParser$Attribute r0 = new com.android.apksig.internal.jar.ManifestParser$Attribute
            java.lang.String r2 = ""
            r0.<init>(r4, r2)
            return r0
        L11:
            com.android.apksig.internal.jar.ManifestParser$Attribute r2 = new com.android.apksig.internal.jar.ManifestParser$Attribute
            r3 = 0
            java.lang.String r3 = r4.substring(r3, r1)
            int r0 = r0.length()
            int r0 = r0 + r1
            java.lang.String r0 = r4.substring(r0)
            r2.<init>(r3, r0)
            return r2
    }

    private java.lang.String readAttribute() {
            r3 = this;
            byte[] r0 = r3.readAttributeBytes()
            if (r0 != 0) goto L8
            r1 = 0
            return r1
        L8:
            int r1 = r0.length
            if (r1 != 0) goto Le
            java.lang.String r1 = ""
            return r1
        Le:
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8
            r1.<init>(r0, r2)
            return r1
    }

    private byte[] readAttributeBytes() {
            r6 = this;
            byte[] r0 = r6.mBufferedLine
            r1 = 0
            if (r0 == 0) goto Lf
            byte[] r0 = r6.mBufferedLine
            int r0 = r0.length
            if (r0 != 0) goto Lf
            r6.mBufferedLine = r1
            byte[] r0 = com.android.apksig.internal.jar.ManifestParser.EMPTY_BYTE_ARRAY
            return r0
        Lf:
            byte[] r0 = r6.readLine()
            if (r0 != 0) goto L1f
            byte[] r2 = r6.mBufferedLine
            if (r2 == 0) goto L1e
            byte[] r2 = r6.mBufferedLine
            r6.mBufferedLine = r1
            return r2
        L1e:
            return r1
        L1f:
            int r2 = r0.length
            if (r2 != 0) goto L30
            byte[] r1 = r6.mBufferedLine
            if (r1 == 0) goto L2d
            byte[] r1 = r6.mBufferedLine
            byte[] r2 = com.android.apksig.internal.jar.ManifestParser.EMPTY_BYTE_ARRAY
            r6.mBufferedLine = r2
            return r1
        L2d:
            byte[] r1 = com.android.apksig.internal.jar.ManifestParser.EMPTY_BYTE_ARRAY
            return r1
        L30:
            byte[] r2 = r6.mBufferedLine
            r3 = 32
            r4 = 0
            r5 = 1
            if (r2 != 0) goto L3a
            r1 = r0
            goto L4c
        L3a:
            int r2 = r0.length
            if (r2 == 0) goto L69
            r2 = r0[r4]
            if (r2 == r3) goto L42
            goto L69
        L42:
            byte[] r2 = r6.mBufferedLine
            r6.mBufferedLine = r1
            int r1 = r0.length
            int r1 = r1 - r5
            byte[] r1 = concat(r2, r0, r5, r1)
        L4c:
            byte[] r0 = r6.readLine()
            if (r0 != 0) goto L53
            return r1
        L53:
            int r2 = r0.length
            if (r2 != 0) goto L5b
            byte[] r2 = com.android.apksig.internal.jar.ManifestParser.EMPTY_BYTE_ARRAY
            r6.mBufferedLine = r2
            return r1
        L5b:
            r2 = r0[r4]
            if (r2 != r3) goto L66
            int r2 = r0.length
            int r2 = r2 - r5
            byte[] r1 = concat(r1, r0, r5, r2)
            goto L4c
        L66:
            r6.mBufferedLine = r0
            return r1
        L69:
            byte[] r1 = r6.mBufferedLine
            r6.mBufferedLine = r0
            return r1
    }

    private byte[] readLine() {
            r8 = this;
            int r0 = r8.mOffset
            int r1 = r8.mEndOffset
            if (r0 < r1) goto L8
            r0 = 0
            return r0
        L8:
            int r0 = r8.mOffset
            r1 = -1
            r2 = -1
            r3 = r0
        Ld:
            int r4 = r8.mEndOffset
            if (r3 >= r4) goto L36
            byte[] r4 = r8.mManifest
            r4 = r4[r3]
            r5 = 13
            r6 = 10
            if (r4 != r5) goto L2d
            r1 = r3
            int r5 = r3 + 1
            int r7 = r8.mEndOffset
            if (r5 >= r7) goto L2b
            byte[] r7 = r8.mManifest
            r7 = r7[r5]
            if (r7 != r6) goto L2b
            int r2 = r5 + 1
            goto L36
        L2b:
            r2 = r5
            goto L36
        L2d:
            if (r4 != r6) goto L33
            r1 = r3
            int r2 = r3 + 1
            goto L36
        L33:
            int r3 = r3 + 1
            goto Ld
        L36:
            r3 = -1
            if (r1 != r3) goto L3d
            int r1 = r8.mEndOffset
            int r2 = r8.mEndOffset
        L3d:
            r8.mOffset = r2
            if (r1 != r0) goto L44
            byte[] r3 = com.android.apksig.internal.jar.ManifestParser.EMPTY_BYTE_ARRAY
            return r3
        L44:
            byte[] r3 = r8.mManifest
            byte[] r3 = java.util.Arrays.copyOfRange(r3, r0, r1)
            return r3
    }

    public java.util.List<com.android.apksig.internal.jar.ManifestParser.Section> readAllSections() {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            com.android.apksig.internal.jar.ManifestParser$Section r1 = r3.readSection()
            r2 = r1
            if (r1 == 0) goto L10
            r0.add(r2)
            goto L5
        L10:
            return r0
    }

    public com.android.apksig.internal.jar.ManifestParser.Section readSection() {
            r6 = this;
        L1:
            int r0 = r6.mOffset
            java.lang.String r1 = r6.readAttribute()
            if (r1 != 0) goto Lb
            r2 = 0
            return r2
        Lb:
            int r2 = r1.length()
            if (r2 == 0) goto L1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.android.apksig.internal.jar.ManifestParser$Attribute r3 = parseAttr(r1)
            r2.add(r3)
        L1d:
            java.lang.String r1 = r6.readAttribute()
            if (r1 == 0) goto L32
            int r3 = r1.length()
            if (r3 != 0) goto L2a
            goto L32
        L2a:
            com.android.apksig.internal.jar.ManifestParser$Attribute r3 = parseAttr(r1)
            r2.add(r3)
            goto L1d
        L32:
            int r3 = r6.mOffset
            int r4 = r3 - r0
            com.android.apksig.internal.jar.ManifestParser$Section r5 = new com.android.apksig.internal.jar.ManifestParser$Section
            r5.<init>(r0, r4, r2)
            return r5
    }
}
