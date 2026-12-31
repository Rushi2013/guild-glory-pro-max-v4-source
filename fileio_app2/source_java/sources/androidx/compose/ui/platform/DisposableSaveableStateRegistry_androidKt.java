package androidx.compose.ui.platform;
/* compiled from: DisposableSaveableStateRegistry.android.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0002\u001a\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000\u001a\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0000\u001a\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002\u001a \u0010\u0011\u001a\u00020\u0012*\u0016\u0012\u0004\u0012\u00020\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00140\u0013H\u0002\u001a\"\u0010\u0015\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0014\u0018\u00010\u0013*\u00020\u0012H\u0002\"\u001e\u0010\u0000\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004¨\u0006\u0016"}, d2 = {"AcceptableClasses", "", "Ljava/lang/Class;", "", "[Ljava/lang/Class;", "DisposableSaveableStateRegistry", "Landroidx/compose/ui/platform/DisposableSaveableStateRegistry;", "view", "Landroid/view/View;", "owner", "Landroidx/savedstate/SavedStateRegistryOwner;", "id", "", "savedStateRegistryOwner", "canBeSavedToBundle", "", "value", "toBundle", "Landroid/os/Bundle;", "", "", "toMap", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DisposableSaveableStateRegistry_androidKt {
    private static final java.lang.Class<? extends java.lang.Object>[] AcceptableClasses = null;

    public static /* synthetic */ android.os.Bundle $r8$lambda$vXWQ89TxHQ24MnxQcigE5jRzS1E(androidx.compose.runtime.saveable.SaveableStateRegistry r0) {
            android.os.Bundle r0 = DisposableSaveableStateRegistry$lambda$0(r0)
            return r0
    }

    static {
            r0 = 7
            java.lang.Class[] r0 = new java.lang.Class[r0]
            r1 = 0
            java.lang.Class<java.io.Serializable> r2 = java.io.Serializable.class
            r0[r1] = r2
            r1 = 1
            java.lang.Class<android.os.Parcelable> r2 = android.os.Parcelable.class
            r0[r1] = r2
            r1 = 2
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            r0[r1] = r2
            r1 = 3
            java.lang.Class<android.util.SparseArray> r2 = android.util.SparseArray.class
            r0[r1] = r2
            r1 = 4
            java.lang.Class<android.os.Binder> r2 = android.os.Binder.class
            r0[r1] = r2
            r1 = 5
            java.lang.Class<android.util.Size> r2 = android.util.Size.class
            r0[r1] = r2
            r1 = 6
            java.lang.Class<android.util.SizeF> r2 = android.util.SizeF.class
            r0[r1] = r2
            androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt.AcceptableClasses = r0
            return
    }

    public static final androidx.compose.ui.platform.DisposableSaveableStateRegistry DisposableSaveableStateRegistry(android.view.View r2, androidx.savedstate.SavedStateRegistryOwner r3) {
            android.view.ViewParent r2 = r2.getParent()
            java.lang.String r0 = "null cannot be cast to non-null type android.view.View"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            android.view.View r2 = (android.view.View) r2
            int r0 = androidx.compose.ui.R.id.compose_view_saveable_id_tag
            java.lang.Object r0 = r2.getTag(r0)
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L18
            java.lang.String r0 = (java.lang.String) r0
            goto L19
        L18:
            r0 = 0
        L19:
            if (r0 != 0) goto L23
            int r2 = r2.getId()
            java.lang.String r0 = java.lang.String.valueOf(r2)
        L23:
            androidx.compose.ui.platform.DisposableSaveableStateRegistry r2 = DisposableSaveableStateRegistry(r0, r3)
            return r2
    }

    public static final androidx.compose.ui.platform.DisposableSaveableStateRegistry DisposableSaveableStateRegistry(java.lang.String r4, androidx.savedstate.SavedStateRegistryOwner r5) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<androidx.compose.runtime.saveable.SaveableStateRegistry> r1 = androidx.compose.runtime.saveable.SaveableStateRegistry.class
            java.lang.String r1 = r1.getSimpleName()
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 58
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r4 = r4.toString()
            androidx.savedstate.SavedStateRegistry r5 = r5.getSavedStateRegistry()
            android.os.Bundle r0 = r5.consumeRestoredStateForKey(r4)
            if (r0 == 0) goto L2c
            java.util.Map r0 = toMap(r0)
            goto L2d
        L2c:
            r0 = 0
        L2d:
            androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$saveableStateRegistry$1 r1 = androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$saveableStateRegistry$1.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.SaveableStateRegistry r0 = androidx.compose.runtime.saveable.SaveableStateRegistryKt.SaveableStateRegistry(r0, r1)
            androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt$$ExternalSyntheticLambda0 r1 = new androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt$$ExternalSyntheticLambda0     // Catch: java.lang.IllegalArgumentException -> L3f
            r1.<init>(r0)     // Catch: java.lang.IllegalArgumentException -> L3f
            r5.registerSavedStateProvider(r4, r1)     // Catch: java.lang.IllegalArgumentException -> L3f
            r1 = 1
            goto L40
        L3f:
            r1 = 0
        L40:
            androidx.compose.ui.platform.DisposableSaveableStateRegistry r2 = new androidx.compose.ui.platform.DisposableSaveableStateRegistry
            androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$1 r3 = new androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$1
            r3.<init>(r1, r5, r4)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r2.<init>(r0, r3)
            return r2
    }

    private static final android.os.Bundle DisposableSaveableStateRegistry$lambda$0(androidx.compose.runtime.saveable.SaveableStateRegistry r0) {
            java.util.Map r0 = r0.performSave()
            android.os.Bundle r0 = toBundle(r0)
            return r0
    }

    public static final /* synthetic */ boolean access$canBeSavedToBundle(java.lang.Object r0) {
            boolean r0 = canBeSavedToBundle(r0)
            return r0
    }

    private static final boolean canBeSavedToBundle(java.lang.Object r6) {
            boolean r0 = r6 instanceof androidx.compose.runtime.snapshots.SnapshotMutableState
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L34
            androidx.compose.runtime.snapshots.SnapshotMutableState r6 = (androidx.compose.runtime.snapshots.SnapshotMutableState) r6
            androidx.compose.runtime.SnapshotMutationPolicy r0 = r6.getPolicy()
            androidx.compose.runtime.SnapshotMutationPolicy r3 = androidx.compose.runtime.SnapshotStateKt.neverEqualPolicy()
            if (r0 == r3) goto L28
            androidx.compose.runtime.SnapshotMutationPolicy r0 = r6.getPolicy()
            androidx.compose.runtime.SnapshotMutationPolicy r3 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
            if (r0 == r3) goto L28
            androidx.compose.runtime.SnapshotMutationPolicy r0 = r6.getPolicy()
            androidx.compose.runtime.SnapshotMutationPolicy r3 = androidx.compose.runtime.SnapshotStateKt.referentialEqualityPolicy()
            if (r0 != r3) goto L27
            goto L28
        L27:
            return r2
        L28:
            java.lang.Object r6 = r6.getValue()
            if (r6 != 0) goto L2f
            goto L33
        L2f:
            boolean r1 = canBeSavedToBundle(r6)
        L33:
            return r1
        L34:
            boolean r0 = r6 instanceof kotlin.Function
            if (r0 == 0) goto L3d
            boolean r0 = r6 instanceof java.io.Serializable
            if (r0 == 0) goto L3d
            return r2
        L3d:
            java.lang.Class<? extends java.lang.Object>[] r0 = androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt.AcceptableClasses
            int r3 = r0.length
            r4 = r2
        L41:
            if (r4 >= r3) goto L4f
            r5 = r0[r4]
            boolean r5 = r5.isInstance(r6)
            if (r5 == 0) goto L4c
            return r1
        L4c:
            int r4 = r4 + 1
            goto L41
        L4f:
            return r2
    }

    private static final android.os.Bundle toBundle(java.util.Map<java.lang.String, ? extends java.util.List<? extends java.lang.Object>> r4) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        Ld:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L38
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            boolean r3 = r1 instanceof java.util.ArrayList
            if (r3 == 0) goto L2c
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            goto L34
        L2c:
            java.util.ArrayList r3 = new java.util.ArrayList
            java.util.Collection r1 = (java.util.Collection) r1
            r3.<init>(r1)
            r1 = r3
        L34:
            r0.putParcelableArrayList(r2, r1)
            goto Ld
        L38:
            return r0
    }

    private static final java.util.Map<java.lang.String, java.util.List<java.lang.Object>> toMap(android.os.Bundle r5) {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            java.util.Set r1 = r5.keySet()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L11:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2a
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.util.ArrayList r3 = r5.getParcelableArrayList(r2)
            java.lang.String r4 = "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
            r0.put(r2, r3)
            goto L11
        L2a:
            return r0
    }
}
