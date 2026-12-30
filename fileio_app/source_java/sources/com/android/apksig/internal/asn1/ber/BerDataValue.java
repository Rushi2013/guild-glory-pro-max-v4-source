package com.android.apksig.internal.asn1.ber;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class BerDataValue {
    private final boolean mConstructed;
    private final java.nio.ByteBuffer mEncoded;
    private final java.nio.ByteBuffer mEncodedContents;
    private final int mTagClass;
    private final int mTagNumber;

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static final class ParsedValueReader implements com.android.apksig.internal.asn1.ber.BerDataValueReader {
        private final com.android.apksig.internal.asn1.ber.BerDataValue mValue;
        private boolean mValueOutput;

        public ParsedValueReader(com.android.apksig.internal.asn1.ber.BerDataValue r1) {
                r0 = this;
                r0.<init>()
                r0.mValue = r1
                return
        }

        @Override // com.android.apksig.internal.asn1.ber.BerDataValueReader
        public com.android.apksig.internal.asn1.ber.BerDataValue readDataValue() throws com.android.apksig.internal.asn1.ber.BerDataValueFormatException {
                r1 = this;
                boolean r0 = r1.mValueOutput
                if (r0 == 0) goto L6
                r0 = 0
                return r0
            L6:
                r0 = 1
                r1.mValueOutput = r0
                com.android.apksig.internal.asn1.ber.BerDataValue r0 = r1.mValue
                return r0
        }
    }

    BerDataValue(java.nio.ByteBuffer r1, java.nio.ByteBuffer r2, int r3, boolean r4, int r5) {
            r0 = this;
            r0.<init>()
            r0.mEncoded = r1
            r0.mEncodedContents = r2
            r0.mTagClass = r3
            r0.mConstructed = r4
            r0.mTagNumber = r5
            return
    }

    public com.android.apksig.internal.asn1.ber.BerDataValueReader contentsReader() {
            r2 = this;
            com.android.apksig.internal.asn1.ber.ByteBufferBerDataValueReader r0 = new com.android.apksig.internal.asn1.ber.ByteBufferBerDataValueReader
            java.nio.ByteBuffer r1 = r2.getEncodedContents()
            r0.<init>(r1)
            return r0
    }

    public com.android.apksig.internal.asn1.ber.BerDataValueReader dataValueReader() {
            r1 = this;
            com.android.apksig.internal.asn1.ber.BerDataValue$ParsedValueReader r0 = new com.android.apksig.internal.asn1.ber.BerDataValue$ParsedValueReader
            r0.<init>(r1)
            return r0
    }

    public java.nio.ByteBuffer getEncoded() {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.mEncoded
            java.nio.ByteBuffer r0 = r0.slice()
            return r0
    }

    public java.nio.ByteBuffer getEncodedContents() {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.mEncodedContents
            java.nio.ByteBuffer r0 = r0.slice()
            return r0
    }

    public int getTagClass() {
            r1 = this;
            int r0 = r1.mTagClass
            return r0
    }

    public int getTagNumber() {
            r1 = this;
            int r0 = r1.mTagNumber
            return r0
    }

    public boolean isConstructed() {
            r1 = this;
            boolean r0 = r1.mConstructed
            return r0
    }
}
