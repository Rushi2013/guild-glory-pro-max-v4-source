package androidx.compose.runtime;
/* compiled from: RecomposeScopeImpl.kt */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 T2\u00020\u00012\u00020\u0002:\u0001TB\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010;\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010<\u001a\u00020\u00102\u0006\u0010=\u001a\u00020\u000eJ\u001c\u0010>\u001a\u0010\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0010\u0018\u00010?2\u0006\u0010A\u001a\u00020\u000fJ\b\u0010B\u001a\u00020\u0010H\u0016J\u0010\u0010C\u001a\u00020D2\b\u0010\u0016\u001a\u0004\u0018\u000103J\u0010\u0010E\u001a\u00020\u00122\b\u0010F\u001a\u0004\u0018\u000103J\u0015\u0010G\u001a\u00020H2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\bIJ\u001c\u0010J\u001a\u00020\u00102\n\u0010K\u001a\u0006\u0012\u0002\b\u0003022\b\u0010\u0016\u001a\u0004\u0018\u000103J\u000e\u0010L\u001a\u00020\u00122\u0006\u0010K\u001a\u000203J\u0006\u0010M\u001a\u00020\u0010J\u0006\u0010N\u001a\u00020\u0010J\u0006\u0010O\u001a\u00020\u0010J\u000e\u0010P\u001a\u00020\u00102\u0006\u0010A\u001a\u00020\u000fJ\"\u0010Q\u001a\u00020\u00102\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\rH\u0016J*\u0010R\u001a\u00020\u0012*\u0006\u0012\u0002\b\u0003022\u0018\u0010S\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u000302\u0012\u0006\u0012\u0004\u0018\u00010301H\u0002R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u001aR\u000e\u0010\u001e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u001aR\u0011\u0010\"\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0014R\u001a\u0010#\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b%\u0010&R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010'\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010\u0014\"\u0004\b)\u0010\u001aR$\u0010*\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00128B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010\u001aR$\u0010-\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00128@@BX\u0080\u000e¢\u0006\f\u001a\u0004\b.\u0010\u0014\"\u0004\b/\u0010\u001aR\"\u00100\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u000302\u0012\u0006\u0012\u0004\u0018\u000103\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R$\u00106\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u0010\u0014\"\u0004\b8\u0010\u001aR\u0011\u00109\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b:\u0010\u0014¨\u0006U"}, d2 = {"Landroidx/compose/runtime/RecomposeScopeImpl;", "Landroidx/compose/runtime/ScopeUpdateScope;", "Landroidx/compose/runtime/RecomposeScope;", "owner", "Landroidx/compose/runtime/RecomposeScopeOwner;", "(Landroidx/compose/runtime/RecomposeScopeOwner;)V", "anchor", "Landroidx/compose/runtime/Anchor;", "getAnchor", "()Landroidx/compose/runtime/Anchor;", "setAnchor", "(Landroidx/compose/runtime/Anchor;)V", "block", "Lkotlin/Function2;", "Landroidx/compose/runtime/Composer;", "", "", "canRecompose", "", "getCanRecompose", "()Z", "currentToken", "value", "defaultsInScope", "getDefaultsInScope", "setDefaultsInScope", "(Z)V", "defaultsInvalid", "getDefaultsInvalid", "setDefaultsInvalid", "flags", "forcedRecompose", "getForcedRecompose", "setForcedRecompose", "isConditional", "observer", "Landroidx/compose/runtime/tooling/RecomposeScopeObserver;", "getObserver$annotations", "()V", "requiresRecompose", "getRequiresRecompose", "setRequiresRecompose", "rereading", "getRereading", "setRereading", "skipped", "getSkipped$runtime_release", "setSkipped", "trackedDependencies", "Landroidx/collection/MutableScatterMap;", "Landroidx/compose/runtime/DerivedState;", "", "trackedInstances", "Landroidx/collection/MutableObjectIntMap;", "used", "getUsed", "setUsed", "valid", "getValid", "adoptedBy", "compose", "composer", "end", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composition;", "token", "invalidate", "invalidateForResult", "Landroidx/compose/runtime/InvalidationResult;", "isInvalidFor", "instances", "observe", "Landroidx/compose/runtime/tooling/CompositionObserverHandle;", "observe$runtime_release", "recordDerivedStateValue", "instance", "recordRead", "release", "rereadTrackedInstances", "scopeSkipped", "start", "updateScope", "checkDerivedStateChanged", "dependencies", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RecomposeScopeImpl implements androidx.compose.runtime.ScopeUpdateScope, androidx.compose.runtime.RecomposeScope {
    public static final int $stable = 0;
    public static final androidx.compose.runtime.RecomposeScopeImpl.Companion Companion = null;
    private androidx.compose.runtime.Anchor anchor;
    private kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> block;
    private int currentToken;
    private int flags;
    private androidx.compose.runtime.tooling.RecomposeScopeObserver observer;
    private androidx.compose.runtime.RecomposeScopeOwner owner;
    private androidx.collection.MutableScatterMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object> trackedDependencies;
    private androidx.collection.MutableObjectIntMap<java.lang.Object> trackedInstances;

    /* compiled from: RecomposeScopeImpl.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J+\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fJ#\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/runtime/RecomposeScopeImpl$Companion;", "", "()V", "adoptAnchoredScopes", "", "slots", "Landroidx/compose/runtime/SlotWriter;", "anchors", "", "Landroidx/compose/runtime/Anchor;", "newOwner", "Landroidx/compose/runtime/RecomposeScopeOwner;", "adoptAnchoredScopes$runtime_release", "hasAnchoredRecomposeScopes", "", "Landroidx/compose/runtime/SlotTable;", "hasAnchoredRecomposeScopes$runtime_release", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final void adoptAnchoredScopes$runtime_release(androidx.compose.runtime.SlotWriter r6, java.util.List<androidx.compose.runtime.Anchor> r7, androidx.compose.runtime.RecomposeScopeOwner r8) {
                r5 = this;
                r0 = r7
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L2b
                int r0 = r7.size()
                r1 = 0
                r2 = r1
            Lf:
                if (r2 >= r0) goto L2b
                java.lang.Object r3 = r7.get(r2)
                androidx.compose.runtime.Anchor r3 = (androidx.compose.runtime.Anchor) r3
                java.lang.Object r3 = r6.slot(r3, r1)
                boolean r4 = r3 instanceof androidx.compose.runtime.RecomposeScopeImpl
                if (r4 == 0) goto L22
                androidx.compose.runtime.RecomposeScopeImpl r3 = (androidx.compose.runtime.RecomposeScopeImpl) r3
                goto L23
            L22:
                r3 = 0
            L23:
                if (r3 == 0) goto L28
                r3.adoptedBy(r8)
            L28:
                int r2 = r2 + 1
                goto Lf
            L2b:
                return
        }

        public final boolean hasAnchoredRecomposeScopes$runtime_release(androidx.compose.runtime.SlotTable r6, java.util.List<androidx.compose.runtime.Anchor> r7) {
                r5 = this;
                r0 = r7
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                r1 = 0
                if (r0 != 0) goto L2e
                int r0 = r7.size()
                r2 = r1
            Lf:
                if (r2 >= r0) goto L2e
                java.lang.Object r3 = r7.get(r2)
                androidx.compose.runtime.Anchor r3 = (androidx.compose.runtime.Anchor) r3
                boolean r4 = r6.ownsAnchor(r3)
                if (r4 == 0) goto L2b
                int r3 = r6.anchorIndex(r3)
                java.lang.Object r3 = r6.slot$runtime_release(r3, r1)
                boolean r3 = r3 instanceof androidx.compose.runtime.RecomposeScopeImpl
                if (r3 == 0) goto L2b
                r1 = 1
                goto L2e
            L2b:
                int r2 = r2 + 1
                goto Lf
            L2e:
                return r1
        }
    }

    static {
            androidx.compose.runtime.RecomposeScopeImpl$Companion r0 = new androidx.compose.runtime.RecomposeScopeImpl$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.runtime.RecomposeScopeImpl.Companion = r0
            r0 = 8
            androidx.compose.runtime.RecomposeScopeImpl.$stable = r0
            return
    }

    public RecomposeScopeImpl(androidx.compose.runtime.RecomposeScopeOwner r1) {
            r0 = this;
            r0.<init>()
            r0.owner = r1
            return
    }

    public static final /* synthetic */ int access$getCurrentToken$p(androidx.compose.runtime.RecomposeScopeImpl r0) {
            int r0 = r0.currentToken
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.tooling.RecomposeScopeObserver access$getObserver$p(androidx.compose.runtime.RecomposeScopeImpl r0) {
            androidx.compose.runtime.tooling.RecomposeScopeObserver r0 = r0.observer
            return r0
    }

    public static final /* synthetic */ androidx.collection.MutableScatterMap access$getTrackedDependencies$p(androidx.compose.runtime.RecomposeScopeImpl r0) {
            androidx.collection.MutableScatterMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object> r0 = r0.trackedDependencies
            return r0
    }

    public static final /* synthetic */ androidx.collection.MutableObjectIntMap access$getTrackedInstances$p(androidx.compose.runtime.RecomposeScopeImpl r0) {
            androidx.collection.MutableObjectIntMap<java.lang.Object> r0 = r0.trackedInstances
            return r0
    }

    public static final /* synthetic */ void access$setObserver$p(androidx.compose.runtime.RecomposeScopeImpl r0, androidx.compose.runtime.tooling.RecomposeScopeObserver r1) {
            r0.observer = r1
            return
    }

    private final boolean checkDerivedStateChanged(androidx.compose.runtime.DerivedState<?> r3, androidx.collection.MutableScatterMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object> r4) {
            r2 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            androidx.compose.runtime.SnapshotMutationPolicy r0 = r3.getPolicy()
            if (r0 != 0) goto Lf
            androidx.compose.runtime.SnapshotMutationPolicy r0 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
        Lf:
            androidx.compose.runtime.DerivedState$Record r1 = r3.getCurrentRecord()
            java.lang.Object r1 = r1.getCurrentValue()
            java.lang.Object r3 = r4.get(r3)
            boolean r3 = r0.equivalent(r1, r3)
            r3 = r3 ^ 1
            return r3
    }

    private static /* synthetic */ void getObserver$annotations() {
            return
    }

    private final boolean getRereading() {
            r1 = this;
            int r0 = r1.flags
            r0 = r0 & 32
            if (r0 == 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    private final void setRereading(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L9
            int r1 = r0.flags
            r1 = r1 | 32
            r0.flags = r1
            goto Lf
        L9:
            int r1 = r0.flags
            r1 = r1 & (-33)
            r0.flags = r1
        Lf:
            return
    }

    private final void setSkipped(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L9
            int r1 = r0.flags
            r1 = r1 | 16
            r0.flags = r1
            goto Lf
        L9:
            int r1 = r0.flags
            r1 = r1 & (-17)
            r0.flags = r1
        Lf:
            return
    }

    public final void adoptedBy(androidx.compose.runtime.RecomposeScopeOwner r1) {
            r0 = this;
            r0.owner = r1
            return
    }

    public final void compose(androidx.compose.runtime.Composer r5) {
            r4 = this;
            kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r0 = r4.block
            androidx.compose.runtime.tooling.RecomposeScopeObserver r1 = r4.observer
            r2 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            if (r1 == 0) goto L1f
            if (r0 == 0) goto L1f
            r3 = r4
            androidx.compose.runtime.RecomposeScope r3 = (androidx.compose.runtime.RecomposeScope) r3
            r1.onBeginScopeComposition(r3)
            r0.invoke(r5, r2)     // Catch: java.lang.Throwable -> L1a
            r1.onEndScopeComposition(r3)
            return
        L1a:
            r5 = move-exception
            r1.onEndScopeComposition(r3)
            throw r5
        L1f:
            if (r0 == 0) goto L27
            r0.invoke(r5, r2)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            goto L28
        L27:
            r5 = 0
        L28:
            if (r5 == 0) goto L2b
            return
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Invalid restart scope"
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.runtime.Composition, kotlin.Unit> end(int r20) {
            r19 = this;
            r0 = r19
            r1 = r20
            androidx.collection.MutableObjectIntMap<java.lang.Object> r2 = r0.trackedInstances
            r3 = 0
            if (r2 == 0) goto L60
            boolean r4 = r19.getSkipped$runtime_release()
            if (r4 != 0) goto L60
            r4 = r2
            androidx.collection.ObjectIntMap r4 = (androidx.collection.ObjectIntMap) r4
            java.lang.Object[] r5 = r4.keys
            int[] r6 = r4.values
            long[] r4 = r4.metadata
            int r7 = r4.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L60
            r8 = 0
            r9 = r8
        L1f:
            r10 = r4[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L5b
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r14 = r8
        L39:
            if (r14 >= r12) goto L59
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r10
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L55
            int r15 = r9 << 3
            int r15 = r15 + r14
            r16 = r5[r15]
            r15 = r6[r15]
            if (r15 == r1) goto L55
            androidx.compose.runtime.RecomposeScopeImpl$end$1$2 r3 = new androidx.compose.runtime.RecomposeScopeImpl$end$1$2
            r3.<init>(r0, r1, r2)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            goto L60
        L55:
            long r10 = r10 >> r13
            int r14 = r14 + 1
            goto L39
        L59:
            if (r12 != r13) goto L60
        L5b:
            if (r9 == r7) goto L60
            int r9 = r9 + 1
            goto L1f
        L60:
            return r3
    }

    public final androidx.compose.runtime.Anchor getAnchor() {
            r1 = this;
            androidx.compose.runtime.Anchor r0 = r1.anchor
            return r0
    }

    public final boolean getCanRecompose() {
            r1 = this;
            kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r0 = r1.block
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final boolean getDefaultsInScope() {
            r1 = this;
            int r0 = r1.flags
            r0 = r0 & 2
            if (r0 == 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public final boolean getDefaultsInvalid() {
            r1 = this;
            int r0 = r1.flags
            r0 = r0 & 4
            if (r0 == 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public final boolean getForcedRecompose() {
            r1 = this;
            int r0 = r1.flags
            r0 = r0 & 64
            if (r0 == 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public final boolean getRequiresRecompose() {
            r1 = this;
            int r0 = r1.flags
            r0 = r0 & 8
            if (r0 == 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public final boolean getSkipped$runtime_release() {
            r1 = this;
            int r0 = r1.flags
            r0 = r0 & 16
            if (r0 == 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public final boolean getUsed() {
            r2 = this;
            int r0 = r2.flags
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto L7
            goto L8
        L7:
            r1 = 0
        L8:
            return r1
    }

    public final boolean getValid() {
            r2 = this;
            androidx.compose.runtime.RecomposeScopeOwner r0 = r2.owner
            r1 = 0
            if (r0 == 0) goto L12
            androidx.compose.runtime.Anchor r0 = r2.anchor
            if (r0 == 0) goto Le
            boolean r0 = r0.getValid()
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 == 0) goto L12
            r1 = 1
        L12:
            return r1
    }

    @Override // androidx.compose.runtime.RecomposeScope
    public void invalidate() {
            r2 = this;
            androidx.compose.runtime.RecomposeScopeOwner r0 = r2.owner
            if (r0 == 0) goto L8
            r1 = 0
            r0.invalidate(r2, r1)
        L8:
            return
    }

    public final androidx.compose.runtime.InvalidationResult invalidateForResult(java.lang.Object r2) {
            r1 = this;
            androidx.compose.runtime.RecomposeScopeOwner r0 = r1.owner
            if (r0 == 0) goto La
            androidx.compose.runtime.InvalidationResult r2 = r0.invalidate(r1, r2)
            if (r2 != 0) goto Lc
        La:
            androidx.compose.runtime.InvalidationResult r2 = androidx.compose.runtime.InvalidationResult.IGNORED
        Lc:
            return r2
    }

    public final boolean isConditional() {
            r1 = this;
            androidx.collection.MutableScatterMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object> r0 = r1.trackedDependencies
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final boolean isInvalidFor(java.lang.Object r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 1
            if (r1 != 0) goto L8
            return r2
        L8:
            androidx.collection.MutableScatterMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object> r3 = r0.trackedDependencies
            if (r3 != 0) goto Ld
            return r2
        Ld:
            boolean r4 = r1 instanceof androidx.compose.runtime.DerivedState
            if (r4 == 0) goto L18
            androidx.compose.runtime.DerivedState r1 = (androidx.compose.runtime.DerivedState) r1
            boolean r2 = r0.checkDerivedStateChanged(r1, r3)
            goto L72
        L18:
            boolean r4 = r1 instanceof androidx.collection.ScatterSet
            if (r4 == 0) goto L72
            androidx.collection.ScatterSet r1 = (androidx.collection.ScatterSet) r1
            boolean r4 = r1.isNotEmpty()
            r5 = 0
            if (r4 == 0) goto L71
            java.lang.Object[] r4 = r1.elements
            long[] r1 = r1.metadata
            int r6 = r1.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L71
            r7 = r5
        L2f:
            r8 = r1[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L6c
            int r10 = r7 - r6
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r5
        L49:
            if (r12 >= r10) goto L6a
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L66
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r4[r13]
            boolean r14 = r13 instanceof androidx.compose.runtime.DerivedState
            if (r14 == 0) goto L72
            androidx.compose.runtime.DerivedState r13 = (androidx.compose.runtime.DerivedState) r13
            boolean r13 = r0.checkDerivedStateChanged(r13, r3)
            if (r13 == 0) goto L66
            goto L72
        L66:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L49
        L6a:
            if (r10 != r11) goto L71
        L6c:
            if (r7 == r6) goto L71
            int r7 = r7 + 1
            goto L2f
        L71:
            r2 = r5
        L72:
            return r2
    }

    public final androidx.compose.runtime.tooling.CompositionObserverHandle observe$runtime_release(androidx.compose.runtime.tooling.RecomposeScopeObserver r3) {
            r2 = this;
            java.lang.Object r0 = androidx.compose.runtime.RecomposeScopeImplKt.access$getCallbackLock$p()
            monitor-enter(r0)
            r2.observer = r3     // Catch: java.lang.Throwable -> L12
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)
            androidx.compose.runtime.RecomposeScopeImpl$observe$2 r0 = new androidx.compose.runtime.RecomposeScopeImpl$observe$2
            r0.<init>(r2, r3)
            androidx.compose.runtime.tooling.CompositionObserverHandle r0 = (androidx.compose.runtime.tooling.CompositionObserverHandle) r0
            return r0
        L12:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    public final void recordDerivedStateValue(androidx.compose.runtime.DerivedState<?> r5, java.lang.Object r6) {
            r4 = this;
            androidx.collection.MutableScatterMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object> r0 = r4.trackedDependencies
            if (r0 != 0) goto Le
            androidx.collection.MutableScatterMap r0 = new androidx.collection.MutableScatterMap
            r1 = 1
            r2 = 0
            r3 = 0
            r0.<init>(r3, r1, r2)
            r4.trackedDependencies = r0
        Le:
            r0.set(r5, r6)
            return
    }

    public final boolean recordRead(java.lang.Object r6) {
            r5 = this;
            boolean r0 = r5.getRereading()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            androidx.collection.MutableObjectIntMap<java.lang.Object> r0 = r5.trackedInstances
            r2 = 1
            if (r0 != 0) goto L15
            androidx.collection.MutableObjectIntMap r0 = new androidx.collection.MutableObjectIntMap
            r3 = 0
            r0.<init>(r1, r2, r3)
            r5.trackedInstances = r0
        L15:
            int r3 = r5.currentToken
            r4 = -1
            int r6 = r0.put(r6, r3, r4)
            int r0 = r5.currentToken
            if (r6 != r0) goto L21
            return r2
        L21:
            return r1
    }

    public final void release() {
            r2 = this;
            androidx.compose.runtime.RecomposeScopeOwner r0 = r2.owner
            if (r0 == 0) goto L7
            r0.recomposeScopeReleased(r2)
        L7:
            r0 = 0
            r2.owner = r0
            r2.trackedInstances = r0
            r2.trackedDependencies = r0
            androidx.compose.runtime.tooling.RecomposeScopeObserver r0 = r2.observer
            if (r0 == 0) goto L18
            r1 = r2
            androidx.compose.runtime.RecomposeScope r1 = (androidx.compose.runtime.RecomposeScope) r1
            r0.onScopeDisposed(r1)
        L18:
            return
    }

    public final void rereadTrackedInstances() {
            r17 = this;
            r1 = r17
            androidx.compose.runtime.RecomposeScopeOwner r0 = r1.owner
            if (r0 == 0) goto L60
            androidx.collection.MutableObjectIntMap<java.lang.Object> r2 = r1.trackedInstances
            if (r2 == 0) goto L60
            r3 = 1
            r1.setRereading(r3)
            r3 = 0
            androidx.collection.ObjectIntMap r2 = (androidx.collection.ObjectIntMap) r2     // Catch: java.lang.Throwable -> L5b
            java.lang.Object[] r4 = r2.keys     // Catch: java.lang.Throwable -> L5b
            int[] r5 = r2.values     // Catch: java.lang.Throwable -> L5b
            long[] r2 = r2.metadata     // Catch: java.lang.Throwable -> L5b
            int r6 = r2.length     // Catch: java.lang.Throwable -> L5b
            int r6 = r6 + (-2)
            if (r6 < 0) goto L57
            r7 = r3
        L1d:
            r8 = r2[r7]     // Catch: java.lang.Throwable -> L5b
            long r10 = ~r8     // Catch: java.lang.Throwable -> L5b
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L52
            int r10 = r7 - r6
            int r10 = ~r10     // Catch: java.lang.Throwable -> L5b
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r3
        L37:
            if (r12 >= r10) goto L50
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L4c
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r4[r13]     // Catch: java.lang.Throwable -> L5b
            r13 = r5[r13]     // Catch: java.lang.Throwable -> L5b
            r0.recordReadOf(r14)     // Catch: java.lang.Throwable -> L5b
        L4c:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L37
        L50:
            if (r10 != r11) goto L57
        L52:
            if (r7 == r6) goto L57
            int r7 = r7 + 1
            goto L1d
        L57:
            r1.setRereading(r3)
            goto L60
        L5b:
            r0 = move-exception
            r1.setRereading(r3)
            throw r0
        L60:
            return
    }

    public final void scopeSkipped() {
            r1 = this;
            r0 = 1
            r1.setSkipped(r0)
            return
    }

    public final void setAnchor(androidx.compose.runtime.Anchor r1) {
            r0 = this;
            r0.anchor = r1
            return
    }

    public final void setDefaultsInScope(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L9
            int r1 = r0.flags
            r1 = r1 | 2
            r0.flags = r1
            goto Lf
        L9:
            int r1 = r0.flags
            r1 = r1 & (-3)
            r0.flags = r1
        Lf:
            return
    }

    public final void setDefaultsInvalid(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L9
            int r1 = r0.flags
            r1 = r1 | 4
            r0.flags = r1
            goto Lf
        L9:
            int r1 = r0.flags
            r1 = r1 & (-5)
            r0.flags = r1
        Lf:
            return
    }

    public final void setForcedRecompose(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L9
            int r1 = r0.flags
            r1 = r1 | 64
            r0.flags = r1
            goto Lf
        L9:
            int r1 = r0.flags
            r1 = r1 & (-65)
            r0.flags = r1
        Lf:
            return
    }

    public final void setRequiresRecompose(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L9
            int r1 = r0.flags
            r1 = r1 | 8
            r0.flags = r1
            goto Lf
        L9:
            int r1 = r0.flags
            r1 = r1 & (-9)
            r0.flags = r1
        Lf:
            return
    }

    public final void setUsed(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L9
            int r1 = r0.flags
            r1 = r1 | 1
            r0.flags = r1
            goto Lf
        L9:
            int r1 = r0.flags
            r1 = r1 & (-2)
            r0.flags = r1
        Lf:
            return
    }

    public final void start(int r1) {
            r0 = this;
            r0.currentToken = r1
            r1 = 0
            r0.setSkipped(r1)
            return
    }

    @Override // androidx.compose.runtime.ScopeUpdateScope
    public void updateScope(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r1) {
            r0 = this;
            r0.block = r1
            return
    }
}
