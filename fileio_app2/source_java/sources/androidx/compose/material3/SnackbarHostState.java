package androidx.compose.material3;
/* compiled from: SnackbarHost.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0012J6\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010\u001aR/\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Landroidx/compose/material3/SnackbarHostState;", "", "()V", "<set-?>", "Landroidx/compose/material3/SnackbarData;", "currentSnackbarData", "getCurrentSnackbarData", "()Landroidx/compose/material3/SnackbarData;", "setCurrentSnackbarData", "(Landroidx/compose/material3/SnackbarData;)V", "currentSnackbarData$delegate", "Landroidx/compose/runtime/MutableState;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "showSnackbar", "Landroidx/compose/material3/SnackbarResult;", "visuals", "Landroidx/compose/material3/SnackbarVisuals;", "(Landroidx/compose/material3/SnackbarVisuals;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "message", "", "actionLabel", "withDismissAction", "", "duration", "Landroidx/compose/material3/SnackbarDuration;", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/material3/SnackbarDuration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SnackbarDataImpl", "SnackbarVisualsImpl", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SnackbarHostState {
    public static final int $stable = 0;
    private final androidx.compose.runtime.MutableState currentSnackbarData$delegate;
    private final kotlinx.coroutines.sync.Mutex mutex;

    /* compiled from: SnackbarHost.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/SnackbarHostState$SnackbarDataImpl;", "Landroidx/compose/material3/SnackbarData;", "visuals", "Landroidx/compose/material3/SnackbarVisuals;", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "Landroidx/compose/material3/SnackbarResult;", "(Landroidx/compose/material3/SnackbarVisuals;Lkotlinx/coroutines/CancellableContinuation;)V", "getVisuals", "()Landroidx/compose/material3/SnackbarVisuals;", "dismiss", "", "equals", "", "other", "", "hashCode", "", "performAction", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class SnackbarDataImpl implements androidx.compose.material3.SnackbarData {
        private final kotlinx.coroutines.CancellableContinuation<androidx.compose.material3.SnackbarResult> continuation;
        private final androidx.compose.material3.SnackbarVisuals visuals;

        public SnackbarDataImpl(androidx.compose.material3.SnackbarVisuals r1, kotlinx.coroutines.CancellableContinuation<? super androidx.compose.material3.SnackbarResult> r2) {
                r0 = this;
                r0.<init>()
                r0.visuals = r1
                r0.continuation = r2
                return
        }

        @Override // androidx.compose.material3.SnackbarData
        public void dismiss() {
                r2 = this;
                kotlinx.coroutines.CancellableContinuation<androidx.compose.material3.SnackbarResult> r0 = r2.continuation
                boolean r0 = r0.isActive()
                if (r0 == 0) goto L17
                kotlinx.coroutines.CancellableContinuation<androidx.compose.material3.SnackbarResult> r0 = r2.continuation
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                kotlin.Result$Companion r1 = kotlin.Result.Companion
                androidx.compose.material3.SnackbarResult r1 = androidx.compose.material3.SnackbarResult.Dismissed
                java.lang.Object r1 = kotlin.Result.m6622constructorimpl(r1)
                r0.resumeWith(r1)
            L17:
                return
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 == 0) goto L2f
                java.lang.Class r2 = r4.getClass()
                java.lang.Class r3 = r5.getClass()
                if (r2 == r3) goto L12
                goto L2f
            L12:
                androidx.compose.material3.SnackbarHostState$SnackbarDataImpl r5 = (androidx.compose.material3.SnackbarHostState.SnackbarDataImpl) r5
                androidx.compose.material3.SnackbarVisuals r2 = r4.getVisuals()
                androidx.compose.material3.SnackbarVisuals r3 = r5.getVisuals()
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
                if (r2 != 0) goto L23
                return r1
            L23:
                kotlinx.coroutines.CancellableContinuation<androidx.compose.material3.SnackbarResult> r2 = r4.continuation
                kotlinx.coroutines.CancellableContinuation<androidx.compose.material3.SnackbarResult> r5 = r5.continuation
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)
                if (r5 != 0) goto L2e
                return r1
            L2e:
                return r0
            L2f:
                return r1
        }

        @Override // androidx.compose.material3.SnackbarData
        public androidx.compose.material3.SnackbarVisuals getVisuals() {
                r1 = this;
                androidx.compose.material3.SnackbarVisuals r0 = r1.visuals
                return r0
        }

        public int hashCode() {
                r2 = this;
                androidx.compose.material3.SnackbarVisuals r0 = r2.getVisuals()
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                kotlinx.coroutines.CancellableContinuation<androidx.compose.material3.SnackbarResult> r1 = r2.continuation
                int r1 = r1.hashCode()
                int r0 = r0 + r1
                return r0
        }

        @Override // androidx.compose.material3.SnackbarData
        public void performAction() {
                r2 = this;
                kotlinx.coroutines.CancellableContinuation<androidx.compose.material3.SnackbarResult> r0 = r2.continuation
                boolean r0 = r0.isActive()
                if (r0 == 0) goto L17
                kotlinx.coroutines.CancellableContinuation<androidx.compose.material3.SnackbarResult> r0 = r2.continuation
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                kotlin.Result$Companion r1 = kotlin.Result.Companion
                androidx.compose.material3.SnackbarResult r1 = androidx.compose.material3.SnackbarResult.ActionPerformed
                java.lang.Object r1 = kotlin.Result.m6622constructorimpl(r1)
                r0.resumeWith(r1)
            L17:
                return
        }
    }

    /* compiled from: SnackbarHost.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Landroidx/compose/material3/SnackbarHostState$SnackbarVisualsImpl;", "Landroidx/compose/material3/SnackbarVisuals;", "message", "", "actionLabel", "withDismissAction", "", "duration", "Landroidx/compose/material3/SnackbarDuration;", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/material3/SnackbarDuration;)V", "getActionLabel", "()Ljava/lang/String;", "getDuration", "()Landroidx/compose/material3/SnackbarDuration;", "getMessage", "getWithDismissAction", "()Z", "equals", "other", "", "hashCode", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class SnackbarVisualsImpl implements androidx.compose.material3.SnackbarVisuals {
        private final java.lang.String actionLabel;
        private final androidx.compose.material3.SnackbarDuration duration;
        private final java.lang.String message;
        private final boolean withDismissAction;

        public SnackbarVisualsImpl(java.lang.String r1, java.lang.String r2, boolean r3, androidx.compose.material3.SnackbarDuration r4) {
                r0 = this;
                r0.<init>()
                r0.message = r1
                r0.actionLabel = r2
                r0.withDismissAction = r3
                r0.duration = r4
                return
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 == 0) goto L49
                java.lang.Class r2 = r4.getClass()
                java.lang.Class r3 = r5.getClass()
                if (r2 == r3) goto L12
                goto L49
            L12:
                androidx.compose.material3.SnackbarHostState$SnackbarVisualsImpl r5 = (androidx.compose.material3.SnackbarHostState.SnackbarVisualsImpl) r5
                java.lang.String r2 = r4.getMessage()
                java.lang.String r3 = r5.getMessage()
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
                if (r2 != 0) goto L23
                return r1
            L23:
                java.lang.String r2 = r4.getActionLabel()
                java.lang.String r3 = r5.getActionLabel()
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
                if (r2 != 0) goto L32
                return r1
            L32:
                boolean r2 = r4.getWithDismissAction()
                boolean r3 = r5.getWithDismissAction()
                if (r2 == r3) goto L3d
                return r1
            L3d:
                androidx.compose.material3.SnackbarDuration r2 = r4.getDuration()
                androidx.compose.material3.SnackbarDuration r5 = r5.getDuration()
                if (r2 == r5) goto L48
                return r1
            L48:
                return r0
            L49:
                return r1
        }

        @Override // androidx.compose.material3.SnackbarVisuals
        public java.lang.String getActionLabel() {
                r1 = this;
                java.lang.String r0 = r1.actionLabel
                return r0
        }

        @Override // androidx.compose.material3.SnackbarVisuals
        public androidx.compose.material3.SnackbarDuration getDuration() {
                r1 = this;
                androidx.compose.material3.SnackbarDuration r0 = r1.duration
                return r0
        }

        @Override // androidx.compose.material3.SnackbarVisuals
        public java.lang.String getMessage() {
                r1 = this;
                java.lang.String r0 = r1.message
                return r0
        }

        @Override // androidx.compose.material3.SnackbarVisuals
        public boolean getWithDismissAction() {
                r1 = this;
                boolean r0 = r1.withDismissAction
                return r0
        }

        public int hashCode() {
                r2 = this;
                java.lang.String r0 = r2.getMessage()
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.lang.String r1 = r2.getActionLabel()
                if (r1 == 0) goto L15
                int r1 = r1.hashCode()
                goto L16
            L15:
                r1 = 0
            L16:
                int r0 = r0 + r1
                int r0 = r0 * 31
                boolean r1 = r2.getWithDismissAction()
                int r1 = java.lang.Boolean.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                androidx.compose.material3.SnackbarDuration r1 = r2.getDuration()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
                return r0
        }
    }

    static {
            return
    }

    public SnackbarHostState() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r1 = 1
            r2 = 0
            kotlinx.coroutines.sync.Mutex r0 = kotlinx.coroutines.sync.MutexKt.Mutex$default(r0, r1, r2)
            r3.mutex = r0
            r0 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r2, r0, r2)
            r3.currentSnackbarData$delegate = r0
            return
    }

    public static final /* synthetic */ void access$setCurrentSnackbarData(androidx.compose.material3.SnackbarHostState r0, androidx.compose.material3.SnackbarData r1) {
            r0.setCurrentSnackbarData(r1)
            return
    }

    private final void setCurrentSnackbarData(androidx.compose.material3.SnackbarData r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.currentSnackbarData$delegate
            r0.setValue(r2)
            return
    }

    public static /* synthetic */ java.lang.Object showSnackbar$default(androidx.compose.material3.SnackbarHostState r6, java.lang.String r7, java.lang.String r8, boolean r9, androidx.compose.material3.SnackbarDuration r10, kotlin.coroutines.Continuation r11, int r12, java.lang.Object r13) {
            r13 = r12 & 2
            if (r13 == 0) goto L5
            r8 = 0
        L5:
            r2 = r8
            r8 = r12 & 4
            if (r8 == 0) goto Lb
            r9 = 0
        Lb:
            r3 = r9
            r8 = r12 & 8
            if (r8 == 0) goto L18
            if (r2 != 0) goto L15
            androidx.compose.material3.SnackbarDuration r8 = androidx.compose.material3.SnackbarDuration.Short
            goto L17
        L15:
            androidx.compose.material3.SnackbarDuration r8 = androidx.compose.material3.SnackbarDuration.Indefinite
        L17:
            r10 = r8
        L18:
            r4 = r10
            r0 = r6
            r1 = r7
            r5 = r11
            java.lang.Object r6 = r0.showSnackbar(r1, r2, r3, r4, r5)
            return r6
    }

    public final androidx.compose.material3.SnackbarData getCurrentSnackbarData() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.currentSnackbarData$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.material3.SnackbarData r0 = (androidx.compose.material3.SnackbarData) r0
            return r0
    }

    public final java.lang.Object showSnackbar(androidx.compose.material3.SnackbarVisuals r9, kotlin.coroutines.Continuation<? super androidx.compose.material3.SnackbarResult> r10) {
            r8 = this;
            boolean r0 = r10 instanceof androidx.compose.material3.SnackbarHostState$showSnackbar$2
            if (r0 == 0) goto L14
            r0 = r10
            androidx.compose.material3.SnackbarHostState$showSnackbar$2 r0 = (androidx.compose.material3.SnackbarHostState$showSnackbar$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 - r2
            r0.label = r10
            goto L19
        L14:
            androidx.compose.material3.SnackbarHostState$showSnackbar$2 r0 = new androidx.compose.material3.SnackbarHostState$showSnackbar$2
            r0.<init>(r8, r10)
        L19:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L5c
            if (r2 == r4) goto L4a
            if (r2 != r3) goto L42
            java.lang.Object r9 = r0.L$3
            androidx.compose.material3.SnackbarHostState$showSnackbar$2 r9 = (androidx.compose.material3.SnackbarHostState$showSnackbar$2) r9
            java.lang.Object r9 = r0.L$2
            kotlinx.coroutines.sync.Mutex r9 = (kotlinx.coroutines.sync.Mutex) r9
            java.lang.Object r1 = r0.L$1
            androidx.compose.material3.SnackbarVisuals r1 = (androidx.compose.material3.SnackbarVisuals) r1
            java.lang.Object r0 = r0.L$0
            androidx.compose.material3.SnackbarHostState r0 = (androidx.compose.material3.SnackbarHostState) r0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L3f
            goto Lad
        L3f:
            r10 = move-exception
            goto Lb9
        L42:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L4a:
            java.lang.Object r9 = r0.L$2
            kotlinx.coroutines.sync.Mutex r9 = (kotlinx.coroutines.sync.Mutex) r9
            java.lang.Object r2 = r0.L$1
            androidx.compose.material3.SnackbarVisuals r2 = (androidx.compose.material3.SnackbarVisuals) r2
            java.lang.Object r6 = r0.L$0
            androidx.compose.material3.SnackbarHostState r6 = (androidx.compose.material3.SnackbarHostState) r6
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r9
            r9 = r2
            goto L71
        L5c:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.sync.Mutex r10 = r8.mutex
            r0.L$0 = r8
            r0.L$1 = r9
            r0.L$2 = r10
            r0.label = r4
            java.lang.Object r2 = r10.lock(r5, r0)
            if (r2 != r1) goto L70
            return r1
        L70:
            r6 = r8
        L71:
            r0.L$0 = r6     // Catch: java.lang.Throwable -> Lb4
            r0.L$1 = r9     // Catch: java.lang.Throwable -> Lb4
            r0.L$2 = r10     // Catch: java.lang.Throwable -> Lb4
            r0.L$3 = r0     // Catch: java.lang.Throwable -> Lb4
            r0.label = r3     // Catch: java.lang.Throwable -> Lb4
            r2 = r0
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2     // Catch: java.lang.Throwable -> Lb4
            kotlinx.coroutines.CancellableContinuationImpl r3 = new kotlinx.coroutines.CancellableContinuationImpl     // Catch: java.lang.Throwable -> Lb4
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r2)     // Catch: java.lang.Throwable -> Lb4
            r3.<init>(r2, r4)     // Catch: java.lang.Throwable -> Lb4
            r3.initCancellability()     // Catch: java.lang.Throwable -> Lb4
            r2 = r3
            kotlinx.coroutines.CancellableContinuation r2 = (kotlinx.coroutines.CancellableContinuation) r2     // Catch: java.lang.Throwable -> Lb4
            androidx.compose.material3.SnackbarHostState$SnackbarDataImpl r4 = new androidx.compose.material3.SnackbarHostState$SnackbarDataImpl     // Catch: java.lang.Throwable -> Lb4
            r4.<init>(r9, r2)     // Catch: java.lang.Throwable -> Lb4
            androidx.compose.material3.SnackbarData r4 = (androidx.compose.material3.SnackbarData) r4     // Catch: java.lang.Throwable -> Lb4
            access$setCurrentSnackbarData(r6, r4)     // Catch: java.lang.Throwable -> Lb4
            java.lang.Object r9 = r3.getResult()     // Catch: java.lang.Throwable -> Lb4
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Throwable -> Lb4
            if (r9 != r2) goto La6
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0     // Catch: java.lang.Throwable -> Lb4
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)     // Catch: java.lang.Throwable -> Lb4
        La6:
            if (r9 != r1) goto La9
            return r1
        La9:
            r0 = r6
            r7 = r10
            r10 = r9
            r9 = r7
        Lad:
            r0.setCurrentSnackbarData(r5)     // Catch: java.lang.Throwable -> Lbd
            r9.unlock(r5)
            return r10
        Lb4:
            r9 = move-exception
            r0 = r6
            r7 = r10
            r10 = r9
            r9 = r7
        Lb9:
            r0.setCurrentSnackbarData(r5)     // Catch: java.lang.Throwable -> Lbd
            throw r10     // Catch: java.lang.Throwable -> Lbd
        Lbd:
            r10 = move-exception
            r9.unlock(r5)
            throw r10
    }

    public final java.lang.Object showSnackbar(java.lang.String r2, java.lang.String r3, boolean r4, androidx.compose.material3.SnackbarDuration r5, kotlin.coroutines.Continuation<? super androidx.compose.material3.SnackbarResult> r6) {
            r1 = this;
            androidx.compose.material3.SnackbarHostState$SnackbarVisualsImpl r0 = new androidx.compose.material3.SnackbarHostState$SnackbarVisualsImpl
            r0.<init>(r2, r3, r4, r5)
            androidx.compose.material3.SnackbarVisuals r0 = (androidx.compose.material3.SnackbarVisuals) r0
            java.lang.Object r2 = r1.showSnackbar(r0, r6)
            return r2
    }
}
