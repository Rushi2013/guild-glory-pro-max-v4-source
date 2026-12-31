package androidx.compose.ui.window;
/* compiled from: AndroidPopup.android.kt */
@kotlin.Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aU\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0011\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u0012H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001aD\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0011\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0002\u0010\u0017\u001a(\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00022\u0011\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u0012H\u0001¢\u0006\u0002\u0010\u001a\u001a+\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0013\b\b\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u0012H\u0083\b¢\u0006\u0002\u0010\u001e\u001a \u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020!H\u0002\u001a\u001c\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020'2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0002H\u0007\u001a\u0014\u0010)\u001a\u00020\u0006*\u00020\u00102\u0006\u0010*\u001a\u00020!H\u0002\u001a\f\u0010+\u001a\u00020!*\u00020'H\u0000\u001a\f\u0010,\u001a\u00020-*\u00020.H\u0002\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006/²\u0006\u0015\u00100\u001a\r\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u0012X\u008a\u0084\u0002"}, d2 = {"LocalPopupTestTag", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "getLocalPopupTestTag", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "PopupPropertiesBaseFlags", "", "Popup", "", "alignment", "Landroidx/compose/ui/Alignment;", "offset", "Landroidx/compose/ui/unit/IntOffset;", "onDismissRequest", "Lkotlin/Function0;", "properties", "Landroidx/compose/ui/window/PopupProperties;", "content", "Landroidx/compose/runtime/Composable;", "Popup-K5zGePQ", "(Landroidx/compose/ui/Alignment;JLkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/PopupProperties;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "popupPositionProvider", "Landroidx/compose/ui/window/PopupPositionProvider;", "(Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/PopupProperties;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "PopupTestTag", "tag", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "SimpleStack", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "createFlags", "focusable", "", "securePolicy", "Landroidx/compose/ui/window/SecureFlagPolicy;", "clippingEnabled", "isPopupLayout", "view", "Landroid/view/View;", "testTag", "flagsWithSecureFlagInherited", "isParentFlagSecureEnabled", "isFlagSecureEnabled", "toIntBounds", "Landroidx/compose/ui/unit/IntRect;", "Landroid/graphics/Rect;", "ui_release", "currentContent"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidPopup_androidKt {
    private static final androidx.compose.runtime.ProvidableCompositionLocal<java.lang.String> LocalPopupTestTag = null;
    private static final int PopupPropertiesBaseFlags = 262144;

    static {
            androidx.compose.ui.window.AndroidPopup_androidKt$LocalPopupTestTag$1 r0 = androidx.compose.ui.window.AndroidPopup_androidKt$LocalPopupTestTag$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r1 = 1
            r2 = 0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.compositionLocalOf$default(r2, r0, r1, r2)
            androidx.compose.ui.window.AndroidPopup_androidKt.LocalPopupTestTag = r0
            return
    }

    public static final void Popup(androidx.compose.ui.window.PopupPositionProvider r35, kotlin.jvm.functions.Function0<kotlin.Unit> r36, androidx.compose.ui.window.PopupProperties r37, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r38, androidx.compose.runtime.Composer r39, int r40, int r41) {
            r11 = r35
            r12 = r38
            r13 = r40
            r0 = -830247068(0xffffffffce836f64, float:-1.1025577E9)
            r1 = r39
            androidx.compose.runtime.Composer r14 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(Popup)P(2,1,3)303@13293L7,304@13332L7,305@13376L7,306@13431L7,307@13467L28,308@13522L29,309@13570L38,310@13631L944,338@14611L387,338@14581L417,353@15015L218,353@15004L229,362@15279L126,362@15239L166,374@15996L147,374@15968L175,387@16413L573,395@16993L99,384@16321L771:AndroidPopup.android.kt#2oxthz"
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r1)
            r1 = r41 & 1
            if (r1 == 0) goto L1b
            r1 = r13 | 6
            goto L2b
        L1b:
            r1 = r13 & 6
            if (r1 != 0) goto L2a
            boolean r1 = r14.changed(r11)
            if (r1 == 0) goto L27
            r1 = 4
            goto L28
        L27:
            r1 = 2
        L28:
            r1 = r1 | r13
            goto L2b
        L2a:
            r1 = r13
        L2b:
            r2 = r41 & 2
            r10 = 32
            if (r2 == 0) goto L34
            r1 = r1 | 48
            goto L46
        L34:
            r3 = r13 & 48
            if (r3 != 0) goto L46
            r3 = r36
            boolean r4 = r14.changedInstance(r3)
            if (r4 == 0) goto L42
            r4 = r10
            goto L44
        L42:
            r4 = 16
        L44:
            r1 = r1 | r4
            goto L48
        L46:
            r3 = r36
        L48:
            r4 = r41 & 4
            r9 = 256(0x100, float:3.59E-43)
            if (r4 == 0) goto L51
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L63
        L51:
            r5 = r13 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L63
            r5 = r37
            boolean r6 = r14.changed(r5)
            if (r6 == 0) goto L5f
            r6 = r9
            goto L61
        L5f:
            r6 = 128(0x80, float:1.8E-43)
        L61:
            r1 = r1 | r6
            goto L65
        L63:
            r5 = r37
        L65:
            r6 = r41 & 8
            if (r6 == 0) goto L6c
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7c
        L6c:
            r6 = r13 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L7c
            boolean r6 = r14.changedInstance(r12)
            if (r6 == 0) goto L79
            r6 = 2048(0x800, float:2.87E-42)
            goto L7b
        L79:
            r6 = 1024(0x400, float:1.435E-42)
        L7b:
            r1 = r1 | r6
        L7c:
            r8 = r1
            r1 = r8 & 1171(0x493, float:1.641E-42)
            r6 = 1170(0x492, float:1.64E-42)
            if (r1 != r6) goto L91
            boolean r1 = r14.getSkipping()
            if (r1 != 0) goto L8a
            goto L91
        L8a:
            r14.skipToGroupEnd()
            r2 = r3
            r3 = r5
            goto L3ac
        L91:
            r7 = 0
            if (r2 == 0) goto L97
            r22 = r7
            goto L99
        L97:
            r22 = r3
        L99:
            if (r4 == 0) goto Laf
            androidx.compose.ui.window.PopupProperties r1 = new androidx.compose.ui.window.PopupProperties
            r28 = 15
            r29 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r23 = r1
            r23.<init>(r24, r25, r26, r27, r28, r29)
            goto Lb1
        Laf:
            r23 = r5
        Lb1:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lbd
            r1 = -1
            java.lang.String r2 = "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:302)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r8, r1, r2)
        Lbd:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r2 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r1, r2)
            java.lang.Object r0 = r14.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            r16 = r0
            android.view.View r16 = (android.view.View) r16
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r1, r2)
            java.lang.Object r0 = r14.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            r17 = r0
            androidx.compose.ui.unit.Density r17 = (androidx.compose.ui.unit.Density) r17
            androidx.compose.runtime.ProvidableCompositionLocal<java.lang.String> r0 = androidx.compose.ui.window.AndroidPopup_androidKt.LocalPopupTestTag
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r1, r2)
            java.lang.Object r0 = r14.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            java.lang.String r0 = (java.lang.String) r0
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r3 = (androidx.compose.runtime.CompositionLocal) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r1, r2)
            java.lang.Object r1 = r14.consume(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            r6 = r1
            androidx.compose.ui.unit.LayoutDirection r6 = (androidx.compose.ui.unit.LayoutDirection) r6
            r5 = 0
            androidx.compose.runtime.CompositionContext r4 = androidx.compose.runtime.ComposablesKt.rememberCompositionContext(r14, r5)
            int r1 = r8 >> 9
            r1 = r1 & 14
            androidx.compose.runtime.State r3 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r12, r14, r1)
            java.lang.Object[] r1 = new java.lang.Object[r5]
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1 r2 = androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1.INSTANCE
            r18 = r2
            kotlin.jvm.functions.Function0 r18 = (kotlin.jvm.functions.Function0) r18
            r19 = 3072(0xc00, float:4.305E-42)
            r20 = 6
            r2 = 0
            r21 = 0
            r15 = r3
            r3 = r21
            r30 = r4
            r4 = r18
            r5 = r14
            r31 = r6
            r6 = r19
            r7 = r20
            java.lang.Object r1 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r1, r2, r3, r4, r5, r6, r7)
            r7 = r1
            java.util.UUID r7 = (java.util.UUID) r7
            r1 = -1370792809(0xffffffffae4b5c97, float:-4.6239092E-11)
            java.lang.String r6 = "CC(remember):AndroidPopup.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r1, r6)
            java.lang.Object r1 = r14.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            r5 = 1
            if (r1 != r2) goto L195
            androidx.compose.ui.window.PopupLayout r4 = new androidx.compose.ui.window.PopupLayout
            r18 = 128(0x80, float:1.8E-43)
            r19 = 0
            r20 = 0
            r2 = r0
            r0 = r4
            r1 = r22
            r36 = r2
            r2 = r23
            r3 = r36
            r32 = r4
            r4 = r16
            r5 = r17
            r33 = r6
            r6 = r35
            r34 = r8
            r8 = r20
            r9 = r18
            r12 = r10
            r10 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1 r0 = new androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1
            r1 = r32
            r0.<init>(r1, r15)
            r2 = 1302892335(0x4da88f2f, float:3.534945E8)
            r3 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r2, r3, r0)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r2 = r30
            r1.setContent(r2, r0)
            r14.updateRememberedValue(r1)
            goto L19d
        L195:
            r36 = r0
            r3 = r5
            r33 = r6
            r34 = r8
            r12 = r10
        L19d:
            androidx.compose.ui.window.PopupLayout r1 = (androidx.compose.ui.window.PopupLayout) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            r0 = -1370762006(0xffffffffae4bd4ea, float:-4.6345962E-11)
            r2 = r33
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r0, r2)
            boolean r0 = r14.changedInstance(r1)
            r4 = r34
            r5 = r4 & 112(0x70, float:1.57E-43)
            if (r5 != r12) goto L1b6
            r6 = r3
            goto L1b7
        L1b6:
            r6 = 0
        L1b7:
            r0 = r0 | r6
            r6 = r4 & 896(0x380, float:1.256E-42)
            r7 = 256(0x100, float:3.59E-43)
            if (r6 != r7) goto L1c0
            r8 = r3
            goto L1c1
        L1c0:
            r8 = 0
        L1c1:
            r0 = r0 | r8
            r8 = r36
            boolean r9 = r14.changed(r8)
            r0 = r0 | r9
            r9 = r31
            boolean r10 = r14.changed(r9)
            r0 = r0 | r10
            java.lang.Object r10 = r14.rememberedValue()
            if (r0 != 0) goto L1de
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r10 != r0) goto L1f5
        L1de:
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1 r0 = new androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1
            r16 = r0
            r17 = r1
            r18 = r22
            r19 = r23
            r20 = r8
            r21 = r9
            r16.<init>(r17, r18, r19, r20, r21)
            r10 = r0
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r14.updateRememberedValue(r10)
        L1f5:
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            r0 = 0
            androidx.compose.runtime.EffectsKt.DisposableEffect(r1, r10, r14, r0)
            r10 = -1370749247(0xffffffffae4c06c1, float:-4.639023E-11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r10, r2)
            boolean r10 = r14.changedInstance(r1)
            if (r5 != r12) goto L20c
            r5 = r3
            goto L20d
        L20c:
            r5 = r0
        L20d:
            r5 = r5 | r10
            if (r6 != r7) goto L212
            r6 = r3
            goto L213
        L212:
            r6 = r0
        L213:
            r5 = r5 | r6
            boolean r6 = r14.changed(r8)
            r5 = r5 | r6
            boolean r6 = r14.changed(r9)
            r5 = r5 | r6
            java.lang.Object r6 = r14.rememberedValue()
            if (r5 != 0) goto L22c
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L243
        L22c:
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1 r5 = new androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
            r16 = r5
            r17 = r1
            r18 = r22
            r19 = r23
            r20 = r8
            r21 = r9
            r16.<init>(r17, r18, r19, r20, r21)
            r6 = r5
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            r14.updateRememberedValue(r6)
        L243:
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.runtime.EffectsKt.SideEffect(r6, r14, r0)
            r5 = -1370740891(0xffffffffae4c2765, float:-4.641922E-11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r5, r2)
            boolean r5 = r14.changedInstance(r1)
            r4 = r4 & 14
            r6 = 4
            if (r4 != r6) goto L25b
            goto L25c
        L25b:
            r3 = r0
        L25c:
            r3 = r3 | r5
            java.lang.Object r5 = r14.rememberedValue()
            if (r3 != 0) goto L26b
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r5 != r3) goto L276
        L26b:
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1 r3 = new androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
            r3.<init>(r1, r11)
            r5 = r3
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r14.updateRememberedValue(r5)
        L276:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.runtime.EffectsKt.DisposableEffect(r11, r5, r14, r4)
            r3 = -1370717926(0xffffffffae4c811a, float:-4.6498895E-11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r3, r2)
            boolean r3 = r14.changedInstance(r1)
            java.lang.Object r4 = r14.rememberedValue()
            if (r3 != 0) goto L296
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L2a2
        L296:
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1 r3 = new androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1
            r4 = 0
            r3.<init>(r1, r4)
            r4 = r3
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r14.updateRememberedValue(r4)
        L2a2:
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r1, r4, r14, r0)
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            r4 = -1370704156(0xffffffffae4cb6e4, float:-4.654667E-11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r4, r2)
            boolean r4 = r14.changedInstance(r1)
            java.lang.Object r5 = r14.rememberedValue()
            if (r4 != 0) goto L2c6
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r5 != r4) goto L2d1
        L2c6:
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1 r4 = new androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
            r4.<init>(r1)
            r5 = r4
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r14.updateRememberedValue(r5)
        L2d1:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(r3, r5)
            r4 = -1370686070(0xffffffffae4cfd8a, float:-4.6609418E-11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r4, r2)
            boolean r2 = r14.changedInstance(r1)
            boolean r4 = r14.changed(r9)
            r2 = r2 | r4
            java.lang.Object r4 = r14.rememberedValue()
            if (r2 != 0) goto L2f7
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r4 != r2) goto L302
        L2f7:
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1 r2 = new androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
            r2.<init>(r1, r9)
            r4 = r2
            androidx.compose.ui.layout.MeasurePolicy r4 = (androidx.compose.ui.layout.MeasurePolicy) r4
            r14.updateRememberedValue(r4)
        L302:
            androidx.compose.ui.layout.MeasurePolicy r4 = (androidx.compose.ui.layout.MeasurePolicy) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            r1 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r1, r2)
            int r0 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r14, r0)
            androidx.compose.runtime.CompositionLocalMap r1 = r14.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r14, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r3 = r3.getConstructor()
            r5 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r6 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r5, r6)
            androidx.compose.runtime.Applier r5 = r14.getApplier()
            boolean r5 = r5 instanceof androidx.compose.runtime.Applier
            if (r5 != 0) goto L334
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L334:
            r14.startReusableNode()
            boolean r5 = r14.getInserting()
            if (r5 == 0) goto L341
            r14.createNode(r3)
            goto L344
        L341:
            r14.useNode()
        L344:
            androidx.compose.runtime.Composer r3 = androidx.compose.runtime.Updater.m3333constructorimpl(r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r4, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r1, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r4 = r3.getInserting()
            if (r4 != 0) goto L374
            java.lang.Object r4 = r3.rememberedValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 != 0) goto L382
        L374:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            r3.updateRememberedValue(r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.apply(r0, r1)
        L382:
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r2, r0)
            r0 = 2112480445(0x7de9e4bd, float:3.8862225E37)
            java.lang.String r1 = "C:AndroidPopup.android.kt#2oxthz"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r0, r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            r14.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L3a8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3a8:
            r2 = r22
            r3 = r23
        L3ac:
            androidx.compose.runtime.ScopeUpdateScope r7 = r14.endRestartGroup()
            if (r7 == 0) goto L3c5
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$9 r8 = new androidx.compose.ui.window.AndroidPopup_androidKt$Popup$9
            r0 = r8
            r1 = r35
            r4 = r38
            r5 = r40
            r6 = r41
            r0.<init>(r1, r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r7.updateScope(r8)
        L3c5:
            return
    }

    private static final kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> Popup$lambda$1(androidx.compose.runtime.State<? extends kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>> r0) {
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            return r0
    }

    /* renamed from: Popup-K5zGePQ  reason: not valid java name */
    public static final void m6554PopupK5zGePQ(androidx.compose.ui.Alignment r24, long r25, kotlin.jvm.functions.Function0<kotlin.Unit> r27, androidx.compose.ui.window.PopupProperties r28, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.Composer r30, int r31, int r32) {
            r7 = r31
            r0 = 295309329(0x119a1011, float:2.4306818E-28)
            r1 = r30
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(Popup)P(!1,2:c#ui.unit.IntOffset,3,4)269@12290L128,276@12424L165:AndroidPopup.android.kt#2oxthz"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r32 & 1
            if (r2 == 0) goto L1a
            r4 = r7 | 6
            r5 = r4
            r4 = r24
            goto L2e
        L1a:
            r4 = r7 & 6
            if (r4 != 0) goto L2b
            r4 = r24
            boolean r5 = r1.changed(r4)
            if (r5 == 0) goto L28
            r5 = 4
            goto L29
        L28:
            r5 = 2
        L29:
            r5 = r5 | r7
            goto L2e
        L2b:
            r4 = r24
            r5 = r7
        L2e:
            r6 = r32 & 2
            if (r6 == 0) goto L35
            r5 = r5 | 48
            goto L48
        L35:
            r9 = r7 & 48
            if (r9 != 0) goto L48
            r9 = r25
            boolean r11 = r1.changed(r9)
            if (r11 == 0) goto L44
            r11 = 32
            goto L46
        L44:
            r11 = 16
        L46:
            r5 = r5 | r11
            goto L4a
        L48:
            r9 = r25
        L4a:
            r11 = r32 & 4
            if (r11 == 0) goto L51
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L64
        L51:
            r12 = r7 & 384(0x180, float:5.38E-43)
            if (r12 != 0) goto L64
            r12 = r27
            boolean r13 = r1.changedInstance(r12)
            if (r13 == 0) goto L60
            r13 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r13 = 128(0x80, float:1.8E-43)
        L62:
            r5 = r5 | r13
            goto L66
        L64:
            r12 = r27
        L66:
            r13 = r32 & 8
            if (r13 == 0) goto L6d
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            goto L80
        L6d:
            r14 = r7 & 3072(0xc00, float:4.305E-42)
            if (r14 != 0) goto L80
            r14 = r28
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto L7c
            r15 = 2048(0x800, float:2.87E-42)
            goto L7e
        L7c:
            r15 = 1024(0x400, float:1.435E-42)
        L7e:
            r5 = r5 | r15
            goto L82
        L80:
            r14 = r28
        L82:
            r15 = r32 & 16
            if (r15 == 0) goto L89
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            goto L9d
        L89:
            r15 = r7 & 24576(0x6000, float:3.4438E-41)
            if (r15 != 0) goto L9d
            r15 = r29
            boolean r16 = r1.changedInstance(r15)
            if (r16 == 0) goto L98
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L9a
        L98:
            r16 = 8192(0x2000, float:1.148E-41)
        L9a:
            r5 = r5 | r16
            goto L9f
        L9d:
            r15 = r29
        L9f:
            r8 = r5 & 9363(0x2493, float:1.312E-41)
            r3 = 9362(0x2492, float:1.3119E-41)
            if (r8 != r3) goto Lb4
            boolean r3 = r1.getSkipping()
            if (r3 != 0) goto Lac
            goto Lb4
        Lac:
            r1.skipToGroupEnd()
            r2 = r4
            r4 = r12
            r5 = r14
            goto L143
        Lb4:
            if (r2 == 0) goto Lbd
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r2 = r2.getTopStart()
            goto Lbe
        Lbd:
            r2 = r4
        Lbe:
            r3 = 0
            if (r6 == 0) goto Lc6
            long r8 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r3, r3)
            r9 = r8
        Lc6:
            r4 = 0
            if (r11 == 0) goto Lcb
            r6 = r4
            goto Lcc
        Lcb:
            r6 = r12
        Lcc:
            if (r13 == 0) goto Le2
            androidx.compose.ui.window.PopupProperties r8 = new androidx.compose.ui.window.PopupProperties
            r22 = 15
            r23 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r17 = r8
            r17.<init>(r18, r19, r20, r21, r22, r23)
            goto Le4
        Le2:
            r17 = r14
        Le4:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto Lf0
            r8 = -1
            java.lang.String r11 = "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r8, r11)
        Lf0:
            r0 = -1370836537(0xffffffffae4ab1c7, float:-4.608738E-11)
            java.lang.String r8 = "CC(remember):AndroidPopup.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r8)
            r0 = r5 & 14
            r8 = 1
            r11 = 4
            if (r0 != r11) goto L100
            r0 = r8
            goto L101
        L100:
            r0 = r3
        L101:
            r11 = r5 & 112(0x70, float:1.57E-43)
            r12 = 32
            if (r11 != r12) goto L108
            r3 = r8
        L108:
            r0 = r0 | r3
            java.lang.Object r3 = r1.rememberedValue()
            if (r0 != 0) goto L117
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r3 != r0) goto L11f
        L117:
            androidx.compose.ui.window.AlignmentOffsetPositionProvider r3 = new androidx.compose.ui.window.AlignmentOffsetPositionProvider
            r3.<init>(r2, r9, r4)
            r1.updateRememberedValue(r3)
        L11f:
            androidx.compose.ui.window.AlignmentOffsetPositionProvider r3 = (androidx.compose.ui.window.AlignmentOffsetPositionProvider) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r8 = r3
            androidx.compose.ui.window.PopupPositionProvider r8 = (androidx.compose.ui.window.PopupPositionProvider) r8
            int r0 = r5 >> 3
            r13 = r0 & 8176(0x1ff0, float:1.1457E-41)
            r14 = 0
            r3 = r9
            r9 = r6
            r10 = r17
            r11 = r29
            r12 = r1
            Popup(r8, r9, r10, r11, r12, r13, r14)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L13f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L13f:
            r9 = r3
            r4 = r6
            r5 = r17
        L143:
            androidx.compose.runtime.ScopeUpdateScope r11 = r1.endRestartGroup()
            if (r11 == 0) goto L15c
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1 r12 = new androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
            r0 = r12
            r1 = r2
            r2 = r9
            r6 = r29
            r7 = r31
            r8 = r32
            r0.<init>(r1, r2, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r11.updateScope(r12)
        L15c:
            return
    }

    public static final void PopupTestTag(java.lang.String r4, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r5, androidx.compose.runtime.Composer r6, int r7) {
            r0 = -498879600(0xffffffffe243b390, float:-9.025135E20)
            androidx.compose.runtime.Composer r6 = r6.startRestartGroup(r0)
            java.lang.String r1 = "C(PopupTestTag)P(1)429@18089L75:AndroidPopup.android.kt#2oxthz"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r1)
            r1 = r7 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r6.changed(r4)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r7
            goto L1c
        L1b:
            r1 = r7
        L1c:
            r2 = r7 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r6.changedInstance(r5)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r1 & 19
            r3 = 18
            if (r2 != r3) goto L3d
            boolean r2 = r6.getSkipping()
            if (r2 != 0) goto L39
            goto L3d
        L39:
            r6.skipToGroupEnd()
            goto L60
        L3d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L49
            r2 = -1
            java.lang.String r3 = "androidx.compose.ui.window.PopupTestTag (AndroidPopup.android.kt:428)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L49:
            androidx.compose.runtime.ProvidableCompositionLocal<java.lang.String> r0 = androidx.compose.ui.window.AndroidPopup_androidKt.LocalPopupTestTag
            androidx.compose.runtime.ProvidedValue r0 = r0.provides(r4)
            int r2 = androidx.compose.runtime.ProvidedValue.$stable
            r1 = r1 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r0, r5, r6, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L60
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L60:
            androidx.compose.runtime.ScopeUpdateScope r6 = r6.endRestartGroup()
            if (r6 == 0) goto L70
            androidx.compose.ui.window.AndroidPopup_androidKt$PopupTestTag$1 r0 = new androidx.compose.ui.window.AndroidPopup_androidKt$PopupTestTag$1
            r0.<init>(r4, r5, r7)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r6.updateScope(r0)
        L70:
            return
    }

    private static final void SimpleStack(androidx.compose.ui.Modifier r6, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r7, androidx.compose.runtime.Composer r8, int r9) {
            r0 = 1406149896(0x53d02508, float:1.787949E12)
            java.lang.String r1 = "CC(SimpleStack)P(1)437@18427L979:AndroidPopup.android.kt#2oxthz"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r1)
            androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1 r0 = androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.INSTANCE
            androidx.compose.ui.layout.MeasurePolicy r0 = (androidx.compose.ui.layout.MeasurePolicy) r0
            int r1 = r9 >> 3
            r1 = r1 & 14
            r1 = r1 | 384(0x180, float:5.38E-43)
            int r9 = r9 << 3
            r9 = r9 & 112(0x70, float:1.57E-43)
            r9 = r9 | r1
            r1 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r2)
            r1 = 0
            int r1 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r8, r1)
            androidx.compose.runtime.CompositionLocalMap r2 = r8.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r6 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r8, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r3 = r3.getConstructor()
            int r9 = r9 << 6
            r9 = r9 & 896(0x380, float:1.256E-42)
            r9 = r9 | 6
            r4 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r5 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r4, r5)
            androidx.compose.runtime.Applier r4 = r8.getApplier()
            boolean r4 = r4 instanceof androidx.compose.runtime.Applier
            if (r4 != 0) goto L4b
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L4b:
            r8.startReusableNode()
            boolean r4 = r8.getInserting()
            if (r4 == 0) goto L58
            r8.createNode(r3)
            goto L5b
        L58:
            r8.useNode()
        L5b:
            androidx.compose.runtime.Composer r3 = androidx.compose.runtime.Updater.m3333constructorimpl(r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r0, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r2, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetCompositeKeyHash()
            boolean r2 = r3.getInserting()
            if (r2 != 0) goto L8b
            java.lang.Object r2 = r3.rememberedValue()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
            if (r2 != 0) goto L99
        L8b:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r3.updateRememberedValue(r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r3.apply(r1, r0)
        L99:
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r6, r0)
            int r6 = r9 >> 6
            r6 = r6 & 14
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r7.invoke(r8, r6)
            r8.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function2 access$Popup$lambda$1(androidx.compose.runtime.State r0) {
            kotlin.jvm.functions.Function2 r0 = Popup$lambda$1(r0)
            return r0
    }

    public static final /* synthetic */ int access$createFlags(boolean r0, androidx.compose.ui.window.SecureFlagPolicy r1, boolean r2) {
            int r0 = createFlags(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ int access$flagsWithSecureFlagInherited(androidx.compose.ui.window.PopupProperties r0, boolean r1) {
            int r0 = flagsWithSecureFlagInherited(r0, r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.unit.IntRect access$toIntBounds(android.graphics.Rect r0) {
            androidx.compose.ui.unit.IntRect r0 = toIntBounds(r0)
            return r0
    }

    private static final int createFlags(boolean r1, androidx.compose.ui.window.SecureFlagPolicy r2, boolean r3) {
            if (r1 != 0) goto L6
            r1 = 262152(0x40008, float:3.67353E-40)
            goto L8
        L6:
            r1 = 262144(0x40000, float:3.67342E-40)
        L8:
            androidx.compose.ui.window.SecureFlagPolicy r0 = androidx.compose.ui.window.SecureFlagPolicy.SecureOn
            if (r2 != r0) goto Le
            r1 = r1 | 8192(0x2000, float:1.148E-41)
        Le:
            if (r3 != 0) goto L12
            r1 = r1 | 512(0x200, float:7.17E-43)
        L12:
            return r1
    }

    private static final int flagsWithSecureFlagInherited(androidx.compose.ui.window.PopupProperties r1, boolean r2) {
            boolean r0 = r1.getInheritSecurePolicy$ui_release()
            if (r0 == 0) goto Lf
            if (r2 == 0) goto Lf
            int r1 = r1.getFlags$ui_release()
            r1 = r1 | 8192(0x2000, float:1.148E-41)
            goto L22
        Lf:
            boolean r0 = r1.getInheritSecurePolicy$ui_release()
            if (r0 == 0) goto L1e
            if (r2 != 0) goto L1e
            int r1 = r1.getFlags$ui_release()
            r1 = r1 & (-8193(0xffffffffffffdfff, float:NaN))
            goto L22
        L1e:
            int r1 = r1.getFlags$ui_release()
        L22:
            return r1
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<java.lang.String> getLocalPopupTestTag() {
            androidx.compose.runtime.ProvidableCompositionLocal<java.lang.String> r0 = androidx.compose.ui.window.AndroidPopup_androidKt.LocalPopupTestTag
            return r0
    }

    public static final boolean isFlagSecureEnabled(android.view.View r1) {
            android.view.View r1 = r1.getRootView()
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            boolean r0 = r1 instanceof android.view.WindowManager.LayoutParams
            if (r0 == 0) goto Lf
            android.view.WindowManager$LayoutParams r1 = (android.view.WindowManager.LayoutParams) r1
            goto L10
        Lf:
            r1 = 0
        L10:
            r0 = 0
            if (r1 == 0) goto L1a
            int r1 = r1.flags
            r1 = r1 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L1a
            r0 = 1
        L1a:
            return r0
    }

    public static final boolean isPopupLayout(android.view.View r1, java.lang.String r2) {
            boolean r0 = r1 instanceof androidx.compose.ui.window.PopupLayout
            if (r0 == 0) goto L14
            if (r2 == 0) goto L12
            androidx.compose.ui.window.PopupLayout r1 = (androidx.compose.ui.window.PopupLayout) r1
            java.lang.String r1 = r1.getTestTag()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 == 0) goto L14
        L12:
            r1 = 1
            goto L15
        L14:
            r1 = 0
        L15:
            return r1
    }

    public static /* synthetic */ boolean isPopupLayout$default(android.view.View r0, java.lang.String r1, int r2, java.lang.Object r3) {
            r2 = r2 & 2
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            boolean r0 = isPopupLayout(r0, r1)
            return r0
    }

    private static final androidx.compose.ui.unit.IntRect toIntBounds(android.graphics.Rect r4) {
            androidx.compose.ui.unit.IntRect r0 = new androidx.compose.ui.unit.IntRect
            int r1 = r4.left
            int r2 = r4.top
            int r3 = r4.right
            int r4 = r4.bottom
            r0.<init>(r1, r2, r3, r4)
            return r0
    }
}
