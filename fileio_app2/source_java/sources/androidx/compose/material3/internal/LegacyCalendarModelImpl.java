package androidx.compose.material3.internal;
/* compiled from: LegacyCalendarModelImpl.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 02\u00020\u0001:\u00010B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0002J$\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00112\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H\u0016J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0018H\u0016J\u0014\u0010\u001c\u001a\u00020\u001d2\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H\u0016J\u0010\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u000bH\u0016J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u000bH\u0016J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J\u0018\u0010 \u001a\u00020!2\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0007H\u0016J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u0018H\u0016J\u0018\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020\u0007H\u0016J\u001a\u0010)\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0016J\u0018\u0010*\u001a\u00020!2\u0006\u0010'\u001a\u00020!2\u0006\u0010+\u001a\u00020\u0007H\u0016J\b\u0010,\u001a\u00020\u0011H\u0016J\u0014\u0010-\u001a\u00020#*\u00020\u000b2\u0006\u0010.\u001a\u00020/H\u0002J\f\u0010-\u001a\u00020#*\u00020!H\u0002R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR&\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u00061"}, d2 = {"Landroidx/compose/material3/internal/LegacyCalendarModelImpl;", "Landroidx/compose/material3/internal/CalendarModel;", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "(Ljava/util/Locale;)V", "firstDayOfWeek", "", "getFirstDayOfWeek", "()I", "today", "Landroidx/compose/material3/internal/CalendarDate;", "getToday", "()Landroidx/compose/material3/internal/CalendarDate;", "weekdayNames", "", "Lkotlin/Pair;", "", "getWeekdayNames", "()Ljava/util/List;", "dayInISO8601", "day", "formatWithPattern", "utcTimeMillis", "", "pattern", "getCanonicalDate", "timeInMillis", "getDateInputFormat", "Landroidx/compose/material3/internal/DateInputFormat;", "getDayOfWeek", "date", "getMonth", "Landroidx/compose/material3/internal/CalendarMonth;", "firstDayCalendar", "Ljava/util/Calendar;", "year", "month", "minusMonths", "from", "subtractedMonthsCount", "parse", "plusMonths", "addedMonthsCount", "toString", "toCalendar", "timeZone", "Ljava/util/TimeZone;", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LegacyCalendarModelImpl extends androidx.compose.material3.internal.CalendarModel {
    public static final int $stable = 0;
    public static final androidx.compose.material3.internal.LegacyCalendarModelImpl.Companion Companion = null;
    private static final java.util.TimeZone utcTimeZone = null;
    private final int firstDayOfWeek;
    private final java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> weekdayNames;

    /* compiled from: LegacyCalendarModelImpl.jvm.kt */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\n\u0010\f\u001a\u00060\rj\u0002`\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0010J0\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\b2\n\u0010\f\u001a\u00060\rj\u0002`\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/internal/LegacyCalendarModelImpl$Companion;", "", "()V", "utcTimeZone", "Ljava/util/TimeZone;", "getUtcTimeZone$material3_release", "()Ljava/util/TimeZone;", "formatWithPattern", "", "utcTimeMillis", "", "pattern", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "cache", "", "getCachedSimpleDateFormat", "Ljava/text/SimpleDateFormat;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        private final java.text.SimpleDateFormat getCachedSimpleDateFormat(java.lang.String r3, java.util.Locale r4, java.util.Map<java.lang.String, java.lang.Object> r5) {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.StringBuilder r0 = r0.append(r3)
                java.lang.String r1 = r4.toLanguageTag()
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                java.lang.Object r1 = r5.get(r0)
                if (r1 != 0) goto L2c
                java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat
                r1.<init>(r3, r4)
                androidx.compose.material3.internal.LegacyCalendarModelImpl$Companion r3 = androidx.compose.material3.internal.LegacyCalendarModelImpl.Companion
                java.util.TimeZone r3 = r3.getUtcTimeZone$material3_release()
                r1.setTimeZone(r3)
                r5.put(r0, r1)
            L2c:
                java.text.SimpleDateFormat r1 = (java.text.SimpleDateFormat) r1
                return r1
        }

        public final java.lang.String formatWithPattern(long r1, java.lang.String r3, java.util.Locale r4, java.util.Map<java.lang.String, java.lang.Object> r5) {
                r0 = this;
                java.text.SimpleDateFormat r3 = r0.getCachedSimpleDateFormat(r3, r4, r5)
                java.util.TimeZone r4 = r0.getUtcTimeZone$material3_release()
                java.util.Calendar r4 = java.util.Calendar.getInstance(r4)
                r4.setTimeInMillis(r1)
                long r1 = r4.getTimeInMillis()
                java.lang.Long r1 = java.lang.Long.valueOf(r1)
                java.lang.String r1 = r3.format(r1)
                return r1
        }

        public final java.util.TimeZone getUtcTimeZone$material3_release() {
                r1 = this;
                java.util.TimeZone r0 = androidx.compose.material3.internal.LegacyCalendarModelImpl.access$getUtcTimeZone$cp()
                return r0
        }
    }

    static {
            androidx.compose.material3.internal.LegacyCalendarModelImpl$Companion r0 = new androidx.compose.material3.internal.LegacyCalendarModelImpl$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.internal.LegacyCalendarModelImpl.Companion = r0
            r0 = 8
            androidx.compose.material3.internal.LegacyCalendarModelImpl.$stable = r0
            java.lang.String r0 = "UTC"
            java.util.TimeZone r0 = java.util.TimeZone.getTimeZone(r0)
            androidx.compose.material3.internal.LegacyCalendarModelImpl.utcTimeZone = r0
            return
    }

    public LegacyCalendarModelImpl(java.util.Locale r9) {
            r8 = this;
            r8.<init>(r9)
            java.util.Calendar r0 = java.util.Calendar.getInstance(r9)
            int r0 = r0.getFirstDayOfWeek()
            int r0 = r8.dayInISO8601(r0)
            r8.firstDayOfWeek = r0
            java.util.List r0 = kotlin.collections.CollectionsKt.createListBuilder()
            java.text.DateFormatSymbols r1 = new java.text.DateFormatSymbols
            r1.<init>(r9)
            java.lang.String[] r1 = r1.getWeekdays()
            java.text.DateFormatSymbols r2 = new java.text.DateFormatSymbols
            r2.<init>(r9)
            java.lang.String[] r9 = r2.getShortWeekdays()
            r2 = 2
            java.util.List r2 = kotlin.collections.ArraysKt.drop(r1, r2)
            int r3 = r2.size()
            r4 = 0
        L31:
            if (r4 >= r3) goto L48
            java.lang.Object r5 = r2.get(r4)
            java.lang.String r5 = (java.lang.String) r5
            kotlin.Pair r6 = new kotlin.Pair
            int r7 = r4 + 2
            r7 = r9[r7]
            r6.<init>(r5, r7)
            r0.add(r6)
            int r4 = r4 + 1
            goto L31
        L48:
            kotlin.Pair r2 = new kotlin.Pair
            r3 = 1
            r1 = r1[r3]
            r9 = r9[r3]
            r2.<init>(r1, r9)
            r0.add(r2)
            java.util.List r9 = kotlin.collections.CollectionsKt.build(r0)
            r8.weekdayNames = r9
            return
    }

    public static final /* synthetic */ java.util.TimeZone access$getUtcTimeZone$cp() {
            java.util.TimeZone r0 = androidx.compose.material3.internal.LegacyCalendarModelImpl.utcTimeZone
            return r0
    }

    private final int dayInISO8601(int r2) {
            r1 = this;
            int r2 = r2 + 6
            r0 = 7
            int r2 = r2 % r0
            if (r2 != 0) goto L7
            return r0
        L7:
            return r2
    }

    private final androidx.compose.material3.internal.CalendarMonth getMonth(java.util.Calendar r9) {
            r8 = this;
            r0 = 7
            int r0 = r9.get(r0)
            int r0 = r8.dayInISO8601(r0)
            int r1 = r8.getFirstDayOfWeek()
            int r0 = r0 - r1
            if (r0 >= 0) goto L12
            int r0 = r0 + 7
        L12:
            r5 = r0
            androidx.compose.material3.internal.CalendarMonth r0 = new androidx.compose.material3.internal.CalendarMonth
            r1 = 1
            int r2 = r9.get(r1)
            r3 = 2
            int r3 = r9.get(r3)
            int r3 = r3 + r1
            r1 = 5
            int r4 = r9.getActualMaximum(r1)
            long r6 = r9.getTimeInMillis()
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            return r0
    }

    private final java.util.Calendar toCalendar(androidx.compose.material3.internal.CalendarDate r3, java.util.TimeZone r4) {
            r2 = this;
            java.util.Calendar r4 = java.util.Calendar.getInstance(r4)
            r4.clear()
            int r0 = r3.getYear()
            r1 = 1
            r4.set(r1, r0)
            int r0 = r3.getMonth()
            int r0 = r0 - r1
            r1 = 2
            r4.set(r1, r0)
            r0 = 5
            int r3 = r3.getDayOfMonth()
            r4.set(r0, r3)
            return r4
    }

    private final java.util.Calendar toCalendar(androidx.compose.material3.internal.CalendarMonth r4) {
            r3 = this;
            java.util.TimeZone r0 = androidx.compose.material3.internal.LegacyCalendarModelImpl.utcTimeZone
            java.util.Calendar r0 = java.util.Calendar.getInstance(r0)
            long r1 = r4.getStartUtcTimeMillis()
            r0.setTimeInMillis(r1)
            return r0
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public java.lang.String formatWithPattern(long r7, java.lang.String r9, java.util.Locale r10) {
            r6 = this;
            androidx.compose.material3.internal.LegacyCalendarModelImpl$Companion r0 = androidx.compose.material3.internal.LegacyCalendarModelImpl.Companion
            java.util.Map r5 = r6.getFormatterCache$material3_release()
            r1 = r7
            r3 = r9
            r4 = r10
            java.lang.String r7 = r0.formatWithPattern(r1, r3, r4, r5)
            return r7
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public androidx.compose.material3.internal.CalendarDate getCanonicalDate(long r8) {
            r7 = this;
            java.util.TimeZone r0 = androidx.compose.material3.internal.LegacyCalendarModelImpl.utcTimeZone
            java.util.Calendar r0 = java.util.Calendar.getInstance(r0)
            r0.setTimeInMillis(r8)
            r8 = 11
            r9 = 0
            r0.set(r8, r9)
            r8 = 12
            r0.set(r8, r9)
            r8 = 13
            r0.set(r8, r9)
            r8 = 14
            r0.set(r8, r9)
            androidx.compose.material3.internal.CalendarDate r8 = new androidx.compose.material3.internal.CalendarDate
            r9 = 1
            int r2 = r0.get(r9)
            r1 = 2
            int r1 = r0.get(r1)
            int r3 = r1 + 1
            r9 = 5
            int r4 = r0.get(r9)
            long r5 = r0.getTimeInMillis()
            r1 = r8
            r1.<init>(r2, r3, r4, r5)
            return r8
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public androidx.compose.material3.internal.DateInputFormat getDateInputFormat(java.util.Locale r2) {
            r1 = this;
            r0 = 3
            java.text.DateFormat r2 = java.text.DateFormat.getDateInstance(r0, r2)
            java.lang.String r0 = "null cannot be cast to non-null type java.text.SimpleDateFormat"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            java.text.SimpleDateFormat r2 = (java.text.SimpleDateFormat) r2
            java.lang.String r2 = r2.toPattern()
            androidx.compose.material3.internal.DateInputFormat r2 = androidx.compose.material3.internal.CalendarModelKt.datePatternAsInputFormat(r2)
            return r2
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public int getDayOfWeek(androidx.compose.material3.internal.CalendarDate r2) {
            r1 = this;
            java.util.TimeZone r0 = java.util.TimeZone.getDefault()
            java.util.Calendar r2 = r1.toCalendar(r2, r0)
            r0 = 7
            int r2 = r2.get(r0)
            int r2 = r1.dayInISO8601(r2)
            return r2
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public int getFirstDayOfWeek() {
            r1 = this;
            int r0 = r1.firstDayOfWeek
            return r0
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public androidx.compose.material3.internal.CalendarMonth getMonth(int r3, int r4) {
            r2 = this;
            java.util.TimeZone r0 = androidx.compose.material3.internal.LegacyCalendarModelImpl.utcTimeZone
            java.util.Calendar r0 = java.util.Calendar.getInstance(r0)
            r0.clear()
            r1 = 1
            r0.set(r1, r3)
            r3 = 2
            int r4 = r4 - r1
            r0.set(r3, r4)
            r3 = 5
            r0.set(r3, r1)
            androidx.compose.material3.internal.CalendarMonth r3 = r2.getMonth(r0)
            return r3
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public androidx.compose.material3.internal.CalendarMonth getMonth(long r2) {
            r1 = this;
            java.util.TimeZone r0 = androidx.compose.material3.internal.LegacyCalendarModelImpl.utcTimeZone
            java.util.Calendar r0 = java.util.Calendar.getInstance(r0)
            r0.setTimeInMillis(r2)
            r2 = 5
            r3 = 1
            r0.set(r2, r3)
            r2 = 11
            r3 = 0
            r0.set(r2, r3)
            r2 = 12
            r0.set(r2, r3)
            r2 = 13
            r0.set(r2, r3)
            r2 = 14
            r0.set(r2, r3)
            androidx.compose.material3.internal.CalendarMonth r2 = r1.getMonth(r0)
            return r2
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public androidx.compose.material3.internal.CalendarMonth getMonth(androidx.compose.material3.internal.CalendarDate r2) {
            r1 = this;
            int r0 = r2.getYear()
            int r2 = r2.getMonth()
            androidx.compose.material3.internal.CalendarMonth r2 = r1.getMonth(r0, r2)
            return r2
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public androidx.compose.material3.internal.CalendarDate getToday() {
            r9 = this;
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            r1 = 11
            r2 = 0
            r0.set(r1, r2)
            r1 = 12
            r0.set(r1, r2)
            r1 = 13
            r0.set(r1, r2)
            r1 = 14
            r0.set(r1, r2)
            r1 = 15
            int r1 = r0.get(r1)
            r2 = 16
            int r2 = r0.get(r2)
            int r1 = r1 + r2
            androidx.compose.material3.internal.CalendarDate r8 = new androidx.compose.material3.internal.CalendarDate
            r2 = 1
            int r3 = r0.get(r2)
            r4 = 2
            int r4 = r0.get(r4)
            int r4 = r4 + r2
            r2 = 5
            int r5 = r0.get(r2)
            long r6 = r0.getTimeInMillis()
            long r0 = (long) r1
            long r6 = r6 + r0
            r2 = r8
            r2.<init>(r3, r4, r5, r6)
            return r8
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> getWeekdayNames() {
            r1 = this;
            java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r0 = r1.weekdayNames
            return r0
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public androidx.compose.material3.internal.CalendarMonth minusMonths(androidx.compose.material3.internal.CalendarMonth r2, int r3) {
            r1 = this;
            if (r3 > 0) goto L3
            return r2
        L3:
            java.util.Calendar r2 = r1.toCalendar(r2)
            r0 = 2
            int r3 = -r3
            r2.add(r0, r3)
            androidx.compose.material3.internal.CalendarMonth r2 = r1.getMonth(r2)
            return r2
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public androidx.compose.material3.internal.CalendarDate parse(java.lang.String r9, java.lang.String r10) {
            r8 = this;
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            r0.<init>(r10)
            java.util.TimeZone r10 = androidx.compose.material3.internal.LegacyCalendarModelImpl.utcTimeZone
            r0.setTimeZone(r10)
            r1 = 0
            r0.setLenient(r1)
            r1 = 0
            java.util.Date r9 = r0.parse(r9)     // Catch: java.text.ParseException -> L39
            if (r9 != 0) goto L16
            return r1
        L16:
            java.util.Calendar r10 = java.util.Calendar.getInstance(r10)     // Catch: java.text.ParseException -> L39
            r10.setTime(r9)     // Catch: java.text.ParseException -> L39
            androidx.compose.material3.internal.CalendarDate r9 = new androidx.compose.material3.internal.CalendarDate     // Catch: java.text.ParseException -> L39
            r0 = 1
            int r3 = r10.get(r0)     // Catch: java.text.ParseException -> L39
            r2 = 2
            int r2 = r10.get(r2)     // Catch: java.text.ParseException -> L39
            int r4 = r2 + 1
            r0 = 5
            int r5 = r10.get(r0)     // Catch: java.text.ParseException -> L39
            long r6 = r10.getTimeInMillis()     // Catch: java.text.ParseException -> L39
            r2 = r9
            r2.<init>(r3, r4, r5, r6)     // Catch: java.text.ParseException -> L39
            r1 = r9
        L39:
            return r1
    }

    @Override // androidx.compose.material3.internal.CalendarModel
    public androidx.compose.material3.internal.CalendarMonth plusMonths(androidx.compose.material3.internal.CalendarMonth r2, int r3) {
            r1 = this;
            if (r3 > 0) goto L3
            return r2
        L3:
            java.util.Calendar r2 = r1.toCalendar(r2)
            r0 = 2
            r2.add(r0, r3)
            androidx.compose.material3.internal.CalendarMonth r2 = r1.getMonth(r2)
            return r2
    }

    public java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = "LegacyCalendarModel"
            return r0
    }
}
