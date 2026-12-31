package androidx.compose.material3;
/* compiled from: DateRangePicker.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J@\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0087\u0001\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00040\u0014¢\u0006\u0002\b\u00152\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00040\u0014¢\u0006\u0002\b\u00152\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00040\u0014¢\u0006\u0002\b\u0015H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001a\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Landroidx/compose/material3/DateRangePickerDefaults;", "", "()V", "DateRangePickerHeadline", "", "selectedStartDateMillis", "", "selectedEndDateMillis", "displayMode", "Landroidx/compose/material3/DisplayMode;", "dateFormatter", "Landroidx/compose/material3/DatePickerFormatter;", "modifier", "Landroidx/compose/ui/Modifier;", "DateRangePickerHeadline-v84Udv0", "(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/DatePickerFormatter;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "startDateText", "", "endDateText", "startDatePlaceholder", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "endDatePlaceholder", "datesDelimiter", "DateRangePickerHeadline-0YIUgSQ", "(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/DatePickerFormatter;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "DateRangePickerTitle", "DateRangePickerTitle-hOD91z4", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DateRangePickerDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.DateRangePickerDefaults INSTANCE = null;

    static {
            androidx.compose.material3.DateRangePickerDefaults r0 = new androidx.compose.material3.DateRangePickerDefaults
            r0.<init>()
            androidx.compose.material3.DateRangePickerDefaults.INSTANCE = r0
            return
    }

    private DateRangePickerDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: DateRangePickerHeadline-0YIUgSQ  reason: not valid java name */
    private final void m1718DateRangePickerHeadline0YIUgSQ(java.lang.Long r44, java.lang.Long r45, int r46, androidx.compose.material3.DatePickerFormatter r47, androidx.compose.ui.Modifier r48, java.lang.String r49, java.lang.String r50, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r51, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r52, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r53, androidx.compose.runtime.Composer r54, int r55, int r56) {
            r43 = this;
            r6 = r44
            r7 = r45
            r8 = r46
            r9 = r47
            r10 = r48
            r11 = r49
            r12 = r50
            r13 = r51
            r14 = r52
            r15 = r53
            r5 = r55
            r4 = r56
            r0 = -820363420(0xffffffffcf1a3f64, float:-2.5878456E9)
            r1 = r54
            androidx.compose.runtime.Composer r3 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(DateRangePickerHeadline)P(7,6,2:c#material3.DisplayMode!1,5,9,4,8,3)416@19379L15,452@20912L168,450@20838L748:DateRangePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r1)
            r1 = r5 & 6
            if (r1 != 0) goto L35
            boolean r1 = r3.changed(r6)
            if (r1 == 0) goto L32
            r1 = 4
            goto L33
        L32:
            r1 = 2
        L33:
            r1 = r1 | r5
            goto L36
        L35:
            r1 = r5
        L36:
            r16 = r5 & 48
            if (r16 != 0) goto L47
            boolean r16 = r3.changed(r7)
            if (r16 == 0) goto L43
            r16 = 32
            goto L45
        L43:
            r16 = 16
        L45:
            r1 = r1 | r16
        L47:
            r2 = r5 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L57
            boolean r2 = r3.changed(r8)
            if (r2 == 0) goto L54
            r2 = 256(0x100, float:3.59E-43)
            goto L56
        L54:
            r2 = 128(0x80, float:1.8E-43)
        L56:
            r1 = r1 | r2
        L57:
            r2 = r5 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L70
            r2 = r5 & 4096(0x1000, float:5.74E-42)
            if (r2 != 0) goto L64
            boolean r2 = r3.changed(r9)
            goto L68
        L64:
            boolean r2 = r3.changedInstance(r9)
        L68:
            if (r2 == 0) goto L6d
            r2 = 2048(0x800, float:2.87E-42)
            goto L6f
        L6d:
            r2 = 1024(0x400, float:1.435E-42)
        L6f:
            r1 = r1 | r2
        L70:
            r2 = r5 & 24576(0x6000, float:3.4438E-41)
            if (r2 != 0) goto L80
            boolean r2 = r3.changed(r10)
            if (r2 == 0) goto L7d
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L7f
        L7d:
            r2 = 8192(0x2000, float:1.148E-41)
        L7f:
            r1 = r1 | r2
        L80:
            r2 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 & r5
            if (r2 != 0) goto L91
            boolean r2 = r3.changed(r11)
            if (r2 == 0) goto L8e
            r2 = 131072(0x20000, float:1.83671E-40)
            goto L90
        L8e:
            r2 = 65536(0x10000, float:9.1835E-41)
        L90:
            r1 = r1 | r2
        L91:
            r2 = 1572864(0x180000, float:2.204052E-39)
            r2 = r2 & r5
            if (r2 != 0) goto La2
            boolean r2 = r3.changed(r12)
            if (r2 == 0) goto L9f
            r2 = 1048576(0x100000, float:1.469368E-39)
            goto La1
        L9f:
            r2 = 524288(0x80000, float:7.34684E-40)
        La1:
            r1 = r1 | r2
        La2:
            r2 = 12582912(0xc00000, float:1.7632415E-38)
            r2 = r2 & r5
            if (r2 != 0) goto Lb3
            boolean r2 = r3.changedInstance(r13)
            if (r2 == 0) goto Lb0
            r2 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb2
        Lb0:
            r2 = 4194304(0x400000, float:5.877472E-39)
        Lb2:
            r1 = r1 | r2
        Lb3:
            r2 = 100663296(0x6000000, float:2.4074124E-35)
            r2 = r2 & r5
            if (r2 != 0) goto Lc4
            boolean r2 = r3.changedInstance(r14)
            if (r2 == 0) goto Lc1
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc3
        Lc1:
            r2 = 33554432(0x2000000, float:9.403955E-38)
        Lc3:
            r1 = r1 | r2
        Lc4:
            r2 = 805306368(0x30000000, float:4.656613E-10)
            r2 = r2 & r5
            if (r2 != 0) goto Ld5
            boolean r2 = r3.changedInstance(r15)
            if (r2 == 0) goto Ld2
            r2 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ld4
        Ld2:
            r2 = 268435456(0x10000000, float:2.524355E-29)
        Ld4:
            r1 = r1 | r2
        Ld5:
            r2 = r1
            r1 = 306783379(0x12492493, float:6.34695E-28)
            r1 = r1 & r2
            r0 = 306783378(0x12492492, float:6.3469493E-28)
            if (r1 != r0) goto Lf0
            r0 = r4 & 1
            if (r0 != 0) goto Lf0
            boolean r0 = r3.getSkipping()
            if (r0 != 0) goto Lea
            goto Lf0
        Lea:
            r3.skipToGroupEnd()
            r5 = r3
            goto L3f7
        Lf0:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lfe
            java.lang.String r0 = "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline (DateRangePicker.kt:415)"
            r1 = -820363420(0xffffffffcf1a3f64, float:-2.5878456E9)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r2, r4, r0)
        Lfe:
            r1 = 0
            java.util.Locale r0 = androidx.compose.material3.CalendarLocale_androidKt.defaultLocale(r3, r1)
            r16 = 4
            r17 = 0
            r18 = 0
            r19 = r0
            r0 = r47
            r1 = r44
            r41 = r2
            r2 = r19
            r42 = r3
            r3 = r18
            r4 = r16
            r5 = r17
            java.lang.String r16 = androidx.compose.material3.DatePickerFormatter.formatDate$default(r0, r1, r2, r3, r4, r5)
            r4 = 4
            r5 = 0
            r3 = 0
            r1 = r45
            java.lang.String r0 = androidx.compose.material3.DatePickerFormatter.formatDate$default(r0, r1, r2, r3, r4, r5)
            r1 = 1
            java.lang.String r3 = r9.formatDate(r6, r2, r1)
            r4 = 1063152176(0x3f5e6a30, float:0.8688078)
            r5 = r42
            r5.startReplaceGroup(r4)
            java.lang.String r4 = ""
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r4)
            if (r3 != 0) goto L197
            androidx.compose.material3.DisplayMode$Companion r3 = androidx.compose.material3.DisplayMode.Companion
            int r3 = r3.m1749getPickerjFl4v0()
            boolean r3 = androidx.compose.material3.DisplayMode.m1744equalsimpl0(r8, r3)
            if (r3 == 0) goto L164
            r3 = 1063160130(0x3f5e8942, float:0.8692819)
            r5.startReplaceGroup(r3)
            java.lang.String r3 = "430@19972L51"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r3)
            androidx.compose.material3.internal.Strings$Companion r3 = androidx.compose.material3.internal.Strings.Companion
            int r3 = androidx.compose.material3.R.string.m3c_date_picker_no_selection_description
            int r3 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r3)
            r1 = 0
            java.lang.String r3 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r3, r5, r1)
            r5.endReplaceGroup()
            goto L198
        L164:
            r1 = 0
            androidx.compose.material3.DisplayMode$Companion r3 = androidx.compose.material3.DisplayMode.Companion
            int r3 = r3.m1748getInputjFl4v0()
            boolean r3 = androidx.compose.material3.DisplayMode.m1744equalsimpl0(r8, r3)
            if (r3 == 0) goto L18c
            r3 = 1063163101(0x3f5e94dd, float:0.869459)
            r5.startReplaceGroup(r3)
            java.lang.String r3 = "431@20065L46"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r3)
            androidx.compose.material3.internal.Strings$Companion r3 = androidx.compose.material3.internal.Strings.Companion
            int r3 = androidx.compose.material3.R.string.m3c_date_input_no_input_description
            int r3 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r3)
            java.lang.String r3 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r3, r5, r1)
            r5.endReplaceGroup()
            goto L198
        L18c:
            r3 = -1401609201(0xffffffffac75240f, float:-3.483661E-12)
            r5.startReplaceGroup(r3)
            r5.endReplaceGroup()
            r3 = r4
            goto L198
        L197:
            r1 = 0
        L198:
            r5.endReplaceGroup()
            r1 = 1
            java.lang.String r1 = r9.formatDate(r7, r2, r1)
            r2 = 1063168270(0x3f5ea90e, float:0.86976707)
            r5.startReplaceGroup(r2)
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r4)
            if (r1 != 0) goto L205
            androidx.compose.material3.DisplayMode$Companion r1 = androidx.compose.material3.DisplayMode.Companion
            int r1 = r1.m1749getPickerjFl4v0()
            boolean r1 = androidx.compose.material3.DisplayMode.m1744equalsimpl0(r8, r1)
            if (r1 == 0) goto L1d3
            r1 = 1063176162(0x3f5ec7e2, float:0.87023747)
            r5.startReplaceGroup(r1)
            java.lang.String r1 = "442@20473L51"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r1)
            androidx.compose.material3.internal.Strings$Companion r1 = androidx.compose.material3.internal.Strings.Companion
            int r1 = androidx.compose.material3.R.string.m3c_date_picker_no_selection_description
            int r1 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r1)
            r2 = 0
            java.lang.String r4 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r1, r5, r2)
            r5.endReplaceGroup()
            goto L206
        L1d3:
            androidx.compose.material3.DisplayMode$Companion r1 = androidx.compose.material3.DisplayMode.Companion
            int r1 = r1.m1748getInputjFl4v0()
            boolean r1 = androidx.compose.material3.DisplayMode.m1744equalsimpl0(r8, r1)
            if (r1 == 0) goto L1fb
            r1 = 1063179133(0x3f5ed37d, float:0.87041456)
            r5.startReplaceGroup(r1)
            java.lang.String r1 = "443@20566L46"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r1)
            androidx.compose.material3.internal.Strings$Companion r1 = androidx.compose.material3.internal.Strings.Companion
            int r1 = androidx.compose.material3.R.string.m3c_date_input_no_input_description
            int r1 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r1)
            r2 = 0
            java.lang.String r4 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r1, r5, r2)
            r5.endReplaceGroup()
            goto L206
        L1fb:
            r1 = -1401112209(0xffffffffac7cb96f, float:-3.591429E-12)
            r5.startReplaceGroup(r1)
            r5.endReplaceGroup()
            goto L206
        L205:
            r4 = r1
        L206:
            r5.endReplaceGroup()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r1 = r1.append(r11)
            java.lang.String r2 = ": "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r3 = r3.append(r12)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r2 = r2.toString()
            r3 = 1063190327(0x3f5eff37, float:0.87108177)
            java.lang.String r4 = "CC(remember):DateRangePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r3, r4)
            boolean r3 = r5.changed(r1)
            boolean r4 = r5.changed(r2)
            r3 = r3 | r4
            java.lang.Object r4 = r5.rememberedValue()
            if (r3 != 0) goto L254
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L25f
        L254:
            androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$4$1 r3 = new androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$4$1
            r3.<init>(r1, r2)
            r4 = r3
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5.updateRememberedValue(r4)
        L25f:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(r10, r4)
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r2 = r2.getCenterVertically()
            androidx.compose.foundation.layout.Arrangement r3 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            r4 = 4
            float r4 = (float) r4
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r3 = r3.m561spacedBy0680j_4(r4)
            r4 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r6 = "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r4, r6)
            androidx.compose.foundation.layout.Arrangement$Horizontal r3 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r3
            r4 = 54
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r3, r2, r5, r4)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r3, r4)
            r3 = 0
            int r3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r5, r3)
            androidx.compose.runtime.CompositionLocalMap r4 = r5.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r5, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r6 = r6.getConstructor()
            r7 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r8 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r7, r8)
            androidx.compose.runtime.Applier r7 = r5.getApplier()
            boolean r7 = r7 instanceof androidx.compose.runtime.Applier
            if (r7 != 0) goto L2b8
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L2b8:
            r5.startReusableNode()
            boolean r7 = r5.getInserting()
            if (r7 == 0) goto L2c5
            r5.createNode(r6)
            goto L2c8
        L2c5:
            r5.useNode()
        L2c8:
            androidx.compose.runtime.Composer r6 = androidx.compose.runtime.Updater.m3333constructorimpl(r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r2, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r4, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r4 = r6.getInserting()
            if (r4 != 0) goto L2f8
            java.lang.Object r4 = r6.rememberedValue()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r7)
            if (r4 != 0) goto L306
        L2f8:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r6.updateRememberedValue(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r6.apply(r3, r2)
        L306:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r1, r2)
            r1 = -407918630(0xffffffffe7afa7da, float:-1.6590209E24)
            java.lang.String r2 = "C100@5047L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r2)
            androidx.compose.foundation.layout.RowScopeInstance r1 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            androidx.compose.foundation.layout.RowScope r1 = (androidx.compose.foundation.layout.RowScope) r1
            r1 = 303323611(0x121459db, float:4.681132E-28)
            java.lang.String r2 = "C464@21398L16:DateRangePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r2)
            if (r16 == 0) goto L360
            r1 = 303346581(0x1214b395, float:4.6921918E-28)
            r5.startReplaceGroup(r1)
            java.lang.String r1 = "460@21280L31"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r1)
            r39 = 0
            r40 = 131070(0x1fffe, float:1.83668E-40)
            r17 = 0
            r18 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r38 = 0
            r37 = r5
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r16, r17, r18, r20, r22, r23, r24, r25, r27, r28, r29, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40)
            r5.endReplaceGroup()
            goto L379
        L360:
            r1 = 303414750(0x1215bdde, float:4.725014E-28)
            r5.startReplaceGroup(r1)
            java.lang.String r1 = "462@21349L22"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r1)
            int r1 = r41 >> 21
            r1 = r1 & 14
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r13.invoke(r5, r1)
            r5.endReplaceGroup()
        L379:
            int r1 = r41 >> 27
            r1 = r1 & 14
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r15.invoke(r5, r1)
            if (r0 == 0) goto L3c3
            r1 = 303539959(0x1217a6f7, float:4.7853E-28)
            r5.startReplaceGroup(r1)
            java.lang.String r1 = "466@21475L29"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r1)
            r39 = 0
            r40 = 131070(0x1fffe, float:1.83668E-40)
            r17 = 0
            r18 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r38 = 0
            r16 = r0
            r37 = r5
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r16, r17, r18, r20, r22, r23, r24, r25, r27, r28, r29, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40)
            r5.endReplaceGroup()
            goto L3dc
        L3c3:
            r0 = 303606144(0x1218a980, float:4.817167E-28)
            r5.startReplaceGroup(r0)
            java.lang.String r0 = "468@21542L20"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r0)
            int r0 = r41 >> 24
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r14.invoke(r5, r0)
            r5.endReplaceGroup()
        L3dc:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r5.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L3f7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3f7:
            androidx.compose.runtime.ScopeUpdateScope r8 = r5.endRestartGroup()
            if (r8 == 0) goto L427
            androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$6 r16 = new androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$6
            r0 = r16
            r1 = r43
            r2 = r44
            r3 = r45
            r4 = r46
            r5 = r47
            r6 = r48
            r7 = r49
            r11 = r8
            r8 = r50
            r9 = r51
            r10 = r52
            r14 = r11
            r11 = r53
            r12 = r55
            r13 = r56
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r14.updateScope(r0)
        L427:
            return
    }

    /* renamed from: access$DateRangePickerHeadline-0YIUgSQ  reason: not valid java name */
    public static final /* synthetic */ void m1719access$DateRangePickerHeadline0YIUgSQ(androidx.compose.material3.DateRangePickerDefaults r0, java.lang.Long r1, java.lang.Long r2, int r3, androidx.compose.material3.DatePickerFormatter r4, androidx.compose.ui.Modifier r5, java.lang.String r6, java.lang.String r7, kotlin.jvm.functions.Function2 r8, kotlin.jvm.functions.Function2 r9, kotlin.jvm.functions.Function2 r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
            r0.m1718DateRangePickerHeadline0YIUgSQ(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }

    /* renamed from: DateRangePickerHeadline-v84Udv0  reason: not valid java name */
    public final void m1720DateRangePickerHeadlinev84Udv0(java.lang.Long r22, java.lang.Long r23, int r24, androidx.compose.material3.DatePickerFormatter r25, androidx.compose.ui.Modifier r26, androidx.compose.runtime.Composer r27, int r28, int r29) {
            r21 = this;
            r14 = r25
            r15 = r28
            r0 = -1611069472(0xffffffff9ff907e0, float:-1.0546863E-19)
            r1 = r27
            androidx.compose.runtime.Composer r13 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(DateRangePickerHeadline)P(4,3,1:c#material3.DisplayMode)363@16696L47,364@16770L45,373@17203L30,374@17268L28,365@16824L534:DateRangePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r1)
            r1 = r29 & 1
            if (r1 == 0) goto L1b
            r1 = r15 | 6
            r12 = r22
            goto L2d
        L1b:
            r1 = r15 & 6
            r12 = r22
            if (r1 != 0) goto L2c
            boolean r1 = r13.changed(r12)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r15
            goto L2d
        L2c:
            r1 = r15
        L2d:
            r2 = r29 & 2
            if (r2 == 0) goto L36
            r1 = r1 | 48
            r11 = r23
            goto L48
        L36:
            r2 = r15 & 48
            r11 = r23
            if (r2 != 0) goto L48
            boolean r2 = r13.changed(r11)
            if (r2 == 0) goto L45
            r2 = 32
            goto L47
        L45:
            r2 = 16
        L47:
            r1 = r1 | r2
        L48:
            r2 = r29 & 4
            if (r2 == 0) goto L51
            r1 = r1 | 384(0x180, float:5.38E-43)
            r10 = r24
            goto L63
        L51:
            r2 = r15 & 384(0x180, float:5.38E-43)
            r10 = r24
            if (r2 != 0) goto L63
            boolean r2 = r13.changed(r10)
            if (r2 == 0) goto L60
            r2 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r2 = 128(0x80, float:1.8E-43)
        L62:
            r1 = r1 | r2
        L63:
            r2 = r29 & 8
            if (r2 == 0) goto L6a
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L83
        L6a:
            r2 = r15 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L83
            r2 = r15 & 4096(0x1000, float:5.74E-42)
            if (r2 != 0) goto L77
            boolean r2 = r13.changed(r14)
            goto L7b
        L77:
            boolean r2 = r13.changedInstance(r14)
        L7b:
            if (r2 == 0) goto L80
            r2 = 2048(0x800, float:2.87E-42)
            goto L82
        L80:
            r2 = 1024(0x400, float:1.435E-42)
        L82:
            r1 = r1 | r2
        L83:
            r2 = r29 & 16
            if (r2 == 0) goto L8a
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L9d
        L8a:
            r3 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto L9d
            r3 = r26
            boolean r4 = r13.changed(r3)
            if (r4 == 0) goto L99
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L9b
        L99:
            r4 = 8192(0x2000, float:1.148E-41)
        L9b:
            r1 = r1 | r4
            goto L9f
        L9d:
            r3 = r26
        L9f:
            r4 = r29 & 32
            r5 = 196608(0x30000, float:2.75506E-40)
            if (r4 == 0) goto La9
            r1 = r1 | r5
            r9 = r21
            goto Lbb
        La9:
            r4 = r15 & r5
            r9 = r21
            if (r4 != 0) goto Lbb
            boolean r4 = r13.changed(r9)
            if (r4 == 0) goto Lb8
            r4 = 131072(0x20000, float:1.83671E-40)
            goto Lba
        Lb8:
            r4 = 65536(0x10000, float:9.1835E-41)
        Lba:
            r1 = r1 | r4
        Lbb:
            r4 = 74899(0x12493, float:1.04956E-40)
            r4 = r4 & r1
            r5 = 74898(0x12492, float:1.04954E-40)
            if (r4 != r5) goto Ld3
            boolean r4 = r13.getSkipping()
            if (r4 != 0) goto Lcb
            goto Ld3
        Lcb:
            r13.skipToGroupEnd()
            r6 = r3
            r17 = r13
            goto L168
        Ld3:
            if (r2 == 0) goto Ldc
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r16 = r2
            goto Lde
        Ldc:
            r16 = r3
        Lde:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto Lea
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline (DateRangePicker.kt:362)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        Lea:
            androidx.compose.material3.internal.Strings$Companion r0 = androidx.compose.material3.internal.Strings.Companion
            int r0 = androidx.compose.material3.R.string.m3c_date_range_picker_start_headline
            int r0 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r0)
            r2 = 0
            java.lang.String r6 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r0, r13, r2)
            androidx.compose.material3.internal.Strings$Companion r0 = androidx.compose.material3.internal.Strings.Companion
            int r0 = androidx.compose.material3.R.string.m3c_date_range_picker_end_headline
            int r0 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r0)
            java.lang.String r7 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r0, r13, r2)
            androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1 r0 = new androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
            r0.<init>(r6)
            r2 = 482821121(0x1cc74401, float:1.3186294E-21)
            r3 = 1
            r4 = 54
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r3, r0, r13, r4)
            r8 = r0
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2 r0 = new androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
            r0.<init>(r7)
            r2 = -1522669758(0xffffffffa53de742, float:-1.647149E-16)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r3, r0, r13, r4)
            r17 = r0
            kotlin.jvm.functions.Function2 r17 = (kotlin.jvm.functions.Function2) r17
            androidx.compose.material3.ComposableSingletons$DateRangePickerKt r0 = androidx.compose.material3.ComposableSingletons$DateRangePickerKt.INSTANCE
            kotlin.jvm.functions.Function2 r18 = r0.m1644getLambda1$material3_release()
            r0 = r1 & 14
            r2 = 918552576(0x36c00000, float:5.722046E-6)
            r0 = r0 | r2
            r2 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r2
            r2 = r1 & 896(0x380, float:1.256E-42)
            r0 = r0 | r2
            r2 = r1 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r2
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r1
            r19 = r0 | r2
            int r0 = r1 >> 15
            r20 = r0 & 14
            r0 = r21
            r1 = r22
            r2 = r23
            r3 = r24
            r4 = r25
            r5 = r16
            r9 = r17
            r10 = r18
            r11 = r13
            r12 = r19
            r17 = r13
            r13 = r20
            r0.m1718DateRangePickerHeadline0YIUgSQ(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L166
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L166:
            r6 = r16
        L168:
            androidx.compose.runtime.ScopeUpdateScope r9 = r17.endRestartGroup()
            if (r9 == 0) goto L187
            androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$3 r10 = new androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$3
            r0 = r10
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            r5 = r25
            r7 = r28
            r8 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r9.updateScope(r10)
        L187:
            return
    }

    /* renamed from: DateRangePickerTitle-hOD91z4  reason: not valid java name */
    public final void m1721DateRangePickerTitlehOD91z4(int r30, androidx.compose.ui.Modifier r31, androidx.compose.runtime.Composer r32, int r33, int r34) {
            r29 = this;
            r2 = r30
            r0 = -1412719908(0xffffffffabcb9adc, float:-1.4467E-12)
            r1 = r32
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r3 = "C(DateRangePickerTitle)P(0:c#material3.DisplayMode):DateRangePicker.kt#uh7d8r"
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
            java.lang.String r4 = "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerTitle (DateRangePicker.kt:334)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r6, r3, r4)
        L70:
            androidx.compose.material3.DisplayMode$Companion r0 = androidx.compose.material3.DisplayMode.Companion
            int r0 = r0.m1749getPickerjFl4v0()
            boolean r0 = androidx.compose.material3.DisplayMode.m1744equalsimpl0(r2, r0)
            r3 = 0
            if (r0 == 0) goto Lbf
            r0 = 980462952(0x3a70ad68, float:9.181113E-4)
            r1.startReplaceGroup(r0)
            java.lang.String r0 = "337@15482L48,337@15477L75"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r0)
            androidx.compose.material3.internal.Strings$Companion r0 = androidx.compose.material3.internal.Strings.Companion
            int r0 = androidx.compose.material3.R.string.m3c_date_range_picker_title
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
            r0 = 980466951(0x3a70bd07, float:9.1834407E-4)
            r1.startReplaceGroup(r0)
            java.lang.String r0 = "339@15607L47,339@15602L74"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r0)
            androidx.compose.material3.internal.Strings$Companion r0 = androidx.compose.material3.internal.Strings.Companion
            int r0 = androidx.compose.material3.R.string.m3c_date_range_input_title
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
            r0 = 329785445(0x13a82065, float:4.2441106E-27)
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
            androidx.compose.material3.DateRangePickerDefaults$DateRangePickerTitle$1 r7 = new androidx.compose.material3.DateRangePickerDefaults$DateRangePickerTitle$1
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
}
