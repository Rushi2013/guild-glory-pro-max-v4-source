package com.android.apksig.internal.asn1.ber;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class InputStreamBerDataValueReader implements com.android.apksig.internal.asn1.ber.BerDataValueReader {
    private final java.io.InputStream mIn;

    /* renamed from: com.android.apksig.internal.asn1.ber.InputStreamBerDataValueReader$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class RecordingInputStream extends java.io.InputStream {
        private final java.io.ByteArrayOutputStream mBuf;
        private final java.io.InputStream mIn;

        private RecordingInputStream(java.io.InputStream r2) {
                r1 = this;
                r1.<init>()
                r1.mIn = r2
                java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
                r0.<init>()
                r1.mBuf = r0
                return
        }

        /* synthetic */ RecordingInputStream(java.io.InputStream r1, com.android.apksig.internal.asn1.ber.InputStreamBerDataValueReader.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // java.io.InputStream
        public int available() throws java.io.IOException {
                r1 = this;
                int r0 = super.available()
                return r0
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
                r0 = this;
                super.close()
                return
        }

        public int getReadByteCount() {
                r1 = this;
                java.io.ByteArrayOutputStream r0 = r1.mBuf
                int r0 = r0.size()
                return r0
        }

        public byte[] getReadBytes() {
                r1 = this;
                java.io.ByteArrayOutputStream r0 = r1.mBuf
                byte[] r0 = r0.toByteArray()
                return r0
        }

        @Override // java.io.InputStream
        public synchronized void mark(int r1) {
                r0 = this;
                monitor-enter(r0)
                monitor-exit(r0)
                return
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
                r1 = this;
                r0 = 0
                return r0
        }

        @Override // java.io.InputStream
        public int read() throws java.io.IOException {
                r2 = this;
                java.io.InputStream r0 = r2.mIn
                int r0 = r0.read()
                r1 = -1
                if (r0 == r1) goto Le
                java.io.ByteArrayOutputStream r1 = r2.mBuf
                r1.write(r0)
            Le:
                return r0
        }

        @Override // java.io.InputStream
        public int read(byte[] r4) throws java.io.IOException {
                r3 = this;
                java.io.InputStream r0 = r3.mIn
                int r0 = r0.read(r4)
                if (r0 <= 0) goto Le
                java.io.ByteArrayOutputStream r1 = r3.mBuf
                r2 = 0
                r1.write(r4, r2, r0)
            Le:
                return r0
        }

        @Override // java.io.InputStream
        public int read(byte[] r2, int r3, int r4) throws java.io.IOException {
                r1 = this;
                java.io.InputStream r0 = r1.mIn
                int r4 = r0.read(r2, r3, r4)
                if (r4 <= 0) goto Ld
                java.io.ByteArrayOutputStream r0 = r1.mBuf
                r0.write(r2, r3, r4)
            Ld:
                return r4
        }

        @Override // java.io.InputStream
        public synchronized void reset() throws java.io.IOException {
                r2 = this;
                monitor-enter(r2)
                java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L9
                java.lang.String r1 = "mark/reset not supported"
                r0.<init>(r1)     // Catch: java.lang.Throwable -> L9
                throw r0     // Catch: java.lang.Throwable -> L9
            L9:
                r0 = move-exception
                monitor-exit(r2)
                throw r0
        }

        @Override // java.io.InputStream
        public long skip(long r7) throws java.io.IOException {
                r6 = this;
                r0 = 0
                int r2 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                if (r2 > 0) goto Ld
                java.io.InputStream r0 = r6.mIn
                long r0 = r0.skip(r7)
                return r0
            Ld:
                r2 = 4096(0x1000, float:5.74E-42)
                byte[] r2 = new byte[r2]
                java.io.InputStream r3 = r6.mIn
                int r4 = r2.length
                long r4 = (long) r4
                long r4 = java.lang.Math.min(r4, r7)
                int r4 = (int) r4
                r5 = 0
                int r3 = r3.read(r2, r5, r4)
                if (r3 <= 0) goto L26
                java.io.ByteArrayOutputStream r4 = r6.mBuf
                r4.write(r2, r5, r3)
            L26:
                if (r3 >= 0) goto L29
                goto L2a
            L29:
                long r0 = (long) r3
            L2a:
                return r0
        }
    }

    public InputStreamBerDataValueReader(java.io.InputStream r3) {
            r2 = this;
            r2.<init>()
            if (r3 == 0) goto L8
            r2.mIn = r3
            return
        L8:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "in == null"
            r0.<init>(r1)
            throw r0
    }

    private static com.android.apksig.internal.asn1.ber.BerDataValue readDataValue(java.io.InputStream r14) throws com.android.apksig.internal.asn1.ber.BerDataValueFormatException {
            com.android.apksig.internal.asn1.ber.InputStreamBerDataValueReader$RecordingInputStream r0 = new com.android.apksig.internal.asn1.ber.InputStreamBerDataValueReader$RecordingInputStream
            r1 = 0
            r0.<init>(r14, r1)
            int r2 = r0.read()     // Catch: java.io.IOException -> L78
            r3 = -1
            if (r2 != r3) goto Le
            return r1
        Le:
            int r9 = readTagNumber(r0, r2)     // Catch: java.io.IOException -> L78
            int r1 = r0.read()     // Catch: java.io.IOException -> L78
            if (r1 == r3) goto L70
            byte r3 = (byte) r2     // Catch: java.io.IOException -> L78
            boolean r3 = com.android.apksig.internal.asn1.ber.BerEncoding.isConstructed(r3)     // Catch: java.io.IOException -> L78
            r4 = r1 & 128(0x80, float:1.8E-43)
            if (r4 != 0) goto L2f
            int r4 = readShortFormLength(r1)     // Catch: java.io.IOException -> L78
            int r5 = r0.getReadByteCount()     // Catch: java.io.IOException -> L78
            skipDefiniteLengthContents(r0, r4)     // Catch: java.io.IOException -> L78
            r10 = r4
            r11 = r5
            goto L55
        L2f:
            r4 = r1 & 255(0xff, float:3.57E-43)
            r5 = 128(0x80, float:1.8E-43)
            if (r4 == r5) goto L43
            int r4 = readLongFormLength(r0, r1)     // Catch: java.io.IOException -> L78
            int r5 = r0.getReadByteCount()     // Catch: java.io.IOException -> L78
            skipDefiniteLengthContents(r0, r4)     // Catch: java.io.IOException -> L78
            r10 = r4
            r11 = r5
            goto L55
        L43:
            int r4 = r0.getReadByteCount()     // Catch: java.io.IOException -> L78
            r5 = r4
            if (r3 == 0) goto L4f
            int r4 = skipConstructedIndefiniteLengthContents(r0)     // Catch: java.io.IOException -> L78
            goto L53
        L4f:
            int r4 = skipPrimitiveIndefiniteLengthContents(r0)     // Catch: java.io.IOException -> L78
        L53:
            r10 = r4
            r11 = r5
        L55:
            byte[] r4 = r0.getReadBytes()     // Catch: java.io.IOException -> L78
            r12 = r4
            java.nio.ByteBuffer r6 = java.nio.ByteBuffer.wrap(r12, r11, r10)     // Catch: java.io.IOException -> L78
            com.android.apksig.internal.asn1.ber.BerDataValue r13 = new com.android.apksig.internal.asn1.ber.BerDataValue     // Catch: java.io.IOException -> L78
            java.nio.ByteBuffer r5 = java.nio.ByteBuffer.wrap(r12)     // Catch: java.io.IOException -> L78
            byte r4 = (byte) r2     // Catch: java.io.IOException -> L78
            int r7 = com.android.apksig.internal.asn1.ber.BerEncoding.getTagClass(r4)     // Catch: java.io.IOException -> L78
            r4 = r13
            r8 = r3
            r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.io.IOException -> L78
            return r13
        L70:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r3 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException     // Catch: java.io.IOException -> L78
            java.lang.String r4 = "Missing length"
            r3.<init>(r4)     // Catch: java.io.IOException -> L78
            throw r3     // Catch: java.io.IOException -> L78
        L78:
            r1 = move-exception
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r2 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.String r3 = "Failed to read data value"
            r2.<init>(r3, r1)
            throw r2
    }

    private static int readHighTagNumber(java.io.InputStream r4) throws java.io.IOException, com.android.apksig.internal.asn1.ber.BerDataValueFormatException {
            r0 = 0
        L1:
            int r1 = r4.read()
            r2 = -1
            if (r1 == r2) goto L1f
            r2 = 16777215(0xffffff, float:2.3509886E-38)
            if (r0 > r2) goto L17
            int r0 = r0 << 7
            r2 = r1 & 127(0x7f, float:1.78E-43)
            r0 = r0 | r2
            r2 = r1 & 128(0x80, float:1.8E-43)
            if (r2 != 0) goto L1
            return r0
        L17:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r2 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.String r3 = "Tag number too large"
            r2.<init>(r3)
            throw r2
        L1f:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r2 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.String r3 = "Truncated tag number"
            r2.<init>(r3)
            throw r2
    }

    private static int readLongFormLength(java.io.InputStream r6, int r7) throws java.io.IOException, com.android.apksig.internal.asn1.ber.BerDataValueFormatException {
            r0 = r7 & 127(0x7f, float:1.78E-43)
            r1 = 4
            if (r0 > r1) goto L2e
            r1 = 0
            r2 = 0
        L7:
            if (r2 >= r0) goto L2d
            int r3 = r6.read()
            r4 = -1
            if (r3 == r4) goto L25
            r4 = 8388607(0x7fffff, float:1.1754942E-38)
            if (r1 > r4) goto L1d
            int r1 = r1 << 8
            r4 = r3 & 255(0xff, float:3.57E-43)
            r1 = r1 | r4
            int r2 = r2 + 1
            goto L7
        L1d:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r4 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.String r5 = "Length too large"
            r4.<init>(r5)
            throw r4
        L25:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r4 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.String r5 = "Truncated length"
            r4.<init>(r5)
            throw r4
        L2d:
            return r1
        L2e:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r1 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Length too large: "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r3 = " bytes"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    private static int readShortFormLength(int r1) {
            r0 = r1 & 127(0x7f, float:1.78E-43)
            return r0
    }

    private static int readTagNumber(java.io.InputStream r2, int r3) throws java.io.IOException, com.android.apksig.internal.asn1.ber.BerDataValueFormatException {
            byte r0 = (byte) r3
            int r0 = com.android.apksig.internal.asn1.ber.BerEncoding.getTagNumber(r0)
            r1 = 31
            if (r0 != r1) goto Le
            int r1 = readHighTagNumber(r2)
            return r1
        Le:
            return r0
    }

    private static int skipConstructedIndefiniteLengthContents(com.android.apksig.internal.asn1.ber.InputStreamBerDataValueReader.RecordingInputStream r5) throws com.android.apksig.internal.asn1.ber.BerDataValueFormatException {
            int r0 = r5.getReadByteCount()
        L4:
            com.android.apksig.internal.asn1.ber.BerDataValue r1 = readDataValue(r5)
            if (r1 == 0) goto L39
            int r2 = r5.getReadByteCount()
            if (r2 <= 0) goto L31
            java.nio.ByteBuffer r2 = r1.getEncoded()
            int r3 = r2.remaining()
            r4 = 2
            if (r3 != r4) goto L30
            r3 = 0
            byte r3 = r2.get(r3)
            if (r3 != 0) goto L30
            r3 = 1
            byte r3 = r2.get(r3)
            if (r3 != 0) goto L30
            int r3 = r5.getReadByteCount()
            int r3 = r3 - r0
            int r3 = r3 - r4
            return r3
        L30:
            goto L4
        L31:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r2 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.String r3 = "Indefinite-length contents too long"
            r2.<init>(r3)
            throw r2
        L39:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r2 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Truncated indefinite-length contents: "
            java.lang.StringBuilder r3 = r3.append(r4)
            int r4 = r5.getReadByteCount()
            int r4 = r4 - r0
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = " bytes read"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    private static void skipDefiniteLengthContents(java.io.InputStream r6, int r7) throws java.io.IOException, com.android.apksig.internal.asn1.ber.BerDataValueFormatException {
            r0 = 0
        L2:
            if (r7 <= 0) goto L39
            long r2 = (long) r7
            long r2 = r6.skip(r2)
            int r2 = (int) r2
            if (r2 <= 0) goto L10
            int r7 = r7 - r2
            long r3 = (long) r2
            long r0 = r0 + r3
            goto L2
        L10:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r3 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Truncated definite-length contents: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r5 = " bytes read, "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.String r5 = " missing"
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L39:
            return
    }

    private static int skipPrimitiveIndefiniteLengthContents(java.io.InputStream r6) throws java.io.IOException, com.android.apksig.internal.asn1.ber.BerDataValueFormatException {
            r0 = 0
            r1 = 0
        L2:
            int r2 = r6.read()
            r3 = -1
            if (r2 == r3) goto L20
            int r1 = r1 + 1
            if (r1 < 0) goto L18
            if (r2 != 0) goto L16
            if (r0 == 0) goto L14
            int r3 = r1 + (-2)
            return r3
        L14:
            r0 = 1
            goto L2
        L16:
            r0 = 0
            goto L2
        L18:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r3 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.String r4 = "Indefinite-length contents too long"
            r3.<init>(r4)
            throw r3
        L20:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r3 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Truncated indefinite-length contents: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r5 = " bytes read"
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    @Override // com.android.apksig.internal.asn1.ber.BerDataValueReader
    public com.android.apksig.internal.asn1.ber.BerDataValue readDataValue() throws com.android.apksig.internal.asn1.ber.BerDataValueFormatException {
            r1 = this;
            java.io.InputStream r0 = r1.mIn
            com.android.apksig.internal.asn1.ber.BerDataValue r0 = readDataValue(r0)
            return r0
    }
}
