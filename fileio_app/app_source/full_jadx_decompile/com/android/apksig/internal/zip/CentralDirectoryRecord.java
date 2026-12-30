package com.android.apksig.internal.zip;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class CentralDirectoryRecord {
    public static final java.util.Comparator<com.android.apksig.internal.zip.CentralDirectoryRecord> BY_LOCAL_FILE_HEADER_OFFSET_COMPARATOR = null;
    private static final int GP_FLAGS_OFFSET = 8;
    private static final int HEADER_SIZE_BYTES = 46;
    private static final int LOCAL_FILE_HEADER_OFFSET_OFFSET = 42;
    private static final int NAME_OFFSET = 46;
    private static final int RECORD_SIGNATURE = 33639248;
    private final long mCompressedSize;
    private final short mCompressionMethod;
    private final long mCrc32;
    private final java.nio.ByteBuffer mData;
    private final short mGpFlags;
    private final int mLastModificationDate;
    private final int mLastModificationTime;
    private final long mLocalFileHeaderOffset;
    private final java.lang.String mName;
    private final int mNameSizeBytes;
    private final long mUncompressedSize;

    /* renamed from: com.android.apksig.internal.zip.CentralDirectoryRecord$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class ByLocalFileHeaderOffsetComparator implements java.util.Comparator<com.android.apksig.internal.zip.CentralDirectoryRecord> {
        private ByLocalFileHeaderOffsetComparator() {
                r0 = this;
                r0.<init>()
                return
        }

        /* synthetic */ ByLocalFileHeaderOffsetComparator(com.android.apksig.internal.zip.CentralDirectoryRecord.AnonymousClass1 r1) {
                r0 = this;
                r0.<init>()
                return
        }

        /* renamed from: compare  reason: avoid collision after fix types in other method */
        public int compare2(com.android.apksig.internal.zip.CentralDirectoryRecord r6, com.android.apksig.internal.zip.CentralDirectoryRecord r7) {
                r5 = this;
                long r0 = r6.getLocalFileHeaderOffset()
                long r2 = r7.getLocalFileHeaderOffset()
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 <= 0) goto Le
                r4 = 1
                return r4
            Le:
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 >= 0) goto L14
                r4 = -1
                return r4
            L14:
                r4 = 0
                return r4
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.android.apksig.internal.zip.CentralDirectoryRecord r1, com.android.apksig.internal.zip.CentralDirectoryRecord r2) {
                r0 = this;
                com.android.apksig.internal.zip.CentralDirectoryRecord r1 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r1
                com.android.apksig.internal.zip.CentralDirectoryRecord r2 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r2
                int r1 = r0.compare2(r1, r2)
                return r1
        }
    }

    static {
            com.android.apksig.internal.zip.CentralDirectoryRecord$ByLocalFileHeaderOffsetComparator r0 = new com.android.apksig.internal.zip.CentralDirectoryRecord$ByLocalFileHeaderOffsetComparator
            r1 = 0
            r0.<init>(r1)
            com.android.apksig.internal.zip.CentralDirectoryRecord.BY_LOCAL_FILE_HEADER_OFFSET_COMPARATOR = r0
            return
    }

    private CentralDirectoryRecord(java.nio.ByteBuffer r1, short r2, short r3, int r4, int r5, long r6, long r8, long r10, long r12, java.lang.String r14, int r15) {
            r0 = this;
            r0.<init>()
            r0.mData = r1
            r0.mGpFlags = r2
            r0.mCompressionMethod = r3
            r0.mLastModificationDate = r5
            r0.mLastModificationTime = r4
            r0.mCrc32 = r6
            r0.mCompressedSize = r8
            r0.mUncompressedSize = r10
            r0.mLocalFileHeaderOffset = r12
            r0.mName = r14
            r0.mNameSizeBytes = r15
            return
    }

    public static com.android.apksig.internal.zip.CentralDirectoryRecord createWithDeflateCompressedData(java.lang.String r22, int r23, int r24, long r25, long r27, long r29, long r31) {
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            r15 = r22
            byte[] r0 = r15.getBytes(r0)
            r13 = 2048(0x800, float:2.87E-42)
            r14 = 8
            int r1 = r0.length
            int r17 = r1 + 46
            java.nio.ByteBuffer r11 = java.nio.ByteBuffer.allocate(r17)
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            r11.order(r1)
            r1 = 33639248(0x2014b50, float:9.499037E-38)
            r11.putInt(r1)
            r1 = 20
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt16(r11, r1)
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt16(r11, r1)
            r11.putShort(r13)
            r11.putShort(r14)
            r12 = r23
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt16(r11, r12)
            r9 = r24
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt16(r11, r9)
            r7 = r25
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt32(r11, r7)
            r5 = r27
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt32(r11, r5)
            r3 = r29
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt32(r11, r3)
            int r1 = r0.length
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt16(r11, r1)
            r1 = 0
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt16(r11, r1)
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt16(r11, r1)
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt16(r11, r1)
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt16(r11, r1)
            r1 = 0
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt32(r11, r1)
            r1 = r31
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt32(r11, r1)
            r11.put(r0)
            boolean r10 = r11.hasRemaining()
            if (r10 != 0) goto L8e
            r11.flip()
            com.android.apksig.internal.zip.CentralDirectoryRecord r18 = new com.android.apksig.internal.zip.CentralDirectoryRecord
            int r10 = r0.length
            r1 = r18
            r2 = r11
            r3 = r13
            r4 = r14
            r5 = r23
            r6 = r24
            r7 = r25
            r16 = r10
            r9 = r27
            r19 = r11
            r11 = r29
            r20 = r13
            r21 = r14
            r13 = r31
            r15 = r22
            r1.<init>(r2, r3, r4, r5, r6, r7, r9, r11, r13, r15, r16)
            return r18
        L8e:
            r19 = r11
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "pos: "
            java.lang.StringBuilder r2 = r2.append(r3)
            int r3 = r19.position()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = ", limit: "
            java.lang.StringBuilder r2 = r2.append(r3)
            int r3 = r19.limit()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    static java.lang.String getName(java.nio.ByteBuffer r4, int r5, int r6) {
            boolean r0 = r4.hasArray()
            if (r0 == 0) goto L10
            byte[] r0 = r4.array()
            int r1 = r4.arrayOffset()
            int r1 = r1 + r5
            goto L21
        L10:
            byte[] r0 = new byte[r6]
            r1 = 0
            int r2 = r4.position()
            r4.position(r5)     // Catch: java.lang.Throwable -> L29
            r4.get(r0)     // Catch: java.lang.Throwable -> L29
            r4.position(r2)
        L21:
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8
            r2.<init>(r0, r1, r6, r3)
            return r2
        L29:
            r3 = move-exception
            r4.position(r2)
            throw r3
    }

    public static com.android.apksig.internal.zip.CentralDirectoryRecord getRecord(java.nio.ByteBuffer r39) throws com.android.apksig.zip.ZipFormatException {
            r1 = r39
            com.android.apksig.internal.zip.ZipUtils.assertByteOrderLittleEndian(r39)
            int r0 = r39.remaining()
            r2 = 46
            java.lang.String r3 = " bytes"
            if (r0 < r2) goto L111
            int r2 = r39.position()
            int r4 = r39.getInt()
            r0 = 33639248(0x2014b50, float:9.499037E-38)
            if (r4 != r0) goto Le7
            int r0 = r2 + 8
            r1.position(r0)
            short r21 = r39.getShort()
            short r22 = r39.getShort()
            int r23 = com.android.apksig.internal.zip.ZipUtils.getUnsignedInt16(r39)
            int r24 = com.android.apksig.internal.zip.ZipUtils.getUnsignedInt16(r39)
            long r25 = com.android.apksig.internal.zip.ZipUtils.getUnsignedInt32(r39)
            long r27 = com.android.apksig.internal.zip.ZipUtils.getUnsignedInt32(r39)
            long r29 = com.android.apksig.internal.zip.ZipUtils.getUnsignedInt32(r39)
            int r15 = com.android.apksig.internal.zip.ZipUtils.getUnsignedInt16(r39)
            int r31 = com.android.apksig.internal.zip.ZipUtils.getUnsignedInt16(r39)
            int r32 = com.android.apksig.internal.zip.ZipUtils.getUnsignedInt16(r39)
            int r0 = r2 + 42
            r1.position(r0)
            long r33 = com.android.apksig.internal.zip.ZipUtils.getUnsignedInt32(r39)
            r1.position(r2)
            int r0 = r15 + 46
            int r0 = r0 + r31
            int r13 = r0 + r32
            int r0 = r39.remaining()
            if (r13 > r0) goto Lb2
            int r0 = r2 + 46
            java.lang.String r3 = getName(r1, r0, r15)
            r1.position(r2)
            int r14 = r39.limit()
            int r11 = r2 + r13
            r1.limit(r11)     // Catch: java.lang.Throwable -> La3
            java.nio.ByteBuffer r6 = r39.slice()     // Catch: java.lang.Throwable -> La3
            r1.limit(r14)
            r1.position(r11)
            com.android.apksig.internal.zip.CentralDirectoryRecord r0 = new com.android.apksig.internal.zip.CentralDirectoryRecord
            r5 = r0
            r7 = r21
            r8 = r22
            r9 = r23
            r10 = r24
            r35 = r11
            r11 = r25
            r36 = r2
            r37 = r4
            r2 = r13
            r4 = r14
            r13 = r27
            r38 = r15
            r15 = r29
            r17 = r33
            r19 = r3
            r20 = r38
            r5.<init>(r6, r7, r8, r9, r10, r11, r13, r15, r17, r19, r20)
            return r0
        La3:
            r0 = move-exception
            r36 = r2
            r37 = r4
            r35 = r11
            r2 = r13
            r4 = r14
            r38 = r15
            r1.limit(r4)
            throw r0
        Lb2:
            r36 = r2
            r37 = r4
            r2 = r13
            com.android.apksig.zip.ZipFormatException r0 = new com.android.apksig.zip.ZipFormatException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Input too short. Need: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r5 = " bytes, available: "
            java.lang.StringBuilder r4 = r4.append(r5)
            int r5 = r39.remaining()
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            java.nio.BufferUnderflowException r4 = new java.nio.BufferUnderflowException
            r4.<init>()
            r0.<init>(r3, r4)
            throw r0
        Le7:
            r36 = r2
            r37 = r4
            com.android.apksig.zip.ZipFormatException r0 = new com.android.apksig.zip.ZipFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Not a Central Directory record. Signature: 0x"
            java.lang.StringBuilder r2 = r2.append(r3)
            r3 = r37
            long r4 = (long) r3
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r6
            java.lang.String r4 = java.lang.Long.toHexString(r4)
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L111:
            com.android.apksig.zip.ZipFormatException r0 = new com.android.apksig.zip.ZipFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "Input too short. Need at least: 46 bytes, available: "
            java.lang.StringBuilder r2 = r2.append(r4)
            int r4 = r39.remaining()
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.nio.BufferUnderflowException r3 = new java.nio.BufferUnderflowException
            r3.<init>()
            r0.<init>(r2, r3)
            throw r0
    }

    public void copyTo(java.nio.ByteBuffer r2) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.mData
            java.nio.ByteBuffer r0 = r0.slice()
            r2.put(r0)
            return
    }

    public com.android.apksig.internal.zip.CentralDirectoryRecord createWithModifiedLocalFileHeaderOffset(long r20) {
            r19 = this;
            r0 = r19
            java.nio.ByteBuffer r1 = r0.mData
            int r1 = r1.remaining()
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r1)
            java.nio.ByteBuffer r2 = r0.mData
            java.nio.ByteBuffer r2 = r2.slice()
            r1.put(r2)
            r1.flip()
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
            r1.order(r2)
            r2 = 42
            r14 = r20
            com.android.apksig.internal.zip.ZipUtils.setUnsignedInt32(r1, r2, r14)
            com.android.apksig.internal.zip.CentralDirectoryRecord r18 = new com.android.apksig.internal.zip.CentralDirectoryRecord
            short r4 = r0.mGpFlags
            short r5 = r0.mCompressionMethod
            int r6 = r0.mLastModificationTime
            int r7 = r0.mLastModificationDate
            long r8 = r0.mCrc32
            long r10 = r0.mCompressedSize
            long r12 = r0.mUncompressedSize
            java.lang.String r3 = r0.mName
            int r2 = r0.mNameSizeBytes
            r17 = r2
            r2 = r18
            r16 = r3
            r3 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r10, r12, r14, r16, r17)
            return r18
    }

    public long getCompressedSize() {
            r2 = this;
            long r0 = r2.mCompressedSize
            return r0
    }

    public short getCompressionMethod() {
            r1 = this;
            short r0 = r1.mCompressionMethod
            return r0
    }

    public long getCrc32() {
            r2 = this;
            long r0 = r2.mCrc32
            return r0
    }

    public short getGpFlags() {
            r1 = this;
            short r0 = r1.mGpFlags
            return r0
    }

    public int getLastModificationDate() {
            r1 = this;
            int r0 = r1.mLastModificationDate
            return r0
    }

    public int getLastModificationTime() {
            r1 = this;
            int r0 = r1.mLastModificationTime
            return r0
    }

    public long getLocalFileHeaderOffset() {
            r2 = this;
            long r0 = r2.mLocalFileHeaderOffset
            return r0
    }

    public java.lang.String getName() {
            r1 = this;
            java.lang.String r0 = r1.mName
            return r0
    }

    public int getNameSizeBytes() {
            r1 = this;
            int r0 = r1.mNameSizeBytes
            return r0
    }

    public int getSize() {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.mData
            int r0 = r0.remaining()
            return r0
    }

    public long getUncompressedSize() {
            r2 = this;
            long r0 = r2.mUncompressedSize
            return r0
    }
}
