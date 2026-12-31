package androidx.compose.material3;
/* compiled from: Divider.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a0\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a0\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\t\u001a0\u0010\f\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\r\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000e"}, d2 = {"Divider", "", "modifier", "Landroidx/compose/ui/Modifier;", "thickness", "Landroidx/compose/ui/unit/Dp;", "color", "Landroidx/compose/ui/graphics/Color;", "Divider-9IZ8Weo", "(Landroidx/compose/ui/Modifier;FJLandroidx/compose/runtime/Composer;II)V", "HorizontalDivider", "HorizontalDivider-9IZ8Weo", "VerticalDivider", "VerticalDivider-9IZ8Weo", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DividerKt {
    @kotlin.Deprecated(message = "Renamed to HorizontalDivider", replaceWith = @kotlin.ReplaceWith(expression = "HorizontalDivider(modifier, thickness, color)", imports = {}))
    /* renamed from: Divider-9IZ8Weo  reason: not valid java name */
    public static final void m1751Divider9IZ8Weo(androidx.compose.ui.Modifier r8, float r9, long r10, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = 1562471785(0x5d216d69, float:7.270043E17)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(Divider)P(1,2:c#ui.unit.Dp,0:c#ui.graphics.Color)100@3659L5,108@3840L78:Divider.kt#uh7d8r"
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
            r4 = r13 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L4e
            r4 = r14 & 4
            if (r4 != 0) goto L4b
            boolean r4 = r12.changed(r10)
            if (r4 == 0) goto L4b
            r4 = 256(0x100, float:3.59E-43)
            goto L4d
        L4b:
            r4 = 128(0x80, float:1.8E-43)
        L4d:
            r2 = r2 | r4
        L4e:
            r4 = r2 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            if (r4 != r5) goto L63
            boolean r4 = r12.getSkipping()
            if (r4 != 0) goto L5b
            goto L63
        L5b:
            r12.skipToGroupEnd()
        L5e:
            r2 = r8
            r3 = r9
            r4 = r10
            goto L104
        L63:
            r12.startDefaults()
            r4 = r13 & 1
            if (r4 == 0) goto L7b
            boolean r4 = r12.getDefaultsInvalid()
            if (r4 == 0) goto L71
            goto L7b
        L71:
            r12.skipToGroupEnd()
            r1 = r14 & 4
            if (r1 == 0) goto L95
        L78:
            r2 = r2 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L95
        L7b:
            if (r1 == 0) goto L81
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
        L81:
            if (r3 == 0) goto L89
            androidx.compose.material3.DividerDefaults r9 = androidx.compose.material3.DividerDefaults.INSTANCE
            float r9 = r9.m1750getThicknessD9Ej5fM()
        L89:
            r1 = r14 & 4
            if (r1 == 0) goto L95
            androidx.compose.material3.DividerDefaults r10 = androidx.compose.material3.DividerDefaults.INSTANCE
            r11 = 6
            long r10 = r10.getColor(r12, r11)
            goto L78
        L95:
            r12.endDefaults()
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto La4
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.Divider (Divider.kt:101)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r2, r1, r3)
        La4:
            r0 = -433645095(0xffffffffe62719d9, float:-1.97278E23)
            r12.startReplaceGroup(r0)
            java.lang.String r0 = "*104@3767L7"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r0)
            androidx.compose.ui.unit.Dp$Companion r0 = androidx.compose.ui.unit.Dp.Companion
            float r0 = r0.m6317getHairlineD9Ej5fM()
            boolean r0 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r9, r0)
            if (r0 == 0) goto Lde
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r2 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r2)
            java.lang.Object r0 = r12.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.ui.unit.Density r0 = (androidx.compose.ui.unit.Density) r0
            float r0 = r0.getDensity()
            r1 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 / r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            goto Ldf
        Lde:
            r0 = r9
        Ldf:
            r12.endReplaceGroup()
            r1 = 0
            r2 = 0
            r3 = 1
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r8, r1, r3, r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r0)
            r5 = 2
            r6 = 0
            r4 = 0
            r2 = r10
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.BackgroundKt.m236backgroundbw27NRU$default(r1, r2, r4, r5, r6)
            r1 = 0
            androidx.compose.foundation.layout.BoxKt.Box(r0, r12, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L5e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L5e
        L104:
            androidx.compose.runtime.ScopeUpdateScope r8 = r12.endRestartGroup()
            if (r8 == 0) goto L117
            androidx.compose.material3.DividerKt$Divider$1 r9 = new androidx.compose.material3.DividerKt$Divider$1
            r1 = r9
            r6 = r13
            r7 = r14
            r1.<init>(r2, r3, r4, r6, r7)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        L117:
            return
    }

    /* renamed from: HorizontalDivider-9IZ8Weo  reason: not valid java name */
    public static final void m1752HorizontalDivider9IZ8Weo(androidx.compose.ui.Modifier r8, float r9, long r10, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = 75144485(0x47a9d25, float:2.9459516E-36)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(HorizontalDivider)P(1,2:c#ui.unit.Dp,0:c#ui.graphics.Color)52@2069L5,54@2134L220,54@2084L270:Divider.kt#uh7d8r"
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
            r4 = 32
            if (r3 == 0) goto L2c
            r2 = r2 | 48
            goto L3b
        L2c:
            r5 = r13 & 48
            if (r5 != 0) goto L3b
            boolean r5 = r12.changed(r9)
            if (r5 == 0) goto L38
            r5 = r4
            goto L3a
        L38:
            r5 = 16
        L3a:
            r2 = r2 | r5
        L3b:
            r5 = r13 & 384(0x180, float:5.38E-43)
            r6 = 256(0x100, float:3.59E-43)
            if (r5 != 0) goto L50
            r5 = r14 & 4
            if (r5 != 0) goto L4d
            boolean r5 = r12.changed(r10)
            if (r5 == 0) goto L4d
            r5 = r6
            goto L4f
        L4d:
            r5 = 128(0x80, float:1.8E-43)
        L4f:
            r2 = r2 | r5
        L50:
            r5 = r2 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r5 != r7) goto L65
            boolean r5 = r12.getSkipping()
            if (r5 != 0) goto L5d
            goto L65
        L5d:
            r12.skipToGroupEnd()
        L60:
            r2 = r8
            r3 = r9
            r4 = r10
            goto L100
        L65:
            r12.startDefaults()
            r5 = r13 & 1
            if (r5 == 0) goto L7d
            boolean r5 = r12.getDefaultsInvalid()
            if (r5 == 0) goto L73
            goto L7d
        L73:
            r12.skipToGroupEnd()
            r1 = r14 & 4
            if (r1 == 0) goto L97
        L7a:
            r2 = r2 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L97
        L7d:
            if (r1 == 0) goto L83
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
        L83:
            if (r3 == 0) goto L8b
            androidx.compose.material3.DividerDefaults r9 = androidx.compose.material3.DividerDefaults.INSTANCE
            float r9 = r9.m1750getThicknessD9Ej5fM()
        L8b:
            r1 = r14 & 4
            if (r1 == 0) goto L97
            androidx.compose.material3.DividerDefaults r10 = androidx.compose.material3.DividerDefaults.INSTANCE
            r11 = 6
            long r10 = r10.getColor(r12, r11)
            goto L7a
        L97:
            r12.endDefaults()
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto La6
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.HorizontalDivider (Divider.kt:54)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r2, r1, r3)
        La6:
            r0 = 0
            r1 = 0
            r3 = 1
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r8, r0, r3, r1)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r0, r9)
            r1 = -873178642(0xffffffffcbf459ee, float:-3.2027612E7)
            java.lang.String r5 = "CC(remember):Divider.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r5)
            r1 = r2 & 112(0x70, float:1.57E-43)
            r5 = 0
            if (r1 != r4) goto Lc0
            r1 = r3
            goto Lc1
        Lc0:
            r1 = r5
        Lc1:
            r4 = r2 & 896(0x380, float:1.256E-42)
            r4 = r4 ^ 384(0x180, float:5.38E-43)
            if (r4 <= r6) goto Lcd
            boolean r4 = r12.changed(r10)
            if (r4 != 0) goto Ld3
        Lcd:
            r2 = r2 & 384(0x180, float:5.38E-43)
            if (r2 != r6) goto Ld2
            goto Ld3
        Ld2:
            r3 = r5
        Ld3:
            r1 = r1 | r3
            java.lang.Object r2 = r12.rememberedValue()
            if (r1 != 0) goto Le2
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto Led
        Le2:
            androidx.compose.material3.DividerKt$HorizontalDivider$1$1 r1 = new androidx.compose.material3.DividerKt$HorizontalDivider$1$1
            r1.<init>(r9, r10)
            r2 = r1
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r12.updateRememberedValue(r2)
        Led:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.foundation.CanvasKt.Canvas(r0, r2, r12, r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L60
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L60
        L100:
            androidx.compose.runtime.ScopeUpdateScope r8 = r12.endRestartGroup()
            if (r8 == 0) goto L113
            androidx.compose.material3.DividerKt$HorizontalDivider$2 r9 = new androidx.compose.material3.DividerKt$HorizontalDivider$2
            r1 = r9
            r6 = r13
            r7 = r14
            r1.<init>(r2, r3, r4, r6, r7)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        L113:
            return
    }

    /* renamed from: VerticalDivider-9IZ8Weo  reason: not valid java name */
    public static final void m1753VerticalDivider9IZ8Weo(androidx.compose.ui.Modifier r8, float r9, long r10, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = -1534852205(0xffffffffa4840393, float:-5.725193E-17)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(VerticalDivider)P(1,2:c#ui.unit.Dp,0:c#ui.graphics.Color)81@3089L5,83@3154L221,83@3104L271:Divider.kt#uh7d8r"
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
            r4 = 32
            if (r3 == 0) goto L2c
            r2 = r2 | 48
            goto L3b
        L2c:
            r5 = r13 & 48
            if (r5 != 0) goto L3b
            boolean r5 = r12.changed(r9)
            if (r5 == 0) goto L38
            r5 = r4
            goto L3a
        L38:
            r5 = 16
        L3a:
            r2 = r2 | r5
        L3b:
            r5 = r13 & 384(0x180, float:5.38E-43)
            r6 = 256(0x100, float:3.59E-43)
            if (r5 != 0) goto L50
            r5 = r14 & 4
            if (r5 != 0) goto L4d
            boolean r5 = r12.changed(r10)
            if (r5 == 0) goto L4d
            r5 = r6
            goto L4f
        L4d:
            r5 = 128(0x80, float:1.8E-43)
        L4f:
            r2 = r2 | r5
        L50:
            r5 = r2 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r5 != r7) goto L65
            boolean r5 = r12.getSkipping()
            if (r5 != 0) goto L5d
            goto L65
        L5d:
            r12.skipToGroupEnd()
        L60:
            r2 = r8
            r3 = r9
            r4 = r10
            goto L100
        L65:
            r12.startDefaults()
            r5 = r13 & 1
            if (r5 == 0) goto L7d
            boolean r5 = r12.getDefaultsInvalid()
            if (r5 == 0) goto L73
            goto L7d
        L73:
            r12.skipToGroupEnd()
            r1 = r14 & 4
            if (r1 == 0) goto L97
        L7a:
            r2 = r2 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L97
        L7d:
            if (r1 == 0) goto L83
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
        L83:
            if (r3 == 0) goto L8b
            androidx.compose.material3.DividerDefaults r9 = androidx.compose.material3.DividerDefaults.INSTANCE
            float r9 = r9.m1750getThicknessD9Ej5fM()
        L8b:
            r1 = r14 & 4
            if (r1 == 0) goto L97
            androidx.compose.material3.DividerDefaults r10 = androidx.compose.material3.DividerDefaults.INSTANCE
            r11 = 6
            long r10 = r10.getColor(r12, r11)
            goto L7a
        L97:
            r12.endDefaults()
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto La6
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.VerticalDivider (Divider.kt:83)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r2, r1, r3)
        La6:
            r0 = 0
            r1 = 0
            r3 = 1
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.fillMaxHeight$default(r8, r0, r3, r1)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m731width3ABfNKs(r0, r9)
            r1 = -662977123(0xffffffffd87bc59d, float:-1.10730464E15)
            java.lang.String r5 = "CC(remember):Divider.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r5)
            r1 = r2 & 112(0x70, float:1.57E-43)
            r5 = 0
            if (r1 != r4) goto Lc0
            r1 = r3
            goto Lc1
        Lc0:
            r1 = r5
        Lc1:
            r4 = r2 & 896(0x380, float:1.256E-42)
            r4 = r4 ^ 384(0x180, float:5.38E-43)
            if (r4 <= r6) goto Lcd
            boolean r4 = r12.changed(r10)
            if (r4 != 0) goto Ld3
        Lcd:
            r2 = r2 & 384(0x180, float:5.38E-43)
            if (r2 != r6) goto Ld2
            goto Ld3
        Ld2:
            r3 = r5
        Ld3:
            r1 = r1 | r3
            java.lang.Object r2 = r12.rememberedValue()
            if (r1 != 0) goto Le2
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto Led
        Le2:
            androidx.compose.material3.DividerKt$VerticalDivider$1$1 r1 = new androidx.compose.material3.DividerKt$VerticalDivider$1$1
            r1.<init>(r9, r10)
            r2 = r1
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r12.updateRememberedValue(r2)
        Led:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.foundation.CanvasKt.Canvas(r0, r2, r12, r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L60
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L60
        L100:
            androidx.compose.runtime.ScopeUpdateScope r8 = r12.endRestartGroup()
            if (r8 == 0) goto L113
            androidx.compose.material3.DividerKt$VerticalDivider$2 r9 = new androidx.compose.material3.DividerKt$VerticalDivider$2
            r1 = r9
            r6 = r13
            r7 = r14
            r1.<init>(r2, r3, r4, r6, r7)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        L113:
            return
    }
}
