package androidx.compose.material3;
/* compiled from: ExposedDropdownMenu.android.kt */
@kotlin.Metadata(d1 = {"\u0000r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aQ\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0002\u0010\u000f\u001a+\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H\u0003¢\u0006\u0002\u0010\u0017\u001a\"\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u0019H\u0002\u001aV\u0010\u001e\u001a\u00020\n*\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010&H\u0002ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001a\u000e\u0010)\u001a\u00020\u001b*\u0004\u0018\u00010*H\u0002\u001a\f\u0010+\u001a\u00020\u001b*\u00020\u0012H\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006,²\u0006\f\u0010-\u001a\u0004\u0018\u00010*X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\u0019X\u008a\u008e\u0002"}, d2 = {"ExposedDropdownMenuItemHorizontalPadding", "Landroidx/compose/ui/unit/Dp;", "F", "ExposedDropdownMenuBox", "", "expanded", "", "onExpandedChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Landroidx/compose/material3/ExposedDropdownMenuBoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "SoftKeyboardListener", "view", "Landroid/view/View;", "density", "Landroidx/compose/ui/unit/Density;", "onKeyboardVisibilityChange", "Lkotlin/Function0;", "(Landroid/view/View;Landroidx/compose/ui/unit/Density;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "calculateMaxHeight", "", "windowBounds", "Landroidx/compose/ui/geometry/Rect;", "anchorBounds", "verticalMargin", "expandable", "anchorType", "Landroidx/compose/material3/MenuAnchorType;", "expandedDescription", "", "collapsedDescription", "toggleDescription", "keyboardController", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "expandable-Gq7TBQ4", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/platform/SoftwareKeyboardController;)Landroidx/compose/ui/Modifier;", "getAnchorBounds", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getWindowBounds", "material3_release", "anchorCoordinates", "anchorWidth", "menuMaxHeight"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ExposedDropdownMenu_androidKt {
    private static final float ExposedDropdownMenuItemHorizontalPadding = 0.0f;

    static {
            r0 = 16
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuItemHorizontalPadding = r0
            return
    }

    public static final void ExposedDropdownMenuBox(boolean r30, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r31, androidx.compose.ui.Modifier r32, kotlin.jvm.functions.Function3<? super androidx.compose.material3.ExposedDropdownMenuBoxScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.runtime.Composer r34, int r35, int r36) {
            r11 = r30
            r12 = r31
            r13 = r33
            r14 = r35
            r0 = 2067579792(0x7b3cc390, float:9.801183E35)
            r1 = r34
            androidx.compose.runtime.Composer r15 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(ExposedDropdownMenuBox)P(1,3,2)140@6498L7,141@6531L7,142@6570L7,146@6683L53,147@6760L33,148@6819L33,150@6879L29,151@6970L7,152@7008L31,153@7071L32,154@7132L37,155@7196L62,158@7284L2210,200@9543L361,199@9500L442,225@10317L47,225@10306L58,229@10529L27,229@10497L59:ExposedDropdownMenu.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r1)
            r1 = r36 & 1
            r2 = 2
            if (r1 == 0) goto L1e
            r1 = r14 | 6
            goto L2e
        L1e:
            r1 = r14 & 6
            if (r1 != 0) goto L2d
            boolean r1 = r15.changed(r11)
            if (r1 == 0) goto L2a
            r1 = 4
            goto L2b
        L2a:
            r1 = r2
        L2b:
            r1 = r1 | r14
            goto L2e
        L2d:
            r1 = r14
        L2e:
            r3 = r36 & 2
            if (r3 == 0) goto L35
            r1 = r1 | 48
            goto L45
        L35:
            r3 = r14 & 48
            if (r3 != 0) goto L45
            boolean r3 = r15.changedInstance(r12)
            if (r3 == 0) goto L42
            r3 = 32
            goto L44
        L42:
            r3 = 16
        L44:
            r1 = r1 | r3
        L45:
            r3 = r36 & 4
            if (r3 == 0) goto L4c
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L5f
        L4c:
            r4 = r14 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L5f
            r4 = r32
            boolean r5 = r15.changed(r4)
            if (r5 == 0) goto L5b
            r5 = 256(0x100, float:3.59E-43)
            goto L5d
        L5b:
            r5 = 128(0x80, float:1.8E-43)
        L5d:
            r1 = r1 | r5
            goto L61
        L5f:
            r4 = r32
        L61:
            r5 = r36 & 8
            if (r5 == 0) goto L68
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L78
        L68:
            r5 = r14 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L78
            boolean r5 = r15.changedInstance(r13)
            if (r5 == 0) goto L75
            r5 = 2048(0x800, float:2.87E-42)
            goto L77
        L75:
            r5 = 1024(0x400, float:1.435E-42)
        L77:
            r1 = r1 | r5
        L78:
            r8 = r1
            r1 = r8 & 1171(0x493, float:1.641E-42)
            r5 = 1170(0x492, float:1.64E-42)
            if (r1 != r5) goto L8f
            boolean r1 = r15.getSkipping()
            if (r1 != 0) goto L86
            goto L8f
        L86:
            r15.skipToGroupEnd()
            r3 = r4
            r1 = r11
            r5 = r12
            r4 = r13
            goto L42b
        L8f:
            if (r3 == 0) goto L97
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r7 = r1
            goto L98
        L97:
            r7 = r4
        L98:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto La4
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.ExposedDropdownMenuBox (ExposedDropdownMenu.android.kt:139)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r8, r1, r3)
        La4:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r3)
            java.lang.Object r0 = r15.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            android.content.res.Configuration r0 = (android.content.res.Configuration) r0
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r3)
            java.lang.Object r4 = r15.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r6 = r4
            android.view.View r6 = (android.view.View) r6
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r3)
            java.lang.Object r4 = r15.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r5 = r4
            androidx.compose.ui.unit.Density r5 = (androidx.compose.ui.unit.Density) r5
            float r4 = androidx.compose.material3.MenuKt.getMenuVerticalMargin()
            int r4 = r5.mo367roundToPx0680j_4(r4)
            r9 = 426259219(0x19683313, float:1.2004433E-23)
            java.lang.String r10 = "CC(remember):ExposedDropdownMenu.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r9, r10)
            java.lang.Object r9 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r17 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r17.getEmpty()
            r17 = r4
            r4 = 0
            if (r9 != r1) goto L107
            androidx.compose.runtime.MutableState r9 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r4, r2, r4)
            r15.updateRememberedValue(r9)
        L107:
            androidx.compose.runtime.MutableState r9 = (androidx.compose.runtime.MutableState) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r1 = 426261663(0x19683c9f, float:1.2006361E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r10)
            java.lang.Object r1 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r18 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r18.getEmpty()
            r4 = 0
            if (r1 != r2) goto L126
            androidx.compose.runtime.MutableIntState r1 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r4)
            r15.updateRememberedValue(r1)
        L126:
            r20 = r1
            androidx.compose.runtime.MutableIntState r20 = (androidx.compose.runtime.MutableIntState) r20
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r1 = 426263551(0x196843ff, float:1.20078506E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r10)
            java.lang.Object r1 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r1 != r2) goto L146
            androidx.compose.runtime.MutableIntState r1 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r4)
            r15.updateRememberedValue(r1)
        L146:
            r2 = r1
            androidx.compose.runtime.MutableIntState r2 = (androidx.compose.runtime.MutableIntState) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r1 = 426265467(0x19684b7b, float:1.2009362E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r10)
            java.lang.Object r1 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r21 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r21.getEmpty()
            if (r1 != r4) goto L166
            androidx.compose.ui.focus.FocusRequester r1 = new androidx.compose.ui.focus.FocusRequester
            r1.<init>()
            r15.updateRememberedValue(r1)
        L166:
            r4 = r1
            androidx.compose.ui.focus.FocusRequester r4 = (androidx.compose.ui.focus.FocusRequester) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalSoftwareKeyboardController()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            r21 = r2
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r2, r3)
            java.lang.Object r1 = r15.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r23 = r1
            androidx.compose.ui.platform.SoftwareKeyboardController r23 = (androidx.compose.ui.platform.SoftwareKeyboardController) r23
            androidx.compose.material3.internal.Strings$Companion r1 = androidx.compose.material3.internal.Strings.Companion
            int r1 = androidx.compose.material3.R.string.m3c_dropdown_menu_expanded
            int r1 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r1)
            r3 = 0
            java.lang.String r22 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r1, r15, r3)
            androidx.compose.material3.internal.Strings$Companion r1 = androidx.compose.material3.internal.Strings.Companion
            int r1 = androidx.compose.material3.R.string.m3c_dropdown_menu_collapsed
            int r1 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r1)
            java.lang.String r24 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r1, r15, r3)
            androidx.compose.material3.internal.Strings$Companion r1 = androidx.compose.material3.internal.Strings.Companion
            int r1 = androidx.compose.material3.R.string.m3c_dropdown_menu_toggle
            int r1 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r1)
            java.lang.String r25 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r1, r15, r3)
            r1 = 426275644(0x1968733c, float:1.201739E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r10)
            java.lang.Object r1 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r1 != r2) goto L1cf
            androidx.compose.material3.MenuAnchorType$Companion r1 = androidx.compose.material3.MenuAnchorType.Companion
            java.lang.String r1 = r1.m1905getPrimaryNotEditableMg6Rgbw()
            androidx.compose.material3.MenuAnchorType r1 = androidx.compose.material3.MenuAnchorType.m1897boximpl(r1)
            r2 = 2
            r3 = 0
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r3, r2, r3)
            r15.updateRememberedValue(r1)
        L1cf:
            r19 = r1
            androidx.compose.runtime.MutableState r19 = (androidx.compose.runtime.MutableState) r19
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r1 = 426280608(0x196886a0, float:1.2021306E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r10)
            r3 = r8 & 14
            r26 = 1
            r2 = 4
            if (r3 != r2) goto L1e6
            r1 = r26
            goto L1e7
        L1e6:
            r1 = 0
        L1e7:
            r14 = r8 & 112(0x70, float:1.57E-43)
            r32 = r9
            r9 = 32
            if (r14 != r9) goto L1f2
            r16 = r26
            goto L1f4
        L1f2:
            r16 = 0
        L1f4:
            r1 = r1 | r16
            boolean r0 = r15.changed(r0)
            r0 = r0 | r1
            boolean r1 = r15.changed(r6)
            r0 = r0 | r1
            boolean r1 = r15.changed(r5)
            r0 = r0 | r1
            java.lang.Object r1 = r15.rememberedValue()
            if (r0 != 0) goto L229
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L214
            goto L229
        L214:
            r24 = r32
            r22 = r3
            r28 = r4
            r29 = r5
            r11 = r6
            r25 = r7
            r23 = r8
            r13 = r10
            r27 = r14
            r14 = r17
            r34 = r21
            goto L261
        L229:
            androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1 r1 = new androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1
            r0 = r1
            r12 = r1
            r1 = r4
            r16 = r2
            r34 = r21
            r2 = r30
            r27 = r14
            r18 = 0
            r14 = r3
            r3 = r22
            r28 = r4
            r22 = r14
            r14 = r17
            r4 = r24
            r29 = r5
            r5 = r25
            r11 = r6
            r6 = r23
            r13 = r7
            r7 = r19
            r23 = r8
            r8 = r31
            r24 = r32
            r9 = r20
            r25 = r13
            r13 = r10
            r10 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r15.updateRememberedValue(r12)
            r1 = r12
        L261:
            androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1 r1 = (androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r0 = 426351047(0x196999c7, float:1.2076873E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r13)
            boolean r0 = r15.changedInstance(r11)
            boolean r2 = r15.changed(r14)
            r0 = r0 | r2
            java.lang.Object r2 = r15.rememberedValue()
            if (r0 != 0) goto L283
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto L298
        L283:
            androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$1$1 r0 = new androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$1$1
            r16 = r0
            r17 = r11
            r18 = r14
            r19 = r24
            r21 = r34
            r16.<init>(r17, r18, r19, r20, r21)
            r2 = r0
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r15.updateRememberedValue(r2)
        L298:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r4 = r25
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(r4, r2)
            r2 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r2, r3)
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r2 = r2.getTopStart()
            r3 = 0
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r2, r3)
            r5 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r6 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r5, r6)
            int r5 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r15, r3)
            androidx.compose.runtime.CompositionLocalMap r3 = r15.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r15, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r6 = r6.getConstructor()
            r7 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r8 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r7, r8)
            androidx.compose.runtime.Applier r7 = r15.getApplier()
            boolean r7 = r7 instanceof androidx.compose.runtime.Applier
            if (r7 != 0) goto L2e3
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L2e3:
            r15.startReusableNode()
            boolean r7 = r15.getInserting()
            if (r7 == 0) goto L2f0
            r15.createNode(r6)
            goto L2f3
        L2f0:
            r15.useNode()
        L2f3:
            androidx.compose.runtime.Composer r6 = androidx.compose.runtime.Updater.m3333constructorimpl(r15)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r2, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r3, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r3 = r6.getInserting()
            if (r3 != 0) goto L323
            java.lang.Object r3 = r6.rememberedValue()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r7)
            if (r3 != 0) goto L331
        L323:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r6.updateRememberedValue(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r6.apply(r3, r2)
        L331:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r0, r2)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r2 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r2)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = -615130921(0xffffffffdb55d8d7, float:-6.019259E16)
            java.lang.String r2 = "C211@9927L9:ExposedDropdownMenu.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r2)
            int r0 = r23 >> 6
            r0 = r0 & 112(0x70, float:1.57E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = r4
            r4 = r33
            r4.invoke(r1, r15, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r15.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r0 = 426363998(0x1969cc5e, float:1.2087089E-23)
            r15.startReplaceGroup(r0)
            java.lang.String r0 = "215@10008L286,215@9972L322"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r0)
            r1 = r30
            r0 = r11
            if (r1 == 0) goto L3b5
            r3 = 426365852(0x1969d39c, float:1.2088552E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r3, r13)
            boolean r3 = r15.changedInstance(r0)
            boolean r5 = r15.changed(r14)
            r3 = r3 | r5
            java.lang.Object r5 = r15.rememberedValue()
            if (r3 != 0) goto L39b
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r5 != r3) goto L3aa
        L39b:
            androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$3$1 r3 = new androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$3$1
            r5 = r34
            r9 = r24
            r3.<init>(r0, r14, r9, r5)
            r5 = r3
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r15.updateRememberedValue(r5)
        L3aa:
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r3 = r29
            r6 = 0
            SoftKeyboardListener(r0, r3, r5, r15, r6)
        L3b5:
            r15.endReplaceGroup()
            r0 = 426375501(0x1969f94d, float:1.20961636E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r13)
            r0 = r22
            r3 = 4
            if (r0 != r3) goto L3c6
            r3 = r26
            goto L3c7
        L3c6:
            r3 = 0
        L3c7:
            java.lang.Object r5 = r15.rememberedValue()
            if (r3 != 0) goto L3d5
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r5 != r3) goto L3e2
        L3d5:
            androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$4$1 r3 = new androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$4$1
            r5 = r28
            r3.<init>(r1, r5)
            r5 = r3
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r15.updateRememberedValue(r5)
        L3e2:
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r3 = 0
            androidx.compose.runtime.EffectsKt.SideEffect(r5, r15, r3)
            r3 = 426382265(0x196a13b9, float:1.21014994E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r3, r13)
            r3 = r27
            r5 = 32
            if (r3 != r5) goto L3f8
            goto L3fa
        L3f8:
            r26 = 0
        L3fa:
            java.lang.Object r3 = r15.rememberedValue()
            if (r26 != 0) goto L40c
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r3 != r5) goto L409
            goto L40c
        L409:
            r5 = r31
            goto L418
        L40c:
            androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1 r3 = new androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1
            r5 = r31
            r3.<init>(r5)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r15.updateRememberedValue(r3)
        L418:
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r6 = 0
            androidx.activity.compose.BackHandlerKt.BackHandler(r1, r3, r15, r0, r6)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L42a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L42a:
            r3 = r2
        L42b:
            androidx.compose.runtime.ScopeUpdateScope r7 = r15.endRestartGroup()
            if (r7 == 0) goto L446
            androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$6 r8 = new androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$6
            r0 = r8
            r1 = r30
            r2 = r31
            r4 = r33
            r5 = r35
            r6 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r7.updateScope(r8)
        L446:
            return
    }

    private static final androidx.compose.ui.layout.LayoutCoordinates ExposedDropdownMenuBox$lambda$2(androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            return r0
    }

    private static final void ExposedDropdownMenuBox$lambda$3(androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> r0, androidx.compose.ui.layout.LayoutCoordinates r1) {
            r0.setValue(r1)
            return
    }

    private static final int ExposedDropdownMenuBox$lambda$5(androidx.compose.runtime.MutableIntState r0) {
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    private static final void ExposedDropdownMenuBox$lambda$6(androidx.compose.runtime.MutableIntState r0, int r1) {
            r0.setIntValue(r1)
            return
    }

    private static final int ExposedDropdownMenuBox$lambda$8(androidx.compose.runtime.MutableIntState r0) {
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    private static final void ExposedDropdownMenuBox$lambda$9(androidx.compose.runtime.MutableIntState r0, int r1) {
            r0.setIntValue(r1)
            return
    }

    private static final void SoftKeyboardListener(android.view.View r5, androidx.compose.ui.unit.Density r6, kotlin.jvm.functions.Function0<kotlin.Unit> r7, androidx.compose.runtime.Composer r8, int r9) {
            r0 = -1319522472(0xffffffffb159af58, float:-3.1677327E-9)
            androidx.compose.runtime.Composer r8 = r8.startRestartGroup(r0)
            java.lang.String r1 = "C(SoftKeyboardListener)P(2)240@10912L1420,240@10880L1452:ExposedDropdownMenu.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r1)
            r1 = r9 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r8.changedInstance(r5)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r9
            goto L1c
        L1b:
            r1 = r9
        L1c:
            r2 = r9 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r8.changed(r6)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r9 & 384(0x180, float:5.38E-43)
            r3 = 256(0x100, float:3.59E-43)
            if (r2 != 0) goto L3d
            boolean r2 = r8.changedInstance(r7)
            if (r2 == 0) goto L3a
            r2 = r3
            goto L3c
        L3a:
            r2 = 128(0x80, float:1.8E-43)
        L3c:
            r1 = r1 | r2
        L3d:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r2 != r4) goto L4e
            boolean r2 = r8.getSkipping()
            if (r2 != 0) goto L4a
            goto L4e
        L4a:
            r8.skipToGroupEnd()
            goto L9a
        L4e:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L5a
            r2 = -1
            java.lang.String r4 = "androidx.compose.material3.SoftKeyboardListener (ExposedDropdownMenu.android.kt:237)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r4)
        L5a:
            r0 = 1935200244(0x7358cff4, float:1.7177641E31)
            java.lang.String r2 = "CC(remember):ExposedDropdownMenu.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r2)
            boolean r0 = r8.changedInstance(r5)
            r2 = r1 & 896(0x380, float:1.256E-42)
            if (r2 != r3) goto L6c
            r2 = 1
            goto L6d
        L6c:
            r2 = 0
        L6d:
            r0 = r0 | r2
            java.lang.Object r2 = r8.rememberedValue()
            if (r0 != 0) goto L7c
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto L87
        L7c:
            androidx.compose.material3.ExposedDropdownMenu_androidKt$SoftKeyboardListener$1$1 r0 = new androidx.compose.material3.ExposedDropdownMenu_androidKt$SoftKeyboardListener$1$1
            r0.<init>(r5, r7)
            r2 = r0
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r8.updateRememberedValue(r2)
        L87:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r0 = r1 & 126(0x7e, float:1.77E-43)
            androidx.compose.runtime.EffectsKt.DisposableEffect(r5, r6, r2, r8, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L9a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L9a:
            androidx.compose.runtime.ScopeUpdateScope r8 = r8.endRestartGroup()
            if (r8 == 0) goto Laa
            androidx.compose.material3.ExposedDropdownMenu_androidKt$SoftKeyboardListener$2 r0 = new androidx.compose.material3.ExposedDropdownMenu_androidKt$SoftKeyboardListener$2
            r0.<init>(r5, r6, r7, r9)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r8.updateScope(r0)
        Laa:
            return
    }

    public static final /* synthetic */ androidx.compose.ui.layout.LayoutCoordinates access$ExposedDropdownMenuBox$lambda$2(androidx.compose.runtime.MutableState r0) {
            androidx.compose.ui.layout.LayoutCoordinates r0 = ExposedDropdownMenuBox$lambda$2(r0)
            return r0
    }

    public static final /* synthetic */ void access$ExposedDropdownMenuBox$lambda$3(androidx.compose.runtime.MutableState r0, androidx.compose.ui.layout.LayoutCoordinates r1) {
            ExposedDropdownMenuBox$lambda$3(r0, r1)
            return
    }

    public static final /* synthetic */ int access$ExposedDropdownMenuBox$lambda$5(androidx.compose.runtime.MutableIntState r0) {
            int r0 = ExposedDropdownMenuBox$lambda$5(r0)
            return r0
    }

    public static final /* synthetic */ void access$ExposedDropdownMenuBox$lambda$6(androidx.compose.runtime.MutableIntState r0, int r1) {
            ExposedDropdownMenuBox$lambda$6(r0, r1)
            return
    }

    public static final /* synthetic */ int access$ExposedDropdownMenuBox$lambda$8(androidx.compose.runtime.MutableIntState r0) {
            int r0 = ExposedDropdownMenuBox$lambda$8(r0)
            return r0
    }

    public static final /* synthetic */ void access$ExposedDropdownMenuBox$lambda$9(androidx.compose.runtime.MutableIntState r0, int r1) {
            ExposedDropdownMenuBox$lambda$9(r0, r1)
            return
    }

    public static final /* synthetic */ void access$SoftKeyboardListener(android.view.View r0, androidx.compose.ui.unit.Density r1, kotlin.jvm.functions.Function0 r2, androidx.compose.runtime.Composer r3, int r4) {
            SoftKeyboardListener(r0, r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ int access$calculateMaxHeight(androidx.compose.ui.geometry.Rect r0, androidx.compose.ui.geometry.Rect r1, int r2) {
            int r0 = calculateMaxHeight(r0, r1, r2)
            return r0
    }

    /* renamed from: access$expandable-Gq7TBQ4  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.Modifier m1771access$expandableGq7TBQ4(androidx.compose.ui.Modifier r0, boolean r1, kotlin.jvm.functions.Function0 r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, androidx.compose.ui.platform.SoftwareKeyboardController r7) {
            androidx.compose.ui.Modifier r0 = m1772expandableGq7TBQ4(r0, r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.geometry.Rect access$getAnchorBounds(androidx.compose.ui.layout.LayoutCoordinates r0) {
            androidx.compose.ui.geometry.Rect r0 = getAnchorBounds(r0)
            return r0
    }

    public static final /* synthetic */ float access$getExposedDropdownMenuItemHorizontalPadding$p() {
            float r0 = androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuItemHorizontalPadding
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.geometry.Rect access$getWindowBounds(android.view.View r0) {
            androidx.compose.ui.geometry.Rect r0 = getWindowBounds(r0)
            return r0
    }

    private static final int calculateMaxHeight(androidx.compose.ui.geometry.Rect r4, androidx.compose.ui.geometry.Rect r5, int r6) {
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            float r1 = r4.getTop()
            float r6 = (float) r6
            float r1 = r1 + r6
            float r2 = r4.getBottom()
            float r2 = r2 - r6
            float r6 = r5.getTop()
            float r3 = r4.getBottom()
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 > 0) goto L3b
            float r6 = r5.getBottom()
            float r4 = r4.getTop()
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 >= 0) goto L28
            goto L3b
        L28:
            float r4 = r5.getTop()
            float r4 = r4 - r1
            float r5 = r5.getBottom()
            float r2 = r2 - r5
            float r4 = java.lang.Math.max(r4, r2)
            int r4 = kotlin.math.MathKt.roundToInt(r4)
            goto L40
        L3b:
            float r2 = r2 - r1
            int r4 = kotlin.math.MathKt.roundToInt(r2)
        L40:
            int r4 = java.lang.Math.max(r4, r0)
            return r4
    }

    /* renamed from: expandable-Gq7TBQ4  reason: not valid java name */
    private static final androidx.compose.ui.Modifier m1772expandableGq7TBQ4(androidx.compose.ui.Modifier r11, boolean r12, kotlin.jvm.functions.Function0<kotlin.Unit> r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, androidx.compose.ui.platform.SoftwareKeyboardController r18) {
            r6 = r13
            androidx.compose.material3.ExposedDropdownMenu_androidKt$expandable$1 r0 = new androidx.compose.material3.ExposedDropdownMenu_androidKt$expandable$1
            r8 = 0
            r1 = r14
            r0.<init>(r14, r13, r8)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r2 = r11
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r11, r13, r0)
            androidx.compose.material3.ExposedDropdownMenu_androidKt$expandable$2 r10 = new androidx.compose.material3.ExposedDropdownMenu_androidKt$expandable$2
            r0 = r10
            r2 = r12
            r3 = r15
            r4 = r16
            r5 = r17
            r7 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r0 = 1
            r1 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r9, r1, r10, r0, r8)
            return r0
    }

    private static final androidx.compose.ui.geometry.Rect getAnchorBounds(androidx.compose.ui.layout.LayoutCoordinates r4) {
            if (r4 != 0) goto L9
            androidx.compose.ui.geometry.Rect$Companion r4 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r4 = r4.getZero()
            goto L19
        L9:
            long r0 = androidx.compose.ui.layout.LayoutCoordinatesKt.positionInWindow(r4)
            long r2 = r4.mo5183getSizeYbymL2g()
            long r2 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r2)
            androidx.compose.ui.geometry.Rect r4 = androidx.compose.ui.geometry.RectKt.m3639Recttz77jQw(r0, r2)
        L19:
            return r4
    }

    private static final androidx.compose.ui.geometry.Rect getWindowBounds(android.view.View r1) {
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r1.getWindowVisibleDisplayFrame(r0)
            androidx.compose.ui.geometry.Rect r1 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r0)
            return r1
    }
}
