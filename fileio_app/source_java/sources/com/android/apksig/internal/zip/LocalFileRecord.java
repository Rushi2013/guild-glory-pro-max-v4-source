package com.android.apksig.internal.zip;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class LocalFileRecord {
    private static final int COMPRESSED_SIZE_OFFSET = 18;
    private static final int CRC32_OFFSET = 14;
    private static final int DATA_DESCRIPTOR_SIGNATURE = 134695760;
    private static final int DATA_DESCRIPTOR_SIZE_BYTES_WITHOUT_SIGNATURE = 12;
    private static final java.nio.ByteBuffer EMPTY_BYTE_BUFFER = null;
    private static final int EXTRA_LENGTH_OFFSET = 28;
    private static final int GP_FLAGS_OFFSET = 6;
    private static final int HEADER_SIZE_BYTES = 30;
    private static final int NAME_LENGTH_OFFSET = 26;
    private static final int NAME_OFFSET = 30;
    private static final int RECORD_SIGNATURE = 67324752;
    private static final int UNCOMPRESSED_SIZE_OFFSET = 22;
    private final boolean mDataCompressed;
    private final long mDataSize;
    private final int mDataStartOffset;
    private final java.nio.ByteBuffer mExtra;
    private final java.lang.String mName;
    private final int mNameSizeBytes;
    private final long mSize;
    private final long mStartOffsetInArchive;
    private final long mUncompressedDataSize;

    /* renamed from: com.android.apksig.internal.zip.LocalFileRecord$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class InflateSinkAdapter implements com.android.apksig.util.DataSink, java.io.Closeable {
        private boolean mClosed;
        private final com.android.apksig.util.DataSink mDelegate;
        private java.util.zip.Inflater mInflater;
        private byte[] mInputBuffer;
        private byte[] mOutputBuffer;
        private long mOutputByteCount;

        private InflateSinkAdapter(com.android.apksig.util.DataSink r3) {
                r2 = this;
                r2.<init>()
                java.util.zip.Inflater r0 = new java.util.zip.Inflater
                r1 = 1
                r0.<init>(r1)
                r2.mInflater = r0
                r2.mDelegate = r3
                return
        }

        /* synthetic */ InflateSinkAdapter(com.android.apksig.util.DataSink r1, com.android.apksig.internal.zip.LocalFileRecord.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void checkNotClosed() {
                r2 = this;
                boolean r0 = r2.mClosed
                if (r0 != 0) goto L5
                return
            L5:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "Closed"
                r0.<init>(r1)
                throw r0
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
                r2 = this;
                r0 = 1
                r2.mClosed = r0
                r0 = 0
                r2.mInputBuffer = r0
                r2.mOutputBuffer = r0
                java.util.zip.Inflater r1 = r2.mInflater
                if (r1 == 0) goto L13
                java.util.zip.Inflater r1 = r2.mInflater
                r1.end()
                r2.mInflater = r0
            L13:
                return
        }

        @Override // com.android.apksig.util.DataSink
        public void consume(java.nio.ByteBuffer r4) throws java.io.IOException {
                r3 = this;
                r3.checkNotClosed()
                boolean r0 = r4.hasArray()
                if (r0 == 0) goto L25
                byte[] r0 = r4.array()
                int r1 = r4.arrayOffset()
                int r2 = r4.position()
                int r1 = r1 + r2
                int r2 = r4.remaining()
                r3.consume(r0, r1, r2)
                int r0 = r4.limit()
                r4.position(r0)
                goto L4c
            L25:
                byte[] r0 = r3.mInputBuffer
                if (r0 != 0) goto L2f
                r0 = 65536(0x10000, float:9.1835E-41)
                byte[] r0 = new byte[r0]
                r3.mInputBuffer = r0
            L2f:
                boolean r0 = r4.hasRemaining()
                if (r0 == 0) goto L4c
                int r0 = r4.remaining()
                byte[] r1 = r3.mInputBuffer
                int r1 = r1.length
                int r0 = java.lang.Math.min(r0, r1)
                byte[] r1 = r3.mInputBuffer
                r2 = 0
                r4.get(r1, r2, r0)
                byte[] r1 = r3.mInputBuffer
                r3.consume(r1, r2, r0)
                goto L2f
            L4c:
                return
        }

        @Override // com.android.apksig.util.DataSink
        public void consume(byte[] r6, int r7, int r8) throws java.io.IOException {
                r5 = this;
                r5.checkNotClosed()
                java.util.zip.Inflater r0 = r5.mInflater
                r0.setInput(r6, r7, r8)
                byte[] r0 = r5.mOutputBuffer
                if (r0 != 0) goto L12
                r0 = 65536(0x10000, float:9.1835E-41)
                byte[] r0 = new byte[r0]
                r5.mOutputBuffer = r0
            L12:
                java.util.zip.Inflater r0 = r5.mInflater
                boolean r0 = r0.finished()
                if (r0 != 0) goto L3e
                java.util.zip.Inflater r0 = r5.mInflater     // Catch: java.util.zip.DataFormatException -> L35
                byte[] r1 = r5.mOutputBuffer     // Catch: java.util.zip.DataFormatException -> L35
                int r0 = r0.inflate(r1)     // Catch: java.util.zip.DataFormatException -> L35
                if (r0 != 0) goto L26
                return
            L26:
                com.android.apksig.util.DataSink r1 = r5.mDelegate
                byte[] r2 = r5.mOutputBuffer
                r3 = 0
                r1.consume(r2, r3, r0)
                long r1 = r5.mOutputByteCount
                long r3 = (long) r0
                long r1 = r1 + r3
                r5.mOutputByteCount = r1
                goto L12
            L35:
                r0 = move-exception
                java.io.IOException r1 = new java.io.IOException
                java.lang.String r2 = "Failed to inflate data"
                r1.<init>(r2, r0)
                throw r1
            L3e:
                return
        }

        public long getOutputByteCount() {
                r2 = this;
                long r0 = r2.mOutputByteCount
                return r0
        }
    }

    static {
            r0 = 0
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
            com.android.apksig.internal.zip.LocalFileRecord.EMPTY_BYTE_BUFFER = r0
            return
    }

    private LocalFileRecord(java.lang.String r1, int r2, java.nio.ByteBuffer r3, long r4, long r6, int r8, long r9, boolean r11, long r12) {
            r0 = this;
            r0.<init>()
            r0.mName = r1
            r0.mNameSizeBytes = r2
            r0.mExtra = r3
            r0.mStartOffsetInArchive = r4
            r0.mSize = r6
            r0.mDataStartOffset = r8
            r0.mDataSize = r9
            r0.mDataCompressed = r11
            r0.mUncompressedDataSize = r12
            return
    }

    public static com.android.apksig.internal.zip.LocalFileRecord getRecord(com.android.apksig.util.DataSource r6, com.android.apksig.internal.zip.CentralDirectoryRecord r7, long r8) throws com.android.apksig.zip.ZipFormatException, java.io.IOException {
            r4 = 1
            r5 = 1
            r0 = r6
            r1 = r7
            r2 = r8
            com.android.apksig.internal.zip.LocalFileRecord r0 = getRecord(r0, r1, r2, r4, r5)
            return r0
    }

    private static com.android.apksig.internal.zip.LocalFileRecord getRecord(com.android.apksig.util.DataSource r53, com.android.apksig.internal.zip.CentralDirectoryRecord r54, long r55, boolean r57, boolean r58) throws com.android.apksig.zip.ZipFormatException, java.io.IOException {
            r1 = r53
            r2 = r55
            java.lang.String r15 = r54.getName()
            int r13 = r54.getNameSizeBytes()
            int r14 = r13 + 30
            long r10 = r54.getLocalFileHeaderOffset()
            long r4 = (long) r14
            long r8 = r10 + r4
            int r0 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            java.lang.String r4 = ", CD start: "
            if (r0 > 0) goto L3c0
            java.nio.ByteBuffer r0 = r1.getByteBuffer(r10, r14)     // Catch: java.io.IOException -> L39b
            java.nio.ByteOrder r5 = java.nio.ByteOrder.LITTLE_ENDIAN
            r0.order(r5)
            int r12 = r0.getInt()
            r5 = 67324752(0x4034b50, float:1.5433558E-36)
            if (r12 != r5) goto L361
            r5 = 6
            short r18 = r0.getShort(r5)
            r5 = r18 & 8
            if (r5 == 0) goto L39
            r5 = 1
            goto L3a
        L39:
            r5 = 0
        L3a:
            short r16 = r54.getGpFlags()
            r16 = r16 & 8
            if (r16 == 0) goto L46
            r16 = 1
            goto L48
        L46:
            r16 = 0
        L48:
            r19 = r16
            java.lang.String r6 = ", CD: "
            java.lang.String r7 = ". LFH: "
            r20 = r14
            r14 = r19
            if (r5 != r14) goto L32a
            r21 = r8
            long r8 = r54.getCrc32()
            long r1 = r54.getCompressedSize()
            r19 = r4
            long r3 = r54.getUncompressedSize()
            if (r5 != 0) goto L11f
            r23 = r5
            r5 = 14
            r24 = r10
            long r10 = com.android.apksig.internal.zip.ZipUtils.getUnsignedInt32(r0, r5)
            int r5 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r5 != 0) goto Lf0
            r5 = 18
            r27 = r12
            r26 = r13
            long r12 = com.android.apksig.internal.zip.ZipUtils.getUnsignedInt32(r0, r5)
            int r5 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r5 != 0) goto Lc3
            r5 = 22
            r28 = r8
            long r8 = com.android.apksig.internal.zip.ZipUtils.getUnsignedInt32(r0, r5)
            int r5 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r5 != 0) goto L96
            r31 = r0
            r30 = r14
            r8 = r28
            goto L12b
        L96:
            com.android.apksig.zip.ZipFormatException r5 = new com.android.apksig.zip.ZipFormatException
            r30 = r14
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r31 = r0
            java.lang.String r0 = "Uncompressed size mismatch between Local File Header and Central Directory for entry "
            java.lang.StringBuilder r0 = r14.append(r0)
            java.lang.StringBuilder r0 = r0.append(r15)
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.StringBuilder r0 = r0.append(r8)
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        Lc3:
            r31 = r0
            r28 = r8
            com.android.apksig.zip.ZipFormatException r0 = new com.android.apksig.zip.ZipFormatException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r8 = "Compressed size mismatch between Local File Header and Central Directory for entry "
            java.lang.StringBuilder r5 = r5.append(r8)
            java.lang.StringBuilder r5 = r5.append(r15)
            java.lang.StringBuilder r5 = r5.append(r7)
            java.lang.StringBuilder r5 = r5.append(r12)
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
        Lf0:
            r31 = r0
            r28 = r8
            com.android.apksig.zip.ZipFormatException r0 = new com.android.apksig.zip.ZipFormatException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r8 = "CRC-32 mismatch between Local File Header and Central Directory for entry "
            java.lang.StringBuilder r5 = r5.append(r8)
            java.lang.StringBuilder r5 = r5.append(r15)
            java.lang.StringBuilder r5 = r5.append(r7)
            java.lang.StringBuilder r5 = r5.append(r10)
            java.lang.StringBuilder r5 = r5.append(r6)
            r8 = r28
            java.lang.StringBuilder r5 = r5.append(r8)
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
        L11f:
            r31 = r0
            r23 = r5
            r24 = r10
            r27 = r12
            r26 = r13
            r30 = r14
        L12b:
            r0 = 26
            r13 = r31
            int r0 = com.android.apksig.internal.zip.ZipUtils.getUnsignedInt16(r13, r0)
            r14 = r26
            if (r0 > r14) goto L2ea
            r5 = 30
            java.lang.String r12 = com.android.apksig.internal.zip.CentralDirectoryRecord.getName(r13, r5, r0)
            boolean r5 = r15.equals(r12)
            if (r5 == 0) goto L2b4
            r5 = 28
            int r10 = com.android.apksig.internal.zip.ZipUtils.getUnsignedInt16(r13, r5)
            r5 = 30
            long r28 = r24 + r5
            long r5 = (long) r0
            long r28 = r28 + r5
            long r5 = (long) r10
            long r6 = r28 + r5
            short r5 = r54.getCompressionMethod()
            if (r5 == 0) goto L15d
            r16 = 1
            goto L15f
        L15d:
            r16 = 0
        L15f:
            r26 = r16
            if (r26 == 0) goto L168
            r16 = r1
            r28 = r16
            goto L16c
        L168:
            r16 = r3
            r28 = r16
        L16c:
            r16 = r1
            long r1 = r6 + r28
            r34 = r12
            r33 = r13
            r35 = r16
            r12 = r55
            int r5 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r5 > 0) goto L26d
            java.nio.ByteBuffer r5 = com.android.apksig.internal.zip.LocalFileRecord.EMPTY_BYTE_BUFFER
            if (r57 == 0) goto L193
            if (r10 <= 0) goto L193
            r16 = 30
            long r16 = r24 + r16
            r31 = r3
            long r3 = (long) r0
            long r3 = r16 + r3
            r11 = r53
            java.nio.ByteBuffer r5 = r11.getByteBuffer(r3, r10)
            r3 = r5
            goto L198
        L193:
            r11 = r53
            r31 = r3
            r3 = r5
        L198:
            r4 = r1
            if (r58 == 0) goto L22a
            r16 = r18 & 8
            if (r16 == 0) goto L22a
            r16 = 12
            long r16 = r1 + r16
            int r37 = (r16 > r12 ? 1 : (r16 == r12 ? 0 : -1))
            r38 = r4
            java.lang.String r4 = " overlaps with Central Directory. Data Descriptor end: "
            java.lang.String r5 = "Data Descriptor of "
            if (r37 > 0) goto L1fd
            r40 = r6
            r6 = 4
            java.nio.ByteBuffer r6 = r11.getByteBuffer(r1, r6)
            java.nio.ByteOrder r7 = java.nio.ByteOrder.LITTLE_ENDIAN
            r6.order(r7)
            int r7 = r6.getInt()
            r37 = r6
            r6 = 134695760(0x8074b50, float:4.0713614E-34)
            if (r7 != r6) goto L1f6
            r6 = 4
            long r16 = r16 + r6
            int r6 = (r16 > r12 ? 1 : (r16 == r12 ? 0 : -1))
            if (r6 > 0) goto L1cd
            goto L1f6
        L1cd:
            com.android.apksig.zip.ZipFormatException r6 = new com.android.apksig.zip.ZipFormatException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.StringBuilder r5 = r7.append(r5)
            java.lang.StringBuilder r5 = r5.append(r15)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.StringBuilder r4 = r4.append(r1)
            r7 = r19
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.StringBuilder r4 = r4.append(r12)
            java.lang.String r4 = r4.toString()
            r6.<init>(r4)
            throw r6
        L1f6:
            r4 = r16
            r38 = r4
            r42 = r8
            goto L230
        L1fd:
            r40 = r6
            r7 = r19
            com.android.apksig.zip.ZipFormatException r6 = new com.android.apksig.zip.ZipFormatException
            r42 = r8
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.StringBuilder r5 = r8.append(r5)
            java.lang.StringBuilder r5 = r5.append(r15)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.StringBuilder r4 = r4.append(r12)
            java.lang.String r4 = r4.toString()
            r6.<init>(r4)
            throw r6
        L22a:
            r38 = r4
            r40 = r6
            r42 = r8
        L230:
            long r44 = r38 - r24
            int r4 = r0 + 30
            int r19 = r4 + r10
            com.android.apksig.internal.zip.LocalFileRecord r37 = new com.android.apksig.internal.zip.LocalFileRecord
            r4 = r37
            r8 = r23
            r5 = r15
            r23 = r0
            r46 = r1
            r0 = r40
            r6 = r14
            r7 = r3
            r40 = r3
            r2 = r8
            r41 = r42
            r8 = r24
            r3 = r10
            r10 = r44
            r43 = r2
            r48 = r3
            r2 = r12
            r13 = r27
            r49 = r34
            r12 = r19
            r51 = r13
            r50 = r14
            r52 = r30
            r27 = r33
            r13 = r28
            r2 = r15
            r15 = r26
            r16 = r31
            r4.<init>(r5, r6, r7, r8, r10, r12, r13, r15, r16)
            return r37
        L26d:
            r46 = r1
            r31 = r3
            r41 = r8
            r2 = r15
            r43 = r23
            r23 = r0
            r0 = r6
            r7 = r19
            com.android.apksig.zip.ZipFormatException r3 = new com.android.apksig.zip.ZipFormatException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Local File Header data of "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r5 = " overlaps with Central Directory. LFH data start: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r5 = ", LFH data end: "
            java.lang.StringBuilder r4 = r4.append(r5)
            r5 = r46
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r7)
            r8 = r55
            java.lang.StringBuilder r4 = r4.append(r8)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L2b4:
            r35 = r1
            r31 = r3
            r49 = r12
            r2 = r15
            r43 = r23
            r23 = r0
            com.android.apksig.zip.ZipFormatException r0 = new com.android.apksig.zip.ZipFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Name mismatch between Local File Header and Central Directory. LFH: \""
            java.lang.StringBuilder r1 = r1.append(r3)
            r3 = r49
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r4 = "\", CD: \""
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r4 = "\""
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L2ea:
            r35 = r1
            r31 = r3
            r50 = r14
            r2 = r15
            r43 = r23
            r23 = r0
            com.android.apksig.zip.ZipFormatException r0 = new com.android.apksig.zip.ZipFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Name mismatch between Local File Header and Central Directory for entry"
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r7)
            r3 = r23
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r4 = " bytes, CD: "
            java.lang.StringBuilder r1 = r1.append(r4)
            r4 = r50
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r5 = " bytes"
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L32a:
            r27 = r0
            r43 = r5
            r21 = r8
            r52 = r14
            r8 = r2
            r2 = r15
            com.android.apksig.zip.ZipFormatException r0 = new com.android.apksig.zip.ZipFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Data Descriptor presence mismatch between Local File Header and Central Directory for entry "
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r7)
            r3 = r43
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r6)
            r5 = r52
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L361:
            r27 = r0
            r21 = r8
            r24 = r10
            r51 = r12
            r8 = r2
            r2 = r15
            com.android.apksig.zip.ZipFormatException r0 = new com.android.apksig.zip.ZipFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Not a Local File Header record for entry "
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r3 = ". Signature: 0x"
            java.lang.StringBuilder r1 = r1.append(r3)
            r3 = r51
            long r5 = (long) r3
            r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r10
            java.lang.String r5 = java.lang.Long.toHexString(r5)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L39b:
            r0 = move-exception
            r21 = r8
            r24 = r10
            r4 = r13
            r20 = r14
            r8 = r2
            r2 = r15
            r1 = r0
            r0 = r1
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Failed to read Local File Header of "
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.StringBuilder r3 = r3.append(r2)
            java.lang.String r3 = r3.toString()
            r1.<init>(r3, r0)
            throw r1
        L3c0:
            r7 = r4
            r21 = r8
            r24 = r10
            r8 = r2
            r2 = r15
            com.android.apksig.zip.ZipFormatException r0 = new com.android.apksig.zip.ZipFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Local File Header of "
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r3 = " extends beyond start of Central Directory. LFH end: "
            java.lang.StringBuilder r1 = r1.append(r3)
            r10 = r21
            java.lang.StringBuilder r1 = r1.append(r10)
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.StringBuilder r1 = r1.append(r8)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public static byte[] getUncompressedData(com.android.apksig.util.DataSource r4, com.android.apksig.internal.zip.CentralDirectoryRecord r5, long r6) throws com.android.apksig.zip.ZipFormatException, java.io.IOException {
            long r0 = r5.getUncompressedSize()
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L1f
            long r0 = r5.getUncompressedSize()
            int r0 = (int) r0
            byte[] r0 = new byte[r0]
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.wrap(r0)
            com.android.apksig.internal.util.ByteBufferSink r2 = new com.android.apksig.internal.util.ByteBufferSink
            r2.<init>(r1)
            outputUncompressedData(r4, r5, r6, r2)
            return r0
        L1f:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r5.getName()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = " too large: "
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r5.getUncompressedSize()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public static long outputRecordWithDeflateCompressedData(java.lang.String r17, int r18, int r19, byte[] r20, long r21, long r23, com.android.apksig.util.DataSink r25) throws java.io.IOException {
            r0 = r20
            r1 = r25
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8
            r3 = r17
            byte[] r2 = r3.getBytes(r2)
            int r4 = r2.length
            int r4 = r4 + 30
            java.nio.ByteBuffer r5 = java.nio.ByteBuffer.allocate(r4)
            java.nio.ByteOrder r6 = java.nio.ByteOrder.LITTLE_ENDIAN
            r5.order(r6)
            r6 = 67324752(0x4034b50, float:1.5433558E-36)
            r5.putInt(r6)
            r6 = 20
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt16(r5, r6)
            r6 = 2048(0x800, float:2.87E-42)
            r5.putShort(r6)
            r6 = 8
            r5.putShort(r6)
            r6 = r18
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt16(r5, r6)
            r7 = r19
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt16(r5, r7)
            r8 = r21
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt32(r5, r8)
            int r10 = r0.length
            long r10 = (long) r10
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt32(r5, r10)
            r10 = r23
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt32(r5, r10)
            int r12 = r2.length
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt16(r5, r12)
            r12 = 0
            com.android.apksig.internal.zip.ZipUtils.putUnsignedInt16(r5, r12)
            r5.put(r2)
            boolean r13 = r5.hasRemaining()
            if (r13 != 0) goto L6c
            r5.flip()
            int r13 = r5.remaining()
            long r13 = (long) r13
            r1.consume(r5)
            int r15 = r0.length
            r16 = r2
            long r2 = (long) r15
            long r13 = r13 + r2
            int r2 = r0.length
            r1.consume(r0, r12, r2)
            return r13
        L6c:
            r16 = r2
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r12 = "pos: "
            java.lang.StringBuilder r3 = r3.append(r12)
            int r12 = r5.position()
            java.lang.StringBuilder r3 = r3.append(r12)
            java.lang.String r12 = ", limit: "
            java.lang.StringBuilder r3 = r3.append(r12)
            int r12 = r5.limit()
            java.lang.StringBuilder r3 = r3.append(r12)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    public static void outputUncompressedData(com.android.apksig.util.DataSource r6, com.android.apksig.internal.zip.CentralDirectoryRecord r7, long r8, com.android.apksig.util.DataSink r10) throws com.android.apksig.zip.ZipFormatException, java.io.IOException {
            r4 = 0
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            com.android.apksig.internal.zip.LocalFileRecord r0 = getRecord(r0, r1, r2, r4, r5)
            r0.outputUncompressedData(r6, r10)
            return
    }

    public int getDataStartOffsetInRecord() {
            r1 = this;
            int r0 = r1.mDataStartOffset
            return r0
    }

    public java.nio.ByteBuffer getExtra() {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.mExtra
            int r0 = r0.capacity()
            if (r0 <= 0) goto Lf
            java.nio.ByteBuffer r0 = r1.mExtra
            java.nio.ByteBuffer r0 = r0.slice()
            goto L11
        Lf:
            java.nio.ByteBuffer r0 = r1.mExtra
        L11:
            return r0
    }

    public int getExtraFieldStartOffsetInsideRecord() {
            r1 = this;
            int r0 = r1.mNameSizeBytes
            int r0 = r0 + 30
            return r0
    }

    public java.lang.String getName() {
            r1 = this;
            java.lang.String r0 = r1.mName
            return r0
    }

    public long getSize() {
            r2 = this;
            long r0 = r2.mSize
            return r0
    }

    public long getStartOffsetInArchive() {
            r2 = this;
            long r0 = r2.mStartOffsetInArchive
            return r0
    }

    public boolean isDataCompressed() {
            r1 = this;
            boolean r0 = r1.mDataCompressed
            return r0
    }

    public long outputRecord(com.android.apksig.util.DataSource r9, com.android.apksig.util.DataSink r10) throws java.io.IOException {
            r8 = this;
            long r6 = r8.getSize()
            long r1 = r8.getStartOffsetInArchive()
            r0 = r9
            r3 = r6
            r5 = r10
            r0.feed(r1, r3, r5)
            return r6
    }

    public long outputRecordWithModifiedExtra(com.android.apksig.util.DataSource r19, java.nio.ByteBuffer r20, com.android.apksig.util.DataSink r21) throws java.io.IOException {
            r18 = this;
            r0 = r18
            long r1 = r18.getStartOffsetInArchive()
            int r3 = r18.getExtraFieldStartOffsetInsideRecord()
            int r4 = r20.remaining()
            int r5 = r3 + r4
            java.nio.ByteBuffer r6 = java.nio.ByteBuffer.allocate(r5)
            java.nio.ByteOrder r7 = java.nio.ByteOrder.LITTLE_ENDIAN
            r6.order(r7)
            r7 = r19
            r7.copyTo(r1, r3, r6)
            java.nio.ByteBuffer r8 = r20.slice()
            r6.put(r8)
            r6.flip()
            r8 = 28
            com.android.apksig.internal.zip.ZipUtils.setUnsignedInt16(r6, r8, r4)
            int r8 = r6.remaining()
            long r14 = (long) r8
            r13 = r21
            r13.consume(r6)
            long r8 = r18.getSize()
            int r10 = r0.mDataStartOffset
            long r10 = (long) r10
            long r16 = r8 - r10
            int r8 = r0.mDataStartOffset
            long r8 = (long) r8
            long r9 = r1 + r8
            r8 = r19
            r11 = r16
            r8.feed(r9, r11, r13)
            long r14 = r14 + r16
            return r14
    }

    public void outputUncompressedData(com.android.apksig.util.DataSource r11, com.android.apksig.util.DataSink r12) throws java.io.IOException, com.android.apksig.zip.ZipFormatException {
            r10 = this;
            long r0 = r10.mStartOffsetInArchive
            int r2 = r10.mDataStartOffset
            long r2 = (long) r2
            long r0 = r0 + r2
            boolean r2 = r10.mDataCompressed     // Catch: java.io.IOException -> L9d
            if (r2 == 0) goto L93
            com.android.apksig.internal.zip.LocalFileRecord$InflateSinkAdapter r9 = new com.android.apksig.internal.zip.LocalFileRecord$InflateSinkAdapter     // Catch: java.io.IOException -> L67
            r2 = 0
            r9.<init>(r12, r2)     // Catch: java.io.IOException -> L67
            long r7 = r10.mDataSize     // Catch: java.lang.Throwable -> L5d
            r4 = r11
            r5 = r0
            r4.feed(r5, r7, r9)     // Catch: java.lang.Throwable -> L5d
            long r2 = r9.getOutputByteCount()     // Catch: java.lang.Throwable -> L5d
            long r4 = r10.mUncompressedDataSize     // Catch: java.lang.Throwable -> L5d
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L26
            r9.close()     // Catch: java.io.IOException -> L67
            goto L9b
        L26:
            com.android.apksig.zip.ZipFormatException r4 = new com.android.apksig.zip.ZipFormatException     // Catch: java.lang.Throwable -> L5d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5d
            r5.<init>()     // Catch: java.lang.Throwable -> L5d
            java.lang.String r6 = "Unexpected size of uncompressed data of "
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r6 = r10.mName     // Catch: java.lang.Throwable -> L5d
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r6 = ". Expected: "
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L5d
            long r6 = r10.mUncompressedDataSize     // Catch: java.lang.Throwable -> L5d
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r6 = " bytes, actual: "
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L5d
            java.lang.StringBuilder r5 = r5.append(r2)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r6 = " bytes"
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L5d
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L5d
            throw r4     // Catch: java.lang.Throwable -> L5d
        L5d:
            r2 = move-exception
            r9.close()     // Catch: java.lang.Throwable -> L62
            goto L66
        L62:
            r3 = move-exception
            r2.addSuppressed(r3)     // Catch: java.io.IOException -> L67
        L66:
            throw r2     // Catch: java.io.IOException -> L67
        L67:
            r2 = move-exception
            java.lang.Throwable r3 = r2.getCause()     // Catch: java.io.IOException -> L9d
            boolean r3 = r3 instanceof java.util.zip.DataFormatException     // Catch: java.io.IOException -> L9d
            if (r3 == 0) goto L91
            com.android.apksig.zip.ZipFormatException r3 = new com.android.apksig.zip.ZipFormatException     // Catch: java.io.IOException -> L9d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L9d
            r4.<init>()     // Catch: java.io.IOException -> L9d
            java.lang.String r5 = "Data of entry "
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.io.IOException -> L9d
            java.lang.String r5 = r10.mName     // Catch: java.io.IOException -> L9d
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.io.IOException -> L9d
            java.lang.String r5 = " malformed"
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.io.IOException -> L9d
            java.lang.String r4 = r4.toString()     // Catch: java.io.IOException -> L9d
            r3.<init>(r4, r2)     // Catch: java.io.IOException -> L9d
            throw r3     // Catch: java.io.IOException -> L9d
        L91:
            throw r2     // Catch: java.io.IOException -> L9d
        L93:
            long r7 = r10.mDataSize     // Catch: java.io.IOException -> L9d
            r4 = r11
            r5 = r0
            r9 = r12
            r4.feed(r5, r7, r9)     // Catch: java.io.IOException -> L9d
        L9b:
            return
        L9d:
            r2 = move-exception
            java.io.IOException r3 = new java.io.IOException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Failed to read data of "
            java.lang.StringBuilder r4 = r4.append(r5)
            boolean r5 = r10.mDataCompressed
            if (r5 == 0) goto Lb2
            java.lang.String r5 = "compressed"
            goto Lb4
        Lb2:
            java.lang.String r5 = "uncompressed"
        Lb4:
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = " entry "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = r10.mName
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4, r2)
            throw r3
    }
}
