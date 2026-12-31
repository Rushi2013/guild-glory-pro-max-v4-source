package androidx.activity.compose;
/* compiled from: ComponentActivity.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a.\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0002\b\t¢\u0006\u0002\u0010\n\u001a\f\u0010\u000b\u001a\u00020\u0003*\u00020\u0004H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"DefaultActivityContentLayoutParams", "Landroid/view/ViewGroup$LayoutParams;", "setContent", "", "Landroidx/activity/ComponentActivity;", "parent", "Landroidx/compose/runtime/CompositionContext;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/activity/ComponentActivity;Landroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;)V", "setOwners", "activity-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ComponentActivityKt {
    private static final android.view.ViewGroup.LayoutParams DefaultActivityContentLayoutParams = null;

    static {
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r1 = -2
            r0.<init>(r1, r1)
            androidx.activity.compose.ComponentActivityKt.DefaultActivityContentLayoutParams = r0
            return
    }

    public static final void setContent(androidx.activity.ComponentActivity r7, androidx.compose.runtime.CompositionContext r8, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r9) {
            android.view.Window r0 = r7.getWindow()
            android.view.View r0 = r0.getDecorView()
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r0.findViewById(r1)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r1 = 0
            android.view.View r0 = r0.getChildAt(r1)
            boolean r1 = r0 instanceof androidx.compose.ui.platform.ComposeView
            if (r1 == 0) goto L1d
            androidx.compose.ui.platform.ComposeView r0 = (androidx.compose.ui.platform.ComposeView) r0
            goto L1e
        L1d:
            r0 = 0
        L1e:
            if (r0 == 0) goto L27
            r0.setParentCompositionContext(r8)
            r0.setContent(r9)
            goto L44
        L27:
            androidx.compose.ui.platform.ComposeView r0 = new androidx.compose.ui.platform.ComposeView
            r2 = r7
            android.content.Context r2 = (android.content.Context) r2
            r5 = 6
            r6 = 0
            r3 = 0
            r4 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            r0.setParentCompositionContext(r8)
            r0.setContent(r9)
            setOwners(r7)
            android.view.View r0 = (android.view.View) r0
            android.view.ViewGroup$LayoutParams r8 = androidx.activity.compose.ComponentActivityKt.DefaultActivityContentLayoutParams
            r7.setContentView(r0, r8)
        L44:
            return
    }

    public static /* synthetic */ void setContent$default(androidx.activity.ComponentActivity r0, androidx.compose.runtime.CompositionContext r1, kotlin.jvm.functions.Function2 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            setContent(r0, r1, r2)
            return
    }

    private static final void setOwners(androidx.activity.ComponentActivity r2) {
            android.view.Window r0 = r2.getWindow()
            android.view.View r0 = r0.getDecorView()
            androidx.lifecycle.LifecycleOwner r1 = androidx.lifecycle.ViewTreeLifecycleOwner.get(r0)
            if (r1 != 0) goto L14
            r1 = r2
            androidx.lifecycle.LifecycleOwner r1 = (androidx.lifecycle.LifecycleOwner) r1
            androidx.lifecycle.ViewTreeLifecycleOwner.set(r0, r1)
        L14:
            androidx.lifecycle.ViewModelStoreOwner r1 = androidx.lifecycle.ViewTreeViewModelStoreOwner.get(r0)
            if (r1 != 0) goto L20
            r1 = r2
            androidx.lifecycle.ViewModelStoreOwner r1 = (androidx.lifecycle.ViewModelStoreOwner) r1
            androidx.lifecycle.ViewTreeViewModelStoreOwner.set(r0, r1)
        L20:
            androidx.savedstate.SavedStateRegistryOwner r1 = androidx.savedstate.ViewTreeSavedStateRegistryOwner.get(r0)
            if (r1 != 0) goto L2b
            androidx.savedstate.SavedStateRegistryOwner r2 = (androidx.savedstate.SavedStateRegistryOwner) r2
            androidx.savedstate.ViewTreeSavedStateRegistryOwner.set(r0, r2)
        L2b:
            return
    }
}
