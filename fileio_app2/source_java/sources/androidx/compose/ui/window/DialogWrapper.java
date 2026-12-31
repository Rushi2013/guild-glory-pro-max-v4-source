package androidx.compose.ui.window;
/* compiled from: AndroidDialog.android.kt */
@kotlin.Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B;\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\b\u0010\u001c\u001a\u00020\u0005H\u0016J\u0006\u0010\u001d\u001a\u00020\u0005J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016J&\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020$2\u0011\u0010%\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b&¢\u0006\u0002\u0010'J\u0010\u0010(\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020+H\u0002J$\u0010,\u001a\u00020\u00052\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\u00020\u0016X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0017R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006-"}, d2 = {"Landroidx/compose/ui/window/DialogWrapper;", "Landroidx/activity/ComponentDialog;", "Landroidx/compose/ui/platform/ViewRootForInspector;", "onDismissRequest", "Lkotlin/Function0;", "", "properties", "Landroidx/compose/ui/window/DialogProperties;", "composeView", "Landroid/view/View;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "density", "Landroidx/compose/ui/unit/Density;", "dialogId", "Ljava/util/UUID;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/DialogProperties;Landroid/view/View;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;Ljava/util/UUID;)V", "defaultSoftInputMode", "", "dialogLayout", "Landroidx/compose/ui/window/DialogLayout;", "maxSupportedElevation", "Landroidx/compose/ui/unit/Dp;", "F", "subCompositionView", "Landroidx/compose/ui/platform/AbstractComposeView;", "getSubCompositionView", "()Landroidx/compose/ui/platform/AbstractComposeView;", "cancel", "disposeComposition", "onTouchEvent", "", "event", "Landroid/view/MotionEvent;", "setContent", "parentComposition", "Landroidx/compose/runtime/CompositionContext;", "children", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;)V", "setLayoutDirection", "setSecurePolicy", "securePolicy", "Landroidx/compose/ui/window/SecureFlagPolicy;", "updateParameters", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DialogWrapper extends androidx.activity.ComponentDialog implements androidx.compose.ui.platform.ViewRootForInspector {
    private final android.view.View composeView;
    private final int defaultSoftInputMode;
    private final androidx.compose.ui.window.DialogLayout dialogLayout;
    private final float maxSupportedElevation;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onDismissRequest;
    private androidx.compose.ui.window.DialogProperties properties;


    /* compiled from: AndroidDialog.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.unit.LayoutDirection[] r0 = androidx.compose.ui.unit.LayoutDirection.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Ltr     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Rtl     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.window.DialogWrapper.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public DialogWrapper(kotlin.jvm.functions.Function0<kotlin.Unit> r7, androidx.compose.ui.window.DialogProperties r8, android.view.View r9, androidx.compose.ui.unit.LayoutDirection r10, androidx.compose.ui.unit.Density r11, java.util.UUID r12) {
            r6 = this;
            android.view.ContextThemeWrapper r0 = new android.view.ContextThemeWrapper
            android.content.Context r1 = r9.getContext()
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 31
            if (r2 >= r3) goto L16
            boolean r2 = r8.getDecorFitsSystemWindows()
            if (r2 == 0) goto L13
            goto L16
        L13:
            int r2 = androidx.compose.ui.R.style.FloatingDialogWindowTheme
            goto L18
        L16:
            int r2 = androidx.compose.ui.R.style.DialogWindowTheme
        L18:
            r0.<init>(r1, r2)
            android.content.Context r0 = (android.content.Context) r0
            r1 = 2
            r2 = 0
            r3 = 0
            r6.<init>(r0, r2, r1, r3)
            r6.onDismissRequest = r7
            r6.properties = r8
            r6.composeView = r9
            r7 = 8
            float r7 = (float) r7
            float r7 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r7)
            r6.maxSupportedElevation = r7
            android.view.Window r8 = r6.getWindow()
            if (r8 == 0) goto Ld8
            android.view.WindowManager$LayoutParams r0 = r8.getAttributes()
            int r0 = r0.softInputMode
            r0 = r0 & 240(0xf0, float:3.36E-43)
            r6.defaultSoftInputMode = r0
            r0 = 1
            r8.requestFeature(r0)
            r0 = 17170445(0x106000d, float:2.461195E-38)
            r8.setBackgroundDrawableResource(r0)
            androidx.compose.ui.window.DialogProperties r0 = r6.properties
            boolean r0 = r0.getDecorFitsSystemWindows()
            androidx.core.view.WindowCompat.setDecorFitsSystemWindows(r8, r0)
            androidx.compose.ui.window.DialogLayout r0 = new androidx.compose.ui.window.DialogLayout
            android.content.Context r1 = r6.getContext()
            r0.<init>(r1, r8)
            int r1 = androidx.compose.ui.R.id.compose_view_saveable_id_tag
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Dialog:"
            r4.<init>(r5)
            java.lang.StringBuilder r12 = r4.append(r12)
            java.lang.String r12 = r12.toString()
            r0.setTag(r1, r12)
            r0.setClipChildren(r2)
            float r7 = r11.mo373toPx0680j_4(r7)
            r0.setElevation(r7)
            androidx.compose.ui.window.DialogWrapper$1$2 r7 = new androidx.compose.ui.window.DialogWrapper$1$2
            r7.<init>()
            android.view.ViewOutlineProvider r7 = (android.view.ViewOutlineProvider) r7
            r0.setOutlineProvider(r7)
            r6.dialogLayout = r0
            android.view.View r7 = r8.getDecorView()
            boolean r8 = r7 instanceof android.view.ViewGroup
            if (r8 == 0) goto L93
            r3 = r7
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
        L93:
            if (r3 == 0) goto L98
            _init_$disableClipping(r3)
        L98:
            r7 = r0
            android.view.View r7 = (android.view.View) r7
            r6.setContentView(r7)
            r7 = r0
            android.view.View r7 = (android.view.View) r7
            androidx.lifecycle.LifecycleOwner r8 = androidx.lifecycle.ViewTreeLifecycleOwner.get(r9)
            androidx.lifecycle.ViewTreeLifecycleOwner.set(r7, r8)
            r7 = r0
            android.view.View r7 = (android.view.View) r7
            androidx.lifecycle.ViewModelStoreOwner r8 = androidx.lifecycle.ViewTreeViewModelStoreOwner.get(r9)
            androidx.lifecycle.ViewTreeViewModelStoreOwner.set(r7, r8)
            android.view.View r0 = (android.view.View) r0
            androidx.savedstate.SavedStateRegistryOwner r7 = androidx.savedstate.ViewTreeSavedStateRegistryOwner.get(r9)
            androidx.savedstate.ViewTreeSavedStateRegistryOwner.set(r0, r7)
            kotlin.jvm.functions.Function0<kotlin.Unit> r7 = r6.onDismissRequest
            androidx.compose.ui.window.DialogProperties r8 = r6.properties
            r6.updateParameters(r7, r8, r10)
            androidx.activity.OnBackPressedDispatcher r0 = r6.getOnBackPressedDispatcher()
            r1 = r6
            androidx.lifecycle.LifecycleOwner r1 = (androidx.lifecycle.LifecycleOwner) r1
            androidx.compose.ui.window.DialogWrapper$2 r7 = new androidx.compose.ui.window.DialogWrapper$2
            r7.<init>(r6)
            r3 = r7
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r4 = 2
            r5 = 0
            r2 = 0
            androidx.activity.OnBackPressedDispatcherKt.addCallback$default(r0, r1, r2, r3, r4, r5)
            return
        Ld8:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Dialog has no window"
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
    }

    private static final void _init_$disableClipping(android.view.ViewGroup r4) {
            r0 = 0
            r4.setClipChildren(r0)
            boolean r1 = r4 instanceof androidx.compose.ui.window.DialogLayout
            if (r1 == 0) goto L9
            return
        L9:
            int r1 = r4.getChildCount()
        Ld:
            if (r0 >= r1) goto L23
            android.view.View r2 = r4.getChildAt(r0)
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L1a
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            goto L1b
        L1a:
            r2 = 0
        L1b:
            if (r2 == 0) goto L20
            _init_$disableClipping(r2)
        L20:
            int r0 = r0 + 1
            goto Ld
        L23:
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function0 access$getOnDismissRequest$p(androidx.compose.ui.window.DialogWrapper r0) {
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.onDismissRequest
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.window.DialogProperties access$getProperties$p(androidx.compose.ui.window.DialogWrapper r0) {
            androidx.compose.ui.window.DialogProperties r0 = r0.properties
            return r0
    }

    private final void setLayoutDirection(androidx.compose.ui.unit.LayoutDirection r4) {
            r3 = this;
            androidx.compose.ui.window.DialogLayout r0 = r3.dialogLayout
            int[] r1 = androidx.compose.ui.window.DialogWrapper.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r1[r4]
            r1 = 1
            if (r4 == r1) goto L17
            r2 = 2
            if (r4 != r2) goto L11
            goto L18
        L11:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L17:
            r1 = 0
        L18:
            r0.setLayoutDirection(r1)
            return
    }

    private final void setSecurePolicy(androidx.compose.ui.window.SecureFlagPolicy r3) {
            r2 = this;
            android.view.View r0 = r2.composeView
            boolean r0 = androidx.compose.ui.window.AndroidPopup_androidKt.isFlagSecureEnabled(r0)
            boolean r3 = androidx.compose.ui.window.SecureFlagPolicy_androidKt.shouldApplySecureFlag(r3, r0)
            android.view.Window r0 = r2.getWindow()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1 = 8192(0x2000, float:1.148E-41)
            if (r3 == 0) goto L17
            r3 = r1
            goto L19
        L17:
            r3 = -8193(0xffffffffffffdfff, float:NaN)
        L19:
            r0.setFlags(r3, r1)
            return
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
            r0 = this;
            return
    }

    public final void disposeComposition() {
            r1 = this;
            androidx.compose.ui.window.DialogLayout r0 = r1.dialogLayout
            r0.disposeComposition()
            return
    }

    @Override // androidx.compose.ui.platform.ViewRootForInspector
    public androidx.compose.ui.platform.AbstractComposeView getSubCompositionView() {
            r1 = this;
            androidx.compose.ui.window.DialogLayout r0 = r1.dialogLayout
            androidx.compose.ui.platform.AbstractComposeView r0 = (androidx.compose.ui.platform.AbstractComposeView) r0
            return r0
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(android.view.MotionEvent r2) {
            r1 = this;
            boolean r2 = super.onTouchEvent(r2)
            if (r2 == 0) goto L13
            androidx.compose.ui.window.DialogProperties r0 = r1.properties
            boolean r0 = r0.getDismissOnClickOutside()
            if (r0 == 0) goto L13
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onDismissRequest
            r0.invoke()
        L13:
            return r2
    }

    public final void setContent(androidx.compose.runtime.CompositionContext r2, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r3) {
            r1 = this;
            androidx.compose.ui.window.DialogLayout r0 = r1.dialogLayout
            r0.setContent(r2, r3)
            return
    }

    public final void updateParameters(kotlin.jvm.functions.Function0<kotlin.Unit> r1, androidx.compose.ui.window.DialogProperties r2, androidx.compose.ui.unit.LayoutDirection r3) {
            r0 = this;
            r0.onDismissRequest = r1
            r0.properties = r2
            androidx.compose.ui.window.SecureFlagPolicy r1 = r2.getSecurePolicy()
            r0.setSecurePolicy(r1)
            r0.setLayoutDirection(r3)
            boolean r1 = r2.getUsePlatformDefaultWidth()
            if (r1 == 0) goto L26
            androidx.compose.ui.window.DialogLayout r1 = r0.dialogLayout
            boolean r1 = r1.getUsePlatformDefaultWidth()
            if (r1 != 0) goto L26
            android.view.Window r1 = r0.getWindow()
            if (r1 == 0) goto L26
            r3 = -2
            r1.setLayout(r3, r3)
        L26:
            androidx.compose.ui.window.DialogLayout r1 = r0.dialogLayout
            boolean r3 = r2.getUsePlatformDefaultWidth()
            r1.setUsePlatformDefaultWidth(r3)
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 31
            if (r1 >= r3) goto L52
            boolean r1 = r2.getDecorFitsSystemWindows()
            if (r1 == 0) goto L47
            android.view.Window r1 = r0.getWindow()
            if (r1 == 0) goto L52
            int r2 = r0.defaultSoftInputMode
            r1.setSoftInputMode(r2)
            goto L52
        L47:
            android.view.Window r1 = r0.getWindow()
            if (r1 == 0) goto L52
            r2 = 16
            r1.setSoftInputMode(r2)
        L52:
            return
    }
}
