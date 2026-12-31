package androidx.compose.material3;
/* compiled from: TabRow.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJD\u0010 \u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010!\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\t2\b\b\u0002\u0010\"\u001a\u00020#H\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010%J0\u0010&\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b'\u0010\u001fJ\u0012\u0010(\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010)\u001a\u00020*R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R \u0010\b\u001a\u00020\t8GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\fR \u0010\r\u001a\u00020\t8GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\u000e\u0010\u0002\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0010\u001a\u00020\t8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0012\u001a\u00020\t8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0014\u001a\u00020\t8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0016\u001a\u00020\t8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0017\u0010\f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006+²\u0006\n\u0010,\u001a\u00020\u0004X\u008a\u0084\u0002²\u0006\n\u0010-\u001a\u00020\u0004X\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material3/TabRowDefaults;", "", "()V", "ScrollableTabRowEdgeStartPadding", "Landroidx/compose/ui/unit/Dp;", "getScrollableTabRowEdgeStartPadding-D9Ej5fM", "()F", "F", "containerColor", "Landroidx/compose/ui/graphics/Color;", "getContainerColor$annotations", "getContainerColor", "(Landroidx/compose/runtime/Composer;I)J", "contentColor", "getContentColor$annotations", "getContentColor", "primaryContainerColor", "getPrimaryContainerColor", "primaryContentColor", "getPrimaryContentColor", "secondaryContainerColor", "getSecondaryContainerColor", "secondaryContentColor", "getSecondaryContentColor", "Indicator", "", "modifier", "Landroidx/compose/ui/Modifier;", "height", "color", "Indicator-9IZ8Weo", "(Landroidx/compose/ui/Modifier;FJLandroidx/compose/runtime/Composer;II)V", "PrimaryIndicator", "width", "shape", "Landroidx/compose/ui/graphics/Shape;", "PrimaryIndicator-10LGxhE", "(Landroidx/compose/ui/Modifier;FFJLandroidx/compose/ui/graphics/Shape;Landroidx/compose/runtime/Composer;II)V", "SecondaryIndicator", "SecondaryIndicator-9IZ8Weo", "tabIndicatorOffset", "currentTabPosition", "Landroidx/compose/material3/TabPosition;", "material3_release", "currentTabWidth", "indicatorOffset"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TabRowDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.TabRowDefaults INSTANCE = null;
    private static final float ScrollableTabRowEdgeStartPadding = 0.0f;

    static {
            androidx.compose.material3.TabRowDefaults r0 = new androidx.compose.material3.TabRowDefaults
            r0.<init>()
            androidx.compose.material3.TabRowDefaults.INSTANCE = r0
            r0 = 52
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TabRowDefaults.ScrollableTabRowEdgeStartPadding = r0
            return
    }

    private TabRowDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    @kotlin.Deprecated(message = "Use TabRowDefaults.primaryContainerColor instead", replaceWith = @kotlin.ReplaceWith(expression = "primaryContainerColor", imports = {}))
    public static /* synthetic */ void getContainerColor$annotations() {
            return
    }

    @kotlin.Deprecated(message = "Use TabRowDefaults.primaryContentColor instead", replaceWith = @kotlin.ReplaceWith(expression = "primaryContentColor", imports = {}))
    public static /* synthetic */ void getContentColor$annotations() {
            return
    }

    @kotlin.Deprecated(message = "Use SecondaryIndicator instead.", replaceWith = @kotlin.ReplaceWith(expression = "SecondaryIndicator(modifier, height, color)", imports = {}))
    /* renamed from: Indicator-9IZ8Weo  reason: not valid java name */
    public final void m2266Indicator9IZ8Weo(androidx.compose.ui.Modifier r16, float r17, long r18, androidx.compose.runtime.Composer r20, int r21, int r22) {
            r15 = this;
            r6 = r21
            r0 = 1454716052(0x56b53494, float:9.961871E13)
            r1 = r20
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(Indicator)P(2,1:c#ui.unit.Dp,0:c#ui.graphics.Color)1202@51501L11,1204@51588L69:TabRow.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r22 & 1
            if (r2 == 0) goto L1a
            r3 = r6 | 6
            r4 = r3
            r3 = r16
            goto L2e
        L1a:
            r3 = r6 & 6
            if (r3 != 0) goto L2b
            r3 = r16
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L28
            r4 = 4
            goto L29
        L28:
            r4 = 2
        L29:
            r4 = r4 | r6
            goto L2e
        L2b:
            r3 = r16
            r4 = r6
        L2e:
            r5 = r22 & 2
            if (r5 == 0) goto L35
            r4 = r4 | 48
            goto L48
        L35:
            r7 = r6 & 48
            if (r7 != 0) goto L48
            r7 = r17
            boolean r8 = r1.changed(r7)
            if (r8 == 0) goto L44
            r8 = 32
            goto L46
        L44:
            r8 = 16
        L46:
            r4 = r4 | r8
            goto L4a
        L48:
            r7 = r17
        L4a:
            r8 = r6 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L63
            r8 = r22 & 4
            if (r8 != 0) goto L5d
            r8 = r18
            boolean r10 = r1.changed(r8)
            if (r10 == 0) goto L5f
            r10 = 256(0x100, float:3.59E-43)
            goto L61
        L5d:
            r8 = r18
        L5f:
            r10 = 128(0x80, float:1.8E-43)
        L61:
            r4 = r4 | r10
            goto L65
        L63:
            r8 = r18
        L65:
            r10 = r4 & 147(0x93, float:2.06E-43)
            r11 = 146(0x92, float:2.05E-43)
            if (r10 != r11) goto L7a
            boolean r10 = r1.getSkipping()
            if (r10 != 0) goto L72
            goto L7a
        L72:
            r1.skipToGroupEnd()
            r2 = r3
            r3 = r7
            r4 = r8
            goto Lf1
        L7a:
            r1.startDefaults()
            r10 = r6 & 1
            if (r10 == 0) goto L96
            boolean r10 = r1.getDefaultsInvalid()
            if (r10 == 0) goto L88
            goto L96
        L88:
            r1.skipToGroupEnd()
            r2 = r22 & 4
            if (r2 == 0) goto L91
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        L91:
            r2 = r3
            r3 = r7
        L93:
            r7 = r4
            r4 = r8
            goto Lc2
        L96:
            if (r2 == 0) goto L9d
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L9e
        L9d:
            r2 = r3
        L9e:
            if (r5 == 0) goto La7
            androidx.compose.material3.tokens.PrimaryNavigationTabTokens r3 = androidx.compose.material3.tokens.PrimaryNavigationTabTokens.INSTANCE
            float r3 = r3.m3138getActiveIndicatorHeightD9Ej5fM()
            goto La8
        La7:
            r3 = r7
        La8:
            r5 = r22 & 4
            if (r5 == 0) goto L93
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r7 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r1, r7)
            androidx.compose.material3.tokens.PrimaryNavigationTabTokens r7 = androidx.compose.material3.tokens.PrimaryNavigationTabTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r7 = r7.getActiveIndicatorColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r5, r7)
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
            r13 = r7
            r7 = r4
            r4 = r13
        Lc2:
            r1.endDefaults()
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto Ld1
            r8 = -1
            java.lang.String r9 = "androidx.compose.material3.TabRowDefaults.Indicator (TabRow.kt:1203)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r7, r8, r9)
        Ld1:
            r0 = 0
            r7 = 0
            r8 = 1
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r2, r0, r8, r7)
            androidx.compose.ui.Modifier r7 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r0, r3)
            r11 = 2
            r12 = 0
            r10 = 0
            r8 = r4
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.BackgroundKt.m236backgroundbw27NRU$default(r7, r8, r10, r11, r12)
            r7 = 0
            androidx.compose.foundation.layout.BoxKt.Box(r0, r1, r7)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lf1:
            androidx.compose.runtime.ScopeUpdateScope r8 = r1.endRestartGroup()
            if (r8 == 0) goto L107
            androidx.compose.material3.TabRowDefaults$Indicator$1 r9 = new androidx.compose.material3.TabRowDefaults$Indicator$1
            r0 = r9
            r1 = r15
            r6 = r21
            r7 = r22
            r0.<init>(r1, r2, r3, r4, r6, r7)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        L107:
            return
    }

    /* renamed from: PrimaryIndicator-10LGxhE  reason: not valid java name */
    public final void m2267PrimaryIndicator10LGxhE(androidx.compose.ui.Modifier r17, float r18, float r19, long r20, androidx.compose.ui.graphics.Shape r22, androidx.compose.runtime.Composer r23, int r24, int r25) {
            r16 = this;
            r8 = r24
            r0 = -1895596205(0xffffffff8f037f53, float:-6.4833204E-30)
            r1 = r23
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(PrimaryIndicator)P(2,4:c#ui.unit.Dp,1:c#ui.unit.Dp,0:c#ui.graphics.Color)1222@52283L5,1225@52377L174:TabRow.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r25 & 1
            if (r2 == 0) goto L1a
            r3 = r8 | 6
            r4 = r3
            r3 = r17
            goto L2e
        L1a:
            r3 = r8 & 6
            if (r3 != 0) goto L2b
            r3 = r17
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
            r3 = r17
            r4 = r8
        L2e:
            r5 = r25 & 2
            if (r5 == 0) goto L35
            r4 = r4 | 48
            goto L48
        L35:
            r6 = r8 & 48
            if (r6 != 0) goto L48
            r6 = r18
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
            r6 = r18
        L4a:
            r7 = r25 & 4
            if (r7 == 0) goto L51
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L64
        L51:
            r9 = r8 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L64
            r9 = r19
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
            r9 = r19
        L66:
            r10 = r8 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L7f
            r10 = r25 & 8
            if (r10 != 0) goto L79
            r10 = r20
            boolean r12 = r1.changed(r10)
            if (r12 == 0) goto L7b
            r12 = 2048(0x800, float:2.87E-42)
            goto L7d
        L79:
            r10 = r20
        L7b:
            r12 = 1024(0x400, float:1.435E-42)
        L7d:
            r4 = r4 | r12
            goto L81
        L7f:
            r10 = r20
        L81:
            r12 = r25 & 16
            if (r12 == 0) goto L88
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L9b
        L88:
            r13 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L9b
            r13 = r22
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto L97
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L99
        L97:
            r14 = 8192(0x2000, float:1.148E-41)
        L99:
            r4 = r4 | r14
            goto L9d
        L9b:
            r13 = r22
        L9d:
            r14 = r4 & 9363(0x2493, float:1.312E-41)
            r15 = 9362(0x2492, float:1.3119E-41)
            if (r14 != r15) goto Lb4
            boolean r14 = r1.getSkipping()
            if (r14 != 0) goto Laa
            goto Lb4
        Laa:
            r1.skipToGroupEnd()
            r2 = r3
        Lae:
            r3 = r6
            r4 = r9
            r5 = r10
            r7 = r13
            goto L12d
        Lb4:
            r1.startDefaults()
            r14 = r8 & 1
            if (r14 == 0) goto Lcd
            boolean r14 = r1.getDefaultsInvalid()
            if (r14 == 0) goto Lc2
            goto Lcd
        Lc2:
            r1.skipToGroupEnd()
            r2 = r25 & 8
            if (r2 == 0) goto Lcb
            r4 = r4 & (-7169(0xffffffffffffe3ff, float:NaN))
        Lcb:
            r2 = r3
            goto L104
        Lcd:
            if (r2 == 0) goto Ld4
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto Ld5
        Ld4:
            r2 = r3
        Ld5:
            if (r5 == 0) goto Ldf
            r3 = 24
            float r3 = (float) r3
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            r6 = r3
        Ldf:
            if (r7 == 0) goto Le8
            androidx.compose.material3.tokens.PrimaryNavigationTabTokens r3 = androidx.compose.material3.tokens.PrimaryNavigationTabTokens.INSTANCE
            float r3 = r3.m3138getActiveIndicatorHeightD9Ej5fM()
            r9 = r3
        Le8:
            r3 = r25 & 8
            if (r3 == 0) goto Lf9
            androidx.compose.material3.tokens.PrimaryNavigationTabTokens r3 = androidx.compose.material3.tokens.PrimaryNavigationTabTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getActiveIndicatorColor()
            r5 = 6
            long r10 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r1, r5)
            r4 = r4 & (-7169(0xffffffffffffe3ff, float:NaN))
        Lf9:
            if (r12 == 0) goto L104
            androidx.compose.material3.tokens.PrimaryNavigationTabTokens r3 = androidx.compose.material3.tokens.PrimaryNavigationTabTokens.INSTANCE
            androidx.compose.foundation.shape.RoundedCornerShape r3 = r3.getActiveIndicatorShape()
            androidx.compose.ui.graphics.Shape r3 = (androidx.compose.ui.graphics.Shape) r3
            r13 = r3
        L104:
            r1.endDefaults()
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L113
            r3 = -1
            java.lang.String r5 = "androidx.compose.material3.TabRowDefaults.PrimaryIndicator (TabRow.kt:1224)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r3, r5)
        L113:
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m715requiredHeight3ABfNKs(r2, r9)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m723requiredWidth3ABfNKs(r0, r6)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.BackgroundKt.m235backgroundbw27NRU(r0, r10, r13)
            r3 = 0
            androidx.compose.foundation.layout.SpacerKt.Spacer(r0, r1, r3)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lae
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lae
        L12d:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L144
            androidx.compose.material3.TabRowDefaults$PrimaryIndicator$1 r11 = new androidx.compose.material3.TabRowDefaults$PrimaryIndicator$1
            r0 = r11
            r1 = r16
            r8 = r24
            r9 = r25
            r0.<init>(r1, r2, r3, r4, r5, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L144:
            return
    }

    /* renamed from: SecondaryIndicator-9IZ8Weo  reason: not valid java name */
    public final void m2268SecondaryIndicator9IZ8Weo(androidx.compose.ui.Modifier r16, float r17, long r18, androidx.compose.runtime.Composer r20, int r21, int r22) {
            r15 = this;
            r6 = r21
            r0 = -1498258020(0xffffffffa6b2659c, float:-1.2378772E-15)
            r1 = r20
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(SecondaryIndicator)P(2,1:c#ui.unit.Dp,0:c#ui.graphics.Color)1245@53068L5,1247@53090L69:TabRow.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r22 & 1
            if (r2 == 0) goto L1a
            r3 = r6 | 6
            r4 = r3
            r3 = r16
            goto L2e
        L1a:
            r3 = r6 & 6
            if (r3 != 0) goto L2b
            r3 = r16
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L28
            r4 = 4
            goto L29
        L28:
            r4 = 2
        L29:
            r4 = r4 | r6
            goto L2e
        L2b:
            r3 = r16
            r4 = r6
        L2e:
            r5 = r22 & 2
            if (r5 == 0) goto L35
            r4 = r4 | 48
            goto L48
        L35:
            r7 = r6 & 48
            if (r7 != 0) goto L48
            r7 = r17
            boolean r8 = r1.changed(r7)
            if (r8 == 0) goto L44
            r8 = 32
            goto L46
        L44:
            r8 = 16
        L46:
            r4 = r4 | r8
            goto L4a
        L48:
            r7 = r17
        L4a:
            r8 = r6 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L63
            r8 = r22 & 4
            if (r8 != 0) goto L5d
            r8 = r18
            boolean r10 = r1.changed(r8)
            if (r10 == 0) goto L5f
            r10 = 256(0x100, float:3.59E-43)
            goto L61
        L5d:
            r8 = r18
        L5f:
            r10 = 128(0x80, float:1.8E-43)
        L61:
            r4 = r4 | r10
            goto L65
        L63:
            r8 = r18
        L65:
            r10 = r4 & 147(0x93, float:2.06E-43)
            r11 = 146(0x92, float:2.05E-43)
            if (r10 != r11) goto L7a
            boolean r10 = r1.getSkipping()
            if (r10 != 0) goto L72
            goto L7a
        L72:
            r1.skipToGroupEnd()
            r2 = r3
            r3 = r7
            r4 = r8
            goto Leb
        L7a:
            r1.startDefaults()
            r10 = r6 & 1
            if (r10 == 0) goto L96
            boolean r10 = r1.getDefaultsInvalid()
            if (r10 == 0) goto L88
            goto L96
        L88:
            r1.skipToGroupEnd()
            r2 = r22 & 4
            if (r2 == 0) goto L91
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        L91:
            r2 = r3
            r3 = r7
        L93:
            r7 = r4
            r4 = r8
            goto Lbc
        L96:
            if (r2 == 0) goto L9d
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L9e
        L9d:
            r2 = r3
        L9e:
            if (r5 == 0) goto La7
            androidx.compose.material3.tokens.PrimaryNavigationTabTokens r3 = androidx.compose.material3.tokens.PrimaryNavigationTabTokens.INSTANCE
            float r3 = r3.m3138getActiveIndicatorHeightD9Ej5fM()
            goto La8
        La7:
            r3 = r7
        La8:
            r5 = r22 & 4
            if (r5 == 0) goto L93
            androidx.compose.material3.tokens.PrimaryNavigationTabTokens r5 = androidx.compose.material3.tokens.PrimaryNavigationTabTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getActiveIndicatorColor()
            r7 = 6
            long r7 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r1, r7)
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
            r13 = r7
            r7 = r4
            r4 = r13
        Lbc:
            r1.endDefaults()
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto Lcb
            r8 = -1
            java.lang.String r9 = "androidx.compose.material3.TabRowDefaults.SecondaryIndicator (TabRow.kt:1246)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r7, r8, r9)
        Lcb:
            r0 = 0
            r7 = 0
            r8 = 1
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r2, r0, r8, r7)
            androidx.compose.ui.Modifier r7 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r0, r3)
            r11 = 2
            r12 = 0
            r10 = 0
            r8 = r4
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.BackgroundKt.m236backgroundbw27NRU$default(r7, r8, r10, r11, r12)
            r7 = 0
            androidx.compose.foundation.layout.BoxKt.Box(r0, r1, r7)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Leb
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Leb:
            androidx.compose.runtime.ScopeUpdateScope r8 = r1.endRestartGroup()
            if (r8 == 0) goto L101
            androidx.compose.material3.TabRowDefaults$SecondaryIndicator$1 r9 = new androidx.compose.material3.TabRowDefaults$SecondaryIndicator$1
            r0 = r9
            r1 = r15
            r6 = r21
            r7 = r22
            r0.<init>(r1, r2, r3, r4, r6, r7)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        L101:
            return
    }

    public final long getContainerColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C1159@49855L5:TabRow.kt#uh7d8r"
            r1 = -2026555673(0xffffffff873536e7, float:-1.3633061E-34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.TabRowDefaults.<get-containerColor> (TabRow.kt:1159)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.PrimaryNavigationTabTokens r5 = androidx.compose.material3.tokens.PrimaryNavigationTabTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getContainerColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    public final long getContentColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C1175@50509L5:TabRow.kt#uh7d8r"
            r1 = 1163072359(0x45531367, float:3377.2126)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.TabRowDefaults.<get-contentColor> (TabRow.kt:1175)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.PrimaryNavigationTabTokens r5 = androidx.compose.material3.tokens.PrimaryNavigationTabTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getActiveLabelTextColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    public final long getPrimaryContainerColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C1163@50026L5:TabRow.kt#uh7d8r"
            r1 = -2069154037(0xffffffff84ab370b, float:-4.0252456E-36)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.TabRowDefaults.<get-primaryContainerColor> (TabRow.kt:1163)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.PrimaryNavigationTabTokens r5 = androidx.compose.material3.tokens.PrimaryNavigationTabTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getContainerColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    public final long getPrimaryContentColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C1179@50682L5:TabRow.kt#uh7d8r"
            r1 = 1410362619(0x54106cfb, float:2.4812147E12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.TabRowDefaults.<get-primaryContentColor> (TabRow.kt:1179)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.PrimaryNavigationTabTokens r5 = androidx.compose.material3.tokens.PrimaryNavigationTabTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getActiveLabelTextColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    /* renamed from: getScrollableTabRowEdgeStartPadding-D9Ej5fM  reason: not valid java name */
    public final float m2269getScrollableTabRowEdgeStartPaddingD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.TabRowDefaults.ScrollableTabRowEdgeStartPadding
            return r0
    }

    public final long getSecondaryContainerColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C1167@50203L5:TabRow.kt#uh7d8r"
            r1 = -1938007129(0xffffffff8c7c5ba7, float:-1.9440954E-31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.TabRowDefaults.<get-secondaryContainerColor> (TabRow.kt:1167)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.SecondaryNavigationTabTokens r5 = androidx.compose.material3.tokens.SecondaryNavigationTabTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getContainerColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    public final long getSecondaryContentColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C1183@50861L5:TabRow.kt#uh7d8r"
            r1 = 1166419479(0x45862617, float:4292.761)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.TabRowDefaults.<get-secondaryContentColor> (TabRow.kt:1183)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.SecondaryNavigationTabTokens r5 = androidx.compose.material3.tokens.SecondaryNavigationTabTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getActiveLabelTextColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    public final androidx.compose.ui.Modifier tabIndicatorOffset(androidx.compose.ui.Modifier r3, androidx.compose.material3.TabPosition r4) {
            r2 = this;
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto Le
            androidx.compose.material3.TabRowDefaults$tabIndicatorOffset$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.material3.TabRowDefaults$tabIndicatorOffset$$inlined$debugInspectorInfo$1
            r0.<init>(r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L12
        Le:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L12:
            androidx.compose.material3.TabRowDefaults$tabIndicatorOffset$2 r1 = new androidx.compose.material3.TabRowDefaults$tabIndicatorOffset$2
            r1.<init>(r4)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.ComposedModifierKt.composed(r3, r0, r1)
            return r3
    }
}
