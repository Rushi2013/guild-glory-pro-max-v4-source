package androidx.compose.ui.viewinterop;

import android.view.View;
/* compiled from: AndroidView.android.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\u00020\u0004BI\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011BG\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0012\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0015J\b\u0010/\u001a\u00020\u0019H\u0002J\b\u00100\u001a\u00020\u0019H\u0002R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R<\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00190\b2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00190\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR<\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00190\b2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00190\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\"\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u0018\u001a\u0004\u0018\u00010\"@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00028\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010(R<\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00190\b2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00190\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001c\"\u0004\b+\u0010\u001eR\u0014\u0010,\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00061"}, d2 = {"Landroidx/compose/ui/viewinterop/ViewFactoryHolder;", "T", "Landroid/view/View;", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroidx/compose/ui/platform/ViewRootForInspector;", "context", "Landroid/content/Context;", "factory", "Lkotlin/Function1;", "parentContext", "Landroidx/compose/runtime/CompositionContext;", "saveStateRegistry", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "compositeKeyHash", "", "owner", "Landroidx/compose/ui/node/Owner;", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/CompositionContext;Landroidx/compose/runtime/saveable/SaveableStateRegistry;ILandroidx/compose/ui/node/Owner;)V", "typedView", "dispatcher", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "(Landroid/content/Context;Landroidx/compose/runtime/CompositionContext;Landroid/view/View;Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;Landroidx/compose/runtime/saveable/SaveableStateRegistry;ILandroidx/compose/ui/node/Owner;)V", "getDispatcher", "()Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "value", "", "releaseBlock", "getReleaseBlock", "()Lkotlin/jvm/functions/Function1;", "setReleaseBlock", "(Lkotlin/jvm/functions/Function1;)V", "resetBlock", "getResetBlock", "setResetBlock", "Landroidx/compose/runtime/saveable/SaveableStateRegistry$Entry;", "savableRegistryEntry", "setSavableRegistryEntry", "(Landroidx/compose/runtime/saveable/SaveableStateRegistry$Entry;)V", "saveStateKey", "", "Landroid/view/View;", "updateBlock", "getUpdateBlock", "setUpdateBlock", "viewRoot", "getViewRoot", "()Landroid/view/View;", "registerSaveStateProvider", "unregisterSaveStateProvider", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ViewFactoryHolder<T extends android.view.View> extends androidx.compose.ui.viewinterop.AndroidViewHolder implements androidx.compose.ui.platform.ViewRootForInspector {
    public static final int $stable = 8;
    private final int compositeKeyHash;
    private final androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher dispatcher;
    private kotlin.jvm.functions.Function1<? super T, kotlin.Unit> releaseBlock;
    private kotlin.jvm.functions.Function1<? super T, kotlin.Unit> resetBlock;
    private androidx.compose.runtime.saveable.SaveableStateRegistry.Entry savableRegistryEntry;
    private final java.lang.String saveStateKey;
    private final androidx.compose.runtime.saveable.SaveableStateRegistry saveStateRegistry;
    private final T typedView;
    private kotlin.jvm.functions.Function1<? super T, kotlin.Unit> updateBlock;

    static {
            return
    }

    private ViewFactoryHolder(android.content.Context r8, androidx.compose.runtime.CompositionContext r9, T r10, androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r11, androidx.compose.runtime.saveable.SaveableStateRegistry r12, int r13, androidx.compose.ui.node.Owner r14) {
            r7 = this;
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r13
            r4 = r11
            r5 = r10
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.typedView = r10
            r7.dispatcher = r11
            r7.saveStateRegistry = r12
            r7.compositeKeyHash = r13
            r8 = 0
            r7.setClipChildren(r8)
            java.lang.String r8 = java.lang.String.valueOf(r13)
            r7.saveStateKey = r8
            r9 = 0
            if (r12 == 0) goto L24
            java.lang.Object r8 = r12.consumeRestored(r8)
            goto L25
        L24:
            r8 = r9
        L25:
            boolean r11 = r8 instanceof android.util.SparseArray
            if (r11 == 0) goto L2c
            r9 = r8
            android.util.SparseArray r9 = (android.util.SparseArray) r9
        L2c:
            if (r9 == 0) goto L31
            r10.restoreHierarchyState(r9)
        L31:
            r7.registerSaveStateProvider()
            kotlin.jvm.functions.Function1 r8 = androidx.compose.ui.viewinterop.AndroidView_androidKt.getNoOpUpdate()
            r7.updateBlock = r8
            kotlin.jvm.functions.Function1 r8 = androidx.compose.ui.viewinterop.AndroidView_androidKt.getNoOpUpdate()
            r7.resetBlock = r8
            kotlin.jvm.functions.Function1 r8 = androidx.compose.ui.viewinterop.AndroidView_androidKt.getNoOpUpdate()
            r7.releaseBlock = r8
            return
    }

    /* synthetic */ ViewFactoryHolder(android.content.Context r10, androidx.compose.runtime.CompositionContext r11, android.view.View r12, androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r13, androidx.compose.runtime.saveable.SaveableStateRegistry r14, int r15, androidx.compose.ui.node.Owner r16, int r17, kotlin.jvm.internal.DefaultConstructorMarker r18) {
            r9 = this;
            r0 = r17 & 2
            if (r0 == 0) goto L7
            r0 = 0
            r3 = r0
            goto L8
        L7:
            r3 = r11
        L8:
            r0 = r17 & 8
            if (r0 == 0) goto L13
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = new androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher
            r0.<init>()
            r5 = r0
            goto L14
        L13:
            r5 = r13
        L14:
            r1 = r9
            r2 = r10
            r4 = r12
            r6 = r14
            r7 = r15
            r8 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public ViewFactoryHolder(android.content.Context r11, kotlin.jvm.functions.Function1<? super android.content.Context, ? extends T> r12, androidx.compose.runtime.CompositionContext r13, androidx.compose.runtime.saveable.SaveableStateRegistry r14, int r15, androidx.compose.ui.node.Owner r16) {
            r10 = this;
            r1 = r11
            r0 = r12
            java.lang.Object r0 = r12.invoke(r11)
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            r8 = 8
            r9 = 0
            r4 = 0
            r0 = r10
            r2 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public /* synthetic */ ViewFactoryHolder(android.content.Context r8, kotlin.jvm.functions.Function1 r9, androidx.compose.runtime.CompositionContext r10, androidx.compose.runtime.saveable.SaveableStateRegistry r11, int r12, androidx.compose.ui.node.Owner r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
            r7 = this;
            r14 = r14 & 4
            if (r14 == 0) goto L5
            r10 = 0
        L5:
            r3 = r10
            r0 = r7
            r1 = r8
            r2 = r9
            r4 = r11
            r5 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public static final /* synthetic */ android.view.View access$getTypedView$p(androidx.compose.ui.viewinterop.ViewFactoryHolder r0) {
            T extends android.view.View r0 = r0.typedView
            return r0
    }

    public static final /* synthetic */ void access$unregisterSaveStateProvider(androidx.compose.ui.viewinterop.ViewFactoryHolder r0) {
            r0.unregisterSaveStateProvider()
            return
    }

    private final void registerSaveStateProvider() {
            r3 = this;
            androidx.compose.runtime.saveable.SaveableStateRegistry r0 = r3.saveStateRegistry
            if (r0 == 0) goto L14
            java.lang.String r1 = r3.saveStateKey
            androidx.compose.ui.viewinterop.ViewFactoryHolder$registerSaveStateProvider$1 r2 = new androidx.compose.ui.viewinterop.ViewFactoryHolder$registerSaveStateProvider$1
            r2.<init>(r3)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            androidx.compose.runtime.saveable.SaveableStateRegistry$Entry r0 = r0.registerProvider(r1, r2)
            r3.setSavableRegistryEntry(r0)
        L14:
            return
    }

    private final void setSavableRegistryEntry(androidx.compose.runtime.saveable.SaveableStateRegistry.Entry r2) {
            r1 = this;
            androidx.compose.runtime.saveable.SaveableStateRegistry$Entry r0 = r1.savableRegistryEntry
            if (r0 == 0) goto L7
            r0.unregister()
        L7:
            r1.savableRegistryEntry = r2
            return
    }

    private final void unregisterSaveStateProvider() {
            r1 = this;
            r0 = 0
            r1.setSavableRegistryEntry(r0)
            return
    }

    public final androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher getDispatcher() {
            r1 = this;
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = r1.dispatcher
            return r0
    }

    public final kotlin.jvm.functions.Function1<T, kotlin.Unit> getReleaseBlock() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super T extends android.view.View, kotlin.Unit> r0 = r1.releaseBlock
            return r0
    }

    public final kotlin.jvm.functions.Function1<T, kotlin.Unit> getResetBlock() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super T extends android.view.View, kotlin.Unit> r0 = r1.resetBlock
            return r0
    }

    public final kotlin.jvm.functions.Function1<T, kotlin.Unit> getUpdateBlock() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super T extends android.view.View, kotlin.Unit> r0 = r1.updateBlock
            return r0
    }

    @Override // androidx.compose.ui.platform.ViewRootForInspector
    public android.view.View getViewRoot() {
            r1 = this;
            r0 = r1
            android.view.View r0 = (android.view.View) r0
            return r0
    }

    public final void setReleaseBlock(kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r1) {
            r0 = this;
            r0.releaseBlock = r1
            androidx.compose.ui.viewinterop.ViewFactoryHolder$releaseBlock$1 r1 = new androidx.compose.ui.viewinterop.ViewFactoryHolder$releaseBlock$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r0.setRelease(r1)
            return
    }

    public final void setResetBlock(kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r1) {
            r0 = this;
            r0.resetBlock = r1
            androidx.compose.ui.viewinterop.ViewFactoryHolder$resetBlock$1 r1 = new androidx.compose.ui.viewinterop.ViewFactoryHolder$resetBlock$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r0.setReset(r1)
            return
    }

    public final void setUpdateBlock(kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r1) {
            r0 = this;
            r0.updateBlock = r1
            androidx.compose.ui.viewinterop.ViewFactoryHolder$updateBlock$1 r1 = new androidx.compose.ui.viewinterop.ViewFactoryHolder$updateBlock$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r0.setUpdate(r1)
            return
    }
}
