package androidx.compose.material3;
/* compiled from: DateRangePicker.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0003\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0001%BG\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\u0010\r\u001a\u00060\u000ej\u0002`\u000f¢\u0006\u0002\u0010\u0010J!\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u00042\b\u0010#\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0002\u0010$R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001d\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006&"}, d2 = {"Landroidx/compose/material3/DateRangePickerStateImpl;", "Landroidx/compose/material3/BaseDatePickerStateImpl;", "Landroidx/compose/material3/DateRangePickerState;", "initialSelectedStartDateMillis", "", "initialSelectedEndDateMillis", "initialDisplayedMonthMillis", "yearRange", "Lkotlin/ranges/IntRange;", "initialDisplayMode", "Landroidx/compose/material3/DisplayMode;", "selectableDates", "Landroidx/compose/material3/SelectableDates;", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/SelectableDates;Ljava/util/Locale;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "_displayMode", "Landroidx/compose/runtime/MutableState;", "_selectedEndDate", "Landroidx/compose/material3/internal/CalendarDate;", "_selectedStartDate", "displayMode", "getDisplayMode-jFl-4v0", "()I", "setDisplayMode-vCnGnXg", "(I)V", "selectedEndDateMillis", "getSelectedEndDateMillis", "()Ljava/lang/Long;", "selectedStartDateMillis", "getSelectedStartDateMillis", "setSelection", "", "startDateMillis", "endDateMillis", "(Ljava/lang/Long;Ljava/lang/Long;)V", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DateRangePickerStateImpl extends androidx.compose.material3.BaseDatePickerStateImpl implements androidx.compose.material3.DateRangePickerState {
    public static final androidx.compose.material3.DateRangePickerStateImpl.Companion Companion = null;
    private androidx.compose.runtime.MutableState<androidx.compose.material3.DisplayMode> _displayMode;
    private androidx.compose.runtime.MutableState<androidx.compose.material3.internal.CalendarDate> _selectedEndDate;
    private androidx.compose.runtime.MutableState<androidx.compose.material3.internal.CalendarDate> _selectedStartDate;

    /* compiled from: DateRangePicker.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tj\u0002`\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/material3/DateRangePickerStateImpl$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material3/DateRangePickerStateImpl;", "selectableDates", "Landroidx/compose/material3/SelectableDates;", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.material3.DateRangePickerStateImpl, java.lang.Object> Saver(androidx.compose.material3.SelectableDates r3, java.util.Locale r4) {
                r2 = this;
                androidx.compose.material3.DateRangePickerStateImpl$Companion$Saver$1 r0 = androidx.compose.material3.DateRangePickerStateImpl$Companion$Saver$1.INSTANCE
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                androidx.compose.material3.DateRangePickerStateImpl$Companion$Saver$2 r1 = new androidx.compose.material3.DateRangePickerStateImpl$Companion$Saver$2
                r1.<init>(r3, r4)
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                androidx.compose.runtime.saveable.Saver r3 = androidx.compose.runtime.saveable.ListSaverKt.listSaver(r0, r1)
                return r3
        }
    }

    static {
            androidx.compose.material3.DateRangePickerStateImpl$Companion r0 = new androidx.compose.material3.DateRangePickerStateImpl$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.DateRangePickerStateImpl.Companion = r0
            return
    }

    private DateRangePickerStateImpl(java.lang.Long r1, java.lang.Long r2, java.lang.Long r3, kotlin.ranges.IntRange r4, int r5, androidx.compose.material3.SelectableDates r6, java.util.Locale r7) {
            r0 = this;
            r0.<init>(r3, r4, r6, r7)
            r3 = 0
            r4 = 2
            androidx.compose.runtime.MutableState r6 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r3, r4, r3)
            r0._selectedStartDate = r6
            androidx.compose.runtime.MutableState r6 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r3, r4, r3)
            r0._selectedEndDate = r6
            r0.setSelection(r1, r2)
            androidx.compose.material3.DisplayMode r1 = androidx.compose.material3.DisplayMode.m1741boximpl(r5)
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r3, r4, r3)
            r0._displayMode = r1
            return
    }

    public /* synthetic */ DateRangePickerStateImpl(java.lang.Long r1, java.lang.Long r2, java.lang.Long r3, kotlin.ranges.IntRange r4, int r5, androidx.compose.material3.SelectableDates r6, java.util.Locale r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    @Override // androidx.compose.material3.DateRangePickerState
    /* renamed from: getDisplayMode-jFl-4v0 */
    public int mo1730getDisplayModejFl4v0() {
            r1 = this;
            androidx.compose.runtime.MutableState<androidx.compose.material3.DisplayMode> r0 = r1._displayMode
            java.lang.Object r0 = r0.getValue()
            androidx.compose.material3.DisplayMode r0 = (androidx.compose.material3.DisplayMode) r0
            int r0 = r0.m1747unboximpl()
            return r0
    }

    @Override // androidx.compose.material3.DateRangePickerState
    public java.lang.Long getSelectedEndDateMillis() {
            r2 = this;
            androidx.compose.runtime.MutableState<androidx.compose.material3.internal.CalendarDate> r0 = r2._selectedEndDate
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

    @Override // androidx.compose.material3.DateRangePickerState
    public java.lang.Long getSelectedStartDateMillis() {
            r2 = this;
            androidx.compose.runtime.MutableState<androidx.compose.material3.internal.CalendarDate> r0 = r2._selectedStartDate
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

    @Override // androidx.compose.material3.DateRangePickerState
    /* renamed from: setDisplayMode-vCnGnXg */
    public void mo1731setDisplayModevCnGnXg(int r4) {
            r3 = this;
            java.lang.Long r0 = r3.getSelectedStartDateMillis()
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

    @Override // androidx.compose.material3.DateRangePickerState
    public void setSelection(java.lang.Long r6, java.lang.Long r7) {
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L10
            androidx.compose.material3.internal.CalendarModel r1 = r5.getCalendarModel()
            long r2 = r6.longValue()
            androidx.compose.material3.internal.CalendarDate r6 = r1.getCanonicalDate(r2)
            goto L11
        L10:
            r6 = r0
        L11:
            if (r7 == 0) goto L1f
            androidx.compose.material3.internal.CalendarModel r0 = r5.getCalendarModel()
            long r1 = r7.longValue()
            androidx.compose.material3.internal.CalendarDate r0 = r0.getCanonicalDate(r1)
        L1f:
            r7 = 46
            java.lang.String r1 = ") is out of the years range of "
            if (r6 == 0) goto L61
            kotlin.ranges.IntRange r2 = r5.getYearRange()
            int r3 = r6.getYear()
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L34
            goto L61
        L34:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "The provided start date year ("
            r0.<init>(r2)
            int r6 = r6.getYear()
            java.lang.StringBuilder r6 = r0.append(r6)
            java.lang.StringBuilder r6 = r6.append(r1)
            kotlin.ranges.IntRange r0 = r5.getYearRange()
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        L61:
            if (r0 == 0) goto L9f
            kotlin.ranges.IntRange r2 = r5.getYearRange()
            int r3 = r0.getYear()
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L72
            goto L9f
        L72:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r2 = "The provided end date year ("
            r6.<init>(r2)
            int r0 = r0.getYear()
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.StringBuilder r6 = r6.append(r1)
            kotlin.ranges.IntRange r0 = r5.getYearRange()
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        L9f:
            if (r0 == 0) goto Lc8
            if (r6 == 0) goto Lbc
            long r1 = r6.getUtcTimeMillis()
            long r3 = r0.getUtcTimeMillis()
            int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r7 > 0) goto Lb0
            goto Lc8
        Lb0:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "The provided end date appears before the start date."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        Lbc:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "An end date was provided without a start date."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        Lc8:
            androidx.compose.runtime.MutableState<androidx.compose.material3.internal.CalendarDate> r7 = r5._selectedStartDate
            r7.setValue(r6)
            androidx.compose.runtime.MutableState<androidx.compose.material3.internal.CalendarDate> r6 = r5._selectedEndDate
            r6.setValue(r0)
            return
    }
}
