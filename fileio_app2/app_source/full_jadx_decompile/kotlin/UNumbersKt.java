package kotlin;
/* compiled from: UNumbers.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b)\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0087\b¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\bH\u0087\b¢\u0006\u0004\b\t\u0010\n\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u000bH\u0087\b¢\u0006\u0004\b\f\u0010\r\u001a\u0014\u0010\u000e\u001a\u00020\u0001*\u00020\u0002H\u0087\b¢\u0006\u0004\b\u000f\u0010\u0004\u001a\u0014\u0010\u000e\u001a\u00020\u0001*\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0010\u0010\u0007\u001a\u0014\u0010\u000e\u001a\u00020\u0001*\u00020\bH\u0087\b¢\u0006\u0004\b\u0011\u0010\n\u001a\u0014\u0010\u000e\u001a\u00020\u0001*\u00020\u000bH\u0087\b¢\u0006\u0004\b\u0012\u0010\r\u001a\u0014\u0010\u0013\u001a\u00020\u0001*\u00020\u0002H\u0087\b¢\u0006\u0004\b\u0014\u0010\u0004\u001a\u0014\u0010\u0013\u001a\u00020\u0001*\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0015\u0010\u0007\u001a\u0014\u0010\u0013\u001a\u00020\u0001*\u00020\bH\u0087\b¢\u0006\u0004\b\u0016\u0010\n\u001a\u0014\u0010\u0013\u001a\u00020\u0001*\u00020\u000bH\u0087\b¢\u0006\u0004\b\u0017\u0010\r\u001a\u001c\u0010\u0018\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001c\u0010\u0018\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001c\u0010\u0018\u001a\u00020\b*\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001c\u0010\u0018\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b \u0010!\u001a\u001c\u0010\"\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b#\u0010\u001b\u001a\u001c\u0010\"\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b$\u0010\u001d\u001a\u001c\u0010\"\u001a\u00020\b*\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b%\u0010\u001f\u001a\u001c\u0010\"\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b&\u0010!\u001a\u0014\u0010'\u001a\u00020\u0002*\u00020\u0002H\u0087\b¢\u0006\u0004\b(\u0010)\u001a\u0014\u0010'\u001a\u00020\u0005*\u00020\u0005H\u0087\b¢\u0006\u0004\b*\u0010\u0007\u001a\u0014\u0010'\u001a\u00020\b*\u00020\bH\u0087\b¢\u0006\u0004\b+\u0010,\u001a\u0014\u0010'\u001a\u00020\u000b*\u00020\u000bH\u0087\b¢\u0006\u0004\b-\u0010.\u001a\u0014\u0010/\u001a\u00020\u0002*\u00020\u0002H\u0087\b¢\u0006\u0004\b0\u0010)\u001a\u0014\u0010/\u001a\u00020\u0005*\u00020\u0005H\u0087\b¢\u0006\u0004\b1\u0010\u0007\u001a\u0014\u0010/\u001a\u00020\b*\u00020\bH\u0087\b¢\u0006\u0004\b2\u0010,\u001a\u0014\u0010/\u001a\u00020\u000b*\u00020\u000bH\u0087\b¢\u0006\u0004\b3\u0010.¨\u00064"}, d2 = {"countLeadingZeroBits", "", "Lkotlin/UByte;", "countLeadingZeroBits-7apg3OU", "(B)I", "Lkotlin/UInt;", "countLeadingZeroBits-WZ4Q5Ns", "(I)I", "Lkotlin/ULong;", "countLeadingZeroBits-VKZWuLQ", "(J)I", "Lkotlin/UShort;", "countLeadingZeroBits-xj2QHRw", "(S)I", "countOneBits", "countOneBits-7apg3OU", "countOneBits-WZ4Q5Ns", "countOneBits-VKZWuLQ", "countOneBits-xj2QHRw", "countTrailingZeroBits", "countTrailingZeroBits-7apg3OU", "countTrailingZeroBits-WZ4Q5Ns", "countTrailingZeroBits-VKZWuLQ", "countTrailingZeroBits-xj2QHRw", "rotateLeft", "bitCount", "rotateLeft-LxnNnR4", "(BI)B", "rotateLeft-V7xB4Y4", "(II)I", "rotateLeft-JSWoG40", "(JI)J", "rotateLeft-olVBNx4", "(SI)S", "rotateRight", "rotateRight-LxnNnR4", "rotateRight-V7xB4Y4", "rotateRight-JSWoG40", "rotateRight-olVBNx4", "takeHighestOneBit", "takeHighestOneBit-7apg3OU", "(B)B", "takeHighestOneBit-WZ4Q5Ns", "takeHighestOneBit-VKZWuLQ", "(J)J", "takeHighestOneBit-xj2QHRw", "(S)S", "takeLowestOneBit", "takeLowestOneBit-7apg3OU", "takeLowestOneBit-WZ4Q5Ns", "takeLowestOneBit-VKZWuLQ", "takeLowestOneBit-xj2QHRw", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class UNumbersKt {
    /* renamed from: countLeadingZeroBits-7apg3OU  reason: not valid java name */
    private static final int m6869countLeadingZeroBits7apg3OU(byte r0) {
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = java.lang.Integer.numberOfLeadingZeros(r0)
            int r0 = r0 + (-24)
            return r0
    }

    /* renamed from: countLeadingZeroBits-VKZWuLQ  reason: not valid java name */
    private static final int m6870countLeadingZeroBitsVKZWuLQ(long r0) {
            int r0 = java.lang.Long.numberOfLeadingZeros(r0)
            return r0
    }

    /* renamed from: countLeadingZeroBits-WZ4Q5Ns  reason: not valid java name */
    private static final int m6871countLeadingZeroBitsWZ4Q5Ns(int r0) {
            int r0 = java.lang.Integer.numberOfLeadingZeros(r0)
            return r0
    }

    /* renamed from: countLeadingZeroBits-xj2QHRw  reason: not valid java name */
    private static final int m6872countLeadingZeroBitsxj2QHRw(short r1) {
            r0 = 65535(0xffff, float:9.1834E-41)
            r1 = r1 & r0
            int r1 = java.lang.Integer.numberOfLeadingZeros(r1)
            int r1 = r1 + (-16)
            return r1
    }

    /* renamed from: countOneBits-7apg3OU  reason: not valid java name */
    private static final int m6873countOneBits7apg3OU(byte r0) {
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = kotlin.UInt.m6718constructorimpl(r0)
            int r0 = java.lang.Integer.bitCount(r0)
            return r0
    }

    /* renamed from: countOneBits-VKZWuLQ  reason: not valid java name */
    private static final int m6874countOneBitsVKZWuLQ(long r0) {
            int r0 = java.lang.Long.bitCount(r0)
            return r0
    }

    /* renamed from: countOneBits-WZ4Q5Ns  reason: not valid java name */
    private static final int m6875countOneBitsWZ4Q5Ns(int r0) {
            int r0 = java.lang.Integer.bitCount(r0)
            return r0
    }

    /* renamed from: countOneBits-xj2QHRw  reason: not valid java name */
    private static final int m6876countOneBitsxj2QHRw(short r1) {
            r0 = 65535(0xffff, float:9.1834E-41)
            r1 = r1 & r0
            int r1 = kotlin.UInt.m6718constructorimpl(r1)
            int r1 = java.lang.Integer.bitCount(r1)
            return r1
    }

    /* renamed from: countTrailingZeroBits-7apg3OU  reason: not valid java name */
    private static final int m6877countTrailingZeroBits7apg3OU(byte r0) {
            r0 = r0 | 256(0x100, float:3.59E-43)
            int r0 = java.lang.Integer.numberOfTrailingZeros(r0)
            return r0
    }

    /* renamed from: countTrailingZeroBits-VKZWuLQ  reason: not valid java name */
    private static final int m6878countTrailingZeroBitsVKZWuLQ(long r0) {
            int r0 = java.lang.Long.numberOfTrailingZeros(r0)
            return r0
    }

    /* renamed from: countTrailingZeroBits-WZ4Q5Ns  reason: not valid java name */
    private static final int m6879countTrailingZeroBitsWZ4Q5Ns(int r0) {
            int r0 = java.lang.Integer.numberOfTrailingZeros(r0)
            return r0
    }

    /* renamed from: countTrailingZeroBits-xj2QHRw  reason: not valid java name */
    private static final int m6880countTrailingZeroBitsxj2QHRw(short r1) {
            r0 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 | r0
            int r1 = java.lang.Integer.numberOfTrailingZeros(r1)
            return r1
    }

    /* renamed from: rotateLeft-JSWoG40  reason: not valid java name */
    private static final long m6881rotateLeftJSWoG40(long r0, int r2) {
            long r0 = java.lang.Long.rotateLeft(r0, r2)
            long r0 = kotlin.ULong.m6797constructorimpl(r0)
            return r0
    }

    /* renamed from: rotateLeft-LxnNnR4  reason: not valid java name */
    private static final byte m6882rotateLeftLxnNnR4(byte r0, int r1) {
            byte r0 = kotlin.NumbersKt.rotateLeft(r0, r1)
            byte r0 = kotlin.UByte.m6640constructorimpl(r0)
            return r0
    }

    /* renamed from: rotateLeft-V7xB4Y4  reason: not valid java name */
    private static final int m6883rotateLeftV7xB4Y4(int r0, int r1) {
            int r0 = java.lang.Integer.rotateLeft(r0, r1)
            int r0 = kotlin.UInt.m6718constructorimpl(r0)
            return r0
    }

    /* renamed from: rotateLeft-olVBNx4  reason: not valid java name */
    private static final short m6884rotateLeftolVBNx4(short r0, int r1) {
            short r0 = kotlin.NumbersKt.rotateLeft(r0, r1)
            short r0 = kotlin.UShort.m6904constructorimpl(r0)
            return r0
    }

    /* renamed from: rotateRight-JSWoG40  reason: not valid java name */
    private static final long m6885rotateRightJSWoG40(long r0, int r2) {
            long r0 = java.lang.Long.rotateRight(r0, r2)
            long r0 = kotlin.ULong.m6797constructorimpl(r0)
            return r0
    }

    /* renamed from: rotateRight-LxnNnR4  reason: not valid java name */
    private static final byte m6886rotateRightLxnNnR4(byte r0, int r1) {
            byte r0 = kotlin.NumbersKt.rotateRight(r0, r1)
            byte r0 = kotlin.UByte.m6640constructorimpl(r0)
            return r0
    }

    /* renamed from: rotateRight-V7xB4Y4  reason: not valid java name */
    private static final int m6887rotateRightV7xB4Y4(int r0, int r1) {
            int r0 = java.lang.Integer.rotateRight(r0, r1)
            int r0 = kotlin.UInt.m6718constructorimpl(r0)
            return r0
    }

    /* renamed from: rotateRight-olVBNx4  reason: not valid java name */
    private static final short m6888rotateRightolVBNx4(short r0, int r1) {
            short r0 = kotlin.NumbersKt.rotateRight(r0, r1)
            short r0 = kotlin.UShort.m6904constructorimpl(r0)
            return r0
    }

    /* renamed from: takeHighestOneBit-7apg3OU  reason: not valid java name */
    private static final byte m6889takeHighestOneBit7apg3OU(byte r0) {
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = java.lang.Integer.highestOneBit(r0)
            byte r0 = (byte) r0
            byte r0 = kotlin.UByte.m6640constructorimpl(r0)
            return r0
    }

    /* renamed from: takeHighestOneBit-VKZWuLQ  reason: not valid java name */
    private static final long m6890takeHighestOneBitVKZWuLQ(long r0) {
            long r0 = java.lang.Long.highestOneBit(r0)
            long r0 = kotlin.ULong.m6797constructorimpl(r0)
            return r0
    }

    /* renamed from: takeHighestOneBit-WZ4Q5Ns  reason: not valid java name */
    private static final int m6891takeHighestOneBitWZ4Q5Ns(int r0) {
            int r0 = java.lang.Integer.highestOneBit(r0)
            int r0 = kotlin.UInt.m6718constructorimpl(r0)
            return r0
    }

    /* renamed from: takeHighestOneBit-xj2QHRw  reason: not valid java name */
    private static final short m6892takeHighestOneBitxj2QHRw(short r1) {
            r0 = 65535(0xffff, float:9.1834E-41)
            r1 = r1 & r0
            int r1 = java.lang.Integer.highestOneBit(r1)
            short r1 = (short) r1
            short r1 = kotlin.UShort.m6904constructorimpl(r1)
            return r1
    }

    /* renamed from: takeLowestOneBit-7apg3OU  reason: not valid java name */
    private static final byte m6893takeLowestOneBit7apg3OU(byte r0) {
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = java.lang.Integer.lowestOneBit(r0)
            byte r0 = (byte) r0
            byte r0 = kotlin.UByte.m6640constructorimpl(r0)
            return r0
    }

    /* renamed from: takeLowestOneBit-VKZWuLQ  reason: not valid java name */
    private static final long m6894takeLowestOneBitVKZWuLQ(long r0) {
            long r0 = java.lang.Long.lowestOneBit(r0)
            long r0 = kotlin.ULong.m6797constructorimpl(r0)
            return r0
    }

    /* renamed from: takeLowestOneBit-WZ4Q5Ns  reason: not valid java name */
    private static final int m6895takeLowestOneBitWZ4Q5Ns(int r0) {
            int r0 = java.lang.Integer.lowestOneBit(r0)
            int r0 = kotlin.UInt.m6718constructorimpl(r0)
            return r0
    }

    /* renamed from: takeLowestOneBit-xj2QHRw  reason: not valid java name */
    private static final short m6896takeLowestOneBitxj2QHRw(short r1) {
            r0 = 65535(0xffff, float:9.1834E-41)
            r1 = r1 & r0
            int r1 = java.lang.Integer.lowestOneBit(r1)
            short r1 = (short) r1
            short r1 = kotlin.UShort.m6904constructorimpl(r1)
            return r1
    }
}
