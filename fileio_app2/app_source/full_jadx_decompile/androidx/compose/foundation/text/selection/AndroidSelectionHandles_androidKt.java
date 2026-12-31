package androidx.compose.foundation.text.selection;
/* compiled from: AndroidSelectionHandles.android.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\bH\u0001¢\u0006\u0002\u0010\t\u001aD\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a+\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u0006\u0010\u0019\u001a\u00020\rH\u0001¢\u0006\u0002\u0010\u001a\u001a\u0014\u0010\u001b\u001a\u00020\u001c*\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0000\u001a\"\u0010 \u001a\u00020\u0014*\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u0006\u0010\u0019\u001a\u00020\rH\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, d2 = {"HandlePopup", "", "positionProvider", "Landroidx/compose/foundation/text/selection/OffsetProvider;", "handleReferencePoint", "Landroidx/compose/ui/Alignment;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/foundation/text/selection/OffsetProvider;Landroidx/compose/ui/Alignment;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "SelectionHandle", "offsetProvider", "isStartHandle", "", "direction", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "handlesCrossed", "minTouchTargetSize", "Landroidx/compose/ui/unit/DpSize;", "modifier", "Landroidx/compose/ui/Modifier;", "SelectionHandle-pzduO1o", "(Landroidx/compose/foundation/text/selection/OffsetProvider;ZLandroidx/compose/ui/text/style/ResolvedTextDirection;ZJLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "SelectionHandleIcon", "iconVisible", "isLeft", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;I)V", "createHandleImage", "Landroidx/compose/ui/graphics/ImageBitmap;", "Landroidx/compose/ui/draw/CacheDrawScope;", "radius", "", "drawSelectionHandle", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidSelectionHandles_androidKt {
    public static final void HandlePopup(androidx.compose.foundation.text.selection.OffsetProvider r21, androidx.compose.ui.Alignment r22, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.runtime.Composer r24, int r25) {
            r0 = r21
            r1 = r22
            r9 = r23
            r10 = r25
            r2 = 476043083(0x1c5fd74b, float:7.406277E-22)
            r3 = r24
            androidx.compose.runtime.Composer r11 = r3.startRestartGroup(r2)
            java.lang.String r3 = "C(HandlePopup)P(2,1)248@8967L127,251@9099L190:AndroidSelectionHandles.android.kt#eksfi3"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r3)
            r3 = r10 & 6
            r4 = 4
            if (r3 != 0) goto L2f
            r3 = r10 & 8
            if (r3 != 0) goto L24
            boolean r3 = r11.changed(r0)
            goto L28
        L24:
            boolean r3 = r11.changedInstance(r0)
        L28:
            if (r3 == 0) goto L2c
            r3 = r4
            goto L2d
        L2c:
            r3 = 2
        L2d:
            r3 = r3 | r10
            goto L30
        L2f:
            r3 = r10
        L30:
            r5 = r10 & 48
            r6 = 32
            if (r5 != 0) goto L41
            boolean r5 = r11.changed(r1)
            if (r5 == 0) goto L3e
            r5 = r6
            goto L40
        L3e:
            r5 = 16
        L40:
            r3 = r3 | r5
        L41:
            r5 = r10 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L51
            boolean r5 = r11.changedInstance(r9)
            if (r5 == 0) goto L4e
            r5 = 256(0x100, float:3.59E-43)
            goto L50
        L4e:
            r5 = 128(0x80, float:1.8E-43)
        L50:
            r3 = r3 | r5
        L51:
            r5 = r3 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r5 != r7) goto L63
            boolean r5 = r11.getSkipping()
            if (r5 != 0) goto L5e
            goto L63
        L5e:
            r11.skipToGroupEnd()
            goto Ld9
        L63:
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L6f
            r5 = -1
            java.lang.String r7 = "androidx.compose.foundation.text.selection.HandlePopup (AndroidSelectionHandles.android.kt:247)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r3, r5, r7)
        L6f:
            r2 = 1288574970(0x4cce17fa, float:1.0805243E8)
            java.lang.String r5 = "CC(remember):AndroidSelectionHandles.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r2, r5)
            r2 = r3 & 112(0x70, float:1.57E-43)
            r5 = 1
            r7 = 0
            if (r2 != r6) goto L7f
            r2 = r5
            goto L80
        L7f:
            r2 = r7
        L80:
            r6 = r3 & 14
            if (r6 == r4) goto L90
            r4 = r3 & 8
            if (r4 == 0) goto L8f
            boolean r4 = r11.changed(r0)
            if (r4 == 0) goto L8f
            goto L90
        L8f:
            r5 = r7
        L90:
            r2 = r2 | r5
            java.lang.Object r4 = r11.rememberedValue()
            if (r2 != 0) goto L9f
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r4 != r2) goto La7
        L9f:
            androidx.compose.foundation.text.selection.HandlePositionProvider r4 = new androidx.compose.foundation.text.selection.HandlePositionProvider
            r4.<init>(r1, r0)
            r11.updateRememberedValue(r4)
        La7:
            androidx.compose.foundation.text.selection.HandlePositionProvider r4 = (androidx.compose.foundation.text.selection.HandlePositionProvider) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r2 = r4
            androidx.compose.ui.window.PopupPositionProvider r2 = (androidx.compose.ui.window.PopupPositionProvider) r2
            androidx.compose.ui.window.PopupProperties r4 = new androidx.compose.ui.window.PopupProperties
            r19 = 15
            r20 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 1
            r18 = 0
            r12 = r4
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20)
            int r3 = r3 << 3
            r3 = r3 & 7168(0x1c00, float:1.0045E-41)
            r7 = r3 | 384(0x180, float:5.38E-43)
            r8 = 2
            r3 = 0
            r5 = r23
            r6 = r11
            androidx.compose.ui.window.AndroidPopup_androidKt.Popup(r2, r3, r4, r5, r6, r7, r8)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto Ld9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Ld9:
            androidx.compose.runtime.ScopeUpdateScope r2 = r11.endRestartGroup()
            if (r2 == 0) goto Le9
            androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$HandlePopup$1 r3 = new androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$HandlePopup$1
            r3.<init>(r0, r1, r9, r10)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r2.updateScope(r3)
        Le9:
            return
    }

    /* renamed from: SelectionHandle-pzduO1o  reason: not valid java name */
    public static final void m1323SelectionHandlepzduO1o(androidx.compose.foundation.text.selection.OffsetProvider r18, boolean r19, androidx.compose.ui.text.style.ResolvedTextDirection r20, boolean r21, long r22, androidx.compose.ui.Modifier r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
            r7 = r18
            r8 = r19
            r9 = r24
            r10 = r26
            r0 = -843755800(0xffffffffcdb54ee8, float:-3.802309E8)
            r1 = r25
            androidx.compose.runtime.Composer r11 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(SelectionHandle)P(5,2!2,3:c#ui.unit.DpSize)69@3042L326,80@3475L7,81@3579L1272,81@3487L1364:AndroidSelectionHandles.android.kt#eksfi3"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r27 & 1
            r2 = 4
            if (r1 == 0) goto L1e
            r1 = r10 | 6
            goto L37
        L1e:
            r1 = r10 & 6
            if (r1 != 0) goto L36
            r1 = r10 & 8
            if (r1 != 0) goto L2b
            boolean r1 = r11.changed(r7)
            goto L2f
        L2b:
            boolean r1 = r11.changedInstance(r7)
        L2f:
            if (r1 == 0) goto L33
            r1 = r2
            goto L34
        L33:
            r1 = 2
        L34:
            r1 = r1 | r10
            goto L37
        L36:
            r1 = r10
        L37:
            r3 = r27 & 2
            r4 = 32
            if (r3 == 0) goto L40
            r1 = r1 | 48
            goto L4f
        L40:
            r3 = r10 & 48
            if (r3 != 0) goto L4f
            boolean r3 = r11.changed(r8)
            if (r3 == 0) goto L4c
            r3 = r4
            goto L4e
        L4c:
            r3 = 16
        L4e:
            r1 = r1 | r3
        L4f:
            r3 = r27 & 4
            if (r3 == 0) goto L58
            r1 = r1 | 384(0x180, float:5.38E-43)
            r12 = r20
            goto L6a
        L58:
            r3 = r10 & 384(0x180, float:5.38E-43)
            r12 = r20
            if (r3 != 0) goto L6a
            boolean r3 = r11.changed(r12)
            if (r3 == 0) goto L67
            r3 = 256(0x100, float:3.59E-43)
            goto L69
        L67:
            r3 = 128(0x80, float:1.8E-43)
        L69:
            r1 = r1 | r3
        L6a:
            r3 = r27 & 8
            if (r3 == 0) goto L73
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            r13 = r21
            goto L85
        L73:
            r3 = r10 & 3072(0xc00, float:4.305E-42)
            r13 = r21
            if (r3 != 0) goto L85
            boolean r3 = r11.changed(r13)
            if (r3 == 0) goto L82
            r3 = 2048(0x800, float:2.87E-42)
            goto L84
        L82:
            r3 = 1024(0x400, float:1.435E-42)
        L84:
            r1 = r1 | r3
        L85:
            r3 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto L9c
            r3 = r27 & 16
            r5 = r22
            if (r3 != 0) goto L98
            boolean r3 = r11.changed(r5)
            if (r3 == 0) goto L98
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L9a
        L98:
            r3 = 8192(0x2000, float:1.148E-41)
        L9a:
            r1 = r1 | r3
            goto L9e
        L9c:
            r5 = r22
        L9e:
            r3 = r27 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r3 == 0) goto La6
            r1 = r1 | r14
            goto Lb6
        La6:
            r3 = r10 & r14
            if (r3 != 0) goto Lb6
            boolean r3 = r11.changed(r9)
            if (r3 == 0) goto Lb3
            r3 = 131072(0x20000, float:1.83671E-40)
            goto Lb5
        Lb3:
            r3 = 65536(0x10000, float:9.1835E-41)
        Lb5:
            r1 = r1 | r3
        Lb6:
            r3 = 74899(0x12493, float:1.04956E-40)
            r3 = r3 & r1
            r14 = 74898(0x12492, float:1.04954E-40)
            if (r3 != r14) goto Lcb
            boolean r3 = r11.getSkipping()
            if (r3 != 0) goto Lc6
            goto Lcb
        Lc6:
            r11.skipToGroupEnd()
            goto L1a2
        Lcb:
            r11.startDefaults()
            r3 = r10 & 1
            r14 = -57345(0xffffffffffff1fff, float:NaN)
            if (r3 == 0) goto Le4
            boolean r3 = r11.getDefaultsInvalid()
            if (r3 == 0) goto Ldc
            goto Le4
        Ldc:
            r11.skipToGroupEnd()
            r3 = r27 & 16
            if (r3 == 0) goto Lef
            goto Lee
        Le4:
            r3 = r27 & 16
            if (r3 == 0) goto Lef
            androidx.compose.ui.unit.DpSize$Companion r3 = androidx.compose.ui.unit.DpSize.Companion
            long r5 = r3.m6406getUnspecifiedMYxV2XQ()
        Lee:
            r1 = r1 & r14
        Lef:
            r14 = r5
            r11.endDefaults()
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Lff
            r3 = -1
            java.lang.String r5 = "androidx.compose.foundation.text.selection.SelectionHandle (AndroidSelectionHandles.android.kt:64)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r5)
        Lff:
            boolean r5 = androidx.compose.foundation.text.selection.SelectionHandlesKt.isLeftSelectionHandle(r19, r20, r21)
            androidx.compose.ui.AbsoluteAlignment r0 = androidx.compose.ui.AbsoluteAlignment.INSTANCE
            if (r5 == 0) goto L10c
            androidx.compose.ui.Alignment r0 = r0.getTopRight()
            goto L110
        L10c:
            androidx.compose.ui.Alignment r0 = r0.getTopLeft()
        L110:
            r6 = r0
            r0 = -785126383(0xffffffffd133ec11, float:-4.829748E10)
            java.lang.String r3 = "CC(remember):AndroidSelectionHandles.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r3)
            r3 = r1 & 14
            r0 = 1
            if (r3 == r2) goto L12b
            r2 = r1 & 8
            if (r2 == 0) goto L129
            boolean r2 = r11.changedInstance(r7)
            if (r2 == 0) goto L129
            goto L12b
        L129:
            r2 = 0
            goto L12c
        L12b:
            r2 = r0
        L12c:
            r1 = r1 & 112(0x70, float:1.57E-43)
            if (r1 != r4) goto L132
            r1 = r0
            goto L133
        L132:
            r1 = 0
        L133:
            r1 = r1 | r2
            boolean r2 = r11.changed(r5)
            r1 = r1 | r2
            java.lang.Object r2 = r11.rememberedValue()
            if (r1 != 0) goto L147
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L152
        L147:
            androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$semanticsModifier$1$1 r1 = new androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$semanticsModifier$1$1
            r1.<init>(r7, r8, r5)
            r2 = r1
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r11.updateRememberedValue(r2)
        L152:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r1 = 0
            r4 = 0
            androidx.compose.ui.Modifier r16 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r9, r4, r2, r0, r1)
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r4 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r2, r4)
            java.lang.Object r1 = r11.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.platform.ViewConfiguration r1 = (androidx.compose.ui.platform.ViewConfiguration) r1
            androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1 r4 = new androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1
            r2 = r0
            r0 = r4
            r9 = r2
            r8 = r3
            r2 = r14
            r10 = r4
            r4 = r5
            r5 = r16
            r17 = r6
            r6 = r18
            r0.<init>(r1, r2, r4, r5, r6)
            r0 = 54
            r1 = 280174801(0x10b320d1, float:7.065361E-29)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r9, r10, r11, r0)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r8 | 384(0x180, float:5.38E-43)
            r2 = r17
            HandlePopup(r7, r2, r0, r11, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1a1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1a1:
            r5 = r14
        L1a2:
            androidx.compose.runtime.ScopeUpdateScope r10 = r11.endRestartGroup()
            if (r10 == 0) goto L1c1
            androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$2 r11 = new androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$2
            r0 = r11
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r7 = r24
            r8 = r26
            r9 = r27
            r0.<init>(r1, r2, r3, r4, r5, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L1c1:
            return
    }

    public static final void SelectionHandleIcon(androidx.compose.ui.Modifier r4, kotlin.jvm.functions.Function0<java.lang.Boolean> r5, boolean r6, androidx.compose.runtime.Composer r7, int r8) {
            r0 = 2111672474(0x7ddd909a, float:3.6813775E37)
            androidx.compose.runtime.Composer r7 = r7.startRestartGroup(r0)
            java.lang.String r1 = "C(SelectionHandleIcon)P(2)123@5009L129:AndroidSelectionHandles.android.kt#eksfi3"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r1)
            r1 = r8 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r7.changed(r4)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r8
            goto L1c
        L1b:
            r1 = r8
        L1c:
            r2 = r8 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r7.changedInstance(r5)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r8 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L3c
            boolean r2 = r7.changed(r6)
            if (r2 == 0) goto L39
            r2 = 256(0x100, float:3.59E-43)
            goto L3b
        L39:
            r2 = 128(0x80, float:1.8E-43)
        L3b:
            r1 = r1 | r2
        L3c:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 != r3) goto L4d
            boolean r2 = r7.getSkipping()
            if (r2 != 0) goto L49
            goto L4d
        L49:
            r7.skipToGroupEnd()
            goto L76
        L4d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L59
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.text.selection.SelectionHandleIcon (AndroidSelectionHandles.android.kt:122)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L59:
            float r0 = androidx.compose.foundation.text.selection.SelectionHandlesKt.getHandleWidth()
            float r1 = androidx.compose.foundation.text.selection.SelectionHandlesKt.getHandleHeight()
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m728sizeVpY3zN4(r4, r0, r1)
            androidx.compose.ui.Modifier r0 = drawSelectionHandle(r0, r5, r6)
            r1 = 0
            androidx.compose.foundation.layout.SpacerKt.Spacer(r0, r7, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L76
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L76:
            androidx.compose.runtime.ScopeUpdateScope r7 = r7.endRestartGroup()
            if (r7 == 0) goto L86
            androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandleIcon$1 r0 = new androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandleIcon$1
            r0.<init>(r4, r5, r6, r8)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r7.updateScope(r0)
        L86:
            return
    }

    public static final androidx.compose.ui.graphics.ImageBitmap createHandleImage(androidx.compose.ui.draw.CacheDrawScope r32, float r33) {
            r3 = r33
            double r0 = (double) r3
            double r0 = java.lang.Math.ceil(r0)
            float r0 = (float) r0
            int r0 = (int) r0
            int r5 = r0 * 2
            androidx.compose.foundation.text.selection.HandleImageCache r0 = androidx.compose.foundation.text.selection.HandleImageCache.INSTANCE
            androidx.compose.ui.graphics.ImageBitmap r0 = r0.getImageBitmap()
            androidx.compose.foundation.text.selection.HandleImageCache r1 = androidx.compose.foundation.text.selection.HandleImageCache.INSTANCE
            androidx.compose.ui.graphics.Canvas r1 = r1.getCanvas()
            androidx.compose.foundation.text.selection.HandleImageCache r2 = androidx.compose.foundation.text.selection.HandleImageCache.INSTANCE
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r2 = r2.getCanvasDrawScope()
            if (r0 == 0) goto L2d
            if (r1 == 0) goto L2d
            int r4 = r0.getWidth()
            if (r5 > r4) goto L2d
            int r4 = r0.getHeight()
            if (r5 <= r4) goto L4b
        L2d:
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r0 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r6 = r0.m4060getAlpha8_sVssgQ()
            r9 = 24
            r10 = 0
            r7 = 0
            r8 = 0
            r4 = r5
            androidx.compose.ui.graphics.ImageBitmap r0 = androidx.compose.ui.graphics.ImageBitmapKt.m4066ImageBitmapx__hDU$default(r4, r5, r6, r7, r8, r9, r10)
            androidx.compose.foundation.text.selection.HandleImageCache r1 = androidx.compose.foundation.text.selection.HandleImageCache.INSTANCE
            r1.setImageBitmap(r0)
            androidx.compose.ui.graphics.Canvas r1 = androidx.compose.ui.graphics.CanvasKt.Canvas(r0)
            androidx.compose.foundation.text.selection.HandleImageCache r4 = androidx.compose.foundation.text.selection.HandleImageCache.INSTANCE
            r4.setCanvas(r1)
        L4b:
            r12 = r0
            r13 = r1
            if (r2 != 0) goto L59
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r2 = new androidx.compose.ui.graphics.drawscope.CanvasDrawScope
            r2.<init>()
            androidx.compose.foundation.text.selection.HandleImageCache r0 = androidx.compose.foundation.text.selection.HandleImageCache.INSTANCE
            r0.setCanvasDrawScope(r2)
        L59:
            r14 = r2
            androidx.compose.ui.unit.LayoutDirection r0 = r32.getLayoutDirection()
            int r1 = r12.getWidth()
            float r1 = (float) r1
            int r2 = r12.getHeight()
            float r2 = (float) r2
            long r1 = androidx.compose.ui.geometry.SizeKt.Size(r1, r2)
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r4 = r14.getDrawParams()
            androidx.compose.ui.unit.Density r15 = r4.component1()
            androidx.compose.ui.unit.LayoutDirection r11 = r4.component2()
            androidx.compose.ui.graphics.Canvas r10 = r4.component3()
            long r8 = r4.m4313component4NHjbRc()
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r4 = r14.getDrawParams()
            r5 = r32
            androidx.compose.ui.unit.Density r5 = (androidx.compose.ui.unit.Density) r5
            r4.setDensity(r5)
            r4.setLayoutDirection(r0)
            r4.setCanvas(r13)
            r4.m4316setSizeuvyYCjk(r1)
            r13.save()
            r0 = r14
            androidx.compose.ui.graphics.drawscope.DrawScope r0 = (androidx.compose.ui.graphics.drawscope.DrawScope) r0
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r17 = r1.m3866getBlack0d7_KjU()
            long r21 = r0.mo4396getSizeNHjbRc()
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r26 = r1.m3755getClear0nO6VwU()
            r27 = 58
            r28 = 0
            r19 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r16 = r0
            androidx.compose.ui.graphics.drawscope.DrawScope.m4390drawRectnJ9OG0$default(r16, r17, r19, r21, r23, r24, r25, r26, r27, r28)
            r1 = 4278190080(0xff000000, double:2.113706745E-314)
            long r17 = androidx.compose.ui.graphics.ColorKt.Color(r1)
            androidx.compose.ui.geometry.Offset$Companion r4 = androidx.compose.ui.geometry.Offset.Companion
            long r19 = r4.m3615getZeroF1C5BW0()
            long r21 = androidx.compose.ui.geometry.SizeKt.Size(r3, r3)
            r27 = 120(0x78, float:1.68E-43)
            r26 = 0
            androidx.compose.ui.graphics.drawscope.DrawScope.m4390drawRectnJ9OG0$default(r16, r17, r19, r21, r23, r24, r25, r26, r27, r28)
            long r1 = androidx.compose.ui.graphics.ColorKt.Color(r1)
            long r4 = androidx.compose.ui.geometry.OffsetKt.Offset(r3, r3)
            r16 = 120(0x78, float:1.68E-43)
            r17 = 0
            r6 = 0
            r7 = 0
            r18 = 0
            r19 = 0
            r3 = r33
            r29 = r8
            r8 = r18
            r9 = r19
            r31 = r10
            r10 = r16
            r16 = r12
            r12 = r11
            r11 = r17
            androidx.compose.ui.graphics.drawscope.DrawScope.m4377drawCircleVaOC9Bg$default(r0, r1, r3, r4, r6, r7, r8, r9, r10, r11)
            r13.restore()
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r14.getDrawParams()
            r0.setDensity(r15)
            r0.setLayoutDirection(r12)
            r1 = r31
            r0.setCanvas(r1)
            r1 = r29
            r0.m4316setSizeuvyYCjk(r1)
            return r16
    }

    public static final androidx.compose.ui.Modifier drawSelectionHandle(androidx.compose.ui.Modifier r1, kotlin.jvm.functions.Function0<java.lang.Boolean> r2, boolean r3) {
            androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1 r0 = new androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1
            r0.<init>(r2, r3)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            r2 = 1
            r3 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.composed$default(r1, r3, r0, r2, r3)
            return r1
    }
}
