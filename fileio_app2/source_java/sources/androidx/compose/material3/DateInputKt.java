package androidx.compose.material3;
/* compiled from: DateInput.kt */
@kotlin.Metadata(d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001ad\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2#\u0010\u000b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0001¢\u0006\u0002\u0010\u001a\u001a\u0098\u0001\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\n2\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0013\u0010\u001f\u001a\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010 ¢\u0006\u0002\b!2\u0013\u0010\"\u001a\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010 ¢\u0006\u0002\b!2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\n\u0010)\u001a\u00060*j\u0002`+2\u0006\u0010\u0018\u001a\u00020\u0019H\u0001ø\u0001\u0000¢\u0006\u0004\b,\u0010-\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006.²\u0006\n\u0010/\u001a\u000200X\u008a\u008e\u0002"}, d2 = {"InputTextFieldPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "getInputTextFieldPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "InputTextNonErroneousBottomPadding", "Landroidx/compose/ui/unit/Dp;", "F", "DateInputContent", "", "selectedDateMillis", "", "onDateSelectionChange", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "dateInMillis", "calendarModel", "Landroidx/compose/material3/internal/CalendarModel;", "yearRange", "Lkotlin/ranges/IntRange;", "dateFormatter", "Landroidx/compose/material3/DatePickerFormatter;", "selectableDates", "Landroidx/compose/material3/SelectableDates;", "colors", "Landroidx/compose/material3/DatePickerColors;", "(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "DateInputTextField", "modifier", "Landroidx/compose/ui/Modifier;", "initialDateMillis", "label", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "placeholder", "inputIdentifier", "Landroidx/compose/material3/InputIdentifier;", "dateInputValidator", "Landroidx/compose/material3/DateInputValidator;", "dateInputFormat", "Landroidx/compose/material3/internal/DateInputFormat;", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "DateInputTextField-tQNruF0", "(Landroidx/compose/ui/Modifier;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILandroidx/compose/material3/DateInputValidator;Landroidx/compose/material3/internal/DateInputFormat;Ljava/util/Locale;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;II)V", "material3_release", "text", "Landroidx/compose/ui/text/input/TextFieldValue;"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DateInputKt {
    private static final androidx.compose.foundation.layout.PaddingValues InputTextFieldPadding = null;
    private static final float InputTextNonErroneousBottomPadding = 0.0f;

    static {
            r0 = 24
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r0 = 10
            float r0 = (float) r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r5 = 8
            r6 = 0
            r4 = 0
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.foundation.layout.PaddingKt.m678PaddingValuesa9UjIt4$default(r1, r2, r3, r4, r5, r6)
            androidx.compose.material3.DateInputKt.InputTextFieldPadding = r0
            r0 = 16
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.DateInputKt.InputTextNonErroneousBottomPadding = r0
            return
    }

    public static final void DateInputContent(java.lang.Long r28, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r29, androidx.compose.material3.internal.CalendarModel r30, kotlin.ranges.IntRange r31, androidx.compose.material3.DatePickerFormatter r32, androidx.compose.material3.SelectableDates r33, androidx.compose.material3.DatePickerColors r34, androidx.compose.runtime.Composer r35, int r36) {
            r14 = r28
            r15 = r30
            r13 = r32
            r12 = r36
            r0 = 643325609(0x26585ea9, float:7.506834E-16)
            r1 = r35
            androidx.compose.runtime.Composer r11 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(DateInputContent)P(5,3!1,6,2,4)62@2605L15,64@2655L75,65@2758L45,66@2838L44,67@2916L45,69@2999L551,82@3639L42,86@3836L164,92@4024L62,83@3686L901:DateInput.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r12 & 6
            if (r1 != 0) goto L25
            boolean r1 = r11.changed(r14)
            if (r1 == 0) goto L22
            r1 = 4
            goto L23
        L22:
            r1 = 2
        L23:
            r1 = r1 | r12
            goto L26
        L25:
            r1 = r12
        L26:
            r2 = r12 & 48
            r10 = r29
            if (r2 != 0) goto L38
            boolean r2 = r11.changedInstance(r10)
            if (r2 == 0) goto L35
            r2 = 32
            goto L37
        L35:
            r2 = 16
        L37:
            r1 = r1 | r2
        L38:
            r2 = r12 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L48
            boolean r2 = r11.changedInstance(r15)
            if (r2 == 0) goto L45
            r2 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r2 = 128(0x80, float:1.8E-43)
        L47:
            r1 = r1 | r2
        L48:
            r2 = r12 & 3072(0xc00, float:4.305E-42)
            r9 = r31
            if (r2 != 0) goto L5a
            boolean r2 = r11.changedInstance(r9)
            if (r2 == 0) goto L57
            r2 = 2048(0x800, float:2.87E-42)
            goto L59
        L57:
            r2 = 1024(0x400, float:1.435E-42)
        L59:
            r1 = r1 | r2
        L5a:
            r2 = r12 & 24576(0x6000, float:3.4438E-41)
            r3 = 16384(0x4000, float:2.2959E-41)
            r4 = 32768(0x8000, float:4.5918E-41)
            if (r2 != 0) goto L77
            r2 = r12 & r4
            if (r2 != 0) goto L6c
            boolean r2 = r11.changed(r13)
            goto L70
        L6c:
            boolean r2 = r11.changedInstance(r13)
        L70:
            if (r2 == 0) goto L74
            r2 = r3
            goto L76
        L74:
            r2 = 8192(0x2000, float:1.148E-41)
        L76:
            r1 = r1 | r2
        L77:
            r2 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 & r12
            r8 = r33
            if (r2 != 0) goto L8a
            boolean r2 = r11.changed(r8)
            if (r2 == 0) goto L87
            r2 = 131072(0x20000, float:1.83671E-40)
            goto L89
        L87:
            r2 = 65536(0x10000, float:9.1835E-41)
        L89:
            r1 = r1 | r2
        L8a:
            r2 = 1572864(0x180000, float:2.204052E-39)
            r2 = r2 & r12
            r7 = r34
            if (r2 != 0) goto L9d
            boolean r2 = r11.changed(r7)
            if (r2 == 0) goto L9a
            r2 = 1048576(0x100000, float:1.469368E-39)
            goto L9c
        L9a:
            r2 = 524288(0x80000, float:7.34684E-40)
        L9c:
            r1 = r1 | r2
        L9d:
            r6 = r1
            r1 = 599187(0x92493, float:8.3964E-40)
            r1 = r1 & r6
            r2 = 599186(0x92492, float:8.39638E-40)
            if (r1 != r2) goto Lb5
            boolean r1 = r11.getSkipping()
            if (r1 != 0) goto Lae
            goto Lb5
        Lae:
            r11.skipToGroupEnd()
            r17 = r11
            goto L214
        Lb5:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lc1
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.DateInputContent (DateInput.kt:60)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r6, r1, r2)
        Lc1:
            r5 = 0
            java.util.Locale r2 = androidx.compose.material3.CalendarLocale_androidKt.defaultLocale(r11, r5)
            r0 = 1825155115(0x6cc9a82b, float:1.9503059E27)
            java.lang.String r1 = "CC(remember):DateInput.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r1)
            boolean r0 = r11.changed(r2)
            java.lang.Object r4 = r11.rememberedValue()
            if (r0 != 0) goto Le0
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r4 != r0) goto Le7
        Le0:
            androidx.compose.material3.internal.DateInputFormat r4 = r15.getDateInputFormat(r2)
            r11.updateRememberedValue(r4)
        Le7:
            androidx.compose.material3.internal.DateInputFormat r4 = (androidx.compose.material3.internal.DateInputFormat) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.material3.internal.Strings$Companion r0 = androidx.compose.material3.internal.Strings.Companion
            int r0 = androidx.compose.material3.R.string.m3c_date_input_invalid_for_pattern
            int r0 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r0)
            java.lang.String r16 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r0, r11, r5)
            androidx.compose.material3.internal.Strings$Companion r0 = androidx.compose.material3.internal.Strings.Companion
            int r0 = androidx.compose.material3.R.string.m3c_date_input_invalid_year_range
            int r0 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r0)
            java.lang.String r17 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r0, r11, r5)
            androidx.compose.material3.internal.Strings$Companion r0 = androidx.compose.material3.internal.Strings.Companion
            int r0 = androidx.compose.material3.R.string.m3c_date_input_invalid_not_allowed
            int r0 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r0)
            java.lang.String r18 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r0, r11, r5)
            r0 = 1825166599(0x6cc9d507, float:1.9520007E27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r1)
            boolean r0 = r11.changed(r4)
            r1 = 57344(0xe000, float:8.0356E-41)
            r1 = r1 & r6
            r12 = 1
            if (r1 == r3) goto L130
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r6
            if (r1 == 0) goto L12e
            boolean r1 = r11.changed(r13)
            if (r1 == 0) goto L12e
            goto L130
        L12e:
            r1 = r5
            goto L131
        L130:
            r1 = r12
        L131:
            r0 = r0 | r1
            java.lang.Object r1 = r11.rememberedValue()
            if (r0 != 0) goto L14a
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L141
            goto L14a
        L141:
            r24 = r2
            r26 = r4
            r16 = r6
            r13 = r12
            r12 = r11
            goto L184
        L14a:
            androidx.compose.material3.DateInputValidator r3 = new androidx.compose.material3.DateInputValidator
            r19 = 768(0x300, float:1.076E-42)
            r20 = 0
            java.lang.String r21 = ""
            r22 = 0
            r23 = 0
            r0 = r3
            r1 = r31
            r24 = r2
            r2 = r33
            r25 = r3
            r3 = r4
            r26 = r4
            r4 = r32
            r5 = r16
            r16 = r6
            r6 = r17
            r7 = r18
            r8 = r21
            r9 = r22
            r10 = r23
            r27 = r11
            r11 = r19
            r13 = r12
            r12 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r0 = r25
            r12 = r27
            r12.updateRememberedValue(r0)
            r1 = r0
        L184:
            r7 = r1
            androidx.compose.material3.DateInputValidator r7 = (androidx.compose.material3.DateInputValidator) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            java.lang.String r0 = r26.getPatternWithDelimiters()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toUpperCase(r1)
            java.lang.String r1 = "this as java.lang.String).toUpperCase(Locale.ROOT)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            androidx.compose.material3.internal.Strings$Companion r1 = androidx.compose.material3.internal.Strings.Companion
            int r1 = androidx.compose.material3.R.string.m3c_date_input_label
            int r1 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r1)
            r2 = 0
            java.lang.String r1 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r1, r12, r2)
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r3 = 0
            r4 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r2, r3, r13, r4)
            androidx.compose.foundation.layout.PaddingValues r3 = androidx.compose.material3.DateInputKt.InputTextFieldPadding
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.PaddingKt.padding(r2, r3)
            androidx.compose.material3.InputIdentifier$Companion r3 = androidx.compose.material3.InputIdentifier.Companion
            int r6 = r3.m1855getSingleDateInputJ2x2o4M()
            r7.setCurrentStartDateMillis$material3_release(r14)
            androidx.compose.material3.DateInputKt$DateInputContent$2 r3 = new androidx.compose.material3.DateInputKt$DateInputContent$2
            r3.<init>(r1, r0)
            r1 = -1819015125(0xffffffff9394082b, float:-3.7368507E-27)
            r4 = 54
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r13, r3, r12, r4)
            r5 = r1
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            androidx.compose.material3.DateInputKt$DateInputContent$3 r1 = new androidx.compose.material3.DateInputKt$DateInputContent$3
            r1.<init>(r0)
            r0 = -564233108(0xffffffffde5e7c6c, float:-4.007952E18)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r0, r13, r1, r12, r4)
            r8 = r0
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            int r0 = r16 << 3
            r1 = r0 & 112(0x70, float:1.57E-43)
            r3 = 1794054(0x1b6006, float:2.514005E-39)
            r1 = r1 | r3
            r3 = r0 & 896(0x380, float:1.256E-42)
            r1 = r1 | r3
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r13 = r1 | r0
            int r0 = r16 >> 18
            r16 = r0 & 14
            r0 = r2
            r1 = r28
            r2 = r29
            r3 = r30
            r4 = r5
            r5 = r8
            r8 = r26
            r9 = r24
            r10 = r34
            r11 = r12
            r17 = r12
            r12 = r13
            r13 = r16
            m1672DateInputTextFieldtQNruF0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L214
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L214:
            androidx.compose.runtime.ScopeUpdateScope r9 = r17.endRestartGroup()
            if (r9 == 0) goto L235
            androidx.compose.material3.DateInputKt$DateInputContent$4 r10 = new androidx.compose.material3.DateInputKt$DateInputContent$4
            r0 = r10
            r1 = r28
            r2 = r29
            r3 = r30
            r4 = r31
            r5 = r32
            r6 = r33
            r7 = r34
            r8 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r9.updateScope(r10)
        L235:
            return
    }

    /* renamed from: DateInputTextField-tQNruF0  reason: not valid java name */
    public static final void m1672DateInputTextFieldtQNruF0(androidx.compose.ui.Modifier r47, java.lang.Long r48, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r49, androidx.compose.material3.internal.CalendarModel r50, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r51, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r52, int r53, androidx.compose.material3.DateInputValidator r54, androidx.compose.material3.internal.DateInputFormat r55, java.util.Locale r56, androidx.compose.material3.DatePickerColors r57, androidx.compose.runtime.Composer r58, int r59, int r60) {
            r2 = r48
            r12 = r50
            r13 = r55
            r14 = r56
            r15 = r59
            r0 = -857008589(0xffffffffcceb1633, float:-1.23253144E8)
            r1 = r58
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r3 = "C(DateInputTextField)P(8,4,9!1,6,10,5:c#material3.InputIdentifier,3,2,7)122@5091L39,124@5207L488,124@5155L540,142@5766L1458,188@7730L60,191@7875L59,140@5701L2642:DateInput.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = r15 & 6
            r4 = 4
            r11 = r47
            if (r3 != 0) goto L2a
            boolean r3 = r1.changed(r11)
            if (r3 == 0) goto L27
            r3 = r4
            goto L28
        L27:
            r3 = 2
        L28:
            r3 = r3 | r15
            goto L2b
        L2a:
            r3 = r15
        L2b:
            r6 = r15 & 48
            if (r6 != 0) goto L3b
            boolean r6 = r1.changed(r2)
            if (r6 == 0) goto L38
            r6 = 32
            goto L3a
        L38:
            r6 = 16
        L3a:
            r3 = r3 | r6
        L3b:
            r6 = r15 & 384(0x180, float:5.38E-43)
            r8 = r49
            if (r6 != 0) goto L4d
            boolean r6 = r1.changedInstance(r8)
            if (r6 == 0) goto L4a
            r6 = 256(0x100, float:3.59E-43)
            goto L4c
        L4a:
            r6 = 128(0x80, float:1.8E-43)
        L4c:
            r3 = r3 | r6
        L4d:
            r6 = r15 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L5d
            boolean r6 = r1.changedInstance(r12)
            if (r6 == 0) goto L5a
            r6 = 2048(0x800, float:2.87E-42)
            goto L5c
        L5a:
            r6 = 1024(0x400, float:1.435E-42)
        L5c:
            r3 = r3 | r6
        L5d:
            r6 = r15 & 24576(0x6000, float:3.4438E-41)
            r7 = r51
            if (r6 != 0) goto L6f
            boolean r6 = r1.changedInstance(r7)
            if (r6 == 0) goto L6c
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L6e
        L6c:
            r6 = 8192(0x2000, float:1.148E-41)
        L6e:
            r3 = r3 | r6
        L6f:
            r6 = 196608(0x30000, float:2.75506E-40)
            r6 = r6 & r15
            if (r6 != 0) goto L84
            r6 = r52
            boolean r16 = r1.changedInstance(r6)
            if (r16 == 0) goto L7f
            r16 = 131072(0x20000, float:1.83671E-40)
            goto L81
        L7f:
            r16 = 65536(0x10000, float:9.1835E-41)
        L81:
            r3 = r3 | r16
            goto L86
        L84:
            r6 = r52
        L86:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r15 & r16
            r10 = r53
            if (r16 != 0) goto L9b
            boolean r17 = r1.changed(r10)
            if (r17 == 0) goto L97
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto L99
        L97:
            r17 = 524288(0x80000, float:7.34684E-40)
        L99:
            r3 = r3 | r17
        L9b:
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            r17 = r15 & r17
            r9 = r54
            if (r17 != 0) goto Lb0
            boolean r19 = r1.changed(r9)
            if (r19 == 0) goto Lac
            r19 = 8388608(0x800000, float:1.1754944E-38)
            goto Lae
        Lac:
            r19 = 4194304(0x400000, float:5.877472E-39)
        Lae:
            r3 = r3 | r19
        Lb0:
            r19 = 100663296(0x6000000, float:2.4074124E-35)
            r19 = r15 & r19
            if (r19 != 0) goto Lc3
            boolean r19 = r1.changed(r13)
            if (r19 == 0) goto Lbf
            r19 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc1
        Lbf:
            r19 = 33554432(0x2000000, float:9.403955E-38)
        Lc1:
            r3 = r3 | r19
        Lc3:
            r19 = 805306368(0x30000000, float:4.656613E-10)
            r19 = r15 & r19
            if (r19 != 0) goto Ld6
            boolean r19 = r1.changedInstance(r14)
            if (r19 == 0) goto Ld2
            r19 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ld4
        Ld2:
            r19 = 268435456(0x10000000, float:2.524355E-29)
        Ld4:
            r3 = r3 | r19
        Ld6:
            r19 = r60 & 6
            r9 = r57
            if (r19 != 0) goto Le7
            boolean r20 = r1.changed(r9)
            if (r20 == 0) goto Le3
            goto Le4
        Le3:
            r4 = 2
        Le4:
            r4 = r60 | r4
            goto Le9
        Le7:
            r4 = r60
        Le9:
            r20 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r3 & r20
            r5 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r5) goto L104
            r0 = r4 & 3
            r5 = 2
            if (r0 != r5) goto L104
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto Lff
            goto L104
        Lff:
            r1.skipToGroupEnd()
            goto L2fd
        L104:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L112
            java.lang.String r0 = "androidx.compose.material3.DateInputTextField (DateInput.kt:121)"
            r5 = -857008589(0xffffffffcceb1633, float:-1.23253144E8)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r3, r4, r0)
        L112:
            r0 = 0
            java.lang.Object[] r4 = new java.lang.Object[r0]
            androidx.compose.material3.DateInputKt$DateInputTextField$errorText$1 r5 = androidx.compose.material3.DateInputKt$DateInputTextField$errorText$1.INSTANCE
            r20 = r5
            kotlin.jvm.functions.Function0 r20 = (kotlin.jvm.functions.Function0) r20
            r21 = 3072(0xc00, float:4.305E-42)
            r22 = 6
            r5 = 0
            r23 = 0
            r44 = r3
            r3 = r4
            r4 = r5
            r5 = r23
            r6 = r20
            r7 = r1
            r8 = r21
            r9 = r22
            java.lang.Object r3 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r3, r4, r5, r6, r7, r8, r9)
            r9 = r3
            androidx.compose.runtime.MutableState r9 = (androidx.compose.runtime.MutableState) r9
            java.lang.Object[] r3 = new java.lang.Object[r0]
            androidx.compose.ui.text.input.TextFieldValue$Companion r4 = androidx.compose.ui.text.input.TextFieldValue.Companion
            androidx.compose.runtime.saveable.Saver r4 = r4.getSaver()
            r5 = 236419420(0xe17795c, float:1.867062E-30)
            java.lang.String r8 = "CC(remember):DateInput.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r5, r8)
            r7 = r44
            r5 = r7 & 112(0x70, float:1.57E-43)
            r6 = 32
            if (r5 != r6) goto L150
            r5 = 1
            goto L151
        L150:
            r5 = r0
        L151:
            boolean r6 = r1.changedInstance(r12)
            r5 = r5 | r6
            r6 = 234881024(0xe000000, float:1.5777218E-30)
            r6 = r6 & r7
            r0 = 67108864(0x4000000, float:1.5046328E-36)
            if (r6 != r0) goto L160
            r18 = 1
            goto L162
        L160:
            r18 = 0
        L162:
            r5 = r5 | r18
            boolean r18 = r1.changedInstance(r14)
            r5 = r5 | r18
            java.lang.Object r0 = r1.rememberedValue()
            if (r5 != 0) goto L178
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r0 != r5) goto L182
        L178:
            androidx.compose.material3.DateInputKt$DateInputTextField$text$2$1 r0 = new androidx.compose.material3.DateInputKt$DateInputTextField$text$2$1
            r0.<init>(r2, r12, r13, r14)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r1.updateRememberedValue(r0)
        L182:
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r18 = 0
            r19 = 4
            r5 = 0
            r45 = r6
            r6 = r0
            r0 = r7
            r7 = r1
            r46 = r8
            r8 = r18
            r2 = r9
            r9 = r19
            androidx.compose.runtime.MutableState r9 = androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable(r3, r4, r5, r6, r7, r8, r9)
            androidx.compose.ui.text.input.TextFieldValue r23 = DateInputTextField_tQNruF0$lambda$4(r9)
            r3 = 236438278(0xe17c306, float:1.8706087E-30)
            r8 = r46
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r8)
            r3 = r45
            r4 = 67108864(0x4000000, float:1.5046328E-36)
            if (r3 != r4) goto L1b0
            r6 = 1
            goto L1b1
        L1b0:
            r6 = 0
        L1b1:
            boolean r3 = r1.changed(r9)
            r3 = r3 | r6
            boolean r4 = r1.changed(r2)
            r3 = r3 | r4
            r4 = r0 & 896(0x380, float:1.256E-42)
            r5 = 256(0x100, float:3.59E-43)
            if (r4 != r5) goto L1c3
            r6 = 1
            goto L1c4
        L1c3:
            r6 = 0
        L1c4:
            r3 = r3 | r6
            boolean r4 = r1.changedInstance(r12)
            r3 = r3 | r4
            r4 = 29360128(0x1c00000, float:7.052966E-38)
            r4 = r4 & r0
            r5 = 8388608(0x800000, float:1.1754944E-38)
            if (r4 != r5) goto L1d3
            r6 = 1
            goto L1d4
        L1d3:
            r6 = 0
        L1d4:
            r3 = r3 | r6
            r4 = 3670016(0x380000, float:5.142788E-39)
            r4 = r4 & r0
            r5 = 1048576(0x100000, float:1.469368E-39)
            if (r4 != r5) goto L1de
            r6 = 1
            goto L1df
        L1de:
            r6 = 0
        L1df:
            r3 = r3 | r6
            boolean r4 = r1.changedInstance(r14)
            r3 = r3 | r4
            java.lang.Object r4 = r1.rememberedValue()
            if (r3 != 0) goto L1f6
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L1f4
            goto L1f6
        L1f4:
            r12 = r8
            goto L216
        L1f6:
            androidx.compose.material3.DateInputKt$DateInputTextField$1$1 r16 = new androidx.compose.material3.DateInputKt$DateInputTextField$1$1
            r3 = r16
            r4 = r55
            r5 = r2
            r6 = r49
            r7 = r50
            r12 = r8
            r8 = r54
            r17 = r9
            r9 = r53
            r10 = r56
            r11 = r17
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r4 = r16
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r1.updateRememberedValue(r4)
        L216:
            r3 = r4
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            java.lang.Object r4 = r2.getValue()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            boolean r4 = kotlin.text.StringsKt.isBlank(r4)
            if (r4 != 0) goto L22f
            r4 = 0
            float r5 = (float) r4
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            goto L231
        L22f:
            float r4 = androidx.compose.material3.DateInputKt.InputTextNonErroneousBottomPadding
        L231:
            r20 = r4
            r21 = 7
            r22 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r16 = r47
            androidx.compose.ui.Modifier r4 = androidx.compose.foundation.layout.PaddingKt.m685paddingqDBjuR0$default(r16, r17, r18, r19, r20, r21, r22)
            r5 = 236499728(0xe18b310, float:1.8821662E-30)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r5, r12)
            boolean r5 = r1.changed(r2)
            java.lang.Object r6 = r1.rememberedValue()
            if (r5 != 0) goto L25b
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L266
        L25b:
            androidx.compose.material3.DateInputKt$DateInputTextField$2$1 r5 = new androidx.compose.material3.DateInputKt$DateInputTextField$2$1
            r5.<init>(r2)
            r6 = r5
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r1.updateRememberedValue(r6)
        L266:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r5 = 0
            r7 = 1
            r8 = 0
            androidx.compose.ui.Modifier r18 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r4, r8, r6, r7, r5)
            androidx.compose.material3.DateInputKt$DateInputTextField$3 r4 = new androidx.compose.material3.DateInputKt$DateInputTextField$3
            r4.<init>(r2)
            r5 = 54
            r6 = -591991974(0xffffffffdcb6eb5a, float:-4.1189774E17)
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r6, r7, r4, r1, r5)
            r28 = r4
            kotlin.jvm.functions.Function2 r28 = (kotlin.jvm.functions.Function2) r28
            java.lang.Object r2 = r2.getValue()
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            boolean r2 = kotlin.text.StringsKt.isBlank(r2)
            r29 = r2 ^ 1
            androidx.compose.material3.DateVisualTransformation r2 = new androidx.compose.material3.DateVisualTransformation
            r2.<init>(r13)
            r30 = r2
            androidx.compose.ui.text.input.VisualTransformation r30 = (androidx.compose.ui.text.input.VisualTransformation) r30
            androidx.compose.foundation.text.KeyboardOptions r32 = new androidx.compose.foundation.text.KeyboardOptions
            r31 = r32
            r2 = 0
            java.lang.Boolean r34 = java.lang.Boolean.valueOf(r2)
            androidx.compose.ui.text.input.KeyboardType$Companion r2 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r35 = r2.m6019getNumberPjHm6EE()
            androidx.compose.ui.text.input.ImeAction$Companion r2 = androidx.compose.ui.text.input.ImeAction.Companion
            int r36 = r2.m5963getDoneeUduSuo()
            r40 = 113(0x71, float:1.58E-43)
            r41 = 0
            r33 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r32.<init>(r33, r34, r35, r36, r37, r38, r39, r40, r41)
            androidx.compose.material3.TextFieldColors r38 = r57.getDateTextFieldColors()
            int r0 = r0 << 6
            r2 = 33030144(0x1f80000, float:9.110081E-38)
            r40 = r0 & r2
            r42 = 0
            r43 = 4001592(0x3d0f38, float:5.607425E-39)
            r19 = 0
            r20 = 0
            r21 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r32 = 0
            r33 = 1
            r34 = 0
            r35 = 0
            r36 = 0
            r41 = 12779904(0xc30180, float:1.790846E-38)
            r16 = r23
            r17 = r3
            r22 = r51
            r23 = r52
            r39 = r1
            androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L2fd
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2fd:
            androidx.compose.runtime.ScopeUpdateScope r12 = r1.endRestartGroup()
            if (r12 == 0) goto L32c
            androidx.compose.material3.DateInputKt$DateInputTextField$4 r16 = new androidx.compose.material3.DateInputKt$DateInputTextField$4
            r0 = r16
            r1 = r47
            r2 = r48
            r3 = r49
            r4 = r50
            r5 = r51
            r6 = r52
            r7 = r53
            r8 = r54
            r9 = r55
            r10 = r56
            r11 = r57
            r14 = r12
            r12 = r59
            r13 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r14.updateScope(r0)
        L32c:
            return
    }

    private static final androidx.compose.ui.text.input.TextFieldValue DateInputTextField_tQNruF0$lambda$4(androidx.compose.runtime.MutableState<androidx.compose.ui.text.input.TextFieldValue> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.text.input.TextFieldValue r0 = (androidx.compose.ui.text.input.TextFieldValue) r0
            return r0
    }

    private static final void DateInputTextField_tQNruF0$lambda$5(androidx.compose.runtime.MutableState<androidx.compose.ui.text.input.TextFieldValue> r0, androidx.compose.ui.text.input.TextFieldValue r1) {
            r0.setValue(r1)
            return
    }

    public static final /* synthetic */ void access$DateInputTextField_tQNruF0$lambda$5(androidx.compose.runtime.MutableState r0, androidx.compose.ui.text.input.TextFieldValue r1) {
            DateInputTextField_tQNruF0$lambda$5(r0, r1)
            return
    }

    public static final androidx.compose.foundation.layout.PaddingValues getInputTextFieldPadding() {
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.material3.DateInputKt.InputTextFieldPadding
            return r0
    }
}
