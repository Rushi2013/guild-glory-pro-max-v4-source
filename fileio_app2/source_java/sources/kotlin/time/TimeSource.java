package kotlin.time;
/* compiled from: TimeSource.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u00042\u00020\u0001:\u0003\u0004\u0005\u0006J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lkotlin/time/TimeSource;", "", "markNow", "Lkotlin/time/TimeMark;", "Companion", "Monotonic", "WithComparableMarks", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public interface TimeSource {
    public static final kotlin.time.TimeSource.Companion Companion = null;

    /* compiled from: TimeSource.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lkotlin/time/TimeSource$Companion;", "", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    public static final class Companion {
        static final /* synthetic */ kotlin.time.TimeSource.Companion $$INSTANCE = null;

        static {
                kotlin.time.TimeSource$Companion r0 = new kotlin.time.TimeSource$Companion
                r0.<init>()
                kotlin.time.TimeSource.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* compiled from: TimeSource.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\tB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016\u0082\u0002\u0004\n\u0002\b!¨\u0006\n"}, d2 = {"Lkotlin/time/TimeSource$Monotonic;", "Lkotlin/time/TimeSource$WithComparableMarks;", "()V", "markNow", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "markNow-z9LOYto", "()J", "toString", "", "ValueTimeMark", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    public static final class Monotonic implements kotlin.time.TimeSource.WithComparableMarks {
        public static final kotlin.time.TimeSource.Monotonic INSTANCE = null;

        /* compiled from: TimeSource.kt */
        @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u0015\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u0006J\u001a\u0010\u000f\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001c\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0001H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b \u0010!J\u0018\u0010\u001c\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\"\u0010!J\u0018\u0010#\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b$\u0010!J\u0010\u0010%\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(R\u0012\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00060\u0003j\u0002`\u0004\u0082\u0002\u0004\n\u0002\b!¨\u0006)"}, d2 = {"Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "Lkotlin/time/ComparableTimeMark;", "reading", "", "Lkotlin/time/ValueTimeMarkReading;", "constructor-impl", "(J)J", "compareTo", "", "other", "compareTo-6eNON_k", "(JJ)I", "elapsedNow", "Lkotlin/time/Duration;", "elapsedNow-UwyO8pc", "equals", "", "", "equals-impl", "(JLjava/lang/Object;)Z", "hasNotPassedNow", "hasNotPassedNow-impl", "(J)Z", "hasPassedNow", "hasPassedNow-impl", "hashCode", "hashCode-impl", "(J)I", "minus", "minus-UwyO8pc", "(JLkotlin/time/ComparableTimeMark;)J", "duration", "minus-LRDsOJo", "(JJ)J", "minus-6eNON_k", "plus", "plus-LRDsOJo", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
        @kotlin.jvm.JvmInline
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
        public static final class ValueTimeMark implements kotlin.time.ComparableTimeMark {
            private final long reading;

            private /* synthetic */ ValueTimeMark(long r1) {
                    r0 = this;
                    r0.<init>()
                    r0.reading = r1
                    return
            }

            /* renamed from: box-impl  reason: not valid java name */
            public static final /* synthetic */ kotlin.time.TimeSource.Monotonic.ValueTimeMark m8089boximpl(long r1) {
                    kotlin.time.TimeSource$Monotonic$ValueTimeMark r0 = new kotlin.time.TimeSource$Monotonic$ValueTimeMark
                    r0.<init>(r1)
                    return r0
            }

            /* renamed from: compareTo-6eNON_k  reason: not valid java name */
            public static final int m8090compareTo6eNON_k(long r0, long r2) {
                    long r0 = m8099minus6eNON_k(r0, r2)
                    kotlin.time.Duration$Companion r2 = kotlin.time.Duration.Companion
                    long r2 = r2.m8052getZEROUwyO8pc()
                    int r0 = kotlin.time.Duration.m7948compareToLRDsOJo(r0, r2)
                    return r0
            }

            /* renamed from: compareTo-impl  reason: not valid java name */
            public static int m8091compareToimpl(long r1, kotlin.time.ComparableTimeMark r3) {
                    java.lang.String r0 = "other"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    kotlin.time.TimeSource$Monotonic$ValueTimeMark r1 = m8089boximpl(r1)
                    int r1 = r1.compareTo2(r3)
                    return r1
            }

            /* renamed from: constructor-impl  reason: not valid java name */
            public static long m8092constructorimpl(long r0) {
                    return r0
            }

            /* renamed from: elapsedNow-UwyO8pc  reason: not valid java name */
            public static long m8093elapsedNowUwyO8pc(long r1) {
                    kotlin.time.MonotonicTimeSource r0 = kotlin.time.MonotonicTimeSource.INSTANCE
                    long r1 = r0.m8082elapsedFrom6eNON_k(r1)
                    return r1
            }

            /* renamed from: equals-impl  reason: not valid java name */
            public static boolean m8094equalsimpl(long r4, java.lang.Object r6) {
                    boolean r0 = r6 instanceof kotlin.time.TimeSource.Monotonic.ValueTimeMark
                    r1 = 0
                    if (r0 != 0) goto L6
                    return r1
                L6:
                    kotlin.time.TimeSource$Monotonic$ValueTimeMark r6 = (kotlin.time.TimeSource.Monotonic.ValueTimeMark) r6
                    long r2 = r6.m8106unboximpl()
                    int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                    if (r4 == 0) goto L11
                    return r1
                L11:
                    r4 = 1
                    return r4
            }

            /* renamed from: equals-impl0  reason: not valid java name */
            public static final boolean m8095equalsimpl0(long r0, long r2) {
                    int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                    if (r0 != 0) goto L6
                    r0 = 1
                    goto L7
                L6:
                    r0 = 0
                L7:
                    return r0
            }

            /* renamed from: hasNotPassedNow-impl  reason: not valid java name */
            public static boolean m8096hasNotPassedNowimpl(long r0) {
                    long r0 = m8093elapsedNowUwyO8pc(r0)
                    boolean r0 = kotlin.time.Duration.m7982isNegativeimpl(r0)
                    return r0
            }

            /* renamed from: hasPassedNow-impl  reason: not valid java name */
            public static boolean m8097hasPassedNowimpl(long r0) {
                    long r0 = m8093elapsedNowUwyO8pc(r0)
                    boolean r0 = kotlin.time.Duration.m7982isNegativeimpl(r0)
                    r0 = r0 ^ 1
                    return r0
            }

            /* renamed from: hashCode-impl  reason: not valid java name */
            public static int m8098hashCodeimpl(long r0) {
                    int r0 = java.lang.Long.hashCode(r0)
                    return r0
            }

            /* renamed from: minus-6eNON_k  reason: not valid java name */
            public static final long m8099minus6eNON_k(long r1, long r3) {
                    kotlin.time.MonotonicTimeSource r0 = kotlin.time.MonotonicTimeSource.INSTANCE
                    long r1 = r0.m8081differenceBetweenfRLX17w(r1, r3)
                    return r1
            }

            /* renamed from: minus-LRDsOJo  reason: not valid java name */
            public static long m8100minusLRDsOJo(long r1, long r3) {
                    kotlin.time.MonotonicTimeSource r0 = kotlin.time.MonotonicTimeSource.INSTANCE
                    long r3 = kotlin.time.Duration.m8002unaryMinusUwyO8pc(r3)
                    long r1 = r0.m8080adjustReading6QKq23U(r1, r3)
                    return r1
            }

            /* renamed from: minus-UwyO8pc  reason: not valid java name */
            public static long m8101minusUwyO8pc(long r3, kotlin.time.ComparableTimeMark r5) {
                    java.lang.String r0 = "other"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    boolean r0 = r5 instanceof kotlin.time.TimeSource.Monotonic.ValueTimeMark
                    if (r0 == 0) goto L14
                    kotlin.time.TimeSource$Monotonic$ValueTimeMark r5 = (kotlin.time.TimeSource.Monotonic.ValueTimeMark) r5
                    long r0 = r5.m8106unboximpl()
                    long r3 = m8099minus6eNON_k(r3, r0)
                    return r3
                L14:
                    java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    java.lang.String r2 = "Subtracting or comparing time marks from different time sources is not possible: "
                    r1.<init>(r2)
                    java.lang.String r3 = m8103toStringimpl(r3)
                    java.lang.StringBuilder r3 = r1.append(r3)
                    java.lang.String r4 = " and "
                    java.lang.StringBuilder r3 = r3.append(r4)
                    java.lang.StringBuilder r3 = r3.append(r5)
                    java.lang.String r3 = r3.toString()
                    r0.<init>(r3)
                    throw r0
            }

            /* renamed from: plus-LRDsOJo  reason: not valid java name */
            public static long m8102plusLRDsOJo(long r1, long r3) {
                    kotlin.time.MonotonicTimeSource r0 = kotlin.time.MonotonicTimeSource.INSTANCE
                    long r1 = r0.m8080adjustReading6QKq23U(r1, r3)
                    return r1
            }

            /* renamed from: toString-impl  reason: not valid java name */
            public static java.lang.String m8103toStringimpl(long r2) {
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "ValueTimeMark(reading="
                    r0.<init>(r1)
                    java.lang.StringBuilder r2 = r0.append(r2)
                    r3 = 41
                    java.lang.StringBuilder r2 = r2.append(r3)
                    java.lang.String r2 = r2.toString()
                    return r2
            }

            @Override // java.lang.Comparable
            public /* bridge */ /* synthetic */ int compareTo(kotlin.time.ComparableTimeMark r1) {
                    r0 = this;
                    kotlin.time.ComparableTimeMark r1 = (kotlin.time.ComparableTimeMark) r1
                    int r1 = r0.compareTo2(r1)
                    return r1
            }

            @Override // kotlin.time.ComparableTimeMark
            /* renamed from: compareTo  reason: avoid collision after fix types in other method */
            public int compareTo2(kotlin.time.ComparableTimeMark r2) {
                    r1 = this;
                    r0 = r1
                    kotlin.time.ComparableTimeMark r0 = (kotlin.time.ComparableTimeMark) r0
                    int r2 = kotlin.time.ComparableTimeMark.DefaultImpls.compareTo(r0, r2)
                    return r2
            }

            @Override // kotlin.time.TimeMark
            /* renamed from: elapsedNow-UwyO8pc */
            public long mo7939elapsedNowUwyO8pc() {
                    r2 = this;
                    long r0 = r2.reading
                    long r0 = m8093elapsedNowUwyO8pc(r0)
                    return r0
            }

            @Override // kotlin.time.ComparableTimeMark
            public boolean equals(java.lang.Object r3) {
                    r2 = this;
                    long r0 = r2.reading
                    boolean r3 = m8094equalsimpl(r0, r3)
                    return r3
            }

            @Override // kotlin.time.TimeMark
            public boolean hasNotPassedNow() {
                    r2 = this;
                    long r0 = r2.reading
                    boolean r0 = m8096hasNotPassedNowimpl(r0)
                    return r0
            }

            @Override // kotlin.time.TimeMark
            public boolean hasPassedNow() {
                    r2 = this;
                    long r0 = r2.reading
                    boolean r0 = m8097hasPassedNowimpl(r0)
                    return r0
            }

            @Override // kotlin.time.ComparableTimeMark
            public int hashCode() {
                    r2 = this;
                    long r0 = r2.reading
                    int r0 = m8098hashCodeimpl(r0)
                    return r0
            }

            /* renamed from: minus-LRDsOJo  reason: not valid java name */
            public long m8104minusLRDsOJo(long r3) {
                    r2 = this;
                    long r0 = r2.reading
                    long r3 = m8100minusLRDsOJo(r0, r3)
                    return r3
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            /* renamed from: minus-LRDsOJo */
            public /* bridge */ /* synthetic */ kotlin.time.ComparableTimeMark mo7940minusLRDsOJo(long r1) {
                    r0 = this;
                    long r1 = r0.m8104minusLRDsOJo(r1)
                    kotlin.time.TimeSource$Monotonic$ValueTimeMark r1 = m8089boximpl(r1)
                    return r1
            }

            @Override // kotlin.time.TimeMark
            /* renamed from: minus-LRDsOJo */
            public /* bridge */ /* synthetic */ kotlin.time.TimeMark mo7940minusLRDsOJo(long r1) {
                    r0 = this;
                    long r1 = r0.m8104minusLRDsOJo(r1)
                    kotlin.time.TimeSource$Monotonic$ValueTimeMark r1 = m8089boximpl(r1)
                    return r1
            }

            @Override // kotlin.time.ComparableTimeMark
            /* renamed from: minus-UwyO8pc */
            public long mo7941minusUwyO8pc(kotlin.time.ComparableTimeMark r3) {
                    r2 = this;
                    java.lang.String r0 = "other"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    long r0 = r2.reading
                    long r0 = m8101minusUwyO8pc(r0, r3)
                    return r0
            }

            /* renamed from: plus-LRDsOJo  reason: not valid java name */
            public long m8105plusLRDsOJo(long r3) {
                    r2 = this;
                    long r0 = r2.reading
                    long r3 = m8102plusLRDsOJo(r0, r3)
                    return r3
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            /* renamed from: plus-LRDsOJo */
            public /* bridge */ /* synthetic */ kotlin.time.ComparableTimeMark mo7942plusLRDsOJo(long r1) {
                    r0 = this;
                    long r1 = r0.m8105plusLRDsOJo(r1)
                    kotlin.time.TimeSource$Monotonic$ValueTimeMark r1 = m8089boximpl(r1)
                    return r1
            }

            @Override // kotlin.time.TimeMark
            /* renamed from: plus-LRDsOJo */
            public /* bridge */ /* synthetic */ kotlin.time.TimeMark mo7942plusLRDsOJo(long r1) {
                    r0 = this;
                    long r1 = r0.m8105plusLRDsOJo(r1)
                    kotlin.time.TimeSource$Monotonic$ValueTimeMark r1 = m8089boximpl(r1)
                    return r1
            }

            public java.lang.String toString() {
                    r2 = this;
                    long r0 = r2.reading
                    java.lang.String r0 = m8103toStringimpl(r0)
                    return r0
            }

            /* renamed from: unbox-impl  reason: not valid java name */
            public final /* synthetic */ long m8106unboximpl() {
                    r2 = this;
                    long r0 = r2.reading
                    return r0
            }
        }

        static {
                kotlin.time.TimeSource$Monotonic r0 = new kotlin.time.TimeSource$Monotonic
                r0.<init>()
                kotlin.time.TimeSource.Monotonic.INSTANCE = r0
                return
        }

        private Monotonic() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // kotlin.time.TimeSource.WithComparableMarks, kotlin.time.TimeSource
        public /* bridge */ /* synthetic */ kotlin.time.ComparableTimeMark markNow() {
                r2 = this;
                long r0 = r2.m8088markNowz9LOYto()
                kotlin.time.TimeSource$Monotonic$ValueTimeMark r0 = kotlin.time.TimeSource.Monotonic.ValueTimeMark.m8089boximpl(r0)
                return r0
        }

        @Override // kotlin.time.TimeSource
        public /* bridge */ /* synthetic */ kotlin.time.TimeMark markNow() {
                r2 = this;
                long r0 = r2.m8088markNowz9LOYto()
                kotlin.time.TimeSource$Monotonic$ValueTimeMark r0 = kotlin.time.TimeSource.Monotonic.ValueTimeMark.m8089boximpl(r0)
                return r0
        }

        /* renamed from: markNow-z9LOYto  reason: not valid java name */
        public long m8088markNowz9LOYto() {
                r2 = this;
                kotlin.time.MonotonicTimeSource r0 = kotlin.time.MonotonicTimeSource.INSTANCE
                long r0 = r0.m8083markNowz9LOYto()
                return r0
        }

        public java.lang.String toString() {
                r1 = this;
                kotlin.time.MonotonicTimeSource r0 = kotlin.time.MonotonicTimeSource.INSTANCE
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: TimeSource.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lkotlin/time/TimeSource$WithComparableMarks;", "Lkotlin/time/TimeSource;", "markNow", "Lkotlin/time/ComparableTimeMark;", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    public interface WithComparableMarks extends kotlin.time.TimeSource {
        @Override // kotlin.time.TimeSource
        kotlin.time.ComparableTimeMark markNow();
    }

    static {
            kotlin.time.TimeSource$Companion r0 = kotlin.time.TimeSource.Companion.$$INSTANCE
            kotlin.time.TimeSource.Companion = r0
            return
    }

    kotlin.time.TimeMark markNow();
}
