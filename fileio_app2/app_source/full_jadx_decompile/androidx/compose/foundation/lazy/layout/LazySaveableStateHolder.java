package androidx.compose.foundation.lazy.layout;
/* compiled from: LazySaveableStateHolder.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0001&B/\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001\u0012\u001c\u0010\u0004\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0018\u00010\u0005¢\u0006\u0002\u0010\tB\r\u0012\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0002\u0010\u000bJ(\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\b2\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00170\u001a¢\u0006\u0002\b\u001bH\u0017¢\u0006\u0002\u0010\u001cJ\u0011\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\bH\u0096\u0001J\u0013\u0010 \u001a\u0004\u0018\u00010\b2\u0006\u0010\u0018\u001a\u00020\u0006H\u0096\u0001J\u001c\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u0005H\u0016J!\u0010\"\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00062\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u001aH\u0096\u0001J\u0010\u0010%\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\bH\u0016R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\rX\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazySaveableStateHolder;", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "Landroidx/compose/runtime/saveable/SaveableStateHolder;", "parentRegistry", "restoredValues", "", "", "", "", "(Landroidx/compose/runtime/saveable/SaveableStateRegistry;Ljava/util/Map;)V", "wrappedRegistry", "(Landroidx/compose/runtime/saveable/SaveableStateRegistry;)V", "previouslyComposedKeys", "", "<set-?>", "wrappedHolder", "getWrappedHolder", "()Landroidx/compose/runtime/saveable/SaveableStateHolder;", "setWrappedHolder", "(Landroidx/compose/runtime/saveable/SaveableStateHolder;)V", "wrappedHolder$delegate", "Landroidx/compose/runtime/MutableState;", "SaveableStateProvider", "", "key", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "canBeSaved", "", "value", "consumeRestored", "performSave", "registerProvider", "Landroidx/compose/runtime/saveable/SaveableStateRegistry$Entry;", "valueProvider", "removeState", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LazySaveableStateHolder implements androidx.compose.runtime.saveable.SaveableStateRegistry, androidx.compose.runtime.saveable.SaveableStateHolder {
    public static final androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.Companion Companion = null;
    private final java.util.Set<java.lang.Object> previouslyComposedKeys;
    private final androidx.compose.runtime.MutableState wrappedHolder$delegate;
    private final androidx.compose.runtime.saveable.SaveableStateRegistry wrappedRegistry;


    /* compiled from: LazySaveableStateHolder.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0003\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b0\u00060\u00042\b\u0010\t\u001a\u0004\u0018\u00010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazySaveableStateHolder$Companion;", "", "()V", "saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/lazy/layout/LazySaveableStateHolder;", "", "", "", "parentRegistry", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.lazy.layout.LazySaveableStateHolder, java.util.Map<java.lang.String, java.util.List<java.lang.Object>>> saver(androidx.compose.runtime.saveable.SaveableStateRegistry r3) {
                r2 = this;
                androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$Companion$saver$1 r0 = androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$Companion$saver$1.INSTANCE
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$Companion$saver$2 r1 = new androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$Companion$saver$2
                r1.<init>(r3)
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                androidx.compose.runtime.saveable.Saver r3 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
                return r3
        }
    }

    static {
            androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$Companion r0 = new androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.Companion = r0
            return
    }

    public LazySaveableStateHolder(androidx.compose.runtime.saveable.SaveableStateRegistry r2) {
            r1 = this;
            r1.<init>()
            r1.wrappedRegistry = r2
            r2 = 0
            r0 = 2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r2, r0, r2)
            r1.wrappedHolder$delegate = r2
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            java.util.Set r2 = (java.util.Set) r2
            r1.previouslyComposedKeys = r2
            return
    }

    public LazySaveableStateHolder(androidx.compose.runtime.saveable.SaveableStateRegistry r2, java.util.Map<java.lang.String, ? extends java.util.List<? extends java.lang.Object>> r3) {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$1 r0 = new androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$1
            r0.<init>(r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.runtime.saveable.SaveableStateRegistry r2 = androidx.compose.runtime.saveable.SaveableStateRegistryKt.SaveableStateRegistry(r3, r0)
            r1.<init>(r2)
            return
    }

    public static final /* synthetic */ java.util.Set access$getPreviouslyComposedKeys$p(androidx.compose.foundation.lazy.layout.LazySaveableStateHolder r0) {
            java.util.Set<java.lang.Object> r0 = r0.previouslyComposedKeys
            return r0
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateHolder
    public void SaveableStateProvider(java.lang.Object r5, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r6, androidx.compose.runtime.Composer r7, int r8) {
            r4 = this;
            r0 = -697180401(0xffffffffd671df0f, float:-6.6485083E13)
            androidx.compose.runtime.Composer r7 = r7.startRestartGroup(r0)
            java.lang.String r1 = "C(SaveableStateProvider)P(1)84@3453L35,85@3519L137,85@3497L159:LazySaveableStateHolder.kt#wow0x6"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r1)
            r1 = r8 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r7.changedInstance(r5)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r8
            goto L1c
        L1b:
            r1 = r8
        L1c:
            r2 = r8 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r7.changedInstance(r6)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r8 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L3c
            boolean r2 = r7.changedInstance(r4)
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
            if (r2 != r3) goto L4d
            boolean r2 = r7.getSkipping()
            if (r2 != 0) goto L49
            goto L4d
        L49:
            r7.skipToGroupEnd()
            goto La1
        L4d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L59
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.SaveableStateProvider (LazySaveableStateHolder.kt:82)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L59:
            androidx.compose.runtime.saveable.SaveableStateHolder r0 = r4.getWrappedHolder()
            if (r0 == 0) goto Lb2
            r2 = r1 & 14
            r1 = r1 & 126(0x7e, float:1.77E-43)
            r0.SaveableStateProvider(r5, r6, r7, r1)
            r0 = 622446964(0x2519c974, float:1.333889E-16)
            java.lang.String r1 = "CC(remember):LazySaveableStateHolder.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r1)
            boolean r0 = r7.changedInstance(r4)
            boolean r1 = r7.changedInstance(r5)
            r0 = r0 | r1
            java.lang.Object r1 = r7.rememberedValue()
            if (r0 != 0) goto L85
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L90
        L85:
            androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$SaveableStateProvider$2$1 r0 = new androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$SaveableStateProvider$2$1
            r0.<init>(r4, r5)
            r1 = r0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r7.updateRememberedValue(r1)
        L90:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.runtime.EffectsKt.DisposableEffect(r5, r1, r7, r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto La1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La1:
            androidx.compose.runtime.ScopeUpdateScope r7 = r7.endRestartGroup()
            if (r7 == 0) goto Lb1
            androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$SaveableStateProvider$3 r0 = new androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$SaveableStateProvider$3
            r0.<init>(r4, r5, r6, r8)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r7.updateScope(r0)
        Lb1:
            return
        Lb2:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "null wrappedHolder"
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public boolean canBeSaved(java.lang.Object r2) {
            r1 = this;
            androidx.compose.runtime.saveable.SaveableStateRegistry r0 = r1.wrappedRegistry
            boolean r2 = r0.canBeSaved(r2)
            return r2
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public java.lang.Object consumeRestored(java.lang.String r2) {
            r1 = this;
            androidx.compose.runtime.saveable.SaveableStateRegistry r0 = r1.wrappedRegistry
            java.lang.Object r2 = r0.consumeRestored(r2)
            return r2
    }

    public final androidx.compose.runtime.saveable.SaveableStateHolder getWrappedHolder() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.wrappedHolder$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.runtime.saveable.SaveableStateHolder r0 = (androidx.compose.runtime.saveable.SaveableStateHolder) r0
            return r0
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public java.util.Map<java.lang.String, java.util.List<java.lang.Object>> performSave() {
            r3 = this;
            androidx.compose.runtime.saveable.SaveableStateHolder r0 = r3.getWrappedHolder()
            if (r0 == 0) goto L1c
            java.util.Set<java.lang.Object> r1 = r3.previouslyComposedKeys
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        Le:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1c
            java.lang.Object r2 = r1.next()
            r0.removeState(r2)
            goto Le
        L1c:
            androidx.compose.runtime.saveable.SaveableStateRegistry r0 = r3.wrappedRegistry
            java.util.Map r0 = r0.performSave()
            return r0
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public androidx.compose.runtime.saveable.SaveableStateRegistry.Entry registerProvider(java.lang.String r2, kotlin.jvm.functions.Function0<? extends java.lang.Object> r3) {
            r1 = this;
            androidx.compose.runtime.saveable.SaveableStateRegistry r0 = r1.wrappedRegistry
            androidx.compose.runtime.saveable.SaveableStateRegistry$Entry r2 = r0.registerProvider(r2, r3)
            return r2
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateHolder
    public void removeState(java.lang.Object r2) {
            r1 = this;
            androidx.compose.runtime.saveable.SaveableStateHolder r0 = r1.getWrappedHolder()
            if (r0 == 0) goto La
            r0.removeState(r2)
            return
        La:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "null wrappedHolder"
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
    }

    public final void setWrappedHolder(androidx.compose.runtime.saveable.SaveableStateHolder r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.wrappedHolder$delegate
            r0.setValue(r2)
            return
    }
}
