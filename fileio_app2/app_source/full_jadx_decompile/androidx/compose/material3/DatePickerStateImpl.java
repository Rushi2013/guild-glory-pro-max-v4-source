package androidx.compose.material3;
/* compiled from: DatePicker.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0003\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0001\u001fB=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\u0010\f\u001a\u00060\rj\u0002`\u000e¢\u0006\u0002\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, d2 = {"Landroidx/compose/material3/DatePickerStateImpl;", "Landroidx/compose/material3/BaseDatePickerStateImpl;", "Landroidx/compose/material3/DatePickerState;", "initialSelectedDateMillis", "", "initialDisplayedMonthMillis", "yearRange", "Lkotlin/ranges/IntRange;", "initialDisplayMode", "Landroidx/compose/material3/DisplayMode;", "selectableDates", "Landroidx/compose/material3/SelectableDates;", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/SelectableDates;Ljava/util/Locale;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "_displayMode", "Landroidx/compose/runtime/MutableState;", "_selectedDate", "Landroidx/compose/material3/internal/CalendarDate;", "displayMode", "getDisplayMode-jFl-4v0", "()I", "setDisplayMode-vCnGnXg", "(I)V", "dateMillis", "selectedDateMillis", "getSelectedDateMillis", "()Ljava/lang/Long;", "setSelectedDateMillis", "(Ljava/lang/Long;)V", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DatePickerStateImpl extends androidx.compose.material3.BaseDatePickerStateImpl implements androidx.compose.material3.DatePickerState {
    public static final androidx.compose.material3.DatePickerStateImpl.Companion Companion = null;
    private androidx.compose.runtime.MutableState<androidx.compose.material3.DisplayMode> _displayMode;
    private androidx.compose.runtime.MutableState<androidx.compose.material3.internal.CalendarDate> _selectedDate;

    /* compiled from: DatePicker.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tj\u0002`\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/material3/DatePickerStateImpl$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material3/DatePickerStateImpl;", "selectableDates", "Landroidx/compose/material3/SelectableDates;", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.material3.DatePickerStateImpl, java.lang.Object> Saver(androidx.compose.material3.SelectableDates r3, java.util.Locale r4) {
                r2 = this;
                androidx.compose.material3.DatePickerStateImpl$Companion$Saver$1 r0 = androidx.compose.material3.DatePickerStateImpl$Companion$Saver$1.INSTANCE
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                androidx.compose.material3.DatePickerStateImpl$Companion$Saver$2 r1 = new androidx.compose.material3.DatePickerStateImpl$Companion$Saver$2
                r1.<init>(r3, r4)
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                androidx.compose.runtime.saveable.Saver r3 = androidx.compose.runtime.saveable.ListSaverKt.listSaver(r0, r1)
                return r3
        }
    }

    static {
            androidx.compose.material3.DatePickerStateImpl$Companion r0 = new androidx.compose.material3.DatePickerStateImpl$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.DatePickerStateImpl.Companion = r0
            return
    }

    private DatePickerStateImpl(java.lang.Long r3, java.lang.Long r4, kotlin.ranges.IntRange r5, int r6, androidx.compose.material3.SelectableDates r7, java.util.Locale r8) {
            r2 = this;
            r2.<init>(r4, r5, r7, r8)
            r4 = 0
            if (r3 == 0) goto L4a
            androidx.compose.material3.internal.CalendarModel r7 = r2.getCalendarModel()
            long r0 = r3.longValue()
            androidx.compose.material3.internal.CalendarDate r3 = r7.getCanonicalDate(r0)
            int r7 = r3.getYear()
            boolean r7 = r5.contains(r7)
            if (r7 == 0) goto L1d
            goto L4b
        L1d:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "The provided initial date's year ("
            r4.<init>(r6)
            int r3 = r3.getYear()
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r4 = ") is out of the years range of "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r5)
            r4 = 46
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L4a:
            r3 = r4
        L4b:
            r5 = 2
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r4, r5, r4)
            r2._selectedDate = r3
            androidx.compose.material3.DisplayMode r3 = androidx.compose.material3.DisplayMode.m1741boximpl(r6)
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r4, r5, r4)
            r2._displayMode = r3
            return
    }

    public /* synthetic */ DatePickerStateImpl(java.lang.Long r1, java.lang.Long r2, kotlin.ranges.IntRange r3, int r4, androidx.compose.material3.SelectableDates r5, java.util.Locale r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // androidx.compose.material3.DatePickerState
    /* renamed from: getDisplayMode-jFl-4v0 */
    public int mo1716getDisplayModejFl4v0() {
            r1 = this;
            androidx.compose.runtime.MutableState<androidx.compose.material3.DisplayMode> r0 = r1._displayMode
            java.lang.Object r0 = r0.getValue()
            androidx.compose.material3.DisplayMode r0 = (androidx.compose.material3.DisplayMode) r0
            int r0 = r0.m1747unboximpl()
            return r0
    }

    @Override // androidx.compose.material3.DatePickerState
    public java.lang.Long getSelectedDateMillis() {
            r2 = this;
            androidx.compose.runtime.MutableState<androidx.compose.material3.internal.CalendarDate> r0 = r2._selectedDate
            java.lang.Object r0 = r0.getValue()
            androidx.compose.material3.internal.CalendarDate r0 = (androidx.compose.material3.internal.CalendarDate) r0
            if (r0 == 0) goto L13
            long r0 = r0.getUtcTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            goto L14
        L13:
            r0 = 0
        L14:
            return r0
    }

    @Override // androidx.compose.material3.DatePickerState
    /* renamed from: setDisplayMode-vCnGnXg */
    public void mo1717setDisplayModevCnGnXg(int r4) {
            r3 = this;
            java.lang.Long r0 = r3.getSelectedDateMillis()
            if (r0 == 0) goto L1b
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            androidx.compose.material3.internal.CalendarModel r2 = r3.getCalendarModel()
            androidx.compose.material3.internal.CalendarMonth r0 = r2.getMonth(r0)
            long r0 = r0.getStartUtcTimeMillis()
            r3.setDisplayedMonthMillis(r0)
        L1b:
            androidx.compose.runtime.MutableState<androidx.compose.material3.DisplayMode> r0 = r3._displayMode
            androidx.compose.material3.DisplayMode r4 = androidx.compose.material3.DisplayMode.m1741boximpl(r4)
            r0.setValue(r4)
            return
    }

    @Override // androidx.compose.material3.DatePickerState
    public void setSelectedDateMillis(java.lang.Long r4) {
            r3 = this;
            if (r4 == 0) goto L53
            androidx.compose.material3.internal.CalendarModel r0 = r3.getCalendarModel()
            long r1 = r4.longValue()
            androidx.compose.material3.internal.CalendarDate r4 = r0.getCanonicalDate(r1)
            kotlin.ranges.IntRange r0 = r3.getYearRange()
            int r1 = r4.getYear()
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L22
            androidx.compose.runtime.MutableState<androidx.compose.material3.internal.CalendarDate> r0 = r3._selectedDate
            r0.setValue(r4)
            goto L59
        L22:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "The provided date's year ("
            r0.<init>(r1)
            int r4 = r4.getYear()
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r0 = ") is out of the years range of "
            java.lang.StringBuilder r4 = r4.append(r0)
            kotlin.ranges.IntRange r0 = r3.getYearRange()
            java.lang.StringBuilder r4 = r4.append(r0)
            r0 = 46
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L53:
            androidx.compose.runtime.MutableState<androidx.compose.material3.internal.CalendarDate> r4 = r3._selectedDate
            r0 = 0
            r4.setValue(r0)
        L59:
            return
    }
}
