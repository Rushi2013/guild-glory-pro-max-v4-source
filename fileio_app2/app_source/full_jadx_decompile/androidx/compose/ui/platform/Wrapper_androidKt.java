package androidx.compose.ui.platform;
/* compiled from: Wrapper.android.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001\u001a0\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000fH\u0002¢\u0006\u0002\u0010\u0010\u001a,\u0010\u0011\u001a\u00020\t*\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00072\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000fH\u0000¢\u0006\u0002\u0010\u0013\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"DefaultLayoutParams", "Landroid/view/ViewGroup$LayoutParams;", "createSubcomposition", "Landroidx/compose/runtime/ReusableComposition;", "container", "Landroidx/compose/ui/node/LayoutNode;", "parent", "Landroidx/compose/runtime/CompositionContext;", "doSetContent", "Landroidx/compose/runtime/Composition;", "owner", "Landroidx/compose/ui/platform/AndroidComposeView;", "content", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/Composition;", "setContent", "Landroidx/compose/ui/platform/AbstractComposeView;", "(Landroidx/compose/ui/platform/AbstractComposeView;Landroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/Composition;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Wrapper_androidKt {
    private static final android.view.ViewGroup.LayoutParams DefaultLayoutParams = null;

    static {
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r1 = -2
            r0.<init>(r1, r1)
            androidx.compose.ui.platform.Wrapper_androidKt.DefaultLayoutParams = r0
            return
    }

    public static final androidx.compose.runtime.ReusableComposition createSubcomposition(androidx.compose.ui.node.LayoutNode r1, androidx.compose.runtime.CompositionContext r2) {
            androidx.compose.ui.node.UiApplier r0 = new androidx.compose.ui.node.UiApplier
            r0.<init>(r1)
            androidx.compose.runtime.Applier r0 = (androidx.compose.runtime.Applier) r0
            androidx.compose.runtime.ReusableComposition r1 = androidx.compose.runtime.CompositionKt.ReusableComposition(r0, r2)
            return r1
    }

    private static final androidx.compose.runtime.Composition doSetContent(androidx.compose.ui.platform.AndroidComposeView r3, androidx.compose.runtime.CompositionContext r4, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r5) {
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto L1e
            int r0 = androidx.compose.ui.R.id.inspection_slot_table_set
            java.lang.Object r0 = r3.getTag(r0)
            if (r0 != 0) goto L1e
            int r0 = androidx.compose.ui.R.id.inspection_slot_table_set
            java.util.WeakHashMap r1 = new java.util.WeakHashMap
            r1.<init>()
            java.util.Map r1 = (java.util.Map) r1
            java.util.Set r1 = java.util.Collections.newSetFromMap(r1)
            r3.setTag(r0, r1)
        L1e:
            androidx.compose.ui.node.UiApplier r0 = new androidx.compose.ui.node.UiApplier
            androidx.compose.ui.node.LayoutNode r1 = r3.getRoot()
            r0.<init>(r1)
            androidx.compose.runtime.Applier r0 = (androidx.compose.runtime.Applier) r0
            androidx.compose.runtime.Composition r0 = androidx.compose.runtime.CompositionKt.Composition(r0, r4)
            android.view.View r1 = r3.getView()
            int r2 = androidx.compose.ui.R.id.wrapped_composition_tag
            java.lang.Object r1 = r1.getTag(r2)
            boolean r2 = r1 instanceof androidx.compose.ui.platform.WrappedComposition
            if (r2 == 0) goto L3e
            androidx.compose.ui.platform.WrappedComposition r1 = (androidx.compose.ui.platform.WrappedComposition) r1
            goto L3f
        L3e:
            r1 = 0
        L3f:
            if (r1 != 0) goto L4f
            androidx.compose.ui.platform.WrappedComposition r1 = new androidx.compose.ui.platform.WrappedComposition
            r1.<init>(r3, r0)
            android.view.View r0 = r3.getView()
            int r2 = androidx.compose.ui.R.id.wrapped_composition_tag
            r0.setTag(r2, r1)
        L4f:
            r1.setContent(r5)
            kotlin.coroutines.CoroutineContext r5 = r3.getCoroutineContext()
            kotlin.coroutines.CoroutineContext r0 = r4.getEffectCoroutineContext()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r5 != 0) goto L67
            kotlin.coroutines.CoroutineContext r4 = r4.getEffectCoroutineContext()
            r3.setCoroutineContext(r4)
        L67:
            androidx.compose.runtime.Composition r1 = (androidx.compose.runtime.Composition) r1
            return r1
    }

    public static final androidx.compose.runtime.Composition setContent(androidx.compose.ui.platform.AbstractComposeView r3, androidx.compose.runtime.CompositionContext r4, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r5) {
            androidx.compose.ui.platform.GlobalSnapshotManager r0 = androidx.compose.ui.platform.GlobalSnapshotManager.INSTANCE
            r0.ensureStarted()
            int r0 = r3.getChildCount()
            r1 = 0
            if (r0 <= 0) goto L19
            r0 = 0
            android.view.View r0 = r3.getChildAt(r0)
            boolean r2 = r0 instanceof androidx.compose.ui.platform.AndroidComposeView
            if (r2 == 0) goto L1c
            r1 = r0
            androidx.compose.ui.platform.AndroidComposeView r1 = (androidx.compose.ui.platform.AndroidComposeView) r1
            goto L1c
        L19:
            r3.removeAllViews()
        L1c:
            if (r1 != 0) goto L34
            androidx.compose.ui.platform.AndroidComposeView r1 = new androidx.compose.ui.platform.AndroidComposeView
            android.content.Context r0 = r3.getContext()
            kotlin.coroutines.CoroutineContext r2 = r4.getEffectCoroutineContext()
            r1.<init>(r0, r2)
            android.view.View r0 = r1.getView()
            android.view.ViewGroup$LayoutParams r2 = androidx.compose.ui.platform.Wrapper_androidKt.DefaultLayoutParams
            r3.addView(r0, r2)
        L34:
            androidx.compose.runtime.Composition r3 = doSetContent(r1, r4, r5)
            return r3
    }
}
