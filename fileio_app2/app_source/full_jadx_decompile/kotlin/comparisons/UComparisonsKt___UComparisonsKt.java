package kotlin.comparisons;
/* compiled from: _UComparisons.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\n\u0010\t\u001a\u00020\n\"\u00020\u0001H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0000\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a(\u0010\u0000\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\rH\u0087\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0000\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\r2\n\u0010\t\u001a\u00020\u0012\"\u00020\rH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0000\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a(\u0010\u0000\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0015H\u0087\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u0000\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\n\u0010\t\u001a\u00020\u001a\"\u00020\u0015H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010\u0000\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a(\u0010\u0000\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u001dH\u0087\b¢\u0006\u0004\b \u0010!\u001a#\u0010\u0000\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u001d2\n\u0010\t\u001a\u00020\"\"\u00020\u001dH\u0007¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010%\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b&\u0010\u0005\u001a(\u0010%\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b'\u0010\b\u001a#\u0010%\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\n\u0010\t\u001a\u00020\n\"\u00020\u0001H\u0007¢\u0006\u0004\b(\u0010\f\u001a\u001f\u0010%\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\rH\u0007¢\u0006\u0004\b)\u0010\u000f\u001a(\u0010%\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\rH\u0087\b¢\u0006\u0004\b*\u0010\u0011\u001a#\u0010%\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\r2\n\u0010\t\u001a\u00020\u0012\"\u00020\rH\u0007¢\u0006\u0004\b+\u0010\u0014\u001a\u001f\u0010%\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0015H\u0007¢\u0006\u0004\b,\u0010\u0017\u001a(\u0010%\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0015H\u0087\b¢\u0006\u0004\b-\u0010\u0019\u001a#\u0010%\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\n\u0010\t\u001a\u00020\u001a\"\u00020\u0015H\u0007¢\u0006\u0004\b.\u0010\u001c\u001a\u001f\u0010%\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u001dH\u0007¢\u0006\u0004\b/\u0010\u001f\u001a(\u0010%\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u001dH\u0087\b¢\u0006\u0004\b0\u0010!\u001a#\u0010%\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u001d2\n\u0010\t\u001a\u00020\"\"\u00020\u001dH\u0007¢\u0006\u0004\b1\u0010$¨\u00062"}, d2 = {"maxOf", "Lkotlin/UByte;", "a", "b", "maxOf-Kr8caGY", "(BB)B", "c", "maxOf-b33U2AM", "(BBB)B", "other", "Lkotlin/UByteArray;", "maxOf-Wr6uiD8", "(B[B)B", "Lkotlin/UInt;", "maxOf-J1ME1BU", "(II)I", "maxOf-WZ9TVnA", "(III)I", "Lkotlin/UIntArray;", "maxOf-Md2H83M", "(I[I)I", "Lkotlin/ULong;", "maxOf-eb3DHEI", "(JJ)J", "maxOf-sambcqE", "(JJJ)J", "Lkotlin/ULongArray;", "maxOf-R03FKyM", "(J[J)J", "Lkotlin/UShort;", "maxOf-5PvTz6A", "(SS)S", "maxOf-VKSA0NQ", "(SSS)S", "Lkotlin/UShortArray;", "maxOf-t1qELG4", "(S[S)S", "minOf", "minOf-Kr8caGY", "minOf-b33U2AM", "minOf-Wr6uiD8", "minOf-J1ME1BU", "minOf-WZ9TVnA", "minOf-Md2H83M", "minOf-eb3DHEI", "minOf-sambcqE", "minOf-R03FKyM", "minOf-5PvTz6A", "minOf-VKSA0NQ", "minOf-t1qELG4", "kotlin-stdlib"}, k = 5, mv = {1, 9, 0}, xi = 49, xs = "kotlin/comparisons/UComparisonsKt")
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
class UComparisonsKt___UComparisonsKt {
    public UComparisonsKt___UComparisonsKt() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: maxOf-5PvTz6A  reason: not valid java name */
    public static final short m7804maxOf5PvTz6A(short r2, short r3) {
            r0 = 65535(0xffff, float:9.1834E-41)
            r1 = r2 & r0
            r0 = r0 & r3
            int r0 = kotlin.jvm.internal.Intrinsics.compare(r1, r0)
            if (r0 < 0) goto Ld
            goto Le
        Ld:
            r2 = r3
        Le:
            return r2
    }

    /* renamed from: maxOf-J1ME1BU  reason: not valid java name */
    public static final int m7805maxOfJ1ME1BU(int r1, int r2) {
            int r0 = kotlin.UByte$$ExternalSyntheticBackport0.m$2(r1, r2)
            if (r0 < 0) goto L7
            goto L8
        L7:
            r1 = r2
        L8:
            return r1
    }

    /* renamed from: maxOf-Kr8caGY  reason: not valid java name */
    public static final byte m7806maxOfKr8caGY(byte r2, byte r3) {
            r0 = r2 & 255(0xff, float:3.57E-43)
            r1 = r3 & 255(0xff, float:3.57E-43)
            int r0 = kotlin.jvm.internal.Intrinsics.compare(r0, r1)
            if (r0 < 0) goto Lb
            goto Lc
        Lb:
            r2 = r3
        Lc:
            return r2
    }

    /* renamed from: maxOf-Md2H83M  reason: not valid java name */
    public static final int m7807maxOfMd2H83M(int r3, int... r4) {
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = kotlin.UIntArray.m6779getSizeimpl(r4)
            r1 = 0
        La:
            if (r1 >= r0) goto L17
            int r2 = kotlin.UIntArray.m6778getpVg5ArA(r4, r1)
            int r3 = kotlin.comparisons.UComparisonsKt.m7805maxOfJ1ME1BU(r3, r2)
            int r1 = r1 + 1
            goto La
        L17:
            return r3
    }

    /* renamed from: maxOf-R03FKyM  reason: not valid java name */
    public static final long m7808maxOfR03FKyM(long r4, long... r6) {
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = kotlin.ULongArray.m6858getSizeimpl(r6)
            r1 = 0
        La:
            if (r1 >= r0) goto L17
            long r2 = kotlin.ULongArray.m6857getsVKNKU(r6, r1)
            long r4 = kotlin.comparisons.UComparisonsKt.m7813maxOfeb3DHEI(r4, r2)
            int r1 = r1 + 1
            goto La
        L17:
            return r4
    }

    /* renamed from: maxOf-VKSA0NQ  reason: not valid java name */
    private static final short m7809maxOfVKSA0NQ(short r0, short r1, short r2) {
            short r1 = kotlin.comparisons.UComparisonsKt.m7804maxOf5PvTz6A(r1, r2)
            short r0 = kotlin.comparisons.UComparisonsKt.m7804maxOf5PvTz6A(r0, r1)
            return r0
    }

    /* renamed from: maxOf-WZ9TVnA  reason: not valid java name */
    private static final int m7810maxOfWZ9TVnA(int r0, int r1, int r2) {
            int r1 = kotlin.comparisons.UComparisonsKt.m7805maxOfJ1ME1BU(r1, r2)
            int r0 = kotlin.comparisons.UComparisonsKt.m7805maxOfJ1ME1BU(r0, r1)
            return r0
    }

    /* renamed from: maxOf-Wr6uiD8  reason: not valid java name */
    public static final byte m7811maxOfWr6uiD8(byte r3, byte... r4) {
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = kotlin.UByteArray.m6700getSizeimpl(r4)
            r1 = 0
        La:
            if (r1 >= r0) goto L17
            byte r2 = kotlin.UByteArray.m6699getw2LRezQ(r4, r1)
            byte r3 = kotlin.comparisons.UComparisonsKt.m7806maxOfKr8caGY(r3, r2)
            int r1 = r1 + 1
            goto La
        L17:
            return r3
    }

    /* renamed from: maxOf-b33U2AM  reason: not valid java name */
    private static final byte m7812maxOfb33U2AM(byte r0, byte r1, byte r2) {
            byte r1 = kotlin.comparisons.UComparisonsKt.m7806maxOfKr8caGY(r1, r2)
            byte r0 = kotlin.comparisons.UComparisonsKt.m7806maxOfKr8caGY(r0, r1)
            return r0
    }

    /* renamed from: maxOf-eb3DHEI  reason: not valid java name */
    public static final long m7813maxOfeb3DHEI(long r1, long r3) {
            int r0 = kotlin.UByte$$ExternalSyntheticBackport0.m(r1, r3)
            if (r0 < 0) goto L7
            goto L8
        L7:
            r1 = r3
        L8:
            return r1
    }

    /* renamed from: maxOf-sambcqE  reason: not valid java name */
    private static final long m7814maxOfsambcqE(long r0, long r2, long r4) {
            long r2 = kotlin.comparisons.UComparisonsKt.m7813maxOfeb3DHEI(r2, r4)
            long r0 = kotlin.comparisons.UComparisonsKt.m7813maxOfeb3DHEI(r0, r2)
            return r0
    }

    /* renamed from: maxOf-t1qELG4  reason: not valid java name */
    public static final short m7815maxOft1qELG4(short r3, short... r4) {
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = kotlin.UShortArray.m6963getSizeimpl(r4)
            r1 = 0
        La:
            if (r1 >= r0) goto L17
            short r2 = kotlin.UShortArray.m6962getMh2AYeg(r4, r1)
            short r3 = kotlin.comparisons.UComparisonsKt.m7804maxOf5PvTz6A(r3, r2)
            int r1 = r1 + 1
            goto La
        L17:
            return r3
    }

    /* renamed from: minOf-5PvTz6A  reason: not valid java name */
    public static final short m7816minOf5PvTz6A(short r2, short r3) {
            r0 = 65535(0xffff, float:9.1834E-41)
            r1 = r2 & r0
            r0 = r0 & r3
            int r0 = kotlin.jvm.internal.Intrinsics.compare(r1, r0)
            if (r0 > 0) goto Ld
            goto Le
        Ld:
            r2 = r3
        Le:
            return r2
    }

    /* renamed from: minOf-J1ME1BU  reason: not valid java name */
    public static final int m7817minOfJ1ME1BU(int r1, int r2) {
            int r0 = kotlin.UByte$$ExternalSyntheticBackport0.m$2(r1, r2)
            if (r0 > 0) goto L7
            goto L8
        L7:
            r1 = r2
        L8:
            return r1
    }

    /* renamed from: minOf-Kr8caGY  reason: not valid java name */
    public static final byte m7818minOfKr8caGY(byte r2, byte r3) {
            r0 = r2 & 255(0xff, float:3.57E-43)
            r1 = r3 & 255(0xff, float:3.57E-43)
            int r0 = kotlin.jvm.internal.Intrinsics.compare(r0, r1)
            if (r0 > 0) goto Lb
            goto Lc
        Lb:
            r2 = r3
        Lc:
            return r2
    }

    /* renamed from: minOf-Md2H83M  reason: not valid java name */
    public static final int m7819minOfMd2H83M(int r3, int... r4) {
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = kotlin.UIntArray.m6779getSizeimpl(r4)
            r1 = 0
        La:
            if (r1 >= r0) goto L17
            int r2 = kotlin.UIntArray.m6778getpVg5ArA(r4, r1)
            int r3 = kotlin.comparisons.UComparisonsKt.m7817minOfJ1ME1BU(r3, r2)
            int r1 = r1 + 1
            goto La
        L17:
            return r3
    }

    /* renamed from: minOf-R03FKyM  reason: not valid java name */
    public static final long m7820minOfR03FKyM(long r4, long... r6) {
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = kotlin.ULongArray.m6858getSizeimpl(r6)
            r1 = 0
        La:
            if (r1 >= r0) goto L17
            long r2 = kotlin.ULongArray.m6857getsVKNKU(r6, r1)
            long r4 = kotlin.comparisons.UComparisonsKt.m7825minOfeb3DHEI(r4, r2)
            int r1 = r1 + 1
            goto La
        L17:
            return r4
    }

    /* renamed from: minOf-VKSA0NQ  reason: not valid java name */
    private static final short m7821minOfVKSA0NQ(short r0, short r1, short r2) {
            short r1 = kotlin.comparisons.UComparisonsKt.m7816minOf5PvTz6A(r1, r2)
            short r0 = kotlin.comparisons.UComparisonsKt.m7816minOf5PvTz6A(r0, r1)
            return r0
    }

    /* renamed from: minOf-WZ9TVnA  reason: not valid java name */
    private static final int m7822minOfWZ9TVnA(int r0, int r1, int r2) {
            int r1 = kotlin.comparisons.UComparisonsKt.m7817minOfJ1ME1BU(r1, r2)
            int r0 = kotlin.comparisons.UComparisonsKt.m7817minOfJ1ME1BU(r0, r1)
            return r0
    }

    /* renamed from: minOf-Wr6uiD8  reason: not valid java name */
    public static final byte m7823minOfWr6uiD8(byte r3, byte... r4) {
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = kotlin.UByteArray.m6700getSizeimpl(r4)
            r1 = 0
        La:
            if (r1 >= r0) goto L17
            byte r2 = kotlin.UByteArray.m6699getw2LRezQ(r4, r1)
            byte r3 = kotlin.comparisons.UComparisonsKt.m7818minOfKr8caGY(r3, r2)
            int r1 = r1 + 1
            goto La
        L17:
            return r3
    }

    /* renamed from: minOf-b33U2AM  reason: not valid java name */
    private static final byte m7824minOfb33U2AM(byte r0, byte r1, byte r2) {
            byte r1 = kotlin.comparisons.UComparisonsKt.m7818minOfKr8caGY(r1, r2)
            byte r0 = kotlin.comparisons.UComparisonsKt.m7818minOfKr8caGY(r0, r1)
            return r0
    }

    /* renamed from: minOf-eb3DHEI  reason: not valid java name */
    public static final long m7825minOfeb3DHEI(long r1, long r3) {
            int r0 = kotlin.UByte$$ExternalSyntheticBackport0.m(r1, r3)
            if (r0 > 0) goto L7
            goto L8
        L7:
            r1 = r3
        L8:
            return r1
    }

    /* renamed from: minOf-sambcqE  reason: not valid java name */
    private static final long m7826minOfsambcqE(long r0, long r2, long r4) {
            long r2 = kotlin.comparisons.UComparisonsKt.m7825minOfeb3DHEI(r2, r4)
            long r0 = kotlin.comparisons.UComparisonsKt.m7825minOfeb3DHEI(r0, r2)
            return r0
    }

    /* renamed from: minOf-t1qELG4  reason: not valid java name */
    public static final short m7827minOft1qELG4(short r3, short... r4) {
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = kotlin.UShortArray.m6963getSizeimpl(r4)
            r1 = 0
        La:
            if (r1 >= r0) goto L17
            short r2 = kotlin.UShortArray.m6962getMh2AYeg(r4, r1)
            short r3 = kotlin.comparisons.UComparisonsKt.m7816minOf5PvTz6A(r3, r2)
            int r1 = r1 + 1
            goto La
        L17:
            return r3
    }
}
