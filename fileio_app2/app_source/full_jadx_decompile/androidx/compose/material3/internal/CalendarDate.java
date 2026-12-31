package androidx.compose.material3.internal;
/* compiled from: CalendarModel.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0011\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0000H\u0096\u0002J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001aJ\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006 "}, d2 = {"Landroidx/compose/material3/internal/CalendarDate;", "", "year", "", "month", "dayOfMonth", "utcTimeMillis", "", "(IIIJ)V", "getDayOfMonth", "()I", "getMonth", "getUtcTimeMillis", "()J", "getYear", "compareTo", "other", "component1", "component2", "component3", "component4", "copy", "equals", "", "", "format", "", "calendarModel", "Landroidx/compose/material3/internal/CalendarModel;", "skeleton", "hashCode", "toString", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CalendarDate implements java.lang.Comparable<androidx.compose.material3.internal.CalendarDate> {
    public static final int $stable = 0;
    private final int dayOfMonth;
    private final int month;
    private final long utcTimeMillis;
    private final int year;

    static {
            return
    }

    public CalendarDate(int r1, int r2, int r3, long r4) {
            r0 = this;
            r0.<init>()
            r0.year = r1
            r0.month = r2
            r0.dayOfMonth = r3
            r0.utcTimeMillis = r4
            return
    }

    public static /* synthetic */ androidx.compose.material3.internal.CalendarDate copy$default(androidx.compose.material3.internal.CalendarDate r3, int r4, int r5, int r6, long r7, int r9, java.lang.Object r10) {
            r10 = r9 & 1
            if (r10 == 0) goto L6
            int r4 = r3.year
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lc
            int r5 = r3.month
        Lc:
            r10 = r5
            r5 = r9 & 4
            if (r5 == 0) goto L13
            int r6 = r3.dayOfMonth
        L13:
            r0 = r6
            r5 = r9 & 8
            if (r5 == 0) goto L1a
            long r7 = r3.utcTimeMillis
        L1a:
            r1 = r7
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r0
            r9 = r1
            androidx.compose.material3.internal.CalendarDate r3 = r5.copy(r6, r7, r8, r9)
            return r3
    }

    /* renamed from: compareTo  reason: avoid collision after fix types in other method */
    public int compareTo2(androidx.compose.material3.internal.CalendarDate r5) {
            r4 = this;
            long r0 = r4.utcTimeMillis
            long r2 = r5.utcTimeMillis
            int r5 = kotlin.jvm.internal.Intrinsics.compare(r0, r2)
            return r5
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(androidx.compose.material3.internal.CalendarDate r1) {
            r0 = this;
            androidx.compose.material3.internal.CalendarDate r1 = (androidx.compose.material3.internal.CalendarDate) r1
            int r1 = r0.compareTo2(r1)
            return r1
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
            int r0 = r1.dayOfMonth
            return r0
    }

    public final long component4() {
            r2 = this;
            long r0 = r2.utcTimeMillis
            return r0
    }

    public final androidx.compose.material3.internal.CalendarDate copy(int r8, int r9, int r10, long r11) {
            r7 = this;
            androidx.compose.material3.internal.CalendarDate r6 = new androidx.compose.material3.internal.CalendarDate
            r0 = r6
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4)
            return r6
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.material3.internal.CalendarDate
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.material3.internal.CalendarDate r8 = (androidx.compose.material3.internal.CalendarDate) r8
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
            int r1 = r7.dayOfMonth
            int r3 = r8.dayOfMonth
            if (r1 == r3) goto L21
            return r2
        L21:
            long r3 = r7.utcTimeMillis
            long r5 = r8.utcTimeMillis
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 == 0) goto L2a
            return r2
        L2a:
            return r0
    }

    public final java.lang.String format(androidx.compose.material3.internal.CalendarModel r2, java.lang.String r3) {
            r1 = this;
            java.util.Locale r0 = r2.getLocale()
            java.lang.String r2 = r2.formatWithSkeleton(r1, r3, r0)
            return r2
    }

    public final int getDayOfMonth() {
            r1 = this;
            int r0 = r1.dayOfMonth
            return r0
    }

    public final int getMonth() {
            r1 = this;
            int r0 = r1.month
            return r0
    }

    public final long getUtcTimeMillis() {
            r2 = this;
            long r0 = r2.utcTimeMillis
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
            int r1 = r3.dayOfMonth
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.utcTimeMillis
            int r1 = java.lang.Long.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CalendarDate(year="
            r0.<init>(r1)
            int r1 = r3.year
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", month="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.month
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", dayOfMonth="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.dayOfMonth
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", utcTimeMillis="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.utcTimeMillis
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
