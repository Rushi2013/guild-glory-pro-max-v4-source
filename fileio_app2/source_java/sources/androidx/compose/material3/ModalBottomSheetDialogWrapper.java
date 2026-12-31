package androidx.compose.material3;
/* compiled from: ModalBottomSheet.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B_\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u0018J\b\u0010\"\u001a\u00020\u0005H\u0016J\u0006\u0010#\u001a\u00020\u0005J\u0010\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020&H\u0016J&\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)2\u0011\u0010*\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b+¢\u0006\u0002\u0010,J\u0010\u0010-\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u000200H\u0002J$\u00101\u001a\u00020\u00052\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\u00020\u001cX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001dR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00062"}, d2 = {"Landroidx/compose/material3/ModalBottomSheetDialogWrapper;", "Landroidx/activity/ComponentDialog;", "Landroidx/compose/ui/platform/ViewRootForInspector;", "onDismissRequest", "Lkotlin/Function0;", "", "properties", "Landroidx/compose/material3/ModalBottomSheetProperties;", "composeView", "Landroid/view/View;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "density", "Landroidx/compose/ui/unit/Density;", "dialogId", "Ljava/util/UUID;", "predictiveBackProgress", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "darkThemeEnabled", "", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/ModalBottomSheetProperties;Landroid/view/View;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;Ljava/util/UUID;Landroidx/compose/animation/core/Animatable;Lkotlinx/coroutines/CoroutineScope;Z)V", "dialogLayout", "Landroidx/compose/material3/ModalBottomSheetDialogLayout;", "maxSupportedElevation", "Landroidx/compose/ui/unit/Dp;", "F", "subCompositionView", "Landroidx/compose/ui/platform/AbstractComposeView;", "getSubCompositionView", "()Landroidx/compose/ui/platform/AbstractComposeView;", "cancel", "disposeComposition", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "setContent", "parentComposition", "Landroidx/compose/runtime/CompositionContext;", "children", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;)V", "setLayoutDirection", "setSecurePolicy", "securePolicy", "Landroidx/compose/ui/window/SecureFlagPolicy;", "updateParameters", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ModalBottomSheetDialogWrapper extends androidx.activity.ComponentDialog implements androidx.compose.ui.platform.ViewRootForInspector {
    private final android.view.View composeView;
    private final androidx.compose.material3.ModalBottomSheetDialogLayout dialogLayout;
    private final float maxSupportedElevation;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onDismissRequest;
    private androidx.compose.material3.ModalBottomSheetProperties properties;


    /* compiled from: ModalBottomSheet.android.kt */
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
                androidx.compose.material3.ModalBottomSheetDialogWrapper.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public ModalBottomSheetDialogWrapper(kotlin.jvm.functions.Function0<kotlin.Unit> r15, androidx.compose.material3.ModalBottomSheetProperties r16, android.view.View r17, androidx.compose.ui.unit.LayoutDirection r18, androidx.compose.ui.unit.Density r19, java.util.UUID r20, androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r21, kotlinx.coroutines.CoroutineScope r22, boolean r23) {
            r14 = this;
            r0 = r14
            android.view.ContextThemeWrapper r1 = new android.view.ContextThemeWrapper
            android.content.Context r2 = r17.getContext()
            int r3 = androidx.compose.material3.R.style.EdgeToEdgeFloatingDialogWindowTheme
            r1.<init>(r2, r3)
            android.content.Context r1 = (android.content.Context) r1
            r2 = 2
            r3 = 0
            r4 = 0
            r14.<init>(r1, r4, r2, r3)
            r1 = r15
            r0.onDismissRequest = r1
            r1 = r16
            r0.properties = r1
            r1 = r17
            r0.composeView = r1
            r2 = 8
            float r2 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            r0.maxSupportedElevation = r2
            android.view.Window r3 = r14.getWindow()
            if (r3 == 0) goto Lde
            r12 = 1
            r3.requestFeature(r12)
            r5 = 17170445(0x106000d, float:2.461195E-38)
            r3.setBackgroundDrawableResource(r5)
            androidx.core.view.WindowCompat.setDecorFitsSystemWindows(r3, r4)
            androidx.compose.material3.ModalBottomSheetDialogLayout r13 = new androidx.compose.material3.ModalBottomSheetDialogLayout
            android.content.Context r6 = r14.getContext()
            androidx.compose.material3.ModalBottomSheetProperties r5 = r0.properties
            boolean r8 = r5.getShouldDismissOnBackPress()
            kotlin.jvm.functions.Function0<kotlin.Unit> r9 = r0.onDismissRequest
            r5 = r13
            r7 = r3
            r10 = r21
            r11 = r22
            r5.<init>(r6, r7, r8, r9, r10, r11)
            int r5 = androidx.compose.ui.R.id.compose_view_saveable_id_tag
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Dialog:"
            r6.<init>(r7)
            r7 = r20
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            r13.setTag(r5, r6)
            r13.setClipChildren(r4)
            r4 = r19
            float r2 = r4.mo373toPx0680j_4(r2)
            r13.setElevation(r2)
            androidx.compose.material3.ModalBottomSheetDialogWrapper$1$2 r2 = new androidx.compose.material3.ModalBottomSheetDialogWrapper$1$2
            r2.<init>()
            android.view.ViewOutlineProvider r2 = (android.view.ViewOutlineProvider) r2
            r13.setOutlineProvider(r2)
            r0.dialogLayout = r13
            r2 = r13
            android.view.View r2 = (android.view.View) r2
            r14.setContentView(r2)
            r2 = r13
            android.view.View r2 = (android.view.View) r2
            androidx.lifecycle.LifecycleOwner r4 = androidx.lifecycle.ViewTreeLifecycleOwner.get(r17)
            androidx.lifecycle.ViewTreeLifecycleOwner.set(r2, r4)
            r2 = r13
            android.view.View r2 = (android.view.View) r2
            androidx.lifecycle.ViewModelStoreOwner r4 = androidx.lifecycle.ViewTreeViewModelStoreOwner.get(r17)
            androidx.lifecycle.ViewTreeViewModelStoreOwner.set(r2, r4)
            android.view.View r13 = (android.view.View) r13
            androidx.savedstate.SavedStateRegistryOwner r1 = androidx.savedstate.ViewTreeSavedStateRegistryOwner.get(r17)
            androidx.savedstate.ViewTreeSavedStateRegistryOwner.set(r13, r1)
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r0.onDismissRequest
            androidx.compose.material3.ModalBottomSheetProperties r2 = r0.properties
            r4 = r18
            r14.updateParameters(r1, r2, r4)
            android.view.View r1 = r3.getDecorView()
            androidx.core.view.WindowInsetsControllerCompat r1 = androidx.core.view.WindowCompat.getInsetsController(r3, r1)
            r2 = r23 ^ 1
            r1.setAppearanceLightStatusBars(r2)
            r2 = r23 ^ 1
            r1.setAppearanceLightNavigationBars(r2)
            androidx.activity.OnBackPressedDispatcher r1 = r14.getOnBackPressedDispatcher()
            r2 = r0
            androidx.lifecycle.LifecycleOwner r2 = (androidx.lifecycle.LifecycleOwner) r2
            androidx.compose.material3.ModalBottomSheetDialogWrapper$3 r3 = new androidx.compose.material3.ModalBottomSheetDialogWrapper$3
            r3.<init>(r14)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r4 = 2
            r5 = 0
            r6 = 0
            r15 = r1
            r16 = r2
            r17 = r6
            r18 = r3
            r19 = r4
            r20 = r5
            androidx.activity.OnBackPressedDispatcherKt.addCallback$default(r15, r16, r17, r18, r19, r20)
            return
        Lde:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Dialog has no window"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function0 access$getOnDismissRequest$p(androidx.compose.material3.ModalBottomSheetDialogWrapper r0) {
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.onDismissRequest
            return r0
    }

    public static final /* synthetic */ androidx.compose.material3.ModalBottomSheetProperties access$getProperties$p(androidx.compose.material3.ModalBottomSheetDialogWrapper r0) {
            androidx.compose.material3.ModalBottomSheetProperties r0 = r0.properties
            return r0
    }

    private final void setLayoutDirection(androidx.compose.ui.unit.LayoutDirection r4) {
            r3 = this;
            androidx.compose.material3.ModalBottomSheetDialogLayout r0 = r3.dialogLayout
            int[] r1 = androidx.compose.material3.ModalBottomSheetDialogWrapper.WhenMappings.$EnumSwitchMapping$0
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
            boolean r0 = androidx.compose.material3.ModalBottomSheet_androidKt.isFlagSecureEnabled(r0)
            boolean r3 = androidx.compose.material3.ModalBottomSheet_androidKt.access$shouldApplySecureFlag(r3, r0)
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
            androidx.compose.material3.ModalBottomSheetDialogLayout r0 = r1.dialogLayout
            r0.disposeComposition()
            return
    }

    @Override // androidx.compose.ui.platform.ViewRootForInspector
    public androidx.compose.ui.platform.AbstractComposeView getSubCompositionView() {
            r1 = this;
            androidx.compose.material3.ModalBottomSheetDialogLayout r0 = r1.dialogLayout
            androidx.compose.ui.platform.AbstractComposeView r0 = (androidx.compose.ui.platform.AbstractComposeView) r0
            return r0
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(android.view.MotionEvent r2) {
            r1 = this;
            boolean r2 = super.onTouchEvent(r2)
            if (r2 == 0) goto Lb
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onDismissRequest
            r0.invoke()
        Lb:
            return r2
    }

    public final void setContent(androidx.compose.runtime.CompositionContext r2, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r3) {
            r1 = this;
            androidx.compose.material3.ModalBottomSheetDialogLayout r0 = r1.dialogLayout
            r0.setContent(r2, r3)
            return
    }

    public final void updateParameters(kotlin.jvm.functions.Function0<kotlin.Unit> r1, androidx.compose.material3.ModalBottomSheetProperties r2, androidx.compose.ui.unit.LayoutDirection r3) {
            r0 = this;
            r0.onDismissRequest = r1
            r0.properties = r2
            androidx.compose.ui.window.SecureFlagPolicy r1 = r2.getSecurePolicy()
            r0.setSecurePolicy(r1)
            r0.setLayoutDirection(r3)
            android.view.Window r1 = r0.getWindow()
            if (r1 == 0) goto L18
            r2 = -1
            r1.setLayout(r2, r2)
        L18:
            android.view.Window r1 = r0.getWindow()
            if (r1 == 0) goto L2c
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 30
            if (r2 < r3) goto L27
            r2 = 48
            goto L29
        L27:
            r2 = 16
        L29:
            r1.setSoftInputMode(r2)
        L2c:
            return
    }
}
