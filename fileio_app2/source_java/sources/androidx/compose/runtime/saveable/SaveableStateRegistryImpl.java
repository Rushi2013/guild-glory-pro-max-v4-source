package androidx.compose.runtime.saveable;
/* compiled from: SaveableStateRegistry.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u001c\u0010\u0002\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0018\u00010\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\u0010\u0010\u0007\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u0004H\u0016J\u001c\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u0003H\u0016J \u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00042\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000eH\u0016R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e0\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/runtime/saveable/SaveableStateRegistryImpl;", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "restored", "", "", "", "", "canBeSaved", "Lkotlin/Function1;", "", "(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "", "valueProviders", "", "Lkotlin/Function0;", "value", "consumeRestored", "key", "performSave", "registerProvider", "Landroidx/compose/runtime/saveable/SaveableStateRegistry$Entry;", "valueProvider", "runtime-saveable_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SaveableStateRegistryImpl implements androidx.compose.runtime.saveable.SaveableStateRegistry {
    private final kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Boolean> canBeSaved;
    private final java.util.Map<java.lang.String, java.util.List<java.lang.Object>> restored;
    private final java.util.Map<java.lang.String, java.util.List<kotlin.jvm.functions.Function0<java.lang.Object>>> valueProviders;

    public SaveableStateRegistryImpl(java.util.Map<java.lang.String, ? extends java.util.List<? extends java.lang.Object>> r1, kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Boolean> r2) {
            r0 = this;
            r0.<init>()
            r0.canBeSaved = r2
            if (r1 == 0) goto Ld
            java.util.Map r1 = kotlin.collections.MapsKt.toMutableMap(r1)
            if (r1 != 0) goto L14
        Ld:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Map r1 = (java.util.Map) r1
        L14:
            r0.restored = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Map r1 = (java.util.Map) r1
            r0.valueProviders = r1
            return
    }

    public static final /* synthetic */ java.util.Map access$getValueProviders$p(androidx.compose.runtime.saveable.SaveableStateRegistryImpl r0) {
            java.util.Map<java.lang.String, java.util.List<kotlin.jvm.functions.Function0<java.lang.Object>>> r0 = r0.valueProviders
            return r0
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public boolean canBeSaved(java.lang.Object r2) {
            r1 = this;
            kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Boolean> r0 = r1.canBeSaved
            java.lang.Object r2 = r0.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            return r2
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public java.lang.Object consumeRestored(java.lang.String r5) {
            r4 = this;
            java.util.Map<java.lang.String, java.util.List<java.lang.Object>> r0 = r4.restored
            java.lang.Object r0 = r0.remove(r5)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L2d
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L2d
            int r1 = r0.size()
            r2 = 1
            if (r1 <= r2) goto L27
            java.util.Map<java.lang.String, java.util.List<java.lang.Object>> r1 = r4.restored
            int r3 = r0.size()
            java.util.List r2 = r0.subList(r2, r3)
            r1.put(r5, r2)
        L27:
            r5 = 0
            java.lang.Object r5 = r0.get(r5)
            goto L2e
        L2d:
            r5 = 0
        L2e:
            return r5
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public java.util.Map<java.lang.String, java.util.List<java.lang.Object>> performSave() {
            r9 = this;
            java.util.Map<java.lang.String, java.util.List<java.lang.Object>> r0 = r9.restored
            java.util.Map r0 = kotlin.collections.MapsKt.toMutableMap(r0)
            java.util.Map<java.lang.String, java.util.List<kotlin.jvm.functions.Function0<java.lang.Object>>> r1 = r9.valueProviders
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L10:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L95
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            int r4 = r2.size()
            r5 = 0
            r6 = 1
            if (r4 != r6) goto L5c
            java.lang.Object r2 = r2.get(r5)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            java.lang.Object r2 = r2.invoke()
            if (r2 == 0) goto L10
            boolean r4 = r9.canBeSaved(r2)
            if (r4 == 0) goto L4e
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.util.ArrayList r2 = kotlin.collections.CollectionsKt.arrayListOf(r2)
            r0.put(r3, r2)
            goto L10
        L4e:
            java.lang.String r0 = androidx.compose.runtime.saveable.RememberSaveableKt.generateCannotBeSavedErrorMessage(r2)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L5c:
            int r4 = r2.size()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r4)
        L65:
            if (r5 >= r4) goto L8e
            java.lang.Object r7 = r2.get(r5)
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            java.lang.Object r7 = r7.invoke()
            if (r7 == 0) goto L88
            boolean r8 = r9.canBeSaved(r7)
            if (r8 == 0) goto L7a
            goto L88
        L7a:
            java.lang.String r0 = androidx.compose.runtime.saveable.RememberSaveableKt.generateCannotBeSavedErrorMessage(r7)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L88:
            r6.add(r7)
            int r5 = r5 + 1
            goto L65
        L8e:
            java.util.List r6 = (java.util.List) r6
            r0.put(r3, r6)
            goto L10
        L95:
            return r0
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public androidx.compose.runtime.saveable.SaveableStateRegistry.Entry registerProvider(java.lang.String r3, kotlin.jvm.functions.Function0<? extends java.lang.Object> r4) {
            r2 = this;
            r0 = r3
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = androidx.compose.runtime.saveable.SaveableStateRegistryKt.access$fastIsBlank(r0)
            if (r0 != 0) goto L28
            java.util.Map<java.lang.String, java.util.List<kotlin.jvm.functions.Function0<java.lang.Object>>> r0 = r2.valueProviders
            java.lang.Object r1 = r0.get(r3)
            if (r1 != 0) goto L1b
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            r0.put(r3, r1)
        L1b:
            java.util.List r1 = (java.util.List) r1
            r1.add(r4)
            androidx.compose.runtime.saveable.SaveableStateRegistryImpl$registerProvider$3 r0 = new androidx.compose.runtime.saveable.SaveableStateRegistryImpl$registerProvider$3
            r0.<init>(r2, r3, r4)
            androidx.compose.runtime.saveable.SaveableStateRegistry$Entry r0 = (androidx.compose.runtime.saveable.SaveableStateRegistry.Entry) r0
            return r0
        L28:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Registered key is empty or blank"
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }
}
