package androidx.compose.material3;
/* compiled from: MaterialTheme.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aD\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\b0\u0010¢\u0006\u0002\b\u0011H\u0001¢\u0006\u0002\u0010\u0012\u001a>\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\b0\u0010¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010\u0012\u001a\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\nH\u0001¢\u0006\u0002\u0010\u0016\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"LocalUsingExpressiveTheme", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "getLocalUsingExpressiveTheme", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "TextSelectionBackgroundOpacity", "", "MaterialExpressiveTheme", "", "colorScheme", "Landroidx/compose/material3/ColorScheme;", "shapes", "Landroidx/compose/material3/Shapes;", "typography", "Landroidx/compose/material3/Typography;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/material3/Shapes;Landroidx/compose/material3/Typography;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "MaterialTheme", "rememberTextSelectionColors", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/text/selection/TextSelectionColors;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MaterialThemeKt {
    private static final androidx.compose.runtime.ProvidableCompositionLocal<java.lang.Boolean> LocalUsingExpressiveTheme = null;
    public static final float TextSelectionBackgroundOpacity = 0.4f;

    static {
            androidx.compose.material3.MaterialThemeKt$LocalUsingExpressiveTheme$1 r0 = androidx.compose.material3.MaterialThemeKt$LocalUsingExpressiveTheme$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(r0)
            androidx.compose.material3.MaterialThemeKt.LocalUsingExpressiveTheme = r0
            return
    }

    public static final void MaterialExpressiveTheme(androidx.compose.material3.ColorScheme r8, androidx.compose.material3.Shapes r9, androidx.compose.material3.Typography r10, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = -1399457222(0xffffffffac95fa3a, float:-4.2626154E-12)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(MaterialExpressiveTheme)P(!1,2,3)134@5791L7:MaterialTheme.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r14 & 1
            if (r1 == 0) goto L13
            r2 = r13 | 6
            goto L23
        L13:
            r2 = r13 & 6
            if (r2 != 0) goto L22
            boolean r2 = r12.changed(r8)
            if (r2 == 0) goto L1f
            r2 = 4
            goto L20
        L1f:
            r2 = 2
        L20:
            r2 = r2 | r13
            goto L23
        L22:
            r2 = r13
        L23:
            r3 = r14 & 2
            if (r3 == 0) goto L2a
            r2 = r2 | 48
            goto L3a
        L2a:
            r4 = r13 & 48
            if (r4 != 0) goto L3a
            boolean r4 = r12.changed(r9)
            if (r4 == 0) goto L37
            r4 = 32
            goto L39
        L37:
            r4 = 16
        L39:
            r2 = r2 | r4
        L3a:
            r4 = r14 & 4
            if (r4 == 0) goto L41
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L51
        L41:
            r5 = r13 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L51
            boolean r5 = r12.changed(r10)
            if (r5 == 0) goto L4e
            r5 = 256(0x100, float:3.59E-43)
            goto L50
        L4e:
            r5 = 128(0x80, float:1.8E-43)
        L50:
            r2 = r2 | r5
        L51:
            r5 = r14 & 8
            if (r5 == 0) goto L58
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            goto L68
        L58:
            r5 = r13 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L68
            boolean r5 = r12.changedInstance(r11)
            if (r5 == 0) goto L65
            r5 = 2048(0x800, float:2.87E-42)
            goto L67
        L65:
            r5 = 1024(0x400, float:1.435E-42)
        L67:
            r2 = r2 | r5
        L68:
            r5 = r2 & 1171(0x493, float:1.641E-42)
            r6 = 1170(0x492, float:1.64E-42)
            if (r5 != r6) goto L7d
            boolean r5 = r12.getSkipping()
            if (r5 != 0) goto L75
            goto L7d
        L75:
            r12.skipToGroupEnd()
        L78:
            r2 = r8
            r3 = r9
            r4 = r10
            goto L149
        L7d:
            r5 = 0
            if (r1 == 0) goto L81
            r8 = r5
        L81:
            if (r3 == 0) goto L84
            r9 = r5
        L84:
            if (r4 == 0) goto L87
            r10 = r5
        L87:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L93
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.MaterialExpressiveTheme (MaterialTheme.kt:133)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r2, r1, r3)
        L93:
            androidx.compose.runtime.ProvidableCompositionLocal<java.lang.Boolean> r0 = androidx.compose.material3.MaterialThemeKt.LocalUsingExpressiveTheme
            r1 = r0
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            r3 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r4 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r3, r4)
            java.lang.Object r1 = r12.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L110
            r0 = 547059915(0x209b78cb, float:2.6337955E-19)
            r12.startReplaceGroup(r0)
            java.lang.String r0 = "135@5810L240"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r0)
            r0 = 1126027167(0x431dcf9f, float:157.81102)
            r12.startReplaceGroup(r0)
            java.lang.String r0 = "136@5880L11"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r0)
            r0 = 6
            if (r8 != 0) goto Lcf
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r12, r0)
            goto Ld0
        Lcf:
            r1 = r8
        Ld0:
            r12.endReplaceGroup()
            r3 = 1126029309(0x431dd7fd, float:157.8437)
            r12.startReplaceGroup(r3)
            java.lang.String r3 = "137@5946L10"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r3)
            if (r10 != 0) goto Le7
            androidx.compose.material3.MaterialTheme r3 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.Typography r3 = r3.getTypography(r12, r0)
            goto Le8
        Le7:
            r3 = r10
        Le8:
            r12.endReplaceGroup()
            r4 = 1126031253(0x431ddf95, float:157.87337)
            r12.startReplaceGroup(r4)
            java.lang.String r4 = "138@6003L6"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r4)
            if (r9 != 0) goto Lff
            androidx.compose.material3.MaterialTheme r4 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.Shapes r0 = r4.getShapes(r12, r0)
            goto L100
        Lff:
            r0 = r9
        L100:
            r12.endReplaceGroup()
            r6 = r2 & 7168(0x1c00, float:1.0045E-41)
            r7 = 0
            r2 = r0
            r4 = r11
            r5 = r12
            MaterialTheme(r1, r2, r3, r4, r5, r6, r7)
            r12.endReplaceGroup()
            goto L13e
        L110:
            r1 = 547327197(0x209f8cdd, float:2.7028863E-19)
            r12.startReplaceGroup(r1)
            java.lang.String r1 = "142@6138L412,142@6072L478"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = 1
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            androidx.compose.runtime.ProvidedValue r0 = r0.provides(r2)
            androidx.compose.material3.MaterialThemeKt$MaterialExpressiveTheme$1 r2 = new androidx.compose.material3.MaterialThemeKt$MaterialExpressiveTheme$1
            r2.<init>(r8, r9, r10, r11)
            r3 = 54
            r4 = 2050809758(0x7a3cdf9e, float:2.4517183E35)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r4, r1, r2, r12, r3)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            int r2 = androidx.compose.runtime.ProvidedValue.$stable
            r2 = r2 | 48
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r0, r1, r12, r2)
            r12.endReplaceGroup()
        L13e:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L78
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L78
        L149:
            androidx.compose.runtime.ScopeUpdateScope r8 = r12.endRestartGroup()
            if (r8 == 0) goto L15d
            androidx.compose.material3.MaterialThemeKt$MaterialExpressiveTheme$2 r9 = new androidx.compose.material3.MaterialThemeKt$MaterialExpressiveTheme$2
            r1 = r9
            r5 = r11
            r6 = r13
            r7 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        L15d:
            return
    }

    public static final void MaterialTheme(androidx.compose.material3.ColorScheme r18, androidx.compose.material3.Shapes r19, androidx.compose.material3.Typography r20, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
            r4 = r21
            r5 = r23
            r0 = -2127166334(0xffffffff81360482, float:-3.3431355E-38)
            r1 = r22
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(MaterialTheme)P(!1,2,3)51@2364L11,52@2412L6,53@2463L10,56@2542L32,57@2601L40,67@3101L81,59@2681L501:MaterialTheme.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r5 & 6
            r3 = 4
            r13 = 2
            if (r2 != 0) goto L2b
            r2 = r24 & 1
            if (r2 != 0) goto L26
            r2 = r18
            boolean r6 = r1.changed(r2)
            if (r6 == 0) goto L28
            r6 = r3
            goto L29
        L26:
            r2 = r18
        L28:
            r6 = r13
        L29:
            r6 = r6 | r5
            goto L2e
        L2b:
            r2 = r18
            r6 = r5
        L2e:
            r7 = r5 & 48
            if (r7 != 0) goto L47
            r7 = r24 & 2
            if (r7 != 0) goto L41
            r7 = r19
            boolean r8 = r1.changed(r7)
            if (r8 == 0) goto L43
            r8 = 32
            goto L45
        L41:
            r7 = r19
        L43:
            r8 = 16
        L45:
            r6 = r6 | r8
            goto L49
        L47:
            r7 = r19
        L49:
            r8 = r5 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L62
            r8 = r24 & 4
            if (r8 != 0) goto L5c
            r8 = r20
            boolean r9 = r1.changed(r8)
            if (r9 == 0) goto L5e
            r9 = 256(0x100, float:3.59E-43)
            goto L60
        L5c:
            r8 = r20
        L5e:
            r9 = 128(0x80, float:1.8E-43)
        L60:
            r6 = r6 | r9
            goto L64
        L62:
            r8 = r20
        L64:
            r9 = r24 & 8
            if (r9 == 0) goto L6b
            r6 = r6 | 3072(0xc00, float:4.305E-42)
            goto L7b
        L6b:
            r9 = r5 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L7b
            boolean r9 = r1.changedInstance(r4)
            if (r9 == 0) goto L78
            r9 = 2048(0x800, float:2.87E-42)
            goto L7a
        L78:
            r9 = 1024(0x400, float:1.435E-42)
        L7a:
            r6 = r6 | r9
        L7b:
            r9 = r6 & 1171(0x493, float:1.641E-42)
            r10 = 1170(0x492, float:1.64E-42)
            if (r9 != r10) goto L8f
            boolean r9 = r1.getSkipping()
            if (r9 != 0) goto L88
            goto L8f
        L88:
            r1.skipToGroupEnd()
            r15 = r7
            r3 = r8
            goto L165
        L8f:
            r1.startDefaults()
            r9 = r5 & 1
            r14 = 6
            if (r9 == 0) goto Lb2
            boolean r9 = r1.getDefaultsInvalid()
            if (r9 == 0) goto L9e
            goto Lb2
        L9e:
            r1.skipToGroupEnd()
            r9 = r24 & 1
            if (r9 == 0) goto La7
            r6 = r6 & (-15)
        La7:
            r9 = r24 & 2
            if (r9 == 0) goto Lad
            r6 = r6 & (-113(0xffffffffffffff8f, float:NaN))
        Lad:
            r9 = r24 & 4
            if (r9 == 0) goto Ld6
            goto Ld4
        Lb2:
            r9 = r24 & 1
            if (r9 == 0) goto Lbe
            androidx.compose.material3.MaterialTheme r2 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r2 = r2.getColorScheme(r1, r14)
            r6 = r6 & (-15)
        Lbe:
            r9 = r24 & 2
            if (r9 == 0) goto Lca
            androidx.compose.material3.MaterialTheme r7 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.Shapes r7 = r7.getShapes(r1, r14)
            r6 = r6 & (-113(0xffffffffffffff8f, float:NaN))
        Lca:
            r9 = r24 & 4
            if (r9 == 0) goto Ld6
            androidx.compose.material3.MaterialTheme r8 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.Typography r8 = r8.getTypography(r1, r14)
        Ld4:
            r6 = r6 & (-897(0xfffffffffffffc7f, float:NaN))
        Ld6:
            r11 = r6
            r15 = r7
            r12 = r8
            r1.endDefaults()
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto Le8
            r6 = -1
            java.lang.String r7 = "androidx.compose.material3.MaterialTheme (MaterialTheme.kt:55)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r11, r6, r7)
        Le8:
            r0 = 0
            r16 = 7
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = r1
            r17 = r11
            r11 = r0
            r0 = r12
            r12 = r16
            androidx.compose.foundation.Indication r6 = androidx.compose.material3.RippleKt.m2087rippleOrFallbackImplementation9IZ8Weo(r6, r7, r8, r10, r11, r12)
            r7 = r17 & 14
            androidx.compose.foundation.text.selection.TextSelectionColors r7 = rememberTextSelectionColors(r2, r1, r7)
            androidx.compose.runtime.ProvidedValue[] r8 = new androidx.compose.runtime.ProvidedValue[r14]
            androidx.compose.runtime.ProvidableCompositionLocal r9 = androidx.compose.material3.ColorSchemeKt.getLocalColorScheme()
            androidx.compose.runtime.ProvidedValue r9 = r9.provides(r2)
            r10 = 0
            r8[r10] = r9
            androidx.compose.runtime.ProvidableCompositionLocal r9 = androidx.compose.foundation.IndicationKt.getLocalIndication()
            androidx.compose.runtime.ProvidedValue r6 = r9.provides(r6)
            r9 = 1
            r8[r9] = r6
            androidx.compose.runtime.ProvidableCompositionLocal r6 = androidx.compose.material.ripple.RippleThemeKt.getLocalRippleTheme()
            androidx.compose.material3.CompatRippleTheme r10 = androidx.compose.material3.CompatRippleTheme.INSTANCE
            androidx.compose.runtime.ProvidedValue r6 = r6.provides(r10)
            r8[r13] = r6
            androidx.compose.runtime.ProvidableCompositionLocal r6 = androidx.compose.material3.ShapesKt.getLocalShapes()
            androidx.compose.runtime.ProvidedValue r6 = r6.provides(r15)
            r10 = 3
            r8[r10] = r6
            androidx.compose.runtime.ProvidableCompositionLocal r6 = androidx.compose.foundation.text.selection.TextSelectionColorsKt.getLocalTextSelectionColors()
            androidx.compose.runtime.ProvidedValue r6 = r6.provides(r7)
            r8[r3] = r6
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.material3.TypographyKt.getLocalTypography()
            androidx.compose.runtime.ProvidedValue r3 = r3.provides(r0)
            r6 = 5
            r8[r6] = r3
            androidx.compose.material3.MaterialThemeKt$MaterialTheme$1 r3 = new androidx.compose.material3.MaterialThemeKt$MaterialTheme$1
            r3.<init>(r0, r4)
            r6 = 54
            r7 = -1066563262(0xffffffffc06d8942, float:-3.7115026)
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r7, r9, r3, r1, r6)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            int r6 = androidx.compose.runtime.ProvidedValue.$stable
            r6 = r6 | 48
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r8, r3, r1, r6)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L164
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L164:
            r3 = r0
        L165:
            androidx.compose.runtime.ScopeUpdateScope r7 = r1.endRestartGroup()
            if (r7 == 0) goto L17e
            androidx.compose.material3.MaterialThemeKt$MaterialTheme$2 r8 = new androidx.compose.material3.MaterialThemeKt$MaterialTheme$2
            r0 = r8
            r1 = r2
            r2 = r15
            r4 = r21
            r5 = r23
            r6 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r7.updateScope(r8)
        L17e:
            return
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<java.lang.Boolean> getLocalUsingExpressiveTheme() {
            androidx.compose.runtime.ProvidableCompositionLocal<java.lang.Boolean> r0 = androidx.compose.material3.MaterialThemeKt.LocalUsingExpressiveTheme
            return r0
    }

    public static final androidx.compose.foundation.text.selection.TextSelectionColors rememberTextSelectionColors(androidx.compose.material3.ColorScheme r11, androidx.compose.runtime.Composer r12, int r13) {
            java.lang.String r0 = "C(rememberTextSelectionColors)161@6816L198:MaterialTheme.kt#uh7d8r"
            r1 = 1866455512(0x6f3fd9d8, float:5.9374994E28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.rememberTextSelectionColors (MaterialTheme.kt:159)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r13, r0, r2)
        L14:
            long r0 = r11.m1590getPrimary0d7_KjU()
            r11 = -1160063291(0xffffffffbadad6c5, float:-0.0016696086)
            java.lang.String r13 = "CC(remember):MaterialTheme.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r11, r13)
            boolean r11 = r12.changed(r0)
            java.lang.Object r13 = r12.rememberedValue()
            if (r11 != 0) goto L32
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r13 != r11) goto L4b
        L32:
            androidx.compose.foundation.text.selection.TextSelectionColors r13 = new androidx.compose.foundation.text.selection.TextSelectionColors
            r9 = 14
            r10 = 0
            r5 = 1053609165(0x3ecccccd, float:0.4)
            r6 = 0
            r7 = 0
            r8 = 0
            r3 = r0
            long r6 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r3, r5, r6, r7, r8, r9, r10)
            r8 = 0
            r3 = r13
            r4 = r0
            r3.<init>(r4, r6, r8)
            r12.updateRememberedValue(r13)
        L4b:
            androidx.compose.foundation.text.selection.TextSelectionColors r13 = (androidx.compose.foundation.text.selection.TextSelectionColors) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L59
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L59:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r13
    }
}
