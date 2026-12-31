package com.nexvo.mods;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(d1 = {"\u0000p\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\u001a \u0010\u001c\u001a\u00020\u001d2\u0011\u0010\u001e\u001a\r\u0012\u0004\u0012\u00020\u001d0\u001f¢\u0006\u0002\b H\u0007¢\u0006\u0002\u0010!\u001a \u0010\"\u001a\u00020\u001d2\u0011\u0010\u001e\u001a\r\u0012\u0004\u0012\u00020\u001d0\u001f¢\u0006\u0002\b H\u0007¢\u0006\u0002\u0010!\u001a\u0016\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001b\u001a\u000e\u0010'\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020%\u001a\r\u0010(\u001a\u00020\u001dH\u0007¢\u0006\u0002\u0010)\u001a\u000e\u0010*\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020%\u001a\r\u0010+\u001a\u00020\u001dH\u0007¢\u0006\u0002\u0010)\u001a'\u0010,\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u000201H\u0007¢\u0006\u0002\u00102\u001a\u001b\u00103\u001a\u00020\u001d2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001fH\u0007¢\u0006\u0002\u00105\u001a\u001b\u00106\u001a\u00020\u001d2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001fH\u0007¢\u0006\u0002\u00105\u001a\u001b\u00107\u001a\u00020\u001d2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001fH\u0007¢\u0006\u0002\u00105\u001a\u000e\u00108\u001a\u0002092\u0006\u0010$\u001a\u00020%\u001a\u000e\u0010:\u001a\u0002092\u0006\u0010$\u001a\u00020%\u001a3\u0010;\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020\u001b2\u0006\u0010>\u001a\u0002092\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001fH\u0007¢\u0006\u0002\u0010@\u001a#\u0010A\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020C2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001fH\u0007¢\u0006\u0002\u0010E\u001a \u0010F\u001a\u00020\u001d2\u0011\u0010\u001e\u001a\r\u0012\u0004\u0012\u00020\u001d0\u001f¢\u0006\u0002\b H\u0007¢\u0006\u0002\u0010!\u001a1\u0010G\u001a\u00020\u001d2\u0006\u0010H\u001a\u00020\u001b2\u0006\u0010I\u001a\u00020\u001b2\u0006\u0010J\u001a\u00020\u00012\b\b\u0002\u0010K\u001a\u00020LH\u0007¢\u0006\u0004\bM\u0010N\u001a#\u0010O\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u001b2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001fH\u0007¢\u0006\u0002\u0010Q\u001aA\u0010R\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u001b2\b\b\u0002\u0010K\u001a\u00020L2\b\b\u0002\u0010S\u001a\u0002092\b\b\u0002\u0010T\u001a\u00020U2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001fH\u0007¢\u0006\u0002\u0010V\u001a)\u0010W\u001a\u00020\u001d2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001fH\u0007¢\u0006\u0002\u0010Z\u001a7\u0010[\u001a\u00020\u001d2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001f2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001fH\u0007¢\u0006\u0002\u0010^\u001a\u001b\u0010_\u001a\u00020\u001d2\f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001fH\u0007¢\u0006\u0002\u00105\u001a\r\u0010a\u001a\u00020\u001dH\u0007¢\u0006\u0002\u0010)\"\u0013\u0010\u0000\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0013\u0010\u0005\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u0013\u0010\u0007\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\b\u0010\u0003\"\u0013\u0010\t\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\n\u0010\u0003\"\u0013\u0010\u000b\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\f\u0010\u0003\"\u0013\u0010\r\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u000e\u0010\u0003\"\u0013\u0010\u000f\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0010\u0010\u0003\"\u0013\u0010\u0011\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0012\u0010\u0003\"\u0013\u0010\u0013\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0014\u0010\u0003\"\u0013\u0010\u0015\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0016\u0010\u0003\"\u0013\u0010\u0017\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0018\u0010\u0003\"\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006b²\u0006\n\u0010c\u001a\u00020dX\u008a\u008e\u0002²\u0006\n\u0010e\u001a\u000209X\u008a\u008e\u0002²\u0006\n\u0010f\u001a\u000209X\u008a\u008e\u0002²\u0006\n\u0010g\u001a\u000209X\u008a\u008e\u0002²\u0006\n\u0010h\u001a\u000209X\u008a\u008e\u0002²\u0006\n\u0010i\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010j\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010k\u001a\u00020/X\u008a\u008e\u0002²\u0006\n\u0010l\u001a\u000209X\u008a\u008e\u0002²\u0006\n\u0010m\u001a\u000209X\u008a\u008e\u0002²\u0006\n\u0010n\u001a\u00020oX\u008a\u008e\u0002²\u0006\u0010\u0010X\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u008a\u008e\u0002²\u0006\n\u0010p\u001a\u000209X\u008a\u008e\u0002²\u0006\n\u0010q\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010r\u001a\u000209X\u008a\u008e\u0002²\u0006\n\u0010s\u001a\u00020tX\u008a\u0084\u0002"}, d2 = {"Bg", "Landroidx/compose/ui/graphics/Color;", "getBg", "()J", "J", "CardBg", "getCardBg", "CardBg2", "getCardBg2", "LineC", "getLineC", "TxtC", "getTxtC", "MutC", "getMutC", "CyanC", "getCyanC", "VioletC", "getVioletC", "GreenC", "getGreenC", "RedC", "getRedC", "AmberC", "getAmberC", "REGIONS", "", "", "NexvoTheme", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "NexvoBackground", "openUrl", "ctx", "Landroid/content/Context;", "url", "appVersion", "NexvoRoot", "(Landroidx/compose/runtime/Composer;I)V", "startEngineService", "SplashScreen", "TextGradient", "text", "size", "", "weight", "Landroidx/compose/ui/text/font/FontWeight;", "(Ljava/lang/String;ILandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/runtime/Composer;II)V", "VerifyScreen", "onDone", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "WelcomeScreen", "PermsScreen", "isBatteryIgnoring", "", "hasNotifPermission", "PermCard", "title", "desc", "ok", "action", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DashboardScreen", "prefs", "Landroid/content/SharedPreferences;", "onExpired", "(Landroid/content/SharedPreferences;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SectionCard", "StatCard", "label", "value", "color", "modifier", "Landroidx/compose/ui/Modifier;", "StatCard-cf5BqRc", "(Ljava/lang/String;Ljava/lang/String;JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "SmallBtn", "onClick", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "NexvoButton", "enabled", "gradient", "Landroidx/compose/ui/graphics/Brush;", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "TerminalPanel", "logs", "onExpand", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TerminalDialog", "onClose", "onClear", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ExpiredScreen", "onRecover", "TamperScreen", "app_release", "screen", "Lcom/nexvo/mods/Screen;", "joined", "batteryOk", "overlayOk", "notifOk", "guildId", "region", "count", "engineReady", "busy", "status", "Lorg/json/JSONObject;", "showTerminal", "note", "autoOpened", "phase", ""}, k = 2, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class MainActivityKt {
    private static final long AmberC = 0;
    private static final long Bg = 0;
    private static final long CardBg = 0;
    private static final long CardBg2 = 0;
    private static final long CyanC = 0;
    private static final long GreenC = 0;
    private static final long LineC = 0;
    private static final long MutC = 0;
    private static final java.util.List<java.lang.String> REGIONS = null;
    private static final long RedC = 0;
    private static final long TxtC = 0;
    private static final long VioletC = 0;

    /* compiled from: MainActivity.kt */
    @kotlin.Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.nexvo.mods.Screen[] r0 = com.nexvo.mods.Screen.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.nexvo.mods.Screen r1 = com.nexvo.mods.Screen.SPLASH     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.nexvo.mods.Screen r1 = com.nexvo.mods.Screen.VERIFY     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.nexvo.mods.Screen r1 = com.nexvo.mods.Screen.WELCOME     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.nexvo.mods.Screen r1 = com.nexvo.mods.Screen.PERMS     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.nexvo.mods.Screen r1 = com.nexvo.mods.Screen.MAIN     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.nexvo.mods.Screen r1 = com.nexvo.mods.Screen.EXPIRED     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.nexvo.mods.MainActivityKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public static /* synthetic */ void $r8$lambda$20UAEwIkfsnm00Km_ZfKbvY8eS0(android.content.Context r0, androidx.compose.runtime.MutableState r1, androidx.compose.runtime.MutableState r2, androidx.compose.runtime.MutableState r3, androidx.lifecycle.LifecycleOwner r4, androidx.lifecycle.Lifecycle.Event r5) {
            PermsScreen$lambda$39$lambda$38$lambda$36(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$2mgwfRp_uyln4U2D4_0VsuyFNDc(kotlinx.coroutines.CoroutineScope r0) {
            kotlin.Unit r0 = DashboardScreen$lambda$78$lambda$77(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$6T2yfenPwzbhwwhCMvySMIJlBtQ(kotlin.jvm.functions.Function0 r0) {
            kotlin.Unit r0 = NexvoButton$lambda$89$lambda$88(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$8M2eyCnuNNiFBqFGy24ZndhYkns(androidx.compose.runtime.MutableState r0) {
            kotlin.Unit r0 = DashboardScreen$lambda$76$lambda$75(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$A7LlN3fMBAdxHbzvYWbqlR87jBw(androidx.compose.runtime.MutableState r0) {
            kotlin.Unit r0 = NexvoRoot$lambda$16$lambda$15(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$AIQRmfyvEZuyTzx4HPCImp_YOLY(kotlin.jvm.functions.Function2 r0, int r1, androidx.compose.runtime.Composer r2, int r3) {
            kotlin.Unit r0 = NexvoTheme$lambda$0(r0, r1, r2, r3)
            return r0
    }

    /* renamed from: $r8$lambda$AWFF8WEew-IcIS4Vm583CN-uhyQ  reason: not valid java name */
    public static /* synthetic */ kotlin.Unit m6600$r8$lambda$AWFF8WEewIcIS4Vm583CNuhyQ(android.content.SharedPreferences r0, androidx.compose.runtime.MutableState r1) {
            kotlin.Unit r0 = NexvoRoot$lambda$12$lambda$11(r0, r1)
            return r0
    }

    /* renamed from: $r8$lambda$AjymgFnlV3mfytVd5UahzGGi-18  reason: not valid java name */
    public static /* synthetic */ kotlin.Unit m6601$r8$lambda$AjymgFnlV3mfytVd5UahzGGi18(androidx.compose.runtime.MutableState r0) {
            kotlin.Unit r0 = NexvoRoot$lambda$18$lambda$17(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$Bfm2UOlV9rVZVLjfXMILUtGFxG8(androidx.compose.runtime.MutableState r0, boolean r1) {
            kotlin.Unit r0 = PermsScreen$lambda$41$lambda$40(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$C7dO61KzvFsekQT6b7azlQn2Jhg(java.lang.String r0, kotlin.jvm.functions.Function0 r1, int r2, androidx.compose.runtime.Composer r3, int r4) {
            kotlin.Unit r0 = SmallBtn$lambda$87(r0, r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$E1hsJfd8EzE1YBKQ1IDmUlFrICI(java.util.List r0, kotlin.jvm.functions.Function0 r1, kotlin.jvm.functions.Function0 r2, int r3, androidx.compose.runtime.Composer r4, int r5) {
            kotlin.Unit r0 = TerminalDialog$lambda$97(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$EG5SIi3Gu4OmKuY7144gVdVKqWU(android.content.SharedPreferences r0, androidx.compose.runtime.MutableState r1) {
            kotlin.Unit r0 = NexvoRoot$lambda$10$lambda$9(r0, r1)
            return r0
    }

    /* renamed from: $r8$lambda$IJz8EZx_lYnDGA-rDByPlejy1YI  reason: not valid java name */
    public static /* synthetic */ kotlin.Unit m6602$r8$lambda$IJz8EZx_lYnDGArDByPlejy1YI(java.lang.String r0, java.lang.String r1, boolean r2, kotlin.jvm.functions.Function0 r3, int r4, androidx.compose.runtime.Composer r5, int r6) {
            kotlin.Unit r0 = PermCard$lambda$45(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$MLR1F3hcg035d75DK9qVWAkPnmY(java.lang.String r0, java.lang.String r1, long r2, androidx.compose.ui.Modifier r4, int r5, int r6, androidx.compose.runtime.Composer r7, int r8) {
            kotlin.Unit r0 = StatCard_cf5BqRc$lambda$83(r0, r1, r2, r4, r5, r6, r7, r8)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$OjhbcYPM0d6qmRrTFuSjVvxDiek(java.lang.String r0, int r1, androidx.compose.ui.text.font.FontWeight r2, int r3, int r4, androidx.compose.runtime.Composer r5, int r6) {
            kotlin.Unit r0 = TextGradient$lambda$21(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }

    public static /* synthetic */ androidx.compose.runtime.DisposableEffectResult $r8$lambda$RP6AbSbBAu3Homh2IyEBac0STuI(androidx.lifecycle.LifecycleOwner r0, android.content.Context r1, androidx.compose.runtime.MutableState r2, androidx.compose.runtime.MutableState r3, androidx.compose.runtime.MutableState r4, androidx.compose.runtime.DisposableEffectScope r5) {
            androidx.compose.runtime.DisposableEffectResult r0 = PermsScreen$lambda$39$lambda$38(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$VdizrnXfjAAEqXtFYhVzFHeIEks(java.util.List r0, kotlin.jvm.functions.Function0 r1, int r2, androidx.compose.runtime.Composer r3, int r4) {
            kotlin.Unit r0 = TerminalPanel$lambda$96(r0, r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$XXTw38jry2I9vaK_uDaPuHGQONc(android.content.SharedPreferences r0, android.content.Context r1, androidx.compose.runtime.MutableState r2) {
            kotlin.Unit r0 = NexvoRoot$lambda$14$lambda$13(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$YUZcknqXXYnFcIejaVmB6j89P04(kotlin.jvm.functions.Function0 r0) {
            kotlin.Unit r0 = TerminalPanel$lambda$95$lambda$94$lambda$93$lambda$92(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$ZN_mfLOZLvCw_o8fIVULFGmjmw4(kotlin.jvm.functions.Function0 r0, int r1, androidx.compose.runtime.Composer r2, int r3) {
            kotlin.Unit r0 = ExpiredScreen$lambda$102(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$Zqt2pBBKh9L1t0SidRbkvO1WiqE(android.content.SharedPreferences r0, kotlin.jvm.functions.Function0 r1, int r2, androidx.compose.runtime.Composer r3, int r4) {
            kotlin.Unit r0 = DashboardScreen$lambda$79(r0, r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$c2GvHA3HzoCQYSZCfy_eG33HIlQ(int r0, androidx.compose.runtime.Composer r1, int r2) {
            kotlin.Unit r0 = SplashScreen$lambda$20(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$dDreayxT7h2GfKGwKVLBKuaXhAQ(kotlin.jvm.functions.Function0 r0) {
            kotlin.Unit r0 = SmallBtn$lambda$85$lambda$84(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$ijQwdE0JU7XvrImu0F8MGHAcjm8(java.lang.String r0, androidx.compose.ui.Modifier r1, boolean r2, androidx.compose.ui.graphics.Brush r3, kotlin.jvm.functions.Function0 r4, int r5, int r6, androidx.compose.runtime.Composer r7, int r8) {
            kotlin.Unit r0 = NexvoButton$lambda$91(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    /* renamed from: $r8$lambda$kuAa5_8Q3-JozWHtuxN8oPGN-NA  reason: not valid java name */
    public static /* synthetic */ kotlin.Unit m6603$r8$lambda$kuAa5_8Q3JozWHtuxN8oPGNNA(int r0, androidx.compose.runtime.Composer r1, int r2) {
            kotlin.Unit r0 = NexvoRoot$lambda$19(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$lJIHlld_6BL6LSnBMX8BAu9PI3c(kotlin.jvm.functions.Function0 r0, int r1, androidx.compose.runtime.Composer r2, int r3) {
            kotlin.Unit r0 = PermsScreen$lambda$42(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$pa8nui_ZijkUUWBP4XpKCCgr8dc(kotlin.jvm.functions.Function0 r0, int r1, androidx.compose.runtime.Composer r2, int r3) {
            kotlin.Unit r0 = WelcomeScreen$lambda$26(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$qD84Hx_i_gOXIqAEhRMKcEX5m5o(kotlin.jvm.functions.Function2 r0, int r1, androidx.compose.runtime.Composer r2, int r3) {
            kotlin.Unit r0 = NexvoBackground$lambda$2(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$t7mA42p3tKyuNQkHS3R8WiB4Lhg(kotlin.jvm.functions.Function0 r0, int r1, androidx.compose.runtime.Composer r2, int r3) {
            kotlin.Unit r0 = VerifyScreen$lambda$25(r0, r1, r2, r3)
            return r0
    }

    /* renamed from: $r8$lambda$tQhAJnJJ67xM-9tWuuMfyTacREw  reason: not valid java name */
    public static /* synthetic */ kotlin.Unit m6604$r8$lambda$tQhAJnJJ67xM9tWuuMfyTacREw(int r0, androidx.compose.runtime.Composer r1, int r2) {
            kotlin.Unit r0 = TamperScreen$lambda$104(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$tSoyd1OClcmKZ2vHdQ40Z7kaBEc(kotlin.jvm.functions.Function2 r0, int r1, androidx.compose.runtime.Composer r2, int r3) {
            kotlin.Unit r0 = SectionCard$lambda$81(r0, r1, r2, r3)
            return r0
    }

    static {
            r0 = 4278454031(0xff04070f, double:2.113837154E-314)
            long r0 = androidx.compose.ui.graphics.ColorKt.Color(r0)
            com.nexvo.mods.MainActivityKt.Bg = r0
            r0 = 4278982184(0xff0c1628, double:2.1140980963E-314)
            long r0 = androidx.compose.ui.graphics.ColorKt.Color(r0)
            com.nexvo.mods.MainActivityKt.CardBg = r0
            r0 = 4279246131(0xff101d33, double:2.1142285034E-314)
            long r0 = androidx.compose.ui.graphics.ColorKt.Color(r0)
            com.nexvo.mods.MainActivityKt.CardBg2 = r0
            r0 = 4280036423(0xff1c2c47, double:2.1146189596E-314)
            long r0 = androidx.compose.ui.graphics.ColorKt.Color(r0)
            com.nexvo.mods.MainActivityKt.LineC = r0
            r0 = 4293456639(0xffe8f2ff, double:2.121249427E-314)
            long r0 = androidx.compose.ui.graphics.ColorKt.Color(r0)
            com.nexvo.mods.MainActivityKt.TxtC = r0
            r0 = 4286419891(0xff7d93b3, double:2.117772812E-314)
            long r0 = androidx.compose.ui.graphics.ColorKt.Color(r0)
            com.nexvo.mods.MainActivityKt.MutC = r0
            r0 = 4280472558(0xff22d3ee, double:2.114834439E-314)
            long r0 = androidx.compose.ui.graphics.ColorKt.Color(r0)
            com.nexvo.mods.MainActivityKt.CyanC = r0
            r0 = 4287323382(0xff8b5cf6, double:2.1182191957E-314)
            long r0 = androidx.compose.ui.graphics.ColorKt.Color(r0)
            com.nexvo.mods.MainActivityKt.VioletC = r0
            r0 = 4280468830(0xff22c55e, double:2.114832597E-314)
            long r0 = androidx.compose.ui.graphics.ColorKt.Color(r0)
            com.nexvo.mods.MainActivityKt.GreenC = r0
            r0 = 4293870660(0xffef4444, double:2.121453981E-314)
            long r0 = androidx.compose.ui.graphics.ColorKt.Color(r0)
            com.nexvo.mods.MainActivityKt.RedC = r0
            r0 = 4294286859(0xfff59e0b, double:2.1216596104E-314)
            long r0 = androidx.compose.ui.graphics.ColorKt.Color(r0)
            com.nexvo.mods.MainActivityKt.AmberC = r0
            r0 = 18
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 0
            java.lang.String r2 = "IND"
            r0[r1] = r2
            r1 = 1
            java.lang.String r2 = "BD"
            r0[r1] = r2
            r1 = 2
            java.lang.String r2 = "ID"
            r0[r1] = r2
            r1 = 3
            java.lang.String r2 = "PK"
            r0[r1] = r2
            r1 = 4
            java.lang.String r2 = "SG"
            r0[r1] = r2
            r1 = 5
            java.lang.String r2 = "TH"
            r0[r1] = r2
            r1 = 6
            java.lang.String r2 = "MY"
            r0[r1] = r2
            r1 = 7
            java.lang.String r2 = "VN"
            r0[r1] = r2
            r1 = 8
            java.lang.String r2 = "PH"
            r0[r1] = r2
            r1 = 9
            java.lang.String r2 = "ME"
            r0[r1] = r2
            r1 = 10
            java.lang.String r2 = "BR"
            r0[r1] = r2
            r1 = 11
            java.lang.String r2 = "US"
            r0[r1] = r2
            r1 = 12
            java.lang.String r2 = "NA"
            r0[r1] = r2
            r1 = 13
            java.lang.String r2 = "SAC"
            r0[r1] = r2
            r1 = 14
            java.lang.String r2 = "TW"
            r0[r1] = r2
            r1 = 15
            java.lang.String r2 = "RU"
            r0[r1] = r2
            r1 = 16
            java.lang.String r2 = "CIS"
            r0[r1] = r2
            r1 = 17
            java.lang.String r2 = "EU"
            r0[r1] = r2
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            com.nexvo.mods.MainActivityKt.REGIONS = r0
            return
    }

    public static final void DashboardScreen(android.content.SharedPreferences r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, androidx.compose.runtime.Composer r20, int r21) {
            r12 = r18
            r13 = r19
            r14 = r21
            java.lang.String r0 = "prefs"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "onExpired"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r0 = 453662191(0x1b0a55ef, float:1.1442859E-22)
            r1 = r20
            androidx.compose.runtime.Composer r15 = r1.startRestartGroup(r0)
            r1 = r14 & 6
            r2 = 4
            r3 = 2
            if (r1 != 0) goto L2a
            boolean r1 = r15.changedInstance(r12)
            if (r1 == 0) goto L27
            r1 = r2
            goto L28
        L27:
            r1 = r3
        L28:
            r1 = r1 | r14
            goto L2b
        L2a:
            r1 = r14
        L2b:
            r4 = r1 & 3
            if (r4 != r3) goto L3b
            boolean r4 = r15.getSkipping()
            if (r4 != 0) goto L36
            goto L3b
        L36:
            r15.skipToGroupEnd()
            goto L2d0
        L3b:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L47
            r4 = -1
            java.lang.String r5 = "com.nexvo.mods.DashboardScreen (MainActivity.kt:500)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r4, r5)
        L47:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r4 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r4)
            java.lang.Object r0 = r15.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            android.content.Context r0 = (android.content.Context) r0
            r1 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r4 = "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r4)
            r1 = -954367824(0xffffffffc71d80b0, float:-40320.688)
            java.lang.String r4 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r4)
            java.lang.Object r1 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r1 != r4) goto L8b
            kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            kotlinx.coroutines.CoroutineScope r1 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r1, r15)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r4 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r4.<init>(r1)
            r15.updateRememberedValue(r4)
            r1 = r4
        L8b:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r1 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            kotlinx.coroutines.CoroutineScope r11 = r1.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r1 = -1897361373(0xffffffff8ee89023, float:-5.7331214E-30)
            r15.startReplaceGroup(r1)
            java.lang.Object r1 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            java.lang.String r5 = ""
            r6 = 0
            if (r1 != r4) goto Lbc
            java.lang.String r1 = "guild"
            java.lang.String r1 = r12.getString(r1, r5)
            if (r1 != 0) goto Lb5
            r1 = r5
        Lb5:
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r6, r3, r6)
            r15.updateRememberedValue(r1)
        Lbc:
            r4 = r1
            androidx.compose.runtime.MutableState r4 = (androidx.compose.runtime.MutableState) r4
            r15.endReplaceGroup()
            r1 = -1897358742(0xffffffff8ee89a6a, float:-5.734111E-30)
            r15.startReplaceGroup(r1)
            java.lang.Object r1 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r1 != r7) goto Le7
            java.lang.String r1 = "region"
            java.lang.String r7 = "IND"
            java.lang.String r1 = r12.getString(r1, r7)
            if (r1 != 0) goto Ldf
            goto Le0
        Ldf:
            r7 = r1
        Le0:
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r7, r6, r3, r6)
            r15.updateRememberedValue(r1)
        Le7:
            r7 = r1
            androidx.compose.runtime.MutableState r7 = (androidx.compose.runtime.MutableState) r7
            r15.endReplaceGroup()
            r1 = -1897355943(0xffffffff8ee8a559, float:-5.735164E-30)
            r15.startReplaceGroup(r1)
            java.lang.Object r1 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r1 != r8) goto L110
            java.lang.String r1 = "count"
            int r1 = r12.getInt(r1, r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r6, r3, r6)
            r15.updateRememberedValue(r1)
        L110:
            r8 = r1
            androidx.compose.runtime.MutableState r8 = (androidx.compose.runtime.MutableState) r8
            r15.endReplaceGroup()
            r1 = -1897353498(0xffffffff8ee8aee6, float:-5.7360837E-30)
            r15.startReplaceGroup(r1)
            java.lang.Object r1 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            r9 = 0
            if (r1 != r2) goto L134
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r9)
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r6, r3, r6)
            r15.updateRememberedValue(r1)
        L134:
            r2 = r1
            androidx.compose.runtime.MutableState r2 = (androidx.compose.runtime.MutableState) r2
            r15.endReplaceGroup()
            r1 = -1897351866(0xffffffff8ee8b546, float:-5.7366976E-30)
            r15.startReplaceGroup(r1)
            java.lang.Object r1 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r1 != r10) goto L157
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r9)
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r6, r3, r6)
            r15.updateRememberedValue(r1)
        L157:
            r10 = r1
            androidx.compose.runtime.MutableState r10 = (androidx.compose.runtime.MutableState) r10
            r15.endReplaceGroup()
            r1 = -1897350163(0xffffffff8ee8bbed, float:-5.737338E-30)
            r15.startReplaceGroup(r1)
            java.lang.Object r1 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r16 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r16.getEmpty()
            if (r1 != r9) goto L17b
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r6, r3, r6)
            r15.updateRememberedValue(r1)
        L17b:
            r9 = r1
            androidx.compose.runtime.MutableState r9 = (androidx.compose.runtime.MutableState) r9
            r15.endReplaceGroup()
            r1 = -1897348303(0xffffffff8ee8c331, float:-5.7380378E-30)
            r15.startReplaceGroup(r1)
            java.lang.Object r1 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r16 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r16.getEmpty()
            if (r1 != r3) goto L19f
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r3 = 2
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r6, r3, r6)
            r15.updateRememberedValue(r1)
        L19f:
            r3 = r1
            androidx.compose.runtime.MutableState r3 = (androidx.compose.runtime.MutableState) r3
            r15.endReplaceGroup()
            r1 = -1897346074(0xffffffff8ee8cbe6, float:-5.7388763E-30)
            r15.startReplaceGroup(r1)
            java.lang.Object r1 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r16 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r16.getEmpty()
            if (r1 != r6) goto L1c5
            r6 = 0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r6)
            r6 = 2
            r12 = 0
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r12, r6, r12)
            r15.updateRememberedValue(r1)
        L1c5:
            r12 = r1
            androidx.compose.runtime.MutableState r12 = (androidx.compose.runtime.MutableState) r12
            r15.endReplaceGroup()
            r1 = -1897344445(0xffffffff8ee8d243, float:-5.739489E-30)
            r15.startReplaceGroup(r1)
            java.lang.Object r1 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r1 != r6) goto L1e8
            r1 = 0
            r6 = 2
            androidx.compose.runtime.MutableState r5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r1, r6, r1)
            r15.updateRememberedValue(r5)
            r1 = r5
            goto L1ea
        L1e8:
            r20 = r1
        L1ea:
            r16 = r1
            androidx.compose.runtime.MutableState r16 = (androidx.compose.runtime.MutableState) r16
            r15.endReplaceGroup()
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r5 = -1897342517(0xffffffff8ee8d9cb, float:-5.7402143E-30)
            r15.startReplaceGroup(r5)
            boolean r5 = r15.changedInstance(r0)
            java.lang.Object r6 = r15.rememberedValue()
            if (r5 != 0) goto L20b
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L217
        L20b:
            com.nexvo.mods.MainActivityKt$DashboardScreen$1$1 r5 = new com.nexvo.mods.MainActivityKt$DashboardScreen$1$1
            r6 = 0
            r5.<init>(r0, r2, r6)
            r6 = r5
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r15.updateRememberedValue(r6)
        L217:
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r15.endReplaceGroup()
            r5 = 6
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r1, r6, r15, r5)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1 = -1897337838(0xffffffff8ee8ec12, float:-5.7419743E-30)
            r15.startReplaceGroup(r1)
            java.lang.Object r1 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r1 != r6) goto L23f
            com.nexvo.mods.MainActivityKt$DashboardScreen$2$1 r1 = new com.nexvo.mods.MainActivityKt$DashboardScreen$2$1
            r6 = 0
            r1.<init>(r8, r9, r3, r6)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r15.updateRememberedValue(r1)
        L23f:
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r15.endReplaceGroup()
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r0, r1, r15, r5)
            com.nexvo.mods.MainActivityKt$DashboardScreen$3 r6 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3
            r0 = r6
            r1 = r11
            r17 = r3
            r3 = r18
            r13 = r5
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r7
            r7 = r10
            r10 = r8
            r8 = r16
            r16 = r9
            r9 = r12
            r13 = r10
            r10 = r16
            r14 = r11
            r11 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r0 = 54
            r1 = 649014610(0x26af2d52, float:1.2155348E-15)
            r2 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r2, r13, r15, r0)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = 6
            NexvoBackground(r0, r15, r1)
            boolean r0 = DashboardScreen$lambda$68(r12)
            if (r0 == 0) goto L2c7
            java.util.List r0 = DashboardScreen$lambda$65(r17)
            r1 = -1897025924(0xffffffff8eedae7c, float:-5.8593033E-30)
            r15.startReplaceGroup(r1)
            java.lang.Object r1 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r1 != r2) goto L298
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda16 r1 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda16
            r1.<init>(r12)
            r15.updateRememberedValue(r1)
        L298:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r15.endReplaceGroup()
            r2 = -1897024336(0xffffffff8eedb4b0, float:-5.8599007E-30)
            r15.startReplaceGroup(r2)
            boolean r2 = r15.changedInstance(r14)
            java.lang.Object r3 = r15.rememberedValue()
            if (r2 != 0) goto L2b5
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L2bd
        L2b5:
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda17 r3 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda17
            r3.<init>(r14)
            r15.updateRememberedValue(r3)
        L2bd:
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r15.endReplaceGroup()
            r2 = 48
            TerminalDialog(r0, r1, r3, r15, r2)
        L2c7:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L2d0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2d0:
            androidx.compose.runtime.ScopeUpdateScope r0 = r15.endRestartGroup()
            if (r0 == 0) goto L2e4
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda18 r1 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda18
            r2 = r18
            r3 = r19
            r4 = r21
            r1.<init>(r2, r3, r4)
            r0.updateScope(r1)
        L2e4:
            return
    }

    private static final java.lang.String DashboardScreen$lambda$47(androidx.compose.runtime.MutableState<java.lang.String> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    private static final void DashboardScreen$lambda$48(androidx.compose.runtime.MutableState<java.lang.String> r0, java.lang.String r1) {
            r0.setValue(r1)
            return
    }

    private static final java.lang.String DashboardScreen$lambda$50(androidx.compose.runtime.MutableState<java.lang.String> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    private static final void DashboardScreen$lambda$51(androidx.compose.runtime.MutableState<java.lang.String> r0, java.lang.String r1) {
            r0.setValue(r1)
            return
    }

    private static final int DashboardScreen$lambda$53(androidx.compose.runtime.MutableState<java.lang.Integer> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            return r0
    }

    private static final void DashboardScreen$lambda$54(androidx.compose.runtime.MutableState<java.lang.Integer> r0, int r1) {
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.setValue(r1)
            return
    }

    private static final boolean DashboardScreen$lambda$56(androidx.compose.runtime.MutableState<java.lang.Boolean> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private static final void DashboardScreen$lambda$57(androidx.compose.runtime.MutableState<java.lang.Boolean> r0, boolean r1) {
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    private static final boolean DashboardScreen$lambda$59(androidx.compose.runtime.MutableState<java.lang.Boolean> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private static final void DashboardScreen$lambda$60(androidx.compose.runtime.MutableState<java.lang.Boolean> r0, boolean r1) {
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    private static final org.json.JSONObject DashboardScreen$lambda$62(androidx.compose.runtime.MutableState<org.json.JSONObject> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            return r0
    }

    private static final void DashboardScreen$lambda$63(androidx.compose.runtime.MutableState<org.json.JSONObject> r0, org.json.JSONObject r1) {
            r0.setValue(r1)
            return
    }

    private static final java.util.List<java.lang.String> DashboardScreen$lambda$65(androidx.compose.runtime.MutableState<java.util.List<java.lang.String>> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    private static final void DashboardScreen$lambda$66(androidx.compose.runtime.MutableState<java.util.List<java.lang.String>> r0, java.util.List<java.lang.String> r1) {
            r0.setValue(r1)
            return
    }

    private static final boolean DashboardScreen$lambda$68(androidx.compose.runtime.MutableState<java.lang.Boolean> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private static final void DashboardScreen$lambda$69(androidx.compose.runtime.MutableState<java.lang.Boolean> r0, boolean r1) {
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    private static final java.lang.String DashboardScreen$lambda$71(androidx.compose.runtime.MutableState<java.lang.String> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    private static final void DashboardScreen$lambda$72(androidx.compose.runtime.MutableState<java.lang.String> r0, java.lang.String r1) {
            r0.setValue(r1)
            return
    }

    private static final kotlin.Unit DashboardScreen$lambda$76$lambda$75(androidx.compose.runtime.MutableState r1) {
            r0 = 0
            DashboardScreen$lambda$69(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    private static final kotlin.Unit DashboardScreen$lambda$78$lambda$77(kotlinx.coroutines.CoroutineScope r8) {
            com.nexvo.mods.MainActivityKt$DashboardScreen$5$1$1 r0 = new com.nexvo.mods.MainActivityKt$DashboardScreen$5$1$1
            r1 = 0
            r0.<init>(r1)
            r5 = r0
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            r2 = r8
            kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    private static final kotlin.Unit DashboardScreen$lambda$79(android.content.SharedPreferences r0, kotlin.jvm.functions.Function0 r1, int r2, androidx.compose.runtime.Composer r3, int r4) {
            r2 = r2 | 1
            int r2 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r2)
            DashboardScreen(r0, r1, r3, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    public static final void ExpiredScreen(kotlin.jvm.functions.Function0<kotlin.Unit> r7, androidx.compose.runtime.Composer r8, int r9) {
            java.lang.String r0 = "onRecover"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = 950548325(0x38a83765, float:8.021182E-5)
            androidx.compose.runtime.Composer r8 = r8.startRestartGroup(r0)
            r1 = r9 & 6
            r2 = 2
            if (r1 != 0) goto L1c
            boolean r1 = r8.changedInstance(r7)
            if (r1 == 0) goto L19
            r1 = 4
            goto L1a
        L19:
            r1 = r2
        L1a:
            r1 = r1 | r9
            goto L1d
        L1c:
            r1 = r9
        L1d:
            r3 = r1 & 3
            if (r3 != r2) goto L2d
            boolean r3 = r8.getSkipping()
            if (r3 != 0) goto L28
            goto L2d
        L28:
            r8.skipToGroupEnd()
            goto Lf8
        L2d:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L39
            r3 = -1
            java.lang.String r4 = "com.nexvo.mods.ExpiredScreen (MainActivity.kt:881)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r4)
        L39:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r3)
            java.lang.Object r0 = r8.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            android.content.Context r0 = (android.content.Context) r0
            r1 = 1476250871(0x57fdccf7, float:5.5811352E14)
            r8.startReplaceGroup(r1)
            java.lang.Object r1 = r8.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            r4 = 0
            if (r1 != r3) goto L6f
            r1 = 0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r4, r2, r4)
            r8.updateRememberedValue(r1)
        L6f:
            androidx.compose.runtime.MutableState r1 = (androidx.compose.runtime.MutableState) r1
            r8.endReplaceGroup()
            r2 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r3 = "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r2, r3)
            r2 = -954367824(0xffffffffc71d80b0, float:-40320.688)
            java.lang.String r3 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r2, r3)
            java.lang.Object r2 = r8.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r2 != r3) goto La1
            kotlin.coroutines.EmptyCoroutineContext r2 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            kotlinx.coroutines.CoroutineScope r2 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r2, r8)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r3 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r3.<init>(r2)
            r8.updateRememberedValue(r3)
            r2 = r3
        La1:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r2 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            kotlinx.coroutines.CoroutineScope r2 = r2.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            r5 = 1476254220(0x57fdda0c, float:5.582259E14)
            r8.startReplaceGroup(r5)
            boolean r5 = r8.changedInstance(r0)
            java.lang.Object r6 = r8.rememberedValue()
            if (r5 != 0) goto Lc7
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto Ld2
        Lc7:
            com.nexvo.mods.MainActivityKt$ExpiredScreen$1$1 r5 = new com.nexvo.mods.MainActivityKt$ExpiredScreen$1$1
            r5.<init>(r0, r1, r4)
            r6 = r5
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r8.updateRememberedValue(r6)
        Ld2:
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r8.endReplaceGroup()
            r1 = 6
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r3, r6, r8, r1)
            com.nexvo.mods.MainActivityKt$ExpiredScreen$2 r3 = new com.nexvo.mods.MainActivityKt$ExpiredScreen$2
            r3.<init>(r0, r2, r7)
            r0 = 54
            r2 = 1631215176(0x613a5e48, float:2.14868E20)
            r4 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r4, r3, r8, r0)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            NexvoBackground(r0, r8, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lf8:
            androidx.compose.runtime.ScopeUpdateScope r8 = r8.endRestartGroup()
            if (r8 == 0) goto L106
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda19 r0 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda19
            r0.<init>(r7, r9)
            r8.updateScope(r0)
        L106:
            return
    }

    private static final void ExpiredScreen$lambda$100(androidx.compose.runtime.MutableState<java.lang.Boolean> r0, boolean r1) {
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    private static final kotlin.Unit ExpiredScreen$lambda$102(kotlin.jvm.functions.Function0 r0, int r1, androidx.compose.runtime.Composer r2, int r3) {
            r1 = r1 | 1
            int r1 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r1)
            ExpiredScreen(r0, r2, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    private static final boolean ExpiredScreen$lambda$99(androidx.compose.runtime.MutableState<java.lang.Boolean> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public static final void NexvoBackground(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r17, androidx.compose.runtime.Composer r18, int r19) {
            r0 = r17
            r1 = r19
            java.lang.String r2 = "content"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            r2 = -280538885(0xffffffffef4750fb, float:-6.1685416E28)
            r3 = r18
            androidx.compose.runtime.Composer r3 = r3.startRestartGroup(r2)
            r4 = r1 & 6
            r5 = 2
            if (r4 != 0) goto L22
            boolean r4 = r3.changedInstance(r0)
            if (r4 == 0) goto L1f
            r4 = 4
            goto L20
        L1f:
            r4 = r5
        L20:
            r4 = r4 | r1
            goto L23
        L22:
            r4 = r1
        L23:
            r6 = r4 & 3
            if (r6 != r5) goto L33
            boolean r6 = r3.getSkipping()
            if (r6 != 0) goto L2e
            goto L33
        L2e:
            r3.skipToGroupEnd()
            goto L168
        L33:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L3f
            r6 = -1
            java.lang.String r7 = "com.nexvo.mods.NexvoBackground (MainActivity.kt:133)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r6, r7)
        L3f:
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r6 = 0
            r7 = 0
            r8 = 1
            androidx.compose.ui.Modifier r9 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r2, r7, r8, r6)
            androidx.compose.ui.graphics.Brush$Companion r10 = androidx.compose.ui.graphics.Brush.Companion
            r2 = 3
            kotlin.Pair[] r11 = new kotlin.Pair[r2]
            java.lang.Float r2 = java.lang.Float.valueOf(r7)
            r6 = 4278652959(0xff07101f, double:2.1139354375E-314)
            long r6 = androidx.compose.ui.graphics.ColorKt.Color(r6)
            androidx.compose.ui.graphics.Color r6 = androidx.compose.ui.graphics.Color.m3830boximpl(r6)
            kotlin.Pair r2 = kotlin.TuplesKt.to(r2, r6)
            r6 = 0
            r11[r6] = r2
            r2 = 1055286886(0x3ee66666, float:0.45)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r12 = 4278520340(0xff050a14, double:2.113869915E-314)
            long r12 = androidx.compose.ui.graphics.ColorKt.Color(r12)
            androidx.compose.ui.graphics.Color r7 = androidx.compose.ui.graphics.Color.m3830boximpl(r12)
            kotlin.Pair r2 = kotlin.TuplesKt.to(r2, r7)
            r11[r8] = r2
            r2 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            long r7 = com.nexvo.mods.MainActivityKt.Bg
            androidx.compose.ui.graphics.Color r7 = androidx.compose.ui.graphics.Color.m3830boximpl(r7)
            kotlin.Pair r2 = kotlin.TuplesKt.to(r2, r7)
            r11[r5] = r2
            r15 = 14
            r16 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            androidx.compose.ui.graphics.Brush r10 = androidx.compose.ui.graphics.Brush.Companion.m3798verticalGradient8A3gB4$default(r10, r11, r12, r13, r14, r15, r16)
            r13 = 6
            r14 = 0
            r11 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.BackgroundKt.background$default(r9, r10, r11, r12, r13, r14)
            r5 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r7 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r5, r7)
            androidx.compose.ui.Alignment$Companion r5 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r5 = r5.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r5 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r5, r6)
            r7 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r8 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r7, r8)
            int r6 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r3, r6)
            androidx.compose.runtime.CompositionLocalMap r7 = r3.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r3, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r8 = r8.getConstructor()
            r9 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r10 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r9, r10)
            androidx.compose.runtime.Applier r9 = r3.getApplier()
            boolean r9 = r9 instanceof androidx.compose.runtime.Applier
            if (r9 != 0) goto Le4
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        Le4:
            r3.startReusableNode()
            boolean r9 = r3.getInserting()
            if (r9 == 0) goto Lf1
            r3.createNode(r8)
            goto Lf4
        Lf1:
            r3.useNode()
        Lf4:
            androidx.compose.runtime.Composer r8 = androidx.compose.runtime.Updater.m3333constructorimpl(r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r5, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r7, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetCompositeKeyHash()
            boolean r7 = r8.getInserting()
            if (r7 != 0) goto L124
            java.lang.Object r7 = r8.rememberedValue()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r6)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r9)
            if (r7 != 0) goto L132
        L124:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            r8.updateRememberedValue(r7)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r8.apply(r6, r5)
        L132:
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r2, r5)
            r2 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r5 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r2, r5)
            androidx.compose.foundation.layout.BoxScopeInstance r2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r2 = (androidx.compose.foundation.layout.BoxScope) r2
            r2 = r4 & 14
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.invoke(r3, r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r3.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L168
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L168:
            androidx.compose.runtime.ScopeUpdateScope r2 = r3.endRestartGroup()
            if (r2 == 0) goto L176
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda20 r3 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda20
            r3.<init>(r0, r1)
            r2.updateScope(r3)
        L176:
            return
    }

    private static final kotlin.Unit NexvoBackground$lambda$2(kotlin.jvm.functions.Function2 r0, int r1, androidx.compose.runtime.Composer r2, int r3) {
            r1 = r1 | 1
            int r1 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r1)
            NexvoBackground(r0, r2, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    public static final void NexvoButton(java.lang.String r31, androidx.compose.ui.Modifier r32, boolean r33, androidx.compose.ui.graphics.Brush r34, kotlin.jvm.functions.Function0<kotlin.Unit> r35, androidx.compose.runtime.Composer r36, int r37, int r38) {
            r2 = r31
            r3 = r35
            r0 = r37
            java.lang.String r1 = "text"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            java.lang.String r1 = "onClick"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            r1 = 1298671706(0x4d68285a, float:2.4343491E8)
            r4 = r36
            androidx.compose.runtime.Composer r15 = r4.startRestartGroup(r1)
            r4 = r38 & 1
            r5 = 2
            if (r4 == 0) goto L21
            r4 = r0 | 6
            goto L31
        L21:
            r4 = r0 & 6
            if (r4 != 0) goto L30
            boolean r4 = r15.changed(r2)
            if (r4 == 0) goto L2d
            r4 = 4
            goto L2e
        L2d:
            r4 = r5
        L2e:
            r4 = r4 | r0
            goto L31
        L30:
            r4 = r0
        L31:
            r6 = r38 & 2
            if (r6 == 0) goto L38
            r4 = r4 | 48
            goto L4b
        L38:
            r7 = r0 & 48
            if (r7 != 0) goto L4b
            r7 = r32
            boolean r8 = r15.changed(r7)
            if (r8 == 0) goto L47
            r8 = 32
            goto L49
        L47:
            r8 = 16
        L49:
            r4 = r4 | r8
            goto L4d
        L4b:
            r7 = r32
        L4d:
            r8 = r38 & 4
            if (r8 == 0) goto L54
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L67
        L54:
            r9 = r0 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L67
            r9 = r33
            boolean r10 = r15.changed(r9)
            if (r10 == 0) goto L63
            r10 = 256(0x100, float:3.59E-43)
            goto L65
        L63:
            r10 = 128(0x80, float:1.8E-43)
        L65:
            r4 = r4 | r10
            goto L69
        L67:
            r9 = r33
        L69:
            r10 = r38 & 8
            if (r10 == 0) goto L70
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L83
        L70:
            r11 = r0 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L83
            r11 = r34
            boolean r12 = r15.changed(r11)
            if (r12 == 0) goto L7f
            r12 = 2048(0x800, float:2.87E-42)
            goto L81
        L7f:
            r12 = 1024(0x400, float:1.435E-42)
        L81:
            r4 = r4 | r12
            goto L85
        L83:
            r11 = r34
        L85:
            r12 = r38 & 16
            r13 = 16384(0x4000, float:2.2959E-41)
            if (r12 == 0) goto L8e
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L9d
        L8e:
            r12 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L9d
            boolean r12 = r15.changedInstance(r3)
            if (r12 == 0) goto L9a
            r12 = r13
            goto L9c
        L9a:
            r12 = 8192(0x2000, float:1.148E-41)
        L9c:
            r4 = r4 | r12
        L9d:
            r14 = r4
            r4 = r14 & 9363(0x2493, float:1.312E-41)
            r12 = 9362(0x2492, float:1.3119E-41)
            if (r4 != r12) goto Lb5
            boolean r4 = r15.getSkipping()
            if (r4 != 0) goto Lab
            goto Lb5
        Lab:
            r15.skipToGroupEnd()
            r2 = r7
            r3 = r9
            r4 = r11
            r30 = r15
            goto L2b1
        Lb5:
            if (r6 == 0) goto Lbd
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            r6 = r4
            goto Lbe
        Lbd:
            r6 = r7
        Lbe:
            r12 = 1
            if (r8 == 0) goto Lc4
            r25 = r12
            goto Lc6
        Lc4:
            r25 = r9
        Lc6:
            r4 = 0
            if (r10 == 0) goto Lf2
            androidx.compose.ui.graphics.Brush$Companion r16 = androidx.compose.ui.graphics.Brush.Companion
            androidx.compose.ui.graphics.Color[] r7 = new androidx.compose.ui.graphics.Color[r5]
            long r8 = com.nexvo.mods.MainActivityKt.CyanC
            androidx.compose.ui.graphics.Color r8 = androidx.compose.ui.graphics.Color.m3830boximpl(r8)
            r7[r4] = r8
            long r8 = com.nexvo.mods.MainActivityKt.VioletC
            androidx.compose.ui.graphics.Color r8 = androidx.compose.ui.graphics.Color.m3830boximpl(r8)
            r7[r12] = r8
            java.util.List r17 = kotlin.collections.CollectionsKt.listOf(r7)
            r21 = 14
            r22 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            androidx.compose.ui.graphics.Brush r7 = androidx.compose.ui.graphics.Brush.Companion.m3789horizontalGradient8A3gB4$default(r16, r17, r18, r19, r20, r21, r22)
            r26 = r7
            goto Lf4
        Lf2:
            r26 = r11
        Lf4:
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L100
            r7 = -1
            java.lang.String r8 = "com.nexvo.mods.NexvoButton (MainActivity.kt:789)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r7, r8)
        L100:
            r1 = 14
            float r7 = (float) r1
            float r7 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r7)
            androidx.compose.foundation.shape.RoundedCornerShape r7 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(r7)
            androidx.compose.ui.graphics.Shape r7 = (androidx.compose.ui.graphics.Shape) r7
            androidx.compose.ui.Modifier r16 = androidx.compose.ui.draw.ClipKt.clip(r6, r7)
            if (r25 == 0) goto L116
            r17 = r26
            goto L147
        L116:
            androidx.compose.ui.graphics.Brush$Companion r17 = androidx.compose.ui.graphics.Brush.Companion
            androidx.compose.ui.graphics.Color[] r5 = new androidx.compose.ui.graphics.Color[r5]
            r7 = 4280562247(0xff243247, double:2.114878751E-314)
            long r9 = androidx.compose.ui.graphics.ColorKt.Color(r7)
            androidx.compose.ui.graphics.Color r9 = androidx.compose.ui.graphics.Color.m3830boximpl(r9)
            r5[r4] = r9
            long r7 = androidx.compose.ui.graphics.ColorKt.Color(r7)
            androidx.compose.ui.graphics.Color r7 = androidx.compose.ui.graphics.Color.m3830boximpl(r7)
            r5[r12] = r7
            java.util.List r18 = kotlin.collections.CollectionsKt.listOf(r5)
            r22 = 14
            r23 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            androidx.compose.ui.graphics.Brush r5 = androidx.compose.ui.graphics.Brush.Companion.m3789horizontalGradient8A3gB4$default(r17, r18, r19, r20, r21, r22, r23)
            r17 = r5
        L147:
            r20 = 6
            r21 = 0
            r18 = 0
            r19 = 0
            androidx.compose.ui.Modifier r16 = androidx.compose.foundation.BackgroundKt.background$default(r16, r17, r18, r19, r20, r21)
            r5 = 909009501(0x362e625d, float:2.5985275E-6)
            r15.startReplaceGroup(r5)
            r5 = 57344(0xe000, float:8.0356E-41)
            r5 = r5 & r14
            if (r5 != r13) goto L161
            r5 = r12
            goto L162
        L161:
            r5 = r4
        L162:
            java.lang.Object r7 = r15.rememberedValue()
            if (r5 != 0) goto L170
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r7 != r5) goto L178
        L170:
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda22 r7 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda22
            r7.<init>(r3)
            r15.updateRememberedValue(r7)
        L178:
            r20 = r7
            kotlin.jvm.functions.Function0 r20 = (kotlin.jvm.functions.Function0) r20
            r15.endReplaceGroup()
            r21 = 6
            r22 = 0
            r18 = 0
            r19 = 0
            r17 = r25
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.ClickableKt.m269clickableXHw0xAI$default(r16, r17, r18, r19, r20, r21, r22)
            r7 = 15
            float r7 = (float) r7
            float r7 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r7)
            r8 = 12
            float r8 = (float) r8
            float r8 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r8)
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.layout.PaddingKt.m682paddingVpY3zN4(r5, r8, r7)
            androidx.compose.ui.Alignment$Companion r7 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r7 = r7.getCenter()
            r8 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r9 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r8, r9)
            androidx.compose.ui.layout.MeasurePolicy r7 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r7, r4)
            r8 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r9 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r8, r9)
            int r4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r15, r4)
            androidx.compose.runtime.CompositionLocalMap r8 = r15.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r15, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r9 = r9.getConstructor()
            r10 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r11 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r10, r11)
            androidx.compose.runtime.Applier r10 = r15.getApplier()
            boolean r10 = r10 instanceof androidx.compose.runtime.Applier
            if (r10 != 0) goto L1de
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L1de:
            r15.startReusableNode()
            boolean r10 = r15.getInserting()
            if (r10 == 0) goto L1eb
            r15.createNode(r9)
            goto L1ee
        L1eb:
            r15.useNode()
        L1ee:
            androidx.compose.runtime.Composer r9 = androidx.compose.runtime.Updater.m3333constructorimpl(r15)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r7, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r8, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetCompositeKeyHash()
            boolean r8 = r9.getInserting()
            if (r8 != 0) goto L21e
            java.lang.Object r8 = r9.rememberedValue()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r4)
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r10)
            if (r8 != 0) goto L22c
        L21e:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
            r9.updateRememberedValue(r8)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r9.apply(r4, r7)
        L22c:
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r5, r4)
            r4 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r5 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r4, r5)
            androidx.compose.foundation.layout.BoxScopeInstance r4 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r4 = (androidx.compose.foundation.layout.BoxScope) r4
            if (r25 == 0) goto L24d
            r4 = 4278325786(0xff02121a, double:2.1137737926E-314)
            long r4 = androidx.compose.ui.graphics.ColorKt.Color(r4)
            goto L24f
        L24d:
            long r4 = com.nexvo.mods.MainActivityKt.MutC
        L24f:
            r27 = r4
            androidx.compose.ui.text.font.FontWeight$Companion r4 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r7 = r4.getExtraBold()
            long r4 = androidx.compose.ui.unit.TextUnitKt.getSp(r1)
            long r9 = androidx.compose.ui.unit.TextUnitKt.getSp(r12)
            androidx.compose.ui.text.style.TextAlign$Companion r8 = androidx.compose.ui.text.style.TextAlign.Companion
            int r8 = r8.m6188getCentere0LSkKk()
            androidx.compose.ui.text.style.TextAlign r12 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r8)
            r8 = 12782592(0xc30c00, float:1.7912227E-38)
            r1 = r1 & r14
            r22 = r1 | r8
            r23 = 0
            r24 = 130386(0x1fd52, float:1.8271E-40)
            r1 = 0
            r8 = 0
            r29 = r6
            r6 = r8
            r11 = 0
            r13 = 0
            r16 = 0
            r30 = r15
            r15 = r16
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r0 = r31
            r2 = r27
            r21 = r30
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r30)
            r30.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r30)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r30)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r30)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L2ab
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2ab:
            r3 = r25
            r4 = r26
            r2 = r29
        L2b1:
            androidx.compose.runtime.ScopeUpdateScope r8 = r30.endRestartGroup()
            if (r8 == 0) goto L2c8
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda24 r9 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda24
            r0 = r9
            r1 = r31
            r5 = r35
            r6 = r37
            r7 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.updateScope(r9)
        L2c8:
            return
    }

    private static final kotlin.Unit NexvoButton$lambda$89$lambda$88(kotlin.jvm.functions.Function0 r0) {
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    private static final kotlin.Unit NexvoButton$lambda$91(java.lang.String r9, androidx.compose.ui.Modifier r10, boolean r11, androidx.compose.ui.graphics.Brush r12, kotlin.jvm.functions.Function0 r13, int r14, int r15, androidx.compose.runtime.Composer r16, int r17) {
            r0 = r14 | 1
            int r7 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r0)
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r16
            r8 = r15
            NexvoButton(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    public static final void NexvoRoot(androidx.compose.runtime.Composer r9, int r10) {
            r0 = 2097801822(0x7d09ea5e, float:1.1457571E37)
            androidx.compose.runtime.Composer r9 = r9.startRestartGroup(r0)
            if (r10 != 0) goto L15
            boolean r1 = r9.getSkipping()
            if (r1 != 0) goto L10
            goto L15
        L10:
            r9.skipToGroupEnd()
            goto L209
        L15:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L21
            r1 = -1
            java.lang.String r2 = "com.nexvo.mods.NexvoRoot (MainActivity.kt:163)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r1, r2)
        L21:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r2 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r1, r2)
            java.lang.Object r0 = r9.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            android.content.Context r0 = (android.content.Context) r0
            r1 = -288394870(0xffffffffeecf718a, float:-3.2100329E28)
            r9.startReplaceGroup(r1)
            java.lang.Object r1 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            r3 = 0
            if (r1 != r2) goto L54
            java.lang.String r1 = "nexvo_prefs"
            android.content.SharedPreferences r1 = r0.getSharedPreferences(r1, r3)
            r9.updateRememberedValue(r1)
        L54:
            android.content.SharedPreferences r1 = (android.content.SharedPreferences) r1
            r9.endReplaceGroup()
            r2 = -288391926(0xffffffffeecf7d0a, float:-3.210728E28)
            r9.startReplaceGroup(r2)
            java.lang.Object r2 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            r5 = 0
            if (r2 != r4) goto L76
            com.nexvo.mods.Screen r2 = com.nexvo.mods.Screen.SPLASH
            r4 = 2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r5, r4, r5)
            r9.updateRememberedValue(r2)
        L76:
            androidx.compose.runtime.MutableState r2 = (androidx.compose.runtime.MutableState) r2
            r9.endReplaceGroup()
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            r6 = -288388498(0xffffffffeecf8a6e, float:-3.2115374E28)
            r9.startReplaceGroup(r6)
            boolean r6 = r9.changedInstance(r0)
            boolean r7 = r9.changedInstance(r1)
            r6 = r6 | r7
            java.lang.Object r7 = r9.rememberedValue()
            if (r6 != 0) goto L9a
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r7 != r6) goto La5
        L9a:
            com.nexvo.mods.MainActivityKt$NexvoRoot$1$1 r6 = new com.nexvo.mods.MainActivityKt$NexvoRoot$1$1
            r6.<init>(r0, r1, r2, r5)
            r7 = r6
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r9.updateRememberedValue(r7)
        La5:
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r9.endReplaceGroup()
            r6 = 6
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r4, r7, r9, r6)
            com.nexvo.mods.AppState r4 = com.nexvo.mods.AppState.INSTANCE
            boolean r4 = r4.getExpired()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r7 = -288348039(0xffffffffeed02879, float:-3.2210905E28)
            r9.startReplaceGroup(r7)
            java.lang.Object r7 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r7 != r8) goto Ld4
            com.nexvo.mods.MainActivityKt$NexvoRoot$2$1 r7 = new com.nexvo.mods.MainActivityKt$NexvoRoot$2$1
            r7.<init>(r2, r5)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r9.updateRememberedValue(r7)
        Ld4:
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r9.endReplaceGroup()
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r4, r7, r9, r3)
            com.nexvo.mods.Screen r4 = NexvoRoot$lambda$5(r2)
            int[] r5 = com.nexvo.mods.MainActivityKt.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r5[r4]
            switch(r4) {
                case 1: goto L1f4;
                case 2: goto L1c2;
                case 3: goto L190;
                case 4: goto L159;
                case 5: goto L127;
                case 6: goto Lfa;
                default: goto Leb;
            }
        Leb:
            r10 = -288344311(0xffffffffeed03709, float:-3.2219708E28)
            r9.startReplaceGroup(r10)
            r9.endReplaceGroup()
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        Lfa:
            r0 = -288323361(0xffffffffeed088df, float:-3.2269175E28)
            r9.startReplaceGroup(r0)
            r0 = -288322556(0xffffffffeed08c04, float:-3.2271075E28)
            r9.startReplaceGroup(r0)
            java.lang.Object r0 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L11a
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda2 r0 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda2
            r0.<init>(r2)
            r9.updateRememberedValue(r0)
        L11a:
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r9.endReplaceGroup()
            ExpiredScreen(r0, r9, r6)
            r9.endReplaceGroup()
            goto L200
        L127:
            r0 = -288326273(0xffffffffeed07d7f, float:-3.2262299E28)
            r9.startReplaceGroup(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0 = -288325189(0xffffffffeed081bb, float:-3.2264858E28)
            r9.startReplaceGroup(r0)
            java.lang.Object r0 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r0 != r3) goto L14a
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda1 r0 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda1
            r0.<init>(r2)
            r9.updateRememberedValue(r0)
        L14a:
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r9.endReplaceGroup()
            r2 = 48
            DashboardScreen(r1, r0, r9, r2)
            r9.endReplaceGroup()
            goto L200
        L159:
            r4 = -288332250(0xffffffffeed06626, float:-3.2248186E28)
            r9.startReplaceGroup(r4)
            r4 = -288331600(0xffffffffeed068b0, float:-3.224972E28)
            r9.startReplaceGroup(r4)
            boolean r4 = r9.changedInstance(r1)
            boolean r5 = r9.changedInstance(r0)
            r4 = r4 | r5
            java.lang.Object r5 = r9.rememberedValue()
            if (r4 != 0) goto L17c
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r5 != r4) goto L184
        L17c:
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda30 r5 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda30
            r5.<init>(r1, r0, r2)
            r9.updateRememberedValue(r5)
        L184:
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r9.endReplaceGroup()
            PermsScreen(r5, r9, r3)
            r9.endReplaceGroup()
            goto L200
        L190:
            r0 = -288337277(0xffffffffeed05283, float:-3.2236316E28)
            r9.startReplaceGroup(r0)
            r0 = -288336565(0xffffffffeed0554b, float:-3.2237997E28)
            r9.startReplaceGroup(r0)
            boolean r0 = r9.changedInstance(r1)
            java.lang.Object r4 = r9.rememberedValue()
            if (r0 != 0) goto L1ae
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r4 != r0) goto L1b6
        L1ae:
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda29 r4 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda29
            r4.<init>(r1, r2)
            r9.updateRememberedValue(r4)
        L1b6:
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r9.endReplaceGroup()
            WelcomeScreen(r4, r9, r3)
            r9.endReplaceGroup()
            goto L200
        L1c2:
            r0 = -288342364(0xffffffffeed03ea4, float:-3.2224305E28)
            r9.startReplaceGroup(r0)
            r0 = -288341683(0xffffffffeed0414d, float:-3.2225913E28)
            r9.startReplaceGroup(r0)
            boolean r0 = r9.changedInstance(r1)
            java.lang.Object r4 = r9.rememberedValue()
            if (r0 != 0) goto L1e0
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r4 != r0) goto L1e8
        L1e0:
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda28 r4 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda28
            r4.<init>(r1, r2)
            r9.updateRememberedValue(r4)
        L1e8:
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r9.endReplaceGroup()
            VerifyScreen(r4, r9, r3)
            r9.endReplaceGroup()
            goto L200
        L1f4:
            r0 = -288343762(0xffffffffeed0392e, float:-3.2221004E28)
            r9.startReplaceGroup(r0)
            SplashScreen(r9, r3)
            r9.endReplaceGroup()
        L200:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L209
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L209:
            androidx.compose.runtime.ScopeUpdateScope r9 = r9.endRestartGroup()
            if (r9 == 0) goto L217
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda3 r0 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda3
            r0.<init>(r10)
            r9.updateScope(r0)
        L217:
            return
    }

    private static final kotlin.Unit NexvoRoot$lambda$10$lambda$9(android.content.SharedPreferences r2, androidx.compose.runtime.MutableState r3) {
            android.content.SharedPreferences$Editor r2 = r2.edit()
            java.lang.String r0 = "verified"
            r1 = 1
            android.content.SharedPreferences$Editor r2 = r2.putBoolean(r0, r1)
            r2.apply()
            com.nexvo.mods.Screen r2 = com.nexvo.mods.Screen.WELCOME
            NexvoRoot$lambda$6(r3, r2)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    private static final kotlin.Unit NexvoRoot$lambda$12$lambda$11(android.content.SharedPreferences r2, androidx.compose.runtime.MutableState r3) {
            android.content.SharedPreferences$Editor r2 = r2.edit()
            java.lang.String r0 = "welcomed"
            r1 = 1
            android.content.SharedPreferences$Editor r2 = r2.putBoolean(r0, r1)
            r2.apply()
            com.nexvo.mods.Screen r2 = com.nexvo.mods.Screen.PERMS
            NexvoRoot$lambda$6(r3, r2)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    private static final kotlin.Unit NexvoRoot$lambda$14$lambda$13(android.content.SharedPreferences r2, android.content.Context r3, androidx.compose.runtime.MutableState r4) {
            android.content.SharedPreferences$Editor r2 = r2.edit()
            java.lang.String r0 = "perms_done"
            r1 = 1
            android.content.SharedPreferences$Editor r2 = r2.putBoolean(r0, r1)
            r2.apply()
            startEngineService(r3)
            com.nexvo.mods.Screen r2 = com.nexvo.mods.Screen.MAIN
            NexvoRoot$lambda$6(r4, r2)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    private static final kotlin.Unit NexvoRoot$lambda$16$lambda$15(androidx.compose.runtime.MutableState r1) {
            com.nexvo.mods.Screen r0 = com.nexvo.mods.Screen.EXPIRED
            NexvoRoot$lambda$6(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    private static final kotlin.Unit NexvoRoot$lambda$18$lambda$17(androidx.compose.runtime.MutableState r1) {
            com.nexvo.mods.Screen r0 = com.nexvo.mods.Screen.MAIN
            NexvoRoot$lambda$6(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    private static final kotlin.Unit NexvoRoot$lambda$19(int r0, androidx.compose.runtime.Composer r1, int r2) {
            r0 = r0 | 1
            int r0 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r0)
            NexvoRoot(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    private static final com.nexvo.mods.Screen NexvoRoot$lambda$5(androidx.compose.runtime.MutableState<com.nexvo.mods.Screen> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            com.nexvo.mods.Screen r0 = (com.nexvo.mods.Screen) r0
            return r0
    }

    private static final void NexvoRoot$lambda$6(androidx.compose.runtime.MutableState<com.nexvo.mods.Screen> r0, com.nexvo.mods.Screen r1) {
            r0.setValue(r1)
            return
    }

    public static final void NexvoTheme(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r85, androidx.compose.runtime.Composer r86, int r87) {
            r7 = r85
            r8 = r87
            java.lang.String r0 = "content"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = -1704003880(0xffffffff9a6ef6d8, float:-4.9416645E-23)
            r1 = r86
            androidx.compose.runtime.Composer r9 = r1.startRestartGroup(r0)
            r1 = r8 & 6
            r2 = 2
            if (r1 != 0) goto L22
            boolean r1 = r9.changedInstance(r7)
            if (r1 == 0) goto L1f
            r1 = 4
            goto L20
        L1f:
            r1 = r2
        L20:
            r1 = r1 | r8
            goto L23
        L22:
            r1 = r8
        L23:
            r3 = r1 & 3
            if (r3 != r2) goto L33
            boolean r2 = r9.getSkipping()
            if (r2 != 0) goto L2e
            goto L33
        L2e:
            r9.skipToGroupEnd()
            goto Laf
        L33:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L3f
            r2 = -1
            java.lang.String r3 = "com.nexvo.mods.NexvoTheme (MainActivity.kt:118)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L3f:
            long r10 = com.nexvo.mods.MainActivityKt.CyanC
            long r36 = com.nexvo.mods.MainActivityKt.Bg
            long r40 = com.nexvo.mods.MainActivityKt.CardBg
            r2 = 4278325786(0xff02121a, double:2.1137737926E-314)
            long r12 = androidx.compose.ui.graphics.ColorKt.Color(r2)
            long r38 = com.nexvo.mods.MainActivityKt.TxtC
            r42 = r38
            r83 = 15
            r84 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            r20 = 0
            r22 = 0
            r24 = 0
            r26 = 0
            r28 = 0
            r30 = 0
            r32 = 0
            r34 = 0
            r44 = 0
            r46 = 0
            r48 = 0
            r50 = 0
            r52 = 0
            r54 = 0
            r56 = 0
            r58 = 0
            r60 = 0
            r62 = 0
            r64 = 0
            r66 = 0
            r68 = 0
            r70 = 0
            r72 = 0
            r74 = 0
            r76 = 0
            r78 = 0
            r80 = 0
            r82 = -122884(0xfffffffffffe1ffc, float:NaN)
            androidx.compose.material3.ColorScheme r0 = androidx.compose.material3.ColorSchemeKt.m1611darkColorSchemeCXl9yA$default(r10, r12, r14, r16, r18, r20, r22, r24, r26, r28, r30, r32, r34, r36, r38, r40, r42, r44, r46, r48, r50, r52, r54, r56, r58, r60, r62, r64, r66, r68, r70, r72, r74, r76, r78, r80, r82, r83, r84)
            int r1 = r1 << 9
            r5 = r1 & 7168(0x1c00, float:1.0045E-41)
            r6 = 6
            r1 = 0
            r2 = 0
            r3 = r85
            r4 = r9
            androidx.compose.material3.MaterialThemeKt.MaterialTheme(r0, r1, r2, r3, r4, r5, r6)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Laf
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Laf:
            androidx.compose.runtime.ScopeUpdateScope r0 = r9.endRestartGroup()
            if (r0 == 0) goto Lbd
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda6 r1 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda6
            r1.<init>(r7, r8)
            r0.updateScope(r1)
        Lbd:
            return
    }

    private static final kotlin.Unit NexvoTheme$lambda$0(kotlin.jvm.functions.Function2 r0, int r1, androidx.compose.runtime.Composer r2, int r3) {
            r1 = r1 | 1
            int r1 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r1)
            NexvoTheme(r0, r2, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    public static final void PermCard(java.lang.String r27, java.lang.String r28, boolean r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, androidx.compose.runtime.Composer r31, int r32) {
            r0 = r27
            r15 = r28
            r13 = r29
            r14 = r30
            r12 = r32
            java.lang.String r1 = "title"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.String r1 = "desc"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r1)
            java.lang.String r1 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r1)
            r1 = 1163625086(0x455b827e, float:3512.1558)
            r2 = r31
            androidx.compose.runtime.Composer r11 = r2.startRestartGroup(r1)
            r2 = r12 & 6
            r3 = 2
            if (r2 != 0) goto L32
            boolean r2 = r11.changed(r0)
            if (r2 == 0) goto L2f
            r2 = 4
            goto L30
        L2f:
            r2 = r3
        L30:
            r2 = r2 | r12
            goto L33
        L32:
            r2 = r12
        L33:
            r4 = r12 & 48
            r5 = 16
            if (r4 != 0) goto L44
            boolean r4 = r11.changed(r15)
            if (r4 == 0) goto L42
            r4 = 32
            goto L43
        L42:
            r4 = r5
        L43:
            r2 = r2 | r4
        L44:
            r4 = r12 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L54
            boolean r4 = r11.changed(r13)
            if (r4 == 0) goto L51
            r4 = 256(0x100, float:3.59E-43)
            goto L53
        L51:
            r4 = 128(0x80, float:1.8E-43)
        L53:
            r2 = r2 | r4
        L54:
            r4 = r12 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L64
            boolean r4 = r11.changedInstance(r14)
            if (r4 == 0) goto L61
            r4 = 2048(0x800, float:2.87E-42)
            goto L63
        L61:
            r4 = 1024(0x400, float:1.435E-42)
        L63:
            r2 = r2 | r4
        L64:
            r9 = r2
            r2 = r9 & 1171(0x493, float:1.641E-42)
            r4 = 1170(0x492, float:1.64E-42)
            if (r2 != r4) goto L78
            boolean r2 = r11.getSkipping()
            if (r2 != 0) goto L72
            goto L78
        L72:
            r11.skipToGroupEnd()
            r8 = r11
            goto L361
        L78:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L84
            r2 = -1
            java.lang.String r4 = "com.nexvo.mods.PermCard (MainActivity.kt:475)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r9, r2, r4)
        L84:
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 0
            r4 = 0
            r6 = 1
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r1, r2, r6, r4)
            float r2 = (float) r5
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.foundation.shape.RoundedCornerShape r4 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(r4)
            androidx.compose.ui.graphics.Shape r4 = (androidx.compose.ui.graphics.Shape) r4
            androidx.compose.ui.Modifier r16 = androidx.compose.ui.draw.ClipKt.clip(r1, r4)
            androidx.compose.ui.graphics.Brush$Companion r17 = androidx.compose.ui.graphics.Brush.Companion
            androidx.compose.ui.graphics.Color[] r1 = new androidx.compose.ui.graphics.Color[r3]
            long r3 = com.nexvo.mods.MainActivityKt.CardBg2
            androidx.compose.ui.graphics.Color r3 = androidx.compose.ui.graphics.Color.m3830boximpl(r3)
            r4 = 0
            r1[r4] = r3
            long r7 = com.nexvo.mods.MainActivityKt.CardBg
            androidx.compose.ui.graphics.Color r3 = androidx.compose.ui.graphics.Color.m3830boximpl(r7)
            r1[r6] = r3
            java.util.List r18 = kotlin.collections.CollectionsKt.listOf(r1)
            r22 = 14
            r23 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            androidx.compose.ui.graphics.Brush r17 = androidx.compose.ui.graphics.Brush.Companion.m3797verticalGradient8A3gB4$default(r17, r18, r19, r20, r21, r22, r23)
            r20 = 6
            r21 = 0
            r18 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.BackgroundKt.background$default(r16, r17, r18, r19, r20, r21)
            float r3 = (float) r6
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            if (r13 == 0) goto Lea
            long r16 = com.nexvo.mods.MainActivityKt.GreenC
            r22 = 14
            r23 = 0
            r18 = 1058642330(0x3f19999a, float:0.6)
            r19 = 0
            r20 = 0
            r21 = 0
            long r5 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r16, r18, r19, r20, r21, r22, r23)
            goto Lec
        Lea:
            long r5 = com.nexvo.mods.MainActivityKt.LineC
        Lec:
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.foundation.shape.RoundedCornerShape r2 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(r2)
            androidx.compose.ui.graphics.Shape r2 = (androidx.compose.ui.graphics.Shape) r2
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.BorderKt.m247borderxT4_qwU(r1, r3, r5, r2)
            r5 = 15
            float r2 = (float) r5
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.PaddingKt.m681padding3ABfNKs(r1, r2)
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r2 = r2.getCenterVertically()
            r3 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r6 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r3, r6)
            androidx.compose.foundation.layout.Arrangement r3 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r3 = r3.getStart()
            r6 = 48
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r3, r2, r11, r6)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r6 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r3, r6)
            int r7 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r11, r4)
            androidx.compose.runtime.CompositionLocalMap r8 = r11.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r11, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r10 = r10.getConstructor()
            r5 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r5, r3)
            androidx.compose.runtime.Applier r5 = r11.getApplier()
            boolean r5 = r5 instanceof androidx.compose.runtime.Applier
            if (r5 != 0) goto L14c
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L14c:
            r11.startReusableNode()
            boolean r5 = r11.getInserting()
            if (r5 == 0) goto L159
            r11.createNode(r10)
            goto L15c
        L159:
            r11.useNode()
        L15c:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r2, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r8, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r8 = r5.getInserting()
            if (r8 != 0) goto L18c
            java.lang.Object r8 = r5.rememberedValue()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r7)
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r10)
            if (r8 != 0) goto L19a
        L18c:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            r5.updateRememberedValue(r8)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r5.apply(r7, r2)
        L19a:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r1, r2)
            r1 = -407840262(0xffffffffe7b0d9fa, float:-1.6703149E24)
            java.lang.String r2 = "C101@5126L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r2)
            androidx.compose.foundation.layout.RowScopeInstance r1 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            r18 = r1
            androidx.compose.foundation.layout.RowScope r18 = (androidx.compose.foundation.layout.RowScope) r18
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            r19 = r1
            androidx.compose.ui.Modifier r19 = (androidx.compose.ui.Modifier) r19
            r22 = 2
            r23 = 0
            r20 = 1065353216(0x3f800000, float:1.0)
            r21 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.RowScope.weight$default(r18, r19, r20, r21, r22, r23)
            r2 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r5 = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r2, r5)
            androidx.compose.foundation.layout.Arrangement r2 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r2 = r2.getTop()
            androidx.compose.ui.Alignment$Companion r5 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r5 = r5.getStart()
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r2, r5, r11, r4)
            r5 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r5, r6)
            int r4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r11, r4)
            androidx.compose.runtime.CompositionLocalMap r5 = r11.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r11, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r6 = r6.getConstructor()
            r7 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r7, r3)
            androidx.compose.runtime.Applier r3 = r11.getApplier()
            boolean r3 = r3 instanceof androidx.compose.runtime.Applier
            if (r3 != 0) goto L204
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L204:
            r11.startReusableNode()
            boolean r3 = r11.getInserting()
            if (r3 == 0) goto L211
            r11.createNode(r6)
            goto L214
        L211:
            r11.useNode()
        L214:
            androidx.compose.runtime.Composer r3 = androidx.compose.runtime.Updater.m3333constructorimpl(r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r2, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r5, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r5 = r3.getInserting()
            if (r5 != 0) goto L244
            java.lang.Object r5 = r3.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 != 0) goto L252
        L244:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r3.updateRememberedValue(r5)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.apply(r4, r2)
        L252:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r1, r2)
            r1 = -384784025(0xffffffffe910a967, float:-1.0930331E25)
            java.lang.String r2 = "C88@4444L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r2)
            androidx.compose.foundation.layout.ColumnScopeInstance r1 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r1 = (androidx.compose.foundation.layout.ColumnScope) r1
            long r2 = com.nexvo.mods.MainActivityKt.TxtC
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r7 = r1.getBold()
            r1 = 15
            long r4 = androidx.compose.ui.unit.TextUnitKt.getSp(r1)
            r1 = r9 & 14
            r6 = 200064(0x30d80, float:2.8035E-40)
            r22 = r1 | r6
            r23 = 0
            r24 = 131026(0x1ffd2, float:1.83607E-40)
            r1 = 0
            r6 = 0
            r8 = 0
            r16 = 0
            r25 = r9
            r9 = r16
            r16 = 0
            r31 = r11
            r11 = r16
            r12 = r16
            r16 = 0
            r13 = r16
            r16 = 0
            r15 = r16
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r0 = r27
            r21 = r31
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            long r2 = com.nexvo.mods.MainActivityKt.MutC
            r26 = 12
            long r4 = androidx.compose.ui.unit.TextUnitKt.getSp(r26)
            int r0 = r25 >> 3
            r0 = r0 & 14
            r0 = r0 | 3456(0xd80, float:4.843E-42)
            r22 = r0
            r24 = 131058(0x1fff2, float:1.83651E-40)
            r7 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r0 = r28
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            r31.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            if (r29 == 0) goto L317
            r0 = 831766497(0x3193bfe1, float:4.300077E-9)
            r1 = r31
            r1.startReplaceGroup(r0)
            long r4 = com.nexvo.mods.MainActivityKt.GreenC
            androidx.compose.ui.text.font.FontWeight$Companion r0 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r9 = r0.getBold()
            long r6 = androidx.compose.ui.unit.TextUnitKt.getSp(r26)
            r25 = 0
            r26 = 131026(0x1ffd2, float:1.83607E-40)
            java.lang.String r2 = "✓ DONE"
            r3 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 200070(0x30d86, float:2.80358E-40)
            r23 = r1
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r1.endReplaceGroup()
            r8 = r1
            goto L349
        L317:
            r1 = r31
            r0 = 831873447(0x319561a7, float:4.3475725E-9)
            r1.startReplaceGroup(r0)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r2 = 96
            float r2 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.m731width3ABfNKs(r0, r2)
            r0 = 57344(0xe000, float:8.0356E-41)
            int r3 = r25 << 3
            r0 = r0 & r3
            r6 = r0 | 54
            r7 = 12
            java.lang.String r0 = "ALLOW"
            r3 = 0
            r4 = 0
            r8 = r1
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = r30
            r5 = r8
            NexvoButton(r0, r1, r2, r3, r4, r5, r6, r7)
            r8.endReplaceGroup()
        L349:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r8.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L361
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L361:
            androidx.compose.runtime.ScopeUpdateScope r6 = r8.endRestartGroup()
            if (r6 == 0) goto L37a
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda5 r7 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda5
            r0 = r7
            r1 = r27
            r2 = r28
            r3 = r29
            r4 = r30
            r5 = r32
            r0.<init>(r1, r2, r3, r4, r5)
            r6.updateScope(r7)
        L37a:
            return
    }

    private static final kotlin.Unit PermCard$lambda$45(java.lang.String r6, java.lang.String r7, boolean r8, kotlin.jvm.functions.Function0 r9, int r10, androidx.compose.runtime.Composer r11, int r12) {
            r10 = r10 | 1
            int r5 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r10)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r11
            PermCard(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }

    public static final void PermsScreen(kotlin.jvm.functions.Function0<kotlin.Unit> r12, androidx.compose.runtime.Composer r13, int r14) {
            java.lang.String r0 = "onDone"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r0 = 251429703(0xefc8347, float:6.224921E-30)
            androidx.compose.runtime.Composer r13 = r13.startRestartGroup(r0)
            r1 = r14 & 6
            r2 = 2
            if (r1 != 0) goto L1c
            boolean r1 = r13.changedInstance(r12)
            if (r1 == 0) goto L19
            r1 = 4
            goto L1a
        L19:
            r1 = r2
        L1a:
            r1 = r1 | r14
            goto L1d
        L1c:
            r1 = r14
        L1d:
            r3 = r1 & 3
            if (r3 != r2) goto L2d
            boolean r3 = r13.getSkipping()
            if (r3 != 0) goto L28
            goto L2d
        L28:
            r13.skipToGroupEnd()
            goto L15c
        L2d:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L39
            r3 = -1
            java.lang.String r4 = "com.nexvo.mods.PermsScreen (MainActivity.kt:374)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r4)
        L39:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r3)
            java.lang.Object r0 = r13.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            android.content.Context r0 = (android.content.Context) r0
            r4 = 2043588934(0x79ceb146, float:1.3415109E35)
            r13.startReplaceGroup(r4)
            java.lang.Object r4 = r13.rememberedValue()
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            r6 = 0
            if (r4 != r5) goto L72
            boolean r4 = isBatteryIgnoring(r0)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r6, r2, r6)
            r13.updateRememberedValue(r4)
        L72:
            r10 = r4
            androidx.compose.runtime.MutableState r10 = (androidx.compose.runtime.MutableState) r10
            r13.endReplaceGroup()
            r4 = 2043591277(0x79ceba6d, float:1.3417429E35)
            r13.startReplaceGroup(r4)
            java.lang.Object r4 = r13.rememberedValue()
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r4 != r5) goto L99
            boolean r4 = android.provider.Settings.canDrawOverlays(r0)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r6, r2, r6)
            r13.updateRememberedValue(r4)
        L99:
            r11 = r4
            androidx.compose.runtime.MutableState r11 = (androidx.compose.runtime.MutableState) r11
            r13.endReplaceGroup()
            r4 = 2043593767(0x79cec427, float:1.3419895E35)
            r13.startReplaceGroup(r4)
            java.lang.Object r4 = r13.rememberedValue()
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r4 != r5) goto Lc0
            boolean r4 = hasNotifPermission(r0)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r6, r2, r6)
            r13.updateRememberedValue(r4)
        Lc0:
            r2 = r4
            androidx.compose.runtime.MutableState r2 = (androidx.compose.runtime.MutableState) r2
            r13.endReplaceGroup()
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r3)
            java.lang.Object r1 = r13.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.lifecycle.LifecycleOwner r1 = (androidx.lifecycle.LifecycleOwner) r1
            r3 = 2043598739(0x79ced793, float:1.3424819E35)
            r13.startReplaceGroup(r3)
            boolean r3 = r13.changedInstance(r0)
            boolean r4 = r13.changedInstance(r1)
            r3 = r3 | r4
            java.lang.Object r4 = r13.rememberedValue()
            if (r3 != 0) goto Lf5
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L103
        Lf5:
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda9 r3 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda9
            r4 = r3
            r5 = r1
            r6 = r0
            r7 = r10
            r8 = r11
            r9 = r2
            r4.<init>(r5, r6, r7, r8, r9)
            r13.updateRememberedValue(r3)
        L103:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r13.endReplaceGroup()
            r3 = 0
            androidx.compose.runtime.EffectsKt.DisposableEffect(r1, r4, r13, r3)
            androidx.activity.result.contract.ActivityResultContracts$RequestPermission r1 = new androidx.activity.result.contract.ActivityResultContracts$RequestPermission
            r1.<init>()
            androidx.activity.result.contract.ActivityResultContract r1 = (androidx.activity.result.contract.ActivityResultContract) r1
            r3 = 2043615475(0x79cf18f3, float:1.34413935E35)
            r13.startReplaceGroup(r3)
            java.lang.Object r3 = r13.rememberedValue()
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r3 != r4) goto L12d
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda10 r3 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda10
            r3.<init>(r2)
            r13.updateRememberedValue(r3)
        L12d:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r13.endReplaceGroup()
            r4 = 48
            androidx.activity.compose.ManagedActivityResultLauncher r6 = androidx.activity.compose.ActivityResultRegistryKt.rememberLauncherForActivityResult(r1, r3, r13, r4)
            com.nexvo.mods.MainActivityKt$PermsScreen$2 r1 = new com.nexvo.mods.MainActivityKt$PermsScreen$2
            r4 = r1
            r5 = r0
            r7 = r12
            r8 = r10
            r9 = r11
            r10 = r2
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r0 = 54
            r2 = -1902049558(0xffffffff8ea106ea, float:-3.9696222E-30)
            r3 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r3, r1, r13, r0)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = 6
            NexvoBackground(r0, r13, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L15c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L15c:
            androidx.compose.runtime.ScopeUpdateScope r13 = r13.endRestartGroup()
            if (r13 == 0) goto L16a
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda12 r0 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda12
            r0.<init>(r12, r14)
            r13.updateScope(r0)
        L16a:
            return
    }

    private static final boolean PermsScreen$lambda$28(androidx.compose.runtime.MutableState<java.lang.Boolean> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private static final void PermsScreen$lambda$29(androidx.compose.runtime.MutableState<java.lang.Boolean> r0, boolean r1) {
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    private static final boolean PermsScreen$lambda$31(androidx.compose.runtime.MutableState<java.lang.Boolean> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private static final void PermsScreen$lambda$32(androidx.compose.runtime.MutableState<java.lang.Boolean> r0, boolean r1) {
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    private static final boolean PermsScreen$lambda$34(androidx.compose.runtime.MutableState<java.lang.Boolean> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private static final void PermsScreen$lambda$35(androidx.compose.runtime.MutableState<java.lang.Boolean> r0, boolean r1) {
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    private static final androidx.compose.runtime.DisposableEffectResult PermsScreen$lambda$39$lambda$38(androidx.lifecycle.LifecycleOwner r1, android.content.Context r2, androidx.compose.runtime.MutableState r3, androidx.compose.runtime.MutableState r4, androidx.compose.runtime.MutableState r5, androidx.compose.runtime.DisposableEffectScope r6) {
            java.lang.String r0 = "$this$DisposableEffect"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda13 r6 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda13
            r6.<init>(r2, r3, r4, r5)
            androidx.lifecycle.Lifecycle r2 = r1.getLifecycle()
            r3 = r6
            androidx.lifecycle.LifecycleObserver r3 = (androidx.lifecycle.LifecycleObserver) r3
            r2.addObserver(r3)
            com.nexvo.mods.MainActivityKt$PermsScreen$lambda$39$lambda$38$$inlined$onDispose$1 r2 = new com.nexvo.mods.MainActivityKt$PermsScreen$lambda$39$lambda$38$$inlined$onDispose$1
            r2.<init>(r1, r6)
            androidx.compose.runtime.DisposableEffectResult r2 = (androidx.compose.runtime.DisposableEffectResult) r2
            return r2
    }

    private static final void PermsScreen$lambda$39$lambda$38$lambda$36(android.content.Context r1, androidx.compose.runtime.MutableState r2, androidx.compose.runtime.MutableState r3, androidx.compose.runtime.MutableState r4, androidx.lifecycle.LifecycleOwner r5, androidx.lifecycle.Lifecycle.Event r6) {
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r5 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r5)
            androidx.lifecycle.Lifecycle$Event r5 = androidx.lifecycle.Lifecycle.Event.ON_RESUME
            if (r6 != r5) goto L23
            boolean r5 = isBatteryIgnoring(r1)
            PermsScreen$lambda$29(r2, r5)
            boolean r2 = android.provider.Settings.canDrawOverlays(r1)
            PermsScreen$lambda$32(r3, r2)
            boolean r1 = hasNotifPermission(r1)
            PermsScreen$lambda$35(r4, r1)
        L23:
            return
    }

    private static final kotlin.Unit PermsScreen$lambda$41$lambda$40(androidx.compose.runtime.MutableState r0, boolean r1) {
            PermsScreen$lambda$35(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    private static final kotlin.Unit PermsScreen$lambda$42(kotlin.jvm.functions.Function0 r0, int r1, androidx.compose.runtime.Composer r2, int r3) {
            r1 = r1 | 1
            int r1 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r1)
            PermsScreen(r0, r2, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    public static final void SectionCard(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r17, androidx.compose.runtime.Composer r18, int r19) {
            r0 = r17
            r1 = r19
            java.lang.String r2 = "content"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            r2 = 1802587886(0x6b714eee, float:2.9172386E26)
            r3 = r18
            androidx.compose.runtime.Composer r3 = r3.startRestartGroup(r2)
            r4 = r1 & 6
            r5 = 2
            if (r4 != 0) goto L22
            boolean r4 = r3.changedInstance(r0)
            if (r4 == 0) goto L1f
            r4 = 4
            goto L20
        L1f:
            r4 = r5
        L20:
            r4 = r4 | r1
            goto L23
        L22:
            r4 = r1
        L23:
            r6 = r4 & 3
            if (r6 != r5) goto L33
            boolean r6 = r3.getSkipping()
            if (r6 != 0) goto L2e
            goto L33
        L2e:
            r3.skipToGroupEnd()
            goto L16f
        L33:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L3f
            r6 = -1
            java.lang.String r7 = "com.nexvo.mods.SectionCard (MainActivity.kt:741)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r6, r7)
        L3f:
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r6 = 0
            r7 = 0
            r8 = 1
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r2, r6, r8, r7)
            r6 = 16
            float r6 = (float) r6
            float r7 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r6)
            androidx.compose.foundation.shape.RoundedCornerShape r7 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(r7)
            androidx.compose.ui.graphics.Shape r7 = (androidx.compose.ui.graphics.Shape) r7
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.draw.ClipKt.clip(r2, r7)
            androidx.compose.ui.graphics.Brush$Companion r10 = androidx.compose.ui.graphics.Brush.Companion
            androidx.compose.ui.graphics.Color[] r2 = new androidx.compose.ui.graphics.Color[r5]
            long r11 = com.nexvo.mods.MainActivityKt.CardBg2
            androidx.compose.ui.graphics.Color r5 = androidx.compose.ui.graphics.Color.m3830boximpl(r11)
            r7 = 0
            r2[r7] = r5
            long r11 = com.nexvo.mods.MainActivityKt.CardBg
            androidx.compose.ui.graphics.Color r5 = androidx.compose.ui.graphics.Color.m3830boximpl(r11)
            r2[r8] = r5
            java.util.List r11 = kotlin.collections.CollectionsKt.listOf(r2)
            r15 = 14
            r16 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            androidx.compose.ui.graphics.Brush r10 = androidx.compose.ui.graphics.Brush.Companion.m3797verticalGradient8A3gB4$default(r10, r11, r12, r13, r14, r15, r16)
            r13 = 6
            r14 = 0
            r11 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.BackgroundKt.background$default(r9, r10, r11, r12, r13, r14)
            float r5 = (float) r8
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            long r8 = com.nexvo.mods.MainActivityKt.LineC
            float r6 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r6)
            androidx.compose.foundation.shape.RoundedCornerShape r6 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(r6)
            androidx.compose.ui.graphics.Shape r6 = (androidx.compose.ui.graphics.Shape) r6
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.BorderKt.m247borderxT4_qwU(r2, r5, r8, r6)
            r5 = 14
            float r6 = (float) r5
            float r6 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r6)
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.PaddingKt.m681padding3ABfNKs(r2, r6)
            r6 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r8 = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r6, r8)
            androidx.compose.foundation.layout.Arrangement r6 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r6 = r6.getTop()
            androidx.compose.ui.Alignment$Companion r8 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r8 = r8.getStart()
            androidx.compose.ui.layout.MeasurePolicy r6 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r6, r8, r3, r7)
            r8 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r9 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r8, r9)
            int r7 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r3, r7)
            androidx.compose.runtime.CompositionLocalMap r8 = r3.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r3, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r9 = r9.getConstructor()
            r10 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r11 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r10, r11)
            androidx.compose.runtime.Applier r10 = r3.getApplier()
            boolean r10 = r10 instanceof androidx.compose.runtime.Applier
            if (r10 != 0) goto Leb
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        Leb:
            r3.startReusableNode()
            boolean r10 = r3.getInserting()
            if (r10 == 0) goto Lf8
            r3.createNode(r9)
            goto Lfb
        Lf8:
            r3.useNode()
        Lfb:
            androidx.compose.runtime.Composer r9 = androidx.compose.runtime.Updater.m3333constructorimpl(r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r6, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r8, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetCompositeKeyHash()
            boolean r8 = r9.getInserting()
            if (r8 != 0) goto L12b
            java.lang.Object r8 = r9.rememberedValue()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r7)
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r10)
            if (r8 != 0) goto L139
        L12b:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            r9.updateRememberedValue(r8)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r9.apply(r7, r6)
        L139:
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r2, r6)
            r2 = -384784025(0xffffffffe910a967, float:-1.0930331E25)
            java.lang.String r6 = "C88@4444L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r2, r6)
            androidx.compose.foundation.layout.ColumnScopeInstance r2 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r2 = (androidx.compose.foundation.layout.ColumnScope) r2
            r2 = r4 & 14
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.invoke(r3, r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r3.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L16f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L16f:
            androidx.compose.runtime.ScopeUpdateScope r2 = r3.endRestartGroup()
            if (r2 == 0) goto L17d
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda27 r3 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda27
            r3.<init>(r0, r1)
            r2.updateScope(r3)
        L17d:
            return
    }

    private static final kotlin.Unit SectionCard$lambda$81(kotlin.jvm.functions.Function2 r0, int r1, androidx.compose.runtime.Composer r2, int r3) {
            r1 = r1 | 1
            int r1 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r1)
            SectionCard(r0, r2, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    public static final void SmallBtn(java.lang.String r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, androidx.compose.runtime.Composer r28, int r29) {
            r0 = r26
            r15 = r27
            r13 = r29
            java.lang.String r1 = "text"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.String r1 = "onClick"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r1)
            r1 = -501800298(0xffffffffe2172296, float:-6.969876E20)
            r2 = r28
            androidx.compose.runtime.Composer r14 = r2.startRestartGroup(r1)
            r2 = r13 & 6
            if (r2 != 0) goto L28
            boolean r2 = r14.changed(r0)
            if (r2 == 0) goto L25
            r2 = 4
            goto L26
        L25:
            r2 = 2
        L26:
            r2 = r2 | r13
            goto L29
        L28:
            r2 = r13
        L29:
            r3 = r13 & 48
            r4 = 32
            if (r3 != 0) goto L3a
            boolean r3 = r14.changedInstance(r15)
            if (r3 == 0) goto L37
            r3 = r4
            goto L39
        L37:
            r3 = 16
        L39:
            r2 = r2 | r3
        L3a:
            r6 = r2
            r2 = r6 & 19
            r3 = 18
            if (r2 != r3) goto L4f
            boolean r2 = r14.getSkipping()
            if (r2 != 0) goto L48
            goto L4f
        L48:
            r14.skipToGroupEnd()
            r25 = r14
            goto L1cd
        L4f:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L5b
            r2 = -1
            java.lang.String r3 = "com.nexvo.mods.SmallBtn (MainActivity.kt:768)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r6, r2, r3)
        L5b:
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 38
            float r2 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m726size3ABfNKs(r1, r2)
            r2 = 10
            float r2 = (float) r2
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.foundation.shape.RoundedCornerShape r3 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(r3)
            androidx.compose.ui.graphics.Shape r3 = (androidx.compose.ui.graphics.Shape) r3
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.draw.ClipKt.clip(r1, r3)
            r8 = 4278851110(0xff0a1626, double:2.114033337E-314)
            long r8 = androidx.compose.ui.graphics.ColorKt.Color(r8)
            r11 = 2
            r12 = 0
            r10 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.BackgroundKt.m236backgroundbw27NRU$default(r7, r8, r10, r11, r12)
            r3 = 1
            float r5 = (float) r3
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            long r7 = com.nexvo.mods.MainActivityKt.LineC
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.foundation.shape.RoundedCornerShape r2 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(r2)
            androidx.compose.ui.graphics.Shape r2 = (androidx.compose.ui.graphics.Shape) r2
            androidx.compose.ui.Modifier r16 = androidx.compose.foundation.BorderKt.m247borderxT4_qwU(r1, r5, r7, r2)
            r1 = -917514114(0xffffffffc94fd87e, float:-851335.9)
            r14.startReplaceGroup(r1)
            r1 = r6 & 112(0x70, float:1.57E-43)
            r2 = 0
            if (r1 != r4) goto Lad
            goto Lae
        Lad:
            r3 = r2
        Lae:
            java.lang.Object r1 = r14.rememberedValue()
            if (r3 != 0) goto Lbc
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r1 != r3) goto Lc4
        Lbc:
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda14 r1 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda14
            r1.<init>(r15)
            r14.updateRememberedValue(r1)
        Lc4:
            r20 = r1
            kotlin.jvm.functions.Function0 r20 = (kotlin.jvm.functions.Function0) r20
            r14.endReplaceGroup()
            r21 = 7
            r22 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.ClickableKt.m269clickableXHw0xAI$default(r16, r17, r18, r19, r20, r21, r22)
            androidx.compose.ui.Alignment$Companion r3 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r3 = r3.getCenter()
            r4 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r5 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r4, r5)
            androidx.compose.ui.layout.MeasurePolicy r3 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r3, r2)
            r4 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r5 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r4, r5)
            int r2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r14, r2)
            androidx.compose.runtime.CompositionLocalMap r4 = r14.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r14, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            r7 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r8 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r7, r8)
            androidx.compose.runtime.Applier r7 = r14.getApplier()
            boolean r7 = r7 instanceof androidx.compose.runtime.Applier
            if (r7 != 0) goto L118
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L118:
            r14.startReusableNode()
            boolean r7 = r14.getInserting()
            if (r7 == 0) goto L125
            r14.createNode(r5)
            goto L128
        L125:
            r14.useNode()
        L128:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r3, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetCompositeKeyHash()
            boolean r4 = r5.getInserting()
            if (r4 != 0) goto L158
            java.lang.Object r4 = r5.rememberedValue()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r7)
            if (r4 != 0) goto L166
        L158:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r5.updateRememberedValue(r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r5.apply(r2, r3)
        L166:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r1, r2)
            r1 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r2 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r1, r2)
            androidx.compose.foundation.layout.BoxScopeInstance r1 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r1 = (androidx.compose.foundation.layout.BoxScope) r1
            long r2 = com.nexvo.mods.MainActivityKt.CyanC
            r1 = 20
            long r4 = androidx.compose.ui.unit.TextUnitKt.getSp(r1)
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r7 = r1.getBold()
            r1 = r6 & 14
            r6 = 200064(0x30d80, float:2.8035E-40)
            r22 = r1 | r6
            r23 = 0
            r24 = 131026(0x1ffd2, float:1.83607E-40)
            r1 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r16 = 0
            r25 = r14
            r13 = r16
            r16 = 0
            r15 = r16
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r0 = r26
            r21 = r25
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            r25.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1cd
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1cd:
            androidx.compose.runtime.ScopeUpdateScope r0 = r25.endRestartGroup()
            if (r0 == 0) goto L1e1
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda15 r1 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda15
            r2 = r26
            r3 = r27
            r4 = r29
            r1.<init>(r2, r3, r4)
            r0.updateScope(r1)
        L1e1:
            return
    }

    private static final kotlin.Unit SmallBtn$lambda$85$lambda$84(kotlin.jvm.functions.Function0 r0) {
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    private static final kotlin.Unit SmallBtn$lambda$87(java.lang.String r0, kotlin.jvm.functions.Function0 r1, int r2, androidx.compose.runtime.Composer r3, int r4) {
            r2 = r2 | 1
            int r2 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r2)
            SmallBtn(r0, r1, r3, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    public static final void SplashScreen(androidx.compose.runtime.Composer r3, int r4) {
            r0 = -169861295(0xfffffffff5e01f51, float:-5.682176E32)
            androidx.compose.runtime.Composer r3 = r3.startRestartGroup(r0)
            if (r4 != 0) goto L14
            boolean r1 = r3.getSkipping()
            if (r1 != 0) goto L10
            goto L14
        L10:
            r3.skipToGroupEnd()
            goto L33
        L14:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L20
            r1 = -1
            java.lang.String r2 = "com.nexvo.mods.SplashScreen (MainActivity.kt:238)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r1, r2)
        L20:
            com.nexvo.mods.ComposableSingletons$MainActivityKt r0 = com.nexvo.mods.ComposableSingletons$MainActivityKt.INSTANCE
            kotlin.jvm.functions.Function2 r0 = r0.m6599getLambda1$app_release()
            r1 = 6
            NexvoBackground(r0, r3, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L33
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L33:
            androidx.compose.runtime.ScopeUpdateScope r3 = r3.endRestartGroup()
            if (r3 == 0) goto L41
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda4 r0 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda4
            r0.<init>(r4)
            r3.updateScope(r0)
        L41:
            return
    }

    private static final kotlin.Unit SplashScreen$lambda$20(int r0, androidx.compose.runtime.Composer r1, int r2) {
            r0 = r0 | 1
            int r0 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r0)
            SplashScreen(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    /* renamed from: StatCard-cf5BqRc  reason: not valid java name */
    public static final void m6605StatCardcf5BqRc(java.lang.String r30, java.lang.String r31, long r32, androidx.compose.ui.Modifier r34, androidx.compose.runtime.Composer r35, int r36, int r37) {
            r0 = r30
            r3 = r31
            r4 = r36
            java.lang.String r1 = "label"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.String r1 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            r1 = 720723074(0x2af55c82, float:4.3584933E-13)
            r2 = r35
            androidx.compose.runtime.Composer r14 = r2.startRestartGroup(r1)
            r2 = r37 & 1
            r5 = 2
            if (r2 == 0) goto L21
            r2 = r4 | 6
            goto L31
        L21:
            r2 = r4 & 6
            if (r2 != 0) goto L30
            boolean r2 = r14.changed(r0)
            if (r2 == 0) goto L2d
            r2 = 4
            goto L2e
        L2d:
            r2 = r5
        L2e:
            r2 = r2 | r4
            goto L31
        L30:
            r2 = r4
        L31:
            r6 = r37 & 2
            if (r6 == 0) goto L38
            r2 = r2 | 48
            goto L48
        L38:
            r6 = r4 & 48
            if (r6 != 0) goto L48
            boolean r6 = r14.changed(r3)
            if (r6 == 0) goto L45
            r6 = 32
            goto L47
        L45:
            r6 = 16
        L47:
            r2 = r2 | r6
        L48:
            r6 = r37 & 4
            if (r6 == 0) goto L51
            r2 = r2 | 384(0x180, float:5.38E-43)
            r12 = r32
            goto L63
        L51:
            r6 = r4 & 384(0x180, float:5.38E-43)
            r12 = r32
            if (r6 != 0) goto L63
            boolean r6 = r14.changed(r12)
            if (r6 == 0) goto L60
            r6 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r6 = 128(0x80, float:1.8E-43)
        L62:
            r2 = r2 | r6
        L63:
            r6 = r37 & 8
            if (r6 == 0) goto L6a
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            goto L7d
        L6a:
            r7 = r4 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L7d
            r7 = r34
            boolean r8 = r14.changed(r7)
            if (r8 == 0) goto L79
            r8 = 2048(0x800, float:2.87E-42)
            goto L7b
        L79:
            r8 = 1024(0x400, float:1.435E-42)
        L7b:
            r2 = r2 | r8
            goto L7f
        L7d:
            r7 = r34
        L7f:
            r15 = r2
            r2 = r15 & 1171(0x493, float:1.641E-42)
            r8 = 1170(0x492, float:1.64E-42)
            if (r2 != r8) goto L95
            boolean r2 = r14.getSkipping()
            if (r2 != 0) goto L8d
            goto L95
        L8d:
            r14.skipToGroupEnd()
            r5 = r7
            r27 = r14
            goto L255
        L95:
            if (r6 == 0) goto L9d
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r10 = r2
            goto L9e
        L9d:
            r10 = r7
        L9e:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto Laa
            r2 = -1
            java.lang.String r6 = "com.nexvo.mods.StatCard (MainActivity.kt:753)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r15, r2, r6)
        Laa:
            r1 = 14
            float r2 = (float) r1
            float r6 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.foundation.shape.RoundedCornerShape r6 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(r6)
            androidx.compose.ui.graphics.Shape r6 = (androidx.compose.ui.graphics.Shape) r6
            androidx.compose.ui.Modifier r16 = androidx.compose.ui.draw.ClipKt.clip(r10, r6)
            androidx.compose.ui.graphics.Brush$Companion r17 = androidx.compose.ui.graphics.Brush.Companion
            androidx.compose.ui.graphics.Color[] r5 = new androidx.compose.ui.graphics.Color[r5]
            long r6 = com.nexvo.mods.MainActivityKt.CardBg2
            androidx.compose.ui.graphics.Color r6 = androidx.compose.ui.graphics.Color.m3830boximpl(r6)
            r7 = 0
            r5[r7] = r6
            long r8 = com.nexvo.mods.MainActivityKt.CardBg
            androidx.compose.ui.graphics.Color r6 = androidx.compose.ui.graphics.Color.m3830boximpl(r8)
            r8 = 1
            r5[r8] = r6
            java.util.List r18 = kotlin.collections.CollectionsKt.listOf(r5)
            r22 = 14
            r23 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            androidx.compose.ui.graphics.Brush r17 = androidx.compose.ui.graphics.Brush.Companion.m3797verticalGradient8A3gB4$default(r17, r18, r19, r20, r21, r22, r23)
            r20 = 6
            r21 = 0
            r18 = 0
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.BackgroundKt.background$default(r16, r17, r18, r19, r20, r21)
            float r6 = (float) r8
            float r6 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r6)
            long r8 = com.nexvo.mods.MainActivityKt.LineC
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.foundation.shape.RoundedCornerShape r2 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(r2)
            androidx.compose.ui.graphics.Shape r2 = (androidx.compose.ui.graphics.Shape) r2
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.BorderKt.m247borderxT4_qwU(r5, r6, r8, r2)
            r5 = 12
            float r5 = (float) r5
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            r6 = 10
            float r6 = (float) r6
            float r6 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r6)
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.PaddingKt.m682paddingVpY3zN4(r2, r6, r5)
            androidx.compose.ui.Alignment$Companion r5 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r5 = r5.getCenterHorizontally()
            r6 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r8 = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r6, r8)
            androidx.compose.foundation.layout.Arrangement r6 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r6 = r6.getTop()
            r8 = 48
            androidx.compose.ui.layout.MeasurePolicy r5 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r6, r5, r14, r8)
            r6 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r8 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r6, r8)
            int r6 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r14, r7)
            androidx.compose.runtime.CompositionLocalMap r7 = r14.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r14, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r8 = r8.getConstructor()
            r9 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r11 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r9, r11)
            androidx.compose.runtime.Applier r9 = r14.getApplier()
            boolean r9 = r9 instanceof androidx.compose.runtime.Applier
            if (r9 != 0) goto L15b
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L15b:
            r14.startReusableNode()
            boolean r9 = r14.getInserting()
            if (r9 == 0) goto L168
            r14.createNode(r8)
            goto L16b
        L168:
            r14.useNode()
        L16b:
            androidx.compose.runtime.Composer r8 = androidx.compose.runtime.Updater.m3333constructorimpl(r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r5, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r7, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetCompositeKeyHash()
            boolean r7 = r8.getInserting()
            if (r7 != 0) goto L19b
            java.lang.Object r7 = r8.rememberedValue()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r6)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r9)
            if (r7 != 0) goto L1a9
        L19b:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            r8.updateRememberedValue(r7)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r8.apply(r6, r5)
        L1a9:
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r2, r5)
            r2 = -384784025(0xffffffffe910a967, float:-1.0930331E25)
            java.lang.String r5 = "C88@4444L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r2, r5)
            androidx.compose.foundation.layout.ColumnScopeInstance r2 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r2 = (androidx.compose.foundation.layout.ColumnScope) r2
            r2 = 22
            long r5 = androidx.compose.ui.unit.TextUnitKt.getSp(r2)
            androidx.compose.ui.text.font.FontWeight$Companion r2 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r8 = r2.getExtraBold()
            int r2 = r15 >> 3
            r2 = r2 & r1
            r7 = 199680(0x30c00, float:2.79811E-40)
            r2 = r2 | r7
            r7 = r15 & 896(0x380, float:1.256E-42)
            r23 = r2 | r7
            r24 = 0
            r25 = 131026(0x1ffd2, float:1.83607E-40)
            r2 = 0
            r7 = 0
            r9 = 0
            r16 = 0
            r26 = r10
            r10 = r16
            r16 = 0
            r12 = r16
            r13 = 0
            r16 = 0
            r27 = r14
            r28 = r15
            r14 = r16
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r29 = r1
            r1 = r31
            r3 = r32
            r22 = r27
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            long r2 = com.nexvo.mods.MainActivityKt.MutC
            r4 = 4621537642612260864(0x4023000000000000, double:9.5)
            long r4 = androidx.compose.ui.unit.TextUnitKt.getSp(r4)
            r6 = 4608083138725491507(0x3ff3333333333333, double:1.2)
            long r9 = androidx.compose.ui.unit.TextUnitKt.getSp(r6)
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r7 = r1.getBold()
            r1 = 12782976(0xc30d80, float:1.7912765E-38)
            r6 = r28 & 14
            r22 = r6 | r1
            r23 = 0
            r24 = 130898(0x1ff52, float:1.83427E-40)
            r1 = 0
            r6 = 0
            r8 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r19 = 0
            r0 = r30
            r21 = r27
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r27)
            r27.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r27)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L253
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L253:
            r5 = r26
        L255:
            androidx.compose.runtime.ScopeUpdateScope r8 = r27.endRestartGroup()
            if (r8 == 0) goto L26e
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda7 r9 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda7
            r0 = r9
            r1 = r30
            r2 = r31
            r3 = r32
            r6 = r36
            r7 = r37
            r0.<init>(r1, r2, r3, r5, r6, r7)
            r8.updateScope(r9)
        L26e:
            return
    }

    private static final kotlin.Unit StatCard_cf5BqRc$lambda$83(java.lang.String r9, java.lang.String r10, long r11, androidx.compose.ui.Modifier r13, int r14, int r15, androidx.compose.runtime.Composer r16, int r17) {
            r0 = r14 | 1
            int r7 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r0)
            r1 = r9
            r2 = r10
            r3 = r11
            r5 = r13
            r6 = r16
            r8 = r15
            m6605StatCardcf5BqRc(r1, r2, r3, r5, r6, r7, r8)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    public static final void TamperScreen(androidx.compose.runtime.Composer r10, int r11) {
            r0 = -753794201(0xffffffffd3120367, float:-6.271223E11)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            if (r11 != 0) goto L14
            boolean r1 = r10.getSkipping()
            if (r1 != 0) goto L10
            goto L14
        L10:
            r10.skipToGroupEnd()
            goto L75
        L14:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L20
            r1 = -1
            java.lang.String r2 = "com.nexvo.mods.TamperScreen (MainActivity.kt:939)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r11, r1, r2)
        L20:
            java.lang.String r0 = "shake"
            r9 = 6
            r1 = 0
            androidx.compose.animation.core.InfiniteTransition r0 = androidx.compose.animation.core.InfiniteTransitionKt.rememberInfiniteTransition(r0, r10, r9, r1)
            androidx.compose.animation.core.Easing r2 = androidx.compose.animation.core.EasingKt.getLinearEasing()
            r3 = 2
            r4 = 0
            r5 = 260(0x104, float:3.64E-43)
            androidx.compose.animation.core.TweenSpec r1 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r5, r1, r2, r3, r4)
            r2 = r1
            androidx.compose.animation.core.DurationBasedAnimationSpec r2 = (androidx.compose.animation.core.DurationBasedAnimationSpec) r2
            androidx.compose.animation.core.RepeatMode r3 = androidx.compose.animation.core.RepeatMode.Restart
            r6 = 4
            r7 = 0
            r4 = 0
            androidx.compose.animation.core.InfiniteRepeatableSpec r4 = androidx.compose.animation.core.AnimationSpecKt.m139infiniteRepeatable9IiC70o$default(r2, r3, r4, r6, r7)
            int r1 = androidx.compose.animation.core.InfiniteTransition.$stable
            r1 = r1 | 25008(0x61b0, float:3.5044E-41)
            int r2 = androidx.compose.animation.core.InfiniteRepeatableSpec.$stable
            int r2 = r2 << 9
            r7 = r1 | r2
            r8 = 0
            r2 = 0
            r3 = 1086918230(0x40c90e56, float:6.283)
            java.lang.String r5 = "phase"
            r1 = r0
            r6 = r10
            androidx.compose.runtime.State r0 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(r1, r2, r3, r4, r5, r6, r7, r8)
            com.nexvo.mods.MainActivityKt$TamperScreen$1 r1 = new com.nexvo.mods.MainActivityKt$TamperScreen$1
            r1.<init>(r0)
            r0 = 54
            r2 = -312878582(0xffffffffed59da0a, float:-4.213865E27)
            r3 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r3, r1, r10, r0)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            NexvoBackground(r0, r10, r9)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L75
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L75:
            androidx.compose.runtime.ScopeUpdateScope r10 = r10.endRestartGroup()
            if (r10 == 0) goto L83
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda11 r0 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda11
            r0.<init>(r11)
            r10.updateScope(r0)
        L83:
            return
    }

    private static final float TamperScreen$lambda$103(androidx.compose.runtime.State<java.lang.Float> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    private static final kotlin.Unit TamperScreen$lambda$104(int r0, androidx.compose.runtime.Composer r1, int r2) {
            r0 = r0 | 1
            int r0 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r0)
            TamperScreen(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    public static final void TerminalDialog(java.util.List<java.lang.String> r10, kotlin.jvm.functions.Function0<kotlin.Unit> r11, kotlin.jvm.functions.Function0<kotlin.Unit> r12, androidx.compose.runtime.Composer r13, int r14) {
            java.lang.String r0 = "logs"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "onClose"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "onClear"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r0 = -2073200340(0xffffffff846d792c, float:-2.7914856E-36)
            androidx.compose.runtime.Composer r13 = r13.startRestartGroup(r0)
            r1 = r14 & 6
            if (r1 != 0) goto L25
            boolean r1 = r13.changedInstance(r10)
            if (r1 == 0) goto L22
            r1 = 4
            goto L23
        L22:
            r1 = 2
        L23:
            r1 = r1 | r14
            goto L26
        L25:
            r1 = r14
        L26:
            r2 = r14 & 48
            if (r2 != 0) goto L36
            boolean r2 = r13.changedInstance(r11)
            if (r2 == 0) goto L33
            r2 = 32
            goto L35
        L33:
            r2 = 16
        L35:
            r1 = r1 | r2
        L36:
            r2 = r14 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L46
            boolean r2 = r13.changedInstance(r12)
            if (r2 == 0) goto L43
            r2 = 256(0x100, float:3.59E-43)
            goto L45
        L43:
            r2 = 128(0x80, float:1.8E-43)
        L45:
            r1 = r1 | r2
        L46:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 != r3) goto L57
            boolean r2 = r13.getSkipping()
            if (r2 != 0) goto L53
            goto L57
        L53:
            r13.skipToGroupEnd()
            goto L94
        L57:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L63
            r2 = -1
            java.lang.String r3 = "com.nexvo.mods.TerminalDialog (MainActivity.kt:840)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L63:
            androidx.compose.ui.window.DialogProperties r2 = new androidx.compose.ui.window.DialogProperties
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r4 = r2
            r4.<init>(r5, r6, r7, r8, r9)
            com.nexvo.mods.MainActivityKt$TerminalDialog$1 r0 = new com.nexvo.mods.MainActivityKt$TerminalDialog$1
            r0.<init>(r12, r11, r10)
            r3 = 54
            r4 = 1221870645(0x48d44435, float:434721.66)
            r5 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r4, r5, r0, r13, r3)
            r3 = r0
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            int r0 = r1 >> 3
            r0 = r0 & 14
            r5 = r0 | 432(0x1b0, float:6.05E-43)
            r1 = r11
            r4 = r13
            androidx.compose.ui.window.AndroidDialog_androidKt.Dialog(r1, r2, r3, r4, r5, r6)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L94
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L94:
            androidx.compose.runtime.ScopeUpdateScope r13 = r13.endRestartGroup()
            if (r13 == 0) goto La2
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda0 r0 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda0
            r0.<init>(r10, r11, r12, r14)
            r13.updateScope(r0)
        La2:
            return
    }

    private static final kotlin.Unit TerminalDialog$lambda$97(java.util.List r0, kotlin.jvm.functions.Function0 r1, kotlin.jvm.functions.Function0 r2, int r3, androidx.compose.runtime.Composer r4, int r5) {
            r3 = r3 | 1
            int r3 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r3)
            TerminalDialog(r0, r1, r2, r4, r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    public static final void TerminalPanel(java.util.List<java.lang.String> r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, androidx.compose.runtime.Composer r35, int r36) {
            r0 = r33
            r1 = r34
            r2 = r36
            java.lang.String r3 = "logs"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)
            java.lang.String r3 = "onExpand"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            r3 = 691508768(0x29379620, float:4.0764375E-14)
            r4 = r35
            androidx.compose.runtime.Composer r15 = r4.startRestartGroup(r3)
            r4 = r2 & 6
            if (r4 != 0) goto L28
            boolean r4 = r15.changedInstance(r0)
            if (r4 == 0) goto L25
            r4 = 4
            goto L26
        L25:
            r4 = 2
        L26:
            r4 = r4 | r2
            goto L29
        L28:
            r4 = r2
        L29:
            r5 = r2 & 48
            if (r5 != 0) goto L39
            boolean r5 = r15.changedInstance(r1)
            if (r5 == 0) goto L36
            r5 = 32
            goto L38
        L36:
            r5 = 16
        L38:
            r4 = r4 | r5
        L39:
            r14 = r4
            r4 = r14 & 19
            r5 = 18
            if (r4 != r5) goto L4e
            boolean r4 = r15.getSkipping()
            if (r4 != 0) goto L47
            goto L4e
        L47:
            r15.skipToGroupEnd()
            r29 = r15
            goto L3dc
        L4e:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L5a
            r4 = -1
            java.lang.String r5 = "com.nexvo.mods.TerminalPanel (MainActivity.kt:810)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r14, r4, r5)
        L5a:
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            r4 = 0
            r5 = 0
            r11 = 1
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r3, r4, r11, r5)
            r4 = 14
            float r4 = (float) r4
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
            androidx.compose.foundation.shape.RoundedCornerShape r5 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(r5)
            androidx.compose.ui.graphics.Shape r5 = (androidx.compose.ui.graphics.Shape) r5
            androidx.compose.ui.Modifier r16 = androidx.compose.ui.draw.ClipKt.clip(r3, r5)
            r5 = 4278322700(0xff02060c, double:2.113772268E-314)
            long r17 = androidx.compose.ui.graphics.ColorKt.Color(r5)
            r20 = 2
            r21 = 0
            r19 = 0
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.BackgroundKt.m236backgroundbw27NRU$default(r16, r17, r19, r20, r21)
            float r5 = (float) r11
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            long r6 = com.nexvo.mods.MainActivityKt.LineC
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
            androidx.compose.foundation.shape.RoundedCornerShape r4 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(r4)
            androidx.compose.ui.graphics.Shape r4 = (androidx.compose.ui.graphics.Shape) r4
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.BorderKt.m247borderxT4_qwU(r3, r5, r6, r4)
            r4 = 12
            float r4 = (float) r4
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.PaddingKt.m681padding3ABfNKs(r3, r4)
            r4 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r5 = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r4, r5)
            androidx.compose.foundation.layout.Arrangement r4 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r4 = r4.getTop()
            androidx.compose.ui.Alignment$Companion r5 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r5 = r5.getStart()
            r10 = 0
            androidx.compose.ui.layout.MeasurePolicy r4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r4, r5, r15, r10)
            r5 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r6 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r5, r6)
            int r7 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r15, r10)
            androidx.compose.runtime.CompositionLocalMap r8 = r15.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r15, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r9 = r9.getConstructor()
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r11 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r12, r11)
            androidx.compose.runtime.Applier r13 = r15.getApplier()
            boolean r13 = r13 instanceof androidx.compose.runtime.Applier
            if (r13 != 0) goto Lef
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        Lef:
            r15.startReusableNode()
            boolean r13 = r15.getInserting()
            if (r13 == 0) goto Lfc
            r15.createNode(r9)
            goto Lff
        Lfc:
            r15.useNode()
        Lff:
            androidx.compose.runtime.Composer r9 = androidx.compose.runtime.Updater.m3333constructorimpl(r15)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r13 = r13.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r4, r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r8, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetCompositeKeyHash()
            boolean r8 = r9.getInserting()
            if (r8 != 0) goto L12f
            java.lang.Object r8 = r9.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r7)
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r13)
            if (r8 != 0) goto L13d
        L12f:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            r9.updateRememberedValue(r8)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r9.apply(r7, r4)
        L13d:
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r3, r4)
            r3 = -384784025(0xffffffffe910a967, float:-1.0930331E25)
            java.lang.String r4 = "C88@4444L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r3, r4)
            androidx.compose.foundation.layout.ColumnScopeInstance r3 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r3 = (androidx.compose.foundation.layout.ColumnScope) r3
            androidx.compose.ui.Alignment$Companion r3 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r3 = r3.getCenterVertically()
            r4 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r7 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r4, r7)
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            androidx.compose.foundation.layout.Arrangement r7 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r7 = r7.getStart()
            r8 = 48
            androidx.compose.ui.layout.MeasurePolicy r3 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r7, r3, r15, r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r5, r6)
            int r5 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r15, r10)
            androidx.compose.runtime.CompositionLocalMap r6 = r15.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r15, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r7 = r7.getConstructor()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r12, r11)
            androidx.compose.runtime.Applier r8 = r15.getApplier()
            boolean r8 = r8 instanceof androidx.compose.runtime.Applier
            if (r8 != 0) goto L193
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L193:
            r15.startReusableNode()
            boolean r8 = r15.getInserting()
            if (r8 == 0) goto L1a0
            r15.createNode(r7)
            goto L1a3
        L1a0:
            r15.useNode()
        L1a3:
            androidx.compose.runtime.Composer r7 = androidx.compose.runtime.Updater.m3333constructorimpl(r15)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r3, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r6, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetCompositeKeyHash()
            boolean r6 = r7.getInserting()
            if (r6 != 0) goto L1d3
            java.lang.Object r6 = r7.rememberedValue()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r8)
            if (r6 != 0) goto L1e1
        L1d3:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            r7.updateRememberedValue(r6)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r7.apply(r5, r3)
        L1e1:
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r4, r3)
            r3 = -407840262(0xffffffffe7b0d9fa, float:-1.6703149E24)
            java.lang.String r4 = "C101@5126L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r3, r4)
            androidx.compose.foundation.layout.RowScopeInstance r3 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            androidx.compose.foundation.layout.RowScope r3 = (androidx.compose.foundation.layout.RowScope) r3
            long r6 = com.nexvo.mods.MainActivityKt.GreenC
            r4 = 10
            long r8 = androidx.compose.ui.unit.TextUnitKt.getSp(r4)
            androidx.compose.ui.text.font.FontFamily$Companion r4 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r4 = r4.getMonospace()
            r12 = r4
            androidx.compose.ui.text.font.FontFamily r12 = (androidx.compose.ui.text.font.FontFamily) r12
            r27 = 0
            r28 = 130994(0x1ffb2, float:1.83562E-40)
            java.lang.String r4 = "● ● ●"
            r5 = 0
            r11 = 0
            r13 = r10
            r10 = r11
            r29 = 1
            r17 = 0
            r30 = r14
            r13 = r17
            r16 = 0
            r35 = r15
            r15 = r16
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r26 = 3462(0xd86, float:4.851E-42)
            r25 = r35
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            r15 = 8
            float r13 = (float) r15
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r13)
            androidx.compose.ui.Modifier r4 = androidx.compose.foundation.layout.SizeKt.m731width3ABfNKs(r4, r5)
            r14 = 6
            r11 = r35
            androidx.compose.foundation.layout.SpacerKt.Spacer(r4, r11, r14)
            long r6 = com.nexvo.mods.MainActivityKt.MutC
            r31 = 11
            long r8 = androidx.compose.ui.unit.TextUnitKt.getSp(r31)
            androidx.compose.ui.text.font.FontFamily$Companion r4 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r4 = r4.getMonospace()
            r12 = r4
            androidx.compose.ui.text.font.FontFamily r12 = (androidx.compose.ui.text.font.FontFamily) r12
            java.lang.String r4 = "nexvo@mods: ~"
            r5 = 0
            r10 = 0
            r11 = r16
            r16 = 0
            r32 = r13
            r13 = r16
            r16 = 0
            r15 = r16
            r17 = 0
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            r5 = r4
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            r8 = 2
            r9 = 0
            r6 = 1065353216(0x3f800000, float:1.0)
            r7 = 0
            r4 = r3
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.RowScope.weight$default(r4, r5, r6, r7, r8, r9)
            r11 = r35
            r4 = 0
            androidx.compose.foundation.layout.SpacerKt.Spacer(r3, r11, r4)
            long r6 = com.nexvo.mods.MainActivityKt.CyanC
            long r8 = androidx.compose.ui.unit.TextUnitKt.getSp(r31)
            androidx.compose.ui.text.font.FontWeight$Companion r3 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r3 = r3.getBold()
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            r12 = r5
            androidx.compose.ui.Modifier r12 = (androidx.compose.ui.Modifier) r12
            r5 = 760371800(0x2d525a58, float:1.1957178E-11)
            r11.startReplaceGroup(r5)
            r5 = r30 & 112(0x70, float:1.57E-43)
            r10 = 32
            if (r5 != r10) goto L2a1
            goto L2a3
        L2a1:
            r29 = r4
        L2a3:
            java.lang.Object r4 = r11.rememberedValue()
            if (r29 != 0) goto L2b1
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r4 != r5) goto L2b9
        L2b1:
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda21 r4 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda21
            r4.<init>(r1)
            r11.updateRememberedValue(r4)
        L2b9:
            r16 = r4
            kotlin.jvm.functions.Function0 r16 = (kotlin.jvm.functions.Function0) r16
            r11.endReplaceGroup()
            r17 = 7
            r18 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.ClickableKt.m269clickableXHw0xAI$default(r12, r13, r14, r15, r16, r17, r18)
            r27 = 0
            r28 = 131024(0x1ffd0, float:1.83604E-40)
            java.lang.String r4 = "TERMINAL ▸"
            r10 = 0
            r12 = 0
            r13 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r26 = 200070(0x30d86, float:2.80358E-40)
            r35 = r11
            r11 = r3
            r25 = r35
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r35)
            r35.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r35)
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r32)
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r3, r4)
            r15 = r35
            r4 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r3, r15, r4)
            boolean r3 = r33.isEmpty()
            if (r3 == 0) goto L361
            r3 = 1870343908(0x6f7b2ee4, float:7.7737425E28)
            r15.startReplaceGroup(r3)
            r3 = 4283329162(0xff4e6a8a, double:2.116245789E-314)
            long r6 = androidx.compose.ui.graphics.ColorKt.Color(r3)
            long r8 = androidx.compose.ui.unit.TextUnitKt.getSp(r31)
            androidx.compose.ui.text.font.FontFamily$Companion r3 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r3 = r3.getMonospace()
            r12 = r3
            androidx.compose.ui.text.font.FontFamily r12 = (androidx.compose.ui.text.font.FontFamily) r12
            r27 = 0
            r28 = 130994(0x1ffb2, float:1.83562E-40)
            java.lang.String r4 = "$ tail -f engine.log\n(no logs yet)"
            r5 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r3 = 0
            r35 = r15
            r15 = r3
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r26 = 3462(0xd86, float:4.851E-42)
            r25 = r35
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r35.endReplaceGroup()
            r29 = r35
            goto L3c4
        L361:
            r35 = r15
            r3 = 1870497854(0x6f7d883e, float:7.8464414E28)
            r15.startReplaceGroup(r3)
            r3 = 8
            java.util.List r3 = kotlin.collections.CollectionsKt.takeLast(r0, r3)
            java.util.Iterator r3 = r3.iterator()
        L373:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L3bf
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            r5 = 4288409768(0xff9bf0a8, double:2.1187559417E-314)
            long r6 = androidx.compose.ui.graphics.ColorKt.Color(r5)
            r8 = 4622100592565682176(0x4025000000000000, double:10.5)
            long r8 = androidx.compose.ui.unit.TextUnitKt.getSp(r8)
            androidx.compose.ui.text.font.FontFamily$Companion r5 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r5 = r5.getMonospace()
            r12 = r5
            androidx.compose.ui.text.font.FontFamily r12 = (androidx.compose.ui.text.font.FontFamily) r12
            r27 = 3072(0xc00, float:4.305E-42)
            r28 = 122802(0x1dfb2, float:1.72082E-40)
            r5 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r16 = 0
            r29 = r15
            r15 = r16
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 2
            r22 = 0
            r23 = 0
            r24 = 0
            r26 = 3456(0xd80, float:4.843E-42)
            r25 = r29
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r15 = r29
            goto L373
        L3bf:
            r29 = r15
            r29.endReplaceGroup()
        L3c4:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r29)
            r29.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r29)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L3dc
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3dc:
            androidx.compose.runtime.ScopeUpdateScope r3 = r29.endRestartGroup()
            if (r3 == 0) goto L3ea
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda23 r4 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda23
            r4.<init>(r0, r1, r2)
            r3.updateScope(r4)
        L3ea:
            return
    }

    private static final kotlin.Unit TerminalPanel$lambda$95$lambda$94$lambda$93$lambda$92(kotlin.jvm.functions.Function0 r0) {
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    private static final kotlin.Unit TerminalPanel$lambda$96(java.util.List r0, kotlin.jvm.functions.Function0 r1, int r2, androidx.compose.runtime.Composer r3, int r4) {
            r2 = r2 | 1
            int r2 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r2)
            TerminalPanel(r0, r1, r3, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    public static final void TextGradient(java.lang.String r54, int r55, androidx.compose.ui.text.font.FontWeight r56, androidx.compose.runtime.Composer r57, int r58, int r59) {
            r0 = r54
            r15 = r58
            java.lang.String r1 = "text"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r1 = 1928108982(0x72ec9bb6, float:9.373018E30)
            r2 = r57
            androidx.compose.runtime.Composer r13 = r2.startRestartGroup(r1)
            r2 = r59 & 1
            r3 = 2
            if (r2 == 0) goto L1a
            r2 = r15 | 6
            goto L2a
        L1a:
            r2 = r15 & 6
            if (r2 != 0) goto L29
            boolean r2 = r13.changed(r0)
            if (r2 == 0) goto L26
            r2 = 4
            goto L27
        L26:
            r2 = r3
        L27:
            r2 = r2 | r15
            goto L2a
        L29:
            r2 = r15
        L2a:
            r4 = r59 & 2
            if (r4 == 0) goto L33
            r2 = r2 | 48
            r14 = r55
            goto L45
        L33:
            r4 = r15 & 48
            r14 = r55
            if (r4 != 0) goto L45
            boolean r4 = r13.changed(r14)
            if (r4 == 0) goto L42
            r4 = 32
            goto L44
        L42:
            r4 = 16
        L44:
            r2 = r2 | r4
        L45:
            r4 = r59 & 4
            if (r4 == 0) goto L4c
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L5f
        L4c:
            r5 = r15 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L5f
            r5 = r56
            boolean r6 = r13.changed(r5)
            if (r6 == 0) goto L5b
            r6 = 256(0x100, float:3.59E-43)
            goto L5d
        L5b:
            r6 = 128(0x80, float:1.8E-43)
        L5d:
            r2 = r2 | r6
            goto L61
        L5f:
            r5 = r56
        L61:
            r6 = r2 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r6 != r7) goto L76
            boolean r6 = r13.getSkipping()
            if (r6 != 0) goto L6e
            goto L76
        L6e:
            r13.skipToGroupEnd()
            r3 = r5
            r25 = r13
            goto L128
        L76:
            if (r4 == 0) goto L81
            androidx.compose.ui.text.font.FontWeight$Companion r4 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r4 = r4.getBlack()
            r53 = r4
            goto L83
        L81:
            r53 = r5
        L83:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L8f
            r4 = -1
            java.lang.String r5 = "com.nexvo.mods.TextGradient (MainActivity.kt:281)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r2, r4, r5)
        L8f:
            androidx.compose.ui.text.TextStyle r21 = new androidx.compose.ui.text.TextStyle
            r20 = r21
            androidx.compose.ui.graphics.Brush$Companion r4 = androidx.compose.ui.graphics.Brush.Companion
            androidx.compose.ui.graphics.Color[] r1 = new androidx.compose.ui.graphics.Color[r3]
            long r5 = com.nexvo.mods.MainActivityKt.CyanC
            androidx.compose.ui.graphics.Color r5 = androidx.compose.ui.graphics.Color.m3830boximpl(r5)
            r6 = 0
            r1[r6] = r5
            long r5 = com.nexvo.mods.MainActivityKt.VioletC
            androidx.compose.ui.graphics.Color r5 = androidx.compose.ui.graphics.Color.m3830boximpl(r5)
            r6 = 1
            r1[r6] = r5
            java.util.List r5 = kotlin.collections.CollectionsKt.listOf(r1)
            r9 = 14
            r10 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            androidx.compose.ui.graphics.Brush r22 = androidx.compose.ui.graphics.Brush.Companion.m3789horizontalGradient8A3gB4$default(r4, r5, r6, r7, r8, r9, r10)
            long r24 = androidx.compose.ui.unit.TextUnitKt.getSp(r55)
            long r31 = androidx.compose.ui.unit.TextUnitKt.getSp(r3)
            r51 = 33554162(0x1fffef2, float:9.4038035E-38)
            r52 = 0
            r23 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r26 = r53
            r21.<init>(r22, r23, r24, r26, r27, r28, r29, r30, r31, r33, r34, r35, r36, r38, r39, r40, r41, r42, r43, r45, r46, r47, r48, r49, r50, r51, r52)
            r22 = r2 & 14
            r23 = 0
            r24 = 65534(0xfffe, float:9.1833E-41)
            r1 = 0
            r2 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r16 = 0
            r25 = r13
            r13 = r16
            r16 = 0
            r15 = r16
            r17 = 0
            r18 = 0
            r19 = 0
            r0 = r54
            r21 = r25
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L126
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L126:
            r3 = r53
        L128:
            androidx.compose.runtime.ScopeUpdateScope r6 = r25.endRestartGroup()
            if (r6 == 0) goto L13f
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda8 r7 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda8
            r0 = r7
            r1 = r54
            r2 = r55
            r4 = r58
            r5 = r59
            r0.<init>(r1, r2, r3, r4, r5)
            r6.updateScope(r7)
        L13f:
            return
    }

    private static final kotlin.Unit TextGradient$lambda$21(java.lang.String r6, int r7, androidx.compose.ui.text.font.FontWeight r8, int r9, int r10, androidx.compose.runtime.Composer r11, int r12) {
            r9 = r9 | 1
            int r4 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r9)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r11
            r5 = r10
            TextGradient(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }

    public static final void VerifyScreen(kotlin.jvm.functions.Function0<kotlin.Unit> r5, androidx.compose.runtime.Composer r6, int r7) {
            java.lang.String r0 = "onDone"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = -803174027(0xffffffffd0208975, float:-1.0773452E10)
            androidx.compose.runtime.Composer r6 = r6.startRestartGroup(r0)
            r1 = r7 & 6
            r2 = 2
            if (r1 != 0) goto L1c
            boolean r1 = r6.changedInstance(r5)
            if (r1 == 0) goto L19
            r1 = 4
            goto L1a
        L19:
            r1 = r2
        L1a:
            r1 = r1 | r7
            goto L1d
        L1c:
            r1 = r7
        L1d:
            r3 = r1 & 3
            if (r3 != r2) goto L2c
            boolean r3 = r6.getSkipping()
            if (r3 != 0) goto L28
            goto L2c
        L28:
            r6.skipToGroupEnd()
            goto L91
        L2c:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L38
            r3 = -1
            java.lang.String r4 = "com.nexvo.mods.VerifyScreen (MainActivity.kt:296)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r4)
        L38:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r1, r3)
            java.lang.Object r0 = r6.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            android.content.Context r0 = (android.content.Context) r0
            r1 = -806636893(0xffffffffcfebb2a3, float:-7.908706E9)
            r6.startReplaceGroup(r1)
            java.lang.Object r1 = r6.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r1 != r3) goto L6e
            r1 = 0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r3 = 0
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r3, r2, r3)
            r6.updateRememberedValue(r1)
        L6e:
            androidx.compose.runtime.MutableState r1 = (androidx.compose.runtime.MutableState) r1
            r6.endReplaceGroup()
            com.nexvo.mods.MainActivityKt$VerifyScreen$1 r2 = new com.nexvo.mods.MainActivityKt$VerifyScreen$1
            r2.<init>(r0, r5, r1)
            r0 = 54
            r1 = 1158445618(0x450c7a32, float:2247.6372)
            r3 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r3, r2, r6, r0)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = 6
            NexvoBackground(r0, r6, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L91
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L91:
            androidx.compose.runtime.ScopeUpdateScope r6 = r6.endRestartGroup()
            if (r6 == 0) goto L9f
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda25 r0 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda25
            r0.<init>(r5, r7)
            r6.updateScope(r0)
        L9f:
            return
    }

    private static final boolean VerifyScreen$lambda$23(androidx.compose.runtime.MutableState<java.lang.Boolean> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private static final void VerifyScreen$lambda$24(androidx.compose.runtime.MutableState<java.lang.Boolean> r0, boolean r1) {
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    private static final kotlin.Unit VerifyScreen$lambda$25(kotlin.jvm.functions.Function0 r0, int r1, androidx.compose.runtime.Composer r2, int r3) {
            r1 = r1 | 1
            int r1 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r1)
            VerifyScreen(r0, r2, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    public static final void WelcomeScreen(kotlin.jvm.functions.Function0<kotlin.Unit> r4, androidx.compose.runtime.Composer r5, int r6) {
            java.lang.String r0 = "onDone"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 593779784(0x23645c48, float:1.2379446E-17)
            androidx.compose.runtime.Composer r5 = r5.startRestartGroup(r0)
            r1 = r6 & 6
            r2 = 2
            if (r1 != 0) goto L1c
            boolean r1 = r5.changedInstance(r4)
            if (r1 == 0) goto L19
            r1 = 4
            goto L1a
        L19:
            r1 = r2
        L1a:
            r1 = r1 | r6
            goto L1d
        L1c:
            r1 = r6
        L1d:
            r3 = r1 & 3
            if (r3 != r2) goto L2c
            boolean r2 = r5.getSkipping()
            if (r2 != 0) goto L28
            goto L2c
        L28:
            r5.skipToGroupEnd()
            goto L56
        L2c:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L38
            r2 = -1
            java.lang.String r3 = "com.nexvo.mods.WelcomeScreen (MainActivity.kt:340)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L38:
            com.nexvo.mods.MainActivityKt$WelcomeScreen$1 r0 = new com.nexvo.mods.MainActivityKt$WelcomeScreen$1
            r0.<init>(r4)
            r1 = 54
            r2 = 1274446635(0x4bf6832b, float:3.231087E7)
            r3 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r3, r0, r5, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = 6
            NexvoBackground(r0, r5, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L56
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L56:
            androidx.compose.runtime.ScopeUpdateScope r5 = r5.endRestartGroup()
            if (r5 == 0) goto L64
            com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda26 r0 = new com.nexvo.mods.MainActivityKt$$ExternalSyntheticLambda26
            r0.<init>(r4, r6)
            r5.updateScope(r0)
        L64:
            return
    }

    private static final kotlin.Unit WelcomeScreen$lambda$26(kotlin.jvm.functions.Function0 r0, int r1, androidx.compose.runtime.Composer r2, int r3) {
            r1 = r1 | 1
            int r1 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r1)
            WelcomeScreen(r0, r2, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    public static final /* synthetic */ java.lang.String access$DashboardScreen$lambda$47(androidx.compose.runtime.MutableState r0) {
            java.lang.String r0 = DashboardScreen$lambda$47(r0)
            return r0
    }

    public static final /* synthetic */ void access$DashboardScreen$lambda$48(androidx.compose.runtime.MutableState r0, java.lang.String r1) {
            DashboardScreen$lambda$48(r0, r1)
            return
    }

    public static final /* synthetic */ java.lang.String access$DashboardScreen$lambda$50(androidx.compose.runtime.MutableState r0) {
            java.lang.String r0 = DashboardScreen$lambda$50(r0)
            return r0
    }

    public static final /* synthetic */ void access$DashboardScreen$lambda$51(androidx.compose.runtime.MutableState r0, java.lang.String r1) {
            DashboardScreen$lambda$51(r0, r1)
            return
    }

    public static final /* synthetic */ int access$DashboardScreen$lambda$53(androidx.compose.runtime.MutableState r0) {
            int r0 = DashboardScreen$lambda$53(r0)
            return r0
    }

    public static final /* synthetic */ void access$DashboardScreen$lambda$54(androidx.compose.runtime.MutableState r0, int r1) {
            DashboardScreen$lambda$54(r0, r1)
            return
    }

    public static final /* synthetic */ boolean access$DashboardScreen$lambda$56(androidx.compose.runtime.MutableState r0) {
            boolean r0 = DashboardScreen$lambda$56(r0)
            return r0
    }

    public static final /* synthetic */ void access$DashboardScreen$lambda$57(androidx.compose.runtime.MutableState r0, boolean r1) {
            DashboardScreen$lambda$57(r0, r1)
            return
    }

    public static final /* synthetic */ boolean access$DashboardScreen$lambda$59(androidx.compose.runtime.MutableState r0) {
            boolean r0 = DashboardScreen$lambda$59(r0)
            return r0
    }

    public static final /* synthetic */ void access$DashboardScreen$lambda$60(androidx.compose.runtime.MutableState r0, boolean r1) {
            DashboardScreen$lambda$60(r0, r1)
            return
    }

    public static final /* synthetic */ org.json.JSONObject access$DashboardScreen$lambda$62(androidx.compose.runtime.MutableState r0) {
            org.json.JSONObject r0 = DashboardScreen$lambda$62(r0)
            return r0
    }

    public static final /* synthetic */ void access$DashboardScreen$lambda$63(androidx.compose.runtime.MutableState r0, org.json.JSONObject r1) {
            DashboardScreen$lambda$63(r0, r1)
            return
    }

    public static final /* synthetic */ java.util.List access$DashboardScreen$lambda$65(androidx.compose.runtime.MutableState r0) {
            java.util.List r0 = DashboardScreen$lambda$65(r0)
            return r0
    }

    public static final /* synthetic */ void access$DashboardScreen$lambda$66(androidx.compose.runtime.MutableState r0, java.util.List r1) {
            DashboardScreen$lambda$66(r0, r1)
            return
    }

    public static final /* synthetic */ void access$DashboardScreen$lambda$69(androidx.compose.runtime.MutableState r0, boolean r1) {
            DashboardScreen$lambda$69(r0, r1)
            return
    }

    public static final /* synthetic */ java.lang.String access$DashboardScreen$lambda$71(androidx.compose.runtime.MutableState r0) {
            java.lang.String r0 = DashboardScreen$lambda$71(r0)
            return r0
    }

    public static final /* synthetic */ void access$DashboardScreen$lambda$72(androidx.compose.runtime.MutableState r0, java.lang.String r1) {
            DashboardScreen$lambda$72(r0, r1)
            return
    }

    public static final /* synthetic */ void access$ExpiredScreen$lambda$100(androidx.compose.runtime.MutableState r0, boolean r1) {
            ExpiredScreen$lambda$100(r0, r1)
            return
    }

    public static final /* synthetic */ boolean access$ExpiredScreen$lambda$99(androidx.compose.runtime.MutableState r0) {
            boolean r0 = ExpiredScreen$lambda$99(r0)
            return r0
    }

    public static final /* synthetic */ com.nexvo.mods.Screen access$NexvoRoot$lambda$5(androidx.compose.runtime.MutableState r0) {
            com.nexvo.mods.Screen r0 = NexvoRoot$lambda$5(r0)
            return r0
    }

    public static final /* synthetic */ void access$NexvoRoot$lambda$6(androidx.compose.runtime.MutableState r0, com.nexvo.mods.Screen r1) {
            NexvoRoot$lambda$6(r0, r1)
            return
    }

    public static final /* synthetic */ boolean access$PermsScreen$lambda$28(androidx.compose.runtime.MutableState r0) {
            boolean r0 = PermsScreen$lambda$28(r0)
            return r0
    }

    public static final /* synthetic */ boolean access$PermsScreen$lambda$31(androidx.compose.runtime.MutableState r0) {
            boolean r0 = PermsScreen$lambda$31(r0)
            return r0
    }

    public static final /* synthetic */ boolean access$PermsScreen$lambda$34(androidx.compose.runtime.MutableState r0) {
            boolean r0 = PermsScreen$lambda$34(r0)
            return r0
    }

    public static final /* synthetic */ void access$PermsScreen$lambda$35(androidx.compose.runtime.MutableState r0, boolean r1) {
            PermsScreen$lambda$35(r0, r1)
            return
    }

    public static final /* synthetic */ float access$TamperScreen$lambda$103(androidx.compose.runtime.State r0) {
            float r0 = TamperScreen$lambda$103(r0)
            return r0
    }

    public static final /* synthetic */ boolean access$VerifyScreen$lambda$23(androidx.compose.runtime.MutableState r0) {
            boolean r0 = VerifyScreen$lambda$23(r0)
            return r0
    }

    public static final /* synthetic */ void access$VerifyScreen$lambda$24(androidx.compose.runtime.MutableState r0, boolean r1) {
            VerifyScreen$lambda$24(r0, r1)
            return
    }

    public static final /* synthetic */ java.util.List access$getREGIONS$p() {
            java.util.List<java.lang.String> r0 = com.nexvo.mods.MainActivityKt.REGIONS
            return r0
    }

    public static final java.lang.String appVersion(android.content.Context r3) {
            java.lang.String r0 = "2.0.3"
            java.lang.String r1 = "ctx"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            android.content.pm.PackageManager r1 = r3.getPackageManager()     // Catch: java.lang.Exception -> L1a
            java.lang.String r3 = r3.getPackageName()     // Catch: java.lang.Exception -> L1a
            r2 = 0
            android.content.pm.PackageInfo r3 = r1.getPackageInfo(r3, r2)     // Catch: java.lang.Exception -> L1a
            java.lang.String r3 = r3.versionName     // Catch: java.lang.Exception -> L1a
            if (r3 != 0) goto L19
            goto L1a
        L19:
            r0 = r3
        L1a:
            return r0
    }

    public static final long getAmberC() {
            long r0 = com.nexvo.mods.MainActivityKt.AmberC
            return r0
    }

    public static final long getBg() {
            long r0 = com.nexvo.mods.MainActivityKt.Bg
            return r0
    }

    public static final long getCardBg() {
            long r0 = com.nexvo.mods.MainActivityKt.CardBg
            return r0
    }

    public static final long getCardBg2() {
            long r0 = com.nexvo.mods.MainActivityKt.CardBg2
            return r0
    }

    public static final long getCyanC() {
            long r0 = com.nexvo.mods.MainActivityKt.CyanC
            return r0
    }

    public static final long getGreenC() {
            long r0 = com.nexvo.mods.MainActivityKt.GreenC
            return r0
    }

    public static final long getLineC() {
            long r0 = com.nexvo.mods.MainActivityKt.LineC
            return r0
    }

    public static final long getMutC() {
            long r0 = com.nexvo.mods.MainActivityKt.MutC
            return r0
    }

    public static final long getRedC() {
            long r0 = com.nexvo.mods.MainActivityKt.RedC
            return r0
    }

    public static final long getTxtC() {
            long r0 = com.nexvo.mods.MainActivityKt.TxtC
            return r0
    }

    public static final long getVioletC() {
            long r0 = com.nexvo.mods.MainActivityKt.VioletC
            return r0
    }

    public static final boolean hasNotifPermission(android.content.Context r3) {
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            r2 = 1
            if (r0 < r1) goto L17
            r0 = 0
            java.lang.String r1 = "android.permission.POST_NOTIFICATIONS"
            int r3 = r3.checkSelfPermission(r1)     // Catch: java.lang.Exception -> L16
            if (r3 != 0) goto L16
            goto L17
        L16:
            r2 = r0
        L17:
            return r2
    }

    public static final boolean isBatteryIgnoring(android.content.Context r2) {
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "power"
            java.lang.Object r0 = r2.getSystemService(r0)     // Catch: java.lang.Exception -> L1b
            java.lang.String r1 = "null cannot be cast to non-null type android.os.PowerManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)     // Catch: java.lang.Exception -> L1b
            android.os.PowerManager r0 = (android.os.PowerManager) r0     // Catch: java.lang.Exception -> L1b
            java.lang.String r2 = r2.getPackageName()     // Catch: java.lang.Exception -> L1b
            boolean r2 = r0.isIgnoringBatteryOptimizations(r2)     // Catch: java.lang.Exception -> L1b
            goto L1c
        L1b:
            r2 = 0
        L1c:
            return r2
    }

    public static final void openUrl(android.content.Context r2, java.lang.String r3) {
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Exception -> L23
            java.lang.String r1 = "android.intent.action.VIEW"
            android.net.Uri r3 = android.net.Uri.parse(r3)     // Catch: java.lang.Exception -> L23
            r0.<init>(r1, r3)     // Catch: java.lang.Exception -> L23
            r3 = 268435456(0x10000000, float:2.524355E-29)
            android.content.Intent r3 = r0.addFlags(r3)     // Catch: java.lang.Exception -> L23
            java.lang.String r0 = "addFlags(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)     // Catch: java.lang.Exception -> L23
            r2.startActivity(r3)     // Catch: java.lang.Exception -> L23
        L23:
            return
    }

    public static final void startEngineService(android.content.Context r3) {
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Exception -> L19
            java.lang.Class<com.nexvo.mods.NexvoService> r1 = com.nexvo.mods.NexvoService.class
            r0.<init>(r3, r1)     // Catch: java.lang.Exception -> L19
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L19
            r2 = 26
            if (r1 < r2) goto L16
            r3.startForegroundService(r0)     // Catch: java.lang.Exception -> L19
            goto L19
        L16:
            r3.startService(r0)     // Catch: java.lang.Exception -> L19
        L19:
            return
    }
}
