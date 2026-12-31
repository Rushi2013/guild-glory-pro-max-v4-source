package androidx.compose.runtime.saveable;
/* compiled from: SaveableStateHolder.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB/\u0012(\b\u0002\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u00050\u0003¢\u0006\u0002\u0010\bJ(\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00042\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00120\u0015¢\u0006\u0002\b\u0016H\u0017¢\u0006\u0002\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0004H\u0016J*\u0010\u0019\u001a$\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0005\u0018\u00010\u0003H\u0002R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u00060\u0010R\u00020\u00000\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/saveable/SaveableStateHolderImpl;", "Landroidx/compose/runtime/saveable/SaveableStateHolder;", "savedStates", "", "", "", "", "", "(Ljava/util/Map;)V", "parentSaveableStateRegistry", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "getParentSaveableStateRegistry", "()Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "setParentSaveableStateRegistry", "(Landroidx/compose/runtime/saveable/SaveableStateRegistry;)V", "registryHolders", "Landroidx/compose/runtime/saveable/SaveableStateHolderImpl$RegistryHolder;", "SaveableStateProvider", "", "key", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "removeState", "saveAll", "Companion", "RegistryHolder", "runtime-saveable_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SaveableStateHolderImpl implements androidx.compose.runtime.saveable.SaveableStateHolder {
    public static final androidx.compose.runtime.saveable.SaveableStateHolderImpl.Companion Companion = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.runtime.saveable.SaveableStateHolderImpl, ?> Saver = null;
    private androidx.compose.runtime.saveable.SaveableStateRegistry parentSaveableStateRegistry;
    private final java.util.Map<java.lang.Object, androidx.compose.runtime.saveable.SaveableStateHolderImpl.RegistryHolder> registryHolders;
    private final java.util.Map<java.lang.Object, java.util.Map<java.lang.String, java.util.List<java.lang.Object>>> savedStates;

    /* compiled from: SaveableStateHolder.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/runtime/saveable/SaveableStateHolderImpl$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/runtime/saveable/SaveableStateHolderImpl;", "getSaver", "()Landroidx/compose/runtime/saveable/Saver;", "runtime-saveable_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.runtime.saveable.SaveableStateHolderImpl, ?> getSaver() {
                r1 = this;
                androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaveableStateHolderImpl.access$getSaver$cp()
                return r0
        }
    }

    /* compiled from: SaveableStateHolder.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J.\u0010\u0010\u001a\u00020\u00112&\u0010\u0012\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0015\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00160\u00140\u0013R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0017"}, d2 = {"Landroidx/compose/runtime/saveable/SaveableStateHolderImpl$RegistryHolder;", "", "key", "(Landroidx/compose/runtime/saveable/SaveableStateHolderImpl;Ljava/lang/Object;)V", "getKey", "()Ljava/lang/Object;", "registry", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "getRegistry", "()Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "shouldSave", "", "getShouldSave", "()Z", "setShouldSave", "(Z)V", "saveTo", "", "map", "", "", "", "", "runtime-saveable_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public final class RegistryHolder {
        private final java.lang.Object key;
        private final androidx.compose.runtime.saveable.SaveableStateRegistry registry;
        private boolean shouldSave;
        final /* synthetic */ androidx.compose.runtime.saveable.SaveableStateHolderImpl this$0;

        public RegistryHolder(androidx.compose.runtime.saveable.SaveableStateHolderImpl r2, java.lang.Object r3) {
                r1 = this;
                r1.this$0 = r2
                r1.<init>()
                r1.key = r3
                r0 = 1
                r1.shouldSave = r0
                java.util.Map r0 = androidx.compose.runtime.saveable.SaveableStateHolderImpl.access$getSavedStates$p(r2)
                java.lang.Object r3 = r0.get(r3)
                java.util.Map r3 = (java.util.Map) r3
                androidx.compose.runtime.saveable.SaveableStateHolderImpl$RegistryHolder$registry$1 r0 = new androidx.compose.runtime.saveable.SaveableStateHolderImpl$RegistryHolder$registry$1
                r0.<init>(r2)
                kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
                androidx.compose.runtime.saveable.SaveableStateRegistry r2 = androidx.compose.runtime.saveable.SaveableStateRegistryKt.SaveableStateRegistry(r3, r0)
                r1.registry = r2
                return
        }

        public final java.lang.Object getKey() {
                r1 = this;
                java.lang.Object r0 = r1.key
                return r0
        }

        public final androidx.compose.runtime.saveable.SaveableStateRegistry getRegistry() {
                r1 = this;
                androidx.compose.runtime.saveable.SaveableStateRegistry r0 = r1.registry
                return r0
        }

        public final boolean getShouldSave() {
                r1 = this;
                boolean r0 = r1.shouldSave
                return r0
        }

        public final void saveTo(java.util.Map<java.lang.Object, java.util.Map<java.lang.String, java.util.List<java.lang.Object>>> r3) {
                r2 = this;
                boolean r0 = r2.shouldSave
                if (r0 == 0) goto L1b
                androidx.compose.runtime.saveable.SaveableStateRegistry r0 = r2.registry
                java.util.Map r0 = r0.performSave()
                boolean r1 = r0.isEmpty()
                if (r1 == 0) goto L16
                java.lang.Object r0 = r2.key
                r3.remove(r0)
                goto L1b
            L16:
                java.lang.Object r1 = r2.key
                r3.put(r1, r0)
            L1b:
                return
        }

        public final void setShouldSave(boolean r1) {
                r0 = this;
                r0.shouldSave = r1
                return
        }
    }

    static {
            androidx.compose.runtime.saveable.SaveableStateHolderImpl$Companion r0 = new androidx.compose.runtime.saveable.SaveableStateHolderImpl$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.runtime.saveable.SaveableStateHolderImpl.Companion = r0
            androidx.compose.runtime.saveable.SaveableStateHolderImpl$Companion$Saver$1 r0 = androidx.compose.runtime.saveable.SaveableStateHolderImpl$Companion$Saver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.runtime.saveable.SaveableStateHolderImpl$Companion$Saver$2 r1 = androidx.compose.runtime.saveable.SaveableStateHolderImpl$Companion$Saver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.runtime.saveable.SaveableStateHolderImpl.Saver = r0
            return
    }

    public SaveableStateHolderImpl() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public SaveableStateHolderImpl(java.util.Map<java.lang.Object, java.util.Map<java.lang.String, java.util.List<java.lang.Object>>> r1) {
            r0 = this;
            r0.<init>()
            r0.savedStates = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Map r1 = (java.util.Map) r1
            r0.registryHolders = r1
            return
    }

    public /* synthetic */ SaveableStateHolderImpl(java.util.Map r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto Lb
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Map r1 = (java.util.Map) r1
        Lb:
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ java.util.Map access$getRegistryHolders$p(androidx.compose.runtime.saveable.SaveableStateHolderImpl r0) {
            java.util.Map<java.lang.Object, androidx.compose.runtime.saveable.SaveableStateHolderImpl$RegistryHolder> r0 = r0.registryHolders
            return r0
    }

    public static final /* synthetic */ java.util.Map access$getSavedStates$p(androidx.compose.runtime.saveable.SaveableStateHolderImpl r0) {
            java.util.Map<java.lang.Object, java.util.Map<java.lang.String, java.util.List<java.lang.Object>>> r0 = r0.savedStates
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.Saver access$getSaver$cp() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.runtime.saveable.SaveableStateHolderImpl, ?> r0 = androidx.compose.runtime.saveable.SaveableStateHolderImpl.Saver
            return r0
    }

    public static final /* synthetic */ java.util.Map access$saveAll(androidx.compose.runtime.saveable.SaveableStateHolderImpl r0) {
            java.util.Map r0 = r0.saveAll()
            return r0
    }

    private final java.util.Map<java.lang.Object, java.util.Map<java.lang.String, java.util.List<java.lang.Object>>> saveAll() {
            r3 = this;
            java.util.Map<java.lang.Object, java.util.Map<java.lang.String, java.util.List<java.lang.Object>>> r0 = r3.savedStates
            java.util.Map r0 = kotlin.collections.MapsKt.toMutableMap(r0)
            java.util.Map<java.lang.Object, androidx.compose.runtime.saveable.SaveableStateHolderImpl$RegistryHolder> r1 = r3.registryHolders
            java.util.Collection r1 = r1.values()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L12:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L22
            java.lang.Object r2 = r1.next()
            androidx.compose.runtime.saveable.SaveableStateHolderImpl$RegistryHolder r2 = (androidx.compose.runtime.saveable.SaveableStateHolderImpl.RegistryHolder) r2
            r2.saveTo(r0)
            goto L12
        L22:
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L29
            r0 = 0
        L29:
            return r0
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateHolder
    public void SaveableStateProvider(java.lang.Object r6, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r7, androidx.compose.runtime.Composer r8, int r9) {
            r5 = this;
            r0 = -1198538093(0xffffffffb88fc293, float:-6.8550136E-5)
            androidx.compose.runtime.Composer r8 = r8.startRestartGroup(r0)
            java.lang.String r1 = "C(SaveableStateProvider)P(1)76@3032L923:SaveableStateHolder.kt#r2ddri"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r1)
            r1 = r9 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r8.changedInstance(r6)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r9
            goto L1c
        L1b:
            r1 = r9
        L1c:
            r2 = r9 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r8.changedInstance(r7)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r9 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L3c
            boolean r2 = r8.changedInstance(r5)
            if (r2 == 0) goto L39
            r2 = 256(0x100, float:3.59E-43)
            goto L3b
        L39:
            r2 = 128(0x80, float:1.8E-43)
        L3b:
            r1 = r1 | r2
        L3c:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 != r3) goto L4e
            boolean r2 = r8.getSkipping()
            if (r2 != 0) goto L49
            goto L4e
        L49:
            r8.skipToGroupEnd()
            goto L11a
        L4e:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L5a
            r2 = -1
            java.lang.String r3 = "androidx.compose.runtime.saveable.SaveableStateHolderImpl.SaveableStateProvider (SaveableStateHolder.kt:75)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L5a:
            r0 = 444418301(0x1a7d48fd, float:5.2378133E-23)
            java.lang.String r2 = "CC(ReusableContent)P(1)149@5444L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r2)
            r0 = 207(0xcf, float:2.9E-43)
            r8.startReusableGroup(r0, r6)
            r0 = 1358150931(0x50f3bd13, float:3.2714037E10)
            java.lang.String r2 = "C77@3088L321,84@3422L150,88@3608L337,88@3585L360:SaveableStateHolder.kt#r2ddri"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r2)
            r0 = -233283229(0xfffffffff2186163, float:-3.018205E30)
            java.lang.String r2 = "CC(remember):SaveableStateHolder.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r2)
            java.lang.Object r0 = r8.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r0 != r3) goto Lb7
            androidx.compose.runtime.saveable.SaveableStateRegistry r0 = r5.parentSaveableStateRegistry
            if (r0 == 0) goto L8c
            boolean r0 = r0.canBeSaved(r6)
            goto L8d
        L8c:
            r0 = 1
        L8d:
            if (r0 == 0) goto L98
            androidx.compose.runtime.saveable.SaveableStateHolderImpl$RegistryHolder r0 = new androidx.compose.runtime.saveable.SaveableStateHolderImpl$RegistryHolder
            r0.<init>(r5, r6)
            r8.updateRememberedValue(r0)
            goto Lb7
        L98:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Type of the key "
            r7.<init>(r8)
            java.lang.StringBuilder r6 = r7.append(r6)
            java.lang.String r7 = " is not supported. On Android you can only use types which can be stored inside the Bundle."
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        Lb7:
            androidx.compose.runtime.saveable.SaveableStateHolderImpl$RegistryHolder r0 = (androidx.compose.runtime.saveable.SaveableStateHolderImpl.RegistryHolder) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.runtime.saveable.SaveableStateRegistryKt.getLocalSaveableStateRegistry()
            androidx.compose.runtime.saveable.SaveableStateRegistry r4 = r0.getRegistry()
            androidx.compose.runtime.ProvidedValue r3 = r3.provides(r4)
            int r4 = androidx.compose.runtime.ProvidedValue.$stable
            r1 = r1 & 112(0x70, float:1.57E-43)
            r1 = r1 | r4
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r3, r7, r8, r1)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r3 = -233266573(0xfffffffff218a273, float:-3.023239E30)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r3, r2)
            boolean r2 = r8.changedInstance(r5)
            boolean r3 = r8.changedInstance(r6)
            r2 = r2 | r3
            boolean r3 = r8.changedInstance(r0)
            r2 = r2 | r3
            java.lang.Object r3 = r8.rememberedValue()
            if (r2 != 0) goto Lf4
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto Lff
        Lf4:
            androidx.compose.runtime.saveable.SaveableStateHolderImpl$SaveableStateProvider$1$1$1 r2 = new androidx.compose.runtime.saveable.SaveableStateHolderImpl$SaveableStateProvider$1$1$1
            r2.<init>(r5, r6, r0)
            r3 = r2
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r8.updateRememberedValue(r3)
        Lff:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r0 = 6
            androidx.compose.runtime.EffectsKt.DisposableEffect(r1, r3, r8, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r8.endReusableGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L11a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L11a:
            androidx.compose.runtime.ScopeUpdateScope r8 = r8.endRestartGroup()
            if (r8 == 0) goto L12a
            androidx.compose.runtime.saveable.SaveableStateHolderImpl$SaveableStateProvider$2 r0 = new androidx.compose.runtime.saveable.SaveableStateHolderImpl$SaveableStateProvider$2
            r0.<init>(r5, r6, r7, r9)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r8.updateScope(r0)
        L12a:
            return
    }

    public final androidx.compose.runtime.saveable.SaveableStateRegistry getParentSaveableStateRegistry() {
            r1 = this;
            androidx.compose.runtime.saveable.SaveableStateRegistry r0 = r1.parentSaveableStateRegistry
            return r0
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateHolder
    public void removeState(java.lang.Object r2) {
            r1 = this;
            java.util.Map<java.lang.Object, androidx.compose.runtime.saveable.SaveableStateHolderImpl$RegistryHolder> r0 = r1.registryHolders
            java.lang.Object r0 = r0.get(r2)
            androidx.compose.runtime.saveable.SaveableStateHolderImpl$RegistryHolder r0 = (androidx.compose.runtime.saveable.SaveableStateHolderImpl.RegistryHolder) r0
            if (r0 == 0) goto Lf
            r2 = 0
            r0.setShouldSave(r2)
            goto L14
        Lf:
            java.util.Map<java.lang.Object, java.util.Map<java.lang.String, java.util.List<java.lang.Object>>> r0 = r1.savedStates
            r0.remove(r2)
        L14:
            return
    }

    public final void setParentSaveableStateRegistry(androidx.compose.runtime.saveable.SaveableStateRegistry r1) {
            r0 = this;
            r0.parentSaveableStateRegistry = r1
            return
    }
}
