package androidx.compose.material3;
/* compiled from: DatePicker.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b!\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\u0010\b\u001a\u00060\tj\u0002`\n¢\u0006\u0002\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/material3/BaseDatePickerStateImpl;", "", "initialDisplayedMonthMillis", "", "yearRange", "Lkotlin/ranges/IntRange;", "selectableDates", "Landroidx/compose/material3/SelectableDates;", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "(Ljava/lang/Long;Lkotlin/ranges/IntRange;Landroidx/compose/material3/SelectableDates;Ljava/util/Locale;)V", "_displayedMonth", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/material3/internal/CalendarMonth;", "calendarModel", "Landroidx/compose/material3/internal/CalendarModel;", "getCalendarModel", "()Landroidx/compose/material3/internal/CalendarModel;", "monthMillis", "displayedMonthMillis", "getDisplayedMonthMillis", "()J", "setDisplayedMonthMillis", "(J)V", "getSelectableDates", "()Landroidx/compose/material3/SelectableDates;", "getYearRange", "()Lkotlin/ranges/IntRange;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class BaseDatePickerStateImpl {
    public static final int $stable = 0;
    private androidx.compose.runtime.MutableState<androidx.compose.material3.internal.CalendarMonth> _displayedMonth;
    private final androidx.compose.material3.internal.CalendarModel calendarModel;
    private final androidx.compose.material3.SelectableDates selectableDates;
    private final kotlin.ranges.IntRange yearRange;

    static {
            return
    }

    public BaseDatePickerStateImpl(java.lang.Long r3, kotlin.ranges.IntRange r4, androidx.compose.material3.SelectableDates r5, java.util.Locale r6) {
            r2 = this;
            r2.<init>()
            r2.yearRange = r4
            r2.selectableDates = r5
            androidx.compose.material3.internal.CalendarModel r5 = androidx.compose.material3.internal.CalendarModel_androidKt.createCalendarModel(r6)
            r2.calendarModel = r5
            if (r3 == 0) goto L4f
            long r0 = r3.longValue()
            androidx.compose.material3.internal.CalendarMonth r3 = r5.getMonth(r0)
            int r5 = r3.getYear()
            boolean r5 = r4.contains(r5)
            if (r5 == 0) goto L22
            goto L57
        L22:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "The initial display month's year ("
            r5.<init>(r6)
            int r3 = r3.getYear()
            java.lang.StringBuilder r3 = r5.append(r3)
            java.lang.String r5 = ") is out of the years range of "
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.StringBuilder r3 = r3.append(r4)
            r4 = 46
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L4f:
            androidx.compose.material3.internal.CalendarDate r3 = r5.getToday()
            androidx.compose.material3.internal.CalendarMonth r3 = r5.getMonth(r3)
        L57:
            r4 = 2
            r5 = 0
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r5, r4, r5)
            r2._displayedMonth = r3
            return
    }

    public final androidx.compose.material3.internal.CalendarModel getCalendarModel() {
            r1 = this;
            androidx.compose.material3.internal.CalendarModel r0 = r1.calendarModel
            return r0
    }

    public final long getDisplayedMonthMillis() {
            r2 = this;
            androidx.compose.runtime.MutableState<androidx.compose.material3.internal.CalendarMonth> r0 = r2._displayedMonth
            java.lang.Object r0 = r0.getValue()
            androidx.compose.material3.internal.CalendarMonth r0 = (androidx.compose.material3.internal.CalendarMonth) r0
            long r0 = r0.getStartUtcTimeMillis()
            return r0
    }

    public final androidx.compose.material3.SelectableDates getSelectableDates() {
            r1 = this;
            androidx.compose.material3.SelectableDates r0 = r1.selectableDates
            return r0
    }

    public final kotlin.ranges.IntRange getYearRange() {
            r1 = this;
            kotlin.ranges.IntRange r0 = r1.yearRange
            return r0
    }

    public final void setDisplayedMonthMillis(long r2) {
            r1 = this;
            androidx.compose.material3.internal.CalendarModel r0 = r1.calendarModel
            androidx.compose.material3.internal.CalendarMonth r2 = r0.getMonth(r2)
            kotlin.ranges.IntRange r3 = r1.yearRange
            int r0 = r2.getYear()
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L18
            androidx.compose.runtime.MutableState<androidx.compose.material3.internal.CalendarMonth> r3 = r1._displayedMonth
            r3.setValue(r2)
            return
        L18:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "The display month's year ("
            r3.<init>(r0)
            int r2 = r2.getYear()
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r3 = ") is out of the years range of "
            java.lang.StringBuilder r2 = r2.append(r3)
            kotlin.ranges.IntRange r3 = r1.yearRange
            java.lang.StringBuilder r2 = r2.append(r3)
            r3 = 46
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }
}
