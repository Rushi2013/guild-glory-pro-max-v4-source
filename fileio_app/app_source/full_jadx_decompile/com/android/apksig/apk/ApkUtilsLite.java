package com.android.apksig.apk;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class ApkUtilsLite {
    private static final long APK_SIG_BLOCK_MAGIC_HI = 3617552046287187010L;
    private static final long APK_SIG_BLOCK_MAGIC_LO = 2334950737559900225L;
    private static final int APK_SIG_BLOCK_MIN_SIZE = 32;

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class ApkSigningBlock {
        private final com.android.apksig.util.DataSource mContents;
        private final long mStartOffsetInApk;

        public ApkSigningBlock(long r1, com.android.apksig.util.DataSource r3) {
                r0 = this;
                r0.<init>()
                r0.mStartOffsetInApk = r1
                r0.mContents = r3
                return
        }

        public com.android.apksig.util.DataSource getContents() {
                r1 = this;
                com.android.apksig.util.DataSource r0 = r1.mContents
                return r0
        }

        public long getStartOffset() {
                r2 = this;
                long r0 = r2.mStartOffsetInApk
                return r0
        }
    }

    private ApkUtilsLite() {
            r0 = this;
            r0.<init>()
            return
    }

    public static byte[] computeSha256DigestBytes(byte[] r3) {
            java.lang.String r0 = "SHA-256"
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)     // Catch: java.security.NoSuchAlgorithmException -> Lf
            r0.update(r3)
            byte[] r1 = r0.digest()
            return r1
        Lf:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "SHA-256 is not found"
            r1.<init>(r2, r0)
            throw r1
    }

    public static com.android.apksig.apk.ApkUtilsLite.ApkSigningBlock findApkSigningBlock(com.android.apksig.util.DataSource r19, com.android.apksig.zip.ZipSections r20) throws java.io.IOException, com.android.apksig.apk.ApkSigningBlockNotFoundException {
            r0 = r19
            long r1 = r20.getZipCentralDirectoryOffset()
            long r3 = r20.getZipCentralDirectorySizeBytes()
            long r3 = r3 + r1
            long r5 = r20.getZipEndOfCentralDirectoryOffset()
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L112
            r7 = 32
            int r7 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r7 < 0) goto Lf8
            r7 = 24
            long r7 = r1 - r7
            r9 = 24
            java.nio.ByteBuffer r7 = r0.getByteBuffer(r7, r9)
            java.nio.ByteOrder r8 = java.nio.ByteOrder.LITTLE_ENDIAN
            r7.order(r8)
            r8 = 8
            long r9 = r7.getLong(r8)
            r11 = 2334950737559900225(0x20676953204b5041, double:1.3968830566012645E-152)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto Led
            r9 = 16
            long r9 = r7.getLong(r9)
            r11 = 3617552046287187010(0x3234206b636f6c42, double:7.465385175170059E-67)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto Le9
            r9 = 0
            long r10 = r7.getLong(r9)
            int r12 = r7.capacity()
            long r12 = (long) r12
            int r12 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r12 < 0) goto Lcd
            r12 = 2147483639(0x7ffffff7, double:1.060997891E-314)
            int r12 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r12 > 0) goto Lcd
            r12 = 8
            long r12 = r12 + r10
            int r12 = (int) r12
            long r13 = (long) r12
            long r13 = r1 - r13
            r15 = 0
            int r15 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r15 < 0) goto Lb1
            java.nio.ByteBuffer r8 = r0.getByteBuffer(r13, r8)
            java.nio.ByteOrder r15 = java.nio.ByteOrder.LITTLE_ENDIAN
            r8.order(r15)
            r15 = r5
            long r5 = r8.getLong(r9)
            int r9 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r9 != 0) goto L8a
            com.android.apksig.apk.ApkUtilsLite$ApkSigningBlock r9 = new com.android.apksig.apk.ApkUtilsLite$ApkSigningBlock
            r17 = r7
            r18 = r8
            long r7 = (long) r12
            com.android.apksig.util.DataSource r7 = r0.slice(r13, r7)
            r9.<init>(r13, r7)
            return r9
        L8a:
            r17 = r7
            r18 = r8
            com.android.apksig.apk.ApkSigningBlockNotFoundException r7 = new com.android.apksig.apk.ApkSigningBlockNotFoundException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "APK Signing Block sizes in header and footer do not match: "
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r8 = r8.append(r5)
            java.lang.String r9 = " vs "
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r8 = r8.append(r10)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        Lb1:
            r15 = r5
            r17 = r7
            com.android.apksig.apk.ApkSigningBlockNotFoundException r5 = new com.android.apksig.apk.ApkSigningBlockNotFoundException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "APK Signing Block offset out of range: "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r13)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        Lcd:
            r15 = r5
            r17 = r7
            com.android.apksig.apk.ApkSigningBlockNotFoundException r5 = new com.android.apksig.apk.ApkSigningBlockNotFoundException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "APK Signing Block size out of range: "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r10)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        Le9:
            r15 = r5
            r17 = r7
            goto Lf0
        Led:
            r15 = r5
            r17 = r7
        Lf0:
            com.android.apksig.apk.ApkSigningBlockNotFoundException r5 = new com.android.apksig.apk.ApkSigningBlockNotFoundException
            java.lang.String r6 = "No APK Signing Block before ZIP Central Directory"
            r5.<init>(r6)
            throw r5
        Lf8:
            r15 = r5
            com.android.apksig.apk.ApkSigningBlockNotFoundException r5 = new com.android.apksig.apk.ApkSigningBlockNotFoundException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "APK too small for APK Signing Block. ZIP Central Directory offset: "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r1)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L112:
            r15 = r5
            com.android.apksig.apk.ApkSigningBlockNotFoundException r5 = new com.android.apksig.apk.ApkSigningBlockNotFoundException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "ZIP Central Directory is not immediately followed by End of Central Directory. CD end: "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r3)
            java.lang.String r7 = ", EoCD start: "
            java.lang.StringBuilder r6 = r6.append(r7)
            r7 = r15
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
    }

    public static com.android.apksig.zip.ZipSections findZipSections(com.android.apksig.util.DataSource r21) throws java.io.IOException, com.android.apksig.zip.ZipFormatException {
            com.android.apksig.internal.util.Pair r0 = com.android.apksig.internal.zip.ZipUtils.findZipEndOfCentralDirectoryRecord(r21)
            if (r0 == 0) goto L90
            java.lang.Object r1 = r0.getFirst()
            java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1
            java.lang.Object r2 = r0.getSecond()
            java.lang.Long r2 = (java.lang.Long) r2
            long r11 = r2.longValue()
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
            r1.order(r2)
            long r13 = com.android.apksig.internal.zip.ZipUtils.getZipEocdCentralDirectoryOffset(r1)
            int r2 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r2 > 0) goto L69
            long r15 = com.android.apksig.internal.zip.ZipUtils.getZipEocdCentralDirectorySizeBytes(r1)
            long r8 = r13 + r15
            int r2 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r2 > 0) goto L43
            int r17 = com.android.apksig.internal.zip.ZipUtils.getZipEocdCentralDirectoryTotalRecordCount(r1)
            com.android.apksig.zip.ZipSections r18 = new com.android.apksig.zip.ZipSections
            r2 = r18
            r3 = r13
            r5 = r15
            r7 = r17
            r19 = r13
            r13 = r8
            r8 = r11
            r10 = r1
            r2.<init>(r3, r5, r7, r8, r10)
            return r18
        L43:
            r19 = r13
            r13 = r8
            com.android.apksig.zip.ZipFormatException r2 = new com.android.apksig.zip.ZipFormatException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "ZIP Central Directory overlaps with End of Central Directory. CD end: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r13)
            java.lang.String r4 = ", EoCD start: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r11)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L69:
            r19 = r13
            com.android.apksig.zip.ZipFormatException r2 = new com.android.apksig.zip.ZipFormatException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "ZIP Central Directory start offset out of range: "
            java.lang.StringBuilder r3 = r3.append(r4)
            r4 = r19
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r6 = ". ZIP End of Central Directory offset: "
            java.lang.StringBuilder r3 = r3.append(r6)
            java.lang.StringBuilder r3 = r3.append(r11)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L90:
            com.android.apksig.zip.ZipFormatException r1 = new com.android.apksig.zip.ZipFormatException
            java.lang.String r2 = "ZIP End of Central Directory record not found"
            r1.<init>(r2)
            throw r1
    }
}
