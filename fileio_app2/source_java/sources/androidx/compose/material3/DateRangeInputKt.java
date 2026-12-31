package androidx.compose.material3;
/* compiled from: DateRangeInput.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0085\u0001\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062:\u0010\b\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0001¢\u0006\u0002\u0010\u0018\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\u0019"}, d2 = {"TextFieldSpacing", "Landroidx/compose/ui/unit/Dp;", "F", "DateRangeInputContent", "", "selectedStartDateMillis", "", "selectedEndDateMillis", "onDatesSelectionChange", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "startDateMillis", "endDateMillis", "calendarModel", "Landroidx/compose/material3/internal/CalendarModel;", "yearRange", "Lkotlin/ranges/IntRange;", "dateFormatter", "Landroidx/compose/material3/DatePickerFormatter;", "selectableDates", "Landroidx/compose/material3/SelectableDates;", "colors", "Landroidx/compose/material3/DatePickerColors;", "(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DateRangeInputKt {
    private static final float TextFieldSpacing = 0.0f;

    static {
            r0 = 8
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.DateRangeInputKt.TextFieldSpacing = r0
            return
    }

    public static final void DateRangeInputContent(java.lang.Long r33, java.lang.Long r34, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.Long, kotlin.Unit> r35, androidx.compose.material3.internal.CalendarModel r36, kotlin.ranges.IntRange r37, androidx.compose.material3.DatePickerFormatter r38, androidx.compose.material3.SelectableDates r39, androidx.compose.material3.DatePickerColors r40, androidx.compose.runtime.Composer r41, int r42) {
            r14 = r33
            r15 = r34
            r13 = r35
            r12 = r36
            r11 = r38
            r10 = r42
            r0 = -607499086(0xffffffffdbca4cb2, float:-1.13884545E17)
            r1 = r41
            androidx.compose.runtime.Composer r9 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(DateRangeInputContent)P(6,5,3!1,7,2,4)45@1775L15,47@1825L75,48@1928L45,49@2008L44,50@2086L45,51@2160L50,53@2248L530,70@2991L2331:DateRangeInput.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            r1 = r10 & 6
            if (r1 != 0) goto L29
            boolean r1 = r9.changed(r14)
            if (r1 == 0) goto L26
            r1 = 4
            goto L27
        L26:
            r1 = 2
        L27:
            r1 = r1 | r10
            goto L2a
        L29:
            r1 = r10
        L2a:
            r2 = r10 & 48
            if (r2 != 0) goto L3a
            boolean r2 = r9.changed(r15)
            if (r2 == 0) goto L37
            r2 = 32
            goto L39
        L37:
            r2 = 16
        L39:
            r1 = r1 | r2
        L3a:
            r2 = r10 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L4a
            boolean r2 = r9.changedInstance(r13)
            if (r2 == 0) goto L47
            r2 = 256(0x100, float:3.59E-43)
            goto L49
        L47:
            r2 = 128(0x80, float:1.8E-43)
        L49:
            r1 = r1 | r2
        L4a:
            r2 = r10 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L5a
            boolean r2 = r9.changedInstance(r12)
            if (r2 == 0) goto L57
            r2 = 2048(0x800, float:2.87E-42)
            goto L59
        L57:
            r2 = 1024(0x400, float:1.435E-42)
        L59:
            r1 = r1 | r2
        L5a:
            r2 = r10 & 24576(0x6000, float:3.4438E-41)
            r6 = r37
            if (r2 != 0) goto L6c
            boolean r2 = r9.changedInstance(r6)
            if (r2 == 0) goto L69
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L6b
        L69:
            r2 = 8192(0x2000, float:1.148E-41)
        L6b:
            r1 = r1 | r2
        L6c:
            r2 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 & r10
            r5 = 262144(0x40000, float:3.67342E-40)
            if (r2 != 0) goto L88
            r2 = r10 & r5
            if (r2 != 0) goto L7c
            boolean r2 = r9.changed(r11)
            goto L80
        L7c:
            boolean r2 = r9.changedInstance(r11)
        L80:
            if (r2 == 0) goto L85
            r2 = 131072(0x20000, float:1.83671E-40)
            goto L87
        L85:
            r2 = 65536(0x10000, float:9.1835E-41)
        L87:
            r1 = r1 | r2
        L88:
            r2 = 1572864(0x180000, float:2.204052E-39)
            r2 = r2 & r10
            if (r2 != 0) goto L9d
            r2 = r39
            boolean r16 = r9.changed(r2)
            if (r16 == 0) goto L98
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto L9a
        L98:
            r16 = 524288(0x80000, float:7.34684E-40)
        L9a:
            r1 = r1 | r16
            goto L9f
        L9d:
            r2 = r39
        L9f:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r10 & r16
            r3 = r40
            if (r16 != 0) goto Lb4
            boolean r16 = r9.changed(r3)
            if (r16 == 0) goto Lb0
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb2
        Lb0:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Lb2:
            r1 = r1 | r16
        Lb4:
            r16 = 4793491(0x492493, float:6.717112E-39)
            r8 = r1 & r16
            r7 = 4793490(0x492492, float:6.71711E-39)
            if (r8 != r7) goto Lcd
            boolean r7 = r9.getSkipping()
            if (r7 != 0) goto Lc5
            goto Lcd
        Lc5:
            r9.skipToGroupEnd()
            r16 = r9
            r15 = r13
            goto L3e9
        Lcd:
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Ld9
            r7 = -1
            java.lang.String r8 = "androidx.compose.material3.DateRangeInputContent (DateRangeInput.kt:43)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r7, r8)
        Ld9:
            r8 = 0
            java.util.Locale r7 = androidx.compose.material3.CalendarLocale_androidKt.defaultLocale(r9, r8)
            r0 = 998328518(0x3b8148c6, float:0.003945443)
            java.lang.String r5 = "CC(remember):DateRangeInput.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r5)
            boolean r0 = r9.changed(r7)
            java.lang.Object r4 = r9.rememberedValue()
            if (r0 != 0) goto Lf8
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r4 != r0) goto Lff
        Lf8:
            androidx.compose.material3.internal.DateInputFormat r4 = r12.getDateInputFormat(r7)
            r9.updateRememberedValue(r4)
        Lff:
            androidx.compose.material3.internal.DateInputFormat r4 = (androidx.compose.material3.internal.DateInputFormat) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.material3.internal.Strings$Companion r0 = androidx.compose.material3.internal.Strings.Companion
            int r0 = androidx.compose.material3.R.string.m3c_date_input_invalid_for_pattern
            int r0 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r0)
            java.lang.String r21 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r0, r9, r8)
            androidx.compose.material3.internal.Strings$Companion r0 = androidx.compose.material3.internal.Strings.Companion
            int r0 = androidx.compose.material3.R.string.m3c_date_input_invalid_year_range
            int r0 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r0)
            java.lang.String r22 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r0, r9, r8)
            androidx.compose.material3.internal.Strings$Companion r0 = androidx.compose.material3.internal.Strings.Companion
            int r0 = androidx.compose.material3.R.string.m3c_date_input_invalid_not_allowed
            int r0 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r0)
            java.lang.String r23 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r0, r9, r8)
            androidx.compose.material3.internal.Strings$Companion r0 = androidx.compose.material3.internal.Strings.Companion
            int r0 = androidx.compose.material3.R.string.m3c_date_range_input_invalid_range_input
            int r0 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r0)
            java.lang.String r24 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r0, r9, r8)
            r0 = 998342509(0x3b817f6d, float:0.003951958)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r5)
            boolean r0 = r9.changed(r4)
            r18 = 458752(0x70000, float:6.42848E-40)
            r8 = r1 & r18
            r12 = 131072(0x20000, float:1.83671E-40)
            if (r8 == r12) goto L154
            r8 = 262144(0x40000, float:3.67342E-40)
            r8 = r8 & r1
            if (r8 == 0) goto L152
            boolean r8 = r9.changed(r11)
            if (r8 == 0) goto L152
            goto L154
        L152:
            r8 = 0
            goto L155
        L154:
            r8 = 1
        L155:
            r0 = r0 | r8
            java.lang.Object r8 = r9.rememberedValue()
            if (r0 != 0) goto L164
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r8 != r0) goto L17e
        L164:
            androidx.compose.material3.DateInputValidator r8 = new androidx.compose.material3.DateInputValidator
            r27 = 768(0x300, float:1.076E-42)
            r28 = 0
            r25 = 0
            r26 = 0
            r16 = r8
            r17 = r37
            r18 = r39
            r19 = r4
            r20 = r38
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r9.updateRememberedValue(r8)
        L17e:
            r12 = r8
            androidx.compose.material3.DateInputValidator r12 = (androidx.compose.material3.DateInputValidator) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            r12.setCurrentStartDateMillis$material3_release(r14)
            r12.setCurrentEndDateMillis$material3_release(r15)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.foundation.layout.PaddingValues r8 = androidx.compose.material3.DateInputKt.getInputTextFieldPadding()
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.PaddingKt.padding(r0, r8)
            androidx.compose.foundation.layout.Arrangement r8 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            float r2 = androidx.compose.material3.DateRangeInputKt.TextFieldSpacing
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r2 = r8.m561spacedBy0680j_4(r2)
            androidx.compose.foundation.layout.Arrangement$Horizontal r2 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r2
            r8 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r3 = "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r8, r3)
            androidx.compose.ui.Alignment$Companion r3 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r3 = r3.getTop()
            r8 = 6
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r2, r3, r9, r8)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r8 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r3, r8)
            r3 = 0
            int r8 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r9, r3)
            androidx.compose.runtime.CompositionLocalMap r3 = r9.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r9, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r16 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r6 = r16.getConstructor()
            r16 = r7
            r7 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r10 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r7, r10)
            androidx.compose.runtime.Applier r7 = r9.getApplier()
            boolean r7 = r7 instanceof androidx.compose.runtime.Applier
            if (r7 != 0) goto L1e3
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L1e3:
            r9.startReusableNode()
            boolean r7 = r9.getInserting()
            if (r7 == 0) goto L1f0
            r9.createNode(r6)
            goto L1f3
        L1f0:
            r9.useNode()
        L1f3:
            androidx.compose.runtime.Composer r6 = androidx.compose.runtime.Updater.m3333constructorimpl(r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r2, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r3, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r3 = r6.getInserting()
            if (r3 != 0) goto L223
            java.lang.Object r3 = r6.rememberedValue()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r7)
            if (r3 != 0) goto L231
        L223:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
            r6.updateRememberedValue(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
            r6.apply(r3, r2)
        L231:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r0, r2)
            r0 = -407918630(0xffffffffe7afa7da, float:-1.6590209E24)
            java.lang.String r2 = "C100@5047L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r2)
            androidx.compose.foundation.layout.RowScopeInstance r0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            r23 = r0
            androidx.compose.foundation.layout.RowScope r23 = (androidx.compose.foundation.layout.RowScope) r23
            r0 = -1199006788(0xffffffffb8889bbc, float:-6.513993E-5)
            java.lang.String r2 = "C75@3252L56,88@3849L203,79@3446L218,86@3692L62,76@3317L972,98@4317L54,110@4882L199,102@4509L190,108@4727L62,99@4380L936:DateRangeInput.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r2)
            java.lang.String r0 = r4.getPatternWithDelimiters()
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r10 = r0.toUpperCase(r2)
            java.lang.String r0 = "this as java.lang.String).toUpperCase(Locale.ROOT)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
            androidx.compose.material3.internal.Strings$Companion r0 = androidx.compose.material3.internal.Strings.Companion
            int r0 = androidx.compose.material3.R.string.m3c_date_range_picker_start_headline
            int r0 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r0)
            r8 = 0
            java.lang.String r0 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r0, r9, r8)
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            r18 = r2
            androidx.compose.ui.Modifier r18 = (androidx.compose.ui.Modifier) r18
            r21 = 2
            r22 = 0
            r19 = 1056964608(0x3f000000, float:0.5)
            r20 = 0
            r17 = r23
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.RowScope.weight$default(r17, r18, r19, r20, r21, r22)
            androidx.compose.material3.InputIdentifier$Companion r3 = androidx.compose.material3.InputIdentifier.Companion
            int r6 = r3.m1856getStartDateInputJ2x2o4M()
            r3 = 1485363141(0x5888d7c5, float:1.2036824E15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r3, r5)
            r7 = r1 & 896(0x380, float:1.256E-42)
            r3 = 256(0x100, float:3.59E-43)
            if (r7 != r3) goto L296
            r17 = 1
            goto L298
        L296:
            r17 = r8
        L298:
            r14 = r1 & 112(0x70, float:1.57E-43)
            r3 = 32
            if (r14 != r3) goto L2a0
            r3 = 1
            goto L2a1
        L2a0:
            r3 = r8
        L2a1:
            r3 = r17 | r3
            java.lang.Object r8 = r9.rememberedValue()
            if (r3 != 0) goto L2b1
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r8 != r3) goto L2bc
        L2b1:
            androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$1$1 r3 = new androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$1$1
            r3.<init>(r13, r15)
            r8 = r3
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r9.updateRememberedValue(r8)
        L2bc:
            r3 = r8
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$2 r8 = new androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$2
            r8.<init>(r0, r10)
            r0 = 801434508(0x2fc4eb8c, float:3.5819558E-10)
            r41 = r14
            r14 = 54
            r13 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r0, r13, r8, r9, r14)
            r8 = r0
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$3 r0 = new androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$3
            r0.<init>(r10)
            r17 = r4
            r4 = 665407211(0x27a94eeb, float:4.6992486E-15)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r4, r13, r0, r9, r14)
            r18 = r0
            kotlin.jvm.functions.Function2 r18 = (kotlin.jvm.functions.Function2) r18
            int r0 = r1 << 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r24 = 1794048(0x1b6000, float:2.513997E-39)
            r0 = r0 | r24
            r4 = r1 & 7168(0x1c00, float:1.0045E-41)
            r19 = r0 | r4
            int r0 = r1 >> 21
            r25 = r0 & 14
            r0 = r2
            r26 = r1
            r1 = r33
            r2 = r3
            r20 = 256(0x100, float:3.59E-43)
            r3 = r36
            r28 = r4
            r27 = r17
            r4 = r8
            r8 = r5
            r5 = r18
            r14 = r7
            r15 = r20
            r7 = r12
            r31 = r8
            r15 = 0
            r8 = r27
            r29 = r9
            r9 = r16
            r32 = r10
            r10 = r40
            r11 = r29
            r30 = r12
            r12 = r19
            r13 = r25
            androidx.compose.material3.DateInputKt.m1672DateInputTextFieldtQNruF0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            androidx.compose.material3.internal.Strings$Companion r0 = androidx.compose.material3.internal.Strings.Companion
            int r0 = androidx.compose.material3.R.string.m3c_date_range_picker_end_headline
            int r0 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r0)
            r13 = r29
            java.lang.String r0 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r0, r13, r15)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            r18 = r1
            androidx.compose.ui.Modifier r18 = (androidx.compose.ui.Modifier) r18
            r21 = 2
            r22 = 0
            r19 = 1056964608(0x3f000000, float:0.5)
            r20 = 0
            r17 = r23
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.RowScope.weight$default(r17, r18, r19, r20, r21, r22)
            androidx.compose.material3.InputIdentifier$Companion r2 = androidx.compose.material3.InputIdentifier.Companion
            int r6 = r2.m1854getEndDateInputJ2x2o4M()
            r2 = 1485396193(0x588958e1, float:1.2081186E15)
            r3 = r31
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r2, r3)
            r2 = 256(0x100, float:3.59E-43)
            if (r14 != r2) goto L35d
            r8 = 1
            goto L35e
        L35d:
            r8 = r15
        L35e:
            r2 = r26 & 14
            r3 = 4
            if (r2 != r3) goto L364
            r15 = 1
        L364:
            r2 = r8 | r15
            java.lang.Object r3 = r13.rememberedValue()
            if (r2 != 0) goto L37d
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L375
            goto L37d
        L375:
            r14 = r33
            r15 = r35
            r2 = r3
            r3 = r41
            goto L38d
        L37d:
            androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$4$1 r2 = new androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$4$1
            r14 = r33
            r15 = r35
            r3 = r41
            r2.<init>(r15, r14)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r13.updateRememberedValue(r2)
        L38d:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$5 r4 = new androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$5
            r5 = r32
            r4.<init>(r0, r5)
            r0 = 911487285(0x36543135, float:3.1619104E-6)
            r7 = 54
            r8 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r0, r8, r4, r13, r7)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$6 r0 = new androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$6
            r0.<init>(r5)
            r5 = -961726252(0xffffffffc6ad38d4, float:-22172.414)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r5, r8, r0, r13, r7)
            r5 = r0
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r0 = r3 | r24
            r12 = r0 | r28
            r0 = r1
            r1 = r34
            r3 = r36
            r7 = r30
            r8 = r27
            r9 = r16
            r10 = r40
            r11 = r13
            r16 = r13
            r13 = r25
            androidx.compose.material3.DateInputKt.m1672DateInputTextFieldtQNruF0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r16)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r16)
            r16.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r16)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r16)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r16)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L3e9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3e9:
            androidx.compose.runtime.ScopeUpdateScope r10 = r16.endRestartGroup()
            if (r10 == 0) goto L40c
            androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$3 r11 = new androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$3
            r0 = r11
            r1 = r33
            r2 = r34
            r3 = r35
            r4 = r36
            r5 = r37
            r6 = r38
            r7 = r39
            r8 = r40
            r9 = r42
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L40c:
            return
    }
}
