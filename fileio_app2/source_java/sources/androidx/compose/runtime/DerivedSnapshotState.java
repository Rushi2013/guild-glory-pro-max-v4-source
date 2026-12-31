package androidx.compose.runtime;
/* compiled from: DerivedState.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001'B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001eJ:\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002J\b\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\u0015H\u0016J\b\u0010&\u001a\u00020#H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\r\u001a\u0004\u0018\u00018\u00008G¢\u0006\f\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011¨\u0006("}, d2 = {"Landroidx/compose/runtime/DerivedSnapshotState;", "T", "Landroidx/compose/runtime/snapshots/StateObjectImpl;", "Landroidx/compose/runtime/DerivedState;", "calculation", "Lkotlin/Function0;", "policy", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SnapshotMutationPolicy;)V", "currentRecord", "Landroidx/compose/runtime/DerivedState$Record;", "getCurrentRecord", "()Landroidx/compose/runtime/DerivedState$Record;", "debuggerDisplayValue", "getDebuggerDisplayValue$annotations", "()V", "getDebuggerDisplayValue", "()Ljava/lang/Object;", "first", "Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord;", "firstStateRecord", "Landroidx/compose/runtime/snapshots/StateRecord;", "getFirstStateRecord", "()Landroidx/compose/runtime/snapshots/StateRecord;", "getPolicy", "()Landroidx/compose/runtime/SnapshotMutationPolicy;", "value", "getValue", "current", "snapshot", "Landroidx/compose/runtime/snapshots/Snapshot;", "readable", "forceDependencyReads", "", "displayValue", "", "prependStateRecord", "", "toString", "ResultRecord", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DerivedSnapshotState<T> extends androidx.compose.runtime.snapshots.StateObjectImpl implements androidx.compose.runtime.DerivedState<T> {
    private final kotlin.jvm.functions.Function0<T> calculation;
    private androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T> first;
    private final androidx.compose.runtime.SnapshotMutationPolicy<T> policy;

    /* compiled from: DerivedState.kt */
    @kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 +*\u0004\b\u0001\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001+B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0002H\u0016J\b\u0010#\u001a\u00020\u0002H\u0016J\u001a\u0010$\u001a\u00020%2\n\u0010&\u001a\u0006\u0012\u0002\b\u00030'2\u0006\u0010(\u001a\u00020)J\u001a\u0010*\u001a\u00020\u00152\n\u0010&\u001a\u0006\u0012\u0002\b\u00030'2\u0006\u0010(\u001a\u00020)R\u0014\u0010\u0005\u001a\u00028\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u001a\u0010\u001d\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019¨\u0006,"}, d2 = {"Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord;", "T", "Landroidx/compose/runtime/snapshots/StateRecord;", "Landroidx/compose/runtime/DerivedState$Record;", "()V", "currentValue", "getCurrentValue", "()Ljava/lang/Object;", "dependencies", "Landroidx/collection/ObjectIntMap;", "Landroidx/compose/runtime/snapshots/StateObject;", "getDependencies", "()Landroidx/collection/ObjectIntMap;", "setDependencies", "(Landroidx/collection/ObjectIntMap;)V", "result", "", "getResult", "setResult", "(Ljava/lang/Object;)V", "resultHash", "", "getResultHash", "()I", "setResultHash", "(I)V", "validSnapshotId", "getValidSnapshotId", "setValidSnapshotId", "validSnapshotWriteCount", "getValidSnapshotWriteCount", "setValidSnapshotWriteCount", "assign", "", "value", "create", "isValid", "", "derivedState", "Landroidx/compose/runtime/DerivedState;", "snapshot", "Landroidx/compose/runtime/snapshots/Snapshot;", "readableHash", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class ResultRecord<T> extends androidx.compose.runtime.snapshots.StateRecord implements androidx.compose.runtime.DerivedState.Record<T> {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.DerivedSnapshotState.ResultRecord.Companion Companion = null;
        private static final java.lang.Object Unset = null;
        private androidx.collection.ObjectIntMap<androidx.compose.runtime.snapshots.StateObject> dependencies;
        private java.lang.Object result;
        private int resultHash;
        private int validSnapshotId;
        private int validSnapshotWriteCount;

        /* compiled from: DerivedState.kt */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord$Companion;", "", "()V", "Unset", "getUnset", "()Ljava/lang/Object;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

            public final java.lang.Object getUnset() {
                    r1 = this;
                    java.lang.Object r0 = androidx.compose.runtime.DerivedSnapshotState.ResultRecord.access$getUnset$cp()
                    return r0
            }
        }

        static {
                androidx.compose.runtime.DerivedSnapshotState$ResultRecord$Companion r0 = new androidx.compose.runtime.DerivedSnapshotState$ResultRecord$Companion
                r1 = 0
                r0.<init>(r1)
                androidx.compose.runtime.DerivedSnapshotState.ResultRecord.Companion = r0
                r0 = 8
                androidx.compose.runtime.DerivedSnapshotState.ResultRecord.$stable = r0
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                androidx.compose.runtime.DerivedSnapshotState.ResultRecord.Unset = r0
                return
        }

        public ResultRecord() {
                r1 = this;
                r1.<init>()
                androidx.collection.ObjectIntMap r0 = androidx.collection.ObjectIntMapKt.emptyObjectIntMap()
                r1.dependencies = r0
                java.lang.Object r0 = androidx.compose.runtime.DerivedSnapshotState.ResultRecord.Unset
                r1.result = r0
                return
        }

        public static final /* synthetic */ java.lang.Object access$getUnset$cp() {
                java.lang.Object r0 = androidx.compose.runtime.DerivedSnapshotState.ResultRecord.Unset
                return r0
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public void assign(androidx.compose.runtime.snapshots.StateRecord r2) {
                r1 = this;
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
                androidx.compose.runtime.DerivedSnapshotState$ResultRecord r2 = (androidx.compose.runtime.DerivedSnapshotState.ResultRecord) r2
                androidx.collection.ObjectIntMap r0 = r2.getDependencies()
                r1.setDependencies(r0)
                java.lang.Object r0 = r2.result
                r1.result = r0
                int r2 = r2.resultHash
                r1.resultHash = r2
                return
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public androidx.compose.runtime.snapshots.StateRecord create() {
                r1 = this;
                androidx.compose.runtime.DerivedSnapshotState$ResultRecord r0 = new androidx.compose.runtime.DerivedSnapshotState$ResultRecord
                r0.<init>()
                androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
                return r0
        }

        @Override // androidx.compose.runtime.DerivedState.Record
        public T getCurrentValue() {
                r1 = this;
                java.lang.Object r0 = r1.result
                return r0
        }

        @Override // androidx.compose.runtime.DerivedState.Record
        public androidx.collection.ObjectIntMap<androidx.compose.runtime.snapshots.StateObject> getDependencies() {
                r1 = this;
                androidx.collection.ObjectIntMap<androidx.compose.runtime.snapshots.StateObject> r0 = r1.dependencies
                return r0
        }

        public final java.lang.Object getResult() {
                r1 = this;
                java.lang.Object r0 = r1.result
                return r0
        }

        public final int getResultHash() {
                r1 = this;
                int r0 = r1.resultHash
                return r0
        }

        public final int getValidSnapshotId() {
                r1 = this;
                int r0 = r1.validSnapshotId
                return r0
        }

        public final int getValidSnapshotWriteCount() {
                r1 = this;
                int r0 = r1.validSnapshotWriteCount
                return r0
        }

        public final boolean isValid(androidx.compose.runtime.DerivedState<?> r6, androidx.compose.runtime.snapshots.Snapshot r7) {
                r5 = this;
                java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
                monitor-enter(r0)
                int r1 = r5.validSnapshotId     // Catch: java.lang.Throwable -> L4a
                int r2 = r7.getId()     // Catch: java.lang.Throwable -> L4a
                r3 = 0
                r4 = 1
                if (r1 != r2) goto L1a
                int r1 = r5.validSnapshotWriteCount     // Catch: java.lang.Throwable -> L4a
                int r2 = r7.getWriteCount$runtime_release()     // Catch: java.lang.Throwable -> L4a
                if (r1 == r2) goto L18
                goto L1a
            L18:
                r1 = r3
                goto L1b
            L1a:
                r1 = r4
            L1b:
                monitor-exit(r0)
                java.lang.Object r0 = r5.result
                java.lang.Object r2 = androidx.compose.runtime.DerivedSnapshotState.ResultRecord.Unset
                if (r0 == r2) goto L2d
                if (r1 == 0) goto L2c
                int r0 = r5.resultHash
                int r6 = r5.readableHash(r6, r7)
                if (r0 != r6) goto L2d
            L2c:
                r3 = r4
            L2d:
                if (r3 == 0) goto L49
                if (r1 == 0) goto L49
                java.lang.Object r6 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
                monitor-enter(r6)
                int r0 = r7.getId()     // Catch: java.lang.Throwable -> L46
                r5.validSnapshotId = r0     // Catch: java.lang.Throwable -> L46
                int r7 = r7.getWriteCount$runtime_release()     // Catch: java.lang.Throwable -> L46
                r5.validSnapshotWriteCount = r7     // Catch: java.lang.Throwable -> L46
                kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L46
                monitor-exit(r6)
                goto L49
            L46:
                r7 = move-exception
                monitor-exit(r6)
                throw r7
            L49:
                return r3
            L4a:
                r6 = move-exception
                monitor-exit(r0)
                throw r6
        }

        public final int readableHash(androidx.compose.runtime.DerivedState<?> r22, androidx.compose.runtime.snapshots.Snapshot r23) {
                r21 = this;
                r1 = r22
                r0 = r23
                java.lang.Object r2 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
                monitor-enter(r2)
                androidx.collection.ObjectIntMap r3 = r21.getDependencies()     // Catch: java.lang.Throwable -> Lda
                monitor-exit(r2)
                boolean r2 = r3.isNotEmpty()
                r4 = 7
                if (r2 == 0) goto Ld8
                androidx.compose.runtime.collection.MutableVector r2 = androidx.compose.runtime.SnapshotStateKt.derivedStateObservers()
                int r5 = r2.getSize()
                r7 = 1
                if (r5 <= 0) goto L2f
                java.lang.Object[] r8 = r2.getContent()
                r9 = 0
            L25:
                r10 = r8[r9]
                androidx.compose.runtime.DerivedStateObserver r10 = (androidx.compose.runtime.DerivedStateObserver) r10
                r10.start(r1)
                int r9 = r9 + r7
                if (r9 < r5) goto L25
            L2f:
                java.lang.Object[] r5 = r3.keys     // Catch: java.lang.Throwable -> Lc0
                int[] r8 = r3.values     // Catch: java.lang.Throwable -> Lc0
                long[] r3 = r3.metadata     // Catch: java.lang.Throwable -> Lc0
                int r9 = r3.length     // Catch: java.lang.Throwable -> Lc0
                int r9 = r9 + (-2)
                if (r9 < 0) goto La7
                r11 = r4
                r10 = 0
            L3c:
                r12 = r3[r10]     // Catch: java.lang.Throwable -> Lc0
                long r14 = ~r12     // Catch: java.lang.Throwable -> Lc0
                long r14 = r14 << r4
                long r14 = r14 & r12
                r16 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r14 = r14 & r16
                int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                if (r14 == 0) goto La1
                int r14 = r10 - r9
                int r14 = ~r14     // Catch: java.lang.Throwable -> Lc0
                int r14 = r14 >>> 31
                r15 = 8
                int r14 = 8 - r14
                r4 = 0
            L56:
                if (r4 >= r14) goto L9b
                r17 = 255(0xff, double:1.26E-321)
                long r17 = r12 & r17
                r19 = 128(0x80, double:6.3E-322)
                int r17 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
                if (r17 >= 0) goto L95
                int r17 = r10 << 3
                int r17 = r17 + r4
                r18 = r5[r17]     // Catch: java.lang.Throwable -> Lc0
                r6 = r8[r17]     // Catch: java.lang.Throwable -> Lc0
                r15 = r18
                androidx.compose.runtime.snapshots.StateObject r15 = (androidx.compose.runtime.snapshots.StateObject) r15     // Catch: java.lang.Throwable -> Lc0
                if (r6 == r7) goto L71
                goto L92
            L71:
                boolean r6 = r15 instanceof androidx.compose.runtime.DerivedSnapshotState     // Catch: java.lang.Throwable -> Lc0
                if (r6 == 0) goto L7c
                androidx.compose.runtime.DerivedSnapshotState r15 = (androidx.compose.runtime.DerivedSnapshotState) r15     // Catch: java.lang.Throwable -> Lc0
                androidx.compose.runtime.snapshots.StateRecord r6 = r15.current(r0)     // Catch: java.lang.Throwable -> Lc0
                goto L84
            L7c:
                androidx.compose.runtime.snapshots.StateRecord r6 = r15.getFirstStateRecord()     // Catch: java.lang.Throwable -> Lc0
                androidx.compose.runtime.snapshots.StateRecord r6 = androidx.compose.runtime.snapshots.SnapshotKt.current(r6, r0)     // Catch: java.lang.Throwable -> Lc0
            L84:
                int r11 = r11 * 31
                int r15 = androidx.compose.runtime.ActualJvm_jvmKt.identityHashCode(r6)     // Catch: java.lang.Throwable -> Lc0
                int r11 = r11 + r15
                int r11 = r11 * 31
                int r6 = r6.getSnapshotId$runtime_release()     // Catch: java.lang.Throwable -> Lc0
                int r11 = r11 + r6
            L92:
                r6 = 8
                goto L96
            L95:
                r6 = r15
            L96:
                long r12 = r12 >> r6
                int r4 = r4 + 1
                r15 = r6
                goto L56
            L9b:
                r6 = r15
                if (r14 != r6) goto L9f
                goto La1
            L9f:
                r4 = r11
                goto La8
            La1:
                if (r10 == r9) goto L9f
                int r10 = r10 + 1
                r4 = 7
                goto L3c
            La7:
                r4 = 7
            La8:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lc0
                int r0 = r2.getSize()
                if (r0 <= 0) goto Ld9
                java.lang.Object[] r2 = r2.getContent()
                r6 = 0
            Lb5:
                r3 = r2[r6]
                androidx.compose.runtime.DerivedStateObserver r3 = (androidx.compose.runtime.DerivedStateObserver) r3
                r3.done(r1)
                int r6 = r6 + r7
                if (r6 < r0) goto Lb5
                goto Ld9
            Lc0:
                r0 = move-exception
                int r3 = r2.getSize()
                if (r3 <= 0) goto Ld7
                java.lang.Object[] r2 = r2.getContent()
                r6 = 0
            Lcc:
                r4 = r2[r6]
                androidx.compose.runtime.DerivedStateObserver r4 = (androidx.compose.runtime.DerivedStateObserver) r4
                r4.done(r1)
                int r6 = r6 + r7
                if (r6 >= r3) goto Ld7
                goto Lcc
            Ld7:
                throw r0
            Ld8:
                r4 = 7
            Ld9:
                return r4
            Lda:
                r0 = move-exception
                r1 = r0
                monitor-exit(r2)
                throw r1
        }

        public void setDependencies(androidx.collection.ObjectIntMap<androidx.compose.runtime.snapshots.StateObject> r1) {
                r0 = this;
                r0.dependencies = r1
                return
        }

        public final void setResult(java.lang.Object r1) {
                r0 = this;
                r0.result = r1
                return
        }

        public final void setResultHash(int r1) {
                r0 = this;
                r0.resultHash = r1
                return
        }

        public final void setValidSnapshotId(int r1) {
                r0 = this;
                r0.validSnapshotId = r1
                return
        }

        public final void setValidSnapshotWriteCount(int r1) {
                r0 = this;
                r0.validSnapshotWriteCount = r1
                return
        }
    }

    public DerivedSnapshotState(kotlin.jvm.functions.Function0<? extends T> r1, androidx.compose.runtime.SnapshotMutationPolicy<T> r2) {
            r0 = this;
            r0.<init>()
            r0.calculation = r1
            r0.policy = r2
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord r1 = new androidx.compose.runtime.DerivedSnapshotState$ResultRecord
            r1.<init>()
            r0.first = r1
            return
    }

    private final androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T> currentRecord(androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T> r22, androidx.compose.runtime.snapshots.Snapshot r23, boolean r24, kotlin.jvm.functions.Function0<? extends T> r25) {
            r21 = this;
            r1 = r21
            r0 = r22
            r2 = r1
            androidx.compose.runtime.DerivedState r2 = (androidx.compose.runtime.DerivedState) r2
            r3 = r23
            boolean r4 = r0.isValid(r2, r3)
            r5 = 1
            r6 = 0
            if (r4 == 0) goto Lec
            if (r24 == 0) goto Leb
            androidx.compose.runtime.collection.MutableVector r4 = androidx.compose.runtime.SnapshotStateKt.derivedStateObservers()
            int r7 = r4.getSize()
            if (r7 <= 0) goto L2c
            java.lang.Object[] r8 = r4.getContent()
            r9 = r6
        L22:
            r10 = r8[r9]
            androidx.compose.runtime.DerivedStateObserver r10 = (androidx.compose.runtime.DerivedStateObserver) r10
            r10.start(r2)
            int r9 = r9 + r5
            if (r9 < r7) goto L22
        L2c:
            androidx.collection.ObjectIntMap r7 = r22.getDependencies()     // Catch: java.lang.Throwable -> Ld2
            androidx.compose.runtime.SnapshotThreadLocal r8 = androidx.compose.runtime.SnapshotStateKt__DerivedStateKt.access$getCalculationBlockNestedLevel$p()     // Catch: java.lang.Throwable -> Ld2
            java.lang.Object r8 = r8.get()     // Catch: java.lang.Throwable -> Ld2
            androidx.compose.runtime.internal.IntRef r8 = (androidx.compose.runtime.internal.IntRef) r8     // Catch: java.lang.Throwable -> Ld2
            if (r8 != 0) goto L48
            androidx.compose.runtime.internal.IntRef r8 = new androidx.compose.runtime.internal.IntRef     // Catch: java.lang.Throwable -> Ld2
            r8.<init>(r6)     // Catch: java.lang.Throwable -> Ld2
            androidx.compose.runtime.SnapshotThreadLocal r9 = androidx.compose.runtime.SnapshotStateKt__DerivedStateKt.access$getCalculationBlockNestedLevel$p()     // Catch: java.lang.Throwable -> Ld2
            r9.set(r8)     // Catch: java.lang.Throwable -> Ld2
        L48:
            int r9 = r8.getElement()     // Catch: java.lang.Throwable -> Ld2
            java.lang.Object[] r10 = r7.keys     // Catch: java.lang.Throwable -> Ld2
            int[] r11 = r7.values     // Catch: java.lang.Throwable -> Ld2
            long[] r7 = r7.metadata     // Catch: java.lang.Throwable -> Ld2
            int r12 = r7.length     // Catch: java.lang.Throwable -> Ld2
            int r12 = r12 + (-2)
            if (r12 < 0) goto Lb6
            r13 = r6
        L58:
            r14 = r7[r13]     // Catch: java.lang.Throwable -> Ld2
            r24 = r7
            long r6 = ~r14     // Catch: java.lang.Throwable -> Ld2
            r16 = 7
            long r6 = r6 << r16
            long r6 = r6 & r14
            r16 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r16
            int r6 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r6 == 0) goto Lab
            int r6 = r13 - r12
            int r6 = ~r6     // Catch: java.lang.Throwable -> Ld2
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r5 = 0
        L77:
            if (r5 >= r6) goto La8
            r17 = 255(0xff, double:1.26E-321)
            long r17 = r14 & r17
            r19 = 128(0x80, double:6.3E-322)
            int r17 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r17 >= 0) goto La0
            int r17 = r13 << 3
            int r17 = r17 + r5
            r18 = r10[r17]     // Catch: java.lang.Throwable -> Ld2
            r17 = r11[r17]     // Catch: java.lang.Throwable -> Ld2
            r7 = r18
            androidx.compose.runtime.snapshots.StateObject r7 = (androidx.compose.runtime.snapshots.StateObject) r7     // Catch: java.lang.Throwable -> Ld2
            int r3 = r9 + r17
            r8.setElement(r3)     // Catch: java.lang.Throwable -> Ld2
            kotlin.jvm.functions.Function1 r3 = r23.getReadObserver()     // Catch: java.lang.Throwable -> Ld2
            if (r3 == 0) goto L9d
            r3.invoke(r7)     // Catch: java.lang.Throwable -> Ld2
        L9d:
            r3 = 8
            goto La1
        La0:
            r3 = r7
        La1:
            long r14 = r14 >> r3
            int r5 = r5 + 1
            r7 = r3
            r3 = r23
            goto L77
        La8:
            r3 = r7
            if (r6 != r3) goto Lb6
        Lab:
            if (r13 == r12) goto Lb6
            int r13 = r13 + 1
            r3 = r23
            r7 = r24
            r5 = 1
            r6 = 0
            goto L58
        Lb6:
            r8.setElement(r9)     // Catch: java.lang.Throwable -> Ld2
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Ld2
            int r3 = r4.getSize()
            if (r3 <= 0) goto Leb
            java.lang.Object[] r4 = r4.getContent()
            r6 = 0
        Lc6:
            r5 = r4[r6]
            androidx.compose.runtime.DerivedStateObserver r5 = (androidx.compose.runtime.DerivedStateObserver) r5
            r5.done(r2)
            r5 = 1
            int r6 = r6 + r5
            if (r6 < r3) goto Lc6
            goto Leb
        Ld2:
            r0 = move-exception
            int r3 = r4.getSize()
            if (r3 <= 0) goto Lea
            java.lang.Object[] r4 = r4.getContent()
            r6 = 0
        Lde:
            r5 = r4[r6]
            androidx.compose.runtime.DerivedStateObserver r5 = (androidx.compose.runtime.DerivedStateObserver) r5
            r5.done(r2)
            r5 = 1
            int r6 = r6 + r5
            if (r6 >= r3) goto Lea
            goto Lde
        Lea:
            throw r0
        Leb:
            return r0
        Lec:
            androidx.collection.MutableObjectIntMap r3 = new androidx.collection.MutableObjectIntMap
            r4 = 0
            r6 = 0
            r3.<init>(r6, r5, r4)
            androidx.compose.runtime.SnapshotThreadLocal r5 = androidx.compose.runtime.SnapshotStateKt__DerivedStateKt.access$getCalculationBlockNestedLevel$p()
            java.lang.Object r5 = r5.get()
            androidx.compose.runtime.internal.IntRef r5 = (androidx.compose.runtime.internal.IntRef) r5
            if (r5 != 0) goto L10b
            androidx.compose.runtime.internal.IntRef r5 = new androidx.compose.runtime.internal.IntRef
            r5.<init>(r6)
            androidx.compose.runtime.SnapshotThreadLocal r7 = androidx.compose.runtime.SnapshotStateKt__DerivedStateKt.access$getCalculationBlockNestedLevel$p()
            r7.set(r5)
        L10b:
            int r7 = r5.getElement()
            androidx.compose.runtime.collection.MutableVector r8 = androidx.compose.runtime.SnapshotStateKt.derivedStateObservers()
            int r9 = r8.getSize()
            if (r9 <= 0) goto L129
            java.lang.Object[] r10 = r8.getContent()
            r11 = r6
        L11e:
            r12 = r10[r11]
            androidx.compose.runtime.DerivedStateObserver r12 = (androidx.compose.runtime.DerivedStateObserver) r12
            r12.start(r2)
            r12 = 1
            int r11 = r11 + r12
            if (r11 < r9) goto L11e
        L129:
            int r9 = r7 + 1
            r5.setElement(r9)     // Catch: java.lang.Throwable -> L1e8
            androidx.compose.runtime.snapshots.Snapshot$Companion r9 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L1e8
            androidx.compose.runtime.DerivedSnapshotState$currentRecord$result$1$1$result$1 r10 = new androidx.compose.runtime.DerivedSnapshotState$currentRecord$result$1$1$result$1     // Catch: java.lang.Throwable -> L1e8
            r10.<init>(r1, r5, r3, r7)     // Catch: java.lang.Throwable -> L1e8
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10     // Catch: java.lang.Throwable -> L1e8
            r11 = r25
            java.lang.Object r4 = r9.observe(r10, r4, r11)     // Catch: java.lang.Throwable -> L1e8
            r5.setElement(r7)     // Catch: java.lang.Throwable -> L1e8
            int r5 = r8.getSize()
            if (r5 <= 0) goto L155
            java.lang.Object[] r7 = r8.getContent()
        L14a:
            r8 = r7[r6]
            androidx.compose.runtime.DerivedStateObserver r8 = (androidx.compose.runtime.DerivedStateObserver) r8
            r8.done(r2)
            r8 = 1
            int r6 = r6 + r8
            if (r6 < r5) goto L14a
        L155:
            java.lang.Object r2 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r2)
            androidx.compose.runtime.snapshots.Snapshot$Companion r5 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L1e5
            androidx.compose.runtime.snapshots.Snapshot r5 = r5.getCurrent()     // Catch: java.lang.Throwable -> L1e5
            java.lang.Object r6 = r22.getResult()     // Catch: java.lang.Throwable -> L1e5
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord$Companion r7 = androidx.compose.runtime.DerivedSnapshotState.ResultRecord.Companion     // Catch: java.lang.Throwable -> L1e5
            java.lang.Object r7 = r7.getUnset()     // Catch: java.lang.Throwable -> L1e5
            if (r6 == r7) goto L18d
            androidx.compose.runtime.SnapshotMutationPolicy r6 = r21.getPolicy()     // Catch: java.lang.Throwable -> L1e5
            if (r6 == 0) goto L18d
            java.lang.Object r7 = r22.getResult()     // Catch: java.lang.Throwable -> L1e5
            boolean r6 = r6.equivalent(r4, r7)     // Catch: java.lang.Throwable -> L1e5
            r7 = 1
            if (r6 != r7) goto L18d
            androidx.collection.ObjectIntMap r3 = (androidx.collection.ObjectIntMap) r3     // Catch: java.lang.Throwable -> L1e5
            r0.setDependencies(r3)     // Catch: java.lang.Throwable -> L1e5
            r3 = r1
            androidx.compose.runtime.DerivedState r3 = (androidx.compose.runtime.DerivedState) r3     // Catch: java.lang.Throwable -> L1e5
            int r3 = r0.readableHash(r3, r5)     // Catch: java.lang.Throwable -> L1e5
            r0.setResultHash(r3)     // Catch: java.lang.Throwable -> L1e5
            goto L1ac
        L18d:
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord<T> r0 = r1.first     // Catch: java.lang.Throwable -> L1e5
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0     // Catch: java.lang.Throwable -> L1e5
            r6 = r1
            androidx.compose.runtime.snapshots.StateObject r6 = (androidx.compose.runtime.snapshots.StateObject) r6     // Catch: java.lang.Throwable -> L1e5
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.newWritableRecord(r0, r6, r5)     // Catch: java.lang.Throwable -> L1e5
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord r0 = (androidx.compose.runtime.DerivedSnapshotState.ResultRecord) r0     // Catch: java.lang.Throwable -> L1e5
            androidx.collection.ObjectIntMap r3 = (androidx.collection.ObjectIntMap) r3     // Catch: java.lang.Throwable -> L1e5
            r0.setDependencies(r3)     // Catch: java.lang.Throwable -> L1e5
            r3 = r1
            androidx.compose.runtime.DerivedState r3 = (androidx.compose.runtime.DerivedState) r3     // Catch: java.lang.Throwable -> L1e5
            int r3 = r0.readableHash(r3, r5)     // Catch: java.lang.Throwable -> L1e5
            r0.setResultHash(r3)     // Catch: java.lang.Throwable -> L1e5
            r0.setResult(r4)     // Catch: java.lang.Throwable -> L1e5
        L1ac:
            monitor-exit(r2)
            androidx.compose.runtime.SnapshotThreadLocal r2 = androidx.compose.runtime.SnapshotStateKt__DerivedStateKt.access$getCalculationBlockNestedLevel$p()
            java.lang.Object r2 = r2.get()
            androidx.compose.runtime.internal.IntRef r2 = (androidx.compose.runtime.internal.IntRef) r2
            if (r2 == 0) goto L1e4
            int r2 = r2.getElement()
            if (r2 != 0) goto L1e4
            androidx.compose.runtime.snapshots.Snapshot$Companion r2 = androidx.compose.runtime.snapshots.Snapshot.Companion
            r2.notifyObjectsInitialized()
            java.lang.Object r2 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r2)
            androidx.compose.runtime.snapshots.Snapshot$Companion r3 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L1e1
            androidx.compose.runtime.snapshots.Snapshot r3 = r3.getCurrent()     // Catch: java.lang.Throwable -> L1e1
            int r4 = r3.getId()     // Catch: java.lang.Throwable -> L1e1
            r0.setValidSnapshotId(r4)     // Catch: java.lang.Throwable -> L1e1
            int r3 = r3.getWriteCount$runtime_release()     // Catch: java.lang.Throwable -> L1e1
            r0.setValidSnapshotWriteCount(r3)     // Catch: java.lang.Throwable -> L1e1
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1e1
            monitor-exit(r2)
            goto L1e4
        L1e1:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        L1e4:
            return r0
        L1e5:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        L1e8:
            r0 = move-exception
            int r3 = r8.getSize()
            if (r3 <= 0) goto L1ff
            java.lang.Object[] r4 = r8.getContent()
        L1f3:
            r5 = r4[r6]
            androidx.compose.runtime.DerivedStateObserver r5 = (androidx.compose.runtime.DerivedStateObserver) r5
            r5.done(r2)
            r5 = 1
            int r6 = r6 + r5
            if (r6 >= r3) goto L1ff
            goto L1f3
        L1ff:
            throw r0
    }

    private final java.lang.String displayValue() {
            r3 = this;
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord<T> r0 = r3.first
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord r0 = (androidx.compose.runtime.DerivedSnapshotState.ResultRecord) r0
            r1 = r3
            androidx.compose.runtime.DerivedState r1 = (androidx.compose.runtime.DerivedState) r1
            androidx.compose.runtime.snapshots.Snapshot$Companion r2 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r2 = r2.getCurrent()
            boolean r1 = r0.isValid(r1, r2)
            if (r1 == 0) goto L22
            java.lang.Object r0 = r0.getResult()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
        L22:
            java.lang.String r0 = "<Not calculated>"
            return r0
    }

    public static /* synthetic */ void getDebuggerDisplayValue$annotations() {
            return
    }

    public final androidx.compose.runtime.snapshots.StateRecord current(androidx.compose.runtime.snapshots.Snapshot r4) {
            r3 = this;
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord<T> r0 = r3.first
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0, r4)
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord r0 = (androidx.compose.runtime.DerivedSnapshotState.ResultRecord) r0
            r1 = 0
            kotlin.jvm.functions.Function0<T> r2 = r3.calculation
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord r4 = r3.currentRecord(r0, r4, r1, r2)
            androidx.compose.runtime.snapshots.StateRecord r4 = (androidx.compose.runtime.snapshots.StateRecord) r4
            return r4
    }

    @Override // androidx.compose.runtime.DerivedState
    public androidx.compose.runtime.DerivedState.Record<T> getCurrentRecord() {
            r4 = this;
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r0 = r0.getCurrent()
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord<T> r1 = r4.first
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.current(r1, r0)
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord r1 = (androidx.compose.runtime.DerivedSnapshotState.ResultRecord) r1
            r2 = 0
            kotlin.jvm.functions.Function0<T> r3 = r4.calculation
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord r0 = r4.currentRecord(r1, r0, r2, r3)
            androidx.compose.runtime.DerivedState$Record r0 = (androidx.compose.runtime.DerivedState.Record) r0
            return r0
    }

    public final T getDebuggerDisplayValue() {
            r3 = this;
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord<T> r0 = r3.first
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord r0 = (androidx.compose.runtime.DerivedSnapshotState.ResultRecord) r0
            r1 = r3
            androidx.compose.runtime.DerivedState r1 = (androidx.compose.runtime.DerivedState) r1
            androidx.compose.runtime.snapshots.Snapshot$Companion r2 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r2 = r2.getCurrent()
            boolean r1 = r0.isValid(r1, r2)
            if (r1 == 0) goto L1e
            java.lang.Object r0 = r0.getResult()
            goto L1f
        L1e:
            r0 = 0
        L1f:
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public androidx.compose.runtime.snapshots.StateRecord getFirstStateRecord() {
            r1 = this;
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord<T> r0 = r1.first
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            return r0
    }

    @Override // androidx.compose.runtime.DerivedState
    public androidx.compose.runtime.SnapshotMutationPolicy<T> getPolicy() {
            r1 = this;
            androidx.compose.runtime.SnapshotMutationPolicy<T> r0 = r1.policy
            return r0
    }

    @Override // androidx.compose.runtime.State
    public T getValue() {
            r4 = this;
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r0 = r0.getCurrent()
            kotlin.jvm.functions.Function1 r0 = r0.getReadObserver()
            if (r0 == 0) goto Lf
            r0.invoke(r4)
        Lf:
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r0 = r0.getCurrent()
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord<T> r1 = r4.first
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.current(r1, r0)
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord r1 = (androidx.compose.runtime.DerivedSnapshotState.ResultRecord) r1
            r2 = 1
            kotlin.jvm.functions.Function0<T> r3 = r4.calculation
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord r0 = r4.currentRecord(r1, r0, r2, r3)
            java.lang.Object r0 = r0.getResult()
            return r0
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public void prependStateRecord(androidx.compose.runtime.snapshots.StateRecord r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord r2 = (androidx.compose.runtime.DerivedSnapshotState.ResultRecord) r2
            r1.first = r2
            return
    }

    public java.lang.String toString() {
            r2 = this;
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord<T> r0 = r2.first
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            androidx.compose.runtime.snapshots.StateRecord r0 = androidx.compose.runtime.snapshots.SnapshotKt.current(r0)
            androidx.compose.runtime.DerivedSnapshotState$ResultRecord r0 = (androidx.compose.runtime.DerivedSnapshotState.ResultRecord) r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DerivedState(value="
            r0.<init>(r1)
            java.lang.String r1 = r2.displayValue()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ")@"
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.hashCode()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
