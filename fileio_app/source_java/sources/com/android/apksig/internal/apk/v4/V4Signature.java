package com.android.apksig.internal.apk.v4;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class V4Signature {
    public static final int CURRENT_VERSION = 2;
    public static final int HASHING_ALGORITHM_SHA256 = 1;
    public static final byte LOG2_BLOCK_SIZE_4096_BYTES = 12;
    public static final int MAX_SIGNING_INFOS_SIZE = 7168;
    public final byte[] hashingInfo;
    public final byte[] signingInfos;
    public final int version;

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class HashingInfo {
        public final int hashAlgorithm;
        public final byte log2BlockSize;
        public final byte[] rawRootHash;
        public final byte[] salt;

        HashingInfo(int r1, byte r2, byte[] r3, byte[] r4) {
                r0 = this;
                r0.<init>()
                r0.hashAlgorithm = r1
                r0.log2BlockSize = r2
                r0.salt = r3
                r0.rawRootHash = r4
                return
        }

        static com.android.apksig.internal.apk.v4.V4Signature.HashingInfo fromByteArray(byte[] r6) throws java.io.IOException {
                java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r6)
                java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
                java.nio.ByteBuffer r0 = r0.order(r1)
                int r1 = r0.getInt()
                byte r2 = r0.get()
                byte[] r3 = com.android.apksig.internal.apk.v4.V4Signature.readBytes(r0)
                byte[] r4 = com.android.apksig.internal.apk.v4.V4Signature.readBytes(r0)
                com.android.apksig.internal.apk.v4.V4Signature$HashingInfo r5 = new com.android.apksig.internal.apk.v4.V4Signature$HashingInfo
                r5.<init>(r1, r2, r3, r4)
                return r5
        }

        byte[] toByteArray() {
                r3 = this;
                byte[] r0 = r3.salt
                int r0 = com.android.apksig.internal.apk.v4.V4Signature.bytesSize(r0)
                int r0 = r0 + 5
                byte[] r1 = r3.rawRootHash
                int r1 = com.android.apksig.internal.apk.v4.V4Signature.bytesSize(r1)
                int r0 = r0 + r1
                java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r0)
                java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
                java.nio.ByteBuffer r1 = r1.order(r2)
                int r2 = r3.hashAlgorithm
                r1.putInt(r2)
                byte r2 = r3.log2BlockSize
                r1.put(r2)
                byte[] r2 = r3.salt
                com.android.apksig.internal.apk.v4.V4Signature.writeBytes(r1, r2)
                byte[] r2 = r3.rawRootHash
                com.android.apksig.internal.apk.v4.V4Signature.writeBytes(r1, r2)
                byte[] r2 = r1.array()
                return r2
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class SigningInfo {
        public final byte[] additionalData;
        public final byte[] apkDigest;
        public final byte[] certificate;
        public final byte[] publicKey;
        public final byte[] signature;
        public final int signatureAlgorithmId;

        SigningInfo(byte[] r1, byte[] r2, byte[] r3, byte[] r4, int r5, byte[] r6) {
                r0 = this;
                r0.<init>()
                r0.apkDigest = r1
                r0.certificate = r2
                r0.additionalData = r3
                r0.publicKey = r4
                r0.signatureAlgorithmId = r5
                r0.signature = r6
                return
        }

        static com.android.apksig.internal.apk.v4.V4Signature.SigningInfo fromByteArray(byte[] r2) throws java.io.IOException {
                java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r2)
                java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
                java.nio.ByteBuffer r0 = r0.order(r1)
                com.android.apksig.internal.apk.v4.V4Signature$SigningInfo r0 = fromByteBuffer(r0)
                return r0
        }

        static com.android.apksig.internal.apk.v4.V4Signature.SigningInfo fromByteBuffer(java.nio.ByteBuffer r14) throws java.io.IOException {
                byte[] r7 = com.android.apksig.internal.apk.v4.V4Signature.readBytes(r14)
                byte[] r8 = com.android.apksig.internal.apk.v4.V4Signature.readBytes(r14)
                byte[] r9 = com.android.apksig.internal.apk.v4.V4Signature.readBytes(r14)
                byte[] r10 = com.android.apksig.internal.apk.v4.V4Signature.readBytes(r14)
                int r11 = r14.getInt()
                byte[] r12 = com.android.apksig.internal.apk.v4.V4Signature.readBytes(r14)
                com.android.apksig.internal.apk.v4.V4Signature$SigningInfo r13 = new com.android.apksig.internal.apk.v4.V4Signature$SigningInfo
                r0 = r13
                r1 = r7
                r2 = r8
                r3 = r9
                r4 = r10
                r5 = r11
                r6 = r12
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r13
        }

        byte[] toByteArray() {
                r3 = this;
                byte[] r0 = r3.apkDigest
                int r0 = com.android.apksig.internal.apk.v4.V4Signature.bytesSize(r0)
                byte[] r1 = r3.certificate
                int r1 = com.android.apksig.internal.apk.v4.V4Signature.bytesSize(r1)
                int r0 = r0 + r1
                byte[] r1 = r3.additionalData
                int r1 = com.android.apksig.internal.apk.v4.V4Signature.bytesSize(r1)
                int r0 = r0 + r1
                byte[] r1 = r3.publicKey
                int r1 = com.android.apksig.internal.apk.v4.V4Signature.bytesSize(r1)
                int r0 = r0 + r1
                int r0 = r0 + 4
                byte[] r1 = r3.signature
                int r1 = com.android.apksig.internal.apk.v4.V4Signature.bytesSize(r1)
                int r0 = r0 + r1
                java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r0)
                java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
                java.nio.ByteBuffer r1 = r1.order(r2)
                byte[] r2 = r3.apkDigest
                com.android.apksig.internal.apk.v4.V4Signature.writeBytes(r1, r2)
                byte[] r2 = r3.certificate
                com.android.apksig.internal.apk.v4.V4Signature.writeBytes(r1, r2)
                byte[] r2 = r3.additionalData
                com.android.apksig.internal.apk.v4.V4Signature.writeBytes(r1, r2)
                byte[] r2 = r3.publicKey
                com.android.apksig.internal.apk.v4.V4Signature.writeBytes(r1, r2)
                int r2 = r3.signatureAlgorithmId
                r1.putInt(r2)
                byte[] r2 = r3.signature
                com.android.apksig.internal.apk.v4.V4Signature.writeBytes(r1, r2)
                byte[] r2 = r1.array()
                return r2
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class SigningInfoBlock {
        public final int blockId;
        public final byte[] signingInfo;

        public SigningInfoBlock(int r1, byte[] r2) {
                r0 = this;
                r0.<init>()
                r0.blockId = r1
                r0.signingInfo = r2
                return
        }

        static com.android.apksig.internal.apk.v4.V4Signature.SigningInfoBlock fromByteBuffer(java.nio.ByteBuffer r3) throws java.io.IOException {
                int r0 = r3.getInt()
                byte[] r1 = com.android.apksig.internal.apk.v4.V4Signature.readBytes(r3)
                com.android.apksig.internal.apk.v4.V4Signature$SigningInfoBlock r2 = new com.android.apksig.internal.apk.v4.V4Signature$SigningInfoBlock
                r2.<init>(r0, r1)
                return r2
        }

        byte[] toByteArray() {
                r3 = this;
                byte[] r0 = r3.signingInfo
                int r0 = com.android.apksig.internal.apk.v4.V4Signature.bytesSize(r0)
                int r0 = r0 + 4
                java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r0)
                java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
                java.nio.ByteBuffer r1 = r1.order(r2)
                int r2 = r3.blockId
                r1.putInt(r2)
                byte[] r2 = r3.signingInfo
                com.android.apksig.internal.apk.v4.V4Signature.writeBytes(r1, r2)
                byte[] r2 = r1.array()
                return r2
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class SigningInfos {
        public final com.android.apksig.internal.apk.v4.V4Signature.SigningInfo signingInfo;
        public final com.android.apksig.internal.apk.v4.V4Signature.SigningInfoBlock[] signingInfoBlocks;

        public SigningInfos(com.android.apksig.internal.apk.v4.V4Signature.SigningInfo r2) {
                r1 = this;
                r1.<init>()
                r1.signingInfo = r2
                r0 = 0
                com.android.apksig.internal.apk.v4.V4Signature$SigningInfoBlock[] r0 = new com.android.apksig.internal.apk.v4.V4Signature.SigningInfoBlock[r0]
                r1.signingInfoBlocks = r0
                return
        }

        public SigningInfos(com.android.apksig.internal.apk.v4.V4Signature.SigningInfo r1, com.android.apksig.internal.apk.v4.V4Signature.SigningInfoBlock... r2) {
                r0 = this;
                r0.<init>()
                r0.signingInfo = r1
                r0.signingInfoBlocks = r2
                return
        }

        public static com.android.apksig.internal.apk.v4.V4Signature.SigningInfos fromByteArray(byte[] r5) throws java.io.IOException {
                java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r5)
                java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
                java.nio.ByteBuffer r0 = r0.order(r1)
                com.android.apksig.internal.apk.v4.V4Signature$SigningInfo r1 = com.android.apksig.internal.apk.v4.V4Signature.SigningInfo.fromByteBuffer(r0)
                boolean r2 = r0.hasRemaining()
                if (r2 != 0) goto L1a
                com.android.apksig.internal.apk.v4.V4Signature$SigningInfos r2 = new com.android.apksig.internal.apk.v4.V4Signature$SigningInfos
                r2.<init>(r1)
                return r2
            L1a:
                java.util.ArrayList r2 = new java.util.ArrayList
                r3 = 1
                r2.<init>(r3)
            L20:
                boolean r3 = r0.hasRemaining()
                if (r3 == 0) goto L2e
                com.android.apksig.internal.apk.v4.V4Signature$SigningInfoBlock r3 = com.android.apksig.internal.apk.v4.V4Signature.SigningInfoBlock.fromByteBuffer(r0)
                r2.add(r3)
                goto L20
            L2e:
                com.android.apksig.internal.apk.v4.V4Signature$SigningInfos r3 = new com.android.apksig.internal.apk.v4.V4Signature$SigningInfos
                int r4 = r2.size()
                com.android.apksig.internal.apk.v4.V4Signature$SigningInfoBlock[] r4 = new com.android.apksig.internal.apk.v4.V4Signature.SigningInfoBlock[r4]
                java.lang.Object[] r4 = r2.toArray(r4)
                com.android.apksig.internal.apk.v4.V4Signature$SigningInfoBlock[] r4 = (com.android.apksig.internal.apk.v4.V4Signature.SigningInfoBlock[]) r4
                r3.<init>(r1, r4)
                return r3
        }

        byte[] toByteArray() {
                r9 = this;
                com.android.apksig.internal.apk.v4.V4Signature$SigningInfoBlock[] r0 = r9.signingInfoBlocks
                int r0 = r0.length
                int r0 = r0 + 1
                byte[][] r0 = new byte[r0]
                com.android.apksig.internal.apk.v4.V4Signature$SigningInfo r1 = r9.signingInfo
                byte[] r1 = r1.toByteArray()
                r2 = 0
                r0[r2] = r1
                r1 = r0[r2]
                int r1 = r1.length
                r3 = 0
                com.android.apksig.internal.apk.v4.V4Signature$SigningInfoBlock[] r4 = r9.signingInfoBlocks
                int r4 = r4.length
            L17:
                if (r3 >= r4) goto L2e
                int r5 = r3 + 1
                com.android.apksig.internal.apk.v4.V4Signature$SigningInfoBlock[] r6 = r9.signingInfoBlocks
                r6 = r6[r3]
                byte[] r6 = r6.toByteArray()
                r0[r5] = r6
                int r5 = r3 + 1
                r5 = r0[r5]
                int r5 = r5.length
                int r1 = r1 + r5
                int r3 = r3 + 1
                goto L17
            L2e:
                r3 = 7168(0x1c00, float:1.0045E-41)
                if (r1 > r3) goto L57
                r3 = r0[r2]
                byte[] r3 = java.util.Arrays.copyOf(r3, r1)
                r4 = r0[r2]
                int r4 = r4.length
                r5 = 0
                com.android.apksig.internal.apk.v4.V4Signature$SigningInfoBlock[] r6 = r9.signingInfoBlocks
                int r6 = r6.length
            L3f:
                if (r5 >= r6) goto L56
                int r7 = r5 + 1
                r7 = r0[r7]
                int r8 = r5 + 1
                r8 = r0[r8]
                int r8 = r8.length
                java.lang.System.arraycopy(r7, r2, r3, r4, r8)
                int r7 = r5 + 1
                r7 = r0[r7]
                int r7 = r7.length
                int r4 = r4 + r7
                int r5 = r5 + 1
                goto L3f
            L56:
                return r3
            L57:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "Combined SigningInfos length exceeded limit of 7K: "
                java.lang.StringBuilder r3 = r3.append(r4)
                java.lang.StringBuilder r3 = r3.append(r1)
                java.lang.String r3 = r3.toString()
                r2.<init>(r3)
                throw r2
        }
    }

    V4Signature(int r1, byte[] r2, byte[] r3) {
            r0 = this;
            r0.<init>()
            r0.version = r1
            r0.hashingInfo = r2
            r0.signingInfos = r3
            return
    }

    static int bytesSize(byte[] r1) {
            if (r1 != 0) goto L4
            r0 = 0
            goto L5
        L4:
            int r0 = r1.length
        L5:
            int r0 = r0 + 4
            return r0
    }

    static byte[] getSignedData(long r3, com.android.apksig.internal.apk.v4.V4Signature.HashingInfo r5, com.android.apksig.internal.apk.v4.V4Signature.SigningInfo r6) {
            byte[] r0 = r5.salt
            int r0 = bytesSize(r0)
            int r0 = r0 + 17
            byte[] r1 = r5.rawRootHash
            int r1 = bytesSize(r1)
            int r0 = r0 + r1
            byte[] r1 = r6.apkDigest
            int r1 = bytesSize(r1)
            int r0 = r0 + r1
            byte[] r1 = r6.certificate
            int r1 = bytesSize(r1)
            int r0 = r0 + r1
            byte[] r1 = r6.additionalData
            int r1 = bytesSize(r1)
            int r0 = r0 + r1
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r0)
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r1 = r1.order(r2)
            r1.putInt(r0)
            r1.putLong(r3)
            int r2 = r5.hashAlgorithm
            r1.putInt(r2)
            byte r2 = r5.log2BlockSize
            r1.put(r2)
            byte[] r2 = r5.salt
            writeBytes(r1, r2)
            byte[] r2 = r5.rawRootHash
            writeBytes(r1, r2)
            byte[] r2 = r6.apkDigest
            writeBytes(r1, r2)
            byte[] r2 = r6.certificate
            writeBytes(r1, r2)
            byte[] r2 = r6.additionalData
            writeBytes(r1, r2)
            byte[] r2 = r1.array()
            return r2
    }

    static byte[] readBytes(java.io.InputStream r2) throws java.io.IOException {
            int r0 = readIntLE(r2)     // Catch: java.io.EOFException -> La
            byte[] r1 = new byte[r0]     // Catch: java.io.EOFException -> La
            readFully(r2, r1)     // Catch: java.io.EOFException -> La
            return r1
        La:
            r0 = move-exception
            r1 = 0
            return r1
    }

    static byte[] readBytes(java.nio.ByteBuffer r2) throws java.io.IOException {
            int r0 = r2.remaining()
            r1 = 4
            if (r0 < r1) goto L1d
            int r0 = r2.getInt()
            int r1 = r2.remaining()
            if (r1 < r0) goto L17
            byte[] r1 = new byte[r0]
            r2.get(r1)
            return r1
        L17:
            java.io.EOFException r1 = new java.io.EOFException
            r1.<init>()
            throw r1
        L1d:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
    }

    static com.android.apksig.internal.apk.v4.V4Signature readFrom(java.io.InputStream r4) throws java.io.IOException {
            int r0 = readIntLE(r4)
            r1 = 2
            if (r0 != r1) goto L15
            byte[] r1 = readBytes(r4)
            byte[] r2 = readBytes(r4)
            com.android.apksig.internal.apk.v4.V4Signature r3 = new com.android.apksig.internal.apk.v4.V4Signature
            r3.<init>(r0, r1, r2)
            return r3
        L15:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r2 = "Invalid signature version."
            r1.<init>(r2)
            throw r1
    }

    static void readFully(java.io.InputStream r4, byte[] r5) throws java.io.IOException {
            int r0 = r5.length
            r1 = 0
        L2:
            if (r1 >= r0) goto L14
            int r2 = r0 - r1
            int r2 = r4.read(r5, r1, r2)
            if (r2 < 0) goto Le
            int r1 = r1 + r2
            goto L2
        Le:
            java.io.EOFException r3 = new java.io.EOFException
            r3.<init>()
            throw r3
        L14:
            return
    }

    static int readIntLE(java.io.InputStream r3) throws java.io.IOException {
            r0 = 4
            byte[] r0 = new byte[r0]
            readFully(r3, r0)
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.wrap(r0)
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r1 = r1.order(r2)
            int r1 = r1.getInt()
            return r1
    }

    static void writeBytes(java.io.OutputStream r1, byte[] r2) throws java.io.IOException {
            if (r2 != 0) goto L7
            r0 = 0
            writeIntLE(r1, r0)
            return
        L7:
            int r0 = r2.length
            writeIntLE(r1, r0)
            r1.write(r2)
            return
    }

    static void writeBytes(java.nio.ByteBuffer r1, byte[] r2) {
            if (r2 != 0) goto L7
            r0 = 0
            r1.putInt(r0)
            return
        L7:
            int r0 = r2.length
            r1.putInt(r0)
            r1.put(r2)
            return
    }

    static void writeIntLE(java.io.OutputStream r2, int r3) throws java.io.IOException {
            r0 = 4
            byte[] r0 = new byte[r0]
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r0)
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r0 = r0.order(r1)
            java.nio.ByteBuffer r0 = r0.putInt(r3)
            byte[] r0 = r0.array()
            r2.write(r0)
            return
    }

    public void writeTo(java.io.OutputStream r2) throws java.io.IOException {
            r1 = this;
            int r0 = r1.version
            writeIntLE(r2, r0)
            byte[] r0 = r1.hashingInfo
            writeBytes(r2, r0)
            byte[] r0 = r1.signingInfos
            writeBytes(r2, r0)
            return
    }
}
