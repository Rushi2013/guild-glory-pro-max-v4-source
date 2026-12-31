package kotlin.time;
/* compiled from: Duration.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b*\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001d\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010&\u001a\u0015\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u0010\u001a\u0015\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u0010\u001a\u0015\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u0010\u001a\u0015\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u0010\u001a\u0010\u0010/\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\u0001H\u0002\u001a\u0010\u00100\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u0001H\u0002\u001a\u001d\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0002¢\u0006\u0002\u00106\u001a\u0010\u00107\u001a\u00020\u00012\u0006\u00102\u001a\u000203H\u0002\u001a)\u00108\u001a\u00020\u0005*\u0002032\u0006\u00109\u001a\u00020\u00052\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u0002050;H\u0082\b\u001a)\u0010=\u001a\u000203*\u0002032\u0006\u00109\u001a\u00020\u00052\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u0002050;H\u0082\b\u001a\u001c\u0010>\u001a\u00020\u0007*\u00020\b2\u0006\u0010?\u001a\u00020\u0007H\u0087\n¢\u0006\u0004\b@\u0010A\u001a\u001c\u0010>\u001a\u00020\u0007*\u00020\u00052\u0006\u0010?\u001a\u00020\u0007H\u0087\n¢\u0006\u0004\bB\u0010C\u001a\u0019\u0010D\u001a\u00020\u0007*\u00020\b2\u0006\u0010E\u001a\u00020FH\u0007¢\u0006\u0002\u0010G\u001a\u0019\u0010D\u001a\u00020\u0007*\u00020\u00052\u0006\u0010E\u001a\u00020FH\u0007¢\u0006\u0002\u0010H\u001a\u0019\u0010D\u001a\u00020\u0007*\u00020\u00012\u0006\u0010E\u001a\u00020FH\u0007¢\u0006\u0002\u0010I\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000\"\u001e\u0010\u0006\u001a\u00020\u0007*\u00020\b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u001e\u0010\u0006\u001a\u00020\u0007*\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\t\u0010\r\u001a\u0004\b\u000b\u0010\u000e\"\u001e\u0010\u0006\u001a\u00020\u0007*\u00020\u00018FX\u0087\u0004¢\u0006\f\u0012\u0004\b\t\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010\"\u001e\u0010\u0011\u001a\u00020\u0007*\u00020\b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\n\u001a\u0004\b\u0013\u0010\f\"\u001e\u0010\u0011\u001a\u00020\u0007*\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000e\"\u001e\u0010\u0011\u001a\u00020\u0007*\u00020\u00018FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0010\"\u001e\u0010\u0014\u001a\u00020\u0007*\u00020\b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\n\u001a\u0004\b\u0016\u0010\f\"\u001e\u0010\u0014\u001a\u00020\u0007*\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u000e\"\u001e\u0010\u0014\u001a\u00020\u0007*\u00020\u00018FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0010\"\u001e\u0010\u0017\u001a\u00020\u0007*\u00020\b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\n\u001a\u0004\b\u0019\u0010\f\"\u001e\u0010\u0017\u001a\u00020\u0007*\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u000e\"\u001e\u0010\u0017\u001a\u00020\u0007*\u00020\u00018FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0019\u0010\u0010\"\u001e\u0010\u001a\u001a\u00020\u0007*\u00020\b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\n\u001a\u0004\b\u001c\u0010\f\"\u001e\u0010\u001a\u001a\u00020\u0007*\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\r\u001a\u0004\b\u001c\u0010\u000e\"\u001e\u0010\u001a\u001a\u00020\u0007*\u00020\u00018FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u001c\u0010\u0010\"\u001e\u0010\u001d\u001a\u00020\u0007*\u00020\b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\n\u001a\u0004\b\u001f\u0010\f\"\u001e\u0010\u001d\u001a\u00020\u0007*\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\r\u001a\u0004\b\u001f\u0010\u000e\"\u001e\u0010\u001d\u001a\u00020\u0007*\u00020\u00018FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\u000f\u001a\u0004\b\u001f\u0010\u0010\"\u001e\u0010 \u001a\u00020\u0007*\u00020\b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b!\u0010\n\u001a\u0004\b\"\u0010\f\"\u001e\u0010 \u001a\u00020\u0007*\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b!\u0010\r\u001a\u0004\b\"\u0010\u000e\"\u001e\u0010 \u001a\u00020\u0007*\u00020\u00018FX\u0087\u0004¢\u0006\f\u0012\u0004\b!\u0010\u000f\u001a\u0004\b\"\u0010\u0010¨\u0006J"}, d2 = {"MAX_MILLIS", "", "MAX_NANOS", "MAX_NANOS_IN_MILLIS", "NANOS_IN_MILLIS", "", "days", "Lkotlin/time/Duration;", "", "getDays$annotations", "(D)V", "getDays", "(D)J", "(I)V", "(I)J", "(J)V", "(J)J", "hours", "getHours$annotations", "getHours", "microseconds", "getMicroseconds$annotations", "getMicroseconds", "milliseconds", "getMilliseconds$annotations", "getMilliseconds", "minutes", "getMinutes$annotations", "getMinutes", "nanoseconds", "getNanoseconds$annotations", "getNanoseconds", "seconds", "getSeconds$annotations", "getSeconds", "durationOf", "normalValue", "unitDiscriminator", "(JI)J", "durationOfMillis", "normalMillis", "durationOfMillisNormalized", "millis", "durationOfNanos", "normalNanos", "durationOfNanosNormalized", "nanos", "millisToNanos", "nanosToMillis", "parseDuration", "value", "", "strictIso", "", "(Ljava/lang/String;Z)J", "parseOverLongIsoComponent", "skipWhile", "startIndex", "predicate", "Lkotlin/Function1;", "", "substringWhile", "times", "duration", "times-kIfJnKk", "(DJ)J", "times-mvk6XK0", "(IJ)J", "toDuration", "unit", "Lkotlin/time/DurationUnit;", "(DLkotlin/time/DurationUnit;)J", "(ILkotlin/time/DurationUnit;)J", "(JLkotlin/time/DurationUnit;)J", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class DurationKt {
    public static final long MAX_MILLIS = 4611686018427387903L;
    public static final long MAX_NANOS = 4611686018426999999L;
    private static final long MAX_NANOS_IN_MILLIS = 4611686018426L;
    public static final int NANOS_IN_MILLIS = 1000000;

    public static final /* synthetic */ long access$durationOf(long r0, int r2) {
            long r0 = durationOf(r0, r2)
            return r0
    }

    public static final /* synthetic */ long access$durationOfMillis(long r0) {
            long r0 = durationOfMillis(r0)
            return r0
    }

    public static final /* synthetic */ long access$durationOfMillisNormalized(long r0) {
            long r0 = durationOfMillisNormalized(r0)
            return r0
    }

    public static final /* synthetic */ long access$durationOfNanos(long r0) {
            long r0 = durationOfNanos(r0)
            return r0
    }

    public static final /* synthetic */ long access$durationOfNanosNormalized(long r0) {
            long r0 = durationOfNanosNormalized(r0)
            return r0
    }

    public static final /* synthetic */ long access$millisToNanos(long r0) {
            long r0 = millisToNanos(r0)
            return r0
    }

    public static final /* synthetic */ long access$nanosToMillis(long r0) {
            long r0 = nanosToMillis(r0)
            return r0
    }

    public static final /* synthetic */ long access$parseDuration(java.lang.String r0, boolean r1) {
            long r0 = parseDuration(r0, r1)
            return r0
    }

    private static final long durationOf(long r2, int r4) {
            r0 = 1
            long r2 = r2 << r0
            long r0 = (long) r4
            long r2 = r2 + r0
            long r2 = kotlin.time.Duration.m7949constructorimpl(r2)
            return r2
    }

    private static final long durationOfMillis(long r2) {
            r0 = 1
            long r2 = r2 << r0
            r0 = 1
            long r2 = r2 + r0
            long r2 = kotlin.time.Duration.m7949constructorimpl(r2)
            return r2
    }

    private static final long durationOfMillisNormalized(long r6) {
            r0 = -4611686018426(0xfffffbce4217d286, double:NaN)
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 > 0) goto L1b
            r0 = 4611686018427(0x431bde82d7b, double:2.278475631111E-311)
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 >= 0) goto L1b
            long r6 = millisToNanos(r6)
            long r6 = durationOfNanos(r6)
            goto L2e
        L1b:
            r2 = -4611686018427387903(0xc000000000000001, double:-2.0000000000000004)
            r4 = 4611686018427387903(0x3fffffffffffffff, double:1.9999999999999998)
            r0 = r6
            long r6 = kotlin.ranges.RangesKt.coerceIn(r0, r2, r4)
            long r6 = durationOfMillis(r6)
        L2e:
            return r6
    }

    private static final long durationOfNanos(long r1) {
            r0 = 1
            long r1 = r1 << r0
            long r1 = kotlin.time.Duration.m7949constructorimpl(r1)
            return r1
    }

    private static final long durationOfNanosNormalized(long r2) {
            r0 = -4611686018426999999(0xc00000000005eb41, double:-2.0000000001722644)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L17
            r0 = 4611686018427000000(0x3ffffffffffa14c0, double:1.999999999913868)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L17
            long r2 = durationOfNanos(r2)
            goto L1f
        L17:
            long r2 = nanosToMillis(r2)
            long r2 = durationOfMillis(r2)
        L1f:
            return r2
    }

    public static final /* synthetic */ long getDays(double r1) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.DAYS
            long r1 = toDuration(r1, r0)
            return r1
    }

    public static final /* synthetic */ long getDays(int r2) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.DAYS
            long r0 = toDuration(r2, r0)
            return r0
    }

    public static final /* synthetic */ long getDays(long r1) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.DAYS
            long r1 = toDuration(r1, r0)
            return r1
    }

    @kotlin.Deprecated(message = "Use 'Double.days' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.days", imports = {"kotlin.time.Duration.Companion.days"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getDays$annotations(double r0) {
            return
    }

    @kotlin.Deprecated(message = "Use 'Int.days' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.days", imports = {"kotlin.time.Duration.Companion.days"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getDays$annotations(int r0) {
            return
    }

    @kotlin.Deprecated(message = "Use 'Long.days' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.days", imports = {"kotlin.time.Duration.Companion.days"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getDays$annotations(long r0) {
            return
    }

    public static final /* synthetic */ long getHours(double r1) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.HOURS
            long r1 = toDuration(r1, r0)
            return r1
    }

    public static final /* synthetic */ long getHours(int r2) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.HOURS
            long r0 = toDuration(r2, r0)
            return r0
    }

    public static final /* synthetic */ long getHours(long r1) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.HOURS
            long r1 = toDuration(r1, r0)
            return r1
    }

    @kotlin.Deprecated(message = "Use 'Double.hours' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getHours$annotations(double r0) {
            return
    }

    @kotlin.Deprecated(message = "Use 'Int.hours' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getHours$annotations(int r0) {
            return
    }

    @kotlin.Deprecated(message = "Use 'Long.hours' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getHours$annotations(long r0) {
            return
    }

    public static final /* synthetic */ long getMicroseconds(double r1) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.MICROSECONDS
            long r1 = toDuration(r1, r0)
            return r1
    }

    public static final /* synthetic */ long getMicroseconds(int r2) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.MICROSECONDS
            long r0 = toDuration(r2, r0)
            return r0
    }

    public static final /* synthetic */ long getMicroseconds(long r1) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.MICROSECONDS
            long r1 = toDuration(r1, r0)
            return r1
    }

    @kotlin.Deprecated(message = "Use 'Double.microseconds' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getMicroseconds$annotations(double r0) {
            return
    }

    @kotlin.Deprecated(message = "Use 'Int.microseconds' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getMicroseconds$annotations(int r0) {
            return
    }

    @kotlin.Deprecated(message = "Use 'Long.microseconds' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getMicroseconds$annotations(long r0) {
            return
    }

    public static final /* synthetic */ long getMilliseconds(double r1) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.MILLISECONDS
            long r1 = toDuration(r1, r0)
            return r1
    }

    public static final /* synthetic */ long getMilliseconds(int r2) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.MILLISECONDS
            long r0 = toDuration(r2, r0)
            return r0
    }

    public static final /* synthetic */ long getMilliseconds(long r1) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.MILLISECONDS
            long r1 = toDuration(r1, r0)
            return r1
    }

    @kotlin.Deprecated(message = "Use 'Double.milliseconds' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getMilliseconds$annotations(double r0) {
            return
    }

    @kotlin.Deprecated(message = "Use 'Int.milliseconds' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getMilliseconds$annotations(int r0) {
            return
    }

    @kotlin.Deprecated(message = "Use 'Long.milliseconds' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getMilliseconds$annotations(long r0) {
            return
    }

    public static final /* synthetic */ long getMinutes(double r1) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.MINUTES
            long r1 = toDuration(r1, r0)
            return r1
    }

    public static final /* synthetic */ long getMinutes(int r2) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.MINUTES
            long r0 = toDuration(r2, r0)
            return r0
    }

    public static final /* synthetic */ long getMinutes(long r1) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.MINUTES
            long r1 = toDuration(r1, r0)
            return r1
    }

    @kotlin.Deprecated(message = "Use 'Double.minutes' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getMinutes$annotations(double r0) {
            return
    }

    @kotlin.Deprecated(message = "Use 'Int.minutes' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getMinutes$annotations(int r0) {
            return
    }

    @kotlin.Deprecated(message = "Use 'Long.minutes' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getMinutes$annotations(long r0) {
            return
    }

    public static final /* synthetic */ long getNanoseconds(double r1) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.NANOSECONDS
            long r1 = toDuration(r1, r0)
            return r1
    }

    public static final /* synthetic */ long getNanoseconds(int r2) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.NANOSECONDS
            long r0 = toDuration(r2, r0)
            return r0
    }

    public static final /* synthetic */ long getNanoseconds(long r1) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.NANOSECONDS
            long r1 = toDuration(r1, r0)
            return r1
    }

    @kotlin.Deprecated(message = "Use 'Double.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getNanoseconds$annotations(double r0) {
            return
    }

    @kotlin.Deprecated(message = "Use 'Int.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getNanoseconds$annotations(int r0) {
            return
    }

    @kotlin.Deprecated(message = "Use 'Long.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getNanoseconds$annotations(long r0) {
            return
    }

    public static final /* synthetic */ long getSeconds(double r1) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.SECONDS
            long r1 = toDuration(r1, r0)
            return r1
    }

    public static final /* synthetic */ long getSeconds(int r2) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.SECONDS
            long r0 = toDuration(r2, r0)
            return r0
    }

    public static final /* synthetic */ long getSeconds(long r1) {
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.SECONDS
            long r1 = toDuration(r1, r0)
            return r1
    }

    @kotlin.Deprecated(message = "Use 'Double.seconds' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getSeconds$annotations(double r0) {
            return
    }

    @kotlin.Deprecated(message = "Use 'Int.seconds' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getSeconds$annotations(int r0) {
            return
    }

    @kotlin.Deprecated(message = "Use 'Long.seconds' extension property from Duration.Companion instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getSeconds$annotations(long r0) {
            return
    }

    private static final long millisToNanos(long r2) {
            r0 = 1000000(0xf4240, float:1.401298E-39)
            long r0 = (long) r0
            long r2 = r2 * r0
            return r2
    }

    private static final long nanosToMillis(long r2) {
            r0 = 1000000(0xf4240, float:1.401298E-39)
            long r0 = (long) r0
            long r2 = r2 / r0
            return r2
    }

    private static final long parseDuration(java.lang.String r27, boolean r28) {
            r6 = r27
            int r7 = r27.length()
            if (r7 == 0) goto L2ad
            kotlin.time.Duration$Companion r0 = kotlin.time.Duration.Companion
            long r8 = r0.m8052getZEROUwyO8pc()
            r10 = 0
            char r0 = r6.charAt(r10)
            r1 = 43
            r2 = 45
            r11 = 1
            if (r0 == r1) goto L1e
            if (r0 == r2) goto L1e
            r12 = r10
            goto L1f
        L1e:
            r12 = r11
        L1f:
            if (r12 <= 0) goto L23
            r13 = r11
            goto L24
        L23:
            r13 = r10
        L24:
            r0 = 2
            r14 = 0
            if (r13 == 0) goto L33
            r1 = r6
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r1 = kotlin.text.StringsKt.startsWith$default(r1, r2, r10, r0, r14)
            if (r1 == 0) goto L33
            r15 = r11
            goto L34
        L33:
            r15 = r10
        L34:
            java.lang.String r5 = "No components"
            if (r7 <= r12) goto L2a6
            char r1 = r6.charAt(r12)
            r2 = 80
            java.lang.String r4 = "Unexpected order of duration components"
            r3 = 58
            r16 = r5
            r5 = 48
            java.lang.String r0 = "substring(...)"
            java.lang.String r10 = "null cannot be cast to non-null type java.lang.String"
            if (r1 != r2) goto L157
            int r12 = r12 + r11
            if (r12 == r7) goto L151
            r2 = r14
            r1 = 0
        L51:
            if (r12 >= r7) goto L14d
            char r13 = r6.charAt(r12)
            r11 = 84
            if (r13 != r11) goto L6a
            if (r1 != 0) goto L64
            int r12 = r12 + 1
            if (r12 == r7) goto L64
            r1 = 1
            r11 = 1
            goto L51
        L64:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L6a:
            r11 = r12
        L6b:
            int r13 = r27.length()
            if (r11 >= r13) goto L96
            char r13 = r6.charAt(r11)
            if (r5 > r13) goto L7d
            if (r13 >= r3) goto L7d
            r17 = r15
            r5 = 2
            goto L8d
        L7d:
            java.lang.String r16 = "+-."
            r3 = r16
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r17 = r15
            r5 = 2
            r15 = 0
            boolean r3 = kotlin.text.StringsKt.contains$default(r3, r13, r15, r5, r14)
            if (r3 == 0) goto L99
        L8d:
            int r11 = r11 + 1
            r15 = r17
            r3 = 58
            r5 = 48
            goto L6b
        L96:
            r17 = r15
            r5 = 2
        L99:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r10)
            java.lang.String r3 = r6.substring(r12, r11)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            r20 = r3
            java.lang.CharSequence r20 = (java.lang.CharSequence) r20
            int r11 = r20.length()
            if (r11 == 0) goto L147
            int r11 = r3.length()
            int r12 = r12 + r11
            r11 = r6
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            if (r12 < 0) goto L132
            int r13 = r11.length()
            if (r12 >= r13) goto L132
            char r11 = r11.charAt(r12)
            int r12 = r12 + 1
            kotlin.time.DurationUnit r11 = kotlin.time.DurationUnitKt.durationUnitByIsoChar(r11, r1)
            if (r2 == 0) goto Ld9
            r13 = r11
            java.lang.Enum r13 = (java.lang.Enum) r13
            int r2 = r2.compareTo(r13)
            if (r2 <= 0) goto Ld3
            goto Ld9
        Ld3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r4)
            throw r0
        Ld9:
            r24 = 6
            r25 = 0
            r21 = 46
            r22 = 0
            r23 = 0
            int r2 = kotlin.text.StringsKt.indexOf$default(r20, r21, r22, r23, r24, r25)
            kotlin.time.DurationUnit r13 = kotlin.time.DurationUnit.SECONDS
            if (r11 != r13) goto L11b
            if (r2 <= 0) goto L11b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r10)
            r13 = 0
            java.lang.String r15 = r3.substring(r13, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r15, r0)
            long r14 = parseOverLongIsoComponent(r15)
            long r13 = toDuration(r14, r11)
            long r8 = kotlin.time.Duration.m7985plusLRDsOJo(r8, r13)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r10)
            java.lang.String r2 = r3.substring(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            double r2 = java.lang.Double.parseDouble(r2)
            long r2 = toDuration(r2, r11)
            long r8 = kotlin.time.Duration.m7985plusLRDsOJo(r8, r2)
            goto L127
        L11b:
            long r2 = parseOverLongIsoComponent(r3)
            long r2 = toDuration(r2, r11)
            long r8 = kotlin.time.Duration.m7985plusLRDsOJo(r8, r2)
        L127:
            r2 = r11
            r15 = r17
            r3 = 58
            r5 = 48
            r11 = 1
            r14 = 0
            goto L51
        L132:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Missing unit for value "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L147:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L14d:
            r17 = r15
            goto L299
        L151:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L157:
            r17 = r15
            if (r28 != 0) goto L2a0
            int r1 = r7 - r12
            java.lang.String r2 = "Infinity"
            int r3 = r2.length()
            int r5 = java.lang.Math.max(r1, r3)
            r11 = 1
            r3 = 0
            r14 = r0
            r0 = r27
            r1 = r12
            r15 = 58
            r26 = r4
            r4 = r5
            r15 = r16
            r5 = r11
            boolean r0 = kotlin.text.StringsKt.regionMatches(r0, r1, r2, r3, r4, r5)
            if (r0 == 0) goto L183
            kotlin.time.Duration$Companion r0 = kotlin.time.Duration.Companion
            long r8 = r0.m8050getINFINITEUwyO8pc()
            goto L299
        L183:
            r0 = r13 ^ 1
            if (r13 == 0) goto L1a8
            char r1 = r6.charAt(r12)
            r2 = 40
            if (r1 != r2) goto L1a8
            r1 = r6
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            char r1 = kotlin.text.StringsKt.last(r1)
            r2 = 41
            if (r1 != r2) goto L1a8
            int r12 = r12 + 1
            int r7 = r7 + (-1)
            if (r12 == r7) goto L1a2
            r0 = 1
            goto L1a8
        L1a2:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r15)
            throw r0
        L1a8:
            r1 = 0
            r15 = 0
        L1aa:
            if (r12 >= r7) goto L299
            if (r15 == 0) goto L1c1
            if (r0 == 0) goto L1c1
        L1b0:
            int r2 = r27.length()
            if (r12 >= r2) goto L1c1
            char r2 = r6.charAt(r12)
            r3 = 32
            if (r2 != r3) goto L1c1
            int r12 = r12 + 1
            goto L1b0
        L1c1:
            r2 = r12
        L1c2:
            int r3 = r27.length()
            if (r2 >= r3) goto L1dc
            char r3 = r6.charAt(r2)
            r4 = 48
            r5 = 58
            if (r4 > r3) goto L1d5
            if (r3 >= r5) goto L1d5
            goto L1d9
        L1d5:
            r11 = 46
            if (r3 != r11) goto L1e0
        L1d9:
            int r2 = r2 + 1
            goto L1c2
        L1dc:
            r4 = 48
            r5 = 58
        L1e0:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r10)
            java.lang.String r2 = r6.substring(r12, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r14)
            r18 = r2
            java.lang.CharSequence r18 = (java.lang.CharSequence) r18
            int r3 = r18.length()
            if (r3 == 0) goto L293
            int r3 = r2.length()
            int r12 = r12 + r3
            r3 = r12
        L1fa:
            int r11 = r27.length()
            if (r3 >= r11) goto L20f
            char r11 = r6.charAt(r3)
            r13 = 97
            if (r13 > r11) goto L20f
            r13 = 123(0x7b, float:1.72E-43)
            if (r11 >= r13) goto L20f
            int r3 = r3 + 1
            goto L1fa
        L20f:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r10)
            java.lang.String r3 = r6.substring(r12, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r14)
            int r11 = r3.length()
            int r12 = r12 + r11
            kotlin.time.DurationUnit r3 = kotlin.time.DurationUnitKt.durationUnitByShortName(r3)
            if (r1 == 0) goto L236
            r11 = r3
            java.lang.Enum r11 = (java.lang.Enum) r11
            int r1 = r1.compareTo(r11)
            if (r1 <= 0) goto L22e
            goto L236
        L22e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1 = r26
            r0.<init>(r1)
            throw r0
        L236:
            r1 = r26
            r22 = 6
            r23 = 0
            r19 = 46
            r20 = 0
            r21 = 0
            int r11 = kotlin.text.StringsKt.indexOf$default(r18, r19, r20, r21, r22, r23)
            if (r11 <= 0) goto L280
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r10)
            r13 = 0
            java.lang.String r15 = r2.substring(r13, r11)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r15, r14)
            long r4 = java.lang.Long.parseLong(r15)
            long r4 = toDuration(r4, r3)
            long r4 = kotlin.time.Duration.m7985plusLRDsOJo(r8, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r10)
            java.lang.String r2 = r2.substring(r11)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r14)
            double r8 = java.lang.Double.parseDouble(r2)
            long r8 = toDuration(r8, r3)
            long r8 = kotlin.time.Duration.m7985plusLRDsOJo(r4, r8)
            if (r12 < r7) goto L278
            goto L28d
        L278:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Fractional component must be last"
            r0.<init>(r1)
            throw r0
        L280:
            r13 = 0
            long r4 = java.lang.Long.parseLong(r2)
            long r4 = toDuration(r4, r3)
            long r8 = kotlin.time.Duration.m7985plusLRDsOJo(r8, r4)
        L28d:
            r26 = r1
            r1 = r3
            r15 = 1
            goto L1aa
        L293:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L299:
            if (r17 == 0) goto L29f
            long r8 = kotlin.time.Duration.m8002unaryMinusUwyO8pc(r8)
        L29f:
            return r8
        L2a0:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L2a6:
            r15 = r5
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r15)
            throw r0
        L2ad:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The string is empty"
            r0.<init>(r1)
            throw r0
    }

    private static final long parseOverLongIsoComponent(java.lang.String r7) {
            int r0 = r7.length()
            r1 = 1
            r2 = 0
            r3 = 2
            r4 = 0
            if (r0 <= 0) goto L1a
            java.lang.String r5 = "+-"
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            char r6 = r7.charAt(r4)
            boolean r5 = kotlin.text.StringsKt.contains$default(r5, r6, r4, r3, r2)
            if (r5 == 0) goto L1a
            r5 = r1
            goto L1b
        L1a:
            r5 = r4
        L1b:
            int r0 = r0 - r5
            r6 = 16
            if (r0 <= r6) goto L6b
            kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
            r6 = r7
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            int r6 = kotlin.text.StringsKt.getLastIndex(r6)
            r0.<init>(r5, r6)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r5 = r0 instanceof java.util.Collection
            if (r5 == 0) goto L3c
            r5 = r0
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L3c
            goto L5a
        L3c:
            java.util.Iterator r0 = r0.iterator()
        L40:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L5a
            r5 = r0
            kotlin.collections.IntIterator r5 = (kotlin.collections.IntIterator) r5
            int r5 = r5.nextInt()
            char r5 = r7.charAt(r5)
            r6 = 48
            if (r6 > r5) goto L6b
            r6 = 58
            if (r5 >= r6) goto L6b
            goto L40
        L5a:
            char r7 = r7.charAt(r4)
            r0 = 45
            if (r7 != r0) goto L65
            r0 = -9223372036854775808
            goto L6a
        L65:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L6a:
            return r0
        L6b:
            java.lang.String r0 = "+"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r7, r0, r4, r3, r2)
            if (r0 == 0) goto L77
            java.lang.String r7 = kotlin.text.StringsKt.drop(r7, r1)
        L77:
            long r0 = java.lang.Long.parseLong(r7)
            return r0
    }

    private static final int skipWhile(java.lang.String r1, int r2, kotlin.jvm.functions.Function1<? super java.lang.Character, java.lang.Boolean> r3) {
        L0:
            int r0 = r1.length()
            if (r2 >= r0) goto L1d
            char r0 = r1.charAt(r2)
            java.lang.Character r0 = java.lang.Character.valueOf(r0)
            java.lang.Object r0 = r3.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L1d
            int r2 = r2 + 1
            goto L0
        L1d:
            return r2
    }

    private static final java.lang.String substringWhile(java.lang.String r2, int r3, kotlin.jvm.functions.Function1<? super java.lang.Character, java.lang.Boolean> r4) {
            r0 = r3
        L1:
            int r1 = r2.length()
            if (r0 >= r1) goto L1e
            char r1 = r2.charAt(r0)
            java.lang.Character r1 = java.lang.Character.valueOf(r1)
            java.lang.Object r1 = r4.invoke(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L1e
            int r0 = r0 + 1
            goto L1
        L1e:
            java.lang.String r4 = "null cannot be cast to non-null type java.lang.String"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r4)
            java.lang.String r2 = r2.substring(r3, r0)
            java.lang.String r3 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            return r2
    }

    /* renamed from: times-kIfJnKk  reason: not valid java name */
    private static final long m8075timeskIfJnKk(double r0, long r2) {
            long r0 = kotlin.time.Duration.m7986timesUwyO8pc(r2, r0)
            return r0
    }

    /* renamed from: times-mvk6XK0  reason: not valid java name */
    private static final long m8076timesmvk6XK0(int r0, long r1) {
            long r0 = kotlin.time.Duration.m7987timesUwyO8pc(r1, r0)
            return r0
    }

    public static final long toDuration(double r4, kotlin.time.DurationUnit r6) {
            java.lang.String r0 = "unit"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.NANOSECONDS
            double r0 = kotlin.time.DurationUnitKt.convertDurationUnit(r4, r6, r0)
            boolean r2 = java.lang.Double.isNaN(r0)
            if (r2 != 0) goto L3b
            long r0 = kotlin.math.MathKt.roundToLong(r0)
            r2 = -4611686018426999999(0xc00000000005eb41, double:-2.0000000001722644)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 > 0) goto L2c
            r2 = 4611686018427000000(0x3ffffffffffa14c0, double:1.999999999913868)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 >= 0) goto L2c
            long r4 = durationOfNanos(r0)
            goto L3a
        L2c:
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.MILLISECONDS
            double r4 = kotlin.time.DurationUnitKt.convertDurationUnit(r4, r6, r0)
            long r4 = kotlin.math.MathKt.roundToLong(r4)
            long r4 = durationOfMillisNormalized(r4)
        L3a:
            return r4
        L3b:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Duration value cannot be NaN."
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }

    public static final long toDuration(int r2, kotlin.time.DurationUnit r3) {
            java.lang.String r0 = "unit"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.SECONDS
            java.lang.Enum r0 = (java.lang.Enum) r0
            int r0 = r3.compareTo(r0)
            if (r0 > 0) goto L1b
            long r0 = (long) r2
            kotlin.time.DurationUnit r2 = kotlin.time.DurationUnit.NANOSECONDS
            long r2 = kotlin.time.DurationUnitKt.convertDurationUnitOverflow(r0, r3, r2)
            long r2 = durationOfNanos(r2)
            goto L20
        L1b:
            long r0 = (long) r2
            long r2 = toDuration(r0, r3)
        L20:
            return r2
    }

    public static final long toDuration(long r7, kotlin.time.DurationUnit r9) {
            java.lang.String r0 = "unit"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 4611686018426999999(0x3ffffffffffa14bf, double:1.9999999999138678)
            kotlin.time.DurationUnit r2 = kotlin.time.DurationUnit.NANOSECONDS
            long r0 = kotlin.time.DurationUnitKt.convertDurationUnitOverflow(r0, r2, r9)
            long r2 = -r0
            int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r2 > 0) goto L24
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 > 0) goto L24
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.NANOSECONDS
            long r7 = kotlin.time.DurationUnitKt.convertDurationUnitOverflow(r7, r9, r0)
            long r7 = durationOfNanos(r7)
            return r7
        L24:
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.MILLISECONDS
            long r1 = kotlin.time.DurationUnitKt.convertDurationUnit(r7, r9, r0)
            r3 = -4611686018427387903(0xc000000000000001, double:-2.0000000000000004)
            r5 = 4611686018427387903(0x3fffffffffffffff, double:1.9999999999999998)
            long r7 = kotlin.ranges.RangesKt.coerceIn(r1, r3, r5)
            long r7 = durationOfMillis(r7)
            return r7
    }
}
