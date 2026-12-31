package androidx.compose.material3;
/* compiled from: DatePicker.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0096\u0002J-\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\u0010\u0014\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0002\u0010\u0018J%\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u00132\n\u0010\u0014\u001a\u00060\u0015j\u0002`\u0016H\u0016¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u001e"}, d2 = {"Landroidx/compose/material3/DatePickerFormatterImpl;", "Landroidx/compose/material3/DatePickerFormatter;", "yearSelectionSkeleton", "", "selectedDateSkeleton", "selectedDateDescriptionSkeleton", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "formatterCache", "", "", "getSelectedDateDescriptionSkeleton", "()Ljava/lang/String;", "getSelectedDateSkeleton", "getYearSelectionSkeleton", "equals", "", "other", "formatDate", "dateMillis", "", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "forContentDescription", "(Ljava/lang/Long;Ljava/util/Locale;Z)Ljava/lang/String;", "formatMonthYear", "monthMillis", "(Ljava/lang/Long;Ljava/util/Locale;)Ljava/lang/String;", "hashCode", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DatePickerFormatterImpl implements androidx.compose.material3.DatePickerFormatter {
    private final java.util.Map<java.lang.String, java.lang.Object> formatterCache;
    private final java.lang.String selectedDateDescriptionSkeleton;
    private final java.lang.String selectedDateSkeleton;
    private final java.lang.String yearSelectionSkeleton;

    public DatePickerFormatterImpl(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.yearSelectionSkeleton = r1
            r0.selectedDateSkeleton = r2
            r0.selectedDateDescriptionSkeleton = r3
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Map r1 = (java.util.Map) r1
            r0.formatterCache = r1
            return
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.compose.material3.DatePickerFormatterImpl
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            java.lang.String r0 = r3.yearSelectionSkeleton
            androidx.compose.material3.DatePickerFormatterImpl r4 = (androidx.compose.material3.DatePickerFormatterImpl) r4
            java.lang.String r2 = r4.yearSelectionSkeleton
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L13
            return r1
        L13:
            java.lang.String r0 = r3.selectedDateSkeleton
            java.lang.String r2 = r4.selectedDateSkeleton
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L1e
            return r1
        L1e:
            java.lang.String r0 = r3.selectedDateDescriptionSkeleton
            java.lang.String r4 = r4.selectedDateDescriptionSkeleton
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r4 != 0) goto L29
            return r1
        L29:
            r4 = 1
            return r4
    }

    @Override // androidx.compose.material3.DatePickerFormatter
    public java.lang.String formatDate(java.lang.Long r3, java.util.Locale r4, boolean r5) {
            r2 = this;
            if (r3 != 0) goto L4
            r3 = 0
            return r3
        L4:
            long r0 = r3.longValue()
            if (r5 == 0) goto Ld
            java.lang.String r3 = r2.selectedDateDescriptionSkeleton
            goto Lf
        Ld:
            java.lang.String r3 = r2.selectedDateSkeleton
        Lf:
            java.util.Map<java.lang.String, java.lang.Object> r5 = r2.formatterCache
            java.lang.String r3 = androidx.compose.material3.internal.CalendarModel_androidKt.formatWithSkeleton(r0, r3, r4, r5)
            return r3
    }

    @Override // androidx.compose.material3.DatePickerFormatter
    public java.lang.String formatMonthYear(java.lang.Long r4, java.util.Locale r5) {
            r3 = this;
            if (r4 != 0) goto L4
            r4 = 0
            return r4
        L4:
            long r0 = r4.longValue()
            java.lang.String r4 = r3.yearSelectionSkeleton
            java.util.Map<java.lang.String, java.lang.Object> r2 = r3.formatterCache
            java.lang.String r4 = androidx.compose.material3.internal.CalendarModel_androidKt.formatWithSkeleton(r0, r4, r5, r2)
            return r4
    }

    public final java.lang.String getSelectedDateDescriptionSkeleton() {
            r1 = this;
            java.lang.String r0 = r1.selectedDateDescriptionSkeleton
            return r0
    }

    public final java.lang.String getSelectedDateSkeleton() {
            r1 = this;
            java.lang.String r0 = r1.selectedDateSkeleton
            return r0
    }

    public final java.lang.String getYearSelectionSkeleton() {
            r1 = this;
            java.lang.String r0 = r1.yearSelectionSkeleton
            return r0
    }

    public int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.yearSelectionSkeleton
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r2.selectedDateSkeleton
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r2.selectedDateDescriptionSkeleton
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }
}
