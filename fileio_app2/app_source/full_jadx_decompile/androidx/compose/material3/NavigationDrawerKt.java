package androidx.compose.material3;
/* compiled from: NavigationDrawer.kt */
@kotlin.Metadata(d1 = {"\u0000\u0084\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001at\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0017¢\u0006\u0002\b\u0019¢\u0006\u0002\b\u001aH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001al\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0017¢\u0006\u0002\b\u0019¢\u0006\u0002\b\u001aH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001aQ\u0010\u001f\u001a\u00020\t2\u0011\u0010 \u001a\r\u0012\u0004\u0012\u00020\t0!¢\u0006\u0002\b\u00192\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020#2\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\t0!¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0002\u0010$\u001at\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00052\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0017¢\u0006\u0002\b\u0019¢\u0006\u0002\b\u001aH\u0001ø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001at\u0010*\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0017¢\u0006\u0002\b\u0019¢\u0006\u0002\b\u001aH\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010\u001c\u001al\u0010*\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0017¢\u0006\u0002\b\u0019¢\u0006\u0002\b\u001aH\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010\u001e\u001a`\u0010-\u001a\u00020\t2\u0011\u0010 \u001a\r\u0012\u0004\u0012\u00020\t0!¢\u0006\u0002\b\u00192\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010.\u001a\u00020\u00112\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\t0!¢\u0006\u0002\b\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b/\u00100\u001a\u008e\u0001\u00101\u001a\u00020\t2\u0011\u00102\u001a\r\u0012\u0004\u0012\u00020\t0!¢\u0006\u0002\b\u00192\u0006\u00103\u001a\u00020#2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\t0!2\b\b\u0002\u0010\f\u001a\u00020\r2\u0015\b\u0002\u00105\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010!¢\u0006\u0002\b\u00192\u0015\b\u0002\u00106\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010!¢\u0006\u0002\b\u00192\b\b\u0002\u00107\u001a\u00020\u000f2\b\b\u0002\u00108\u001a\u0002092\n\b\u0002\u0010:\u001a\u0004\u0018\u00010;H\u0007¢\u0006\u0002\u0010<\u001al\u0010=\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0017¢\u0006\u0002\b\u0019¢\u0006\u0002\b\u001aH\u0007ø\u0001\u0000¢\u0006\u0004\b>\u0010\u001e\u001a=\u0010?\u001a\u00020\t2\u0011\u0010 \u001a\r\u0012\u0004\u0012\u00020\t0!¢\u0006\u0002\b\u00192\b\b\u0002\u0010\f\u001a\u00020\r2\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\t0!¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0002\u0010@\u001a>\u0010A\u001a\u00020\t2\u0006\u0010B\u001a\u00020#2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\t0!2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00020!2\u0006\u0010E\u001a\u00020\u0011H\u0003ø\u0001\u0000¢\u0006\u0004\bF\u0010G\u001a \u0010H\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\u00022\u0006\u0010J\u001a\u00020\u00022\u0006\u0010K\u001a\u00020\u0002H\u0002\u001a+\u0010L\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020N2\u0014\b\u0002\u0010O\u001a\u000e\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020#0\u0017H\u0007¢\u0006\u0002\u0010P\u001a\u0014\u0010Q\u001a\u00020\u0002*\u00020R2\u0006\u0010&\u001a\u00020'H\u0002\u001a\u0014\u0010S\u001a\u00020\u0002*\u00020R2\u0006\u0010&\u001a\u00020'H\u0002\u001a\u001c\u0010T\u001a\u00020\r*\u00020\r2\u0006\u0010&\u001a\u00020'2\u0006\u0010U\u001a\u00020#H\u0002\u001a\u001c\u0010V\u001a\u00020\r*\u00020\r2\u0006\u0010&\u001a\u00020'2\u0006\u0010U\u001a\u00020#H\u0002\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0002X\u0082D¢\u0006\u0002\n\u0000\"\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\"\u0010\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006W²\u0006\n\u0010X\u001a\u00020#X\u008a\u008e\u0002²\u0006\n\u0010Y\u001a\u00020\u0002X\u008a\u008e\u0002²\u0006\n\u0010X\u001a\u00020#X\u008a\u008e\u0002"}, d2 = {"AnimationSpec", "Landroidx/compose/animation/core/TweenSpec;", "", "DrawerPositionalThreshold", "DrawerVelocityThreshold", "Landroidx/compose/ui/unit/Dp;", "F", "MinimumDrawerWidth", "DismissibleDrawerSheet", "", "drawerState", "Landroidx/compose/material3/DrawerState;", "modifier", "Landroidx/compose/ui/Modifier;", "drawerShape", "Landroidx/compose/ui/graphics/Shape;", "drawerContainerColor", "Landroidx/compose/ui/graphics/Color;", "drawerContentColor", "drawerTonalElevation", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "DismissibleDrawerSheet-Snr_uVM", "(Landroidx/compose/material3/DrawerState;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFLandroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "DismissibleDrawerSheet-afqeVBk", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFLandroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "DismissibleNavigationDrawer", "drawerContent", "Lkotlin/Function0;", "gesturesEnabled", "", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/DrawerState;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "DrawerSheet", "drawerPredictiveBackState", "Landroidx/compose/material3/DrawerPredictiveBackState;", "DrawerSheet-7zSek6w", "(Landroidx/compose/material3/DrawerPredictiveBackState;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "ModalDrawerSheet", "ModalDrawerSheet-Snr_uVM", "ModalDrawerSheet-afqeVBk", "ModalNavigationDrawer", "scrimColor", "ModalNavigationDrawer-FHprtrg", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/DrawerState;ZJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "NavigationDrawerItem", "label", "selected", "onClick", "icon", "badge", "shape", "colors", "Landroidx/compose/material3/NavigationDrawerItemColors;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/NavigationDrawerItemColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "PermanentDrawerSheet", "PermanentDrawerSheet-afqeVBk", "PermanentNavigationDrawer", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Scrim", "open", "onClose", "fraction", "color", "Scrim-Bx497Mc", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;JLandroidx/compose/runtime/Composer;I)V", "calculateFraction", "a", "b", "pos", "rememberDrawerState", "initialValue", "Landroidx/compose/material3/DrawerValue;", "confirmStateChange", "(Landroidx/compose/material3/DrawerValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/DrawerState;", "calculatePredictiveBackScaleX", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "calculatePredictiveBackScaleY", "predictiveBackDrawerChild", "isRtl", "predictiveBackDrawerContainer", "material3_release", "anchorsInitialized", "minValue"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NavigationDrawerKt {
    private static final androidx.compose.animation.core.TweenSpec<java.lang.Float> AnimationSpec = null;
    private static final float DrawerPositionalThreshold = 0.5f;
    private static final float DrawerVelocityThreshold = 0.0f;
    private static final float MinimumDrawerWidth = 0.0f;

    static {
            r0 = 400(0x190, float:5.6E-43)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.NavigationDrawerKt.DrawerVelocityThreshold = r0
            r0 = 240(0xf0, float:3.36E-43)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.NavigationDrawerKt.MinimumDrawerWidth = r0
            androidx.compose.animation.core.TweenSpec r0 = new androidx.compose.animation.core.TweenSpec
            r5 = 6
            r6 = 0
            r2 = 256(0x100, float:3.59E-43)
            r3 = 0
            r4 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            androidx.compose.material3.NavigationDrawerKt.AnimationSpec = r0
            return
    }

    /* renamed from: DismissibleDrawerSheet-Snr_uVM  reason: not valid java name */
    public static final void m1960DismissibleDrawerSheetSnr_uVM(androidx.compose.material3.DrawerState r27, androidx.compose.ui.Modifier r28, androidx.compose.ui.graphics.Shape r29, long r30, long r32, float r34, androidx.compose.foundation.layout.WindowInsets r35, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r36, androidx.compose.runtime.Composer r37, int r38, int r39) {
            r1 = r27
            r11 = r38
            r12 = r39
            r0 = 1473549901(0x57d4964d, float:4.67484E14)
            r2 = r37
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(DismissibleDrawerSheet)P(4,6,3,1:c#ui.graphics.Color,2:c#ui.graphics.Color,5:c#ui.unit.Dp,7)694@28867L22,695@28923L37,697@29084L12,700@29195L299,700@29154L340:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r12 & 1
            if (r3 == 0) goto L1b
            r3 = r11 | 6
            goto L2b
        L1b:
            r3 = r11 & 6
            if (r3 != 0) goto L2a
            boolean r3 = r2.changed(r1)
            if (r3 == 0) goto L27
            r3 = 4
            goto L28
        L27:
            r3 = 2
        L28:
            r3 = r3 | r11
            goto L2b
        L2a:
            r3 = r11
        L2b:
            r4 = r12 & 2
            if (r4 == 0) goto L32
            r3 = r3 | 48
            goto L45
        L32:
            r5 = r11 & 48
            if (r5 != 0) goto L45
            r5 = r28
            boolean r6 = r2.changed(r5)
            if (r6 == 0) goto L41
            r6 = 32
            goto L43
        L41:
            r6 = 16
        L43:
            r3 = r3 | r6
            goto L47
        L45:
            r5 = r28
        L47:
            r6 = r12 & 4
            if (r6 == 0) goto L4e
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L61
        L4e:
            r7 = r11 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L61
            r7 = r29
            boolean r8 = r2.changed(r7)
            if (r8 == 0) goto L5d
            r8 = 256(0x100, float:3.59E-43)
            goto L5f
        L5d:
            r8 = 128(0x80, float:1.8E-43)
        L5f:
            r3 = r3 | r8
            goto L63
        L61:
            r7 = r29
        L63:
            r8 = r11 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L7c
            r8 = r12 & 8
            if (r8 != 0) goto L76
            r8 = r30
            boolean r10 = r2.changed(r8)
            if (r10 == 0) goto L78
            r10 = 2048(0x800, float:2.87E-42)
            goto L7a
        L76:
            r8 = r30
        L78:
            r10 = 1024(0x400, float:1.435E-42)
        L7a:
            r3 = r3 | r10
            goto L7e
        L7c:
            r8 = r30
        L7e:
            r10 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L95
            r10 = r12 & 16
            r13 = r32
            if (r10 != 0) goto L91
            boolean r10 = r2.changed(r13)
            if (r10 == 0) goto L91
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L93
        L91:
            r10 = 8192(0x2000, float:1.148E-41)
        L93:
            r3 = r3 | r10
            goto L97
        L95:
            r13 = r32
        L97:
            r10 = r12 & 32
            r15 = 196608(0x30000, float:2.75506E-40)
            if (r10 == 0) goto L9f
            r3 = r3 | r15
            goto Lb2
        L9f:
            r15 = r15 & r11
            if (r15 != 0) goto Lb2
            r15 = r34
            boolean r16 = r2.changed(r15)
            if (r16 == 0) goto Lad
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Laf
        Lad:
            r16 = 65536(0x10000, float:9.1835E-41)
        Laf:
            r3 = r3 | r16
            goto Lb4
        Lb2:
            r15 = r34
        Lb4:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r11 & r16
            if (r16 != 0) goto Lce
            r16 = r12 & 64
            r0 = r35
            if (r16 != 0) goto Lc9
            boolean r17 = r2.changed(r0)
            if (r17 == 0) goto Lc9
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Lcb
        Lc9:
            r17 = 524288(0x80000, float:7.34684E-40)
        Lcb:
            r3 = r3 | r17
            goto Ld0
        Lce:
            r0 = r35
        Ld0:
            r0 = r12 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Ld9
            r3 = r3 | r17
            goto Led
        Ld9:
            r0 = r11 & r17
            if (r0 != 0) goto Led
            r0 = r36
            boolean r17 = r2.changedInstance(r0)
            if (r17 == 0) goto Le8
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Lea
        Le8:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Lea:
            r3 = r3 | r17
            goto Lef
        Led:
            r0 = r36
        Lef:
            r17 = 4793491(0x492493, float:6.717112E-39)
            r0 = r3 & r17
            r5 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r5) goto L10b
            boolean r0 = r2.getSkipping()
            if (r0 != 0) goto L100
            goto L10b
        L100:
            r2.skipToGroupEnd()
            r3 = r28
            r10 = r35
            r4 = r7
        L108:
            r6 = r13
            goto L1c6
        L10b:
            r2.startDefaults()
            r0 = r11 & 1
            r5 = -3670017(0xffffffffffc7ffff, float:NaN)
            r17 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L13a
            boolean r0 = r2.getDefaultsInvalid()
            if (r0 == 0) goto L11f
            goto L13a
        L11f:
            r2.skipToGroupEnd()
            r0 = r12 & 8
            if (r0 == 0) goto L128
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L128:
            r0 = r12 & 16
            if (r0 == 0) goto L12e
            r3 = r3 & r17
        L12e:
            r0 = r12 & 64
            if (r0 == 0) goto L133
            r3 = r3 & r5
        L133:
            r0 = r28
            r4 = r7
            r6 = r15
        L137:
            r7 = r35
            goto L17b
        L13a:
            if (r4 == 0) goto L141
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L143
        L141:
            r0 = r28
        L143:
            if (r6 == 0) goto L14a
            androidx.compose.ui.graphics.Shape r4 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            goto L14b
        L14a:
            r4 = r7
        L14b:
            r6 = r12 & 8
            r7 = 6
            if (r6 == 0) goto L158
            androidx.compose.material3.DrawerDefaults r6 = androidx.compose.material3.DrawerDefaults.INSTANCE
            long r8 = r6.getStandardContainerColor(r2, r7)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L158:
            r6 = r12 & 16
            if (r6 == 0) goto L166
            int r6 = r3 >> 9
            r6 = r6 & 14
            long r13 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r8, r2, r6)
            r3 = r3 & r17
        L166:
            if (r10 == 0) goto L16f
            androidx.compose.material3.DrawerDefaults r6 = androidx.compose.material3.DrawerDefaults.INSTANCE
            float r6 = r6.m1754getDismissibleDrawerElevationD9Ej5fM()
            goto L170
        L16f:
            r6 = r15
        L170:
            r10 = r12 & 64
            if (r10 == 0) goto L137
            androidx.compose.material3.DrawerDefaults r10 = androidx.compose.material3.DrawerDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r7 = r10.getWindowInsets(r2, r7)
            r3 = r3 & r5
        L17b:
            r2.endDefaults()
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L18d
            r5 = -1
            java.lang.String r10 = "androidx.compose.material3.DismissibleDrawerSheet (NavigationDrawer.kt:699)"
            r15 = 1473549901(0x57d4964d, float:4.67484E14)
            androidx.compose.runtime.ComposerKt.traceEventStart(r15, r3, r5, r10)
        L18d:
            androidx.compose.material3.NavigationDrawerKt$DismissibleDrawerSheet$2 r5 = new androidx.compose.material3.NavigationDrawerKt$DismissibleDrawerSheet$2
            r17 = r5
            r18 = r7
            r19 = r0
            r20 = r4
            r21 = r8
            r23 = r13
            r25 = r6
            r26 = r36
            r17.<init>(r18, r19, r20, r21, r23, r25, r26)
            r10 = 54
            r15 = -807955710(0xffffffffcfd79302, float:-7.2334715E9)
            r28 = r0
            r0 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r15, r0, r5, r2, r10)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            r3 = r3 & 14
            r3 = r3 | 48
            androidx.compose.material3.NavigationDrawer_androidKt.DrawerPredictiveBackHandler(r1, r0, r2, r3)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1c0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1c0:
            r3 = r28
            r15 = r6
            r10 = r7
            goto L108
        L1c6:
            androidx.compose.runtime.ScopeUpdateScope r13 = r2.endRestartGroup()
            if (r13 == 0) goto L1e4
            androidx.compose.material3.NavigationDrawerKt$DismissibleDrawerSheet$3 r14 = new androidx.compose.material3.NavigationDrawerKt$DismissibleDrawerSheet$3
            r0 = r14
            r1 = r27
            r2 = r3
            r3 = r4
            r4 = r8
            r8 = r15
            r9 = r10
            r10 = r36
            r11 = r38
            r12 = r39
            r0.<init>(r1, r2, r3, r4, r6, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L1e4:
            return
    }

    /* renamed from: DismissibleDrawerSheet-afqeVBk  reason: not valid java name */
    public static final void m1961DismissibleDrawerSheetafqeVBk(androidx.compose.ui.Modifier r26, androidx.compose.ui.graphics.Shape r27, long r28, long r30, float r32, androidx.compose.foundation.layout.WindowInsets r33, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r34, androidx.compose.runtime.Composer r35, int r36, int r37) {
            r10 = r36
            r0 = -588600583(0xffffffffdceaaaf9, float:-5.2842505E17)
            r1 = r35
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(DismissibleDrawerSheet)P(5,3,1:c#ui.graphics.Color,2:c#ui.graphics.Color,4:c#ui.unit.Dp,6)650@26887L22,651@26943L37,653@27104L12,656@27174L225:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r37 & 1
            if (r2 == 0) goto L1a
            r3 = r10 | 6
            r4 = r3
            r3 = r26
            goto L2e
        L1a:
            r3 = r10 & 6
            if (r3 != 0) goto L2b
            r3 = r26
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L28
            r4 = 4
            goto L29
        L28:
            r4 = 2
        L29:
            r4 = r4 | r10
            goto L2e
        L2b:
            r3 = r26
            r4 = r10
        L2e:
            r5 = r37 & 2
            if (r5 == 0) goto L35
            r4 = r4 | 48
            goto L48
        L35:
            r6 = r10 & 48
            if (r6 != 0) goto L48
            r6 = r27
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
            r6 = r27
        L4a:
            r7 = r10 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L63
            r7 = r37 & 4
            if (r7 != 0) goto L5d
            r7 = r28
            boolean r9 = r1.changed(r7)
            if (r9 == 0) goto L5f
            r9 = 256(0x100, float:3.59E-43)
            goto L61
        L5d:
            r7 = r28
        L5f:
            r9 = 128(0x80, float:1.8E-43)
        L61:
            r4 = r4 | r9
            goto L65
        L63:
            r7 = r28
        L65:
            r9 = r10 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L7c
            r9 = r37 & 8
            r11 = r30
            if (r9 != 0) goto L78
            boolean r9 = r1.changed(r11)
            if (r9 == 0) goto L78
            r9 = 2048(0x800, float:2.87E-42)
            goto L7a
        L78:
            r9 = 1024(0x400, float:1.435E-42)
        L7a:
            r4 = r4 | r9
            goto L7e
        L7c:
            r11 = r30
        L7e:
            r9 = r37 & 16
            if (r9 == 0) goto L85
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L98
        L85:
            r13 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L98
            r13 = r32
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto L94
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L96
        L94:
            r14 = 8192(0x2000, float:1.148E-41)
        L96:
            r4 = r4 | r14
            goto L9a
        L98:
            r13 = r32
        L9a:
            r14 = 196608(0x30000, float:2.75506E-40)
            r14 = r14 & r10
            if (r14 != 0) goto Lb4
            r14 = r37 & 32
            if (r14 != 0) goto Lae
            r14 = r33
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto Lb0
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb2
        Lae:
            r14 = r33
        Lb0:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb2:
            r4 = r4 | r15
            goto Lb6
        Lb4:
            r14 = r33
        Lb6:
            r15 = r37 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r15 == 0) goto Lbf
            r4 = r4 | r16
            goto Ld3
        Lbf:
            r15 = r10 & r16
            if (r15 != 0) goto Ld3
            r15 = r34
            boolean r16 = r1.changedInstance(r15)
            if (r16 == 0) goto Lce
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld0
        Lce:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld0:
            r4 = r4 | r16
            goto Ld5
        Ld3:
            r15 = r34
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
            r2 = r26
            r3 = r7
            r7 = r13
            r8 = r14
            goto L1b8
        Lf0:
            r1.startDefaults()
            r0 = r10 & 1
            r3 = 6
            if (r0 == 0) goto L120
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto Lff
            goto L120
        Lff:
            r1.skipToGroupEnd()
            r0 = r37 & 4
            if (r0 == 0) goto L108
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        L108:
            r0 = r37 & 8
            if (r0 == 0) goto L10e
            r4 = r4 & (-7169(0xffffffffffffe3ff, float:NaN))
        L10e:
            r0 = r37 & 32
            if (r0 == 0) goto L116
            r0 = -458753(0xfffffffffff8ffff, float:NaN)
            r4 = r4 & r0
        L116:
            r0 = r26
        L118:
            r2 = r13
            r9 = r14
        L11a:
            r24 = r11
            r11 = r4
            r4 = r24
            goto L165
        L120:
            if (r2 == 0) goto L127
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L129
        L127:
            r0 = r26
        L129:
            if (r5 == 0) goto L130
            androidx.compose.ui.graphics.Shape r2 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            r6 = r2
        L130:
            r2 = r37 & 4
            if (r2 == 0) goto L13c
            androidx.compose.material3.DrawerDefaults r2 = androidx.compose.material3.DrawerDefaults.INSTANCE
            long r7 = r2.getStandardContainerColor(r1, r3)
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        L13c:
            r2 = r37 & 8
            if (r2 == 0) goto L14b
            int r2 = r4 >> 6
            r2 = r2 & 14
            long r11 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r7, r1, r2)
            r2 = r4 & (-7169(0xffffffffffffe3ff, float:NaN))
            r4 = r2
        L14b:
            if (r9 == 0) goto L154
            androidx.compose.material3.DrawerDefaults r2 = androidx.compose.material3.DrawerDefaults.INSTANCE
            float r2 = r2.m1754getDismissibleDrawerElevationD9Ej5fM()
            r13 = r2
        L154:
            r2 = r37 & 32
            if (r2 == 0) goto L118
            androidx.compose.material3.DrawerDefaults r2 = androidx.compose.material3.DrawerDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r2 = r2.getWindowInsets(r1, r3)
            r5 = -458753(0xfffffffffff8ffff, float:NaN)
            r4 = r4 & r5
            r9 = r2
            r2 = r13
            goto L11a
        L165:
            r1.endDefaults()
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L177
            r12 = -1
            java.lang.String r13 = "androidx.compose.material3.DismissibleDrawerSheet (NavigationDrawer.kt:655)"
            r14 = -588600583(0xffffffffdceaaaf9, float:-5.2842505E17)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r11, r12, r13)
        L177:
            int r12 = r11 >> 12
            r12 = r12 & 112(0x70, float:1.57E-43)
            r3 = r3 | r12
            int r12 = r11 << 6
            r13 = r12 & 896(0x380, float:1.256E-42)
            r3 = r3 | r13
            r13 = r12 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 | r13
            r13 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r12
            r3 = r3 | r13
            r13 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r12
            r3 = r3 | r13
            r13 = 3670016(0x380000, float:5.142788E-39)
            r12 = r12 & r13
            r3 = r3 | r12
            int r11 = r11 << 3
            r12 = 29360128(0x1c00000, float:7.052966E-38)
            r11 = r11 & r12
            r22 = r3 | r11
            r23 = 0
            r11 = 0
            r12 = r9
            r13 = r0
            r14 = r6
            r15 = r7
            r17 = r4
            r19 = r2
            r20 = r34
            r21 = r1
            m1962DrawerSheet7zSek6w(r11, r12, r13, r14, r15, r17, r19, r20, r21, r22, r23)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L1b3
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1b3:
            r11 = r4
            r3 = r7
            r8 = r9
            r7 = r2
            r2 = r0
        L1b8:
            androidx.compose.runtime.ScopeUpdateScope r13 = r1.endRestartGroup()
            if (r13 == 0) goto L1d2
            androidx.compose.material3.NavigationDrawerKt$DismissibleDrawerSheet$1 r14 = new androidx.compose.material3.NavigationDrawerKt$DismissibleDrawerSheet$1
            r0 = r14
            r1 = r2
            r2 = r6
            r5 = r11
            r9 = r34
            r10 = r36
            r11 = r37
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L1d2:
            return
    }

    public static final void DismissibleNavigationDrawer(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.ui.Modifier r25, androidx.compose.material3.DrawerState r26, boolean r27, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.Composer r29, int r30, int r31) {
            r1 = r24
            r5 = r28
            r6 = r30
            r0 = 398812198(0x17c56426, float:1.2756108E-24)
            r2 = r29
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(DismissibleNavigationDrawer)P(1,4,2,3)434@17575L39,438@17723L34,439@17789L7,440@17812L33,440@17801L44,442@17863L24,443@17913L33,445@17985L7,446@18020L2358:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r31 & 1
            r4 = 2
            if (r3 == 0) goto L1c
            r3 = r6 | 6
            goto L2c
        L1c:
            r3 = r6 & 6
            if (r3 != 0) goto L2b
            boolean r3 = r2.changedInstance(r1)
            if (r3 == 0) goto L28
            r3 = 4
            goto L29
        L28:
            r3 = r4
        L29:
            r3 = r3 | r6
            goto L2c
        L2b:
            r3 = r6
        L2c:
            r7 = r31 & 2
            if (r7 == 0) goto L33
            r3 = r3 | 48
            goto L46
        L33:
            r8 = r6 & 48
            if (r8 != 0) goto L46
            r8 = r25
            boolean r9 = r2.changed(r8)
            if (r9 == 0) goto L42
            r9 = 32
            goto L44
        L42:
            r9 = 16
        L44:
            r3 = r3 | r9
            goto L48
        L46:
            r8 = r25
        L48:
            r9 = r6 & 384(0x180, float:5.38E-43)
            r10 = 256(0x100, float:3.59E-43)
            if (r9 != 0) goto L62
            r9 = r31 & 4
            if (r9 != 0) goto L5c
            r9 = r26
            boolean r11 = r2.changed(r9)
            if (r11 == 0) goto L5e
            r11 = r10
            goto L60
        L5c:
            r9 = r26
        L5e:
            r11 = 128(0x80, float:1.8E-43)
        L60:
            r3 = r3 | r11
            goto L64
        L62:
            r9 = r26
        L64:
            r11 = r31 & 8
            if (r11 == 0) goto L6b
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r12 = r6 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L7e
            r12 = r27
            boolean r13 = r2.changed(r12)
            if (r13 == 0) goto L7a
            r13 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r13 = 1024(0x400, float:1.435E-42)
        L7c:
            r3 = r3 | r13
            goto L80
        L7e:
            r12 = r27
        L80:
            r13 = r31 & 16
            if (r13 == 0) goto L87
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L97
        L87:
            r13 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L97
            boolean r13 = r2.changedInstance(r5)
            if (r13 == 0) goto L94
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L96
        L94:
            r13 = 8192(0x2000, float:1.148E-41)
        L96:
            r3 = r3 | r13
        L97:
            r13 = r3 & 9363(0x2493, float:1.312E-41)
            r14 = 9362(0x2492, float:1.3119E-41)
            if (r13 != r14) goto Lab
            boolean r13 = r2.getSkipping()
            if (r13 != 0) goto La4
            goto Lab
        La4:
            r2.skipToGroupEnd()
            r3 = r9
            r4 = r12
            goto L54e
        Lab:
            r2.startDefaults()
            r13 = r6 & 1
            r14 = 0
            if (r13 == 0) goto Lc4
            boolean r13 = r2.getDefaultsInvalid()
            if (r13 == 0) goto Lba
            goto Lc4
        Lba:
            r2.skipToGroupEnd()
            r7 = r31 & 4
            if (r7 == 0) goto Ldc
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
            goto Ldc
        Lc4:
            if (r7 == 0) goto Lcb
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
            r8 = r7
        Lcb:
            r7 = r31 & 4
            if (r7 == 0) goto Ld9
            androidx.compose.material3.DrawerValue r7 = androidx.compose.material3.DrawerValue.Closed
            r9 = 6
            androidx.compose.material3.DrawerState r7 = rememberDrawerState(r7, r14, r2, r9, r4)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
            r9 = r7
        Ld9:
            if (r11 == 0) goto Ldc
            r12 = 1
        Ldc:
            r2.endDefaults()
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Leb
            r7 = -1
            java.lang.String r11 = "androidx.compose.material3.DismissibleNavigationDrawer (NavigationDrawer.kt:437)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r7, r11)
        Leb:
            r0 = 1034571360(0x3daa4e60, float:0.0831573)
            java.lang.String r7 = "CC(remember):NavigationDrawer.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r7)
            java.lang.Object r0 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            r13 = 0
            if (r0 != r11) goto L10b
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r13)
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r14, r4, r14)
            r2.updateRememberedValue(r0)
        L10b:
            androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            r11 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r14 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r11, r14)
            java.lang.Object r4 = r2.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.unit.Density r4 = (androidx.compose.ui.unit.Density) r4
            r11 = 1034574207(0x3daa597f, float:0.08317851)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r11, r7)
            r11 = r3 & 896(0x380, float:1.256E-42)
            r11 = r11 ^ 384(0x180, float:5.38E-43)
            if (r11 <= r10) goto L139
            boolean r14 = r2.changed(r9)
            if (r14 != 0) goto L13d
        L139:
            r14 = r3 & 384(0x180, float:5.38E-43)
            if (r14 != r10) goto L13f
        L13d:
            r14 = 1
            goto L140
        L13f:
            r14 = r13
        L140:
            boolean r16 = r2.changed(r4)
            r14 = r14 | r16
            java.lang.Object r15 = r2.rememberedValue()
            if (r14 != 0) goto L154
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r15 != r14) goto L15f
        L154:
            androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$1$1 r14 = new androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$1$1
            r14.<init>(r9, r4)
            r15 = r14
            kotlin.jvm.functions.Function0 r15 = (kotlin.jvm.functions.Function0) r15
            r2.updateRememberedValue(r15)
        L15f:
            kotlin.jvm.functions.Function0 r15 = (kotlin.jvm.functions.Function0) r15
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.EffectsKt.SideEffect(r15, r2, r13)
            r4 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r14 = "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r4, r14)
            r4 = -954363344(0xffffffffc71d9230, float:-40338.188)
            java.lang.String r14 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r4, r14)
            java.lang.Object r4 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r4 != r14) goto L194
            kotlin.coroutines.EmptyCoroutineContext r4 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r4 = (kotlin.coroutines.CoroutineContext) r4
            kotlinx.coroutines.CoroutineScope r4 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r4, r2)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r14 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r14.<init>(r4)
            r2.updateRememberedValue(r14)
            r4 = r14
        L194:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r4 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            kotlinx.coroutines.CoroutineScope r4 = r4.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.material3.internal.Strings$Companion r14 = androidx.compose.material3.internal.Strings.Companion
            int r14 = androidx.compose.ui.R.string.navigation_menu
            int r14 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r14)
            java.lang.String r14 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r14, r2, r13)
            androidx.compose.runtime.ProvidableCompositionLocal r15 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r15 = (androidx.compose.runtime.CompositionLocal) r15
            r10 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r13 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r10, r13)
            java.lang.Object r10 = r2.consume(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.unit.LayoutDirection r13 = androidx.compose.ui.unit.LayoutDirection.Rtl
            if (r10 != r13) goto L1c8
            r20 = 1
            goto L1ca
        L1c8:
            r20 = 0
        L1ca:
            androidx.compose.material3.internal.AnchoredDraggableState r17 = r9.getAnchoredDraggableState$material3_release()
            androidx.compose.foundation.gestures.Orientation r18 = androidx.compose.foundation.gestures.Orientation.Horizontal
            r22 = 16
            r23 = 0
            r21 = 0
            r16 = r8
            r19 = r12
            androidx.compose.ui.Modifier r10 = androidx.compose.material3.internal.AnchoredDraggableKt.anchoredDraggable$default(r16, r17, r18, r19, r20, r21, r22, r23)
            r13 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r15 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r13, r15)
            androidx.compose.ui.Alignment$Companion r16 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r13 = r16.getTopStart()
            r6 = 0
            androidx.compose.ui.layout.MeasurePolicy r13 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r13, r6)
            r6 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r27 = r8
            java.lang.String r8 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r6, r8)
            r6 = 0
            int r17 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r2, r6)
            androidx.compose.runtime.CompositionLocalMap r6 = r2.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r10 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r2, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r18 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r12 = r18.getConstructor()
            r5 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r1 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r5, r1)
            androidx.compose.runtime.Applier r5 = r2.getApplier()
            boolean r5 = r5 instanceof androidx.compose.runtime.Applier
            if (r5 != 0) goto L221
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L221:
            r2.startReusableNode()
            boolean r5 = r2.getInserting()
            if (r5 == 0) goto L22e
            r2.createNode(r12)
            goto L231
        L22e:
            r2.useNode()
        L231:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r13, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r6, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetCompositeKeyHash()
            boolean r12 = r5.getInserting()
            if (r12 != 0) goto L261
            java.lang.Object r12 = r5.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r17)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r13)
            if (r12 != 0) goto L26f
        L261:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r17)
            r5.updateRememberedValue(r12)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r17)
            r5.apply(r12, r6)
        L26f:
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r10, r6)
            r5 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r6 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r5, r6)
            androidx.compose.foundation.layout.BoxScopeInstance r10 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r10 = (androidx.compose.foundation.layout.BoxScope) r10
            r10 = -1218087217(0xffffffffb76576cf, float:-1.3677126E-5)
            java.lang.String r12 = "C477@19117L1255,454@18269L2103:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r10, r12)
            r10 = 99280484(0x5eae664, float:2.2089886E-35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r10, r7)
            r10 = 256(0x100, float:3.59E-43)
            if (r11 <= r10) goto L29c
            boolean r12 = r2.changed(r9)
            if (r12 != 0) goto L2a0
        L29c:
            r12 = r3 & 384(0x180, float:5.38E-43)
            if (r12 != r10) goto L2a2
        L2a0:
            r10 = 1
            goto L2a3
        L2a2:
            r10 = 0
        L2a3:
            java.lang.Object r12 = r2.rememberedValue()
            if (r10 != 0) goto L2b1
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r12 != r10) goto L2bc
        L2b1:
            androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$2$1 r10 = new androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$2$1
            r10.<init>(r9, r0)
            r12 = r10
            androidx.compose.ui.layout.MeasurePolicy r12 = (androidx.compose.ui.layout.MeasurePolicy) r12
            r2.updateRememberedValue(r12)
        L2bc:
            androidx.compose.ui.layout.MeasurePolicy r12 = (androidx.compose.ui.layout.MeasurePolicy) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r0 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r8)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r10 = 0
            int r13 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r2, r10)
            androidx.compose.runtime.CompositionLocalMap r10 = r2.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r2, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r17 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r17.getConstructor()
            r17 = r6
            r6 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r6, r1)
            androidx.compose.runtime.Applier r6 = r2.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L2f1
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L2f1:
            r2.startReusableNode()
            boolean r6 = r2.getInserting()
            if (r6 == 0) goto L2fe
            r2.createNode(r5)
            goto L301
        L2fe:
            r2.useNode()
        L301:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r12, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r10, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetCompositeKeyHash()
            boolean r10 = r5.getInserting()
            if (r10 != 0) goto L331
            java.lang.Object r10 = r5.rememberedValue()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r13)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r12)
            if (r10 != 0) goto L33f
        L331:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r13)
            r5.updateRememberedValue(r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r13)
            r5.apply(r10, r6)
        L33f:
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r0, r6)
            r0 = 285475168(0x11040160, float:1.0413388E-28)
            java.lang.String r5 = "C457@18361L623,456@18317L741,475@19075L17:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r5)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r5 = -1376263189(0xffffffffadf7e3eb, float:-2.8181865E-11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r5, r7)
            boolean r5 = r2.changed(r14)
            r6 = 256(0x100, float:3.59E-43)
            if (r11 <= r6) goto L368
            boolean r7 = r2.changed(r9)
            if (r7 != 0) goto L36c
        L368:
            r7 = r3 & 384(0x180, float:5.38E-43)
            if (r7 != r6) goto L36e
        L36c:
            r6 = 1
            goto L36f
        L36e:
            r6 = 0
        L36f:
            r5 = r5 | r6
            boolean r6 = r2.changedInstance(r4)
            r5 = r5 | r6
            java.lang.Object r6 = r2.rememberedValue()
            if (r5 != 0) goto L383
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L38e
        L383:
            androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1 r5 = new androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1
            r5.<init>(r14, r9, r4)
            r6 = r5
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r2.updateRememberedValue(r6)
        L38e:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r4 = 0
            r5 = 0
            r7 = 1
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r0, r5, r6, r7, r4)
            r4 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r4, r15)
            androidx.compose.ui.Alignment$Companion r4 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r4 = r4.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r4 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r4, r5)
            r6 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r6, r8)
            int r6 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r2, r5)
            androidx.compose.runtime.CompositionLocalMap r5 = r2.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r2, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r7 = r7.getConstructor()
            r10 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r10, r1)
            androidx.compose.runtime.Applier r10 = r2.getApplier()
            boolean r10 = r10 instanceof androidx.compose.runtime.Applier
            if (r10 != 0) goto L3d3
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L3d3:
            r2.startReusableNode()
            boolean r10 = r2.getInserting()
            if (r10 == 0) goto L3e0
            r2.createNode(r7)
            goto L3e3
        L3e0:
            r2.useNode()
        L3e3:
            androidx.compose.runtime.Composer r7 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r4, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r5, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetCompositeKeyHash()
            boolean r5 = r7.getInserting()
            if (r5 != 0) goto L413
            java.lang.Object r5 = r7.rememberedValue()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r6)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r10)
            if (r5 != 0) goto L421
        L413:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            r7.updateRememberedValue(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            r7.apply(r5, r4)
        L421:
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r0, r4)
            r0 = r17
            r4 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r4, r0)
            androidx.compose.foundation.layout.BoxScopeInstance r4 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r4 = (androidx.compose.foundation.layout.BoxScope) r4
            r4 = 590398649(0x2330c4b9, float:9.582637E-18)
            java.lang.String r5 = "C473@19025L15:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r4, r5)
            r4 = r3 & 14
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5 = r1
            r1 = r24
            r1.invoke(r2, r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r4 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r4, r15)
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            androidx.compose.ui.Alignment$Companion r6 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r6 = r6.getTopStart()
            r7 = 0
            androidx.compose.ui.layout.MeasurePolicy r6 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r6, r7)
            r10 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r10, r8)
            int r7 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r2, r7)
            androidx.compose.runtime.CompositionLocalMap r8 = r2.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r2, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r10 = r10.getConstructor()
            r11 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r11, r5)
            androidx.compose.runtime.Applier r5 = r2.getApplier()
            boolean r5 = r5 instanceof androidx.compose.runtime.Applier
            if (r5 != 0) goto L49a
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L49a:
            r2.startReusableNode()
            boolean r5 = r2.getInserting()
            if (r5 == 0) goto L4a7
            r2.createNode(r10)
            goto L4aa
        L4a7:
            r2.useNode()
        L4aa:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r6, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r8, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetCompositeKeyHash()
            boolean r8 = r5.getInserting()
            if (r8 != 0) goto L4da
            java.lang.Object r8 = r5.rememberedValue()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r7)
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r10)
            if (r8 != 0) goto L4e8
        L4da:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            r5.updateRememberedValue(r8)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r5.apply(r7, r6)
        L4e8:
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r6)
            r4 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r4, r0)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 590454015(0x23319cff, float:9.6284344E-18)
            java.lang.String r4 = "C475@19081L9:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r4)
            int r0 = r3 >> 12
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5 = r28
            r5.invoke(r2, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L549
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L549:
            r8 = r27
            r3 = r9
            r4 = r19
        L54e:
            androidx.compose.runtime.ScopeUpdateScope r9 = r2.endRestartGroup()
            if (r9 == 0) goto L568
            androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$3 r10 = new androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$3
            r0 = r10
            r1 = r24
            r2 = r8
            r5 = r28
            r6 = r30
            r7 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r9.updateScope(r10)
        L568:
            return
    }

    private static final boolean DismissibleNavigationDrawer$lambda$16(androidx.compose.runtime.MutableState<java.lang.Boolean> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private static final void DismissibleNavigationDrawer$lambda$17(androidx.compose.runtime.MutableState<java.lang.Boolean> r0, boolean r1) {
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    /* renamed from: DrawerSheet-7zSek6w  reason: not valid java name */
    public static final void m1962DrawerSheet7zSek6w(androidx.compose.material3.DrawerPredictiveBackState r28, androidx.compose.foundation.layout.WindowInsets r29, androidx.compose.ui.Modifier r30, androidx.compose.ui.graphics.Shape r31, long r32, long r34, float r36, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r37, androidx.compose.runtime.Composer r38, int r39, int r40) {
            r1 = r28
            r2 = r29
            r10 = r37
            r11 = r39
            r12 = r40
            r0 = -151557245(0xfffffffff6f76b83, float:-2.5091366E33)
            r3 = r38
            androidx.compose.runtime.Composer r3 = r3.startRestartGroup(r0)
            java.lang.String r4 = "C(DrawerSheet)P(3,7,6,4,1:c#ui.graphics.Color,2:c#ui.graphics.Color,5:c#ui.unit.Dp)759@31534L22,760@31590L37,764@31790L7,779@32434L545,769@32027L952:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r4)
            r4 = r12 & 1
            if (r4 == 0) goto L1f
            r4 = r11 | 6
            goto L2f
        L1f:
            r4 = r11 & 6
            if (r4 != 0) goto L2e
            boolean r4 = r3.changed(r1)
            if (r4 == 0) goto L2b
            r4 = 4
            goto L2c
        L2b:
            r4 = 2
        L2c:
            r4 = r4 | r11
            goto L2f
        L2e:
            r4 = r11
        L2f:
            r5 = r12 & 2
            if (r5 == 0) goto L36
            r4 = r4 | 48
            goto L46
        L36:
            r5 = r11 & 48
            if (r5 != 0) goto L46
            boolean r5 = r3.changed(r2)
            if (r5 == 0) goto L43
            r5 = 32
            goto L45
        L43:
            r5 = 16
        L45:
            r4 = r4 | r5
        L46:
            r5 = r12 & 4
            if (r5 == 0) goto L4d
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L60
        L4d:
            r6 = r11 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L60
            r6 = r30
            boolean r7 = r3.changed(r6)
            if (r7 == 0) goto L5c
            r7 = 256(0x100, float:3.59E-43)
            goto L5e
        L5c:
            r7 = 128(0x80, float:1.8E-43)
        L5e:
            r4 = r4 | r7
            goto L62
        L60:
            r6 = r30
        L62:
            r7 = r12 & 8
            if (r7 == 0) goto L69
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L7c
        L69:
            r8 = r11 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L7c
            r8 = r31
            boolean r9 = r3.changed(r8)
            if (r9 == 0) goto L78
            r9 = 2048(0x800, float:2.87E-42)
            goto L7a
        L78:
            r9 = 1024(0x400, float:1.435E-42)
        L7a:
            r4 = r4 | r9
            goto L7e
        L7c:
            r8 = r31
        L7e:
            r9 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L95
            r9 = r12 & 16
            r13 = r32
            if (r9 != 0) goto L91
            boolean r9 = r3.changed(r13)
            if (r9 == 0) goto L91
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L93
        L91:
            r9 = 8192(0x2000, float:1.148E-41)
        L93:
            r4 = r4 | r9
            goto L97
        L95:
            r13 = r32
        L97:
            r9 = 196608(0x30000, float:2.75506E-40)
            r9 = r9 & r11
            if (r9 != 0) goto Laf
            r9 = r12 & 32
            r0 = r34
            if (r9 != 0) goto Lab
            boolean r15 = r3.changed(r0)
            if (r15 == 0) goto Lab
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lad
        Lab:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lad:
            r4 = r4 | r15
            goto Lb1
        Laf:
            r0 = r34
        Lb1:
            r15 = r12 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r15 == 0) goto Lbc
            r4 = r4 | r16
            r9 = r36
            goto Lcf
        Lbc:
            r16 = r11 & r16
            r9 = r36
            if (r16 != 0) goto Lcf
            boolean r16 = r3.changed(r9)
            if (r16 == 0) goto Lcb
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lcd
        Lcb:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lcd:
            r4 = r4 | r16
        Lcf:
            r0 = r12 & 128(0x80, float:1.8E-43)
            r1 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Ld7
            r4 = r4 | r1
            goto Le7
        Ld7:
            r0 = r11 & r1
            if (r0 != 0) goto Le7
            boolean r0 = r3.changedInstance(r10)
            if (r0 == 0) goto Le4
            r0 = 8388608(0x800000, float:1.1754944E-38)
            goto Le6
        Le4:
            r0 = 4194304(0x400000, float:5.877472E-39)
        Le6:
            r4 = r4 | r0
        Le7:
            r0 = 4793491(0x492493, float:6.717112E-39)
            r0 = r0 & r4
            r1 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r1) goto Lff
            boolean r0 = r3.getSkipping()
            if (r0 != 0) goto Lf7
            goto Lff
        Lf7:
            r3.skipToGroupEnd()
            r4 = r8
            r7 = r34
            goto L215
        Lff:
            r3.startDefaults()
            r0 = r11 & 1
            r17 = -57345(0xffffffffffff1fff, float:NaN)
            r1 = 6
            if (r0 == 0) goto L127
            boolean r0 = r3.getDefaultsInvalid()
            if (r0 == 0) goto L111
            goto L127
        L111:
            r3.skipToGroupEnd()
            r0 = r12 & 16
            if (r0 == 0) goto L11a
            r4 = r4 & r17
        L11a:
            r0 = r12 & 32
            if (r0 == 0) goto L122
            r0 = -458753(0xfffffffffff8ffff, float:NaN)
            r4 = r4 & r0
        L122:
            r26 = r34
            r0 = r4
            r4 = r13
            goto L162
        L127:
            if (r5 == 0) goto L12e
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r6 = r0
        L12e:
            if (r7 == 0) goto L135
            androidx.compose.ui.graphics.Shape r0 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            r8 = r0
        L135:
            r0 = r12 & 16
            if (r0 == 0) goto L141
            androidx.compose.material3.DrawerDefaults r0 = androidx.compose.material3.DrawerDefaults.INSTANCE
            long r13 = r0.getStandardContainerColor(r3, r1)
            r4 = r4 & r17
        L141:
            r0 = r12 & 32
            if (r0 == 0) goto L153
            int r0 = r4 >> 12
            r0 = r0 & 14
            long r19 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r13, r3, r0)
            r0 = -458753(0xfffffffffff8ffff, float:NaN)
            r0 = r0 & r4
            r4 = r0
            goto L155
        L153:
            r19 = r34
        L155:
            if (r15 == 0) goto L15e
            androidx.compose.material3.DrawerDefaults r0 = androidx.compose.material3.DrawerDefaults.INSTANCE
            float r0 = r0.m1757getPermanentDrawerElevationD9Ej5fM()
            r9 = r0
        L15e:
            r0 = r4
            r4 = r13
            r26 = r19
        L162:
            r3.endDefaults()
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L174
            r7 = -1
            java.lang.String r13 = "androidx.compose.material3.DrawerSheet (NavigationDrawer.kt:763)"
            r14 = -151557245(0xfffffffff6f76b83, float:-2.5091366E33)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r0, r7, r13)
        L174:
            androidx.compose.runtime.ProvidableCompositionLocal r7 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r7 = (androidx.compose.runtime.CompositionLocal) r7
            r13 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r14 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r13, r14)
            java.lang.Object r7 = r3.consume(r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.ui.unit.LayoutDirection r13 = androidx.compose.ui.unit.LayoutDirection.Rtl
            r14 = 1
            if (r7 != r13) goto L192
            r15 = r28
            r7 = r14
            goto L195
        L192:
            r7 = 0
            r15 = r28
        L195:
            if (r15 == 0) goto L1a0
            androidx.compose.ui.Modifier$Companion r13 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r13 = (androidx.compose.ui.Modifier) r13
            androidx.compose.ui.Modifier r13 = predictiveBackDrawerContainer(r13, r15, r7)
            goto L1a4
        L1a0:
            androidx.compose.ui.Modifier$Companion r13 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r13 = (androidx.compose.ui.Modifier) r13
        L1a4:
            float r17 = androidx.compose.material3.NavigationDrawerKt.MinimumDrawerWidth
            androidx.compose.material3.DrawerDefaults r18 = androidx.compose.material3.DrawerDefaults.INSTANCE
            float r18 = r18.m1755getMaximumDrawerWidthD9Ej5fM()
            r19 = 10
            r20 = 0
            r21 = 0
            r22 = 0
            r30 = r6
            r31 = r17
            r32 = r21
            r33 = r18
            r34 = r22
            r35 = r19
            r36 = r20
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m730sizeInqDBjuR0$default(r30, r31, r32, r33, r34, r35, r36)
            androidx.compose.ui.Modifier r1 = r1.then(r13)
            r13 = 0
            r6 = 0
            androidx.compose.ui.Modifier r13 = androidx.compose.foundation.layout.SizeKt.fillMaxHeight$default(r1, r13, r14, r6)
            androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1 r1 = new androidx.compose.material3.NavigationDrawerKt$DrawerSheet$1
            r1.<init>(r15, r7, r2, r10)
            r6 = 54
            r7 = 669057502(0x27e101de, float:6.245207E-15)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r7, r14, r1, r3, r6)
            r22 = r1
            kotlin.jvm.functions.Function2 r22 = (kotlin.jvm.functions.Function2) r22
            r1 = 6
            int r0 = r0 >> r1
            r1 = r0 & 112(0x70, float:1.57E-43)
            r6 = 12582912(0xc00000, float:1.7632415E-38)
            r1 = r1 | r6
            r6 = r0 & 896(0x380, float:1.256E-42)
            r1 = r1 | r6
            r6 = r0 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r6
            r6 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r6
            r24 = r1 | r0
            r25 = 96
            r20 = 0
            r21 = 0
            r14 = r8
            r15 = r4
            r17 = r26
            r19 = r9
            r23 = r3
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r13, r14, r15, r17, r19, r20, r21, r22, r23, r24, r25)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L20f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L20f:
            r6 = r30
            r13 = r4
            r4 = r8
            r7 = r26
        L215:
            androidx.compose.runtime.ScopeUpdateScope r15 = r3.endRestartGroup()
            if (r15 == 0) goto L235
            androidx.compose.material3.NavigationDrawerKt$DrawerSheet$2 r16 = new androidx.compose.material3.NavigationDrawerKt$DrawerSheet$2
            r0 = r16
            r1 = r28
            r2 = r29
            r3 = r6
            r5 = r13
            r10 = r37
            r11 = r39
            r12 = r40
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r10, r11, r12)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r15.updateScope(r0)
        L235:
            return
    }

    /* renamed from: ModalDrawerSheet-Snr_uVM  reason: not valid java name */
    public static final void m1963ModalDrawerSheetSnr_uVM(androidx.compose.material3.DrawerState r27, androidx.compose.ui.Modifier r28, androidx.compose.ui.graphics.Shape r29, long r30, long r32, float r34, androidx.compose.foundation.layout.WindowInsets r35, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r36, androidx.compose.runtime.Composer r37, int r38, int r39) {
            r1 = r27
            r11 = r38
            r12 = r39
            r0 = 1513027356(0x5a2ef71c, float:1.2312086E16)
            r2 = r37
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(ModalDrawerSheet)P(4,6,3,1:c#ui.graphics.Color,2:c#ui.graphics.Color,5:c#ui.unit.Dp,7)605@24793L5,606@24849L19,607@24902L37,609@25057L12,612@25168L299,612@25127L340:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r12 & 1
            if (r3 == 0) goto L1b
            r3 = r11 | 6
            goto L2b
        L1b:
            r3 = r11 & 6
            if (r3 != 0) goto L2a
            boolean r3 = r2.changed(r1)
            if (r3 == 0) goto L27
            r3 = 4
            goto L28
        L27:
            r3 = 2
        L28:
            r3 = r3 | r11
            goto L2b
        L2a:
            r3 = r11
        L2b:
            r4 = r12 & 2
            if (r4 == 0) goto L32
            r3 = r3 | 48
            goto L45
        L32:
            r5 = r11 & 48
            if (r5 != 0) goto L45
            r5 = r28
            boolean r6 = r2.changed(r5)
            if (r6 == 0) goto L41
            r6 = 32
            goto L43
        L41:
            r6 = 16
        L43:
            r3 = r3 | r6
            goto L47
        L45:
            r5 = r28
        L47:
            r6 = r11 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L60
            r6 = r12 & 4
            if (r6 != 0) goto L5a
            r6 = r29
            boolean r7 = r2.changed(r6)
            if (r7 == 0) goto L5c
            r7 = 256(0x100, float:3.59E-43)
            goto L5e
        L5a:
            r6 = r29
        L5c:
            r7 = 128(0x80, float:1.8E-43)
        L5e:
            r3 = r3 | r7
            goto L62
        L60:
            r6 = r29
        L62:
            r7 = r11 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L7b
            r7 = r12 & 8
            if (r7 != 0) goto L75
            r7 = r30
            boolean r9 = r2.changed(r7)
            if (r9 == 0) goto L77
            r9 = 2048(0x800, float:2.87E-42)
            goto L79
        L75:
            r7 = r30
        L77:
            r9 = 1024(0x400, float:1.435E-42)
        L79:
            r3 = r3 | r9
            goto L7d
        L7b:
            r7 = r30
        L7d:
            r9 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L96
            r9 = r12 & 16
            if (r9 != 0) goto L90
            r9 = r32
            boolean r13 = r2.changed(r9)
            if (r13 == 0) goto L92
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L94
        L90:
            r9 = r32
        L92:
            r13 = 8192(0x2000, float:1.148E-41)
        L94:
            r3 = r3 | r13
            goto L98
        L96:
            r9 = r32
        L98:
            r13 = r12 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto La0
            r3 = r3 | r14
            goto Lb2
        La0:
            r14 = r14 & r11
            if (r14 != 0) goto Lb2
            r14 = r34
            boolean r15 = r2.changed(r14)
            if (r15 == 0) goto Lae
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb0
        Lae:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb0:
            r3 = r3 | r15
            goto Lb4
        Lb2:
            r14 = r34
        Lb4:
            r15 = 1572864(0x180000, float:2.204052E-39)
            r15 = r15 & r11
            if (r15 != 0) goto Lcf
            r15 = r12 & 64
            if (r15 != 0) goto Lc8
            r15 = r35
            boolean r16 = r2.changed(r15)
            if (r16 == 0) goto Lca
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lcc
        Lc8:
            r15 = r35
        Lca:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lcc:
            r3 = r3 | r16
            goto Ld1
        Lcf:
            r15 = r35
        Ld1:
            r0 = r12 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Lda
            r3 = r3 | r17
            goto Lee
        Lda:
            r0 = r11 & r17
            if (r0 != 0) goto Lee
            r0 = r36
            boolean r17 = r2.changedInstance(r0)
            if (r17 == 0) goto Le9
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Leb
        Le9:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Leb:
            r3 = r3 | r17
            goto Lf0
        Lee:
            r0 = r36
        Lf0:
            r17 = 4793491(0x492493, float:6.717112E-39)
            r0 = r3 & r17
            r5 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r5) goto L10c
            boolean r0 = r2.getSkipping()
            if (r0 != 0) goto L101
            goto L10c
        L101:
            r2.skipToGroupEnd()
            r3 = r28
            r4 = r6
            r6 = r7
            r8 = r9
            r10 = r14
            goto L1d7
        L10c:
            r2.startDefaults()
            r0 = r11 & 1
            r5 = -3670017(0xffffffffffc7ffff, float:NaN)
            r17 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L141
            boolean r0 = r2.getDefaultsInvalid()
            if (r0 == 0) goto L120
            goto L141
        L120:
            r2.skipToGroupEnd()
            r0 = r12 & 4
            if (r0 == 0) goto L129
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        L129:
            r0 = r12 & 8
            if (r0 == 0) goto L12f
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L12f:
            r0 = r12 & 16
            if (r0 == 0) goto L135
            r3 = r3 & r17
        L135:
            r0 = r12 & 64
            if (r0 == 0) goto L13a
            r3 = r3 & r5
        L13a:
            r0 = r28
            r4 = r6
            r6 = r7
            r8 = r9
            r10 = r14
            goto L190
        L141:
            if (r4 == 0) goto L148
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L14a
        L148:
            r0 = r28
        L14a:
            r4 = r12 & 4
            r5 = 6
            if (r4 == 0) goto L158
            androidx.compose.material3.DrawerDefaults r4 = androidx.compose.material3.DrawerDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r4 = r4.getShape(r2, r5)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L159
        L158:
            r4 = r6
        L159:
            r6 = r12 & 8
            if (r6 == 0) goto L166
            androidx.compose.material3.DrawerDefaults r6 = androidx.compose.material3.DrawerDefaults.INSTANCE
            long r6 = r6.getModalContainerColor(r2, r5)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
            goto L167
        L166:
            r6 = r7
        L167:
            r8 = r12 & 16
            if (r8 == 0) goto L176
            int r8 = r3 >> 9
            r8 = r8 & 14
            long r8 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r6, r2, r8)
            r3 = r3 & r17
            goto L177
        L176:
            r8 = r9
        L177:
            if (r13 == 0) goto L180
            androidx.compose.material3.DrawerDefaults r10 = androidx.compose.material3.DrawerDefaults.INSTANCE
            float r10 = r10.m1756getModalDrawerElevationD9Ej5fM()
            goto L181
        L180:
            r10 = r14
        L181:
            r13 = r12 & 64
            if (r13 == 0) goto L190
            androidx.compose.material3.DrawerDefaults r13 = androidx.compose.material3.DrawerDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r5 = r13.getWindowInsets(r2, r5)
            r13 = -3670017(0xffffffffffc7ffff, float:NaN)
            r3 = r3 & r13
            r15 = r5
        L190:
            r2.endDefaults()
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L1a2
            r5 = -1
            java.lang.String r13 = "androidx.compose.material3.ModalDrawerSheet (NavigationDrawer.kt:611)"
            r14 = 1513027356(0x5a2ef71c, float:1.2312086E16)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r3, r5, r13)
        L1a2:
            androidx.compose.material3.NavigationDrawerKt$ModalDrawerSheet$2 r5 = new androidx.compose.material3.NavigationDrawerKt$ModalDrawerSheet$2
            r17 = r5
            r18 = r15
            r19 = r0
            r20 = r4
            r21 = r6
            r23 = r8
            r25 = r10
            r26 = r36
            r17.<init>(r18, r19, r20, r21, r23, r25, r26)
            r13 = 54
            r14 = 1552342929(0x5c86df91, float:3.037077E17)
            r28 = r0
            r0 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r14, r0, r5, r2, r13)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            r3 = r3 & 14
            r3 = r3 | 48
            androidx.compose.material3.NavigationDrawer_androidKt.DrawerPredictiveBackHandler(r1, r0, r2, r3)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1d5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1d5:
            r3 = r28
        L1d7:
            androidx.compose.runtime.ScopeUpdateScope r13 = r2.endRestartGroup()
            if (r13 == 0) goto L1f6
            androidx.compose.material3.NavigationDrawerKt$ModalDrawerSheet$3 r14 = new androidx.compose.material3.NavigationDrawerKt$ModalDrawerSheet$3
            r0 = r14
            r1 = r27
            r2 = r3
            r3 = r4
            r4 = r6
            r6 = r8
            r8 = r10
            r9 = r15
            r10 = r36
            r11 = r38
            r12 = r39
            r0.<init>(r1, r2, r3, r4, r6, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L1f6:
            return
    }

    /* renamed from: ModalDrawerSheet-afqeVBk  reason: not valid java name */
    public static final void m1964ModalDrawerSheetafqeVBk(androidx.compose.ui.Modifier r24, androidx.compose.ui.graphics.Shape r25, long r26, long r28, float r30, androidx.compose.foundation.layout.WindowInsets r31, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r32, androidx.compose.runtime.Composer r33, int r34, int r35) {
            r10 = r34
            r0 = 1001163336(0x3bac8a48, float:0.005265508)
            r1 = r33
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(ModalDrawerSheet)P(5,3,1:c#ui.graphics.Color,2:c#ui.graphics.Color,4:c#ui.unit.Dp,6)561@22840L5,562@22896L19,563@22949L37,565@23104L12,568@23174L225:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r35 & 1
            if (r2 == 0) goto L1a
            r3 = r10 | 6
            r4 = r3
            r3 = r24
            goto L2e
        L1a:
            r3 = r10 & 6
            if (r3 != 0) goto L2b
            r3 = r24
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L28
            r4 = 4
            goto L29
        L28:
            r4 = 2
        L29:
            r4 = r4 | r10
            goto L2e
        L2b:
            r3 = r24
            r4 = r10
        L2e:
            r5 = r10 & 48
            if (r5 != 0) goto L47
            r5 = r35 & 2
            if (r5 != 0) goto L41
            r5 = r25
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L43
            r6 = 32
            goto L45
        L41:
            r5 = r25
        L43:
            r6 = 16
        L45:
            r4 = r4 | r6
            goto L49
        L47:
            r5 = r25
        L49:
            r6 = r10 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L62
            r6 = r35 & 4
            if (r6 != 0) goto L5c
            r6 = r26
            boolean r8 = r1.changed(r6)
            if (r8 == 0) goto L5e
            r8 = 256(0x100, float:3.59E-43)
            goto L60
        L5c:
            r6 = r26
        L5e:
            r8 = 128(0x80, float:1.8E-43)
        L60:
            r4 = r4 | r8
            goto L64
        L62:
            r6 = r26
        L64:
            r8 = r10 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L7d
            r8 = r35 & 8
            if (r8 != 0) goto L77
            r8 = r28
            boolean r11 = r1.changed(r8)
            if (r11 == 0) goto L79
            r11 = 2048(0x800, float:2.87E-42)
            goto L7b
        L77:
            r8 = r28
        L79:
            r11 = 1024(0x400, float:1.435E-42)
        L7b:
            r4 = r4 | r11
            goto L7f
        L7d:
            r8 = r28
        L7f:
            r11 = r35 & 16
            if (r11 == 0) goto L86
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L99
        L86:
            r12 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L99
            r12 = r30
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
            r12 = r30
        L9b:
            r13 = 196608(0x30000, float:2.75506E-40)
            r13 = r13 & r10
            if (r13 != 0) goto Lb5
            r13 = r35 & 32
            if (r13 != 0) goto Laf
            r13 = r31
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto Lb1
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lb3
        Laf:
            r13 = r31
        Lb1:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lb3:
            r4 = r4 | r14
            goto Lb7
        Lb5:
            r13 = r31
        Lb7:
            r14 = r35 & 64
            r15 = 1572864(0x180000, float:2.204052E-39)
            if (r14 == 0) goto Lc1
            r4 = r4 | r15
            r15 = r32
            goto Ld3
        Lc1:
            r14 = r10 & r15
            r15 = r32
            if (r14 != 0) goto Ld3
            boolean r14 = r1.changedInstance(r15)
            if (r14 == 0) goto Ld0
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto Ld2
        Ld0:
            r14 = 524288(0x80000, float:7.34684E-40)
        Ld2:
            r4 = r4 | r14
        Ld3:
            r14 = 599187(0x92493, float:8.3964E-40)
            r14 = r14 & r4
            r0 = 599186(0x92492, float:8.39638E-40)
            if (r14 != r0) goto Le9
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto Le3
            goto Le9
        Le3:
            r1.skipToGroupEnd()
            r2 = r5
            goto L1b5
        Le9:
            r1.startDefaults()
            r0 = r10 & 1
            r14 = 6
            if (r0 == 0) goto L119
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto Lf8
            goto L119
        Lf8:
            r1.skipToGroupEnd()
            r0 = r35 & 2
            if (r0 == 0) goto L101
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        L101:
            r0 = r35 & 4
            if (r0 == 0) goto L107
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        L107:
            r0 = r35 & 8
            if (r0 == 0) goto L10d
            r4 = r4 & (-7169(0xffffffffffffe3ff, float:NaN))
        L10d:
            r0 = r35 & 32
            if (r0 == 0) goto L115
            r0 = -458753(0xfffffffffff8ffff, float:NaN)
            r4 = r4 & r0
        L115:
            r0 = r3
        L116:
            r2 = r12
            r3 = r13
            goto L163
        L119:
            if (r2 == 0) goto L120
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L121
        L120:
            r0 = r3
        L121:
            r2 = r35 & 2
            if (r2 == 0) goto L12e
            androidx.compose.material3.DrawerDefaults r2 = androidx.compose.material3.DrawerDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r2 = r2.getShape(r1, r14)
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
            r5 = r2
        L12e:
            r2 = r35 & 4
            if (r2 == 0) goto L13b
            androidx.compose.material3.DrawerDefaults r2 = androidx.compose.material3.DrawerDefaults.INSTANCE
            long r2 = r2.getModalContainerColor(r1, r14)
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
            r6 = r2
        L13b:
            r2 = r35 & 8
            if (r2 == 0) goto L14a
            int r2 = r4 >> 6
            r2 = r2 & 14
            long r2 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r6, r1, r2)
            r4 = r4 & (-7169(0xffffffffffffe3ff, float:NaN))
            r8 = r2
        L14a:
            if (r11 == 0) goto L153
            androidx.compose.material3.DrawerDefaults r2 = androidx.compose.material3.DrawerDefaults.INSTANCE
            float r2 = r2.m1756getModalDrawerElevationD9Ej5fM()
            r12 = r2
        L153:
            r2 = r35 & 32
            if (r2 == 0) goto L116
            androidx.compose.material3.DrawerDefaults r2 = androidx.compose.material3.DrawerDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r2 = r2.getWindowInsets(r1, r14)
            r3 = -458753(0xfffffffffff8ffff, float:NaN)
            r4 = r4 & r3
            r3 = r2
            r2 = r12
        L163:
            r1.endDefaults()
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L175
            r11 = -1
            java.lang.String r12 = "androidx.compose.material3.ModalDrawerSheet (NavigationDrawer.kt:567)"
            r13 = 1001163336(0x3bac8a48, float:0.005265508)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r4, r11, r12)
        L175:
            int r11 = r4 >> 12
            r11 = r11 & 112(0x70, float:1.57E-43)
            r11 = r11 | r14
            int r12 = r4 << 6
            r13 = r12 & 896(0x380, float:1.256E-42)
            r11 = r11 | r13
            r13 = r12 & 7168(0x1c00, float:1.0045E-41)
            r11 = r11 | r13
            r13 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r12
            r11 = r11 | r13
            r13 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r12
            r11 = r11 | r13
            r13 = 3670016(0x380000, float:5.142788E-39)
            r12 = r12 & r13
            r11 = r11 | r12
            int r4 = r4 << 3
            r12 = 29360128(0x1c00000, float:7.052966E-38)
            r4 = r4 & r12
            r22 = r11 | r4
            r23 = 0
            r11 = 0
            r12 = r3
            r13 = r0
            r14 = r5
            r15 = r6
            r17 = r8
            r19 = r2
            r20 = r32
            r21 = r1
            m1962DrawerSheet7zSek6w(r11, r12, r13, r14, r15, r17, r19, r20, r21, r22, r23)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L1b1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1b1:
            r12 = r2
            r13 = r3
            r2 = r5
            r3 = r0
        L1b5:
            androidx.compose.runtime.ScopeUpdateScope r14 = r1.endRestartGroup()
            if (r14 == 0) goto L1d1
            androidx.compose.material3.NavigationDrawerKt$ModalDrawerSheet$1 r15 = new androidx.compose.material3.NavigationDrawerKt$ModalDrawerSheet$1
            r0 = r15
            r1 = r3
            r3 = r6
            r5 = r8
            r7 = r12
            r8 = r13
            r9 = r32
            r10 = r34
            r11 = r35
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15
            r14.updateScope(r15)
        L1d1:
            return
    }

    /* renamed from: ModalNavigationDrawer-FHprtrg  reason: not valid java name */
    public static final void m1965ModalNavigationDrawerFHprtrg(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.ui.Modifier r29, androidx.compose.material3.DrawerState r30, boolean r31, long r32, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r34, androidx.compose.runtime.Composer r35, int r36, int r37) {
            r1 = r28
            r7 = r34
            r8 = r36
            r0 = -1169303680(0xffffffffba4dd780, float:-7.8522414E-4)
            r2 = r35
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(ModalNavigationDrawer)P(1,4,2,3,5:c#ui.graphics.Color)316@12708L39,318@12825L10,321@12893L24,322@12943L33,323@13008L7,324@13046L34,325@13101L45,328@13185L33,328@13174L44,330@13257L7,331@13292L3053:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r37 & 1
            r4 = 2
            if (r3 == 0) goto L1c
            r3 = r8 | 6
            goto L2c
        L1c:
            r3 = r8 & 6
            if (r3 != 0) goto L2b
            boolean r3 = r2.changedInstance(r1)
            if (r3 == 0) goto L28
            r3 = 4
            goto L29
        L28:
            r3 = r4
        L29:
            r3 = r3 | r8
            goto L2c
        L2b:
            r3 = r8
        L2c:
            r5 = r37 & 2
            if (r5 == 0) goto L33
            r3 = r3 | 48
            goto L46
        L33:
            r6 = r8 & 48
            if (r6 != 0) goto L46
            r6 = r29
            boolean r9 = r2.changed(r6)
            if (r9 == 0) goto L42
            r9 = 32
            goto L44
        L42:
            r9 = 16
        L44:
            r3 = r3 | r9
            goto L48
        L46:
            r6 = r29
        L48:
            r9 = r8 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L61
            r9 = r37 & 4
            if (r9 != 0) goto L5b
            r9 = r30
            boolean r10 = r2.changed(r9)
            if (r10 == 0) goto L5d
            r10 = 256(0x100, float:3.59E-43)
            goto L5f
        L5b:
            r9 = r30
        L5d:
            r10 = 128(0x80, float:1.8E-43)
        L5f:
            r3 = r3 | r10
            goto L63
        L61:
            r9 = r30
        L63:
            r10 = r37 & 8
            if (r10 == 0) goto L6a
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L7d
        L6a:
            r12 = r8 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L7d
            r12 = r31
            boolean r13 = r2.changed(r12)
            if (r13 == 0) goto L79
            r13 = 2048(0x800, float:2.87E-42)
            goto L7b
        L79:
            r13 = 1024(0x400, float:1.435E-42)
        L7b:
            r3 = r3 | r13
            goto L7f
        L7d:
            r12 = r31
        L7f:
            r13 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L99
            r13 = r37 & 16
            if (r13 != 0) goto L92
            r13 = r32
            boolean r16 = r2.changed(r13)
            if (r16 == 0) goto L94
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L96
        L92:
            r13 = r32
        L94:
            r16 = 8192(0x2000, float:1.148E-41)
        L96:
            r3 = r3 | r16
            goto L9b
        L99:
            r13 = r32
        L9b:
            r16 = r37 & 32
            r17 = 196608(0x30000, float:2.75506E-40)
            if (r16 == 0) goto La4
            r3 = r3 | r17
            goto Lb5
        La4:
            r16 = r8 & r17
            if (r16 != 0) goto Lb5
            boolean r16 = r2.changedInstance(r7)
            if (r16 == 0) goto Lb1
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb3
        Lb1:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb3:
            r3 = r3 | r16
        Lb5:
            r16 = 74899(0x12493, float:1.04956E-40)
            r11 = r3 & r16
            r15 = 74898(0x12492, float:1.04954E-40)
            if (r11 != r15) goto Lcf
            boolean r11 = r2.getSkipping()
            if (r11 != 0) goto Lc6
            goto Lcf
        Lc6:
            r2.skipToGroupEnd()
            r3 = r9
            r4 = r12
            r26 = r13
            goto L5ec
        Lcf:
            r2.startDefaults()
            r11 = r8 & 1
            r15 = 0
            if (r11 == 0) goto Lf5
            boolean r11 = r2.getDefaultsInvalid()
            if (r11 == 0) goto Lde
            goto Lf5
        Lde:
            r2.skipToGroupEnd()
            r5 = r37 & 4
            if (r5 == 0) goto Le7
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        Le7:
            r5 = r37 & 16
            if (r5 == 0) goto Lef
        Leb:
            r5 = -57345(0xffffffffffff1fff, float:NaN)
            r3 = r3 & r5
        Lef:
            r5 = r12
            r26 = r13
            r14 = r3
            r3 = r9
            goto L119
        Lf5:
            if (r5 == 0) goto Lfc
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            r6 = r5
        Lfc:
            r5 = r37 & 4
            if (r5 == 0) goto L10a
            androidx.compose.material3.DrawerValue r5 = androidx.compose.material3.DrawerValue.Closed
            r9 = 6
            androidx.compose.material3.DrawerState r5 = rememberDrawerState(r5, r15, r2, r9, r4)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
            r9 = r5
        L10a:
            if (r10 == 0) goto L10d
            r12 = 1
        L10d:
            r5 = r37 & 16
            if (r5 == 0) goto Lef
            androidx.compose.material3.DrawerDefaults r5 = androidx.compose.material3.DrawerDefaults.INSTANCE
            r10 = 6
            long r13 = r5.getScrimColor(r2, r10)
            goto Leb
        L119:
            r2.endDefaults()
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L12b
            r9 = -1
            java.lang.String r10 = "androidx.compose.material3.ModalNavigationDrawer (NavigationDrawer.kt:320)"
            r11 = -1169303680(0xffffffffba4dd780, float:-7.8522414E-4)
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r14, r9, r10)
        L12b:
            r9 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r10 = "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r9, r10)
            r9 = -954363344(0xffffffffc71d9230, float:-40338.188)
            java.lang.String r10 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r9, r10)
            java.lang.Object r9 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r9 != r10) goto L158
            kotlin.coroutines.EmptyCoroutineContext r9 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9
            kotlinx.coroutines.CoroutineScope r9 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r9, r2)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r10 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r10.<init>(r9)
            r2.updateRememberedValue(r10)
            r9 = r10
        L158:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r9 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            kotlinx.coroutines.CoroutineScope r12 = r9.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.material3.internal.Strings$Companion r9 = androidx.compose.material3.internal.Strings.Companion
            int r9 = androidx.compose.ui.R.string.navigation_menu
            int r9 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r9)
            r13 = 0
            java.lang.String r11 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r9, r2, r13)
            androidx.compose.runtime.ProvidableCompositionLocal r9 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r9 = (androidx.compose.runtime.CompositionLocal) r9
            r10 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r0 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r10, r0)
            java.lang.Object r0 = r2.consume(r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.unit.Density r0 = (androidx.compose.ui.unit.Density) r0
            r9 = -2145781231(0xffffffff8019fa11, float:-2.385594E-39)
            java.lang.String r10 = "CC(remember):NavigationDrawer.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r9, r10)
            java.lang.Object r9 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r18 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r18.getEmpty()
            if (r9 != r4) goto L1a8
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r13)
            r9 = 2
            androidx.compose.runtime.MutableState r9 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r15, r9, r15)
            r2.updateRememberedValue(r9)
        L1a8:
            r4 = r9
            androidx.compose.runtime.MutableState r4 = (androidx.compose.runtime.MutableState) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r9 = -2145779460(0xffffffff801a00fc, float:-2.388076E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r9, r10)
            boolean r9 = r2.changed(r0)
            java.lang.Object r15 = r2.rememberedValue()
            r13 = 0
            if (r9 != 0) goto L1c7
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r15 != r9) goto L1ce
        L1c7:
            androidx.compose.runtime.MutableFloatState r15 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r13)
            r2.updateRememberedValue(r15)
        L1ce:
            androidx.compose.runtime.MutableFloatState r15 = (androidx.compose.runtime.MutableFloatState) r15
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r9 = -2145776784(0xffffffff801a0b70, float:-2.391826E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r9, r10)
            r9 = r14 & 896(0x380, float:1.256E-42)
            r9 = r9 ^ 384(0x180, float:5.38E-43)
            r13 = 256(0x100, float:3.59E-43)
            if (r9 <= r13) goto L1e7
            boolean r16 = r2.changed(r3)
            if (r16 != 0) goto L1eb
        L1e7:
            r8 = r14 & 384(0x180, float:5.38E-43)
            if (r8 != r13) goto L1ed
        L1eb:
            r8 = 1
            goto L1ee
        L1ed:
            r8 = 0
        L1ee:
            boolean r13 = r2.changed(r0)
            r8 = r8 | r13
            java.lang.Object r13 = r2.rememberedValue()
            if (r8 != 0) goto L201
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r13 != r8) goto L20c
        L201:
            androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$1$1 r8 = new androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$1$1
            r8.<init>(r3, r0)
            r13 = r8
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            r2.updateRememberedValue(r13)
        L20c:
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r0 = 0
            androidx.compose.runtime.EffectsKt.SideEffect(r13, r2, r0)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r8 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r13 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r8, r13)
            java.lang.Object r0 = r2.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.unit.LayoutDirection r8 = androidx.compose.ui.unit.LayoutDirection.Rtl
            if (r0 != r8) goto L234
            r0 = 0
            r8 = 0
            r13 = 1
            r22 = 1
            goto L239
        L234:
            r0 = 0
            r8 = 0
            r13 = 1
            r22 = 0
        L239:
            androidx.compose.ui.Modifier r18 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r6, r0, r13, r8)
            androidx.compose.material3.internal.AnchoredDraggableState r19 = r3.getAnchoredDraggableState$material3_release()
            androidx.compose.foundation.gestures.Orientation r20 = androidx.compose.foundation.gestures.Orientation.Horizontal
            r24 = 16
            r25 = 0
            r23 = 0
            r21 = r5
            androidx.compose.ui.Modifier r0 = androidx.compose.material3.internal.AnchoredDraggableKt.anchoredDraggable$default(r18, r19, r20, r21, r22, r23, r24, r25)
            r13 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r8 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r13, r8)
            androidx.compose.ui.Alignment$Companion r8 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r8 = r8.getTopStart()
            r13 = 0
            androidx.compose.ui.layout.MeasurePolicy r8 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r8, r13)
            r13 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r18 = r6
            java.lang.String r6 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r13, r6)
            r13 = 0
            int r19 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r2, r13)
            androidx.compose.runtime.CompositionLocalMap r13 = r2.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r2, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r20 = androidx.compose.ui.node.ComposeUiNode.Companion
            r32 = r11
            kotlin.jvm.functions.Function0 r11 = r20.getConstructor()
            r1 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            r33 = r4
            java.lang.String r4 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r4)
            androidx.compose.runtime.Applier r1 = r2.getApplier()
            boolean r1 = r1 instanceof androidx.compose.runtime.Applier
            if (r1 != 0) goto L296
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L296:
            r2.startReusableNode()
            boolean r1 = r2.getInserting()
            if (r1 == 0) goto L2a3
            r2.createNode(r11)
            goto L2a6
        L2a3:
            r2.useNode()
        L2a6:
            androidx.compose.runtime.Composer r1 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r8, r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r13, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetCompositeKeyHash()
            boolean r11 = r1.getInserting()
            if (r11 != 0) goto L2d6
            java.lang.Object r11 = r1.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r19)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r13)
            if (r11 != 0) goto L2e4
        L2d6:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r19)
            r1.updateRememberedValue(r11)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r19)
            r1.apply(r11, r8)
        L2e4:
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r0, r8)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r1 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = -1884917117(0xffffffff8fa67283, float:-1.6412972E-29)
            java.lang.String r1 = "C341@13601L17,344@13695L268,352@13988L70,342@13627L473,358@14209L245,364@14486L623,379@15121L1218,355@14109L2230:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r1)
            r0 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r1 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r1)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getTopStart()
            r8 = 0
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r1, r8)
            r13 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r13, r6)
            int r11 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r2, r8)
            androidx.compose.runtime.CompositionLocalMap r8 = r2.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r2, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r19 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r13 = r19.getConstructor()
            r19 = r6
            r6 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r6, r4)
            androidx.compose.runtime.Applier r6 = r2.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L343
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L343:
            r2.startReusableNode()
            boolean r6 = r2.getInserting()
            if (r6 == 0) goto L350
            r2.createNode(r13)
            goto L353
        L350:
            r2.useNode()
        L353:
            androidx.compose.runtime.Composer r6 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r13 = r13.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r1, r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r8, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r8 = r6.getInserting()
            if (r8 != 0) goto L383
            java.lang.Object r8 = r6.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r11)
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r13)
            if (r8 != 0) goto L391
        L383:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r11)
            r6.updateRememberedValue(r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r11)
            r6.apply(r8, r1)
        L391:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r0, r1)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r1 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 2020094509(0x7868322d, float:1.8837977E34)
            java.lang.String r1 = "C341@13607L9:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r1)
            int r0 = r14 >> 15
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.invoke(r2, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            boolean r0 = r3.isOpen()
            r1 = -2139013222(0xffffffff80813f9a, float:-1.1869595E-38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r10)
            r1 = r14 & 7168(0x1c00, float:1.0045E-41)
            r6 = 2048(0x800, float:2.87E-42)
            if (r1 != r6) goto L3dd
            r1 = 1
            goto L3de
        L3dd:
            r1 = 0
        L3de:
            r6 = 256(0x100, float:3.59E-43)
            if (r9 <= r6) goto L3e8
            boolean r8 = r2.changed(r3)
            if (r8 != 0) goto L3ec
        L3e8:
            r8 = r14 & 384(0x180, float:5.38E-43)
            if (r8 != r6) goto L3ee
        L3ec:
            r6 = 1
            goto L3ef
        L3ee:
            r6 = 0
        L3ef:
            r1 = r1 | r6
            boolean r6 = r2.changedInstance(r12)
            r1 = r1 | r6
            java.lang.Object r6 = r2.rememberedValue()
            if (r1 != 0) goto L403
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r6 != r1) goto L40e
        L403:
            androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$2$1 r1 = new androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$2$1
            r1.<init>(r5, r3, r12)
            r6 = r1
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            r2.updateRememberedValue(r6)
        L40e:
            r1 = r6
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r6 = -2139004044(0xffffffff80816374, float:-1.1882456E-38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r6, r10)
            boolean r6 = r2.changed(r15)
            r8 = 256(0x100, float:3.59E-43)
            if (r9 <= r8) goto L428
            boolean r11 = r2.changed(r3)
            if (r11 != 0) goto L42c
        L428:
            r11 = r14 & 384(0x180, float:5.38E-43)
            if (r11 != r8) goto L42e
        L42c:
            r11 = 1
            goto L42f
        L42e:
            r11 = 0
        L42f:
            r6 = r6 | r11
            java.lang.Object r11 = r2.rememberedValue()
            if (r6 != 0) goto L441
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r11 != r6) goto L43f
            goto L441
        L43f:
            r13 = 0
            goto L44d
        L441:
            androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$3$1 r6 = new androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$3$1
            r13 = 0
            r6.<init>(r13, r3, r15)
            r11 = r6
            kotlin.jvm.functions.Function0 r11 = (kotlin.jvm.functions.Function0) r11
            r2.updateRememberedValue(r11)
        L44d:
            kotlin.jvm.functions.Function0 r11 = (kotlin.jvm.functions.Function0) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            int r6 = r14 >> 3
            r6 = r6 & 7168(0x1c00, float:1.0045E-41)
            r8 = r9
            r9 = r0
            r0 = r10
            r10 = r1
            r1 = r32
            r30 = r5
            r5 = r12
            r7 = r13
            r12 = r26
            r7 = r14
            r14 = r2
            r32 = r4
            r16 = r15
            r4 = 256(0x100, float:3.59E-43)
            r15 = r6
            m1967ScrimBx497Mc(r9, r10, r11, r12, r14, r15)
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            r9 = -2138996797(0xffffffff80817fc3, float:-1.1892611E-38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r9, r0)
            if (r8 <= r4) goto L480
            boolean r9 = r2.changed(r3)
            if (r9 != 0) goto L484
        L480:
            r9 = r7 & 384(0x180, float:5.38E-43)
            if (r9 != r4) goto L486
        L484:
            r13 = 1
            goto L487
        L486:
            r13 = 0
        L487:
            java.lang.Object r9 = r2.rememberedValue()
            if (r13 != 0) goto L495
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r9 != r10) goto L49f
        L495:
            androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$4$1 r9 = new androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$4$1
            r9.<init>(r3)
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            r2.updateRememberedValue(r9)
        L49f:
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.Modifier r6 = androidx.compose.foundation.layout.OffsetKt.offset(r6, r9)
            r9 = -2138987555(0xffffffff8081a3dd, float:-1.1905562E-38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r9, r0)
            boolean r9 = r2.changed(r1)
            if (r8 <= r4) goto L4ba
            boolean r10 = r2.changed(r3)
            if (r10 != 0) goto L4be
        L4ba:
            r10 = r7 & 384(0x180, float:5.38E-43)
            if (r10 != r4) goto L4c0
        L4be:
            r13 = 1
            goto L4c1
        L4c0:
            r13 = 0
        L4c1:
            r9 = r9 | r13
            boolean r10 = r2.changedInstance(r5)
            r9 = r9 | r10
            java.lang.Object r10 = r2.rememberedValue()
            if (r9 != 0) goto L4d5
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r10 != r9) goto L4e0
        L4d5:
            androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1 r9 = new androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1
            r9.<init>(r1, r3, r5)
            r10 = r9
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r2.updateRememberedValue(r10)
        L4e0:
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r1 = 0
            r5 = 0
            r9 = 1
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r6, r5, r10, r9, r1)
            r5 = -2138966640(0xffffffff8081f590, float:-1.193487E-38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r5, r0)
            if (r8 <= r4) goto L4fa
            boolean r0 = r2.changed(r3)
            if (r0 != 0) goto L4fe
        L4fa:
            r0 = r7 & 384(0x180, float:5.38E-43)
            if (r0 != r4) goto L502
        L4fe:
            r0 = r9
            r15 = r16
            goto L505
        L502:
            r15 = r16
            r0 = 0
        L505:
            boolean r4 = r2.changed(r15)
            r0 = r0 | r4
            java.lang.Object r4 = r2.rememberedValue()
            if (r0 != 0) goto L518
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r4 != r0) goto L526
        L518:
            androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$6$1 r0 = new androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$6$1
            r9 = r33
            r4 = 0
            r0.<init>(r3, r9, r15, r4)
            r4 = r0
            androidx.compose.ui.layout.MeasurePolicy r4 = (androidx.compose.ui.layout.MeasurePolicy) r4
            r2.updateRememberedValue(r4)
        L526:
            androidx.compose.ui.layout.MeasurePolicy r4 = (androidx.compose.ui.layout.MeasurePolicy) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r0 = r7 & 14
            r5 = r19
            r6 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r6, r5)
            r5 = 0
            int r5 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r2, r5)
            androidx.compose.runtime.CompositionLocalMap r6 = r2.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r2, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r7 = r7.getConstructor()
            r8 = 6
            int r0 = r0 << r8
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | r8
            r8 = r32
            r9 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r9, r8)
            androidx.compose.runtime.Applier r8 = r2.getApplier()
            boolean r8 = r8 instanceof androidx.compose.runtime.Applier
            if (r8 != 0) goto L560
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L560:
            r2.startReusableNode()
            boolean r8 = r2.getInserting()
            if (r8 == 0) goto L56d
            r2.createNode(r7)
            goto L570
        L56d:
            r2.useNode()
        L570:
            androidx.compose.runtime.Composer r7 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r4, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r6, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetCompositeKeyHash()
            boolean r6 = r7.getInserting()
            if (r6 != 0) goto L5a0
            java.lang.Object r6 = r7.rememberedValue()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r8)
            if (r6 != 0) goto L5ae
        L5a0:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            r7.updateRememberedValue(r6)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r7.apply(r5, r4)
        L5ae:
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r1, r4)
            r1 = 6
            int r0 = r0 >> r1
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = r28
            r1.invoke(r2, r0)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L5e8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L5e8:
            r4 = r30
            r6 = r18
        L5ec:
            androidx.compose.runtime.ScopeUpdateScope r10 = r2.endRestartGroup()
            if (r10 == 0) goto L608
            androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$3 r11 = new androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$3
            r0 = r11
            r1 = r28
            r2 = r6
            r5 = r26
            r7 = r34
            r8 = r36
            r9 = r37
            r0.<init>(r1, r2, r3, r4, r5, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L608:
            return
    }

    private static final boolean ModalNavigationDrawer_FHprtrg$lambda$2(androidx.compose.runtime.MutableState<java.lang.Boolean> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private static final void ModalNavigationDrawer_FHprtrg$lambda$3(androidx.compose.runtime.MutableState<java.lang.Boolean> r0, boolean r1) {
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    private static final float ModalNavigationDrawer_FHprtrg$lambda$5(androidx.compose.runtime.MutableFloatState r0) {
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    private static final void ModalNavigationDrawer_FHprtrg$lambda$6(androidx.compose.runtime.MutableFloatState r0, float r1) {
            r0.setFloatValue(r1)
            return
    }

    public static final void NavigationDrawerItem(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r35, boolean r36, kotlin.jvm.functions.Function0<kotlin.Unit> r37, androidx.compose.ui.Modifier r38, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r39, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r40, androidx.compose.ui.graphics.Shape r41, androidx.compose.material3.NavigationDrawerItemColors r42, androidx.compose.foundation.interaction.MutableInteractionSource r43, androidx.compose.runtime.Composer r44, int r45, int r46) {
            r14 = r36
            r12 = r45
            r4 = r46
            r0 = -1304626543(0xffffffffb23cfa91, float:-1.10000125E-8)
            r1 = r44
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(NavigationDrawerItem)P(4,7,6,5,2!1,8)925@38341L5,926@38418L8,938@38801L24,940@38886L884,929@38492L1278:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r4 & 1
            if (r2 == 0) goto L1d
            r2 = r12 | 6
            r11 = r35
            goto L2f
        L1d:
            r2 = r12 & 6
            r11 = r35
            if (r2 != 0) goto L2e
            boolean r2 = r1.changedInstance(r11)
            if (r2 == 0) goto L2b
            r2 = 4
            goto L2c
        L2b:
            r2 = 2
        L2c:
            r2 = r2 | r12
            goto L2f
        L2e:
            r2 = r12
        L2f:
            r5 = r4 & 2
            if (r5 == 0) goto L36
            r2 = r2 | 48
            goto L46
        L36:
            r5 = r12 & 48
            if (r5 != 0) goto L46
            boolean r5 = r1.changed(r14)
            if (r5 == 0) goto L43
            r5 = 32
            goto L45
        L43:
            r5 = 16
        L45:
            r2 = r2 | r5
        L46:
            r5 = r4 & 4
            if (r5 == 0) goto L4f
            r2 = r2 | 384(0x180, float:5.38E-43)
            r10 = r37
            goto L61
        L4f:
            r5 = r12 & 384(0x180, float:5.38E-43)
            r10 = r37
            if (r5 != 0) goto L61
            boolean r5 = r1.changedInstance(r10)
            if (r5 == 0) goto L5e
            r5 = 256(0x100, float:3.59E-43)
            goto L60
        L5e:
            r5 = 128(0x80, float:1.8E-43)
        L60:
            r2 = r2 | r5
        L61:
            r5 = r4 & 8
            if (r5 == 0) goto L68
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            goto L7b
        L68:
            r6 = r12 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L7b
            r6 = r38
            boolean r7 = r1.changed(r6)
            if (r7 == 0) goto L77
            r7 = 2048(0x800, float:2.87E-42)
            goto L79
        L77:
            r7 = 1024(0x400, float:1.435E-42)
        L79:
            r2 = r2 | r7
            goto L7d
        L7b:
            r6 = r38
        L7d:
            r7 = r4 & 16
            if (r7 == 0) goto L84
            r2 = r2 | 24576(0x6000, float:3.4438E-41)
            goto L97
        L84:
            r8 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto L97
            r8 = r39
            boolean r9 = r1.changedInstance(r8)
            if (r9 == 0) goto L93
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L95
        L93:
            r9 = 8192(0x2000, float:1.148E-41)
        L95:
            r2 = r2 | r9
            goto L99
        L97:
            r8 = r39
        L99:
            r9 = r4 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r9 == 0) goto La1
            r2 = r2 | r13
            goto Lb3
        La1:
            r13 = r13 & r12
            if (r13 != 0) goto Lb3
            r13 = r40
            boolean r15 = r1.changedInstance(r13)
            if (r15 == 0) goto Laf
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb1
        Laf:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb1:
            r2 = r2 | r15
            goto Lb5
        Lb3:
            r13 = r40
        Lb5:
            r15 = 1572864(0x180000, float:2.204052E-39)
            r15 = r15 & r12
            if (r15 != 0) goto Ld0
            r15 = r4 & 64
            if (r15 != 0) goto Lc9
            r15 = r41
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto Lcb
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lcd
        Lc9:
            r15 = r41
        Lcb:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lcd:
            r2 = r2 | r16
            goto Ld2
        Ld0:
            r15 = r41
        Ld2:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r12 & r16
            if (r16 != 0) goto Lee
            r3 = r4 & 128(0x80, float:1.8E-43)
            if (r3 != 0) goto Le7
            r3 = r42
            boolean r16 = r1.changed(r3)
            if (r16 == 0) goto Le9
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Leb
        Le7:
            r3 = r42
        Le9:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Leb:
            r2 = r2 | r16
            goto Lf0
        Lee:
            r3 = r42
        Lf0:
            r0 = r4 & 256(0x100, float:3.59E-43)
            r16 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto Lfb
            r2 = r2 | r16
            r3 = r43
            goto L10e
        Lfb:
            r16 = r12 & r16
            r3 = r43
            if (r16 != 0) goto L10e
            boolean r16 = r1.changed(r3)
            if (r16 == 0) goto L10a
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10c
        L10a:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        L10c:
            r2 = r2 | r16
        L10e:
            r16 = 38347923(0x2492493, float:1.4777644E-37)
            r3 = r2 & r16
            r6 = 38347922(0x2492492, float:1.4777643E-37)
            if (r3 != r6) goto L12f
            boolean r3 = r1.getSkipping()
            if (r3 != 0) goto L11f
            goto L12f
        L11f:
            r1.skipToGroupEnd()
            r4 = r38
            r9 = r43
            r24 = r1
            r5 = r8
            r6 = r13
            r7 = r15
            r8 = r42
            goto L25f
        L12f:
            r1.startDefaults()
            r3 = r12 & 1
            r16 = -3670017(0xffffffffffc7ffff, float:NaN)
            r6 = 0
            if (r3 == 0) goto L161
            boolean r3 = r1.getDefaultsInvalid()
            if (r3 == 0) goto L141
            goto L161
        L141:
            r1.skipToGroupEnd()
            r0 = r4 & 64
            if (r0 == 0) goto L14a
            r2 = r2 & r16
        L14a:
            r0 = r4 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L152
            r0 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r2 = r2 & r0
        L152:
            r0 = r38
            r9 = r42
            r21 = r43
            r3 = r2
            r18 = r8
            r19 = r13
            r20 = r15
            goto L1bd
        L161:
            if (r5 == 0) goto L168
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            goto L16a
        L168:
            r3 = r38
        L16a:
            if (r7 == 0) goto L16d
            r8 = r6
        L16d:
            if (r9 == 0) goto L170
            r13 = r6
        L170:
            r5 = r4 & 64
            if (r5 == 0) goto L182
            androidx.compose.material3.tokens.NavigationDrawerTokens r5 = androidx.compose.material3.tokens.NavigationDrawerTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r5 = r5.getActiveIndicatorShape()
            r7 = 6
            androidx.compose.ui.graphics.Shape r5 = androidx.compose.material3.ShapesKt.getValue(r5, r1, r7)
            r2 = r2 & r16
            goto L183
        L182:
            r5 = r15
        L183:
            r7 = r4 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto L1a8
            androidx.compose.material3.NavigationDrawerItemDefaults r15 = androidx.compose.material3.NavigationDrawerItemDefaults.INSTANCE
            r33 = 100663296(0x6000000, float:2.4074124E-35)
            r34 = 255(0xff, float:3.57E-43)
            r16 = 0
            r18 = 0
            r20 = 0
            r22 = 0
            r24 = 0
            r26 = 0
            r28 = 0
            r30 = 0
            r32 = r1
            androidx.compose.material3.NavigationDrawerItemColors r7 = r15.m1959colorsoq7We08(r16, r18, r20, r22, r24, r26, r28, r30, r32, r33, r34)
            r9 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r2 = r2 & r9
            goto L1aa
        L1a8:
            r7 = r42
        L1aa:
            if (r0 == 0) goto L1b2
            r0 = r3
            r20 = r5
            r21 = r6
            goto L1b7
        L1b2:
            r21 = r43
            r0 = r3
            r20 = r5
        L1b7:
            r9 = r7
            r18 = r8
            r19 = r13
            r3 = r2
        L1bd:
            r1.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L1cf
            r2 = -1
            java.lang.String r5 = "androidx.compose.material3.NavigationDrawerItem (NavigationDrawer.kt:928)"
            r7 = -1304626543(0xffffffffb23cfa91, float:-1.10000125E-8)
            androidx.compose.runtime.ComposerKt.traceEventStart(r7, r3, r2, r5)
        L1cf:
            androidx.compose.material3.NavigationDrawerKt$NavigationDrawerItem$1 r2 = androidx.compose.material3.NavigationDrawerKt$NavigationDrawerItem$1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r5 = 0
            r7 = 1
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r0, r5, r2, r7, r6)
            androidx.compose.material3.tokens.NavigationDrawerTokens r5 = androidx.compose.material3.tokens.NavigationDrawerTokens.INSTANCE
            float r5 = r5.m3003getActiveIndicatorHeightD9Ej5fM()
            r8 = 0
            r13 = 2
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.m714heightInVpY3zN4$default(r2, r5, r8, r13, r6)
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r2, r8, r7, r6)
            int r8 = r3 >> 3
            r5 = r8 & 14
            int r6 = r3 >> 18
            r6 = r6 & 112(0x70, float:1.57E-43)
            r5 = r5 | r6
            androidx.compose.runtime.State r5 = r9.containerColor(r14, r1, r5)
            java.lang.Object r5 = r5.getValue()
            androidx.compose.ui.graphics.Color r5 = (androidx.compose.ui.graphics.Color) r5
            long r5 = r5.m3850unboximpl()
            androidx.compose.material3.NavigationDrawerKt$NavigationDrawerItem$2 r13 = new androidx.compose.material3.NavigationDrawerKt$NavigationDrawerItem$2
            r38 = r13
            r39 = r18
            r40 = r9
            r41 = r36
            r42 = r19
            r43 = r35
            r38.<init>(r39, r40, r41, r42, r43)
            r15 = 54
            r22 = r0
            r0 = 191488423(0xb69e1a7, float:4.504393E-32)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r0, r7, r13, r1, r15)
            r13 = r0
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r0 = r8 & 126(0x7e, float:1.77E-43)
            int r7 = r3 >> 6
            r8 = 57344(0xe000, float:8.0356E-41)
            r7 = r7 & r8
            r15 = r0 | r7
            int r0 = r3 >> 24
            r0 = r0 & 14
            r16 = r0 | 48
            r17 = 968(0x3c8, float:1.356E-42)
            r3 = 0
            r7 = 0
            r0 = 0
            r23 = r9
            r9 = r0
            r10 = r0
            r0 = 0
            r11 = r0
            r0 = r36
            r24 = r1
            r1 = r37
            r4 = r20
            r12 = r21
            r14 = r24
            androidx.compose.material3.SurfaceKt.m2224Surfaced85dljk(r0, r1, r2, r3, r4, r5, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L253
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L253:
            r5 = r18
            r6 = r19
            r7 = r20
            r9 = r21
            r4 = r22
            r8 = r23
        L25f:
            androidx.compose.runtime.ScopeUpdateScope r12 = r24.endRestartGroup()
            if (r12 == 0) goto L27a
            androidx.compose.material3.NavigationDrawerKt$NavigationDrawerItem$3 r13 = new androidx.compose.material3.NavigationDrawerKt$NavigationDrawerItem$3
            r0 = r13
            r1 = r35
            r2 = r36
            r3 = r37
            r10 = r45
            r11 = r46
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L27a:
            return
    }

    /* renamed from: PermanentDrawerSheet-afqeVBk  reason: not valid java name */
    public static final void m1966PermanentDrawerSheetafqeVBk(androidx.compose.ui.Modifier r26, androidx.compose.ui.graphics.Shape r27, long r28, long r30, float r32, androidx.compose.foundation.layout.WindowInsets r33, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r34, androidx.compose.runtime.Composer r35, int r36, int r37) {
            r10 = r36
            r0 = -1733353241(0xffffffff98af20e7, float:-4.5269663E-24)
            r1 = r35
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(PermanentDrawerSheet)P(5,3,1:c#ui.graphics.Color,2:c#ui.graphics.Color,4:c#ui.unit.Dp,6)734@30666L22,735@30722L37,737@30881L12,740@30972L33,744@31114L30,741@31010L266:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r37 & 1
            if (r2 == 0) goto L1a
            r3 = r10 | 6
            r4 = r3
            r3 = r26
            goto L2e
        L1a:
            r3 = r10 & 6
            if (r3 != 0) goto L2b
            r3 = r26
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L28
            r4 = 4
            goto L29
        L28:
            r4 = 2
        L29:
            r4 = r4 | r10
            goto L2e
        L2b:
            r3 = r26
            r4 = r10
        L2e:
            r5 = r37 & 2
            if (r5 == 0) goto L35
            r4 = r4 | 48
            goto L48
        L35:
            r6 = r10 & 48
            if (r6 != 0) goto L48
            r6 = r27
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
            r6 = r27
        L4a:
            r7 = r10 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L63
            r7 = r37 & 4
            if (r7 != 0) goto L5d
            r7 = r28
            boolean r9 = r1.changed(r7)
            if (r9 == 0) goto L5f
            r9 = 256(0x100, float:3.59E-43)
            goto L61
        L5d:
            r7 = r28
        L5f:
            r9 = 128(0x80, float:1.8E-43)
        L61:
            r4 = r4 | r9
            goto L65
        L63:
            r7 = r28
        L65:
            r9 = r10 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L7c
            r9 = r37 & 8
            r11 = r30
            if (r9 != 0) goto L78
            boolean r9 = r1.changed(r11)
            if (r9 == 0) goto L78
            r9 = 2048(0x800, float:2.87E-42)
            goto L7a
        L78:
            r9 = 1024(0x400, float:1.435E-42)
        L7a:
            r4 = r4 | r9
            goto L7e
        L7c:
            r11 = r30
        L7e:
            r9 = r37 & 16
            if (r9 == 0) goto L85
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L98
        L85:
            r13 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L98
            r13 = r32
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto L94
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L96
        L94:
            r14 = 8192(0x2000, float:1.148E-41)
        L96:
            r4 = r4 | r14
            goto L9a
        L98:
            r13 = r32
        L9a:
            r14 = 196608(0x30000, float:2.75506E-40)
            r14 = r14 & r10
            if (r14 != 0) goto Lb4
            r14 = r37 & 32
            if (r14 != 0) goto Lae
            r14 = r33
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto Lb0
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb2
        Lae:
            r14 = r33
        Lb0:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb2:
            r4 = r4 | r15
            goto Lb6
        Lb4:
            r14 = r33
        Lb6:
            r15 = r37 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r15 == 0) goto Lbf
            r4 = r4 | r16
            goto Ld3
        Lbf:
            r15 = r10 & r16
            if (r15 != 0) goto Ld3
            r15 = r34
            boolean r16 = r1.changedInstance(r15)
            if (r16 == 0) goto Lce
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld0
        Lce:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld0:
            r4 = r4 | r16
            goto Ld5
        Ld3:
            r15 = r34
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
            r2 = r26
            r3 = r7
            r7 = r13
            r8 = r14
            goto L1f2
        Lf0:
            r1.startDefaults()
            r0 = r10 & 1
            r3 = 6
            if (r0 == 0) goto L120
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto Lff
            goto L120
        Lff:
            r1.skipToGroupEnd()
            r0 = r37 & 4
            if (r0 == 0) goto L108
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        L108:
            r0 = r37 & 8
            if (r0 == 0) goto L10e
            r4 = r4 & (-7169(0xffffffffffffe3ff, float:NaN))
        L10e:
            r0 = r37 & 32
            if (r0 == 0) goto L116
            r0 = -458753(0xfffffffffff8ffff, float:NaN)
            r4 = r4 & r0
        L116:
            r0 = r26
        L118:
            r2 = r13
            r9 = r14
        L11a:
            r24 = r11
            r11 = r4
            r4 = r24
            goto L165
        L120:
            if (r2 == 0) goto L127
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L129
        L127:
            r0 = r26
        L129:
            if (r5 == 0) goto L130
            androidx.compose.ui.graphics.Shape r2 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            r6 = r2
        L130:
            r2 = r37 & 4
            if (r2 == 0) goto L13c
            androidx.compose.material3.DrawerDefaults r2 = androidx.compose.material3.DrawerDefaults.INSTANCE
            long r7 = r2.getStandardContainerColor(r1, r3)
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        L13c:
            r2 = r37 & 8
            if (r2 == 0) goto L14b
            int r2 = r4 >> 6
            r2 = r2 & 14
            long r11 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r7, r1, r2)
            r2 = r4 & (-7169(0xffffffffffffe3ff, float:NaN))
            r4 = r2
        L14b:
            if (r9 == 0) goto L154
            androidx.compose.material3.DrawerDefaults r2 = androidx.compose.material3.DrawerDefaults.INSTANCE
            float r2 = r2.m1757getPermanentDrawerElevationD9Ej5fM()
            r13 = r2
        L154:
            r2 = r37 & 32
            if (r2 == 0) goto L118
            androidx.compose.material3.DrawerDefaults r2 = androidx.compose.material3.DrawerDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r2 = r2.getWindowInsets(r1, r3)
            r5 = -458753(0xfffffffffff8ffff, float:NaN)
            r4 = r4 & r5
            r9 = r2
            r2 = r13
            goto L11a
        L165:
            r1.endDefaults()
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L177
            r12 = -1
            java.lang.String r13 = "androidx.compose.material3.PermanentDrawerSheet (NavigationDrawer.kt:739)"
            r14 = -1733353241(0xffffffff98af20e7, float:-4.5269663E-24)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r11, r12, r13)
        L177:
            androidx.compose.material3.internal.Strings$Companion r12 = androidx.compose.material3.internal.Strings.Companion
            int r12 = androidx.compose.ui.R.string.navigation_menu
            int r12 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r12)
            r13 = 0
            java.lang.String r12 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r12, r1, r13)
            r14 = 391082081(0x174f7061, float:6.702715E-25)
            java.lang.String r3 = "CC(remember):NavigationDrawer.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r14, r3)
            boolean r3 = r1.changed(r12)
            java.lang.Object r14 = r1.rememberedValue()
            if (r3 != 0) goto L19e
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r14 != r3) goto L1a9
        L19e:
            androidx.compose.material3.NavigationDrawerKt$PermanentDrawerSheet$1$1 r3 = new androidx.compose.material3.NavigationDrawerKt$PermanentDrawerSheet$1$1
            r3.<init>(r12)
            r14 = r3
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            r1.updateRememberedValue(r14)
        L1a9:
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r3 = 0
            r12 = 1
            androidx.compose.ui.Modifier r13 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r0, r13, r14, r12, r3)
            int r3 = r11 >> 12
            r3 = r3 & 112(0x70, float:1.57E-43)
            r12 = 6
            r3 = r3 | r12
            int r12 = r11 << 6
            r14 = r12 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 | r14
            r14 = 57344(0xe000, float:8.0356E-41)
            r14 = r14 & r12
            r3 = r3 | r14
            r14 = 458752(0x70000, float:6.42848E-40)
            r14 = r14 & r12
            r3 = r3 | r14
            r14 = 3670016(0x380000, float:5.142788E-39)
            r12 = r12 & r14
            r3 = r3 | r12
            int r11 = r11 << 3
            r12 = 29360128(0x1c00000, float:7.052966E-38)
            r11 = r11 & r12
            r22 = r3 | r11
            r23 = 0
            r11 = 0
            r12 = r9
            r14 = r6
            r15 = r7
            r17 = r4
            r19 = r2
            r20 = r34
            r21 = r1
            m1962DrawerSheet7zSek6w(r11, r12, r13, r14, r15, r17, r19, r20, r21, r22, r23)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L1ed
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1ed:
            r11 = r4
            r3 = r7
            r8 = r9
            r7 = r2
            r2 = r0
        L1f2:
            androidx.compose.runtime.ScopeUpdateScope r13 = r1.endRestartGroup()
            if (r13 == 0) goto L20c
            androidx.compose.material3.NavigationDrawerKt$PermanentDrawerSheet$2 r14 = new androidx.compose.material3.NavigationDrawerKt$PermanentDrawerSheet$2
            r0 = r14
            r1 = r2
            r2 = r6
            r5 = r11
            r9 = r34
            r10 = r36
            r11 = r37
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L20c:
            return
    }

    public static final void PermanentNavigationDrawer(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r16, androidx.compose.ui.Modifier r17, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r18, androidx.compose.runtime.Composer r19, int r20, int r21) {
            r1 = r16
            r3 = r18
            r4 = r20
            r0 = -276843608(0xffffffffef7fb3a8, float:-7.913587E28)
            r2 = r19
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r5 = "C(PermanentNavigationDrawer)P(1,2)532@21415L85:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r5)
            r5 = r21 & 1
            if (r5 == 0) goto L1b
            r5 = r4 | 6
            goto L2b
        L1b:
            r5 = r4 & 6
            if (r5 != 0) goto L2a
            boolean r5 = r2.changedInstance(r1)
            if (r5 == 0) goto L27
            r5 = 4
            goto L28
        L27:
            r5 = 2
        L28:
            r5 = r5 | r4
            goto L2b
        L2a:
            r5 = r4
        L2b:
            r6 = r21 & 2
            if (r6 == 0) goto L32
            r5 = r5 | 48
            goto L45
        L32:
            r7 = r4 & 48
            if (r7 != 0) goto L45
            r7 = r17
            boolean r8 = r2.changed(r7)
            if (r8 == 0) goto L41
            r8 = 32
            goto L43
        L41:
            r8 = 16
        L43:
            r5 = r5 | r8
            goto L47
        L45:
            r7 = r17
        L47:
            r8 = r21 & 4
            if (r8 == 0) goto L4e
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L5e
        L4e:
            r8 = r4 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L5e
            boolean r8 = r2.changedInstance(r3)
            if (r8 == 0) goto L5b
            r8 = 256(0x100, float:3.59E-43)
            goto L5d
        L5b:
            r8 = 128(0x80, float:1.8E-43)
        L5d:
            r5 = r5 | r8
        L5e:
            r8 = r5 & 147(0x93, float:2.06E-43)
            r9 = 146(0x92, float:2.05E-43)
            if (r8 != r9) goto L71
            boolean r8 = r2.getSkipping()
            if (r8 != 0) goto L6b
            goto L71
        L6b:
            r2.skipToGroupEnd()
            r6 = r7
            goto L225
        L71:
            if (r6 == 0) goto L78
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            goto L79
        L78:
            r6 = r7
        L79:
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L85
            r7 = -1
            java.lang.String r8 = "androidx.compose.material3.PermanentNavigationDrawer (NavigationDrawer.kt:531)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r7, r8)
        L85:
            r0 = 0
            r7 = 0
            r8 = 1
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r6, r0, r8, r7)
            r7 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r8 = "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r7, r8)
            androidx.compose.foundation.layout.Arrangement r7 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r7 = r7.getStart()
            androidx.compose.ui.Alignment$Companion r8 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r8 = r8.getTop()
            r9 = 0
            androidx.compose.ui.layout.MeasurePolicy r7 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r7, r8, r2, r9)
            r8 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r10 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r8, r10)
            int r11 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r2, r9)
            androidx.compose.runtime.CompositionLocalMap r12 = r2.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r2, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r13 = r13.getConstructor()
            r14 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r15 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r14, r15)
            androidx.compose.runtime.Applier r14 = r2.getApplier()
            boolean r14 = r14 instanceof androidx.compose.runtime.Applier
            if (r14 != 0) goto Ld2
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        Ld2:
            r2.startReusableNode()
            boolean r14 = r2.getInserting()
            if (r14 == 0) goto Ldf
            r2.createNode(r13)
            goto Le2
        Ldf:
            r2.useNode()
        Le2:
            androidx.compose.runtime.Composer r13 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r14 = r14.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r7, r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r12, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetCompositeKeyHash()
            boolean r12 = r13.getInserting()
            if (r12 != 0) goto L112
            java.lang.Object r12 = r13.rememberedValue()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r11)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r14)
            if (r12 != 0) goto L120
        L112:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r11)
            r13.updateRememberedValue(r12)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r13.apply(r11, r7)
        L120:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r0, r7)
            r0 = -407918630(0xffffffffe7afa7da, float:-1.6590209E24)
            java.lang.String r7 = "C100@5047L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r7)
            androidx.compose.foundation.layout.RowScopeInstance r0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            androidx.compose.foundation.layout.RowScope r0 = (androidx.compose.foundation.layout.RowScope) r0
            r0 = -882916661(0xffffffffcb5fc2cb, float:-1.4664395E7)
            java.lang.String r7 = "C533@21453L15,534@21477L17:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r7)
            r0 = r5 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.invoke(r2, r0)
            r0 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r7 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r7)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Alignment$Companion r7 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r7 = r7.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r7 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r7, r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r8, r10)
            int r8 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r2, r9)
            androidx.compose.runtime.CompositionLocalMap r9 = r2.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r2, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r10 = r10.getConstructor()
            r11 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r11, r15)
            androidx.compose.runtime.Applier r11 = r2.getApplier()
            boolean r11 = r11 instanceof androidx.compose.runtime.Applier
            if (r11 != 0) goto L182
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L182:
            r2.startReusableNode()
            boolean r11 = r2.getInserting()
            if (r11 == 0) goto L18f
            r2.createNode(r10)
            goto L192
        L18f:
            r2.useNode()
        L192:
            androidx.compose.runtime.Composer r10 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r10, r7, r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r10, r9, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetCompositeKeyHash()
            boolean r9 = r10.getInserting()
            if (r9 != 0) goto L1c2
            java.lang.Object r9 = r10.rememberedValue()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r8)
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r11)
            if (r9 != 0) goto L1d0
        L1c2:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            r10.updateRememberedValue(r9)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r10.apply(r8, r7)
        L1d0:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r10, r0, r7)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r7 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r7)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = -1559720052(0xffffffffa3088f8c, float:-7.402972E-18)
            java.lang.String r7 = "C534@21483L9:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r7)
            int r0 = r5 >> 6
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.invoke(r2, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L225
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L225:
            androidx.compose.runtime.ScopeUpdateScope r7 = r2.endRestartGroup()
            if (r7 == 0) goto L23f
            androidx.compose.material3.NavigationDrawerKt$PermanentNavigationDrawer$2 r8 = new androidx.compose.material3.NavigationDrawerKt$PermanentNavigationDrawer$2
            r0 = r8
            r1 = r16
            r2 = r6
            r3 = r18
            r4 = r20
            r5 = r21
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r7.updateScope(r8)
        L23f:
            return
    }

    /* renamed from: Scrim-Bx497Mc  reason: not valid java name */
    private static final void m1967ScrimBx497Mc(boolean r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, kotlin.jvm.functions.Function0<java.lang.Float> r20, long r21, androidx.compose.runtime.Composer r23, int r24) {
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r6 = r24
            r0 = 2106487387(0x7d8e725b, float:2.3668018E37)
            r7 = r23
            androidx.compose.runtime.Composer r7 = r7.startRestartGroup(r0)
            java.lang.String r8 = "C(Scrim)P(3,2,1,0:c#ui.graphics.Color)1136@46594L30,1151@47092L39,1151@47041L90:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r8)
            r8 = r6 & 6
            if (r8 != 0) goto L27
            boolean r8 = r7.changed(r1)
            if (r8 == 0) goto L24
            r8 = 4
            goto L25
        L24:
            r8 = 2
        L25:
            r8 = r8 | r6
            goto L28
        L27:
            r8 = r6
        L28:
            r9 = r6 & 48
            r10 = 32
            if (r9 != 0) goto L39
            boolean r9 = r7.changedInstance(r2)
            if (r9 == 0) goto L36
            r9 = r10
            goto L38
        L36:
            r9 = 16
        L38:
            r8 = r8 | r9
        L39:
            r9 = r6 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L49
            boolean r9 = r7.changedInstance(r3)
            if (r9 == 0) goto L46
            r9 = 256(0x100, float:3.59E-43)
            goto L48
        L46:
            r9 = 128(0x80, float:1.8E-43)
        L48:
            r8 = r8 | r9
        L49:
            r9 = r6 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L59
            boolean r9 = r7.changed(r4)
            if (r9 == 0) goto L56
            r9 = 2048(0x800, float:2.87E-42)
            goto L58
        L56:
            r9 = 1024(0x400, float:1.435E-42)
        L58:
            r8 = r8 | r9
        L59:
            r9 = r8 & 1171(0x493, float:1.641E-42)
            r13 = 1170(0x492, float:1.64E-42)
            if (r9 != r13) goto L6b
            boolean r9 = r7.getSkipping()
            if (r9 != 0) goto L66
            goto L6b
        L66:
            r7.skipToGroupEnd()
            goto L158
        L6b:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L77
            r9 = -1
            java.lang.String r13 = "androidx.compose.material3.Scrim (NavigationDrawer.kt:1135)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r8, r9, r13)
        L77:
            androidx.compose.material3.internal.Strings$Companion r0 = androidx.compose.material3.internal.Strings.Companion
            int r0 = androidx.compose.ui.R.string.close_drawer
            int r0 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r0)
            r9 = 0
            java.lang.String r0 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r0, r7, r9)
            r13 = -1784754787(0xffffffff959ecd9d, float:-6.414009E-26)
            r7.startReplaceGroup(r13)
            java.lang.String r13 = "1139@46712L35,1140@46800L187"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r13)
            r13 = 0
            java.lang.String r14 = "CC(remember):NavigationDrawer.kt#9igjgp"
            if (r1 == 0) goto Lfe
            androidx.compose.ui.Modifier$Companion r16 = androidx.compose.ui.Modifier.Companion
            r9 = r16
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            r11 = -1784753370(0xffffffff959ed326, float:-6.4148825E-26)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r11, r14)
            r11 = r8 & 112(0x70, float:1.57E-43)
            if (r11 != r10) goto La7
            r17 = 1
            goto La9
        La7:
            r17 = 0
        La9:
            java.lang.Object r12 = r7.rememberedValue()
            if (r17 != 0) goto Lb7
            androidx.compose.runtime.Composer$Companion r17 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r15 = r17.getEmpty()
            if (r12 != r15) goto Lc1
        Lb7:
            androidx.compose.material3.NavigationDrawerKt$Scrim$dismissDrawer$1$1 r12 = new androidx.compose.material3.NavigationDrawerKt$Scrim$dismissDrawer$1$1
            r12.<init>(r2, r13)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r7.updateRememberedValue(r12)
        Lc1:
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r9, r2, r12)
            r12 = -1784750402(0xffffffff959edebe, float:-6.416712E-26)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r12, r14)
            boolean r12 = r7.changed(r0)
            if (r11 != r10) goto Ld8
            r10 = 1
            goto Ld9
        Ld8:
            r10 = 0
        Ld9:
            r10 = r10 | r12
            java.lang.Object r11 = r7.rememberedValue()
            if (r10 != 0) goto Le8
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r11 != r10) goto Lf3
        Le8:
            androidx.compose.material3.NavigationDrawerKt$Scrim$dismissDrawer$2$1 r10 = new androidx.compose.material3.NavigationDrawerKt$Scrim$dismissDrawer$2$1
            r10.<init>(r0, r2)
            r11 = r10
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            r7.updateRememberedValue(r11)
        Lf3:
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            r0 = 1
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r9, r0, r11)
            goto L103
        Lfe:
            r0 = 1
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
        L103:
            r7.endReplaceGroup()
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r10 = (androidx.compose.ui.Modifier) r10
            r11 = 0
            androidx.compose.ui.Modifier r10 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r10, r11, r0, r13)
            androidx.compose.ui.Modifier r9 = r10.then(r9)
            r10 = -1784741206(0xffffffff959f02aa, float:-6.422379E-26)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r10, r14)
            r10 = r8 & 7168(0x1c00, float:1.0045E-41)
            r11 = 2048(0x800, float:2.87E-42)
            if (r10 != r11) goto L121
            r10 = r0
            goto L122
        L121:
            r10 = 0
        L122:
            r8 = r8 & 896(0x380, float:1.256E-42)
            r11 = 256(0x100, float:3.59E-43)
            if (r8 != r11) goto L12a
            r15 = r0
            goto L12b
        L12a:
            r15 = 0
        L12b:
            r0 = r10 | r15
            java.lang.Object r8 = r7.rememberedValue()
            if (r0 != 0) goto L13b
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r8 != r0) goto L146
        L13b:
            androidx.compose.material3.NavigationDrawerKt$Scrim$1$1 r0 = new androidx.compose.material3.NavigationDrawerKt$Scrim$1$1
            r0.<init>(r4, r3)
            r8 = r0
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r7.updateRememberedValue(r8)
        L146:
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            r0 = 0
            androidx.compose.foundation.CanvasKt.Canvas(r9, r8, r7, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L158
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L158:
            androidx.compose.runtime.ScopeUpdateScope r7 = r7.endRestartGroup()
            if (r7 == 0) goto L173
            androidx.compose.material3.NavigationDrawerKt$Scrim$2 r8 = new androidx.compose.material3.NavigationDrawerKt$Scrim$2
            r0 = r8
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r6 = r24
            r0.<init>(r1, r2, r3, r4, r6)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r7.updateScope(r8)
        L173:
            return
    }

    public static final /* synthetic */ boolean access$DismissibleNavigationDrawer$lambda$16(androidx.compose.runtime.MutableState r0) {
            boolean r0 = DismissibleNavigationDrawer$lambda$16(r0)
            return r0
    }

    public static final /* synthetic */ void access$DismissibleNavigationDrawer$lambda$17(androidx.compose.runtime.MutableState r0, boolean r1) {
            DismissibleNavigationDrawer$lambda$17(r0, r1)
            return
    }

    public static final /* synthetic */ boolean access$ModalNavigationDrawer_FHprtrg$lambda$2(androidx.compose.runtime.MutableState r0) {
            boolean r0 = ModalNavigationDrawer_FHprtrg$lambda$2(r0)
            return r0
    }

    public static final /* synthetic */ void access$ModalNavigationDrawer_FHprtrg$lambda$3(androidx.compose.runtime.MutableState r0, boolean r1) {
            ModalNavigationDrawer_FHprtrg$lambda$3(r0, r1)
            return
    }

    public static final /* synthetic */ float access$ModalNavigationDrawer_FHprtrg$lambda$5(androidx.compose.runtime.MutableFloatState r0) {
            float r0 = ModalNavigationDrawer_FHprtrg$lambda$5(r0)
            return r0
    }

    public static final /* synthetic */ void access$ModalNavigationDrawer_FHprtrg$lambda$6(androidx.compose.runtime.MutableFloatState r0, float r1) {
            ModalNavigationDrawer_FHprtrg$lambda$6(r0, r1)
            return
    }

    /* renamed from: access$Scrim-Bx497Mc  reason: not valid java name */
    public static final /* synthetic */ void m1968access$ScrimBx497Mc(boolean r0, kotlin.jvm.functions.Function0 r1, kotlin.jvm.functions.Function0 r2, long r3, androidx.compose.runtime.Composer r5, int r6) {
            m1967ScrimBx497Mc(r0, r1, r2, r3, r5, r6)
            return
    }

    public static final /* synthetic */ float access$calculateFraction(float r0, float r1, float r2) {
            float r0 = calculateFraction(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ float access$calculatePredictiveBackScaleX(androidx.compose.ui.graphics.GraphicsLayerScope r0, androidx.compose.material3.DrawerPredictiveBackState r1) {
            float r0 = calculatePredictiveBackScaleX(r0, r1)
            return r0
    }

    public static final /* synthetic */ float access$calculatePredictiveBackScaleY(androidx.compose.ui.graphics.GraphicsLayerScope r0, androidx.compose.material3.DrawerPredictiveBackState r1) {
            float r0 = calculatePredictiveBackScaleY(r0, r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.TweenSpec access$getAnimationSpec$p() {
            androidx.compose.animation.core.TweenSpec<java.lang.Float> r0 = androidx.compose.material3.NavigationDrawerKt.AnimationSpec
            return r0
    }

    public static final /* synthetic */ float access$getDrawerPositionalThreshold$p() {
            float r0 = androidx.compose.material3.NavigationDrawerKt.DrawerPositionalThreshold
            return r0
    }

    public static final /* synthetic */ float access$getDrawerVelocityThreshold$p() {
            float r0 = androidx.compose.material3.NavigationDrawerKt.DrawerVelocityThreshold
            return r0
    }

    public static final /* synthetic */ float access$getMinimumDrawerWidth$p() {
            float r0 = androidx.compose.material3.NavigationDrawerKt.MinimumDrawerWidth
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.Modifier access$predictiveBackDrawerChild(androidx.compose.ui.Modifier r0, androidx.compose.material3.DrawerPredictiveBackState r1, boolean r2) {
            androidx.compose.ui.Modifier r0 = predictiveBackDrawerChild(r0, r1, r2)
            return r0
    }

    private static final float calculateFraction(float r0, float r1, float r2) {
            float r2 = r2 - r0
            float r1 = r1 - r0
            float r2 = r2 / r1
            r0 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            float r0 = kotlin.ranges.RangesKt.coerceIn(r2, r0, r1)
            return r0
    }

    private static final float calculatePredictiveBackScaleX(androidx.compose.ui.graphics.GraphicsLayerScope r2, androidx.compose.material3.DrawerPredictiveBackState r3) {
            long r0 = r2.mo4027getSizeNHjbRc()
            float r2 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r0)
            boolean r0 = java.lang.Float.isNaN(r2)
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 != 0) goto L27
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L16
            goto L27
        L16:
            boolean r0 = r3.getSwipeEdgeMatchesDrawer()
            if (r0 == 0) goto L1e
            r0 = 1
            goto L1f
        L1e:
            r0 = -1
        L1f:
            float r3 = r3.getScaleXDistance()
            float r0 = (float) r0
            float r3 = r3 * r0
            float r3 = r3 / r2
            float r1 = r1 + r3
        L27:
            return r1
    }

    private static final float calculatePredictiveBackScaleY(androidx.compose.ui.graphics.GraphicsLayerScope r2, androidx.compose.material3.DrawerPredictiveBackState r3) {
            long r0 = r2.mo4027getSizeNHjbRc()
            float r2 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r0)
            boolean r0 = java.lang.Float.isNaN(r2)
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 != 0) goto L1c
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L16
            goto L1c
        L16:
            float r3 = r3.getScaleYDistance()
            float r3 = r3 / r2
            float r1 = r1 - r3
        L1c:
            return r1
    }

    private static final androidx.compose.ui.Modifier predictiveBackDrawerChild(androidx.compose.ui.Modifier r1, androidx.compose.material3.DrawerPredictiveBackState r2, boolean r3) {
            androidx.compose.material3.NavigationDrawerKt$predictiveBackDrawerChild$1 r0 = new androidx.compose.material3.NavigationDrawerKt$predictiveBackDrawerChild$1
            r0.<init>(r2, r3)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r1, r0)
            return r1
    }

    private static final androidx.compose.ui.Modifier predictiveBackDrawerContainer(androidx.compose.ui.Modifier r1, androidx.compose.material3.DrawerPredictiveBackState r2, boolean r3) {
            androidx.compose.material3.NavigationDrawerKt$predictiveBackDrawerContainer$1 r0 = new androidx.compose.material3.NavigationDrawerKt$predictiveBackDrawerContainer$1
            r0.<init>(r2, r3)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r1, r0)
            return r1
    }

    public static final androidx.compose.material3.DrawerState rememberDrawerState(androidx.compose.material3.DrawerValue r7, kotlin.jvm.functions.Function1<? super androidx.compose.material3.DrawerValue, java.lang.Boolean> r8, androidx.compose.runtime.Composer r9, int r10, int r11) {
            java.lang.String r0 = "C(rememberDrawerState)P(1)286@11488L61,286@11424L125:NavigationDrawer.kt#uh7d8r"
            r1 = 2098699222(0x7d179bd6, float:1.2595161E37)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r1, r0)
            r11 = r11 & 2
            if (r11 == 0) goto L10
            androidx.compose.material3.NavigationDrawerKt$rememberDrawerState$1 r8 = androidx.compose.material3.NavigationDrawerKt$rememberDrawerState$1.INSTANCE
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
        L10:
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L1c
            r11 = -1
            java.lang.String r0 = "androidx.compose.material3.rememberDrawerState (NavigationDrawer.kt:285)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r10, r11, r0)
        L1c:
            r11 = 0
            java.lang.Object[] r0 = new java.lang.Object[r11]
            androidx.compose.material3.DrawerState$Companion r1 = androidx.compose.material3.DrawerState.Companion
            androidx.compose.runtime.saveable.Saver r1 = r1.Saver(r8)
            r2 = -666801427(0xffffffffd8416aed, float:-8.5065995E14)
            java.lang.String r3 = "CC(remember):NavigationDrawer.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r2, r3)
            r2 = r10 & 14
            r2 = r2 ^ 6
            r3 = 1
            r4 = 4
            if (r2 <= r4) goto L3b
            boolean r2 = r9.changed(r7)
            if (r2 != 0) goto L3f
        L3b:
            r2 = r10 & 6
            if (r2 != r4) goto L41
        L3f:
            r2 = r3
            goto L42
        L41:
            r2 = r11
        L42:
            r4 = r10 & 112(0x70, float:1.57E-43)
            r4 = r4 ^ 48
            r5 = 32
            if (r4 <= r5) goto L50
            boolean r4 = r9.changed(r8)
            if (r4 != 0) goto L54
        L50:
            r10 = r10 & 48
            if (r10 != r5) goto L55
        L54:
            r11 = r3
        L55:
            r10 = r2 | r11
            java.lang.Object r11 = r9.rememberedValue()
            if (r10 != 0) goto L65
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r11 != r10) goto L70
        L65:
            androidx.compose.material3.NavigationDrawerKt$rememberDrawerState$2$1 r10 = new androidx.compose.material3.NavigationDrawerKt$rememberDrawerState$2$1
            r10.<init>(r7, r8)
            r11 = r10
            kotlin.jvm.functions.Function0 r11 = (kotlin.jvm.functions.Function0) r11
            r9.updateRememberedValue(r11)
        L70:
            r3 = r11
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            r5 = 0
            r6 = 4
            r2 = 0
            r4 = r9
            java.lang.Object r7 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r0, r1, r2, r3, r4, r5, r6)
            androidx.compose.material3.DrawerState r7 = (androidx.compose.material3.DrawerState) r7
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L89
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L89:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            return r7
    }
}
