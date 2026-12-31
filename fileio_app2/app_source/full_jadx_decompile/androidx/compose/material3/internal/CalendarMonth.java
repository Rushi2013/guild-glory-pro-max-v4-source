package androidx.compose.material3.internal;
/* compiled from: CalendarModel.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001dJ\t\u0010!\u001a\u00020\u0003HÖ\u0001J\u000e\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$J\t\u0010%\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000b¨\u0006&"}, d2 = {"Landroidx/compose/material3/internal/CalendarMonth;", "", "year", "", "month", "numberOfDays", "daysFromStartOfWeekToFirstOfMonth", "startUtcTimeMillis", "", "(IIIIJ)V", "getDaysFromStartOfWeekToFirstOfMonth", "()I", "endUtcTimeMillis", "getEndUtcTimeMillis", "()J", "getMonth", "getNumberOfDays", "getStartUtcTimeMillis", "getYear", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "format", "", "calendarModel", "Landroidx/compose/material3/internal/CalendarModel;", "skeleton", "hashCode", "indexIn", "years", "Lkotlin/ranges/IntRange;", "toString", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CalendarMonth {
    public static final int $stable = 0;
    private final int daysFromStartOfWeekToFirstOfMonth;
    private final long endUtcTimeMillis;
    private final int month;
    private final int numberOfDays;
    private final long startUtcTimeMillis;
    private final int year;

    static {
            return
    }

    public CalendarMonth(int r1, int r2, int r3, int r4, long r5) {
            r0 = this;
            r0.<init>()
            r0.year = r1
            r0.month = r2
            r0.numberOfDays = r3
            r0.daysFromStartOfWeekToFirstOfMonth = r4
            r0.startUtcTimeMillis = r5
            long r1 = (long) r3
            r3 = 86400000(0x5265c00, double:4.2687272E-316)
            long r1 = r1 * r3
            long r5 = r5 + r1
            r1 = 1
            long r5 = r5 - r1
            r0.endUtcTimeMillis = r5
            return
    }

    public static /* synthetic */ androidx.compose.material3.internal.CalendarMonth copy$default(androidx.compose.material3.internal.CalendarMonth r4, int r5, int r6, int r7, int r8, long r9, int r11, java.lang.Object r12) {
            r12 = r11 & 1
            if (r12 == 0) goto L6
            int r5 = r4.year
        L6:
            r12 = r11 & 2
            if (r12 == 0) goto Lc
            int r6 = r4.month
        Lc:
            r12 = r6
            r6 = r11 & 4
            if (r6 == 0) goto L13
            int r7 = r4.numberOfDays
        L13:
            r0 = r7
            r6 = r11 & 8
            if (r6 == 0) goto L1a
            int r8 = r4.daysFromStartOfWeekToFirstOfMonth
        L1a:
            r1 = r8
            r6 = r11 & 16
            if (r6 == 0) goto L21
            long r9 = r4.startUtcTimeMillis
        L21:
            r2 = r9
            r6 = r4
            r7 = r5
            r8 = r12
            r9 = r0
            r10 = r1
            r11 = r2
            androidx.compose.material3.internal.CalendarMonth r4 = r6.copy(r7, r8, r9, r10, r11)
            return r4
    }

    public final int component1() {
            r1 = this;
            int r0 = r1.year
            return r0
    }

    public final int component2() {
            r1 = this;
            int r0 = r1.month
            return r0
    }

    public final int component3() {
            r1 = this;
            int r0 = r1.numberOfDays
            return r0
    }

    public final int component4() {
            r1 = this;
            int r0 = r1.daysFromStartOfWeekToFirstOfMonth
            return r0
    }

    public final long component5() {
            r2 = this;
            long r0 = r2.startUtcTimeMillis
            return r0
    }

    public final androidx.compose.material3.internal.CalendarMonth copy(int r9, int r10, int r11, int r12, long r13) {
            r8 = this;
            androidx.compose.material3.internal.CalendarMonth r7 = new androidx.compose.material3.internal.CalendarMonth
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            return r7
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.material3.internal.CalendarMonth
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.material3.internal.CalendarMonth r8 = (androidx.compose.material3.internal.CalendarMonth) r8
            int r1 = r7.year
            int r3 = r8.year
            if (r1 == r3) goto L13
            return r2
        L13:
            int r1 = r7.month
            int r3 = r8.month
            if (r1 == r3) goto L1a
            return r2
        L1a:
            int r1 = r7.numberOfDays
            int r3 = r8.numberOfDays
            if (r1 == r3) goto L21
            return r2
        L21:
            int r1 = r7.daysFromStartOfWeekToFirstOfMonth
            int r3 = r8.daysFromStartOfWeekToFirstOfMonth
            if (r1 == r3) goto L28
            return r2
        L28:
            long r3 = r7.startUtcTimeMillis
            long r5 = r8.startUtcTimeMillis
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 == 0) goto L31
            return r2
        L31:
            return r0
    }

    public final java.lang.String format(androidx.compose.material3.internal.CalendarModel r2, java.lang.String r3) {
            r1 = this;
            java.util.Locale r0 = r2.getLocale()
            java.lang.String r2 = r2.formatWithSkeleton(r1, r3, r0)
            return r2
    }

    public final int getDaysFromStartOfWeekToFirstOfMonth() {
            r1 = this;
            int r0 = r1.daysFromStartOfWeekToFirstOfMonth
            return r0
    }

    public final long getEndUtcTimeMillis() {
            r2 = this;
            long r0 = r2.endUtcTimeMillis
            return r0
    }

    public final int getMonth() {
            r1 = this;
            int r0 = r1.month
            return r0
    }

    public final int getNumberOfDays() {
            r1 = this;
            int r0 = r1.numberOfDays
            return r0
    }

    public final long getStartUtcTimeMillis() {
            r2 = this;
            long r0 = r2.startUtcTimeMillis
            return r0
    }

    public final int getYear() {
            r1 = this;
            int r0 = r1.year
            return r0
    }

    public int hashCode() {
            r3 = this;
            int r0 = r3.year
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            int r1 = r3.month
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.numberOfDays
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.daysFromStartOfWeekToFirstOfMonth
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.startUtcTimeMillis
            int r1 = java.lang.Long.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public final int indexIn(kotlin.ranges.IntRange r2) {
            r1 = this;
            int r0 = r1.year
            int r2 = r2.getFirst()
            int r0 = r0 - r2
            int r0 = r0 * 12
            int r2 = r1.month
            int r0 = r0 + r2
            int r0 = r0 + (-1)
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CalendarMonth(year="
            r0.<init>(r1)
            int r1 = r3.year
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", month="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.month
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", numberOfDays="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.numberOfDays
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", daysFromStartOfWeekToFirstOfMonth="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.daysFromStartOfWeekToFirstOfMonth
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", startUtcTimeMillis="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.startUtcTimeMillis
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
