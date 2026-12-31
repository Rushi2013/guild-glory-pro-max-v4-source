package kotlinx.coroutines.internal;
/* compiled from: StackTraceRecovery.kt */
@kotlin.Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u001a9\u0010\b\u001a\u0002H\t\"\b\b\u0000\u0010\t*\u00020\n2\u0006\u0010\u000b\u001a\u0002H\t2\u0006\u0010\f\u001a\u0002H\t2\u0010\u0010\r\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\u000f0\u000eH\u0002¢\u0006\u0002\u0010\u0010\u001a\u001e\u0010\u0011\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\u000f0\u000e2\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014H\u0002\u001a1\u0010\u0015\u001a\u00020\u00162\u0010\u0010\u0017\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\u000f0\u00182\u0010\u0010\f\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\u000f0\u000eH\u0002¢\u0006\u0002\u0010\u0019\u001a\u0019\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\nH\u0080Hø\u0001\u0000¢\u0006\u0002\u0010\u001d\u001a+\u0010\u001e\u001a\u0002H\t\"\b\b\u0000\u0010\t*\u00020\n2\u0006\u0010\u001c\u001a\u0002H\t2\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014H\u0002¢\u0006\u0002\u0010\u001f\u001a\u001f\u0010 \u001a\u0002H\t\"\b\b\u0000\u0010\t*\u00020\n2\u0006\u0010\u001c\u001a\u0002H\tH\u0000¢\u0006\u0002\u0010!\u001a,\u0010 \u001a\u0002H\t\"\b\b\u0000\u0010\t*\u00020\n2\u0006\u0010\u001c\u001a\u0002H\t2\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\"H\u0080\b¢\u0006\u0002\u0010#\u001a \u0010$\u001a\u0002H\t\"\b\b\u0000\u0010\t*\u00020\n2\u0006\u0010\u001c\u001a\u0002H\tH\u0081\b¢\u0006\u0002\u0010!\u001a\u001f\u0010%\u001a\u0002H\t\"\b\b\u0000\u0010\t*\u00020\n2\u0006\u0010\u001c\u001a\u0002H\tH\u0001¢\u0006\u0002\u0010!\u001a1\u0010&\u001a\u0018\u0012\u0004\u0012\u0002H\t\u0012\u000e\u0012\f\u0012\b\u0012\u00060\u0001j\u0002`\u000f0\u00180'\"\b\b\u0000\u0010\t*\u00020\n*\u0002H\tH\u0002¢\u0006\u0002\u0010(\u001a\u001c\u0010)\u001a\u00020**\u00060\u0001j\u0002`\u000f2\n\u0010+\u001a\u00060\u0001j\u0002`\u000fH\u0002\u001a#\u0010,\u001a\u00020-*\f\u0012\b\u0012\u00060\u0001j\u0002`\u000f0\u00182\u0006\u0010.\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010/\u001a\u0014\u00100\u001a\u00020\u0016*\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0000\u001a\u0010\u00101\u001a\u00020**\u00060\u0001j\u0002`\u000fH\u0000\u001a\u001b\u00102\u001a\u0002H\t\"\b\b\u0000\u0010\t*\u00020\n*\u0002H\tH\u0002¢\u0006\u0002\u0010!\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0004\u001a\n \u0005*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000*\f\b\u0000\u00103\"\u00020\u00132\u00020\u0013*\f\b\u0000\u00104\"\u00020\u00012\u00020\u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u00065"}, d2 = {"ARTIFICIAL_FRAME", "Ljava/lang/StackTraceElement;", "baseContinuationImplClass", "", "baseContinuationImplClassName", "kotlin.jvm.PlatformType", "stackTraceRecoveryClass", "stackTraceRecoveryClassName", "createFinalException", "E", "", "cause", "result", "resultStackTrace", "Ljava/util/ArrayDeque;", "Lkotlinx/coroutines/internal/StackTraceElement;", "(Ljava/lang/Throwable;Ljava/lang/Throwable;Ljava/util/ArrayDeque;)Ljava/lang/Throwable;", "createStackTrace", "continuation", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "mergeRecoveredTraces", "", "recoveredStacktrace", "", "([Ljava/lang/StackTraceElement;Ljava/util/ArrayDeque;)V", "recoverAndThrow", "", "exception", "(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recoverFromStackFrame", "(Ljava/lang/Throwable;Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)Ljava/lang/Throwable;", "recoverStackTrace", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Throwable;", "unwrap", "unwrapImpl", "causeAndStacktrace", "Lkotlin/Pair;", "(Ljava/lang/Throwable;)Lkotlin/Pair;", "elementWiseEquals", "", "e", "firstFrameIndex", "", "methodName", "([Ljava/lang/StackTraceElement;Ljava/lang/String;)I", "initCause", "isArtificial", "sanitizeStackTrace", "CoroutineStackFrame", "StackTraceElement", "kotlinx-coroutines-core"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class StackTraceRecoveryKt {
    private static final java.lang.StackTraceElement ARTIFICIAL_FRAME = null;
    private static final java.lang.String baseContinuationImplClass = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
    private static final java.lang.String baseContinuationImplClassName = null;
    private static final java.lang.String stackTraceRecoveryClass = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
    private static final java.lang.String stackTraceRecoveryClassName = null;

    static {
            java.lang.String r0 = "kotlinx.coroutines.internal.StackTraceRecoveryKt"
            java.lang.String r1 = "kotlin.coroutines.jvm.internal.BaseContinuationImpl"
            _COROUTINE.ArtificialStackFrames r2 = new _COROUTINE.ArtificialStackFrames
            r2.<init>()
            java.lang.StackTraceElement r2 = r2.coroutineBoundary()
            kotlinx.coroutines.internal.StackTraceRecoveryKt.ARTIFICIAL_FRAME = r2
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L1e
            java.lang.Class r2 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> L1e
            java.lang.String r2 = r2.getCanonicalName()     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r2 = kotlin.Result.m6622constructorimpl(r2)     // Catch: java.lang.Throwable -> L1e
            goto L29
        L1e:
            r2 = move-exception
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = kotlin.Result.m6622constructorimpl(r2)
        L29:
            java.lang.Throwable r3 = kotlin.Result.m6625exceptionOrNullimpl(r2)
            if (r3 != 0) goto L30
            r1 = r2
        L30:
            java.lang.String r1 = (java.lang.String) r1
            kotlinx.coroutines.internal.StackTraceRecoveryKt.baseContinuationImplClassName = r1
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L43
            java.lang.Class r1 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> L43
            java.lang.String r1 = r1.getCanonicalName()     // Catch: java.lang.Throwable -> L43
            java.lang.Object r1 = kotlin.Result.m6622constructorimpl(r1)     // Catch: java.lang.Throwable -> L43
            goto L4e
        L43:
            r1 = move-exception
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            java.lang.Object r1 = kotlin.Result.m6622constructorimpl(r1)
        L4e:
            java.lang.Throwable r2 = kotlin.Result.m6625exceptionOrNullimpl(r1)
            if (r2 != 0) goto L55
            r0 = r1
        L55:
            java.lang.String r0 = (java.lang.String) r0
            kotlinx.coroutines.internal.StackTraceRecoveryKt.stackTraceRecoveryClassName = r0
            return
    }

    public static /* synthetic */ void CoroutineStackFrame$annotations() {
            return
    }

    public static /* synthetic */ void StackTraceElement$annotations() {
            return
    }

    public static final /* synthetic */ java.lang.Throwable access$recoverFromStackFrame(java.lang.Throwable r0, kotlin.coroutines.jvm.internal.CoroutineStackFrame r1) {
            java.lang.Throwable r0 = recoverFromStackFrame(r0, r1)
            return r0
    }

    private static final <E extends java.lang.Throwable> kotlin.Pair<E, java.lang.StackTraceElement[]> causeAndStacktrace(E r6) {
            java.lang.Throwable r0 = r6.getCause()
            r1 = 0
            if (r0 == 0) goto L34
            java.lang.Class r2 = r0.getClass()
            java.lang.Class r3 = r6.getClass()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 == 0) goto L34
            java.lang.StackTraceElement[] r2 = r6.getStackTrace()
            int r3 = r2.length
            r4 = r1
        L1b:
            if (r4 >= r3) goto L2d
            r5 = r2[r4]
            boolean r5 = isArtificial(r5)
            if (r5 == 0) goto L2a
            kotlin.Pair r6 = kotlin.TuplesKt.to(r0, r2)
            goto L3a
        L2a:
            int r4 = r4 + 1
            goto L1b
        L2d:
            java.lang.StackTraceElement[] r0 = new java.lang.StackTraceElement[r1]
            kotlin.Pair r6 = kotlin.TuplesKt.to(r6, r0)
            goto L3a
        L34:
            java.lang.StackTraceElement[] r0 = new java.lang.StackTraceElement[r1]
            kotlin.Pair r6 = kotlin.TuplesKt.to(r6, r0)
        L3a:
            return r6
    }

    private static final <E extends java.lang.Throwable> E createFinalException(E r5, E r6, java.util.ArrayDeque<java.lang.StackTraceElement> r7) {
            java.lang.StackTraceElement r0 = kotlinx.coroutines.internal.StackTraceRecoveryKt.ARTIFICIAL_FRAME
            r7.addFirst(r0)
            java.lang.StackTraceElement[] r5 = r5.getStackTrace()
            java.lang.String r0 = kotlinx.coroutines.internal.StackTraceRecoveryKt.baseContinuationImplClassName
            int r0 = firstFrameIndex(r5, r0)
            r1 = -1
            r2 = 0
            if (r0 != r1) goto L21
            java.util.Collection r7 = (java.util.Collection) r7
            java.lang.StackTraceElement[] r5 = new java.lang.StackTraceElement[r2]
            java.lang.Object[] r5 = r7.toArray(r5)
            java.lang.StackTraceElement[] r5 = (java.lang.StackTraceElement[]) r5
            r6.setStackTrace(r5)
            return r6
        L21:
            int r1 = r7.size()
            int r1 = r1 + r0
            java.lang.StackTraceElement[] r1 = new java.lang.StackTraceElement[r1]
            r3 = r2
        L29:
            if (r3 >= r0) goto L32
            r4 = r5[r3]
            r1[r3] = r4
            int r3 = r3 + 1
            goto L29
        L32:
            java.util.Iterator r5 = r7.iterator()
        L36:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L49
            int r7 = r2 + 1
            java.lang.Object r3 = r5.next()
            java.lang.StackTraceElement r3 = (java.lang.StackTraceElement) r3
            int r2 = r2 + r0
            r1[r2] = r3
            r2 = r7
            goto L36
        L49:
            r6.setStackTrace(r1)
            return r6
    }

    private static final java.util.ArrayDeque<java.lang.StackTraceElement> createStackTrace(kotlin.coroutines.jvm.internal.CoroutineStackFrame r2) {
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            java.lang.StackTraceElement r1 = r2.getStackTraceElement()
            if (r1 == 0) goto Le
            r0.add(r1)
        Le:
            boolean r1 = r2 instanceof kotlin.coroutines.jvm.internal.CoroutineStackFrame
            if (r1 == 0) goto L13
            goto L14
        L13:
            r2 = 0
        L14:
            if (r2 == 0) goto L27
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r2 = r2.getCallerFrame()
            if (r2 != 0) goto L1d
            goto L27
        L1d:
            java.lang.StackTraceElement r1 = r2.getStackTraceElement()
            if (r1 == 0) goto Le
            r0.add(r1)
            goto Le
        L27:
            return r0
    }

    private static final boolean elementWiseEquals(java.lang.StackTraceElement r2, java.lang.StackTraceElement r3) {
            int r0 = r2.getLineNumber()
            int r1 = r3.getLineNumber()
            if (r0 != r1) goto L36
            java.lang.String r0 = r2.getMethodName()
            java.lang.String r1 = r3.getMethodName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L36
            java.lang.String r0 = r2.getFileName()
            java.lang.String r1 = r3.getFileName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L36
            java.lang.String r2 = r2.getClassName()
            java.lang.String r3 = r3.getClassName()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 == 0) goto L36
            r2 = 1
            goto L37
        L36:
            r2 = 0
        L37:
            return r2
    }

    private static final int firstFrameIndex(java.lang.StackTraceElement[] r3, java.lang.String r4) {
            int r0 = r3.length
            r1 = 0
        L2:
            if (r1 >= r0) goto L14
            r2 = r3[r1]
            java.lang.String r2 = r2.getClassName()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
            if (r2 == 0) goto L11
            goto L15
        L11:
            int r1 = r1 + 1
            goto L2
        L14:
            r1 = -1
        L15:
            return r1
    }

    public static final void initCause(java.lang.Throwable r0, java.lang.Throwable r1) {
            r0.initCause(r1)
            return
    }

    public static final boolean isArtificial(java.lang.StackTraceElement r4) {
            java.lang.String r4 = r4.getClassName()
            java.lang.String r0 = _COROUTINE.CoroutineDebuggingKt.getARTIFICIAL_FRAME_PACKAGE_NAME()
            r1 = 2
            r2 = 0
            r3 = 0
            boolean r4 = kotlin.text.StringsKt.startsWith$default(r4, r0, r3, r1, r2)
            return r4
    }

    private static final void mergeRecoveredTraces(java.lang.StackTraceElement[] r4, java.util.ArrayDeque<java.lang.StackTraceElement> r5) {
            int r0 = r4.length
            r1 = 0
        L2:
            if (r1 >= r0) goto L10
            r2 = r4[r1]
            boolean r2 = isArtificial(r2)
            if (r2 == 0) goto Ld
            goto L11
        Ld:
            int r1 = r1 + 1
            goto L2
        L10:
            r1 = -1
        L11:
            int r1 = r1 + 1
            int r0 = r4.length
            int r0 = r0 + (-1)
            if (r1 > r0) goto L33
        L18:
            r2 = r4[r0]
            java.lang.Object r3 = r5.getLast()
            java.lang.StackTraceElement r3 = (java.lang.StackTraceElement) r3
            boolean r2 = elementWiseEquals(r2, r3)
            if (r2 == 0) goto L29
            r5.removeLast()
        L29:
            r2 = r4[r0]
            r5.addFirst(r2)
            if (r0 == r1) goto L33
            int r0 = r0 + (-1)
            goto L18
        L33:
            return
    }

    public static final java.lang.Object recoverAndThrow(java.lang.Throwable r1, kotlin.coroutines.Continuation<?> r2) {
            boolean r0 = kotlinx.coroutines.DebugKt.getRECOVER_STACK_TRACES()
            if (r0 == 0) goto L12
            boolean r0 = r2 instanceof kotlin.coroutines.jvm.internal.CoroutineStackFrame
            if (r0 != 0) goto Lb
            throw r1
        Lb:
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r2 = (kotlin.coroutines.jvm.internal.CoroutineStackFrame) r2
            java.lang.Throwable r1 = access$recoverFromStackFrame(r1, r2)
            throw r1
        L12:
            throw r1
    }

    private static final java.lang.Object recoverAndThrow$$forInline(java.lang.Throwable r1, kotlin.coroutines.Continuation<?> r2) {
            boolean r0 = kotlinx.coroutines.DebugKt.getRECOVER_STACK_TRACES()
            if (r0 == 0) goto L19
            r0 = 0
            kotlin.jvm.internal.InlineMarker.mark(r0)
            r0 = r2
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            boolean r0 = r2 instanceof kotlin.coroutines.jvm.internal.CoroutineStackFrame
            if (r0 != 0) goto L12
            throw r1
        L12:
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r2 = (kotlin.coroutines.jvm.internal.CoroutineStackFrame) r2
            java.lang.Throwable r1 = access$recoverFromStackFrame(r1, r2)
            throw r1
        L19:
            throw r1
    }

    private static final <E extends java.lang.Throwable> E recoverFromStackFrame(E r4, kotlin.coroutines.jvm.internal.CoroutineStackFrame r5) {
            kotlin.Pair r0 = causeAndStacktrace(r4)
            java.lang.Object r1 = r0.component1()
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            java.lang.Object r0 = r0.component2()
            java.lang.StackTraceElement[] r0 = (java.lang.StackTraceElement[]) r0
            java.lang.Throwable r2 = kotlinx.coroutines.internal.ExceptionsConstructorKt.tryCopyException(r1)
            if (r2 != 0) goto L17
            return r4
        L17:
            java.util.ArrayDeque r5 = createStackTrace(r5)
            boolean r3 = r5.isEmpty()
            if (r3 == 0) goto L22
            return r4
        L22:
            if (r1 == r4) goto L27
            mergeRecoveredTraces(r0, r5)
        L27:
            java.lang.Throwable r4 = createFinalException(r1, r2, r5)
            return r4
    }

    public static final <E extends java.lang.Throwable> E recoverStackTrace(E r1) {
            boolean r0 = kotlinx.coroutines.DebugKt.getRECOVER_STACK_TRACES()
            if (r0 != 0) goto L7
            return r1
        L7:
            java.lang.Throwable r0 = kotlinx.coroutines.internal.ExceptionsConstructorKt.tryCopyException(r1)
            if (r0 != 0) goto Le
            return r1
        Le:
            java.lang.Throwable r1 = sanitizeStackTrace(r0)
            return r1
    }

    public static final <E extends java.lang.Throwable> E recoverStackTrace(E r1, kotlin.coroutines.Continuation<?> r2) {
            boolean r0 = kotlinx.coroutines.DebugKt.getRECOVER_STACK_TRACES()
            if (r0 == 0) goto L11
            boolean r0 = r2 instanceof kotlin.coroutines.jvm.internal.CoroutineStackFrame
            if (r0 != 0) goto Lb
            goto L11
        Lb:
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r2 = (kotlin.coroutines.jvm.internal.CoroutineStackFrame) r2
            java.lang.Throwable r1 = access$recoverFromStackFrame(r1, r2)
        L11:
            return r1
    }

    private static final <E extends java.lang.Throwable> E sanitizeStackTrace(E r7) {
            java.lang.StackTraceElement[] r0 = r7.getStackTrace()
            int r1 = r0.length
            int r2 = r0.length
            r3 = -1
            int r2 = r2 + r3
            if (r2 < 0) goto L20
        La:
            int r4 = r2 + (-1)
            r5 = r0[r2]
            java.lang.String r6 = kotlinx.coroutines.internal.StackTraceRecoveryKt.stackTraceRecoveryClassName
            java.lang.String r5 = r5.getClassName()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r5)
            if (r5 == 0) goto L1b
            goto L21
        L1b:
            if (r4 >= 0) goto L1e
            goto L20
        L1e:
            r2 = r4
            goto La
        L20:
            r2 = r3
        L21:
            int r4 = r2 + 1
            java.lang.String r5 = kotlinx.coroutines.internal.StackTraceRecoveryKt.baseContinuationImplClassName
            int r5 = firstFrameIndex(r0, r5)
            r6 = 0
            if (r5 != r3) goto L2e
            r3 = r6
            goto L30
        L2e:
            int r3 = r1 - r5
        L30:
            int r1 = r1 - r2
            int r1 = r1 - r3
            java.lang.StackTraceElement[] r2 = new java.lang.StackTraceElement[r1]
        L34:
            if (r6 >= r1) goto L46
            if (r6 != 0) goto L3b
            java.lang.StackTraceElement r3 = kotlinx.coroutines.internal.StackTraceRecoveryKt.ARTIFICIAL_FRAME
            goto L41
        L3b:
            int r3 = r4 + r6
            int r3 = r3 + (-1)
            r3 = r0[r3]
        L41:
            r2[r6] = r3
            int r6 = r6 + 1
            goto L34
        L46:
            r7.setStackTrace(r2)
            return r7
    }

    public static final <E extends java.lang.Throwable> E unwrap(E r1) {
            boolean r0 = kotlinx.coroutines.DebugKt.getRECOVER_STACK_TRACES()
            if (r0 != 0) goto L7
            goto Lb
        L7:
            java.lang.Throwable r1 = unwrapImpl(r1)
        Lb:
            return r1
    }

    public static final <E extends java.lang.Throwable> E unwrapImpl(E r5) {
            java.lang.Throwable r0 = r5.getCause()
            if (r0 == 0) goto L29
            java.lang.Class r1 = r0.getClass()
            java.lang.Class r2 = r5.getClass()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L15
            goto L29
        L15:
            java.lang.StackTraceElement[] r1 = r5.getStackTrace()
            int r2 = r1.length
            r3 = 0
        L1b:
            if (r3 >= r2) goto L29
            r4 = r1[r3]
            boolean r4 = isArtificial(r4)
            if (r4 == 0) goto L26
            return r0
        L26:
            int r3 = r3 + 1
            goto L1b
        L29:
            return r5
    }
}
