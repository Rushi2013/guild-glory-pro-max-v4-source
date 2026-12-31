package androidx.compose.material3.internal;
/* compiled from: CalendarModel.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b \u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005J$\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\f2\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H&J$\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\f2\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004J$\u0010\u001e\u001a\u00020\f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010 \u001a\u00020\f2\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u001cH&J\u0016\u0010%\u001a\u00020&2\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H&J\u0010\u0010'\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0012H&J\u0010\u0010(\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u0012H&J\u0018\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0007H&J\u0010\u0010(\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u001cH&J\u0018\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u0007H&J\u001a\u0010-\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\fH&J\u0018\u0010.\u001a\u00020\"2\u0006\u0010+\u001a\u00020\"2\u0006\u0010/\u001a\u00020\u0007H&R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00170\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u00060"}, d2 = {"Landroidx/compose/material3/internal/CalendarModel;", "", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "(Ljava/util/Locale;)V", "firstDayOfWeek", "", "getFirstDayOfWeek", "()I", "formatterCache", "", "", "getFormatterCache$material3_release", "()Ljava/util/Map;", "getLocale", "()Ljava/util/Locale;", "today", "Landroidx/compose/material3/internal/CalendarDate;", "getToday", "()Landroidx/compose/material3/internal/CalendarDate;", "weekdayNames", "", "Lkotlin/Pair;", "getWeekdayNames", "()Ljava/util/List;", "formatWithPattern", "utcTimeMillis", "", "pattern", "formatWithSkeleton", "date", "skeleton", "month", "Landroidx/compose/material3/internal/CalendarMonth;", "getCanonicalDate", "timeInMillis", "getDateInputFormat", "Landroidx/compose/material3/internal/DateInputFormat;", "getDayOfWeek", "getMonth", "year", "minusMonths", "from", "subtractedMonthsCount", "parse", "plusMonths", "addedMonthsCount", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class CalendarModel {
    public static final int $stable = 8;
    private final java.util.Map<java.lang.String, java.lang.Object> formatterCache;
    private final java.util.Locale locale;

    static {
            return
    }

    public CalendarModel(java.util.Locale r1) {
            r0 = this;
            r0.<init>()
            r0.locale = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Map r1 = (java.util.Map) r1
            r0.formatterCache = r1
            return
    }

    public static /* synthetic */ java.lang.String formatWithSkeleton$default(androidx.compose.material3.internal.CalendarModel r0, androidx.compose.material3.internal.CalendarDate r1, java.lang.String r2, java.util.Locale r3, int r4, java.lang.Object r5) {
            if (r5 != 0) goto Ld
            r4 = r4 & 4
            if (r4 == 0) goto L8
            java.util.Locale r3 = r0.locale
        L8:
            java.lang.String r0 = r0.formatWithSkeleton(r1, r2, r3)
            return r0
        Ld:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: formatWithSkeleton"
            r0.<init>(r1)
            throw r0
    }

    public static /* synthetic */ java.lang.String formatWithSkeleton$default(androidx.compose.material3.internal.CalendarModel r0, androidx.compose.material3.internal.CalendarMonth r1, java.lang.String r2, java.util.Locale r3, int r4, java.lang.Object r5) {
            if (r5 != 0) goto Ld
            r4 = r4 & 4
            if (r4 == 0) goto L8
            java.util.Locale r3 = r0.locale
        L8:
            java.lang.String r0 = r0.formatWithSkeleton(r1, r2, r3)
            return r0
        Ld:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: formatWithSkeleton"
            r0.<init>(r1)
            throw r0
    }

    public static /* synthetic */ androidx.compose.material3.internal.DateInputFormat getDateInputFormat$default(androidx.compose.material3.internal.CalendarModel r0, java.util.Locale r1, int r2, java.lang.Object r3) {
            if (r3 != 0) goto Ld
            r2 = r2 & 1
            if (r2 == 0) goto L8
            java.util.Locale r1 = r0.locale
        L8:
            androidx.compose.material3.internal.DateInputFormat r0 = r0.getDateInputFormat(r1)
            return r0
        Ld:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: getDateInputFormat"
            r0.<init>(r1)
            throw r0
    }

    public abstract java.lang.String formatWithPattern(long r1, java.lang.String r3, java.util.Locale r4);

    public final java.lang.String formatWithSkeleton(androidx.compose.material3.internal.CalendarDate r3, java.lang.String r4, java.util.Locale r5) {
            r2 = this;
            long r0 = r3.getUtcTimeMillis()
            java.util.Map<java.lang.String, java.lang.Object> r3 = r2.formatterCache
            java.lang.String r3 = androidx.compose.material3.internal.CalendarModel_androidKt.formatWithSkeleton(r0, r4, r5, r3)
            return r3
    }

    public final java.lang.String formatWithSkeleton(androidx.compose.material3.internal.CalendarMonth r3, java.lang.String r4, java.util.Locale r5) {
            r2 = this;
            long r0 = r3.getStartUtcTimeMillis()
            java.util.Map<java.lang.String, java.lang.Object> r3 = r2.formatterCache
            java.lang.String r3 = androidx.compose.material3.internal.CalendarModel_androidKt.formatWithSkeleton(r0, r4, r5, r3)
            return r3
    }

    public abstract androidx.compose.material3.internal.CalendarDate getCanonicalDate(long r1);

    public abstract androidx.compose.material3.internal.DateInputFormat getDateInputFormat(java.util.Locale r1);

    public abstract int getDayOfWeek(androidx.compose.material3.internal.CalendarDate r1);

    public abstract int getFirstDayOfWeek();

    public final java.util.Map<java.lang.String, java.lang.Object> getFormatterCache$material3_release() {
            r1 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r1.formatterCache
            return r0
    }

    public final java.util.Locale getLocale() {
            r1 = this;
            java.util.Locale r0 = r1.locale
            return r0
    }

    public abstract androidx.compose.material3.internal.CalendarMonth getMonth(int r1, int r2);

    public abstract androidx.compose.material3.internal.CalendarMonth getMonth(long r1);

    public abstract androidx.compose.material3.internal.CalendarMonth getMonth(androidx.compose.material3.internal.CalendarDate r1);

    public abstract androidx.compose.material3.internal.CalendarDate getToday();

    public abstract java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> getWeekdayNames();

    public abstract androidx.compose.material3.internal.CalendarMonth minusMonths(androidx.compose.material3.internal.CalendarMonth r1, int r2);

    public abstract androidx.compose.material3.internal.CalendarDate parse(java.lang.String r1, java.lang.String r2);

    public abstract androidx.compose.material3.internal.CalendarMonth plusMonths(androidx.compose.material3.internal.CalendarMonth r1, int r2);
}
