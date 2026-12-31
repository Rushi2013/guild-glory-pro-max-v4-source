package androidx.compose.material3;
/* compiled from: SheetDefaults.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JD\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\b2\b\b\u0002\u0010!\u001a\u00020\b2\b\b\u0002\u0010\"\u001a\u00020\r2\b\b\u0002\u0010#\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00048Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\f\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00048Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0006R\u0019\u0010\u0014\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0016\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0017\u0010\nR\u0011\u0010\u0018\u001a\u00020\u00198G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006&"}, d2 = {"Landroidx/compose/material3/BottomSheetDefaults;", "", "()V", "ContainerColor", "Landroidx/compose/ui/graphics/Color;", "getContainerColor", "(Landroidx/compose/runtime/Composer;I)J", "Elevation", "Landroidx/compose/ui/unit/Dp;", "getElevation-D9Ej5fM", "()F", "F", "ExpandedShape", "Landroidx/compose/ui/graphics/Shape;", "getExpandedShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "HiddenShape", "getHiddenShape", "ScrimColor", "getScrimColor", "SheetMaxWidth", "getSheetMaxWidth-D9Ej5fM", "SheetPeekHeight", "getSheetPeekHeight-D9Ej5fM", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "getWindowInsets", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "DragHandle", "", "modifier", "Landroidx/compose/ui/Modifier;", "width", "height", "shape", "color", "DragHandle-lgZ2HuY", "(Landroidx/compose/ui/Modifier;FFLandroidx/compose/ui/graphics/Shape;JLandroidx/compose/runtime/Composer;II)V", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BottomSheetDefaults {
    public static final int $stable = 0;
    private static final float Elevation = 0.0f;
    public static final androidx.compose.material3.BottomSheetDefaults INSTANCE = null;
    private static final float SheetMaxWidth = 0.0f;
    private static final float SheetPeekHeight = 0.0f;

    static {
            androidx.compose.material3.BottomSheetDefaults r0 = new androidx.compose.material3.BottomSheetDefaults
            r0.<init>()
            androidx.compose.material3.BottomSheetDefaults.INSTANCE = r0
            androidx.compose.material3.tokens.SheetBottomTokens r0 = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE
            float r0 = r0.m3164getDockedModalContainerElevationD9Ej5fM()
            androidx.compose.material3.BottomSheetDefaults.Elevation = r0
            r0 = 56
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.BottomSheetDefaults.SheetPeekHeight = r0
            r0 = 640(0x280, float:8.97E-43)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.BottomSheetDefaults.SheetMaxWidth = r0
            return
    }

    private BottomSheetDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: DragHandle-lgZ2HuY  reason: not valid java name */
    public final void m1470DragHandlelgZ2HuY(androidx.compose.ui.Modifier r25, float r26, float r27, androidx.compose.ui.graphics.Shape r28, long r29, androidx.compose.runtime.Composer r31, int r32, int r33) {
            r24 = this;
            r8 = r32
            r0 = -1364277227(0xffffffffaeaec815, float:-7.9481456E-11)
            r1 = r31
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(DragHandle)P(2,4:c#ui.unit.Dp,1:c#ui.unit.Dp,3,0:c#ui.graphics.Color)324@12873L6,325@12955L5,327@13006L51,330@13179L82,335@13326L74,328@13066L334:SheetDefaults.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r33 & 1
            if (r2 == 0) goto L1a
            r3 = r8 | 6
            r4 = r3
            r3 = r25
            goto L2e
        L1a:
            r3 = r8 & 6
            if (r3 != 0) goto L2b
            r3 = r25
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L28
            r4 = 4
            goto L29
        L28:
            r4 = 2
        L29:
            r4 = r4 | r8
            goto L2e
        L2b:
            r3 = r25
            r4 = r8
        L2e:
            r5 = r33 & 2
            if (r5 == 0) goto L35
            r4 = r4 | 48
            goto L48
        L35:
            r6 = r8 & 48
            if (r6 != 0) goto L48
            r6 = r26
            boolean r7 = r1.changed(r6)
            if (r7 == 0) goto L44
            r7 = 32
            goto L46
        L44:
            r7 = 16
        L46:
            r4 = r4 | r7
            goto L4a
        L48:
            r6 = r26
        L4a:
            r7 = r33 & 4
            if (r7 == 0) goto L51
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L64
        L51:
            r9 = r8 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L64
            r9 = r27
            boolean r10 = r1.changed(r9)
            if (r10 == 0) goto L60
            r10 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r10 = 128(0x80, float:1.8E-43)
        L62:
            r4 = r4 | r10
            goto L66
        L64:
            r9 = r27
        L66:
            r10 = r8 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L7f
            r10 = r33 & 8
            if (r10 != 0) goto L79
            r10 = r28
            boolean r11 = r1.changed(r10)
            if (r11 == 0) goto L7b
            r11 = 2048(0x800, float:2.87E-42)
            goto L7d
        L79:
            r10 = r28
        L7b:
            r11 = 1024(0x400, float:1.435E-42)
        L7d:
            r4 = r4 | r11
            goto L81
        L7f:
            r10 = r28
        L81:
            r11 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L9a
            r11 = r33 & 16
            if (r11 != 0) goto L94
            r11 = r29
            boolean r13 = r1.changed(r11)
            if (r13 == 0) goto L96
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L94:
            r11 = r29
        L96:
            r13 = 8192(0x2000, float:1.148E-41)
        L98:
            r4 = r4 | r13
            goto L9c
        L9a:
            r11 = r29
        L9c:
            r13 = r4 & 9363(0x2493, float:1.312E-41)
            r14 = 9362(0x2492, float:1.3119E-41)
            if (r13 != r14) goto Lb3
            boolean r13 = r1.getSkipping()
            if (r13 != 0) goto La9
            goto Lb3
        La9:
            r1.skipToGroupEnd()
            r2 = r3
            r3 = r6
            r4 = r9
            r5 = r10
            r6 = r11
            goto L1a8
        Lb3:
            r1.startDefaults()
            r13 = r8 & 1
            r14 = -57345(0xffffffffffff1fff, float:NaN)
            r15 = 6
            if (r13 == 0) goto Lda
            boolean r13 = r1.getDefaultsInvalid()
            if (r13 == 0) goto Lc5
            goto Lda
        Lc5:
            r1.skipToGroupEnd()
            r2 = r33 & 8
            if (r2 == 0) goto Lce
            r4 = r4 & (-7169(0xffffffffffffe3ff, float:NaN))
        Lce:
            r2 = r33 & 16
            if (r2 == 0) goto Ld3
            r4 = r4 & r14
        Ld3:
            r2 = r3
        Ld4:
            r5 = r4
            r3 = r9
            r4 = r10
            r22 = r11
            goto L117
        Lda:
            if (r2 == 0) goto Le1
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto Le2
        Le1:
            r2 = r3
        Le2:
            if (r5 == 0) goto Leb
            androidx.compose.material3.tokens.SheetBottomTokens r3 = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE
            float r3 = r3.m3163getDockedDragHandleWidthD9Ej5fM()
            r6 = r3
        Leb:
            if (r7 == 0) goto Lf4
            androidx.compose.material3.tokens.SheetBottomTokens r3 = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE
            float r3 = r3.m3162getDockedDragHandleHeightD9Ej5fM()
            r9 = r3
        Lf4:
            r3 = r33 & 8
            if (r3 == 0) goto L107
            androidx.compose.material3.MaterialTheme r3 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.Shapes r3 = r3.getShapes(r1, r15)
            androidx.compose.foundation.shape.CornerBasedShape r3 = r3.getExtraLarge()
            androidx.compose.ui.graphics.Shape r3 = (androidx.compose.ui.graphics.Shape) r3
            r4 = r4 & (-7169(0xffffffffffffe3ff, float:NaN))
            r10 = r3
        L107:
            r3 = r33 & 16
            if (r3 == 0) goto Ld4
            androidx.compose.material3.tokens.SheetBottomTokens r3 = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getDockedDragHandleColor()
            long r11 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r1, r15)
            r4 = r4 & r14
            goto Ld4
        L117:
            r1.endDefaults()
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L126
            r7 = -1
            java.lang.String r9 = "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:326)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r7, r9)
        L126:
            androidx.compose.material3.internal.Strings$Companion r0 = androidx.compose.material3.internal.Strings.Companion
            int r0 = androidx.compose.material3.R.string.m3c_bottom_sheet_drag_handle_description
            int r0 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r0)
            r7 = 0
            java.lang.String r0 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r0, r1, r7)
            r9 = 0
            float r10 = androidx.compose.material3.SheetDefaultsKt.access$getDragHandleVerticalPadding$p()
            r11 = 1
            r12 = 0
            androidx.compose.ui.Modifier r9 = androidx.compose.foundation.layout.PaddingKt.m683paddingVpY3zN4$default(r2, r9, r10, r11, r12)
            r10 = 1620989881(0x609e57b9, float:9.127833E19)
            java.lang.String r13 = "CC(remember):SheetDefaults.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r10, r13)
            boolean r10 = r1.changed(r0)
            java.lang.Object r13 = r1.rememberedValue()
            if (r10 != 0) goto L158
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r13 != r10) goto L163
        L158:
            androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1 r10 = new androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
            r10.<init>(r0)
            r13 = r10
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r1.updateRememberedValue(r13)
        L163:
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r9, r7, r13, r11, r12)
            androidx.compose.material3.BottomSheetDefaults$DragHandle$2 r0 = new androidx.compose.material3.BottomSheetDefaults$DragHandle$2
            r0.<init>(r6, r3)
            r7 = 54
            r10 = -1039573072(0xffffffffc2095fb0, float:-34.343445)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r10, r11, r0, r1, r7)
            r18 = r0
            kotlin.jvm.functions.Function2 r18 = (kotlin.jvm.functions.Function2) r18
            int r0 = r5 >> 6
            r5 = r0 & 112(0x70, float:1.57E-43)
            r7 = 12582912(0xc00000, float:1.7632415E-38)
            r5 = r5 | r7
            r0 = r0 & 896(0x380, float:1.256E-42)
            r20 = r5 | r0
            r21 = 120(0x78, float:1.68E-43)
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r10 = r4
            r11 = r22
            r19 = r1
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r9, r10, r11, r13, r15, r16, r17, r18, r19, r20, r21)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1a3
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1a3:
            r5 = r4
            r4 = r3
            r3 = r6
            r6 = r22
        L1a8:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L1bf
            androidx.compose.material3.BottomSheetDefaults$DragHandle$3 r11 = new androidx.compose.material3.BottomSheetDefaults$DragHandle$3
            r0 = r11
            r1 = r24
            r8 = r32
            r9 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L1bf:
            return
    }

    public final long getContainerColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C299@11786L5:SheetDefaults.kt#uh7d8r"
            r1 = 433375448(0x19d4c8d8, float:2.2001406E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.BottomSheetDefaults.<get-ContainerColor> (SheetDefaults.kt:299)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.SheetBottomTokens r5 = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getDockedContainerColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    /* renamed from: getElevation-D9Ej5fM  reason: not valid java name */
    public final float m1471getElevationD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.BottomSheetDefaults.Elevation
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getExpandedShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C295@11623L5:SheetDefaults.kt#uh7d8r"
            r1 = 1683783414(0x645c7ef6, float:1.6269729E22)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.BottomSheetDefaults.<get-ExpandedShape> (SheetDefaults.kt:295)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.SheetBottomTokens r5 = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r5 = r5.getDockedContainerShape()
            r0 = 6
            androidx.compose.ui.graphics.Shape r5 = androidx.compose.material3.ShapesKt.getValue(r5, r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    public final androidx.compose.ui.graphics.Shape getHiddenShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C291@11425L5:SheetDefaults.kt#uh7d8r"
            r1 = -1971658024(0xffffffff8a7ae2d8, float:-1.2079727E-32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.BottomSheetDefaults.<get-HiddenShape> (SheetDefaults.kt:291)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.SheetBottomTokens r5 = androidx.compose.material3.tokens.SheetBottomTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r5 = r5.getDockedMinimizedContainerShape()
            r0 = 6
            androidx.compose.ui.graphics.Shape r5 = androidx.compose.material3.ShapesKt.getValue(r5, r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    public final long getScrimColor(androidx.compose.runtime.Composer r10, int r11) {
            r9 = this;
            java.lang.String r0 = "C306@12070L5:SheetDefaults.kt#uh7d8r"
            r1 = -2040719176(0xffffffff865d18b8, float:-4.158364E-35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.BottomSheetDefaults.<get-ScrimColor> (SheetDefaults.kt:306)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r11, r0, r2)
        L14:
            androidx.compose.material3.tokens.ScrimTokens r11 = androidx.compose.material3.tokens.ScrimTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r11 = r11.getContainerColor()
            r0 = 6
            long r1 = androidx.compose.material3.ColorSchemeKt.getValue(r11, r10, r0)
            r7 = 14
            r8 = 0
            r3 = 1050924810(0x3ea3d70a, float:0.32)
            r4 = 0
            r5 = 0
            r6 = 0
            long r0 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r1, r3, r4, r5, r6, r7, r8)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L35
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L35:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            return r0
    }

    /* renamed from: getSheetMaxWidth-D9Ej5fM  reason: not valid java name */
    public final float m1472getSheetMaxWidthD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.BottomSheetDefaults.SheetMaxWidth
            return r0
    }

    /* renamed from: getSheetPeekHeight-D9Ej5fM  reason: not valid java name */
    public final float m1473getSheetPeekHeightD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.BottomSheetDefaults.SheetPeekHeight
            return r0
    }

    public final androidx.compose.foundation.layout.WindowInsets getWindowInsets(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C316@12492L11:SheetDefaults.kt#uh7d8r"
            r1 = -511309409(0xffffffffe186099f, float:-3.0906962E20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.BottomSheetDefaults.<get-windowInsets> (SheetDefaults.kt:316)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.foundation.layout.WindowInsets$Companion r5 = androidx.compose.foundation.layout.WindowInsets.Companion
            r0 = 6
            androidx.compose.foundation.layout.WindowInsets r5 = androidx.compose.foundation.layout.WindowInsets_androidKt.getSafeDrawing(r5, r4, r0)
            androidx.compose.foundation.layout.WindowInsetsSides$Companion r0 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
            int r0 = r0.m772getBottomJoeWqyM()
            androidx.compose.foundation.layout.WindowInsets r5 = androidx.compose.foundation.layout.WindowInsetsKt.m752onlybOOhFvg(r5, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L2e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2e:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }
}
