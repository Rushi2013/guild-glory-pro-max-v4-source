package androidx.compose.material3;
/* compiled from: DateInput.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0012J.\u0010\u001a\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\n\u0010\u001f\u001a\u00060 j\u0002`!ø\u0001\u0000¢\u0006\u0004\b\"\u0010#R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006$"}, d2 = {"Landroidx/compose/material3/DateInputValidator;", "", "yearRange", "Lkotlin/ranges/IntRange;", "selectableDates", "Landroidx/compose/material3/SelectableDates;", "dateInputFormat", "Landroidx/compose/material3/internal/DateInputFormat;", "dateFormatter", "Landroidx/compose/material3/DatePickerFormatter;", "errorDatePattern", "", "errorDateOutOfYearRange", "errorInvalidNotAllowed", "errorInvalidRangeInput", "currentStartDateMillis", "", "currentEndDateMillis", "(Lkotlin/ranges/IntRange;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/internal/DateInputFormat;Landroidx/compose/material3/DatePickerFormatter;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "getCurrentEndDateMillis$material3_release", "()Ljava/lang/Long;", "setCurrentEndDateMillis$material3_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getCurrentStartDateMillis$material3_release", "setCurrentStartDateMillis$material3_release", "validate", "dateToValidate", "Landroidx/compose/material3/internal/CalendarDate;", "inputIdentifier", "Landroidx/compose/material3/InputIdentifier;", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "validate-XivgLIo", "(Landroidx/compose/material3/internal/CalendarDate;ILjava/util/Locale;)Ljava/lang/String;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DateInputValidator {
    public static final int $stable = 0;
    private java.lang.Long currentEndDateMillis;
    private java.lang.Long currentStartDateMillis;
    private final androidx.compose.material3.DatePickerFormatter dateFormatter;
    private final androidx.compose.material3.internal.DateInputFormat dateInputFormat;
    private final java.lang.String errorDateOutOfYearRange;
    private final java.lang.String errorDatePattern;
    private final java.lang.String errorInvalidNotAllowed;
    private final java.lang.String errorInvalidRangeInput;
    private final androidx.compose.material3.SelectableDates selectableDates;
    private final kotlin.ranges.IntRange yearRange;

    static {
            return
    }

    public DateInputValidator(kotlin.ranges.IntRange r1, androidx.compose.material3.SelectableDates r2, androidx.compose.material3.internal.DateInputFormat r3, androidx.compose.material3.DatePickerFormatter r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.Long r9, java.lang.Long r10) {
            r0 = this;
            r0.<init>()
            r0.yearRange = r1
            r0.selectableDates = r2
            r0.dateInputFormat = r3
            r0.dateFormatter = r4
            r0.errorDatePattern = r5
            r0.errorDateOutOfYearRange = r6
            r0.errorInvalidNotAllowed = r7
            r0.errorInvalidRangeInput = r8
            r0.currentStartDateMillis = r9
            r0.currentEndDateMillis = r10
            return
    }

    public /* synthetic */ DateInputValidator(kotlin.ranges.IntRange r15, androidx.compose.material3.SelectableDates r16, androidx.compose.material3.internal.DateInputFormat r17, androidx.compose.material3.DatePickerFormatter r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.Long r23, java.lang.Long r24, int r25, kotlin.jvm.internal.DefaultConstructorMarker r26) {
            r14 = this;
            r0 = r25
            r1 = r0 & 256(0x100, float:3.59E-43)
            r2 = 0
            if (r1 == 0) goto L9
            r12 = r2
            goto Lb
        L9:
            r12 = r23
        Lb:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L11
            r13 = r2
            goto L13
        L11:
            r13 = r24
        L13:
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            r11 = r22
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }

    public final java.lang.Long getCurrentEndDateMillis$material3_release() {
            r1 = this;
            java.lang.Long r0 = r1.currentEndDateMillis
            return r0
    }

    public final java.lang.Long getCurrentStartDateMillis$material3_release() {
            r1 = this;
            java.lang.Long r0 = r1.currentStartDateMillis
            return r0
    }

    public final void setCurrentEndDateMillis$material3_release(java.lang.Long r1) {
            r0 = this;
            r0.currentEndDateMillis = r1
            return
    }

    public final void setCurrentStartDateMillis$material3_release(java.lang.Long r1) {
            r0 = this;
            r0.currentStartDateMillis = r1
            return
    }

    /* renamed from: validate-XivgLIo  reason: not valid java name */
    public final java.lang.String m1673validateXivgLIo(androidx.compose.material3.internal.CalendarDate r9, int r10, java.util.Locale r11) {
            r8 = this;
            r0 = 1
            java.lang.String r1 = "format(this, *args)"
            if (r9 != 0) goto L29
            java.lang.String r9 = r8.errorDatePattern
            androidx.compose.material3.internal.DateInputFormat r10 = r8.dateInputFormat
            java.lang.String r10 = r10.getPatternWithDelimiters()
            java.util.Locale r11 = java.util.Locale.ROOT
            java.lang.String r10 = r10.toUpperCase(r11)
            java.lang.String r11 = "this as java.lang.String).toUpperCase(Locale.ROOT)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r11)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.Object[] r10 = java.util.Arrays.copyOf(r10, r0)
            java.lang.String r9 = java.lang.String.format(r9, r10)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r1)
            return r9
        L29:
            kotlin.ranges.IntRange r2 = r8.yearRange
            int r3 = r9.getYear()
            boolean r2 = r2.contains(r3)
            if (r2 != 0) goto L61
            java.lang.String r9 = r8.errorDateOutOfYearRange
            kotlin.ranges.IntRange r10 = r8.yearRange
            int r2 = r10.getFirst()
            r6 = 7
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            java.lang.String r10 = androidx.compose.material3.CalendarLocale_jvmKt.toLocalString$default(r2, r3, r4, r5, r6, r7)
            kotlin.ranges.IntRange r11 = r8.yearRange
            int r2 = r11.getLast()
            java.lang.String r11 = androidx.compose.material3.CalendarLocale_jvmKt.toLocalString$default(r2, r3, r4, r5, r6, r7)
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r11}
            r11 = 2
            java.lang.Object[] r10 = java.util.Arrays.copyOf(r10, r11)
            java.lang.String r9 = java.lang.String.format(r9, r10)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r1)
            return r9
        L61:
            androidx.compose.material3.SelectableDates r2 = r8.selectableDates
            int r3 = r9.getYear()
            boolean r3 = r2.isSelectableYear(r3)
            if (r3 == 0) goto Lbf
            long r3 = r9.getUtcTimeMillis()
            boolean r2 = r2.isSelectableDate(r3)
            if (r2 != 0) goto L78
            goto Lbf
        L78:
            androidx.compose.material3.InputIdentifier$Companion r11 = androidx.compose.material3.InputIdentifier.Companion
            int r11 = r11.m1856getStartDateInputJ2x2o4M()
            boolean r11 = androidx.compose.material3.InputIdentifier.m1850equalsimpl0(r10, r11)
            if (r11 == 0) goto L9a
            long r0 = r9.getUtcTimeMillis()
            java.lang.Long r11 = r8.currentEndDateMillis
            if (r11 == 0) goto L91
            long r2 = r11.longValue()
            goto L96
        L91:
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L96:
            int r11 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r11 >= 0) goto Lb9
        L9a:
            androidx.compose.material3.InputIdentifier$Companion r11 = androidx.compose.material3.InputIdentifier.Companion
            int r11 = r11.m1854getEndDateInputJ2x2o4M()
            boolean r10 = androidx.compose.material3.InputIdentifier.m1850equalsimpl0(r10, r11)
            if (r10 == 0) goto Lbc
            long r9 = r9.getUtcTimeMillis()
            java.lang.Long r11 = r8.currentStartDateMillis
            if (r11 == 0) goto Lb3
            long r0 = r11.longValue()
            goto Lb5
        Lb3:
            r0 = -9223372036854775808
        Lb5:
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 >= 0) goto Lbc
        Lb9:
            java.lang.String r9 = r8.errorInvalidRangeInput
            return r9
        Lbc:
            java.lang.String r9 = ""
            return r9
        Lbf:
            java.lang.String r10 = r8.errorInvalidNotAllowed
            androidx.compose.material3.DatePickerFormatter r2 = r8.dateFormatter
            long r3 = r9.getUtcTimeMillis()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r6 = 4
            r7 = 0
            r5 = 0
            r4 = r11
            java.lang.String r9 = androidx.compose.material3.DatePickerFormatter.formatDate$default(r2, r3, r4, r5, r6, r7)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r9, r0)
            java.lang.String r9 = java.lang.String.format(r10, r9)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r1)
            return r9
    }
}
