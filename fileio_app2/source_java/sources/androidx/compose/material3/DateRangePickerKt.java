package androidx.compose.material3;
/* compiled from: DateRangePicker.kt */
@kotlin.Metadata(d1 = {"\u0000¼\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ak\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0015\b\u0002\u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0012¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u0014\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0012¢\u0006\u0002\b\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0007¢\u0006\u0002\u0010\u0019\u001a°\u0001\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2:\u0010\u001f\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\n0 2!\u0010%\u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\n0&2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010,\u001a\u00020-2\u0006\u0010\u0017\u001a\u00020\u0018H\u0003¢\u0006\u0002\u0010.\u001a`\u0010/\u001a\u00020\f2\n\u00100\u001a\u000601j\u0002`22\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u00106\u001a\u0002072\b\b\u0002\u0010,\u001a\u00020-H\u0007ø\u0001\u0000¢\u0006\u0004\b8\u00109\u001a½\u0001\u0010:\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010;\u001a\u0002072:\u0010\u001f\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\n0 2!\u0010%\u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\n0&2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010,\u001a\u00020-2\u0006\u0010\u0017\u001a\u00020\u0018H\u0003ø\u0001\u0000¢\u0006\u0004\b<\u0010=\u001a°\u0001\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020@2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2:\u0010\u001f\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\n0 2!\u0010%\u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\n0&2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010,\u001a\u00020-2\u0006\u0010\u0017\u001a\u00020\u0018H\u0003¢\u0006\u0002\u0010A\u001a.\u0010B\u001a\b\u0012\u0004\u0012\u00020D0C2\u0006\u0010\u000b\u001a\u00020@2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020HH\u0002\u001aT\u0010J\u001a\u00020\f2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u00106\u001a\u0002072\b\b\u0002\u0010,\u001a\u00020-H\u0007ø\u0001\u0000¢\u0006\u0004\bK\u0010L\u001ae\u0010M\u001a\u00020\n2\u0006\u0010N\u001a\u00020\u001c2\b\u0010O\u001a\u0004\u0018\u00010\u001c2\b\u0010P\u001a\u0004\u0018\u00010\u001c2:\u0010\u001f\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\n0 H\u0002¢\u0006\u0002\u0010Q\u001a&\u0010R\u001a\u00020\n*\u00020S2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020WH\u0000ø\u0001\u0000¢\u0006\u0004\bX\u0010Y\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006Z"}, d2 = {"CalendarMonthSubheadPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "getCalendarMonthSubheadPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "DateRangePickerHeadlinePadding", "DateRangePickerTitlePadding", "HeaderHeightOffset", "Landroidx/compose/ui/unit/Dp;", "F", "DateRangePicker", "", "state", "Landroidx/compose/material3/DateRangePickerState;", "modifier", "Landroidx/compose/ui/Modifier;", "dateFormatter", "Landroidx/compose/material3/DatePickerFormatter;", "title", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "headline", "showModeToggle", "", "colors", "Landroidx/compose/material3/DatePickerColors;", "(Landroidx/compose/material3/DateRangePickerState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/DatePickerFormatter;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;II)V", "DateRangePickerContent", "selectedStartDateMillis", "", "selectedEndDateMillis", "displayedMonthMillis", "onDatesSelectionChange", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "startDateMillis", "endDateMillis", "onDisplayedMonthChange", "Lkotlin/Function1;", "monthInMillis", "calendarModel", "Landroidx/compose/material3/internal/CalendarModel;", "yearRange", "Lkotlin/ranges/IntRange;", "selectableDates", "Landroidx/compose/material3/SelectableDates;", "(Ljava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "DateRangePickerState", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "initialSelectedStartDateMillis", "initialSelectedEndDateMillis", "initialDisplayedMonthMillis", "initialDisplayMode", "Landroidx/compose/material3/DisplayMode;", "DateRangePickerState-HVP43zI", "(Ljava/util/Locale;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/SelectableDates;)Landroidx/compose/material3/DateRangePickerState;", "SwitchableDateEntryContent", "displayMode", "SwitchableDateEntryContent-RN-2D1Q", "(Ljava/lang/Long;Ljava/lang/Long;JILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;II)V", "VerticalMonthsList", "lazyListState", "Landroidx/compose/foundation/lazy/LazyListState;", "(Landroidx/compose/foundation/lazy/LazyListState;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "customScrollActions", "", "Landroidx/compose/ui/semantics/CustomAccessibilityAction;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "scrollUpLabel", "", "scrollDownLabel", "rememberDateRangePickerState", "rememberDateRangePickerState-IlFM19s", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/SelectableDates;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/DateRangePickerState;", "updateDateSelection", "dateInMillis", "currentStartDateMillis", "currentEndDateMillis", "(JLjava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;)V", "drawRangeBackground", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "selectedRangeInfo", "Landroidx/compose/material3/SelectedRangeInfo;", "color", "Landroidx/compose/ui/graphics/Color;", "drawRangeBackground-mxwnekA", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;Landroidx/compose/material3/SelectedRangeInfo;J)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DateRangePickerKt {
    private static final androidx.compose.foundation.layout.PaddingValues CalendarMonthSubheadPadding = null;
    private static final androidx.compose.foundation.layout.PaddingValues DateRangePickerHeadlinePadding = null;
    private static final androidx.compose.foundation.layout.PaddingValues DateRangePickerTitlePadding = null;
    private static final float HeaderHeightOffset = 0.0f;

    static {
            r0 = 24
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r0 = 20
            float r0 = (float) r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r0 = 8
            float r0 = (float) r0
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r5 = 4
            r6 = 0
            r3 = 0
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.foundation.layout.PaddingKt.m678PaddingValuesa9UjIt4$default(r1, r2, r3, r4, r5, r6)
            androidx.compose.material3.DateRangePickerKt.CalendarMonthSubheadPadding = r0
            r0 = 64
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r2 = 12
            float r7 = (float) r2
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r7)
            r5 = 10
            r2 = 0
            r4 = 0
            androidx.compose.foundation.layout.PaddingValues r1 = androidx.compose.foundation.layout.PaddingKt.m678PaddingValuesa9UjIt4$default(r1, r2, r3, r4, r5, r6)
            androidx.compose.material3.DateRangePickerKt.DateRangePickerTitlePadding = r1
            float r8 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r10 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r7)
            float r11 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r7)
            r12 = 2
            r13 = 0
            r9 = 0
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.foundation.layout.PaddingKt.m678PaddingValuesa9UjIt4$default(r8, r9, r10, r11, r12, r13)
            androidx.compose.material3.DateRangePickerKt.DateRangePickerHeadlinePadding = r0
            r0 = 60
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.DateRangePickerKt.HeaderHeightOffset = r0
            return
    }

    public static final void DateRangePicker(androidx.compose.material3.DateRangePickerState r26, androidx.compose.ui.Modifier r27, androidx.compose.material3.DatePickerFormatter r28, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r29, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, boolean r31, androidx.compose.material3.DatePickerColors r32, androidx.compose.runtime.Composer r33, int r34, int r35) {
            r1 = r26
            r0 = r28
            r8 = r34
            r2 = 650830774(0x26cae3b6, float:1.4078287E-15)
            r3 = r33
            androidx.compose.runtime.Composer r3 = r3.startRestartGroup(r2)
            java.lang.String r4 = "C(DateRangePicker)P(5,3,1,6,2,4)95@4412L47,96@4500L185,102@4729L352,112@5169L8,114@5206L15,115@5246L62,132@5955L5,136@6111L1139,116@5313L1937:DateRangePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r4)
            r4 = r35 & 1
            if (r4 == 0) goto L1b
            r4 = r8 | 6
            goto L2b
        L1b:
            r4 = r8 & 6
            if (r4 != 0) goto L2a
            boolean r4 = r3.changed(r1)
            if (r4 == 0) goto L27
            r4 = 4
            goto L28
        L27:
            r4 = 2
        L28:
            r4 = r4 | r8
            goto L2b
        L2a:
            r4 = r8
        L2b:
            r5 = r35 & 2
            if (r5 == 0) goto L32
            r4 = r4 | 48
            goto L45
        L32:
            r6 = r8 & 48
            if (r6 != 0) goto L45
            r6 = r27
            boolean r7 = r3.changed(r6)
            if (r7 == 0) goto L41
            r7 = 32
            goto L43
        L41:
            r7 = 16
        L43:
            r4 = r4 | r7
            goto L47
        L45:
            r6 = r27
        L47:
            r7 = r8 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L64
            r7 = r35 & 4
            if (r7 != 0) goto L61
            r7 = r8 & 512(0x200, float:7.17E-43)
            if (r7 != 0) goto L58
            boolean r7 = r3.changed(r0)
            goto L5c
        L58:
            boolean r7 = r3.changedInstance(r0)
        L5c:
            if (r7 == 0) goto L61
            r7 = 256(0x100, float:3.59E-43)
            goto L63
        L61:
            r7 = 128(0x80, float:1.8E-43)
        L63:
            r4 = r4 | r7
        L64:
            r7 = r35 & 8
            if (r7 == 0) goto L6b
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r9 = r8 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L7e
            r9 = r29
            boolean r10 = r3.changedInstance(r9)
            if (r10 == 0) goto L7a
            r10 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r10 = 1024(0x400, float:1.435E-42)
        L7c:
            r4 = r4 | r10
            goto L80
        L7e:
            r9 = r29
        L80:
            r10 = r35 & 16
            if (r10 == 0) goto L87
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L9a
        L87:
            r11 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L9a
            r11 = r30
            boolean r12 = r3.changedInstance(r11)
            if (r12 == 0) goto L96
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L96:
            r12 = 8192(0x2000, float:1.148E-41)
        L98:
            r4 = r4 | r12
            goto L9c
        L9a:
            r11 = r30
        L9c:
            r12 = r35 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r12 == 0) goto La4
            r4 = r4 | r13
            goto Lb6
        La4:
            r13 = r13 & r8
            if (r13 != 0) goto Lb6
            r13 = r31
            boolean r14 = r3.changed(r13)
            if (r14 == 0) goto Lb2
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lb4
        Lb2:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lb4:
            r4 = r4 | r14
            goto Lb8
        Lb6:
            r13 = r31
        Lb8:
            r14 = 1572864(0x180000, float:2.204052E-39)
            r14 = r14 & r8
            if (r14 != 0) goto Ld2
            r14 = r35 & 64
            if (r14 != 0) goto Lcc
            r14 = r32
            boolean r15 = r3.changed(r14)
            if (r15 == 0) goto Lce
            r15 = 1048576(0x100000, float:1.469368E-39)
            goto Ld0
        Lcc:
            r14 = r32
        Lce:
            r15 = 524288(0x80000, float:7.34684E-40)
        Ld0:
            r4 = r4 | r15
            goto Ld4
        Ld2:
            r14 = r32
        Ld4:
            r15 = 599187(0x92493, float:8.3964E-40)
            r15 = r15 & r4
            r2 = 599186(0x92492, float:8.39638E-40)
            if (r15 != r2) goto Lee
            boolean r2 = r3.getSkipping()
            if (r2 != 0) goto Le4
            goto Lee
        Le4:
            r3.skipToGroupEnd()
            r4 = r0
            r2 = r6
            r5 = r11
            r6 = r13
            r7 = r14
            goto L251
        Lee:
            r3.startDefaults()
            r2 = r8 & 1
            java.lang.String r15 = "CC(remember):DateRangePicker.kt#9igjgp"
            r0 = 1
            if (r2 == 0) goto L11b
            boolean r2 = r3.getDefaultsInvalid()
            if (r2 == 0) goto Lff
            goto L11b
        Lff:
            r3.skipToGroupEnd()
            r2 = r35 & 4
            if (r2 == 0) goto L108
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        L108:
            r2 = r35 & 64
            if (r2 == 0) goto L110
            r2 = -3670017(0xffffffffffc7ffff, float:NaN)
            r4 = r4 & r2
        L110:
            r2 = r28
        L112:
            r5 = r11
            r7 = r13
            r25 = r9
            r9 = r4
            r4 = r25
            goto L196
        L11b:
            if (r5 == 0) goto L122
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r6 = r2
        L122:
            r2 = r35 & 4
            if (r2 == 0) goto L153
            r2 = -1454781303(0xffffffffa949cc89, float:-4.480837E-14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r2, r15)
            java.lang.Object r2 = r3.rememberedValue()
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r2 != r5) goto L14b
            androidx.compose.material3.DatePickerDefaults r19 = androidx.compose.material3.DatePickerDefaults.INSTANCE
            r23 = 7
            r24 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            androidx.compose.material3.DatePickerFormatter r2 = androidx.compose.material3.DatePickerDefaults.dateFormatter$default(r19, r20, r21, r22, r23, r24)
            r3.updateRememberedValue(r2)
        L14b:
            androidx.compose.material3.DatePickerFormatter r2 = (androidx.compose.material3.DatePickerFormatter) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L155
        L153:
            r2 = r28
        L155:
            if (r7 == 0) goto L16d
            androidx.compose.material3.DateRangePickerKt$DateRangePicker$2 r5 = new androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
            r5.<init>(r1)
            r7 = -162164694(0xfffffffff655902a, float:-1.0828938E33)
            r9 = 54
            androidx.compose.runtime.internal.ComposableLambda r5 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r7, r0, r5, r3, r9)
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r25 = r9
            r9 = r5
            r5 = r25
            goto L16f
        L16d:
            r5 = 54
        L16f:
            if (r10 == 0) goto L181
            androidx.compose.material3.DateRangePickerKt$DateRangePicker$3 r7 = new androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
            r7.<init>(r1, r2)
            r10 = -185279404(0xfffffffff4f4dc54, float:-1.5519888E32)
            androidx.compose.runtime.internal.ComposableLambda r7 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r10, r0, r7, r3, r5)
            r5 = r7
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r11 = r5
        L181:
            if (r12 == 0) goto L184
            r13 = r0
        L184:
            r5 = r35 & 64
            if (r5 == 0) goto L112
            androidx.compose.material3.DatePickerDefaults r5 = androidx.compose.material3.DatePickerDefaults.INSTANCE
            r7 = 6
            androidx.compose.material3.DatePickerColors r5 = r5.colors(r3, r7)
            r7 = -3670017(0xffffffffffc7ffff, float:NaN)
            r4 = r4 & r7
            r14 = r5
            goto L112
        L196:
            r3.endDefaults()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L1a8
            r10 = -1
            java.lang.String r11 = "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)"
            r12 = 650830774(0x26cae3b6, float:1.4078287E-15)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r9, r10, r11)
        L1a8:
            r10 = 0
            java.util.Locale r10 = androidx.compose.material3.CalendarLocale_androidKt.defaultLocale(r3, r10)
            r11 = -1454754600(0xffffffffa94a34d8, float:-4.4898845E-14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r11, r15)
            boolean r11 = r3.changed(r10)
            java.lang.Object r12 = r3.rememberedValue()
            if (r11 != 0) goto L1c5
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r12 != r11) goto L1cc
        L1c5:
            androidx.compose.material3.internal.CalendarModel r12 = androidx.compose.material3.internal.CalendarModel_androidKt.createCalendarModel(r10)
            r3.updateRememberedValue(r12)
        L1cc:
            androidx.compose.material3.internal.CalendarModel r12 = (androidx.compose.material3.internal.CalendarModel) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r10 = -1454747621(0xffffffffa94a501b, float:-4.492249E-14)
            r3.startReplaceGroup(r10)
            java.lang.String r10 = "122@5491L323"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r10)
            if (r7 == 0) goto L1ef
            androidx.compose.material3.DateRangePickerKt$DateRangePicker$4 r10 = new androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
            r10.<init>(r1)
            r11 = -1490010652(0xffffffffa7303de4, float:-2.4458458E-15)
            r13 = 54
            androidx.compose.runtime.internal.ComposableLambda r10 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r11, r0, r10, r3, r13)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            goto L1f0
        L1ef:
            r10 = 0
        L1f0:
            r13 = r10
            r3.endReplaceGroup()
            androidx.compose.material3.tokens.DatePickerModalTokens r10 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r10 = r10.getRangeSelectionHeaderHeadlineFont()
            r11 = 6
            androidx.compose.ui.text.TextStyle r15 = androidx.compose.material3.TypographyKt.getValue(r10, r3, r11)
            androidx.compose.material3.tokens.DatePickerModalTokens r10 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            float r10 = r10.m2831getRangeSelectionHeaderContainerHeightD9Ej5fM()
            float r11 = androidx.compose.material3.DateRangePickerKt.HeaderHeightOffset
            float r10 = r10 - r11
            float r16 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r10)
            androidx.compose.material3.DateRangePickerKt$DateRangePicker$5 r10 = new androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
            r10.<init>(r1, r12, r2, r14)
            r11 = -57534331(0xfffffffffc921885, float:-6.068581E36)
            r12 = 54
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r11, r0, r10, r3, r12)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            int r10 = r9 >> 3
            r10 = r10 & 14
            r11 = 14155776(0xd80000, float:1.9836467E-38)
            r10 = r10 | r11
            r11 = 6
            int r9 = r9 >> r11
            r11 = r9 & 112(0x70, float:1.57E-43)
            r10 = r10 | r11
            r11 = r9 & 896(0x380, float:1.256E-42)
            r10 = r10 | r11
            r11 = 57344(0xe000, float:8.0356E-41)
            r9 = r9 & r11
            r18 = r10 | r9
            r9 = r6
            r10 = r4
            r11 = r5
            r12 = r13
            r13 = r14
            r19 = r14
            r14 = r15
            r15 = r16
            r16 = r0
            r17 = r3
            androidx.compose.material3.DatePickerKt.m1705DateEntryContainerau3_HiA(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L24b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L24b:
            r9 = r4
            r4 = r2
            r2 = r6
            r6 = r7
            r7 = r19
        L251:
            androidx.compose.runtime.ScopeUpdateScope r10 = r3.endRestartGroup()
            if (r10 == 0) goto L26a
            androidx.compose.material3.DateRangePickerKt$DateRangePicker$6 r11 = new androidx.compose.material3.DateRangePickerKt$DateRangePicker$6
            r0 = r11
            r1 = r26
            r3 = r4
            r4 = r9
            r8 = r34
            r9 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L26a:
            return
    }

    private static final void DateRangePickerContent(java.lang.Long r17, java.lang.Long r18, long r19, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.Long, kotlin.Unit> r21, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r22, androidx.compose.material3.internal.CalendarModel r23, kotlin.ranges.IntRange r24, androidx.compose.material3.DatePickerFormatter r25, androidx.compose.material3.SelectableDates r26, androidx.compose.material3.DatePickerColors r27, androidx.compose.runtime.Composer r28, int r29) {
            r3 = r19
            r2 = r23
            r1 = r24
            r0 = r25
            r15 = r27
            r14 = r29
            r5 = -787063721(0xffffffffd1165c57, float:-4.0362144E10)
            r6 = r28
            androidx.compose.runtime.Composer r13 = r6.startRestartGroup(r5)
            java.lang.String r6 = "C(DateRangePickerContent)P(8,7,3,4,5!1,9,2,6)718@31942L87,719@32034L648:DateRangePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r6)
            r6 = r14 & 6
            r12 = r17
            if (r6 != 0) goto L2b
            boolean r6 = r13.changed(r12)
            if (r6 == 0) goto L28
            r6 = 4
            goto L29
        L28:
            r6 = 2
        L29:
            r6 = r6 | r14
            goto L2c
        L2b:
            r6 = r14
        L2c:
            r8 = r14 & 48
            r11 = r18
            if (r8 != 0) goto L3e
            boolean r8 = r13.changed(r11)
            if (r8 == 0) goto L3b
            r8 = 32
            goto L3d
        L3b:
            r8 = 16
        L3d:
            r6 = r6 | r8
        L3e:
            r8 = r14 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L4e
            boolean r8 = r13.changed(r3)
            if (r8 == 0) goto L4b
            r8 = 256(0x100, float:3.59E-43)
            goto L4d
        L4b:
            r8 = 128(0x80, float:1.8E-43)
        L4d:
            r6 = r6 | r8
        L4e:
            r8 = r14 & 3072(0xc00, float:4.305E-42)
            r10 = r21
            if (r8 != 0) goto L60
            boolean r8 = r13.changedInstance(r10)
            if (r8 == 0) goto L5d
            r8 = 2048(0x800, float:2.87E-42)
            goto L5f
        L5d:
            r8 = 1024(0x400, float:1.435E-42)
        L5f:
            r6 = r6 | r8
        L60:
            r8 = r14 & 24576(0x6000, float:3.4438E-41)
            r9 = r22
            if (r8 != 0) goto L72
            boolean r8 = r13.changedInstance(r9)
            if (r8 == 0) goto L6f
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L71
        L6f:
            r8 = 8192(0x2000, float:1.148E-41)
        L71:
            r6 = r6 | r8
        L72:
            r8 = 196608(0x30000, float:2.75506E-40)
            r8 = r8 & r14
            if (r8 != 0) goto L83
            boolean r8 = r13.changedInstance(r2)
            if (r8 == 0) goto L80
            r8 = 131072(0x20000, float:1.83671E-40)
            goto L82
        L80:
            r8 = 65536(0x10000, float:9.1835E-41)
        L82:
            r6 = r6 | r8
        L83:
            r8 = 1572864(0x180000, float:2.204052E-39)
            r8 = r8 & r14
            if (r8 != 0) goto L94
            boolean r8 = r13.changedInstance(r1)
            if (r8 == 0) goto L91
            r8 = 1048576(0x100000, float:1.469368E-39)
            goto L93
        L91:
            r8 = 524288(0x80000, float:7.34684E-40)
        L93:
            r6 = r6 | r8
        L94:
            r8 = 12582912(0xc00000, float:1.7632415E-38)
            r8 = r8 & r14
            if (r8 != 0) goto Laf
            r8 = 16777216(0x1000000, float:2.3509887E-38)
            r8 = r8 & r14
            if (r8 != 0) goto La3
            boolean r8 = r13.changed(r0)
            goto La7
        La3:
            boolean r8 = r13.changedInstance(r0)
        La7:
            if (r8 == 0) goto Lac
            r8 = 8388608(0x800000, float:1.1754944E-38)
            goto Lae
        Lac:
            r8 = 4194304(0x400000, float:5.877472E-39)
        Lae:
            r6 = r6 | r8
        Laf:
            r8 = 100663296(0x6000000, float:2.4074124E-35)
            r8 = r8 & r14
            if (r8 != 0) goto Lc4
            r8 = r26
            boolean r16 = r13.changed(r8)
            if (r16 == 0) goto Lbf
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc1
        Lbf:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        Lc1:
            r6 = r6 | r16
            goto Lc6
        Lc4:
            r8 = r26
        Lc6:
            r16 = 805306368(0x30000000, float:4.656613E-10)
            r16 = r14 & r16
            if (r16 != 0) goto Ld9
            boolean r16 = r13.changed(r15)
            if (r16 == 0) goto Ld5
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ld7
        Ld5:
            r16 = 268435456(0x10000000, float:2.524355E-29)
        Ld7:
            r6 = r6 | r16
        Ld9:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r7 = r6 & r16
            r5 = 306783378(0x12492492, float:6.3469493E-28)
            if (r7 != r5) goto Lf0
            boolean r5 = r13.getSkipping()
            if (r5 != 0) goto Lea
            goto Lf0
        Lea:
            r13.skipToGroupEnd()
            r0 = r13
            goto L22f
        Lf0:
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto Lff
            r5 = -1
            java.lang.String r7 = "androidx.compose.material3.DateRangePickerContent (DateRangePicker.kt:715)"
            r0 = -787063721(0xffffffffd1165c57, float:-4.0362144E10)
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r6, r5, r7)
        Lff:
            androidx.compose.material3.internal.CalendarMonth r0 = r2.getMonth(r3)
            int r0 = r0.indexIn(r1)
            r5 = 0
            r7 = 2
            androidx.compose.foundation.lazy.LazyListState r0 = androidx.compose.foundation.lazy.LazyListStateKt.rememberLazyListState(r0, r5, r13, r5, r7)
            androidx.compose.ui.Modifier$Companion r16 = androidx.compose.ui.Modifier.Companion
            r5 = r16
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            float r7 = androidx.compose.material3.DatePickerKt.getDatePickerHorizontalPadding()
            r1 = 0
            r3 = 0
            r4 = 2
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.PaddingKt.m683paddingVpY3zN4$default(r5, r7, r1, r4, r3)
            r3 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r4 = "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r3, r4)
            androidx.compose.foundation.layout.Arrangement r3 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r3 = r3.getTop()
            androidx.compose.ui.Alignment$Companion r4 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r4 = r4.getStart()
            r5 = 0
            androidx.compose.ui.layout.MeasurePolicy r3 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r3, r4, r13, r5)
            r4 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r7 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r4, r7)
            int r4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r13, r5)
            androidx.compose.runtime.CompositionLocalMap r5 = r13.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r13, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r7 = r7.getConstructor()
            r8 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r9 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r8, r9)
            androidx.compose.runtime.Applier r8 = r13.getApplier()
            boolean r8 = r8 instanceof androidx.compose.runtime.Applier
            if (r8 != 0) goto L164
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L164:
            r13.startReusableNode()
            boolean r8 = r13.getInserting()
            if (r8 == 0) goto L171
            r13.createNode(r7)
            goto L174
        L171:
            r13.useNode()
        L174:
            androidx.compose.runtime.Composer r7 = androidx.compose.runtime.Updater.m3333constructorimpl(r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r3, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r5, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetCompositeKeyHash()
            boolean r5 = r7.getInserting()
            if (r5 != 0) goto L1a4
            java.lang.Object r5 = r7.rememberedValue()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r8)
            if (r5 != 0) goto L1b2
        L1a4:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r7.updateRememberedValue(r5)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r7.apply(r4, r3)
        L1b2:
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r1, r3)
            r1 = -384862393(0xffffffffe90f7747, float:-1.0839979E25)
            java.lang.String r3 = "C87@4365L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r3)
            androidx.compose.foundation.layout.ColumnScopeInstance r1 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r1 = (androidx.compose.foundation.layout.ColumnScope) r1
            r1 = 556336155(0x2129041b, float:5.726486E-19)
            java.lang.String r3 = "C720@32122L31,721@32162L514:DateRangePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r3)
            int r1 = r6 >> 27
            r1 = r1 & 14
            int r3 = r6 >> 12
            r3 = r3 & 112(0x70, float:1.57E-43)
            r1 = r1 | r3
            androidx.compose.material3.DatePickerKt.WeekDays(r15, r2, r13, r1)
            int r1 = r6 << 3
            r1 = r1 & 1008(0x3f0, float:1.413E-42)
            r3 = r6 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r3
            r3 = 57344(0xe000, float:8.0356E-41)
            r3 = r3 & r6
            r1 = r1 | r3
            r3 = 458752(0x70000, float:6.42848E-40)
            r3 = r3 & r6
            r1 = r1 | r3
            r3 = 3670016(0x380000, float:5.142788E-39)
            r3 = r3 & r6
            r1 = r1 | r3
            r3 = 29360128(0x1c00000, float:7.052966E-38)
            r3 = r3 & r6
            r1 = r1 | r3
            r3 = 234881024(0xe000000, float:1.5777218E-30)
            r3 = r3 & r6
            r1 = r1 | r3
            r3 = 1879048192(0x70000000, float:1.5845633E29)
            r3 = r3 & r6
            r16 = r1 | r3
            r5 = r0
            r6 = r17
            r7 = r18
            r8 = r21
            r9 = r22
            r10 = r23
            r11 = r24
            r12 = r25
            r0 = r13
            r13 = r26
            r14 = r27
            r15 = r0
            VerticalMonthsList(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            r0.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L22f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L22f:
            androidx.compose.runtime.ScopeUpdateScope r13 = r0.endRestartGroup()
            if (r13 == 0) goto L256
            androidx.compose.material3.DateRangePickerKt$DateRangePickerContent$2 r14 = new androidx.compose.material3.DateRangePickerKt$DateRangePickerContent$2
            r0 = r14
            r1 = r17
            r2 = r18
            r3 = r19
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r26
            r11 = r27
            r12 = r29
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L256:
            return
    }

    /* renamed from: DateRangePickerState-HVP43zI  reason: not valid java name */
    public static final androidx.compose.material3.DateRangePickerState m1722DateRangePickerStateHVP43zI(java.util.Locale r10, java.lang.Long r11, java.lang.Long r12, java.lang.Long r13, kotlin.ranges.IntRange r14, int r15, androidx.compose.material3.SelectableDates r16) {
            androidx.compose.material3.DateRangePickerStateImpl r9 = new androidx.compose.material3.DateRangePickerStateImpl
            r8 = 0
            r0 = r9
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.material3.DateRangePickerState r9 = (androidx.compose.material3.DateRangePickerState) r9
            return r9
    }

    /* renamed from: DateRangePickerState-HVP43zI$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.DateRangePickerState m1723DateRangePickerStateHVP43zI$default(java.util.Locale r1, java.lang.Long r2, java.lang.Long r3, java.lang.Long r4, kotlin.ranges.IntRange r5, int r6, androidx.compose.material3.SelectableDates r7, int r8, java.lang.Object r9) {
            r9 = r8 & 2
            r0 = 0
            if (r9 == 0) goto L6
            r2 = r0
        L6:
            r9 = r8 & 4
            if (r9 == 0) goto Lb
            r3 = r0
        Lb:
            r9 = r8 & 8
            if (r9 == 0) goto L10
            r4 = r2
        L10:
            r9 = r8 & 16
            if (r9 == 0) goto L1a
            androidx.compose.material3.DatePickerDefaults r5 = androidx.compose.material3.DatePickerDefaults.INSTANCE
            kotlin.ranges.IntRange r5 = r5.getYearRange()
        L1a:
            r9 = r8 & 32
            if (r9 == 0) goto L24
            androidx.compose.material3.DisplayMode$Companion r6 = androidx.compose.material3.DisplayMode.Companion
            int r6 = r6.m1749getPickerjFl4v0()
        L24:
            r8 = r8 & 64
            if (r8 == 0) goto L2e
            androidx.compose.material3.DatePickerDefaults r7 = androidx.compose.material3.DatePickerDefaults.INSTANCE
            androidx.compose.material3.SelectableDates r7 = r7.getAllDates()
        L2e:
            androidx.compose.material3.DateRangePickerState r1 = m1722DateRangePickerStateHVP43zI(r1, r2, r3, r4, r5, r6, r7)
            return r1
    }

    /* renamed from: SwitchableDateEntryContent-RN-2D1Q  reason: not valid java name */
    private static final void m1724SwitchableDateEntryContentRN2D1Q(java.lang.Long r20, java.lang.Long r21, long r22, int r24, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.Long, kotlin.Unit> r25, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r26, androidx.compose.material3.internal.CalendarModel r27, kotlin.ranges.IntRange r28, androidx.compose.material3.DatePickerFormatter r29, androidx.compose.material3.SelectableDates r30, androidx.compose.material3.DatePickerColors r31, androidx.compose.runtime.Composer r32, int r33, int r34) {
            r12 = r29
            r13 = r33
            r0 = -532789335(0xffffffffe03e47a9, float:-5.4844454E19)
            r1 = r32
            androidx.compose.runtime.Composer r14 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(SwitchableDateEntryContent)P(9,8,4,3:c#material3.DisplayMode,5,6!1,10,2,7)672@30082L1249,664@29854L1477:DateRangePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r1)
            r1 = r13 & 6
            r2 = 4
            r15 = r20
            if (r1 != 0) goto L24
            boolean r1 = r14.changed(r15)
            if (r1 == 0) goto L21
            r1 = r2
            goto L22
        L21:
            r1 = 2
        L22:
            r1 = r1 | r13
            goto L25
        L24:
            r1 = r13
        L25:
            r4 = r13 & 48
            r11 = r21
            if (r4 != 0) goto L37
            boolean r4 = r14.changed(r11)
            if (r4 == 0) goto L34
            r4 = 32
            goto L36
        L34:
            r4 = 16
        L36:
            r1 = r1 | r4
        L37:
            r4 = r13 & 384(0x180, float:5.38E-43)
            r9 = r22
            if (r4 != 0) goto L49
            boolean r4 = r14.changed(r9)
            if (r4 == 0) goto L46
            r4 = 256(0x100, float:3.59E-43)
            goto L48
        L46:
            r4 = 128(0x80, float:1.8E-43)
        L48:
            r1 = r1 | r4
        L49:
            r4 = r13 & 3072(0xc00, float:4.305E-42)
            r8 = r24
            if (r4 != 0) goto L5b
            boolean r4 = r14.changed(r8)
            if (r4 == 0) goto L58
            r4 = 2048(0x800, float:2.87E-42)
            goto L5a
        L58:
            r4 = 1024(0x400, float:1.435E-42)
        L5a:
            r1 = r1 | r4
        L5b:
            r4 = r13 & 24576(0x6000, float:3.4438E-41)
            r7 = r25
            if (r4 != 0) goto L6d
            boolean r4 = r14.changedInstance(r7)
            if (r4 == 0) goto L6a
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L6c
        L6a:
            r4 = 8192(0x2000, float:1.148E-41)
        L6c:
            r1 = r1 | r4
        L6d:
            r4 = 196608(0x30000, float:2.75506E-40)
            r4 = r4 & r13
            r6 = r26
            if (r4 != 0) goto L80
            boolean r4 = r14.changedInstance(r6)
            if (r4 == 0) goto L7d
            r4 = 131072(0x20000, float:1.83671E-40)
            goto L7f
        L7d:
            r4 = 65536(0x10000, float:9.1835E-41)
        L7f:
            r1 = r1 | r4
        L80:
            r4 = 1572864(0x180000, float:2.204052E-39)
            r4 = r4 & r13
            r5 = r27
            if (r4 != 0) goto L93
            boolean r4 = r14.changedInstance(r5)
            if (r4 == 0) goto L90
            r4 = 1048576(0x100000, float:1.469368E-39)
            goto L92
        L90:
            r4 = 524288(0x80000, float:7.34684E-40)
        L92:
            r1 = r1 | r4
        L93:
            r4 = 12582912(0xc00000, float:1.7632415E-38)
            r4 = r4 & r13
            if (r4 != 0) goto La8
            r4 = r28
            boolean r16 = r14.changedInstance(r4)
            if (r16 == 0) goto La3
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto La5
        La3:
            r16 = 4194304(0x400000, float:5.877472E-39)
        La5:
            r1 = r1 | r16
            goto Laa
        La8:
            r4 = r28
        Laa:
            r16 = 100663296(0x6000000, float:2.4074124E-35)
            r16 = r13 & r16
            if (r16 != 0) goto Lc8
            r16 = 134217728(0x8000000, float:3.85186E-34)
            r16 = r13 & r16
            if (r16 != 0) goto Lbb
            boolean r16 = r14.changed(r12)
            goto Lbf
        Lbb:
            boolean r16 = r14.changedInstance(r12)
        Lbf:
            if (r16 == 0) goto Lc4
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc6
        Lc4:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        Lc6:
            r1 = r1 | r16
        Lc8:
            r16 = 805306368(0x30000000, float:4.656613E-10)
            r16 = r13 & r16
            r0 = r30
            if (r16 != 0) goto Ldd
            boolean r17 = r14.changed(r0)
            if (r17 == 0) goto Ld9
            r17 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ldb
        Ld9:
            r17 = 268435456(0x10000000, float:2.524355E-29)
        Ldb:
            r1 = r1 | r17
        Ldd:
            r17 = r34 & 6
            r3 = r31
            if (r17 != 0) goto Lee
            boolean r17 = r14.changed(r3)
            if (r17 == 0) goto Lea
            goto Leb
        Lea:
            r2 = 2
        Leb:
            r2 = r34 | r2
            goto Lf0
        Lee:
            r2 = r34
        Lf0:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r1 & r17
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r3) goto L10b
            r0 = r2 & 3
            r3 = 2
            if (r0 != r3) goto L10b
            boolean r0 = r14.getSkipping()
            if (r0 != 0) goto L106
            goto L10b
        L106:
            r14.skipToGroupEnd()
            goto L17e
        L10b:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L119
            java.lang.String r0 = "androidx.compose.material3.SwitchableDateEntryContent (DateRangePicker.kt:661)"
            r3 = -532789335(0xffffffffe03e47a9, float:-5.4844454E19)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r2, r0)
        L119:
            r0 = 7
            r2 = 0
            r3 = 0
            androidx.compose.animation.core.SpringSpec r0 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r2, r2, r3, r0, r3)
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            androidx.compose.material3.DateRangePickerKt$SwitchableDateEntryContent$1 r16 = androidx.compose.material3.DateRangePickerKt$SwitchableDateEntryContent$1.INSTANCE
            r3 = r16
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r16 = r1
            r1 = 0
            r12 = 1
            r4 = 0
            androidx.compose.ui.Modifier r17 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r2, r1, r3, r12, r4)
            androidx.compose.material3.DisplayMode r18 = androidx.compose.material3.DisplayMode.m1741boximpl(r24)
            r19 = r0
            androidx.compose.animation.core.FiniteAnimationSpec r19 = (androidx.compose.animation.core.FiniteAnimationSpec) r19
            androidx.compose.material3.DateRangePickerKt$SwitchableDateEntryContent$2 r3 = new androidx.compose.material3.DateRangePickerKt$SwitchableDateEntryContent$2
            r0 = r3
            r1 = r20
            r2 = r21
            r13 = r3
            r3 = r22
            r5 = r25
            r6 = r26
            r7 = r27
            r8 = r28
            r9 = r29
            r10 = r30
            r11 = r31
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r11)
            r0 = 54
            r1 = -1026642619(0xffffffffc2cead45, float:-103.33842)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r12, r13, r14, r0)
            r5 = r0
            kotlin.jvm.functions.Function3 r5 = (kotlin.jvm.functions.Function3) r5
            int r0 = r16 >> 9
            r0 = r0 & 14
            r7 = r0 | 24960(0x6180, float:3.4976E-41)
            r8 = 8
            r4 = 0
            r1 = r18
            r2 = r17
            r3 = r19
            r6 = r14
            androidx.compose.animation.CrossfadeKt.Crossfade(r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L17e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L17e:
            androidx.compose.runtime.ScopeUpdateScope r14 = r14.endRestartGroup()
            if (r14 == 0) goto L1ad
            androidx.compose.material3.DateRangePickerKt$SwitchableDateEntryContent$3 r16 = new androidx.compose.material3.DateRangePickerKt$SwitchableDateEntryContent$3
            r0 = r16
            r1 = r20
            r2 = r21
            r3 = r22
            r5 = r24
            r6 = r25
            r7 = r26
            r8 = r27
            r9 = r28
            r10 = r29
            r11 = r30
            r12 = r31
            r13 = r33
            r15 = r14
            r14 = r34
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r15.updateScope(r0)
        L1ad:
            return
    }

    private static final void VerticalMonthsList(androidx.compose.foundation.lazy.LazyListState r23, java.lang.Long r24, java.lang.Long r25, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.Long, kotlin.Unit> r26, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r27, androidx.compose.material3.internal.CalendarModel r28, kotlin.ranges.IntRange r29, androidx.compose.material3.DatePickerFormatter r30, androidx.compose.material3.SelectableDates r31, androidx.compose.material3.DatePickerColors r32, androidx.compose.runtime.Composer r33, int r34) {
            r12 = r23
            r13 = r28
            r14 = r29
            r15 = r30
            r11 = r34
            r0 = 1257365001(0x4af1de09, float:7925508.5)
            r1 = r33
            androidx.compose.runtime.Composer r10 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(VerticalMonthsList)P(3,8,7,4,5!1,9,2,6)756@33410L158,762@33630L5,762@33637L3748,762@33573L3812,839@37420L228,839@37390L258:DateRangePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r11 & 6
            if (r1 != 0) goto L27
            boolean r1 = r10.changed(r12)
            if (r1 == 0) goto L24
            r1 = 4
            goto L25
        L24:
            r1 = 2
        L25:
            r1 = r1 | r11
            goto L28
        L27:
            r1 = r11
        L28:
            r2 = r11 & 48
            r8 = r24
            if (r2 != 0) goto L3a
            boolean r2 = r10.changed(r8)
            if (r2 == 0) goto L37
            r2 = 32
            goto L39
        L37:
            r2 = 16
        L39:
            r1 = r1 | r2
        L3a:
            r2 = r11 & 384(0x180, float:5.38E-43)
            r7 = r25
            if (r2 != 0) goto L4c
            boolean r2 = r10.changed(r7)
            if (r2 == 0) goto L49
            r2 = 256(0x100, float:3.59E-43)
            goto L4b
        L49:
            r2 = 128(0x80, float:1.8E-43)
        L4b:
            r1 = r1 | r2
        L4c:
            r2 = r11 & 3072(0xc00, float:4.305E-42)
            r6 = r26
            if (r2 != 0) goto L5e
            boolean r2 = r10.changedInstance(r6)
            if (r2 == 0) goto L5b
            r2 = 2048(0x800, float:2.87E-42)
            goto L5d
        L5b:
            r2 = 1024(0x400, float:1.435E-42)
        L5d:
            r1 = r1 | r2
        L5e:
            r2 = r11 & 24576(0x6000, float:3.4438E-41)
            r4 = r27
            if (r2 != 0) goto L70
            boolean r2 = r10.changedInstance(r4)
            if (r2 == 0) goto L6d
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L6f
        L6d:
            r2 = 8192(0x2000, float:1.148E-41)
        L6f:
            r1 = r1 | r2
        L70:
            r2 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 & r11
            if (r2 != 0) goto L81
            boolean r2 = r10.changedInstance(r13)
            if (r2 == 0) goto L7e
            r2 = 131072(0x20000, float:1.83671E-40)
            goto L80
        L7e:
            r2 = 65536(0x10000, float:9.1835E-41)
        L80:
            r1 = r1 | r2
        L81:
            r2 = 1572864(0x180000, float:2.204052E-39)
            r2 = r2 & r11
            if (r2 != 0) goto L92
            boolean r2 = r10.changedInstance(r14)
            if (r2 == 0) goto L8f
            r2 = 1048576(0x100000, float:1.469368E-39)
            goto L91
        L8f:
            r2 = 524288(0x80000, float:7.34684E-40)
        L91:
            r1 = r1 | r2
        L92:
            r2 = 12582912(0xc00000, float:1.7632415E-38)
            r2 = r2 & r11
            if (r2 != 0) goto Lad
            r2 = 16777216(0x1000000, float:2.3509887E-38)
            r2 = r2 & r11
            if (r2 != 0) goto La1
            boolean r2 = r10.changed(r15)
            goto La5
        La1:
            boolean r2 = r10.changedInstance(r15)
        La5:
            if (r2 == 0) goto Laa
            r2 = 8388608(0x800000, float:1.1754944E-38)
            goto Lac
        Laa:
            r2 = 4194304(0x400000, float:5.877472E-39)
        Lac:
            r1 = r1 | r2
        Lad:
            r2 = 100663296(0x6000000, float:2.4074124E-35)
            r2 = r2 & r11
            r3 = r31
            if (r2 != 0) goto Lc0
            boolean r2 = r10.changed(r3)
            if (r2 == 0) goto Lbd
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lbf
        Lbd:
            r2 = 33554432(0x2000000, float:9.403955E-38)
        Lbf:
            r1 = r1 | r2
        Lc0:
            r2 = 805306368(0x30000000, float:4.656613E-10)
            r2 = r2 & r11
            if (r2 != 0) goto Ld5
            r2 = r32
            boolean r16 = r10.changed(r2)
            if (r16 == 0) goto Ld0
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ld2
        Ld0:
            r16 = 268435456(0x10000000, float:2.524355E-29)
        Ld2:
            r1 = r1 | r16
            goto Ld7
        Ld5:
            r2 = r32
        Ld7:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r5 = r1 & r16
            r9 = 306783378(0x12492492, float:6.3469493E-28)
            if (r5 != r9) goto Lef
            boolean r5 = r10.getSkipping()
            if (r5 != 0) goto Le8
            goto Lef
        Le8:
            r10.skipToGroupEnd()
            r0 = r10
            r2 = r12
            goto L1ce
        Lef:
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto Lfb
            r5 = -1
            java.lang.String r9 = "androidx.compose.material3.VerticalMonthsList (DateRangePicker.kt:753)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r5, r9)
        Lfb:
            androidx.compose.material3.internal.CalendarDate r17 = r28.getToday()
            r0 = -2140165432(0xffffffff806faac8, float:-1.0255005E-38)
            java.lang.String r9 = "CC(remember):DateRangePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r0, r9)
            boolean r0 = r10.changed(r14)
            java.lang.Object r5 = r10.rememberedValue()
            r15 = 1
            if (r0 != 0) goto L11a
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r5 != r0) goto L125
        L11a:
            int r0 = r29.getFirst()
            androidx.compose.material3.internal.CalendarMonth r5 = r13.getMonth(r0, r15)
            r10.updateRememberedValue(r5)
        L125:
            r18 = r5
            androidx.compose.material3.internal.CalendarMonth r18 = (androidx.compose.material3.internal.CalendarMonth) r18
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.material3.tokens.DatePickerModalTokens r0 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r0 = r0.getDateLabelTextFont()
            r5 = 6
            androidx.compose.ui.text.TextStyle r5 = androidx.compose.material3.TypographyKt.getValue(r0, r10, r5)
            androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1 r0 = new androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1
            r19 = r0
            r20 = r1
            r1 = r24
            r2 = r25
            r3 = r26
            r4 = r23
            r21 = r5
            r5 = r29
            r6 = r28
            r7 = r18
            r8 = r30
            r22 = r9
            r9 = r32
            r12 = r10
            r10 = r17
            r11 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r0 = 54
            r1 = 1090773432(0x4103e1b8, float:8.242607)
            r2 = r19
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r15, r2, r12, r0)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = 48
            r2 = r21
            androidx.compose.material3.TextKt.ProvideTextStyle(r2, r0, r12, r1)
            r0 = -2140037042(0xffffffff8071a04e, float:-1.0434918E-38)
            r1 = r22
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r1)
            r6 = r20 & 14
            r0 = 0
            r1 = 4
            if (r6 != r1) goto L17f
            r1 = r15
            goto L180
        L17f:
            r1 = r0
        L180:
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r20 & r2
            r3 = 16384(0x4000, float:2.2959E-41)
            if (r2 != r3) goto L18a
            goto L18b
        L18a:
            r15 = r0
        L18b:
            r0 = r1 | r15
            boolean r1 = r12.changedInstance(r13)
            r0 = r0 | r1
            boolean r1 = r12.changedInstance(r14)
            r0 = r0 | r1
            java.lang.Object r1 = r12.rememberedValue()
            if (r0 != 0) goto L1a5
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L1ba
        L1a5:
            androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$2$1 r7 = new androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$2$1
            r5 = 0
            r0 = r7
            r1 = r23
            r2 = r27
            r3 = r28
            r4 = r29
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = r7
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r12.updateRememberedValue(r1)
        L1ba:
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r2 = r23
            r0 = r12
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r2, r1, r0, r6)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L1ce
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1ce:
            androidx.compose.runtime.ScopeUpdateScope r12 = r0.endRestartGroup()
            if (r12 == 0) goto L1f5
            androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$3 r15 = new androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$3
            r0 = r15
            r1 = r23
            r2 = r24
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            r7 = r29
            r8 = r30
            r9 = r31
            r10 = r32
            r11 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15
            r12.updateScope(r15)
        L1f5:
            return
    }

    public static final /* synthetic */ void access$DateRangePickerContent(java.lang.Long r0, java.lang.Long r1, long r2, kotlin.jvm.functions.Function2 r4, kotlin.jvm.functions.Function1 r5, androidx.compose.material3.internal.CalendarModel r6, kotlin.ranges.IntRange r7, androidx.compose.material3.DatePickerFormatter r8, androidx.compose.material3.SelectableDates r9, androidx.compose.material3.DatePickerColors r10, androidx.compose.runtime.Composer r11, int r12) {
            DateRangePickerContent(r0, r1, r2, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    /* renamed from: access$SwitchableDateEntryContent-RN-2D1Q  reason: not valid java name */
    public static final /* synthetic */ void m1725access$SwitchableDateEntryContentRN2D1Q(java.lang.Long r0, java.lang.Long r1, long r2, int r4, kotlin.jvm.functions.Function2 r5, kotlin.jvm.functions.Function1 r6, androidx.compose.material3.internal.CalendarModel r7, kotlin.ranges.IntRange r8, androidx.compose.material3.DatePickerFormatter r9, androidx.compose.material3.SelectableDates r10, androidx.compose.material3.DatePickerColors r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            m1724SwitchableDateEntryContentRN2D1Q(r0, r1, r2, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
    }

    public static final /* synthetic */ void access$VerticalMonthsList(androidx.compose.foundation.lazy.LazyListState r0, java.lang.Long r1, java.lang.Long r2, kotlin.jvm.functions.Function2 r3, kotlin.jvm.functions.Function1 r4, androidx.compose.material3.internal.CalendarModel r5, kotlin.ranges.IntRange r6, androidx.compose.material3.DatePickerFormatter r7, androidx.compose.material3.SelectableDates r8, androidx.compose.material3.DatePickerColors r9, androidx.compose.runtime.Composer r10, int r11) {
            VerticalMonthsList(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
    }

    public static final /* synthetic */ java.util.List access$customScrollActions(androidx.compose.foundation.lazy.LazyListState r0, kotlinx.coroutines.CoroutineScope r1, java.lang.String r2, java.lang.String r3) {
            java.util.List r0 = customScrollActions(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.layout.PaddingValues access$getDateRangePickerHeadlinePadding$p() {
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.material3.DateRangePickerKt.DateRangePickerHeadlinePadding
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.layout.PaddingValues access$getDateRangePickerTitlePadding$p() {
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.material3.DateRangePickerKt.DateRangePickerTitlePadding
            return r0
    }

    public static final /* synthetic */ void access$updateDateSelection(long r0, java.lang.Long r2, java.lang.Long r3, kotlin.jvm.functions.Function2 r4) {
            updateDateSelection(r0, r2, r3, r4)
            return
    }

    private static final java.util.List<androidx.compose.ui.semantics.CustomAccessibilityAction> customScrollActions(androidx.compose.foundation.lazy.LazyListState r2, kotlinx.coroutines.CoroutineScope r3, java.lang.String r4, java.lang.String r5) {
            androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollUpAction$1 r0 = new androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollUpAction$1
            r0.<init>(r2, r3)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollDownAction$1 r1 = new androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollDownAction$1
            r1.<init>(r2, r3)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r2 = 2
            androidx.compose.ui.semantics.CustomAccessibilityAction[] r2 = new androidx.compose.ui.semantics.CustomAccessibilityAction[r2]
            androidx.compose.ui.semantics.CustomAccessibilityAction r3 = new androidx.compose.ui.semantics.CustomAccessibilityAction
            r3.<init>(r4, r0)
            r4 = 0
            r2[r4] = r3
            androidx.compose.ui.semantics.CustomAccessibilityAction r3 = new androidx.compose.ui.semantics.CustomAccessibilityAction
            r3.<init>(r5, r1)
            r4 = 1
            r2[r4] = r3
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r2)
            return r2
    }

    /* renamed from: drawRangeBackground-mxwnekA  reason: not valid java name */
    public static final void m1726drawRangeBackgroundmxwnekA(androidx.compose.ui.graphics.drawscope.ContentDrawScope r27, androidx.compose.material3.SelectedRangeInfo r28, long r29) {
            r0 = r27
            float r1 = androidx.compose.material3.DatePickerKt.getRecommendedSizeForAccessibility()
            float r1 = r0.mo373toPx0680j_4(r1)
            float r2 = androidx.compose.material3.DatePickerKt.getRecommendedSizeForAccessibility()
            float r2 = r0.mo373toPx0680j_4(r2)
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            float r3 = r3.m2824getDateStateLayerHeightD9Ej5fM()
            float r3 = r0.mo373toPx0680j_4(r3)
            float r4 = r2 - r3
            r5 = 2
            float r5 = (float) r5
            float r4 = r4 / r5
            long r6 = r27.mo4396getSizeNHjbRc()
            float r6 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r6)
            r7 = 7
            float r7 = (float) r7
            float r8 = r7 * r1
            float r6 = r6 - r8
            float r6 = r6 / r7
            long r7 = r28.m2151getGridStartCoordinatesnOccac()
            int r9 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r7)
            int r7 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r7)
            long r10 = r28.m2150getGridEndCoordinatesnOccac()
            int r8 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r10)
            int r10 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r10)
            float r9 = (float) r9
            float r11 = r1 + r6
            float r9 = r9 * r11
            boolean r12 = r28.getFirstIsSelectionStart()
            r13 = 0
            if (r12 == 0) goto L55
            float r12 = r1 / r5
            goto L56
        L55:
            r12 = r13
        L56:
            float r9 = r9 + r12
            float r6 = r6 / r5
            float r9 = r9 + r6
            float r12 = (float) r7
            float r12 = r12 * r2
            float r12 = r12 + r4
            float r8 = (float) r8
            float r8 = r8 * r11
            boolean r11 = r28.getLastIsSelectionEnd()
            if (r11 == 0) goto L65
            float r1 = r1 / r5
        L65:
            float r8 = r8 + r1
            float r8 = r8 + r6
            float r1 = (float) r10
            float r1 = r1 * r2
            float r1 = r1 + r4
            androidx.compose.ui.unit.LayoutDirection r4 = r27.getLayoutDirection()
            androidx.compose.ui.unit.LayoutDirection r5 = androidx.compose.ui.unit.LayoutDirection.Rtl
            r6 = 1
            if (r4 != r5) goto L75
            r4 = r6
            goto L76
        L75:
            r4 = 0
        L76:
            if (r4 == 0) goto L8c
            long r14 = r27.mo4396getSizeNHjbRc()
            float r5 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r14)
            float r9 = r5 - r9
            long r14 = r27.mo4396getSizeNHjbRc()
            float r5 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r14)
            float r8 = r5 - r8
        L8c:
            r5 = r0
            androidx.compose.ui.graphics.drawscope.DrawScope r5 = (androidx.compose.ui.graphics.drawscope.DrawScope) r5
            long r17 = androidx.compose.ui.geometry.OffsetKt.Offset(r9, r12)
            if (r7 != r10) goto L98
            float r9 = r8 - r9
            goto La6
        L98:
            if (r4 == 0) goto L9c
            float r9 = -r9
            goto La6
        L9c:
            long r14 = r27.mo4396getSizeNHjbRc()
            float r11 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r14)
            float r9 = r11 - r9
        La6:
            long r19 = androidx.compose.ui.geometry.SizeKt.Size(r9, r3)
            r25 = 120(0x78, float:1.68E-43)
            r26 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r14 = r5
            r15 = r29
            androidx.compose.ui.graphics.drawscope.DrawScope.m4390drawRectnJ9OG0$default(r14, r15, r17, r19, r21, r22, r23, r24, r25, r26)
            if (r7 == r10) goto L120
            int r10 = r10 - r7
            int r10 = r10 - r6
        Lc0:
            if (r10 <= 0) goto Lea
            float r6 = (float) r10
            float r6 = r6 * r2
            float r6 = r6 + r12
            long r17 = androidx.compose.ui.geometry.OffsetKt.Offset(r13, r6)
            long r6 = r27.mo4396getSizeNHjbRc()
            float r6 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r6)
            long r19 = androidx.compose.ui.geometry.SizeKt.Size(r6, r3)
            r25 = 120(0x78, float:1.68E-43)
            r26 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r14 = r5
            r15 = r29
            androidx.compose.ui.graphics.drawscope.DrawScope.m4390drawRectnJ9OG0$default(r14, r15, r17, r19, r21, r22, r23, r24, r25, r26)
            int r10 = r10 + (-1)
            goto Lc0
        Lea:
            androidx.compose.ui.unit.LayoutDirection r2 = r27.getLayoutDirection()
            androidx.compose.ui.unit.LayoutDirection r6 = androidx.compose.ui.unit.LayoutDirection.Ltr
            if (r2 != r6) goto Lf3
            goto Lfb
        Lf3:
            long r6 = r27.mo4396getSizeNHjbRc()
            float r13 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r6)
        Lfb:
            long r17 = androidx.compose.ui.geometry.OffsetKt.Offset(r13, r1)
            if (r4 == 0) goto L10a
            long r0 = r27.mo4396getSizeNHjbRc()
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r0)
            float r8 = r8 - r0
        L10a:
            long r19 = androidx.compose.ui.geometry.SizeKt.Size(r8, r3)
            r25 = 120(0x78, float:1.68E-43)
            r26 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r14 = r5
            r15 = r29
            androidx.compose.ui.graphics.drawscope.DrawScope.m4390drawRectnJ9OG0$default(r14, r15, r17, r19, r21, r22, r23, r24, r25, r26)
        L120:
            return
    }

    public static final androidx.compose.foundation.layout.PaddingValues getCalendarMonthSubheadPadding() {
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.material3.DateRangePickerKt.CalendarMonthSubheadPadding
            return r0
    }

    /* renamed from: rememberDateRangePickerState-IlFM19s  reason: not valid java name */
    public static final androidx.compose.material3.DateRangePickerState m1727rememberDateRangePickerStateIlFM19s(java.lang.Long r16, java.lang.Long r17, java.lang.Long r18, kotlin.ranges.IntRange r19, int r20, androidx.compose.material3.SelectableDates r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
            r7 = r22
            r0 = r23
            java.lang.String r1 = "C(rememberDateRangePickerState)P(3,2,1,5,0:c#material3.DisplayMode)262@11757L15,263@11866L435,263@11784L517:DateRangePicker.kt#uh7d8r"
            r2 = -2012087461(0xffffffff8811fb5b, float:-4.3929817E-34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r2, r1)
            r1 = r24 & 1
            r3 = 0
            if (r1 == 0) goto L13
            r9 = r3
            goto L15
        L13:
            r9 = r16
        L15:
            r1 = r24 & 2
            if (r1 == 0) goto L1b
            r10 = r3
            goto L1d
        L1b:
            r10 = r17
        L1d:
            r1 = r24 & 4
            if (r1 == 0) goto L23
            r11 = r9
            goto L25
        L23:
            r11 = r18
        L25:
            r1 = r24 & 8
            if (r1 == 0) goto L31
            androidx.compose.material3.DatePickerDefaults r1 = androidx.compose.material3.DatePickerDefaults.INSTANCE
            kotlin.ranges.IntRange r1 = r1.getYearRange()
            r12 = r1
            goto L33
        L31:
            r12 = r19
        L33:
            r1 = r24 & 16
            if (r1 == 0) goto L3f
            androidx.compose.material3.DisplayMode$Companion r1 = androidx.compose.material3.DisplayMode.Companion
            int r1 = r1.m1749getPickerjFl4v0()
            r13 = r1
            goto L41
        L3f:
            r13 = r20
        L41:
            r1 = 32
            r3 = r24 & 32
            if (r3 == 0) goto L4f
            androidx.compose.material3.DatePickerDefaults r3 = androidx.compose.material3.DatePickerDefaults.INSTANCE
            androidx.compose.material3.SelectableDates r3 = r3.getAllDates()
            r14 = r3
            goto L51
        L4f:
            r14 = r21
        L51:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L5d
            r3 = -1
            java.lang.String r4 = "androidx.compose.material3.rememberDateRangePickerState (DateRangePicker.kt:261)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r3, r4)
        L5d:
            r2 = 0
            java.util.Locale r15 = androidx.compose.material3.CalendarLocale_androidKt.defaultLocale(r7, r2)
            java.lang.Object[] r3 = new java.lang.Object[r2]
            androidx.compose.material3.DateRangePickerStateImpl$Companion r4 = androidx.compose.material3.DateRangePickerStateImpl.Companion
            androidx.compose.runtime.saveable.Saver r4 = r4.Saver(r14, r15)
            r5 = -250595241(0xfffffffff1103857, float:-7.141432E29)
            java.lang.String r6 = "CC(remember):DateRangePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r5, r6)
            r5 = r0 & 14
            r5 = r5 ^ 6
            r6 = 4
            r8 = 1
            if (r5 <= r6) goto L80
            boolean r5 = r7.changed(r9)
            if (r5 != 0) goto L84
        L80:
            r5 = r0 & 6
            if (r5 != r6) goto L86
        L84:
            r5 = r8
            goto L87
        L86:
            r5 = r2
        L87:
            r6 = r0 & 112(0x70, float:1.57E-43)
            r6 = r6 ^ 48
            if (r6 <= r1) goto L93
            boolean r6 = r7.changed(r10)
            if (r6 != 0) goto L97
        L93:
            r6 = r0 & 48
            if (r6 != r1) goto L99
        L97:
            r1 = r8
            goto L9a
        L99:
            r1 = r2
        L9a:
            r1 = r1 | r5
            r5 = r0 & 896(0x380, float:1.256E-42)
            r5 = r5 ^ 384(0x180, float:5.38E-43)
            r6 = 256(0x100, float:3.59E-43)
            if (r5 <= r6) goto La9
            boolean r5 = r7.changed(r11)
            if (r5 != 0) goto Lad
        La9:
            r5 = r0 & 384(0x180, float:5.38E-43)
            if (r5 != r6) goto Laf
        Lad:
            r5 = r8
            goto Lb0
        Laf:
            r5 = r2
        Lb0:
            r1 = r1 | r5
            boolean r5 = r7.changedInstance(r12)
            r1 = r1 | r5
            r5 = 57344(0xe000, float:8.0356E-41)
            r5 = r5 & r0
            r5 = r5 ^ 24576(0x6000, float:3.4438E-41)
            r6 = 16384(0x4000, float:2.2959E-41)
            if (r5 <= r6) goto Lc6
            boolean r5 = r7.changed(r13)
            if (r5 != 0) goto Lca
        Lc6:
            r5 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r5 != r6) goto Lcc
        Lca:
            r5 = r8
            goto Lcd
        Lcc:
            r5 = r2
        Lcd:
            r1 = r1 | r5
            r5 = 458752(0x70000, float:6.42848E-40)
            r5 = r5 & r0
            r6 = 196608(0x30000, float:2.75506E-40)
            r5 = r5 ^ r6
            r2 = 131072(0x20000, float:1.83671E-40)
            if (r5 <= r2) goto Lde
            boolean r5 = r7.changed(r14)
            if (r5 != 0) goto Le1
        Lde:
            r0 = r0 & r6
            if (r0 != r2) goto Le3
        Le1:
            r2 = r8
            goto Le4
        Le3:
            r2 = 0
        Le4:
            r0 = r1 | r2
            boolean r1 = r7.changedInstance(r15)
            r0 = r0 | r1
            java.lang.Object r1 = r22.rememberedValue()
            if (r0 != 0) goto Lf9
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L105
        Lf9:
            androidx.compose.material3.DateRangePickerKt$rememberDateRangePickerState$1$1 r0 = new androidx.compose.material3.DateRangePickerKt$rememberDateRangePickerState$1$1
            r8 = r0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            r1 = r0
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r7.updateRememberedValue(r1)
        L105:
            r5 = r1
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r22)
            r6 = 0
            r8 = 4
            r2 = 0
            r0 = r3
            r1 = r4
            r3 = r5
            r4 = r22
            r5 = r6
            r6 = r8
            java.lang.Object r0 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r0, r1, r2, r3, r4, r5, r6)
            androidx.compose.material3.DateRangePickerStateImpl r0 = (androidx.compose.material3.DateRangePickerStateImpl) r0
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L124
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L124:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r22)
            androidx.compose.material3.DateRangePickerState r0 = (androidx.compose.material3.DateRangePickerState) r0
            return r0
    }

    private static final void updateDateSelection(long r3, java.lang.Long r5, java.lang.Long r6, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.Long, kotlin.Unit> r7) {
            r0 = 0
            if (r5 != 0) goto L5
            if (r6 == 0) goto L9
        L5:
            if (r5 == 0) goto L11
            if (r6 == 0) goto L11
        L9:
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r7.invoke(r3, r0)
            goto L2a
        L11:
            if (r5 == 0) goto L23
            long r1 = r5.longValue()
            int r6 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r6 < 0) goto L23
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r7.invoke(r5, r3)
            goto L2a
        L23:
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r7.invoke(r3, r0)
        L2a:
            return
    }
}
