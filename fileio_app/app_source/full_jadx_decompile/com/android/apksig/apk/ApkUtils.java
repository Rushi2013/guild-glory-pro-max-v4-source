package com.android.apksig.apk;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public abstract class ApkUtils {
    public static final java.lang.String ANDROID_MANIFEST_ZIP_ENTRY_NAME = "AndroidManifest.xml";
    private static final int DEBUGGABLE_ATTR_ID = 16842767;
    private static final java.lang.String MANIFEST_ELEMENT_TAG = "manifest";
    private static final int MIN_SDK_VERSION_ATTR_ID = 16843276;
    public static final java.lang.String SOURCE_STAMP_CERTIFICATE_HASH_ZIP_ENTRY_NAME = "stamp-cert-sha256";
    private static final int TARGET_SANDBOX_VERSION_ATTR_ID = 16844108;
    private static final int TARGET_SDK_VERSION_ATTR_ID = 16843376;
    private static final java.lang.String USES_SDK_ELEMENT_TAG = "uses-sdk";
    private static final int VERSION_CODE_ATTR_ID = 16843291;
    private static final int VERSION_CODE_MAJOR_ATTR_ID = 16844150;

    /* renamed from: com.android.apksig.apk.ApkUtils$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class ApkSigningBlock extends com.android.apksig.apk.ApkUtilsLite.ApkSigningBlock {
        public ApkSigningBlock(long r1, com.android.apksig.util.DataSource r3) {
                r0 = this;
                r0.<init>(r1, r3)
                return
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class CodenamesLazyInitializer {
        private static final java.util.Comparator<com.android.apksig.internal.util.Pair<java.lang.Character, java.lang.Integer>> CODENAME_FIRST_CHAR_COMPARATOR = null;
        private static final com.android.apksig.internal.util.Pair<java.lang.Character, java.lang.Integer>[] SORTED_CODENAMES_FIRST_CHAR_TO_API_LEVEL = null;

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        private static class ByFirstComparator implements java.util.Comparator<com.android.apksig.internal.util.Pair<java.lang.Character, java.lang.Integer>> {
            private ByFirstComparator() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            /* synthetic */ ByFirstComparator(com.android.apksig.apk.ApkUtils.AnonymousClass1 r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            /* renamed from: compare  reason: avoid collision after fix types in other method */
            public int compare2(com.android.apksig.internal.util.Pair<java.lang.Character, java.lang.Integer> r4, com.android.apksig.internal.util.Pair<java.lang.Character, java.lang.Integer> r5) {
                    r3 = this;
                    java.lang.Object r0 = r4.getFirst()
                    java.lang.Character r0 = (java.lang.Character) r0
                    char r0 = r0.charValue()
                    java.lang.Object r1 = r5.getFirst()
                    java.lang.Character r1 = (java.lang.Character) r1
                    char r1 = r1.charValue()
                    int r2 = r0 - r1
                    return r2
            }

            @Override // java.util.Comparator
            public /* bridge */ /* synthetic */ int compare(com.android.apksig.internal.util.Pair<java.lang.Character, java.lang.Integer> r1, com.android.apksig.internal.util.Pair<java.lang.Character, java.lang.Integer> r2) {
                    r0 = this;
                    com.android.apksig.internal.util.Pair r1 = (com.android.apksig.internal.util.Pair) r1
                    com.android.apksig.internal.util.Pair r2 = (com.android.apksig.internal.util.Pair) r2
                    int r1 = r0.compare2(r1, r2)
                    return r1
            }
        }

        static {
                r0 = 13
                com.android.apksig.internal.util.Pair[] r1 = new com.android.apksig.internal.util.Pair[r0]
                r2 = 67
                java.lang.Character r2 = java.lang.Character.valueOf(r2)
                r3 = 2
                java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
                com.android.apksig.internal.util.Pair r2 = com.android.apksig.internal.util.Pair.of(r2, r4)
                r4 = 0
                r1[r4] = r2
                r2 = 68
                java.lang.Character r2 = java.lang.Character.valueOf(r2)
                r4 = 3
                java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
                com.android.apksig.internal.util.Pair r2 = com.android.apksig.internal.util.Pair.of(r2, r5)
                r5 = 1
                r1[r5] = r2
                r2 = 69
                java.lang.Character r2 = java.lang.Character.valueOf(r2)
                r5 = 4
                java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
                com.android.apksig.internal.util.Pair r2 = com.android.apksig.internal.util.Pair.of(r2, r6)
                r1[r3] = r2
                r2 = 70
                java.lang.Character r2 = java.lang.Character.valueOf(r2)
                r3 = 7
                java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
                com.android.apksig.internal.util.Pair r2 = com.android.apksig.internal.util.Pair.of(r2, r6)
                r1[r4] = r2
                r2 = 71
                java.lang.Character r2 = java.lang.Character.valueOf(r2)
                r4 = 8
                java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
                com.android.apksig.internal.util.Pair r2 = com.android.apksig.internal.util.Pair.of(r2, r6)
                r1[r5] = r2
                r2 = 72
                java.lang.Character r2 = java.lang.Character.valueOf(r2)
                r5 = 10
                java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
                com.android.apksig.internal.util.Pair r2 = com.android.apksig.internal.util.Pair.of(r2, r6)
                r6 = 5
                r1[r6] = r2
                r2 = 73
                java.lang.Character r2 = java.lang.Character.valueOf(r2)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                com.android.apksig.internal.util.Pair r0 = com.android.apksig.internal.util.Pair.of(r2, r0)
                r2 = 6
                r1[r2] = r0
                r0 = 74
                java.lang.Character r0 = java.lang.Character.valueOf(r0)
                r2 = 15
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                com.android.apksig.internal.util.Pair r0 = com.android.apksig.internal.util.Pair.of(r0, r2)
                r1[r3] = r0
                r0 = 75
                java.lang.Character r0 = java.lang.Character.valueOf(r0)
                r2 = 18
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                com.android.apksig.internal.util.Pair r0 = com.android.apksig.internal.util.Pair.of(r0, r2)
                r1[r4] = r0
                r0 = 76
                java.lang.Character r0 = java.lang.Character.valueOf(r0)
                r2 = 20
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                com.android.apksig.internal.util.Pair r0 = com.android.apksig.internal.util.Pair.of(r0, r2)
                r2 = 9
                r1[r2] = r0
                r0 = 77
                java.lang.Character r0 = java.lang.Character.valueOf(r0)
                r2 = 22
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                com.android.apksig.internal.util.Pair r0 = com.android.apksig.internal.util.Pair.of(r0, r2)
                r1[r5] = r0
                r0 = 78
                java.lang.Character r0 = java.lang.Character.valueOf(r0)
                r2 = 23
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                com.android.apksig.internal.util.Pair r0 = com.android.apksig.internal.util.Pair.of(r0, r2)
                r2 = 11
                r1[r2] = r0
                r0 = 79
                java.lang.Character r0 = java.lang.Character.valueOf(r0)
                r2 = 25
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                com.android.apksig.internal.util.Pair r0 = com.android.apksig.internal.util.Pair.of(r0, r2)
                r2 = 12
                r1[r2] = r0
                com.android.apksig.apk.ApkUtils.CodenamesLazyInitializer.SORTED_CODENAMES_FIRST_CHAR_TO_API_LEVEL = r1
                com.android.apksig.apk.ApkUtils$CodenamesLazyInitializer$ByFirstComparator r0 = new com.android.apksig.apk.ApkUtils$CodenamesLazyInitializer$ByFirstComparator
                r1 = 0
                r0.<init>(r1)
                com.android.apksig.apk.ApkUtils.CodenamesLazyInitializer.CODENAME_FIRST_CHAR_COMPARATOR = r0
                return
        }

        private CodenamesLazyInitializer() {
                r0 = this;
                r0.<init>()
                return
        }

        static /* synthetic */ com.android.apksig.internal.util.Pair[] access$100() {
                com.android.apksig.internal.util.Pair<java.lang.Character, java.lang.Integer>[] r0 = com.android.apksig.apk.ApkUtils.CodenamesLazyInitializer.SORTED_CODENAMES_FIRST_CHAR_TO_API_LEVEL
                return r0
        }

        static /* synthetic */ java.util.Comparator access$200() {
                java.util.Comparator<com.android.apksig.internal.util.Pair<java.lang.Character, java.lang.Integer>> r0 = com.android.apksig.apk.ApkUtils.CodenamesLazyInitializer.CODENAME_FIRST_CHAR_COMPARATOR
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class ZipSections extends com.android.apksig.zip.ZipSections {
        public ZipSections(long r1, long r3, int r5, long r6, java.nio.ByteBuffer r8) {
                r0 = this;
                r0.<init>(r1, r3, r5, r6, r8)
                return
        }
    }

    private ApkUtils() {
            r0 = this;
            r0.<init>()
            return
    }

    public static byte[] computeSha256DigestBytes(byte[] r1) {
            byte[] r0 = com.android.apksig.apk.ApkUtilsLite.computeSha256DigestBytes(r1)
            return r0
    }

    public static com.android.apksig.apk.ApkUtils.ApkSigningBlock findApkSigningBlock(com.android.apksig.util.DataSource r3) throws com.android.apksig.apk.ApkFormatException, java.io.IOException, com.android.apksig.apk.ApkSigningBlockNotFoundException {
            com.android.apksig.apk.ApkUtils$ZipSections r0 = findZipSections(r3)     // Catch: com.android.apksig.zip.ZipFormatException -> La
            com.android.apksig.apk.ApkUtils$ApkSigningBlock r1 = findApkSigningBlock(r3, r0)
            return r1
        La:
            r0 = move-exception
            com.android.apksig.apk.ApkFormatException r1 = new com.android.apksig.apk.ApkFormatException
            java.lang.String r2 = "Malformed APK: not a ZIP archive"
            r1.<init>(r2, r0)
            throw r1
    }

    public static com.android.apksig.apk.ApkUtils.ApkSigningBlock findApkSigningBlock(com.android.apksig.util.DataSource r5, com.android.apksig.apk.ApkUtils.ZipSections r6) throws java.io.IOException, com.android.apksig.apk.ApkSigningBlockNotFoundException {
            com.android.apksig.apk.ApkUtilsLite$ApkSigningBlock r0 = com.android.apksig.apk.ApkUtilsLite.findApkSigningBlock(r5, r6)
            com.android.apksig.apk.ApkUtils$ApkSigningBlock r1 = new com.android.apksig.apk.ApkUtils$ApkSigningBlock
            long r2 = r0.getStartOffset()
            com.android.apksig.util.DataSource r4 = r0.getContents()
            r1.<init>(r2, r4)
            return r1
    }

    public static com.android.apksig.apk.ApkUtils.ZipSections findZipSections(com.android.apksig.util.DataSource r11) throws java.io.IOException, com.android.apksig.zip.ZipFormatException {
            com.android.apksig.zip.ZipSections r0 = com.android.apksig.apk.ApkUtilsLite.findZipSections(r11)
            com.android.apksig.apk.ApkUtils$ZipSections r10 = new com.android.apksig.apk.ApkUtils$ZipSections
            long r2 = r0.getZipCentralDirectoryOffset()
            long r4 = r0.getZipCentralDirectorySizeBytes()
            int r6 = r0.getZipCentralDirectoryRecordCount()
            long r7 = r0.getZipEndOfCentralDirectoryOffset()
            java.nio.ByteBuffer r9 = r0.getZipEndOfCentralDirectory()
            r1 = r10
            r1.<init>(r2, r4, r6, r7, r9)
            return r10
    }

    public static java.nio.ByteBuffer getAndroidManifest(com.android.apksig.util.DataSource r7) throws java.io.IOException, com.android.apksig.apk.ApkFormatException {
            com.android.apksig.apk.ApkUtils$ZipSections r0 = findZipSections(r7)     // Catch: com.android.apksig.zip.ZipFormatException -> L55
            java.util.List r1 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.parseZipCentralDirectory(r7, r0)
            r2 = 0
            java.util.Iterator r3 = r1.iterator()
        Lf:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L2a
            java.lang.Object r4 = r3.next()
            com.android.apksig.internal.zip.CentralDirectoryRecord r4 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r4
            java.lang.String r5 = "AndroidManifest.xml"
            java.lang.String r6 = r4.getName()
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L29
            r2 = r4
            goto L2a
        L29:
            goto Lf
        L2a:
            if (r2 == 0) goto L4d
            r3 = 0
            long r5 = r0.getZipCentralDirectoryOffset()
            com.android.apksig.util.DataSource r3 = r7.slice(r3, r5)
            long r4 = r3.size()     // Catch: com.android.apksig.zip.ZipFormatException -> L44
            byte[] r4 = com.android.apksig.internal.zip.LocalFileRecord.getUncompressedData(r3, r2, r4)     // Catch: com.android.apksig.zip.ZipFormatException -> L44
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.wrap(r4)     // Catch: com.android.apksig.zip.ZipFormatException -> L44
            return r4
        L44:
            r4 = move-exception
            com.android.apksig.apk.ApkFormatException r5 = new com.android.apksig.apk.ApkFormatException
            java.lang.String r6 = "Failed to read AndroidManifest.xml"
            r5.<init>(r6, r4)
            throw r5
        L4d:
            com.android.apksig.apk.ApkFormatException r3 = new com.android.apksig.apk.ApkFormatException
            java.lang.String r4 = "Missing AndroidManifest.xml"
            r3.<init>(r4)
            throw r3
        L55:
            r0 = move-exception
            com.android.apksig.apk.ApkFormatException r1 = new com.android.apksig.apk.ApkFormatException
            java.lang.String r2 = "Not a valid ZIP archive"
            r1.<init>(r2, r0)
            throw r1
    }

    private static int getAttributeValueFromBinaryAndroidManifest(java.nio.ByteBuffer r11, java.lang.String r12, int r13) throws com.android.apksig.apk.ApkFormatException {
            java.lang.String r0 = " under element "
            java.lang.String r1 = "0x%08X"
            if (r12 == 0) goto Lea
            com.android.apksig.internal.apk.AndroidBinXmlParser r2 = new com.android.apksig.internal.apk.AndroidBinXmlParser     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            r2.<init>(r11)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            int r3 = r2.getEventType()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
        Lf:
            r4 = 2
            r5 = 0
            r6 = 1
            if (r3 == r4) goto L7b
            r4 = 3
            if (r3 != r4) goto L75
            java.lang.String r4 = r2.getName()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            boolean r4 = r12.equals(r4)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            if (r4 == 0) goto L75
            r4 = 0
        L22:
            int r7 = r2.getAttributeCount()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            if (r4 >= r7) goto L75
            int r7 = r2.getAttributeNameResourceId(r4)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            if (r7 != r13) goto L72
            int r7 = r2.getAttributeValueType(r4)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            switch(r7) {
                case 1: goto L38;
                case 2: goto L38;
                default: goto L35;
            }     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
        L35:
            com.android.apksig.apk.ApkFormatException r8 = new com.android.apksig.apk.ApkFormatException     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            goto L3d
        L38:
            int r0 = r2.getAttributeIntValue(r4)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            return r0
        L3d:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            r9.<init>()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.String r10 = "Unsupported value type, "
            java.lang.StringBuilder r9 = r9.append(r10)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.StringBuilder r9 = r9.append(r7)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.String r10 = ", for attribute "
            java.lang.StringBuilder r9 = r9.append(r10)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.Integer r10 = java.lang.Integer.valueOf(r13)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            r6[r5] = r10     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.String r5 = java.lang.String.format(r1, r6)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.StringBuilder r5 = r9.append(r5)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.StringBuilder r5 = r5.append(r0)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.StringBuilder r5 = r5.append(r12)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.String r5 = r5.toString()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            r8.<init>(r5)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            throw r8     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
        L72:
            int r4 = r4 + 1
            goto L22
        L75:
            int r4 = r2.next()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            r3 = r4
            goto Lf
        L7b:
            com.android.apksig.apk.ApkFormatException r4 = new com.android.apksig.apk.ApkFormatException     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            r7.<init>()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.String r8 = "Failed to determine APK's "
            java.lang.StringBuilder r7 = r7.append(r8)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.StringBuilder r7 = r7.append(r12)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.String r8 = " attribute "
            java.lang.StringBuilder r7 = r7.append(r8)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.Integer r8 = java.lang.Integer.valueOf(r13)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            r6[r5] = r8     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.String r5 = java.lang.String.format(r1, r6)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.StringBuilder r5 = r7.append(r5)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.String r6 = " value"
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            java.lang.String r5 = r5.toString()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            r4.<init>(r5)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
            throw r4     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> Lb0
        Lb0:
            r2 = move-exception
            com.android.apksig.apk.ApkFormatException r3 = new com.android.apksig.apk.ApkFormatException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Unable to determine value for attribute "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r13)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r1 = java.lang.String.format(r1, r5)
            java.lang.StringBuilder r1 = r4.append(r1)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.StringBuilder r0 = r0.append(r12)
            java.lang.String r1 = "; malformed binary resource: "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "AndroidManifest.xml"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3.<init>(r0, r2)
            throw r3
        Lea:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "elementName cannot be null"
            r0.<init>(r1)
            throw r0
    }

    public static boolean getDebuggableFromBinaryAndroidManifest(java.nio.ByteBuffer r7) throws com.android.apksig.apk.ApkFormatException {
            com.android.apksig.internal.apk.AndroidBinXmlParser r0 = new com.android.apksig.internal.apk.AndroidBinXmlParser     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
            r0.<init>(r7)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
            int r1 = r0.getEventType()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
        L9:
            r2 = 2
            r3 = 0
            if (r1 == r2) goto L7c
            r4 = 3
            if (r1 != r4) goto L76
            int r4 = r0.getDepth()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
            if (r4 != r2) goto L76
            java.lang.String r2 = "application"
            java.lang.String r4 = r0.getName()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
            boolean r2 = r2.equals(r4)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
            if (r2 == 0) goto L76
            java.lang.String r2 = r0.getNamespace()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
            boolean r2 = r2.isEmpty()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
            if (r2 == 0) goto L76
            r2 = 0
        L2d:
            int r4 = r0.getAttributeCount()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
            if (r2 >= r4) goto L75
            int r4 = r0.getAttributeNameResourceId(r2)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
            r5 = 16842767(0x101000f, float:2.36936E-38)
            if (r4 != r5) goto L72
            int r4 = r0.getAttributeValueType(r2)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
            switch(r4) {
                case 1: goto L4e;
                case 2: goto L4e;
                case 3: goto L46;
                case 4: goto L4e;
                default: goto L43;
            }     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
        L43:
            com.android.apksig.apk.ApkFormatException r3 = new com.android.apksig.apk.ApkFormatException     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
            goto L6c
        L46:
            com.android.apksig.apk.ApkFormatException r3 = new com.android.apksig.apk.ApkFormatException     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
            java.lang.String r5 = "Unable to determine whether APK is debuggable: AndroidManifest.xml's android:debuggable attribute references a resource. References are not supported for security reasons. Only constant boolean, string and int values are supported."
            r3.<init>(r5)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
            throw r3     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
        L4e:
            java.lang.String r5 = r0.getAttributeStringValue(r2)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
            java.lang.String r6 = "true"
            boolean r6 = r6.equals(r5)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
            if (r6 != 0) goto L6a
            java.lang.String r6 = "TRUE"
            boolean r6 = r6.equals(r5)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
            if (r6 != 0) goto L6a
            java.lang.String r6 = "1"
            boolean r6 = r6.equals(r5)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
            if (r6 == 0) goto L6b
        L6a:
            r3 = 1
        L6b:
            return r3
        L6c:
            java.lang.String r5 = "Unable to determine whether APK is debuggable: AndroidManifest.xml's android:debuggable attribute uses unsupported value type. Only boolean, string and int values are supported."
            r3.<init>(r5)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
            throw r3     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
        L72:
            int r2 = r2 + 1
            goto L2d
        L75:
            return r3
        L76:
            int r2 = r0.next()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L7d
            r1 = r2
            goto L9
        L7c:
            return r3
        L7d:
            r0 = move-exception
            com.android.apksig.apk.ApkFormatException r1 = new com.android.apksig.apk.ApkFormatException
            java.lang.String r2 = "Unable to determine whether APK is debuggable: malformed binary resource: AndroidManifest.xml"
            r1.<init>(r2, r0)
            throw r1
    }

    public static long getLongVersionCodeFromBinaryAndroidManifest(java.nio.ByteBuffer r7) throws com.android.apksig.apk.ApkFormatException {
            int r0 = getVersionCodeFromBinaryAndroidManifest(r7)
            r1 = 0
            r7.rewind()     // Catch: com.android.apksig.apk.ApkFormatException -> L14
            java.lang.String r3 = "manifest"
            r4 = 16844150(0x1010576, float:2.3697476E-38)
            int r3 = getAttributeValueFromBinaryAndroidManifest(r7, r3, r4)     // Catch: com.android.apksig.apk.ApkFormatException -> L14
            long r1 = (long) r3
            goto L15
        L14:
            r3 = move-exception
        L15:
            r3 = 32
            long r3 = r1 << r3
            long r5 = (long) r0
            long r3 = r3 | r5
            return r3
    }

    static int getMinSdkVersionForCodename(java.lang.String r8) throws com.android.apksig.apk.CodenameMinSdkVersionException {
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L9
            r0 = 32
            goto Le
        L9:
            r0 = 0
            char r0 = r8.charAt(r0)
        Le:
            r1 = 65
            if (r0 < r1) goto L5d
            r1 = 90
            if (r0 > r1) goto L5d
            com.android.apksig.internal.util.Pair[] r1 = com.android.apksig.apk.ApkUtils.CodenamesLazyInitializer.access$100()
            java.lang.Character r2 = java.lang.Character.valueOf(r0)
            r3 = 0
            com.android.apksig.internal.util.Pair r2 = com.android.apksig.internal.util.Pair.of(r2, r3)
            java.util.Comparator r3 = com.android.apksig.apk.ApkUtils.CodenamesLazyInitializer.access$200()
            int r2 = java.util.Arrays.binarySearch(r1, r2, r3)
            if (r2 < 0) goto L3b
            r3 = r1[r2]
            java.lang.Object r3 = r3.getSecond()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            return r3
        L3b:
            int r3 = (-1) - r2
            if (r3 != 0) goto L41
            r4 = 1
            return r4
        L41:
            int r4 = r3 + (-1)
            r4 = r1[r4]
            java.lang.Object r5 = r4.getFirst()
            java.lang.Character r5 = (java.lang.Character) r5
            char r5 = r5.charValue()
            java.lang.Object r6 = r4.getSecond()
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int r7 = r0 - r5
            int r7 = r7 + r6
            return r7
        L5d:
            com.android.apksig.apk.CodenameMinSdkVersionException r1 = new com.android.apksig.apk.CodenameMinSdkVersionException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Unable to determine APK's minimum supported Android platform version : Unsupported codename in AndroidManifest.xml's minSdkVersion: \""
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r8)
            java.lang.String r3 = "\""
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2, r8)
            throw r1
    }

    public static int getMinSdkVersionFromBinaryAndroidManifest(java.nio.ByteBuffer r8) throws com.android.apksig.apk.MinSdkVersionException {
            r0 = 1
            com.android.apksig.internal.apk.AndroidBinXmlParser r1 = new com.android.apksig.internal.apk.AndroidBinXmlParser     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
            r1.<init>(r8)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
            int r2 = r1.getEventType()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
        La:
            r3 = 2
            if (r2 == r3) goto L6c
            r4 = 3
            if (r2 != r4) goto L66
            int r4 = r1.getDepth()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
            if (r4 != r3) goto L66
            java.lang.String r3 = "uses-sdk"
            java.lang.String r4 = r1.getName()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
            boolean r3 = r3.equals(r4)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
            if (r3 == 0) goto L66
            java.lang.String r3 = r1.getNamespace()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
            boolean r3 = r3.isEmpty()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
            if (r3 == 0) goto L66
            r3 = 1
            r4 = 0
        L2e:
            int r5 = r1.getAttributeCount()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
            if (r4 >= r5) goto L61
            int r5 = r1.getAttributeNameResourceId(r4)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
            r6 = 16843276(0x101020c, float:2.3695027E-38)
            if (r5 != r6) goto L5e
            int r5 = r1.getAttributeValueType(r4)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
            switch(r5) {
                case 1: goto L4d;
                case 2: goto L47;
                default: goto L44;
            }     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
        L44:
            com.android.apksig.apk.MinSdkVersionException r6 = new com.android.apksig.apk.MinSdkVersionException     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
            goto L58
        L47:
            int r6 = r1.getAttributeIntValue(r4)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
            r3 = r6
            goto L61
        L4d:
            java.lang.String r6 = r1.getAttributeStringValue(r4)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
            int r6 = getMinSdkVersionForCodename(r6)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
            r3 = r6
            goto L61
        L58:
            java.lang.String r7 = "Unable to determine APK's minimum supported Android: unsupported value type in AndroidManifest.xml's minSdkVersion. Only integer values supported."
            r6.<init>(r7)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
            throw r6     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
        L5e:
            int r4 = r4 + 1
            goto L2e
        L61:
            int r4 = java.lang.Math.max(r0, r3)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
            r0 = r4
        L66:
            int r3 = r1.next()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L6d
            r2 = r3
            goto La
        L6c:
            return r0
        L6d:
            r0 = move-exception
            com.android.apksig.apk.MinSdkVersionException r1 = new com.android.apksig.apk.MinSdkVersionException
            java.lang.String r2 = "Unable to determine APK's minimum supported Android platform version: malformed binary resource: AndroidManifest.xml"
            r1.<init>(r2, r0)
            throw r1
    }

    public static java.lang.String getPackageNameFromBinaryAndroidManifest(java.nio.ByteBuffer r6) throws com.android.apksig.apk.ApkFormatException {
            com.android.apksig.internal.apk.AndroidBinXmlParser r0 = new com.android.apksig.internal.apk.AndroidBinXmlParser     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L5a
            r0.<init>(r6)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L5a
            int r1 = r0.getEventType()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L5a
        L9:
            r2 = 2
            r3 = 0
            if (r1 == r2) goto L59
            r2 = 3
            if (r1 != r2) goto L53
            int r2 = r0.getDepth()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L5a
            r4 = 1
            if (r2 != r4) goto L53
            java.lang.String r2 = "manifest"
            java.lang.String r4 = r0.getName()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L5a
            boolean r2 = r2.equals(r4)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L5a
            if (r2 == 0) goto L53
            java.lang.String r2 = r0.getNamespace()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L5a
            boolean r2 = r2.isEmpty()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L5a
            if (r2 == 0) goto L53
            r2 = 0
        L2e:
            int r4 = r0.getAttributeCount()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L5a
            if (r2 >= r4) goto L52
            java.lang.String r4 = "package"
            java.lang.String r5 = r0.getAttributeName(r2)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L5a
            boolean r4 = r4.equals(r5)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L5a
            if (r4 == 0) goto L4f
            java.lang.String r4 = r0.getNamespace()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L5a
            boolean r4 = r4.isEmpty()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L5a
            if (r4 == 0) goto L4f
            java.lang.String r3 = r0.getAttributeStringValue(r2)     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L5a
            return r3
        L4f:
            int r2 = r2 + 1
            goto L2e
        L52:
            return r3
        L53:
            int r2 = r0.next()     // Catch: com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException -> L5a
            r1 = r2
            goto L9
        L59:
            return r3
        L5a:
            r0 = move-exception
            com.android.apksig.apk.ApkFormatException r1 = new com.android.apksig.apk.ApkFormatException
            java.lang.String r2 = "Unable to determine APK package name: malformed binary resource: AndroidManifest.xml"
            r1.<init>(r2, r0)
            throw r1
    }

    public static int getTargetSandboxVersionFromBinaryAndroidManifest(java.nio.ByteBuffer r2) {
            java.lang.String r0 = "manifest"
            r1 = 16844108(0x101054c, float:2.3697358E-38)
            int r0 = getAttributeValueFromBinaryAndroidManifest(r2, r0, r1)     // Catch: com.android.apksig.apk.ApkFormatException -> La
            return r0
        La:
            r0 = move-exception
            r1 = 1
            return r1
    }

    public static int getTargetSdkVersionFromBinaryAndroidManifest(java.nio.ByteBuffer r3) {
            r0 = 1
            java.lang.String r1 = "uses-sdk"
            r2 = 16843376(0x1010270, float:2.3695307E-38)
            int r1 = getAttributeValueFromBinaryAndroidManifest(r3, r1, r2)     // Catch: com.android.apksig.apk.ApkFormatException -> Lb
            return r1
        Lb:
            r1 = move-exception
            r3.rewind()
            int r1 = getMinSdkVersionFromBinaryAndroidManifest(r3)     // Catch: com.android.apksig.apk.ApkFormatException -> L15
            r0 = r1
            goto L16
        L15:
            r1 = move-exception
        L16:
            return r0
    }

    public static int getVersionCodeFromBinaryAndroidManifest(java.nio.ByteBuffer r2) throws com.android.apksig.apk.ApkFormatException {
            java.lang.String r0 = "manifest"
            r1 = 16843291(0x101021b, float:2.369507E-38)
            int r0 = getAttributeValueFromBinaryAndroidManifest(r2, r0, r1)
            return r0
    }

    public static void setZipEocdCentralDirectoryOffset(java.nio.ByteBuffer r2, long r3) {
            java.nio.ByteBuffer r0 = r2.slice()
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            r0.order(r1)
            com.android.apksig.internal.zip.ZipUtils.setZipEocdCentralDirectoryOffset(r0, r3)
            return
    }

    public static void updateZipEocdCommentLen(java.nio.ByteBuffer r2) {
            java.nio.ByteBuffer r0 = r2.slice()
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            r0.order(r1)
            com.android.apksig.internal.zip.ZipUtils.updateZipEocdCommentLen(r0)
            return
    }
}
