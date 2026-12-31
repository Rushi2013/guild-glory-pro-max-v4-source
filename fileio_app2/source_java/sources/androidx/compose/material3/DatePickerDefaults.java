package androidx.compose.material3;
/* compiled from: DatePicker.kt */
@kotlin.Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&H\u0007ø\u0001\u0000¢\u0006\u0004\b'\u0010(J$\u0010)\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020&H\u0007ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0019H\u0007¢\u0006\u0002\u0010-J\u008e\u0002\u0010,\u001a\u00020\u00192\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020/2\b\b\u0002\u00102\u001a\u00020/2\b\b\u0002\u00103\u001a\u00020/2\b\b\u0002\u00104\u001a\u00020/2\b\b\u0002\u00105\u001a\u00020/2\b\b\u0002\u00106\u001a\u00020/2\b\b\u0002\u00107\u001a\u00020/2\b\b\u0002\u00108\u001a\u00020/2\b\b\u0002\u00109\u001a\u00020/2\b\b\u0002\u0010:\u001a\u00020/2\b\b\u0002\u0010;\u001a\u00020/2\b\b\u0002\u0010<\u001a\u00020/2\b\b\u0002\u0010=\u001a\u00020/2\b\b\u0002\u0010>\u001a\u00020/2\b\b\u0002\u0010?\u001a\u00020/2\b\b\u0002\u0010@\u001a\u00020/2\b\b\u0002\u0010A\u001a\u00020/2\b\b\u0002\u0010B\u001a\u00020/2\b\b\u0002\u0010C\u001a\u00020/2\b\b\u0002\u0010D\u001a\u00020/2\b\b\u0002\u0010E\u001a\u00020/2\b\b\u0002\u0010F\u001a\u00020/2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010HH\u0007ø\u0001\u0000¢\u0006\u0004\bI\u0010JJ$\u0010#\u001a\u00020$2\b\b\u0002\u0010K\u001a\u00020\r2\b\b\u0002\u0010L\u001a\u00020\r2\b\b\u0002\u0010M\u001a\u00020\rJ'\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020Q2\u000e\b\u0002\u0010R\u001a\b\u0012\u0004\u0012\u00020T0SH\u0001¢\u0006\u0004\bU\u0010VR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00158G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\u00020\u0019*\u00020\u001a8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006W"}, d2 = {"Landroidx/compose/material3/DatePickerDefaults;", "", "()V", "AllDates", "Landroidx/compose/material3/SelectableDates;", "getAllDates", "()Landroidx/compose/material3/SelectableDates;", "TonalElevation", "Landroidx/compose/ui/unit/Dp;", "getTonalElevation-D9Ej5fM", "()F", "F", "YearAbbrMonthDaySkeleton", "", "YearMonthSkeleton", "YearMonthWeekdayDaySkeleton", "YearRange", "Lkotlin/ranges/IntRange;", "getYearRange", "()Lkotlin/ranges/IntRange;", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "defaultDatePickerColors", "Landroidx/compose/material3/DatePickerColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultDatePickerColors", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/DatePickerColors;", "DatePickerHeadline", "", "selectedDateMillis", "", "displayMode", "Landroidx/compose/material3/DisplayMode;", "dateFormatter", "Landroidx/compose/material3/DatePickerFormatter;", "modifier", "Landroidx/compose/ui/Modifier;", "DatePickerHeadline-3kbWawI", "(Ljava/lang/Long;ILandroidx/compose/material3/DatePickerFormatter;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "DatePickerTitle", "DatePickerTitle-hOD91z4", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "colors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/DatePickerColors;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "titleContentColor", "headlineContentColor", "weekdayContentColor", "subheadContentColor", "navigationContentColor", "yearContentColor", "disabledYearContentColor", "currentYearContentColor", "selectedYearContentColor", "disabledSelectedYearContentColor", "selectedYearContainerColor", "disabledSelectedYearContainerColor", "dayContentColor", "disabledDayContentColor", "selectedDayContentColor", "disabledSelectedDayContentColor", "selectedDayContainerColor", "disabledSelectedDayContainerColor", "todayContentColor", "todayDateBorderColor", "dayInSelectionRangeContentColor", "dayInSelectionRangeContainerColor", "dividerColor", "dateTextFieldColors", "Landroidx/compose/material3/TextFieldColors;", "colors-bSRYm20", "(JJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)Landroidx/compose/material3/DatePickerColors;", "yearSelectionSkeleton", "selectedDateSkeleton", "selectedDateDescriptionSkeleton", "rememberSnapFlingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "lazyListState", "Landroidx/compose/foundation/lazy/LazyListState;", "decayAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "", "rememberSnapFlingBehavior$material3_release", "(Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/gestures/FlingBehavior;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DatePickerDefaults {
    public static final int $stable = 0;
    private static final androidx.compose.material3.SelectableDates AllDates = null;
    public static final androidx.compose.material3.DatePickerDefaults INSTANCE = null;
    private static final float TonalElevation = 0.0f;
    public static final java.lang.String YearAbbrMonthDaySkeleton = "yMMMd";
    public static final java.lang.String YearMonthSkeleton = "yMMMM";
    public static final java.lang.String YearMonthWeekdayDaySkeleton = "yMMMMEEEEd";
    private static final kotlin.ranges.IntRange YearRange = null;

    static {
            androidx.compose.material3.DatePickerDefaults r0 = new androidx.compose.material3.DatePickerDefaults
            r0.<init>()
            androidx.compose.material3.DatePickerDefaults.INSTANCE = r0
            kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
            r1 = 1900(0x76c, float:2.662E-42)
            r2 = 2100(0x834, float:2.943E-42)
            r0.<init>(r1, r2)
            androidx.compose.material3.DatePickerDefaults.YearRange = r0
            androidx.compose.material3.tokens.ElevationTokens r0 = androidx.compose.material3.tokens.ElevationTokens.INSTANCE
            float r0 = r0.m2853getLevel0D9Ej5fM()
            androidx.compose.material3.DatePickerDefaults.TonalElevation = r0
            androidx.compose.material3.DatePickerDefaults$AllDates$1 r0 = new androidx.compose.material3.DatePickerDefaults$AllDates$1
            r0.<init>()
            androidx.compose.material3.SelectableDates r0 = (androidx.compose.material3.SelectableDates) r0
            androidx.compose.material3.DatePickerDefaults.AllDates = r0
            return
    }

    private DatePickerDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ androidx.compose.material3.DatePickerFormatter dateFormatter$default(androidx.compose.material3.DatePickerDefaults r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L7
            java.lang.String r1 = "yMMMM"
        L7:
            r5 = r4 & 2
            if (r5 == 0) goto Le
            java.lang.String r2 = "yMMMd"
        Le:
            r4 = r4 & 4
            if (r4 == 0) goto L15
            java.lang.String r3 = "yMMMMEEEEd"
        L15:
            androidx.compose.material3.DatePickerFormatter r0 = r0.dateFormatter(r1, r2, r3)
            return r0
    }

    /* renamed from: DatePickerHeadline-3kbWawI  reason: not valid java name */
    public final void m1700DatePickerHeadline3kbWawI(java.lang.Long r36, int r37, androidx.compose.material3.DatePickerFormatter r38, androidx.compose.ui.Modifier r39, androidx.compose.runtime.Composer r40, int r41, int r42) {
            r35 = this;
            r6 = r36
            r7 = r37
            r8 = r38
            r9 = r41
            r0 = 1502835813(0x59937465, float:5.1881E15)
            r1 = r40
            androidx.compose.runtime.Composer r10 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(DatePickerHeadline)P(3,1:c#material3.DisplayMode)651@31604L15,684@32955L135,681@32858L268:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r42 & 1
            if (r1 == 0) goto L1d
            r1 = r9 | 6
            goto L2d
        L1d:
            r1 = r9 & 6
            if (r1 != 0) goto L2c
            boolean r1 = r10.changed(r6)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r9
            goto L2d
        L2c:
            r1 = r9
        L2d:
            r2 = r42 & 2
            if (r2 == 0) goto L34
            r1 = r1 | 48
            goto L44
        L34:
            r2 = r9 & 48
            if (r2 != 0) goto L44
            boolean r2 = r10.changed(r7)
            if (r2 == 0) goto L41
            r2 = 32
            goto L43
        L41:
            r2 = 16
        L43:
            r1 = r1 | r2
        L44:
            r2 = r42 & 4
            if (r2 == 0) goto L4b
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L64
        L4b:
            r2 = r9 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L64
            r2 = r9 & 512(0x200, float:7.17E-43)
            if (r2 != 0) goto L58
            boolean r2 = r10.changed(r8)
            goto L5c
        L58:
            boolean r2 = r10.changedInstance(r8)
        L5c:
            if (r2 == 0) goto L61
            r2 = 256(0x100, float:3.59E-43)
            goto L63
        L61:
            r2 = 128(0x80, float:1.8E-43)
        L63:
            r1 = r1 | r2
        L64:
            r2 = r42 & 8
            if (r2 == 0) goto L6b
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r3 = r9 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L7e
            r3 = r39
            boolean r4 = r10.changed(r3)
            if (r4 == 0) goto L7a
            r4 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r4 = 1024(0x400, float:1.435E-42)
        L7c:
            r1 = r1 | r4
            goto L80
        L7e:
            r3 = r39
        L80:
            r4 = r1 & 1171(0x493, float:1.641E-42)
            r5 = 1170(0x492, float:1.64E-42)
            if (r4 != r5) goto L94
            boolean r4 = r10.getSkipping()
            if (r4 != 0) goto L8d
            goto L94
        L8d:
            r10.skipToGroupEnd()
            r5 = r3
            r1 = r10
            goto L25c
        L94:
            if (r2 == 0) goto L9c
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r14 = r2
            goto L9d
        L9c:
            r14 = r3
        L9d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto La9
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.DatePickerDefaults.DatePickerHeadline (DatePicker.kt:650)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        La9:
            r11 = 0
            java.util.Locale r12 = androidx.compose.material3.CalendarLocale_androidKt.defaultLocale(r10, r11)
            r4 = 4
            r5 = 0
            r3 = 0
            r0 = r38
            r1 = r36
            r2 = r12
            java.lang.String r0 = androidx.compose.material3.DatePickerFormatter.formatDate$default(r0, r1, r2, r3, r4, r5)
            r1 = 1
            java.lang.String r2 = r8.formatDate(r6, r12, r1)
            r3 = 1148829161(0x4479bde9, float:998.96735)
            r10.startReplaceGroup(r3)
            java.lang.String r3 = ""
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r3)
            if (r2 != 0) goto L124
            androidx.compose.material3.DisplayMode$Companion r2 = androidx.compose.material3.DisplayMode.Companion
            int r2 = r2.m1749getPickerjFl4v0()
            boolean r2 = androidx.compose.material3.DisplayMode.m1744equalsimpl0(r7, r2)
            if (r2 == 0) goto Lf3
            r2 = 1148836960(0x4479dc60, float:999.44336)
            r10.startReplaceGroup(r2)
            java.lang.String r2 = "661@32047L51"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r2)
            androidx.compose.material3.internal.Strings$Companion r2 = androidx.compose.material3.internal.Strings.Companion
            int r2 = androidx.compose.material3.R.string.m3c_date_picker_no_selection_description
            int r2 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r2)
            java.lang.String r2 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r2, r10, r11)
            r10.endReplaceGroup()
            goto L124
        Lf3:
            androidx.compose.material3.DisplayMode$Companion r2 = androidx.compose.material3.DisplayMode.Companion
            int r2 = r2.m1748getInputjFl4v0()
            boolean r2 = androidx.compose.material3.DisplayMode.m1744equalsimpl0(r7, r2)
            if (r2 == 0) goto L11a
            r2 = 1148839931(0x4479e7fb, float:999.6247)
            r10.startReplaceGroup(r2)
            java.lang.String r2 = "662@32140L46"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r2)
            androidx.compose.material3.internal.Strings$Companion r2 = androidx.compose.material3.internal.Strings.Companion
            int r2 = androidx.compose.material3.R.string.m3c_date_input_no_input_description
            int r2 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r2)
            java.lang.String r2 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r2, r10, r11)
            r10.endReplaceGroup()
            goto L124
        L11a:
            r2 = 1254372529(0x4ac434b1, float:6429272.5)
            r10.startReplaceGroup(r2)
            r10.endReplaceGroup()
            r2 = r3
        L124:
            r10.endReplaceGroup()
            r4 = 1148844497(0x4479f9d1, float:999.9034)
            r10.startReplaceGroup(r4)
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r3)
            if (r0 != 0) goto L18a
            androidx.compose.material3.DisplayMode$Companion r0 = androidx.compose.material3.DisplayMode.Companion
            int r0 = r0.m1749getPickerjFl4v0()
            boolean r0 = androidx.compose.material3.DisplayMode.m1744equalsimpl0(r7, r0)
            if (r0 == 0) goto L159
            r0 = 1148847346(0x447a04f2, float:1000.0773)
            r10.startReplaceGroup(r0)
            java.lang.String r0 = "669@32372L37"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
            androidx.compose.material3.internal.Strings$Companion r0 = androidx.compose.material3.internal.Strings.Companion
            int r0 = androidx.compose.material3.R.string.m3c_date_picker_headline
            int r0 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r0)
            java.lang.String r0 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r0, r10, r11)
            r10.endReplaceGroup()
            goto L18a
        L159:
            androidx.compose.material3.DisplayMode$Companion r0 = androidx.compose.material3.DisplayMode.Companion
            int r0 = r0.m1748getInputjFl4v0()
            boolean r0 = androidx.compose.material3.DisplayMode.m1744equalsimpl0(r7, r0)
            if (r0 == 0) goto L180
            r0 = 1148849873(0x447a0ed1, float:1000.2315)
            r10.startReplaceGroup(r0)
            java.lang.String r0 = "670@32451L36"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
            androidx.compose.material3.internal.Strings$Companion r0 = androidx.compose.material3.internal.Strings.Companion
            int r0 = androidx.compose.material3.R.string.m3c_date_input_headline
            int r0 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r0)
            java.lang.String r0 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r0, r10, r11)
            r10.endReplaceGroup()
            goto L18a
        L180:
            r0 = 1254671121(0x4ac8c311, float:6578568.5)
            r10.startReplaceGroup(r0)
            r10.endReplaceGroup()
            r0 = r3
        L18a:
            r10.endReplaceGroup()
            androidx.compose.material3.DisplayMode$Companion r4 = androidx.compose.material3.DisplayMode.Companion
            int r4 = r4.m1749getPickerjFl4v0()
            boolean r4 = androidx.compose.material3.DisplayMode.m1744equalsimpl0(r7, r4)
            if (r4 == 0) goto L1b4
            r3 = 1148856029(0x447a26dd, float:1000.60724)
            r10.startReplaceGroup(r3)
            java.lang.String r3 = "676@32643L48"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r3)
            androidx.compose.material3.internal.Strings$Companion r3 = androidx.compose.material3.internal.Strings.Companion
            int r3 = androidx.compose.material3.R.string.m3c_date_picker_headline_description
            int r3 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r3)
            java.lang.String r3 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r3, r10, r11)
            r10.endReplaceGroup()
            goto L1e4
        L1b4:
            androidx.compose.material3.DisplayMode$Companion r4 = androidx.compose.material3.DisplayMode.Companion
            int r4 = r4.m1748getInputjFl4v0()
            boolean r4 = androidx.compose.material3.DisplayMode.m1744equalsimpl0(r7, r4)
            if (r4 == 0) goto L1db
            r3 = 1148858780(0x447a319c, float:1000.77515)
            r10.startReplaceGroup(r3)
            java.lang.String r3 = "677@32729L47"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r3)
            androidx.compose.material3.internal.Strings$Companion r3 = androidx.compose.material3.internal.Strings.Companion
            int r3 = androidx.compose.material3.R.string.m3c_date_input_headline_description
            int r3 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r3)
            java.lang.String r3 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r3, r10, r11)
            r10.endReplaceGroup()
            goto L1e4
        L1db:
            r4 = 1254953841(0x4acd1371, float:6719928.5)
            r10.startReplaceGroup(r4)
            r10.endReplaceGroup()
        L1e4:
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r1)
            java.lang.String r2 = java.lang.String.format(r3, r2)
            java.lang.String r3 = "format(this, *args)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r3 = 1148866100(0x447a4e34, float:1001.2219)
            java.lang.String r4 = "CC(remember):DatePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r3, r4)
            boolean r3 = r10.changed(r2)
            java.lang.Object r4 = r10.rememberedValue()
            if (r3 != 0) goto L20f
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L21a
        L20f:
            androidx.compose.material3.DatePickerDefaults$DatePickerHeadline$1$1 r3 = new androidx.compose.material3.DatePickerDefaults$DatePickerHeadline$1$1
            r3.<init>(r2)
            r4 = r3
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r10.updateRememberedValue(r4)
        L21a:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            r2 = 0
            androidx.compose.ui.Modifier r11 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r14, r11, r4, r1, r2)
            r33 = 3072(0xc00, float:4.305E-42)
            r34 = 122876(0x1dffc, float:1.72186E-40)
            r12 = 0
            r1 = 0
            r3 = r14
            r14 = r1
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r25 = 0
            r26 = 0
            r27 = 1
            r28 = 0
            r29 = 0
            r30 = 0
            r32 = 0
            r1 = r10
            r10 = r0
            r31 = r1
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r10, r11, r12, r14, r16, r17, r18, r19, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L25b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L25b:
            r5 = r3
        L25c:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L279
            androidx.compose.material3.DatePickerDefaults$DatePickerHeadline$2 r11 = new androidx.compose.material3.DatePickerDefaults$DatePickerHeadline$2
            r0 = r11
            r1 = r35
            r2 = r36
            r3 = r37
            r4 = r38
            r6 = r41
            r7 = r42
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L279:
            return
    }

    /* renamed from: DatePickerTitle-hOD91z4  reason: not valid java name */
    public final void m1701DatePickerTitlehOD91z4(int r30, androidx.compose.ui.Modifier r31, androidx.compose.runtime.Composer r32, int r33, int r34) {
            r29 = this;
            r2 = r30
            r0 = 327413563(0x1383ef3b, float:3.330495E-27)
            r1 = r32
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r3 = "C(DatePickerTitle)P(0:c#material3.DisplayMode):DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = r34 & 1
            if (r3 == 0) goto L17
            r3 = r33 | 6
            goto L29
        L17:
            r3 = r33 & 6
            if (r3 != 0) goto L27
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L23
            r3 = 4
            goto L24
        L23:
            r3 = 2
        L24:
            r3 = r33 | r3
            goto L29
        L27:
            r3 = r33
        L29:
            r4 = r34 & 2
            if (r4 == 0) goto L30
            r3 = r3 | 48
            goto L43
        L30:
            r5 = r33 & 48
            if (r5 != 0) goto L43
            r5 = r31
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L3f
            r6 = 32
            goto L41
        L3f:
            r6 = 16
        L41:
            r3 = r3 | r6
            goto L45
        L43:
            r5 = r31
        L45:
            r6 = r3
            r3 = r6 & 19
            r7 = 18
            if (r3 != r7) goto L59
            boolean r3 = r1.getSkipping()
            if (r3 != 0) goto L53
            goto L59
        L53:
            r1.skipToGroupEnd()
            r3 = r5
            goto L121
        L59:
            if (r4 == 0) goto L62
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            r28 = r3
            goto L64
        L62:
            r28 = r5
        L64:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L70
            r3 = -1
            java.lang.String r4 = "androidx.compose.material3.DatePickerDefaults.DatePickerTitle (DatePicker.kt:625)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r6, r3, r4)
        L70:
            androidx.compose.material3.DisplayMode$Companion r0 = androidx.compose.material3.DisplayMode.Companion
            int r0 = r0.m1749getPickerjFl4v0()
            boolean r0 = androidx.compose.material3.DisplayMode.m1744equalsimpl0(r2, r0)
            r3 = 0
            if (r0 == 0) goto Lbf
            r0 = 406433164(0x1839ad8c, float:2.3998308E-24)
            r1.startReplaceGroup(r0)
            java.lang.String r0 = "628@30634L43,628@30622L77"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r0)
            androidx.compose.material3.internal.Strings$Companion r0 = androidx.compose.material3.internal.Strings.Companion
            int r0 = androidx.compose.material3.R.string.m3c_date_picker_title
            int r0 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r0)
            java.lang.String r3 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r0, r1, r3)
            r25 = r6 & 112(0x70, float:1.57E-43)
            r26 = 0
            r27 = 131068(0x1fffc, float:1.83665E-40)
            r5 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r4 = r28
            r24 = r1
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r1.endReplaceGroup()
            goto L116
        Lbf:
            androidx.compose.material3.DisplayMode$Companion r0 = androidx.compose.material3.DisplayMode.Companion
            int r0 = r0.m1748getInputjFl4v0()
            boolean r0 = androidx.compose.material3.DisplayMode.m1744equalsimpl0(r2, r0)
            if (r0 == 0) goto L10d
            r0 = 406437227(0x1839bd6b, float:2.4006321E-24)
            r1.startReplaceGroup(r0)
            java.lang.String r0 = "630@30761L42,630@30749L76"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r0)
            androidx.compose.material3.internal.Strings$Companion r0 = androidx.compose.material3.internal.Strings.Companion
            int r0 = androidx.compose.material3.R.string.m3c_date_input_title
            int r0 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r0)
            java.lang.String r3 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r0, r1, r3)
            r25 = r6 & 112(0x70, float:1.57E-43)
            r26 = 0
            r27 = 131068(0x1fffc, float:1.83665E-40)
            r5 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r4 = r28
            r24 = r1
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r1.endReplaceGroup()
            goto L116
        L10d:
            r0 = -285264893(0xffffffffeeff3403, float:-3.9490778E28)
            r1.startReplaceGroup(r0)
            r1.endReplaceGroup()
        L116:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L11f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L11f:
            r3 = r28
        L121:
            androidx.compose.runtime.ScopeUpdateScope r6 = r1.endRestartGroup()
            if (r6 == 0) goto L13a
            androidx.compose.material3.DatePickerDefaults$DatePickerTitle$1 r7 = new androidx.compose.material3.DatePickerDefaults$DatePickerTitle$1
            r0 = r7
            r1 = r29
            r2 = r30
            r4 = r33
            r5 = r34
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r6.updateScope(r7)
        L13a:
            return
    }

    public final androidx.compose.material3.DatePickerColors colors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(colors)428@18618L11,428@18630L23:DatePicker.kt#uh7d8r"
            r1 = -275219611(0xffffffffef987b65, float:-9.438179E28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.DatePickerDefaults.colors (DatePicker.kt:428)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r0 = androidx.compose.material3.MaterialTheme.INSTANCE
            r1 = 6
            androidx.compose.material3.ColorScheme r0 = r0.getColorScheme(r4, r1)
            int r5 = r5 << 3
            r5 = r5 & 112(0x70, float:1.57E-43)
            androidx.compose.material3.DatePickerColors r5 = r3.getDefaultDatePickerColors(r0, r4, r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L2c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2c:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: colors-bSRYm20  reason: not valid java name */
    public final androidx.compose.material3.DatePickerColors m1702colorsbSRYm20(long r57, long r59, long r61, long r63, long r65, long r67, long r69, long r71, long r73, long r75, long r77, long r79, long r81, long r83, long r85, long r87, long r89, long r91, long r93, long r95, long r97, long r99, long r101, long r103, androidx.compose.material3.TextFieldColors r105, androidx.compose.runtime.Composer r106, int r107, int r108, int r109, int r110) {
            r56 = this;
            r0 = r106
            r1 = r110
            java.lang.String r2 = "C(colors)P(0:c#ui.graphics.Color,20:c#ui.graphics.Color,13:c#ui.graphics.Color,23:c#ui.graphics.Color,19:c#ui.graphics.Color,14:c#ui.graphics.Color,24:c#ui.graphics.Color,11:c#ui.graphics.Color,1:c#ui.graphics.Color,18:c#ui.graphics.Color,10:c#ui.graphics.Color,17:c#ui.graphics.Color,9:c#ui.graphics.Color,3:c#ui.graphics.Color,6:c#ui.graphics.Color,16:c#ui.graphics.Color,8:c#ui.graphics.Color,15:c#ui.graphics.Color,7:c#ui.graphics.Color,21:c#ui.graphics.Color,22:c#ui.graphics.Color,5:c#ui.graphics.Color,4:c#ui.graphics.Color,12:c#ui.graphics.Color)497@22914L11,497@22926L23:DatePicker.kt#uh7d8r"
            r3 = 1991626358(0x76b5ce76, float:1.8437368E33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r1 & 1
            if (r2 == 0) goto L18
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r7 = r4
            goto L1a
        L18:
            r7 = r57
        L1a:
            r2 = r1 & 2
            if (r2 == 0) goto L26
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r9 = r4
            goto L28
        L26:
            r9 = r59
        L28:
            r2 = r1 & 4
            if (r2 == 0) goto L34
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r11 = r4
            goto L36
        L34:
            r11 = r61
        L36:
            r2 = r1 & 8
            if (r2 == 0) goto L42
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r13 = r4
            goto L44
        L42:
            r13 = r63
        L44:
            r2 = r1 & 16
            if (r2 == 0) goto L50
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r15 = r4
            goto L52
        L50:
            r15 = r65
        L52:
            r2 = r1 & 32
            if (r2 == 0) goto L5f
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r17 = r4
            goto L61
        L5f:
            r17 = r67
        L61:
            r2 = r1 & 64
            if (r2 == 0) goto L6e
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r19 = r4
            goto L70
        L6e:
            r19 = r69
        L70:
            r2 = r1 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L7d
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r21 = r4
            goto L7f
        L7d:
            r21 = r71
        L7f:
            r2 = r1 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L8c
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r23 = r4
            goto L8e
        L8c:
            r23 = r73
        L8e:
            r2 = r1 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto L9b
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r25 = r4
            goto L9d
        L9b:
            r25 = r75
        L9d:
            r2 = r1 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto Laa
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r27 = r4
            goto Lac
        Laa:
            r27 = r77
        Lac:
            r2 = r1 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto Lb9
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r29 = r4
            goto Lbb
        Lb9:
            r29 = r79
        Lbb:
            r2 = r1 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto Lc8
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r31 = r4
            goto Lca
        Lc8:
            r31 = r81
        Lca:
            r2 = r1 & 8192(0x2000, float:1.148E-41)
            if (r2 == 0) goto Ld7
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r33 = r4
            goto Ld9
        Ld7:
            r33 = r83
        Ld9:
            r2 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto Le6
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r35 = r4
            goto Le8
        Le6:
            r35 = r85
        Le8:
            r2 = 32768(0x8000, float:4.5918E-41)
            r2 = r2 & r1
            if (r2 == 0) goto Lf7
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r37 = r4
            goto Lf9
        Lf7:
            r37 = r87
        Lf9:
            r2 = 65536(0x10000, float:9.1835E-41)
            r2 = r2 & r1
            if (r2 == 0) goto L107
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r39 = r4
            goto L109
        L107:
            r39 = r89
        L109:
            r2 = 131072(0x20000, float:1.83671E-40)
            r2 = r2 & r1
            if (r2 == 0) goto L117
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r41 = r4
            goto L119
        L117:
            r41 = r91
        L119:
            r2 = 262144(0x40000, float:3.67342E-40)
            r2 = r2 & r1
            if (r2 == 0) goto L127
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r43 = r4
            goto L129
        L127:
            r43 = r93
        L129:
            r2 = 524288(0x80000, float:7.34684E-40)
            r2 = r2 & r1
            if (r2 == 0) goto L137
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r45 = r4
            goto L139
        L137:
            r45 = r95
        L139:
            r2 = 1048576(0x100000, float:1.469368E-39)
            r2 = r2 & r1
            if (r2 == 0) goto L147
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r47 = r4
            goto L149
        L147:
            r47 = r97
        L149:
            r2 = 2097152(0x200000, float:2.938736E-39)
            r2 = r2 & r1
            if (r2 == 0) goto L157
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r51 = r4
            goto L159
        L157:
            r51 = r99
        L159:
            r2 = 4194304(0x400000, float:5.877472E-39)
            r2 = r2 & r1
            if (r2 == 0) goto L167
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r49 = r4
            goto L169
        L167:
            r49 = r101
        L169:
            r2 = 8388608(0x800000, float:1.1754944E-38)
            r2 = r2 & r1
            if (r2 == 0) goto L177
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r53 = r4
            goto L179
        L177:
            r53 = r103
        L179:
            r2 = 16777216(0x1000000, float:2.3509887E-38)
            r1 = r1 & r2
            if (r1 == 0) goto L182
            r1 = 0
            r55 = r1
            goto L184
        L182:
            r55 = r105
        L184:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L193
            java.lang.String r1 = "androidx.compose.material3.DatePickerDefaults.colors (DatePicker.kt:497)"
            r2 = r107
            r4 = r108
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r2, r4, r1)
        L193:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            int r2 = r109 >> 12
            r2 = r2 & 112(0x70, float:1.57E-43)
            r3 = r56
            androidx.compose.material3.DatePickerColors r6 = r3.getDefaultDatePickerColors(r1, r0, r2)
            androidx.compose.material3.DatePickerColors r1 = r6.m1675copytNwlRmA(r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r37, r39, r41, r43, r45, r47, r49, r51, r53, r55)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L1b1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1b1:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r106)
            return r1
    }

    public final androidx.compose.material3.DatePickerFormatter dateFormatter(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            androidx.compose.material3.DatePickerFormatterImpl r0 = new androidx.compose.material3.DatePickerFormatterImpl
            r0.<init>(r2, r3, r4)
            androidx.compose.material3.DatePickerFormatter r0 = (androidx.compose.material3.DatePickerFormatter) r0
            return r0
    }

    public final androidx.compose.material3.SelectableDates getAllDates() {
            r1 = this;
            androidx.compose.material3.SelectableDates r0 = androidx.compose.material3.DatePickerDefaults.AllDates
            return r0
    }

    public final androidx.compose.material3.DatePickerColors getDefaultDatePickerColors(androidx.compose.material3.ColorScheme r56, androidx.compose.runtime.Composer r57, int r58) {
            r55 = this;
            r0 = r56
            r1 = r57
            r2 = r58
            java.lang.String r3 = "C:DatePicker.kt#uh7d8r"
            r4 = 1180555308(0x465dd82c, float:14198.043)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r4, r3)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L1a
            r3 = -1
            java.lang.String r5 = "androidx.compose.material3.DatePickerDefaults.<get-defaultDatePickerColors> (DatePicker.kt:527)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r2, r3, r5)
        L1a:
            androidx.compose.material3.DatePickerColors r3 = r56.getDefaultDatePickerColorsCached$material3_release()
            r4 = -653687021(0xffffffffd9098713, float:-2.4194117E15)
            r1.startReplaceGroup(r4)
            java.lang.String r4 = "*585@28652L30"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r4)
            if (r3 != 0) goto L190
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getContainerColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getHeaderSupportingTextColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getHeaderHeadlineColor()
            long r9 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getWeekdaysLabelTextColor()
            long r11 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getRangeSelectionMonthSubheadColor()
            long r13 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            long r15 = r56.m1585getOnSurfaceVariant0d7_KjU()
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getSelectionYearUnselectedLabelTextColor()
            long r17 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getSelectionYearUnselectedLabelTextColor()
            long r19 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            r25 = 14
            r26 = 0
            r21 = 1052938076(0x3ec28f5c, float:0.38)
            r22 = 0
            r23 = 0
            r24 = 0
            long r19 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r19, r21, r22, r23, r24, r25, r26)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getDateTodayLabelTextColor()
            long r21 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getSelectionYearSelectedLabelTextColor()
            long r23 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getSelectionYearSelectedLabelTextColor()
            long r25 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            r31 = 14
            r32 = 0
            r27 = 1052938076(0x3ec28f5c, float:0.38)
            r28 = 0
            r29 = 0
            r30 = 0
            long r25 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r25, r27, r28, r29, r30, r31, r32)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getSelectionYearSelectedContainerColor()
            long r27 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getSelectionYearSelectedContainerColor()
            long r29 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            r35 = 14
            r36 = 0
            r31 = 1052938076(0x3ec28f5c, float:0.38)
            r32 = 0
            r33 = 0
            r34 = 0
            long r29 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r29, r31, r32, r33, r34, r35, r36)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getDateUnselectedLabelTextColor()
            long r31 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getDateUnselectedLabelTextColor()
            long r33 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            r39 = 14
            r40 = 0
            r35 = 1052938076(0x3ec28f5c, float:0.38)
            r36 = 0
            r37 = 0
            r38 = 0
            long r33 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r33, r35, r36, r37, r38, r39, r40)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getDateSelectedLabelTextColor()
            long r35 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getDateSelectedLabelTextColor()
            long r37 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            r43 = 14
            r44 = 0
            r39 = 1052938076(0x3ec28f5c, float:0.38)
            r40 = 0
            r41 = 0
            r42 = 0
            long r37 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r37, r39, r40, r41, r42, r43, r44)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getDateSelectedContainerColor()
            long r39 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getDateSelectedContainerColor()
            long r41 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            r47 = 14
            r48 = 0
            r43 = 1052938076(0x3ec28f5c, float:0.38)
            r44 = 0
            r45 = 0
            r46 = 0
            long r41 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r41, r43, r44, r45, r46, r47, r48)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getDateTodayLabelTextColor()
            long r43 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getDateTodayContainerOutlineColor()
            long r45 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getSelectionDateInRangeLabelTextColor()
            long r49 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getRangeSelectionActiveIndicatorContainerColor()
            long r47 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.DividerTokens r3 = androidx.compose.material3.tokens.DividerTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getColor()
            long r51 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.OutlinedTextFieldDefaults r3 = androidx.compose.material3.OutlinedTextFieldDefaults.INSTANCE
            r2 = r2 & 14
            r2 = r2 | 48
            androidx.compose.material3.TextFieldColors r53 = r3.getDefaultOutlinedTextFieldColors(r0, r1, r2)
            androidx.compose.material3.DatePickerColors r3 = new androidx.compose.material3.DatePickerColors
            r4 = r3
            r54 = 0
            r4.<init>(r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r37, r39, r41, r43, r45, r47, r49, r51, r53, r54)
            r0.setDefaultDatePickerColorsCached$material3_release(r3)
        L190:
            r57.endReplaceGroup()
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L19c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L19c:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r57)
            return r3
    }

    public final androidx.compose.ui.graphics.Shape getShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C730@34663L5:DatePicker.kt#uh7d8r"
            r1 = 700927667(0x29c74eb3, float:8.8510274E-14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.DatePickerDefaults.<get-shape> (DatePicker.kt:730)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.DatePickerModalTokens r5 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r5 = r5.getContainerShape()
            r0 = 6
            androidx.compose.ui.graphics.Shape r5 = androidx.compose.material3.ShapesKt.getValue(r5, r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: getTonalElevation-D9Ej5fM  reason: not valid java name */
    public final float m1703getTonalElevationD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.DatePickerDefaults.TonalElevation
            return r0
    }

    public final kotlin.ranges.IntRange getYearRange() {
            r1 = this;
            kotlin.ranges.IntRange r0 = androidx.compose.material3.DatePickerDefaults.YearRange
            return r0
    }

    public final androidx.compose.foundation.gestures.FlingBehavior rememberSnapFlingBehavior$material3_release(androidx.compose.foundation.lazy.LazyListState r6, androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r7, androidx.compose.runtime.Composer r8, int r9, int r10) {
            r5 = this;
            java.lang.String r0 = "C(rememberSnapFlingBehavior)P(1)704@33614L669:DatePicker.kt#uh7d8r"
            r1 = -2036003494(0xffffffff86a50d5a, float:-6.208572E-35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r0)
            r0 = 2
            r10 = r10 & r0
            r2 = 0
            r3 = 0
            if (r10 == 0) goto L13
            r7 = 3
            androidx.compose.animation.core.DecayAnimationSpec r7 = androidx.compose.animation.core.DecayAnimationSpecKt.exponentialDecay$default(r2, r2, r7, r3)
        L13:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L1f
            r10 = -1
            java.lang.String r4 = "androidx.compose.material3.DatePickerDefaults.rememberSnapFlingBehavior (DatePicker.kt:703)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r9, r10, r4)
        L1f:
            r10 = 2078670519(0x7be5feb7, float:2.3884044E36)
            java.lang.String r1 = "CC(remember):DatePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r10, r1)
            boolean r10 = r8.changed(r7)
            r1 = r9 & 14
            r1 = r1 ^ 6
            r4 = 4
            if (r1 <= r4) goto L38
            boolean r1 = r8.changed(r6)
            if (r1 != 0) goto L3c
        L38:
            r9 = r9 & 6
            if (r9 != r4) goto L3e
        L3c:
            r9 = 1
            goto L3f
        L3e:
            r9 = 0
        L3f:
            r9 = r9 | r10
            java.lang.Object r10 = r8.rememberedValue()
            if (r9 != 0) goto L4e
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r10 != r9) goto L69
        L4e:
            androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider r6 = androidx.compose.foundation.gestures.snapping.LazyListSnapLayoutInfoProviderKt.SnapLayoutInfoProvider$default(r6, r3, r0, r3)
            androidx.compose.material3.DatePickerDefaults$rememberSnapFlingBehavior$1$snapLayoutInfoProvider$1 r9 = new androidx.compose.material3.DatePickerDefaults$rememberSnapFlingBehavior$1$snapLayoutInfoProvider$1
            r9.<init>(r6)
            androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider r9 = (androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider) r9
            r6 = 1137180672(0x43c80000, float:400.0)
            r10 = 5
            androidx.compose.animation.core.SpringSpec r6 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r2, r6, r3, r10, r3)
            androidx.compose.animation.core.AnimationSpec r6 = (androidx.compose.animation.core.AnimationSpec) r6
            androidx.compose.foundation.gestures.TargetedFlingBehavior r10 = androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt.snapFlingBehavior(r9, r7, r6)
            r8.updateRememberedValue(r10)
        L69:
            androidx.compose.foundation.gestures.TargetedFlingBehavior r10 = (androidx.compose.foundation.gestures.TargetedFlingBehavior) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L77
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L77:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.foundation.gestures.FlingBehavior r10 = (androidx.compose.foundation.gestures.FlingBehavior) r10
            return r10
    }
}
