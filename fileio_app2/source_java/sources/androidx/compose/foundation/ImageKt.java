package androidx.compose.foundation;
/* compiled from: Image.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aS\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0002\u0010\u0010\u001ab\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001aS\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0002\u0010\u0017\u001aS\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0002\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"Image", "", "bitmap", "Landroidx/compose/ui/graphics/ImageBitmap;", "contentDescription", "", "modifier", "Landroidx/compose/ui/Modifier;", "alignment", "Landroidx/compose/ui/Alignment;", "contentScale", "Landroidx/compose/ui/layout/ContentScale;", "alpha", "", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "(Landroidx/compose/ui/graphics/ImageBitmap;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;FLandroidx/compose/ui/graphics/ColorFilter;Landroidx/compose/runtime/Composer;II)V", "filterQuality", "Landroidx/compose/ui/graphics/FilterQuality;", "Image-5h-nEew", "(Landroidx/compose/ui/graphics/ImageBitmap;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;FLandroidx/compose/ui/graphics/ColorFilter;ILandroidx/compose/runtime/Composer;II)V", "painter", "Landroidx/compose/ui/graphics/painter/Painter;", "(Landroidx/compose/ui/graphics/painter/Painter;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;FLandroidx/compose/ui/graphics/ColorFilter;Landroidx/compose/runtime/Composer;II)V", "imageVector", "Landroidx/compose/ui/graphics/vector/ImageVector;", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;FLandroidx/compose/ui/graphics/ColorFilter;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ImageKt {
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Consider usage of the Image composable that consumes an optional FilterQuality parameter", replaceWith = @kotlin.ReplaceWith(expression = "Image(bitmap, contentDescription, modifier, alignment, contentScale, alpha, colorFilter, DefaultFilterQuality)", imports = {"androidx.compose.foundation", "androidx.compose.ui.graphics.DefaultAlpha", "androidx.compose.ui.Alignment", "androidx.compose.ui.graphics.drawscope.DrawScope.Companion.DefaultFilterQuality", "androidx.compose.ui.layout.ContentScale.Fit"}))
    public static final /* synthetic */ void Image(androidx.compose.ui.graphics.ImageBitmap r15, java.lang.String r16, androidx.compose.ui.Modifier r17, androidx.compose.ui.Alignment r18, androidx.compose.ui.layout.ContentScale r19, float r20, androidx.compose.ui.graphics.ColorFilter r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
            r0 = r23
            java.lang.String r1 = "C(Image)P(2,4,6!1,5)96@4585L177:Image.kt#71ulvw"
            r2 = -2123228673(0xffffffff817219ff, float:-4.4467031E-38)
            r14 = r22
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r2, r1)
            r1 = r24 & 4
            if (r1 == 0) goto L16
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r5 = r1
            goto L18
        L16:
            r5 = r17
        L18:
            r1 = r24 & 8
            if (r1 == 0) goto L24
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getCenter()
            r6 = r1
            goto L26
        L24:
            r6 = r18
        L26:
            r1 = r24 & 16
            if (r1 == 0) goto L32
            androidx.compose.ui.layout.ContentScale$Companion r1 = androidx.compose.ui.layout.ContentScale.Companion
            androidx.compose.ui.layout.ContentScale r1 = r1.getFit()
            r7 = r1
            goto L34
        L32:
            r7 = r19
        L34:
            r1 = r24 & 32
            if (r1 == 0) goto L3c
            r1 = 1065353216(0x3f800000, float:1.0)
            r8 = r1
            goto L3e
        L3c:
            r8 = r20
        L3e:
            r1 = r24 & 64
            if (r1 == 0) goto L45
            r1 = 0
            r9 = r1
            goto L47
        L45:
            r9 = r21
        L47:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L53
            r1 = -1
            java.lang.String r3 = "androidx.compose.foundation.Image (Image.kt:95)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L53:
            androidx.compose.ui.graphics.FilterQuality$Companion r1 = androidx.compose.ui.graphics.FilterQuality.Companion
            int r10 = r1.m3940getLowfv9h1I()
            r1 = 4194302(0x3ffffe, float:5.877469E-39)
            r12 = r0 & r1
            r13 = 0
            r3 = r15
            r4 = r16
            r11 = r22
            m292Image5hnEew(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L70
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L70:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r22)
            return
    }

    public static final void Image(androidx.compose.ui.graphics.painter.Painter r19, java.lang.String r20, androidx.compose.ui.Modifier r21, androidx.compose.ui.Alignment r22, androidx.compose.ui.layout.ContentScale r23, float r24, androidx.compose.ui.graphics.ColorFilter r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
            r2 = r20
            r8 = r27
            r0 = 1142754848(0x441d0e20, float:628.2207)
            r1 = r26
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r3 = "C(Image)P(6,3,5!1,4)255@11931L329:Image.kt#71ulvw"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = r28 & 1
            if (r3 == 0) goto L1c
            r3 = r8 | 6
            r4 = r3
            r3 = r19
            goto L30
        L1c:
            r3 = r8 & 6
            if (r3 != 0) goto L2d
            r3 = r19
            boolean r4 = r1.changedInstance(r3)
            if (r4 == 0) goto L2a
            r4 = 4
            goto L2b
        L2a:
            r4 = 2
        L2b:
            r4 = r4 | r8
            goto L30
        L2d:
            r3 = r19
            r4 = r8
        L30:
            r5 = r28 & 2
            if (r5 == 0) goto L37
            r4 = r4 | 48
            goto L47
        L37:
            r5 = r8 & 48
            if (r5 != 0) goto L47
            boolean r5 = r1.changed(r2)
            if (r5 == 0) goto L44
            r5 = 32
            goto L46
        L44:
            r5 = 16
        L46:
            r4 = r4 | r5
        L47:
            r5 = r28 & 4
            if (r5 == 0) goto L4e
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L61
        L4e:
            r7 = r8 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L61
            r7 = r21
            boolean r9 = r1.changed(r7)
            if (r9 == 0) goto L5d
            r9 = 256(0x100, float:3.59E-43)
            goto L5f
        L5d:
            r9 = 128(0x80, float:1.8E-43)
        L5f:
            r4 = r4 | r9
            goto L63
        L61:
            r7 = r21
        L63:
            r9 = r28 & 8
            if (r9 == 0) goto L6a
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L7d
        L6a:
            r10 = r8 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L7d
            r10 = r22
            boolean r11 = r1.changed(r10)
            if (r11 == 0) goto L79
            r11 = 2048(0x800, float:2.87E-42)
            goto L7b
        L79:
            r11 = 1024(0x400, float:1.435E-42)
        L7b:
            r4 = r4 | r11
            goto L7f
        L7d:
            r10 = r22
        L7f:
            r11 = r28 & 16
            if (r11 == 0) goto L86
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L99
        L86:
            r12 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L99
            r12 = r23
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L95
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L97
        L95:
            r13 = 8192(0x2000, float:1.148E-41)
        L97:
            r4 = r4 | r13
            goto L9b
        L99:
            r12 = r23
        L9b:
            r13 = r28 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto La3
            r4 = r4 | r14
            goto Lb5
        La3:
            r14 = r14 & r8
            if (r14 != 0) goto Lb5
            r14 = r24
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto Lb1
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb3
        Lb1:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb3:
            r4 = r4 | r15
            goto Lb7
        Lb5:
            r14 = r24
        Lb7:
            r15 = r28 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r15 == 0) goto Lc2
            r4 = r4 | r16
            r6 = r25
            goto Ld5
        Lc2:
            r16 = r8 & r16
            r6 = r25
            if (r16 != 0) goto Ld5
            boolean r16 = r1.changed(r6)
            if (r16 == 0) goto Ld1
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld3
        Ld1:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld3:
            r4 = r4 | r16
        Ld5:
            r16 = 599187(0x92493, float:8.3964E-40)
            r0 = r4 & r16
            r3 = 599186(0x92492, float:8.39638E-40)
            if (r0 != r3) goto Lf0
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto Le6
            goto Lf0
        Le6:
            r1.skipToGroupEnd()
            r3 = r7
            r4 = r10
            r5 = r12
            r7 = r6
            r6 = r14
            goto L235
        Lf0:
            if (r5 == 0) goto Lf7
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r7 = r0
        Lf7:
            if (r9 == 0) goto L100
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r0 = r0.getCenter()
            goto L101
        L100:
            r0 = r10
        L101:
            if (r11 == 0) goto L10a
            androidx.compose.ui.layout.ContentScale$Companion r3 = androidx.compose.ui.layout.ContentScale.Companion
            androidx.compose.ui.layout.ContentScale r3 = r3.getFit()
            goto L10b
        L10a:
            r3 = r12
        L10b:
            if (r13 == 0) goto L110
            r5 = 1065353216(0x3f800000, float:1.0)
            goto L111
        L110:
            r5 = r14
        L111:
            r9 = 0
            if (r15 == 0) goto L115
            r6 = r9
        L115:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L124
            r10 = -1
            java.lang.String r11 = "androidx.compose.foundation.Image (Image.kt:243)"
            r12 = 1142754848(0x441d0e20, float:628.2207)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r4, r10, r11)
        L124:
            r15 = 0
            if (r2 == 0) goto L16e
            r10 = 1040258775(0x3e0116d7, float:0.12606369)
            r1.startReplaceGroup(r10)
            java.lang.String r10 = "245@11667L103"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r10)
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r10 = (androidx.compose.ui.Modifier) r10
            r11 = 449199624(0x1ac63e08, float:8.19911E-23)
            java.lang.String r12 = "CC(remember):Image.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r11, r12)
            r4 = r4 & 112(0x70, float:1.57E-43)
            r11 = 1
            r12 = 32
            if (r4 != r12) goto L147
            r4 = r11
            goto L148
        L147:
            r4 = r15
        L148:
            java.lang.Object r12 = r1.rememberedValue()
            if (r4 != 0) goto L156
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r12 != r4) goto L161
        L156:
            androidx.compose.foundation.ImageKt$Image$semantics$1$1 r4 = new androidx.compose.foundation.ImageKt$Image$semantics$1$1
            r4.<init>(r2)
            r12 = r4
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            r1.updateRememberedValue(r12)
        L161:
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r10, r15, r12, r11, r9)
            r1.endReplaceGroup()
            goto L17b
        L16e:
            r4 = 1040398089(0x3e033709, float:0.12813963)
            r1.startReplaceGroup(r4)
            r1.endReplaceGroup()
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
        L17b:
            androidx.compose.ui.Modifier r4 = r7.then(r4)
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.draw.ClipKt.clipToBounds(r4)
            r16 = 2
            r17 = 0
            r11 = 0
            r10 = r19
            r12 = r0
            r13 = r3
            r14 = r5
            r4 = r15
            r15 = r6
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.draw.PainterModifierKt.paint$default(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            androidx.compose.foundation.ImageKt$Image$1 r10 = androidx.compose.foundation.ImageKt$Image$1.INSTANCE
            androidx.compose.ui.layout.MeasurePolicy r10 = (androidx.compose.ui.layout.MeasurePolicy) r10
            r11 = 544976794(0x207baf9a, float:2.1318629E-19)
            java.lang.String r12 = "CC(Layout)P(1)125@4862L23,128@5013L385:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r11, r12)
            int r4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r1, r4)
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r1, r9)
            androidx.compose.runtime.CompositionLocalMap r11 = r1.getCurrentCompositionLocalMap()
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r12 = r12.getConstructor()
            r13 = 1405779621(0x53ca7ea5, float:1.7394163E12)
            java.lang.String r14 = "CC(ReusableComposeNode):Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r13, r14)
            androidx.compose.runtime.Applier r13 = r1.getApplier()
            boolean r13 = r13 instanceof androidx.compose.runtime.Applier
            if (r13 != 0) goto L1c4
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L1c4:
            r1.startReusableNode()
            boolean r13 = r1.getInserting()
            if (r13 == 0) goto L1d1
            r1.createNode(r12)
            goto L1d4
        L1d1:
            r1.useNode()
        L1d4:
            androidx.compose.runtime.Composer r12 = androidx.compose.runtime.Updater.m3333constructorimpl(r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r13 = r13.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r10, r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r11, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r9, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetCompositeKeyHash()
            boolean r10 = r12.getInserting()
            if (r10 != 0) goto L20d
            java.lang.Object r10 = r12.rememberedValue()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r4)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r11)
            if (r10 != 0) goto L21b
        L20d:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r4)
            r12.updateRememberedValue(r10)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r12.apply(r4, r9)
        L21b:
            r1.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L22d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L22d:
            r4 = r0
            r18 = r5
            r5 = r3
            r3 = r7
            r7 = r6
            r6 = r18
        L235:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L24e
            androidx.compose.foundation.ImageKt$Image$2 r11 = new androidx.compose.foundation.ImageKt$Image$2
            r0 = r11
            r1 = r19
            r2 = r20
            r8 = r27
            r9 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L24e:
            return
    }

    public static final void Image(androidx.compose.ui.graphics.vector.ImageVector r11, java.lang.String r12, androidx.compose.ui.Modifier r13, androidx.compose.ui.Alignment r14, androidx.compose.ui.layout.ContentScale r15, float r16, androidx.compose.ui.graphics.ColorFilter r17, androidx.compose.runtime.Composer r18, int r19, int r20) {
            r10 = r18
            r0 = r19
            java.lang.String r1 = "C(Image)P(5,3,6!1,4)198@9330L34,197@9309L237:Image.kt#71ulvw"
            r2 = 1595907091(0x5f1f9c13, float:1.1501088E19)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r2, r1)
            r1 = r20 & 4
            if (r1 == 0) goto L16
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r3 = r1
            goto L17
        L16:
            r3 = r13
        L17:
            r1 = r20 & 8
            if (r1 == 0) goto L23
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getCenter()
            r4 = r1
            goto L24
        L23:
            r4 = r14
        L24:
            r1 = r20 & 16
            if (r1 == 0) goto L30
            androidx.compose.ui.layout.ContentScale$Companion r1 = androidx.compose.ui.layout.ContentScale.Companion
            androidx.compose.ui.layout.ContentScale r1 = r1.getFit()
            r5 = r1
            goto L31
        L30:
            r5 = r15
        L31:
            r1 = r20 & 32
            if (r1 == 0) goto L39
            r1 = 1065353216(0x3f800000, float:1.0)
            r6 = r1
            goto L3b
        L39:
            r6 = r16
        L3b:
            r1 = r20 & 64
            if (r1 == 0) goto L42
            r1 = 0
            r7 = r1
            goto L44
        L42:
            r7 = r17
        L44:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L50
            r1 = -1
            java.lang.String r8 = "androidx.compose.foundation.Image (Image.kt:197)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r8)
        L50:
            r1 = r0 & 14
            r2 = r11
            androidx.compose.ui.graphics.vector.VectorPainter r1 = androidx.compose.ui.graphics.vector.VectorPainterKt.rememberVectorPainter(r11, r10, r1)
            androidx.compose.ui.graphics.painter.Painter r1 = (androidx.compose.ui.graphics.painter.Painter) r1
            int r2 = androidx.compose.ui.graphics.vector.VectorPainter.$stable
            r8 = r0 & 112(0x70, float:1.57E-43)
            r2 = r2 | r8
            r8 = r0 & 896(0x380, float:1.256E-42)
            r2 = r2 | r8
            r8 = r0 & 7168(0x1c00, float:1.0045E-41)
            r2 = r2 | r8
            r8 = 57344(0xe000, float:8.0356E-41)
            r8 = r8 & r0
            r2 = r2 | r8
            r8 = 458752(0x70000, float:6.42848E-40)
            r8 = r8 & r0
            r2 = r2 | r8
            r8 = 3670016(0x380000, float:5.142788E-39)
            r0 = r0 & r8
            r8 = r2 | r0
            r9 = 0
            r0 = r1
            r1 = r12
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r18
            Image(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L88
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L88:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r18)
            return
    }

    /* renamed from: Image-5h-nEew  reason: not valid java name */
    public static final void m292Image5hnEew(androidx.compose.ui.graphics.ImageBitmap r19, java.lang.String r20, androidx.compose.ui.Modifier r21, androidx.compose.ui.Alignment r22, androidx.compose.ui.layout.ContentScale r23, float r24, androidx.compose.ui.graphics.ColorFilter r25, int r26, androidx.compose.runtime.Composer r27, int r28, int r29) {
            r10 = r27
            r0 = r28
            r1 = r29
            java.lang.String r2 = "C(Image)P(2,4,7!1,5!,6:c#ui.graphics.FilterQuality)153@7224L73,154@7302L248:Image.kt#71ulvw"
            r3 = -1396260732(0xffffffffacc6c084, float:-5.648872E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r3, r2)
            r2 = r1 & 4
            if (r2 == 0) goto L17
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L19
        L17:
            r2 = r21
        L19:
            r4 = r1 & 8
            if (r4 == 0) goto L24
            androidx.compose.ui.Alignment$Companion r4 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r4 = r4.getCenter()
            goto L26
        L24:
            r4 = r22
        L26:
            r5 = r1 & 16
            if (r5 == 0) goto L31
            androidx.compose.ui.layout.ContentScale$Companion r5 = androidx.compose.ui.layout.ContentScale.Companion
            androidx.compose.ui.layout.ContentScale r5 = r5.getFit()
            goto L33
        L31:
            r5 = r23
        L33:
            r6 = r1 & 32
            if (r6 == 0) goto L3a
            r6 = 1065353216(0x3f800000, float:1.0)
            goto L3c
        L3a:
            r6 = r24
        L3c:
            r7 = r1 & 64
            if (r7 == 0) goto L42
            r7 = 0
            goto L44
        L42:
            r7 = r25
        L44:
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L51
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r1 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r1 = r1.m4399getDefaultFilterQualityfv9h1I()
            r16 = r1
            goto L53
        L51:
            r16 = r26
        L53:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L5f
            r1 = -1
            java.lang.String r8 = "androidx.compose.foundation.Image (Image.kt:152)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r0, r1, r8)
        L5f:
            r1 = 449057418(0x1ac4128a, float:8.109365E-23)
            java.lang.String r3 = "CC(remember):Image.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r1, r3)
            r1 = r19
            boolean r3 = r10.changed(r1)
            java.lang.Object r8 = r27.rememberedValue()
            if (r3 != 0) goto L7b
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r8 != r3) goto L8c
        L7b:
            r17 = 6
            r18 = 0
            r12 = 0
            r14 = 0
            r11 = r19
            androidx.compose.ui.graphics.painter.BitmapPainter r8 = androidx.compose.ui.graphics.painter.BitmapPainterKt.m4519BitmapPainterQZhYCtY$default(r11, r12, r14, r16, r17, r18)
            r10.updateRememberedValue(r8)
        L8c:
            androidx.compose.ui.graphics.painter.BitmapPainter r8 = (androidx.compose.ui.graphics.painter.BitmapPainter) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r27)
            r1 = r8
            androidx.compose.ui.graphics.painter.Painter r1 = (androidx.compose.ui.graphics.painter.Painter) r1
            r3 = 4194288(0x3ffff0, float:5.87745E-39)
            r8 = r0 & r3
            r9 = 0
            r0 = r1
            r1 = r20
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r27
            Image(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Laf
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Laf:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r27)
            return
    }
}
