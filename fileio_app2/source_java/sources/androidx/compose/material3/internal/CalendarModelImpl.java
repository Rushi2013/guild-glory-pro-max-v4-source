package androidx.compose.material3.internal;
/* compiled from: CalendarModelImpl.android.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005J$\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00112\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H\u0016J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0016H\u0016J\u0014\u0010\u001a\u001a\u00020\u001b2\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H\u0016J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u000bH\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u000bH\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0007H\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u0016H\u0016J\u0018\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u0007H\u0016J\u001a\u0010'\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0011H\u0016J\u0018\u0010(\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u0007H\u0016J\b\u0010*\u001a\u00020\u0011H\u0016J\f\u0010+\u001a\u00020!*\u00020\u000bH\u0002J\f\u0010+\u001a\u00020!*\u00020\u001fH\u0002R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR&\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006-"}, d2 = {"Landroidx/compose/material3/internal/CalendarModelImpl;", "Landroidx/compose/material3/internal/CalendarModel;", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "(Ljava/util/Locale;)V", "firstDayOfWeek", "", "getFirstDayOfWeek", "()I", "today", "Landroidx/compose/material3/internal/CalendarDate;", "getToday", "()Landroidx/compose/material3/internal/CalendarDate;", "weekdayNames", "", "Lkotlin/Pair;", "", "getWeekdayNames", "()Ljava/util/List;", "formatWithPattern", "utcTimeMillis", "", "pattern", "getCanonicalDate", "timeInMillis", "getDateInputFormat", "Landroidx/compose/material3/internal/DateInputFormat;", "getDayOfWeek", "date", "getMonth", "Landroidx/compose/material3/internal/CalendarMonth;", "firstDayLocalDate", "Ljava/time/LocalDate;", "year", "month", "minusMonths", "from", "subtractedMonthsCount", "parse", "plusMonths", "addedMonthsCount", "toString", "toLocalDate", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CalendarModelImpl extends androidx.compose.material3.internal.CalendarModel {
    public static final int $stable = 0;
    public static final androidx.compose.material3.internal.CalendarModelImpl.Companion Companion = null;
    private static final java.time.ZoneId utcTimeZoneId = null;
    private final int firstDayOfWeek;
    private final java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> weekdayNames;

    /* compiled from: CalendarModelImpl.android.kt */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\n\u0010\f\u001a\u00060\rj\u0002`\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0010J0\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\b2\n\u0010\f\u001a\u00060\rj\u0002`\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/internal/CalendarModelImpl$Companion;", "", "()V", "utcTimeZoneId", "Ljava/time/ZoneId;", "getUtcTimeZoneId$material3_release", "()Ljava/time/ZoneId;", "formatWithPattern", "", "utcTimeMillis", "", "pattern", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "cache", "", "getCachedDateTimeFormatter", "Ljava/time/format/DateTimeFormatter;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private final java.time.format.DateTimeFormatter getCachedDateTimeFormatter(java.lang.String r3, java.util.Locale r4, java.util.Map<java.lang.String, java.lang.Object> r5) {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "P:"
                r0.<init>(r1)
                java.lang.StringBuilder r0 = r0.append(r3)
                java.lang.String r1 = r4.toLanguageTag()
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                java.lang.Object r1 = r5.get(r0)
                if (r1 != 0) goto L2c
                java.time.format.DateTimeFormatter r3 = java.time.format.DateTimeFormatter.ofPattern(r3, r4)
                java.time.format.DecimalStyle r4 = java.time.format.DecimalStyle.of(r4)
                java.time.format.DateTimeFormatter r1 = r3.withDecimalStyle(r4)
                r5.put(r0, r1)
            L2c:
                java.lang.String r3 = "null cannot be cast to non-null type java.time.format.DateTimeFormatter"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r3)
                java.time.format.DateTimeFormatter r1 = (java.time.format.DateTimeFormatter) r1
                return r1
        }

        public final java.lang.String formatWithPattern(long r1, java.lang.String r3, java.util.Locale r4, java.util.Map<java.lang.String, java.lang.Object> r5) {
                r0 = this;
                java.time.format.DateTimeFormatter r3 = r0.getCachedDateTimeFormatter(r3, r4, r5)
                java.time.Instant r1 = java.time.Instant.ofEpochMilli(r1)
                java.time.ZoneId r2 = r0.getUtcTimeZoneId$material3_release()
                java.time.ZonedDateTime r1 = r1.atZone(r2)
                java.time.LocalDate r1 = r1.toLocalDate()
                java.lang.String r1 = r1.format(r3)
                return r1
        }

        public final java.time.ZoneId getUtcTimeZoneId$material3_release() {
                r1 = this;
                java.time.ZoneId r0 = androidx.compose.material3.internal.CalendarModelImpl.access$getUtcTimeZoneId$cp()
                return r0
        }
    }

    static {
            androidx.compose.material3.internal.CalendarModelImpl$Companion r0 = new androidx.compose.material3.internal.CalendarModelImpl$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.internal.CalendarModelImpl.Companion = r0
            r0 = 8
            androidx.compose.material3.internal.CalendarModelImpl.$stable = r0
            java.lang.String r0 = "UTC"
            java.time.ZoneId r0 = java.time.ZoneId.of(r0)
            androidx.compose.material3.internal.CalendarModelImpl.utcTimeZoneId = r0
            return
    }

    public CalendarModelImpl(java.util.Locale r8) {
            r7 = this;
            r7.<init>(r8)
            java.time.temporal.WeekFields r0 = java.time.temporal.WeekFields.of(r8)
            java.time.DayOfWeek r0 = r0.getFirstDayOfWeek()
            int r0 = r0.getValue()
            r7.firstDayOfWeek = r0
            java.time.DayOfWeek[] r0 = java.time.DayOfWeek.values()
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.length
            r1.<init>(r2)
            java.util.Collection r1 = (java.util.Collection) r1
            int r2 = r0.length
            r3 = 0
        L1f:
            if (r3 >= r2) goto L39
            r4 = r0[r3]
            java.time.format.TextStyle r5 = java.time.format.TextStyle.FULL
            java.lang.String r5 = r4.getDisplayName(r5, r8)
            java.time.format.TextStyle r6 = java.time.format.TextStyle.NARROW
            java.lang.String r4 = r4.getDisplayName(r6, r8)
            kotlin.Pair r4 = kotlin.TuplesKt.to(r5, r4)
            r1.add(r4)
            int r3 = r3 + 1
            goto L1f
        L39:
            java.util.List r1 = (java.util.List) r1
            r7.weekdayNames = r1
            return
    }

    public static final /* synthetic */ java.time.ZoneId access$getUtcTimeZoneId$cp() {
            java.time.ZoneId r0 = androidx.compose.material3.internal.CalendarModelImpl.utcTimeZoneId
            return r0
    }

    private final androidx.compose.material3.internal.CalendarMonth getMonth(java.time.LocalDate r9) {
            r8 = this;
            java.time.DayOfWeek r0 = r9.getDayOfWeek()
            int r0 = r0.getValue()
            int r1 = r8.getFirstDayOfWeek()
            int r0 = r0 - r1
            if (r0 >= 0) goto L11
            int r0 = r0 + 7
        L11:
            r5 = r0
            java.time.LocalTime r0 = java.time.LocalTime.MIDNIGHT
            java.time.LocalDateTime r0 = r9.atTime(r0)
            java.time.ZoneId r1 = androidx.compose.material3.internal.CalendarModelImpl.utcTimeZoneId
            java.time.ZonedDateTime r0 = r0.atZone(r1)
            java.time.Instant r0 = r0.toInstant()
            long r6 = r0.toEpochMilli()
            androidx.compose.material3.internal.CalendarMonth r0 = new androidx.compose.material3.internal.CalendarMonth
            int r2 = r9.getYear()
            int r3 = r9.getMonthValue()
            int r4 = r9.lengthOfMonth()
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            return r0
    }

    private final java.time.LocalDate toLocalDate(androidx.compose.material3.internal.CalendarDate r3) {
            r2 = this;
            int r0 = r3.getYear()
            int r1 = r3.getMonth()
            int r3 = r3.getDayOfMonth()
            java.time.LocalDate r3 = java.time.LocalDate.of(r0, r1, r3)
            return r3
    }

    private final java.time.LocalDate toLocalDate(androidx.compose.material3.internal.CalendarMonth r3) {
            r2 = this;
            long r0 = r3.getStartUtcTimeMillis()
            java.time.Instant r3 = java.time.Instant.ofEpochMilli(r0)
            java.time.ZoneId r0 = androidx.compose.material3.internal.CalendarModelImpl.utcTimeZoneId
            java.time.ZonedDateTime r3 = r3.atZone(r0)
            java.time.LocalDate r3 = r3.toLocalDate()
            return r3
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public java.lang.String formatWithPattern(long r7, java.lang.String r9, java.util.Locale r10) {
            r6 = this;
            androidx.compose.material3.internal.CalendarModelImpl$Companion r0 = androidx.compose.material3.internal.CalendarModelImpl.Companion
            java.util.Map r5 = r6.getFormatterCache$material3_release()
            r1 = r7
            r3 = r9
            r4 = r10
            java.lang.String r7 = r0.formatWithPattern(r1, r3, r4, r5)
            return r7
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public androidx.compose.material3.internal.CalendarDate getCanonicalDate(long r9) {
            r8 = this;
            java.time.Instant r9 = java.time.Instant.ofEpochMilli(r9)
            java.time.ZoneId r10 = androidx.compose.material3.internal.CalendarModelImpl.utcTimeZoneId
            java.time.ZonedDateTime r9 = r9.atZone(r10)
            java.time.LocalDate r9 = r9.toLocalDate()
            androidx.compose.material3.internal.CalendarDate r10 = new androidx.compose.material3.internal.CalendarDate
            int r1 = r9.getYear()
            int r2 = r9.getMonthValue()
            int r3 = r9.getDayOfMonth()
            java.time.LocalDateTime r9 = r9.atStartOfDay()
            java.time.ZoneOffset r0 = java.time.ZoneOffset.UTC
            long r4 = r9.toEpochSecond(r0)
            r9 = 1000(0x3e8, float:1.401E-42)
            long r6 = (long) r9
            long r4 = r4 * r6
            r0 = r10
            r0.<init>(r1, r2, r3, r4)
            return r10
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public androidx.compose.material3.internal.DateInputFormat getDateInputFormat(java.util.Locale r4) {
            r3 = this;
            java.time.format.FormatStyle r0 = java.time.format.FormatStyle.SHORT
            r1 = 0
            java.time.chrono.Chronology r2 = java.time.chrono.Chronology.ofLocale(r4)
            java.lang.String r4 = java.time.format.DateTimeFormatterBuilder.getLocalizedDateTimePattern(r0, r1, r2, r4)
            androidx.compose.material3.internal.DateInputFormat r4 = androidx.compose.material3.internal.CalendarModelKt.datePatternAsInputFormat(r4)
            return r4
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public int getDayOfWeek(androidx.compose.material3.internal.CalendarDate r1) {
            r0 = this;
            java.time.LocalDate r1 = r0.toLocalDate(r1)
            java.time.DayOfWeek r1 = r1.getDayOfWeek()
            int r1 = r1.getValue()
            return r1
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public int getFirstDayOfWeek() {
            r1 = this;
            int r0 = r1.firstDayOfWeek
            return r0
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public androidx.compose.material3.internal.CalendarMonth getMonth(int r2, int r3) {
            r1 = this;
            r0 = 1
            java.time.LocalDate r2 = java.time.LocalDate.of(r2, r3, r0)
            androidx.compose.material3.internal.CalendarMonth r2 = r1.getMonth(r2)
            return r2
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public androidx.compose.material3.internal.CalendarMonth getMonth(long r1) {
            r0 = this;
            java.time.Instant r1 = java.time.Instant.ofEpochMilli(r1)
            java.time.ZoneId r2 = androidx.compose.material3.internal.CalendarModelImpl.utcTimeZoneId
            java.time.ZonedDateTime r1 = r1.atZone(r2)
            r2 = 1
            java.time.ZonedDateTime r1 = r1.withDayOfMonth(r2)
            java.time.LocalDate r1 = r1.toLocalDate()
            androidx.compose.material3.internal.CalendarMonth r1 = r0.getMonth(r1)
            return r1
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public androidx.compose.material3.internal.CalendarMonth getMonth(androidx.compose.material3.internal.CalendarDate r3) {
            r2 = this;
            int r0 = r3.getYear()
            int r3 = r3.getMonth()
            r1 = 1
            java.time.LocalDate r3 = java.time.LocalDate.of(r0, r3, r1)
            androidx.compose.material3.internal.CalendarMonth r3 = r2.getMonth(r3)
            return r3
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public androidx.compose.material3.internal.CalendarDate getToday() {
            r8 = this;
            java.time.LocalDate r0 = java.time.LocalDate.now()
            androidx.compose.material3.internal.CalendarDate r7 = new androidx.compose.material3.internal.CalendarDate
            int r2 = r0.getYear()
            int r3 = r0.getMonthValue()
            int r4 = r0.getDayOfMonth()
            java.time.LocalTime r1 = java.time.LocalTime.MIDNIGHT
            java.time.LocalDateTime r0 = r0.atTime(r1)
            java.time.ZoneId r1 = androidx.compose.material3.internal.CalendarModelImpl.utcTimeZoneId
            java.time.ZonedDateTime r0 = r0.atZone(r1)
            java.time.Instant r0 = r0.toInstant()
            long r5 = r0.toEpochMilli()
            r1 = r7
            r1.<init>(r2, r3, r4, r5)
            return r7
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> getWeekdayNames() {
            r1 = this;
            java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r0 = r1.weekdayNames
            return r0
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public androidx.compose.material3.internal.CalendarMonth minusMonths(androidx.compose.material3.internal.CalendarMonth r3, int r4) {
            r2 = this;
            if (r4 > 0) goto L3
            return r3
        L3:
            java.time.LocalDate r3 = r2.toLocalDate(r3)
            long r0 = (long) r4
            java.time.LocalDate r3 = r3.minusMonths(r0)
            androidx.compose.material3.internal.CalendarMonth r3 = r2.getMonth(r3)
            return r3
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public androidx.compose.material3.internal.CalendarDate parse(java.lang.String r7, java.lang.String r8) {
            r6 = this;
            java.time.format.DateTimeFormatter r8 = java.time.format.DateTimeFormatter.ofPattern(r8)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7     // Catch: java.time.format.DateTimeParseException -> L35
            java.time.LocalDate r7 = java.time.LocalDate.parse(r7, r8)     // Catch: java.time.format.DateTimeParseException -> L35
            androidx.compose.material3.internal.CalendarDate r8 = new androidx.compose.material3.internal.CalendarDate     // Catch: java.time.format.DateTimeParseException -> L35
            int r1 = r7.getYear()     // Catch: java.time.format.DateTimeParseException -> L35
            java.time.Month r0 = r7.getMonth()     // Catch: java.time.format.DateTimeParseException -> L35
            int r2 = r0.getValue()     // Catch: java.time.format.DateTimeParseException -> L35
            int r3 = r7.getDayOfMonth()     // Catch: java.time.format.DateTimeParseException -> L35
            java.time.LocalTime r0 = java.time.LocalTime.MIDNIGHT     // Catch: java.time.format.DateTimeParseException -> L35
            java.time.LocalDateTime r7 = r7.atTime(r0)     // Catch: java.time.format.DateTimeParseException -> L35
            java.time.ZoneId r0 = androidx.compose.material3.internal.CalendarModelImpl.utcTimeZoneId     // Catch: java.time.format.DateTimeParseException -> L35
            java.time.ZonedDateTime r7 = r7.atZone(r0)     // Catch: java.time.format.DateTimeParseException -> L35
            java.time.Instant r7 = r7.toInstant()     // Catch: java.time.format.DateTimeParseException -> L35
            long r4 = r7.toEpochMilli()     // Catch: java.time.format.DateTimeParseException -> L35
            r0 = r8
            r0.<init>(r1, r2, r3, r4)     // Catch: java.time.format.DateTimeParseException -> L35
            goto L36
        L35:
            r8 = 0
        L36:
            return r8
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public androidx.compose.material3.internal.CalendarMonth plusMonths(androidx.compose.material3.internal.CalendarMonth r3, int r4) {
            r2 = this;
            if (r4 > 0) goto L3
            return r3
        L3:
            java.time.LocalDate r3 = r2.toLocalDate(r3)
            long r0 = (long) r4
            java.time.LocalDate r3 = r3.plusMonths(r0)
            androidx.compose.material3.internal.CalendarMonth r3 = r2.getMonth(r3)
            return r3
    }

    public java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = "CalendarModel"
            return r0
    }
}
