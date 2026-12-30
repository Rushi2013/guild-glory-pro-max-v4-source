package com.android.apksig.internal.asn1.ber;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class ByteBufferBerDataValueReader implements com.android.apksig.internal.asn1.ber.BerDataValueReader {
    private final java.nio.ByteBuffer mBuf;

    public ByteBufferBerDataValueReader(java.nio.ByteBuffer r3) {
            r2 = this;
            r2.<init>()
            if (r3 == 0) goto L8
            r2.mBuf = r3
            return
        L8:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "buf == null"
            r0.<init>(r1)
            throw r0
    }

    private int readHighTagNumber() throws com.android.apksig.internal.asn1.ber.BerDataValueFormatException {
            r4 = this;
            r0 = 0
        L1:
            java.nio.ByteBuffer r1 = r4.mBuf
            boolean r1 = r1.hasRemaining()
            if (r1 == 0) goto L26
            java.nio.ByteBuffer r1 = r4.mBuf
            byte r1 = r1.get()
            r2 = 16777215(0xffffff, float:2.3509886E-38)
            if (r0 > r2) goto L1e
            int r0 = r0 << 7
            r2 = r1 & 127(0x7f, float:1.78E-43)
            r0 = r0 | r2
            r2 = r1 & 128(0x80, float:1.8E-43)
            if (r2 != 0) goto L1
            return r0
        L1e:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r2 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.String r3 = "Tag number too large"
            r2.<init>(r3)
            throw r2
        L26:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r1 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.String r2 = "Truncated tag number"
            r1.<init>(r2)
            throw r1
    }

    private int readLongFormLength(int r7) throws com.android.apksig.internal.asn1.ber.BerDataValueFormatException {
            r6 = this;
            r0 = r7 & 127(0x7f, float:1.78E-43)
            r1 = 4
            if (r0 > r1) goto L35
            r1 = 0
            r2 = 0
        L7:
            if (r2 >= r0) goto L34
            java.nio.ByteBuffer r3 = r6.mBuf
            boolean r3 = r3.hasRemaining()
            if (r3 == 0) goto L2c
            java.nio.ByteBuffer r3 = r6.mBuf
            byte r3 = r3.get()
            r4 = 8388607(0x7fffff, float:1.1754942E-38)
            if (r1 > r4) goto L24
            int r1 = r1 << 8
            r4 = r3 & 255(0xff, float:3.57E-43)
            r1 = r1 | r4
            int r2 = r2 + 1
            goto L7
        L24:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r4 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.String r5 = "Length too large"
            r4.<init>(r5)
            throw r4
        L2c:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r3 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.String r4 = "Truncated length"
            r3.<init>(r4)
            throw r3
        L34:
            return r1
        L35:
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

    private int readShortFormLength(int r2) {
            r1 = this;
            r0 = r2 & 127(0x7f, float:1.78E-43)
            return r0
    }

    private int readTagNumber(byte r3) throws com.android.apksig.internal.asn1.ber.BerDataValueFormatException {
            r2 = this;
            int r0 = com.android.apksig.internal.asn1.ber.BerEncoding.getTagNumber(r3)
            r1 = 31
            if (r0 != r1) goto Ld
            int r1 = r2.readHighTagNumber()
            return r1
        Ld:
            return r0
    }

    private int skipConstructedIndefiniteLengthContents() throws com.android.apksig.internal.asn1.ber.BerDataValueFormatException {
            r4 = this;
            java.nio.ByteBuffer r0 = r4.mBuf
            int r0 = r0.position()
        L6:
            java.nio.ByteBuffer r1 = r4.mBuf
            boolean r1 = r1.hasRemaining()
            if (r1 == 0) goto L3e
            java.nio.ByteBuffer r1 = r4.mBuf
            int r1 = r1.remaining()
            r2 = 1
            if (r1 <= r2) goto L3a
            java.nio.ByteBuffer r1 = r4.mBuf
            java.nio.ByteBuffer r2 = r4.mBuf
            int r2 = r2.position()
            short r1 = r1.getShort(r2)
            if (r1 != 0) goto L3a
            java.nio.ByteBuffer r1 = r4.mBuf
            int r1 = r1.position()
            int r1 = r1 - r0
            java.nio.ByteBuffer r2 = r4.mBuf
            java.nio.ByteBuffer r3 = r4.mBuf
            int r3 = r3.position()
            int r3 = r3 + 2
            r2.position(r3)
            return r1
        L3a:
            r4.readDataValue()
            goto L6
        L3e:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r1 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Truncated indefinite-length contents: "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.nio.ByteBuffer r3 = r4.mBuf
            int r3 = r3.position()
            int r3 = r3 - r0
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = " bytes read"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    private void skipDefiniteLengthContents(int r4) throws com.android.apksig.internal.asn1.ber.BerDataValueFormatException {
            r3 = this;
            java.nio.ByteBuffer r0 = r3.mBuf
            int r0 = r0.remaining()
            if (r0 < r4) goto L15
            java.nio.ByteBuffer r0 = r3.mBuf
            java.nio.ByteBuffer r1 = r3.mBuf
            int r1 = r1.position()
            int r1 = r1 + r4
            r0.position(r1)
            return
        L15:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r0 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Truncated contents. Need: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r2 = " bytes, available: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.nio.ByteBuffer r2 = r3.mBuf
            int r2 = r2.remaining()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    private int skipPrimitiveIndefiniteLengthContents() throws com.android.apksig.internal.asn1.ber.BerDataValueFormatException {
            r5 = this;
            r0 = 0
            r1 = 0
        L2:
            java.nio.ByteBuffer r2 = r5.mBuf
            boolean r2 = r2.hasRemaining()
            if (r2 == 0) goto L27
            java.nio.ByteBuffer r2 = r5.mBuf
            byte r2 = r2.get()
            int r1 = r1 + 1
            if (r1 < 0) goto L1f
            if (r2 != 0) goto L1d
            if (r0 == 0) goto L1b
            int r3 = r1 + (-2)
            return r3
        L1b:
            r0 = 1
            goto L1e
        L1d:
            r0 = 0
        L1e:
            goto L2
        L1f:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r3 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.String r4 = "Indefinite-length contents too long"
            r3.<init>(r4)
            throw r3
        L27:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r2 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Truncated indefinite-length contents: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r4 = " bytes read"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    @Override // com.android.apksig.internal.asn1.ber.BerDataValueReader
    public com.android.apksig.internal.asn1.ber.BerDataValue readDataValue() throws com.android.apksig.internal.asn1.ber.BerDataValueFormatException {
            r19 = this;
            r0 = r19
            java.nio.ByteBuffer r1 = r0.mBuf
            int r1 = r1.position()
            java.nio.ByteBuffer r2 = r0.mBuf
            boolean r2 = r2.hasRemaining()
            if (r2 != 0) goto L12
            r2 = 0
            return r2
        L12:
            java.nio.ByteBuffer r2 = r0.mBuf
            byte r2 = r2.get()
            int r9 = r0.readTagNumber(r2)
            boolean r10 = com.android.apksig.internal.asn1.ber.BerEncoding.isConstructed(r2)
            java.nio.ByteBuffer r3 = r0.mBuf
            boolean r3 = r3.hasRemaining()
            if (r3 == 0) goto Lbd
            java.nio.ByteBuffer r3 = r0.mBuf
            byte r3 = r3.get()
            r11 = r3 & 255(0xff, float:3.57E-43)
            r3 = r11 & 128(0x80, float:1.8E-43)
            if (r3 != 0) goto L45
            int r3 = r0.readShortFormLength(r11)
            java.nio.ByteBuffer r4 = r0.mBuf
            int r4 = r4.position()
            int r4 = r4 - r1
            r0.skipDefiniteLengthContents(r3)
            r12 = r3
            r13 = r4
            goto L6f
        L45:
            r3 = 128(0x80, float:1.8E-43)
            if (r11 == r3) goto L5a
            int r3 = r0.readLongFormLength(r11)
            java.nio.ByteBuffer r4 = r0.mBuf
            int r4 = r4.position()
            int r4 = r4 - r1
            r0.skipDefiniteLengthContents(r3)
            r12 = r3
            r13 = r4
            goto L6f
        L5a:
            java.nio.ByteBuffer r3 = r0.mBuf
            int r3 = r3.position()
            int r4 = r3 - r1
            if (r10 == 0) goto L69
            int r3 = r19.skipConstructedIndefiniteLengthContents()
            goto L6d
        L69:
            int r3 = r19.skipPrimitiveIndefiniteLengthContents()
        L6d:
            r12 = r3
            r13 = r4
        L6f:
            java.nio.ByteBuffer r3 = r0.mBuf
            int r14 = r3.position()
            java.nio.ByteBuffer r3 = r0.mBuf
            r3.position(r1)
            java.nio.ByteBuffer r3 = r0.mBuf
            int r15 = r3.limit()
            java.nio.ByteBuffer r3 = r0.mBuf
            r3.limit(r14)
            java.nio.ByteBuffer r3 = r0.mBuf
            java.nio.ByteBuffer r8 = r3.slice()
            java.nio.ByteBuffer r3 = r0.mBuf
            java.nio.ByteBuffer r4 = r0.mBuf
            int r4 = r4.limit()
            r3.position(r4)
            java.nio.ByteBuffer r3 = r0.mBuf
            r3.limit(r15)
            r8.position(r13)
            int r3 = r13 + r12
            r8.limit(r3)
            java.nio.ByteBuffer r16 = r8.slice()
            r8.clear()
            com.android.apksig.internal.asn1.ber.BerDataValue r17 = new com.android.apksig.internal.asn1.ber.BerDataValue
            int r6 = com.android.apksig.internal.asn1.ber.BerEncoding.getTagClass(r2)
            r3 = r17
            r4 = r8
            r5 = r16
            r7 = r10
            r18 = r8
            r8 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            return r17
        Lbd:
            com.android.apksig.internal.asn1.ber.BerDataValueFormatException r3 = new com.android.apksig.internal.asn1.ber.BerDataValueFormatException
            java.lang.String r4 = "Missing length"
            r3.<init>(r4)
            throw r3
    }
}
