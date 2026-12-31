package kotlinx.coroutines.debug.internal;
/* compiled from: DebugProbesImpl.kt */
@kotlin.Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001}B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u00101\u001a\b\u0012\u0004\u0012\u0002H302\"\u0004\b\u0000\u001032\f\u00104\u001a\b\u0012\u0004\u0012\u0002H3022\b\u00105\u001a\u0004\u0018\u000106H\u0002J\u0010\u00107\u001a\u00020\u00142\u0006\u00108\u001a\u000209H\u0001J\f\u0010:\u001a\b\u0012\u0004\u0012\u00020<0;J\u0011\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00010>¢\u0006\u0002\u0010?J9\u0010@\u001a\b\u0012\u0004\u0012\u0002HA0;\"\b\b\u0000\u0010A*\u00020\u00012\u001e\b\u0004\u0010B\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u0002HA0CH\u0082\bJ\u0010\u0010E\u001a\u00020\u00142\u0006\u00108\u001a\u000209H\u0002J\f\u0010F\u001a\b\u0012\u0004\u0012\u00020G0;J\"\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00040;2\u0006\u0010I\u001a\u00020<2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00040;J\u000e\u0010K\u001a\u00020)2\u0006\u0010I\u001a\u00020<J.\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00040;2\u0006\u0010M\u001a\u00020)2\b\u0010N\u001a\u0004\u0018\u00010'2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00040;H\u0002J=\u0010O\u001a\u000e\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020Q0P2\u0006\u0010R\u001a\u00020Q2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00040>2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00040;H\u0002¢\u0006\u0002\u0010TJ1\u0010U\u001a\u00020Q2\u0006\u0010V\u001a\u00020Q2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00040>2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00040;H\u0002¢\u0006\u0002\u0010WJ\u0016\u0010X\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0002J\u0015\u0010Y\u001a\u00020)2\u0006\u0010Z\u001a\u00020*H\u0000¢\u0006\u0002\b[J\r\u0010\\\u001a\u00020\u0014H\u0000¢\u0006\u0002\b]J\u001e\u0010^\u001a\u00020\u00142\u0006\u00108\u001a\u0002092\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00040;H\u0002J\u0014\u0010`\u001a\u00020\u00142\n\u0010a\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002J'\u0010b\u001a\b\u0012\u0004\u0012\u0002H302\"\u0004\b\u0000\u001032\f\u00104\u001a\b\u0012\u0004\u0012\u0002H302H\u0000¢\u0006\u0002\bcJ\u0019\u0010d\u001a\u00020\u00142\n\u00105\u001a\u0006\u0012\u0002\b\u000302H\u0000¢\u0006\u0002\beJ\u0019\u0010f\u001a\u00020\u00142\n\u00105\u001a\u0006\u0012\u0002\b\u000302H\u0000¢\u0006\u0002\bgJ%\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00040;\"\b\b\u0000\u00103*\u00020i2\u0006\u0010j\u001a\u0002H3H\u0002¢\u0006\u0002\u0010kJ\b\u0010l\u001a\u00020\u0014H\u0002J\b\u0010m\u001a\u00020\u0014H\u0002J\r\u0010n\u001a\u00020\u0014H\u0000¢\u0006\u0002\boJ\u0018\u0010p\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u00072\u0006\u0010M\u001a\u00020)H\u0002J\u001c\u0010q\u001a\u00020\u00142\n\u00105\u001a\u0006\u0012\u0002\b\u0003022\u0006\u0010M\u001a\u00020)H\u0002J(\u0010q\u001a\u00020\u00142\n\u0010a\u001a\u0006\u0012\u0002\b\u00030\u000b2\n\u00105\u001a\u0006\u0012\u0002\b\u0003022\u0006\u0010M\u001a\u00020)H\u0002J4\u0010r\u001a\u00020\u0014*\u00020*2\u0012\u0010s\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\b0t2\n\u0010u\u001a\u00060vj\u0002`w2\u0006\u0010x\u001a\u00020)H\u0002J\u0010\u0010y\u001a\u00020\u000f*\u0006\u0012\u0002\b\u00030\u000bH\u0002J\u0016\u0010a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b*\u0006\u0012\u0002\b\u000302H\u0002J\u0013\u0010a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b*\u00020\u0007H\u0082\u0010J\u000f\u0010z\u001a\u0004\u0018\u00010\u0007*\u00020\u0007H\u0082\u0010J\u0012\u0010{\u001a\u000206*\b\u0012\u0004\u0012\u00020\u00040;H\u0002J\f\u0010|\u001a\u00020)*\u00020\u0001H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\u000f0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u000fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\t\u0010\u001d\u001a\u00020\u001eX\u0082\u0004R\u0011\u0010\u001f\u001a\u00020\u000f8G¢\u0006\u0006\u001a\u0004\b \u0010\u0017R\u001a\u0010!\u001a\u00020\u000fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010\u0019R\t\u0010$\u001a\u00020%X\u0082\u0004R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010(\u001a\u00020)*\u00020*8BX\u0082\u0004¢\u0006\f\u0012\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0018\u0010/\u001a\u00020\u000f*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u0006~"}, d2 = {"Lkotlinx/coroutines/debug/internal/DebugProbesImpl;", "", "()V", "ARTIFICIAL_FRAME", "Ljava/lang/StackTraceElement;", "callerInfoCache", "Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;", "capturedCoroutines", "", "Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;", "getCapturedCoroutines", "()Ljava/util/Set;", "capturedCoroutinesMap", "", "dateFormat", "Ljava/text/SimpleDateFormat;", "dynamicAttach", "Lkotlin/Function1;", "", "enableCreationStackTraces", "getEnableCreationStackTraces$kotlinx_coroutines_core", "()Z", "setEnableCreationStackTraces$kotlinx_coroutines_core", "(Z)V", "ignoreCoroutinesWithEmptyContext", "getIgnoreCoroutinesWithEmptyContext", "setIgnoreCoroutinesWithEmptyContext", "installations", "Lkotlinx/atomicfu/AtomicInt;", "isInstalled", "isInstalled$kotlinx_coroutines_debug", "sanitizeStackTraces", "getSanitizeStackTraces$kotlinx_coroutines_core", "setSanitizeStackTraces$kotlinx_coroutines_core", "sequenceNumber", "Lkotlinx/atomicfu/AtomicLong;", "weakRefCleanerThread", "Ljava/lang/Thread;", "debugString", "", "Lkotlinx/coroutines/Job;", "getDebugString$annotations", "(Lkotlinx/coroutines/Job;)V", "getDebugString", "(Lkotlinx/coroutines/Job;)Ljava/lang/String;", "isInternalMethod", "(Ljava/lang/StackTraceElement;)Z", "createOwner", "Lkotlin/coroutines/Continuation;", "T", "completion", "frame", "Lkotlinx/coroutines/debug/internal/StackTraceFrame;", "dumpCoroutines", "out", "Ljava/io/PrintStream;", "dumpCoroutinesInfo", "", "Lkotlinx/coroutines/debug/internal/DebugCoroutineInfo;", "dumpCoroutinesInfoAsJsonAndReferences", "", "()[Ljava/lang/Object;", "dumpCoroutinesInfoImpl", "R", "create", "Lkotlin/Function2;", "Lkotlin/coroutines/CoroutineContext;", "dumpCoroutinesSynchronized", "dumpDebuggerInfo", "Lkotlinx/coroutines/debug/internal/DebuggerInfo;", "enhanceStackTraceWithThreadDump", "info", "coroutineTrace", "enhanceStackTraceWithThreadDumpAsJson", "enhanceStackTraceWithThreadDumpImpl", "state", "thread", "findContinuationStartIndex", "Lkotlin/Pair;", "", "indexOfResumeWith", "actualTrace", "(I[Ljava/lang/StackTraceElement;Ljava/util/List;)Lkotlin/Pair;", "findIndexOfFrame", "frameIndex", "(I[Ljava/lang/StackTraceElement;Ljava/util/List;)I", "getDynamicAttach", "hierarchyToString", "job", "hierarchyToString$kotlinx_coroutines_core", "install", "install$kotlinx_coroutines_core", "printStackTrace", "frames", "probeCoroutineCompleted", "owner", "probeCoroutineCreated", "probeCoroutineCreated$kotlinx_coroutines_core", "probeCoroutineResumed", "probeCoroutineResumed$kotlinx_coroutines_core", "probeCoroutineSuspended", "probeCoroutineSuspended$kotlinx_coroutines_core", "sanitizeStackTrace", "", "throwable", "(Ljava/lang/Throwable;)Ljava/util/List;", "startWeakRefCleanerThread", "stopWeakRefCleanerThread", "uninstall", "uninstall$kotlinx_coroutines_core", "updateRunningState", "updateState", "build", "map", "", "builder", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "indent", "isFinished", "realCaller", "toStackTraceFrame", "toStringRepr", "CoroutineOwner", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class DebugProbesImpl {
    private static final java.lang.StackTraceElement ARTIFICIAL_FRAME = null;
    public static final kotlinx.coroutines.debug.internal.DebugProbesImpl INSTANCE = null;
    private static final kotlinx.coroutines.debug.internal.ConcurrentWeakMap<kotlin.coroutines.jvm.internal.CoroutineStackFrame, kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl> callerInfoCache = null;
    private static final kotlinx.coroutines.debug.internal.ConcurrentWeakMap<kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner<?>, java.lang.Boolean> capturedCoroutinesMap = null;
    private static final java.text.SimpleDateFormat dateFormat = null;
    private static final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> dynamicAttach = null;
    private static boolean enableCreationStackTraces;
    private static boolean ignoreCoroutinesWithEmptyContext;
    private static final kotlinx.coroutines.debug.internal.DebugProbesImpl$Installations$kotlinx$VolatileWrapper installations$kotlinx$VolatileWrapper = null;
    private static boolean sanitizeStackTraces;
    private static final kotlinx.coroutines.debug.internal.DebugProbesImpl$SequenceNumber$kotlinx$VolatileWrapper sequenceNumber$kotlinx$VolatileWrapper = null;
    private static java.lang.Thread weakRefCleanerThread;

    /* compiled from: DebugProbesImpl.kt */
    @kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003B\u001d\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001e\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0016ø\u0001\u0000¢\u0006\u0002\u0010\u0019J\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\fX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;", "T", "Lkotlin/coroutines/Continuation;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "delegate", "info", "Lkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;", "(Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;)V", "callerFrame", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "frame", "Lkotlinx/coroutines/debug/internal/StackTraceFrame;", "getFrame", "()Lkotlinx/coroutines/debug/internal/StackTraceFrame;", "getStackTraceElement", "Ljava/lang/StackTraceElement;", "resumeWith", "", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "toString", "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    public static final class CoroutineOwner<T> implements kotlin.coroutines.Continuation<T>, kotlin.coroutines.jvm.internal.CoroutineStackFrame {
        public final kotlin.coroutines.Continuation<T> delegate;
        public final kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl info;

        public CoroutineOwner(kotlin.coroutines.Continuation<? super T> r1, kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl r2) {
                r0 = this;
                r0.<init>()
                r0.delegate = r1
                r0.info = r2
                return
        }

        private final kotlinx.coroutines.debug.internal.StackTraceFrame getFrame() {
                r1 = this;
                kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl r0 = r1.info
                kotlinx.coroutines.debug.internal.StackTraceFrame r0 = r0.getCreationStackBottom$kotlinx_coroutines_core()
                return r0
        }

        @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
        public kotlin.coroutines.jvm.internal.CoroutineStackFrame getCallerFrame() {
                r1 = this;
                kotlinx.coroutines.debug.internal.StackTraceFrame r0 = r1.getFrame()
                if (r0 == 0) goto Lb
                kotlin.coroutines.jvm.internal.CoroutineStackFrame r0 = r0.getCallerFrame()
                goto Lc
            Lb:
                r0 = 0
            Lc:
                return r0
        }

        @Override // kotlin.coroutines.Continuation
        public kotlin.coroutines.CoroutineContext getContext() {
                r1 = this;
                kotlin.coroutines.Continuation<T> r0 = r1.delegate
                kotlin.coroutines.CoroutineContext r0 = r0.getContext()
                return r0
        }

        @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
        public java.lang.StackTraceElement getStackTraceElement() {
                r1 = this;
                kotlinx.coroutines.debug.internal.StackTraceFrame r0 = r1.getFrame()
                if (r0 == 0) goto Lb
                java.lang.StackTraceElement r0 = r0.getStackTraceElement()
                goto Lc
            Lb:
                r0 = 0
            Lc:
                return r0
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(java.lang.Object r2) {
                r1 = this;
                kotlinx.coroutines.debug.internal.DebugProbesImpl r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl.INSTANCE
                kotlinx.coroutines.debug.internal.DebugProbesImpl.access$probeCoroutineCompleted(r0, r1)
                kotlin.coroutines.Continuation<T> r0 = r1.delegate
                r0.resumeWith(r2)
                return
        }

        public java.lang.String toString() {
                r1 = this;
                kotlin.coroutines.Continuation<T> r0 = r1.delegate
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            kotlinx.coroutines.debug.internal.DebugProbesImpl r0 = new kotlinx.coroutines.debug.internal.DebugProbesImpl
            r0.<init>()
            kotlinx.coroutines.debug.internal.DebugProbesImpl.INSTANCE = r0
            _COROUTINE.ArtificialStackFrames r1 = new _COROUTINE.ArtificialStackFrames
            r1.<init>()
            java.lang.StackTraceElement r1 = r1.coroutineCreation()
            kotlinx.coroutines.debug.internal.DebugProbesImpl.ARTIFICIAL_FRAME = r1
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat
            java.lang.String r2 = "yyyy/MM/dd HH:mm:ss"
            r1.<init>(r2)
            kotlinx.coroutines.debug.internal.DebugProbesImpl.dateFormat = r1
            kotlinx.coroutines.debug.internal.ConcurrentWeakMap r1 = new kotlinx.coroutines.debug.internal.ConcurrentWeakMap
            r2 = 0
            r3 = 1
            r4 = 0
            r1.<init>(r2, r3, r4)
            kotlinx.coroutines.debug.internal.DebugProbesImpl.capturedCoroutinesMap = r1
            kotlinx.coroutines.debug.internal.DebugProbesImpl.sanitizeStackTraces = r3
            kotlinx.coroutines.debug.internal.DebugProbesImpl.enableCreationStackTraces = r3
            kotlinx.coroutines.debug.internal.DebugProbesImpl.ignoreCoroutinesWithEmptyContext = r3
            kotlin.jvm.functions.Function1 r0 = r0.getDynamicAttach()
            kotlinx.coroutines.debug.internal.DebugProbesImpl.dynamicAttach = r0
            kotlinx.coroutines.debug.internal.ConcurrentWeakMap r0 = new kotlinx.coroutines.debug.internal.ConcurrentWeakMap
            r0.<init>(r3)
            kotlinx.coroutines.debug.internal.DebugProbesImpl.callerInfoCache = r0
            kotlinx.coroutines.debug.internal.DebugProbesImpl$Installations$kotlinx$VolatileWrapper r0 = new kotlinx.coroutines.debug.internal.DebugProbesImpl$Installations$kotlinx$VolatileWrapper
            r0.<init>(r4)
            kotlinx.coroutines.debug.internal.DebugProbesImpl.installations$kotlinx$VolatileWrapper = r0
            kotlinx.coroutines.debug.internal.DebugProbesImpl$SequenceNumber$kotlinx$VolatileWrapper r0 = new kotlinx.coroutines.debug.internal.DebugProbesImpl$SequenceNumber$kotlinx$VolatileWrapper
            r0.<init>(r4)
            kotlinx.coroutines.debug.internal.DebugProbesImpl.sequenceNumber$kotlinx$VolatileWrapper = r0
            return
    }

    private DebugProbesImpl() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ kotlinx.coroutines.debug.internal.ConcurrentWeakMap access$getCallerInfoCache$p() {
            kotlinx.coroutines.debug.internal.ConcurrentWeakMap<kotlin.coroutines.jvm.internal.CoroutineStackFrame, kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl> r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl.callerInfoCache
            return r0
    }

    public static final /* synthetic */ boolean access$isFinished(kotlinx.coroutines.debug.internal.DebugProbesImpl r0, kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner r1) {
            boolean r0 = r0.isFinished(r1)
            return r0
    }

    public static final /* synthetic */ void access$probeCoroutineCompleted(kotlinx.coroutines.debug.internal.DebugProbesImpl r0, kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner r1) {
            r0.probeCoroutineCompleted(r1)
            return
    }

    private final void build(kotlinx.coroutines.Job r7, java.util.Map<kotlinx.coroutines.Job, kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl> r8, java.lang.StringBuilder r9, java.lang.String r10) {
            r6 = this;
            java.lang.Object r0 = r8.get(r7)
            kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl r0 = (kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl) r0
            r1 = 9
            r2 = 10
            if (r0 != 0) goto L3e
            boolean r0 = r7 instanceof kotlinx.coroutines.internal.ScopeCoroutine
            if (r0 != 0) goto L8d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r0 = r0.append(r10)
            java.lang.String r3 = r6.getDebugString(r7)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            r9.append(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r10 = r0.append(r10)
            java.lang.StringBuilder r10 = r10.append(r1)
            java.lang.String r10 = r10.toString()
            goto L8d
        L3e:
            java.util.List r3 = r0.lastObservedStackTrace$kotlinx_coroutines_core()
            java.lang.Object r3 = kotlin.collections.CollectionsKt.firstOrNull(r3)
            java.lang.StackTraceElement r3 = (java.lang.StackTraceElement) r3
            java.lang.String r0 = r0.getState$kotlinx_coroutines_core()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.StringBuilder r4 = r4.append(r10)
            java.lang.String r5 = r6.getDebugString(r7)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = ", continuation is "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r0 = r4.append(r0)
            java.lang.String r4 = " at line "
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            r9.append(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r10 = r0.append(r10)
            java.lang.StringBuilder r10 = r10.append(r1)
            java.lang.String r10 = r10.toString()
        L8d:
            kotlin.sequences.Sequence r7 = r7.getChildren()
            java.util.Iterator r7 = r7.iterator()
        L95:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto La5
            java.lang.Object r0 = r7.next()
            kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
            r6.build(r0, r8, r9, r10)
            goto L95
        La5:
            return
    }

    private final <T> kotlin.coroutines.Continuation<T> createOwner(kotlin.coroutines.Continuation<? super T> r5, kotlinx.coroutines.debug.internal.StackTraceFrame r6) {
            r4 = this;
            boolean r0 = r4.isInstalled$kotlinx_coroutines_debug()
            if (r0 != 0) goto L7
            return r5
        L7:
            kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl r0 = new kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl
            kotlin.coroutines.CoroutineContext r1 = r5.getContext()
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = kotlinx.coroutines.debug.internal.DebugProbesImpl$SequenceNumber$kotlinx$VolatileWrapper.access$getSequenceNumber$FU$p()
            kotlinx.coroutines.debug.internal.DebugProbesImpl$SequenceNumber$kotlinx$VolatileWrapper r3 = kotlinx.coroutines.debug.internal.DebugProbesImpl.sequenceNumber$kotlinx$VolatileWrapper
            long r2 = r2.incrementAndGet(r3)
            r0.<init>(r1, r6, r2)
            kotlinx.coroutines.debug.internal.DebugProbesImpl$CoroutineOwner r6 = new kotlinx.coroutines.debug.internal.DebugProbesImpl$CoroutineOwner
            r6.<init>(r5, r0)
            kotlinx.coroutines.debug.internal.ConcurrentWeakMap<kotlinx.coroutines.debug.internal.DebugProbesImpl$CoroutineOwner<?>, java.lang.Boolean> r5 = kotlinx.coroutines.debug.internal.DebugProbesImpl.capturedCoroutinesMap
            r0 = r5
            java.util.Map r0 = (java.util.Map) r0
            r1 = 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.put(r6, r1)
            boolean r0 = r4.isInstalled$kotlinx_coroutines_debug()
            if (r0 != 0) goto L35
            r5.clear()
        L35:
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            return r6
    }

    private final <R> java.util.List<R> dumpCoroutinesInfoImpl(kotlin.jvm.functions.Function2<? super kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner<?>, ? super kotlin.coroutines.CoroutineContext, ? extends R> r3) {
            r2 = this;
            boolean r0 = r2.isInstalled$kotlinx_coroutines_debug()
            if (r0 == 0) goto L2b
            java.util.Set r0 = r2.getCapturedCoroutines()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            kotlin.sequences.Sequence r0 = kotlin.collections.CollectionsKt.asSequence(r0)
            kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpCoroutinesInfoImpl$$inlined$sortedBy$1 r1 = new kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpCoroutinesInfoImpl$$inlined$sortedBy$1
            r1.<init>()
            java.util.Comparator r1 = (java.util.Comparator) r1
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.sortedWith(r0, r1)
            kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpCoroutinesInfoImpl$3 r1 = new kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpCoroutinesInfoImpl$3
            r1.<init>(r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            kotlin.sequences.Sequence r3 = kotlin.sequences.SequencesKt.mapNotNull(r0, r1)
            java.util.List r3 = kotlin.sequences.SequencesKt.toList(r3)
            return r3
        L2b:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Debug probes are not installed"
            java.lang.String r0 = r0.toString()
            r3.<init>(r0)
            throw r3
    }

    private final void dumpCoroutinesSynchronized(java.io.PrintStream r10) {
            r9 = this;
            boolean r0 = r9.isInstalled$kotlinx_coroutines_debug()
            if (r0 == 0) goto Ld6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Coroutines dump "
            r0.<init>(r1)
            java.text.SimpleDateFormat r1 = kotlinx.coroutines.debug.internal.DebugProbesImpl.dateFormat
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r1 = r1.format(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r10.print(r0)
            java.util.Set r0 = r9.getCapturedCoroutines()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            kotlin.sequences.Sequence r0 = kotlin.collections.CollectionsKt.asSequence(r0)
            kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpCoroutinesSynchronized$2 r1 = kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpCoroutinesSynchronized$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.filter(r0, r1)
            kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpCoroutinesSynchronized$$inlined$sortedBy$1 r1 = new kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpCoroutinesSynchronized$$inlined$sortedBy$1
            r1.<init>()
            java.util.Comparator r1 = (java.util.Comparator) r1
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.sortedWith(r0, r1)
            java.util.Iterator r0 = r0.iterator()
        L47:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Ld5
            java.lang.Object r1 = r0.next()
            kotlinx.coroutines.debug.internal.DebugProbesImpl$CoroutineOwner r1 = (kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner) r1
            kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl r2 = r1.info
            java.util.List r3 = r2.lastObservedStackTrace$kotlinx_coroutines_core()
            kotlinx.coroutines.debug.internal.DebugProbesImpl r4 = kotlinx.coroutines.debug.internal.DebugProbesImpl.INSTANCE
            java.lang.String r5 = r2.getState$kotlinx_coroutines_core()
            java.lang.Thread r6 = r2.lastObservedThread
            java.util.List r5 = r4.enhanceStackTraceWithThreadDumpImpl(r5, r6, r3)
            java.lang.String r6 = r2.getState$kotlinx_coroutines_core()
            java.lang.String r7 = "RUNNING"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 == 0) goto L8b
            if (r5 != r3) goto L8b
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = r2.getState$kotlinx_coroutines_core()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = " (Last suspension stacktrace, not an actual stacktrace)"
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            goto L8f
        L8b:
            java.lang.String r6 = r2.getState$kotlinx_coroutines_core()
        L8f:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "\n\nCoroutine "
            r7.<init>(r8)
            kotlin.coroutines.Continuation<T> r1 = r1.delegate
            java.lang.StringBuilder r1 = r7.append(r1)
            java.lang.String r7 = ", state: "
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r1 = r1.toString()
            r10.print(r1)
            boolean r1 = r3.isEmpty()
            if (r1 == 0) goto Ld0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "\n\tat "
            r1.<init>(r3)
            java.lang.StackTraceElement r3 = kotlinx.coroutines.debug.internal.DebugProbesImpl.ARTIFICIAL_FRAME
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            r10.print(r1)
            java.util.List r1 = r2.getCreationStackTrace()
            r4.printStackTrace(r10, r1)
            goto L47
        Ld0:
            r4.printStackTrace(r10, r5)
            goto L47
        Ld5:
            return
        Ld6:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "Debug probes are not installed"
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
    }

    private final java.util.List<java.lang.StackTraceElement> enhanceStackTraceWithThreadDumpImpl(java.lang.String r7, java.lang.Thread r8, java.util.List<java.lang.StackTraceElement> r9) {
            r6 = this;
            java.lang.String r0 = "RUNNING"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r7 == 0) goto Lb1
            if (r8 != 0) goto Lc
            goto Lb1
        Lc:
            kotlin.Result$Companion r7 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L1a
            r7 = r6
            kotlinx.coroutines.debug.internal.DebugProbesImpl r7 = (kotlinx.coroutines.debug.internal.DebugProbesImpl) r7     // Catch: java.lang.Throwable -> L1a
            java.lang.StackTraceElement[] r7 = r8.getStackTrace()     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r7 = kotlin.Result.m6622constructorimpl(r7)     // Catch: java.lang.Throwable -> L1a
            goto L25
        L1a:
            r7 = move-exception
            kotlin.Result$Companion r8 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m6622constructorimpl(r7)
        L25:
            boolean r8 = kotlin.Result.m6628isFailureimpl(r7)
            if (r8 == 0) goto L2c
            r7 = 0
        L2c:
            java.lang.StackTraceElement[] r7 = (java.lang.StackTraceElement[]) r7
            if (r7 != 0) goto L31
            return r9
        L31:
            int r8 = r7.length
            r0 = 0
            r1 = r0
        L34:
            r2 = -1
            if (r1 >= r8) goto L61
            r3 = r7[r1]
            java.lang.String r4 = r3.getClassName()
            java.lang.String r5 = "kotlin.coroutines.jvm.internal.BaseContinuationImpl"
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L5e
            java.lang.String r4 = r3.getMethodName()
            java.lang.String r5 = "resumeWith"
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L5e
            java.lang.String r3 = r3.getFileName()
            java.lang.String r4 = "ContinuationImpl.kt"
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 == 0) goto L5e
            goto L62
        L5e:
            int r1 = r1 + 1
            goto L34
        L61:
            r1 = r2
        L62:
            kotlin.Pair r8 = r6.findContinuationStartIndex(r1, r7, r9)
            java.lang.Object r3 = r8.component1()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.Object r8 = r8.component2()
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            if (r3 != r2) goto L7d
            return r9
        L7d:
            int r2 = r9.size()
            int r2 = r2 + r1
            int r2 = r2 - r3
            int r2 = r2 + (-1)
            int r2 = r2 - r8
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r2)
            int r1 = r1 - r8
        L8c:
            if (r0 >= r1) goto L99
            r8 = r4
            java.util.Collection r8 = (java.util.Collection) r8
            r2 = r7[r0]
            r8.add(r2)
            int r0 = r0 + 1
            goto L8c
        L99:
            int r3 = r3 + 1
            int r7 = r9.size()
        L9f:
            if (r3 >= r7) goto Lae
            r8 = r4
            java.util.Collection r8 = (java.util.Collection) r8
            java.lang.Object r0 = r9.get(r3)
            r8.add(r0)
            int r3 = r3 + 1
            goto L9f
        Lae:
            java.util.List r4 = (java.util.List) r4
            return r4
        Lb1:
            return r9
    }

    private final kotlin.Pair<java.lang.Integer, java.lang.Integer> findContinuationStartIndex(int r6, java.lang.StackTraceElement[] r7, java.util.List<java.lang.StackTraceElement> r8) {
            r5 = this;
            r0 = 0
            r1 = r0
        L2:
            r2 = -1
            r3 = 3
            if (r1 >= r3) goto L21
            kotlinx.coroutines.debug.internal.DebugProbesImpl r3 = kotlinx.coroutines.debug.internal.DebugProbesImpl.INSTANCE
            int r4 = r6 + (-1)
            int r4 = r4 - r1
            int r3 = r3.findIndexOfFrame(r4, r7, r8)
            if (r3 == r2) goto L1e
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r1)
            kotlin.Pair r6 = kotlin.TuplesKt.to(r6, r7)
            return r6
        L1e:
            int r1 = r1 + 1
            goto L2
        L21:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r6 = kotlin.TuplesKt.to(r6, r7)
            return r6
    }

    private final int findIndexOfFrame(int r5, java.lang.StackTraceElement[] r6, java.util.List<java.lang.StackTraceElement> r7) {
            r4 = this;
            java.lang.Object r5 = kotlin.collections.ArraysKt.getOrNull(r6, r5)
            java.lang.StackTraceElement r5 = (java.lang.StackTraceElement) r5
            r6 = -1
            if (r5 != 0) goto La
            return r6
        La:
            java.util.Iterator r7 = r7.iterator()
            r0 = 0
        Lf:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L4a
            java.lang.Object r1 = r7.next()
            java.lang.StackTraceElement r1 = (java.lang.StackTraceElement) r1
            java.lang.String r2 = r1.getFileName()
            java.lang.String r3 = r5.getFileName()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 == 0) goto L47
            java.lang.String r2 = r1.getClassName()
            java.lang.String r3 = r5.getClassName()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 == 0) goto L47
            java.lang.String r1 = r1.getMethodName()
            java.lang.String r2 = r5.getMethodName()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L47
            r6 = r0
            goto L4a
        L47:
            int r0 = r0 + 1
            goto Lf
        L4a:
            return r6
    }

    private final java.util.Set<kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner<?>> getCapturedCoroutines() {
            r1 = this;
            kotlinx.coroutines.debug.internal.ConcurrentWeakMap<kotlinx.coroutines.debug.internal.DebugProbesImpl$CoroutineOwner<?>, java.lang.Boolean> r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl.capturedCoroutinesMap
            java.util.Set r0 = r0.keySet()
            return r0
    }

    private final java.lang.String getDebugString(kotlinx.coroutines.Job r2) {
            r1 = this;
            boolean r0 = r2 instanceof kotlinx.coroutines.JobSupport
            if (r0 == 0) goto Lb
            kotlinx.coroutines.JobSupport r2 = (kotlinx.coroutines.JobSupport) r2
            java.lang.String r2 = r2.toDebugString()
            goto Lf
        Lb:
            java.lang.String r2 = r2.toString()
        Lf:
            return r2
    }

    private static /* synthetic */ void getDebugString$annotations(kotlinx.coroutines.Job r0) {
            return
    }

    private final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> getDynamicAttach() {
            r2 = this;
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L29
            r0 = r2
            kotlinx.coroutines.debug.internal.DebugProbesImpl r0 = (kotlinx.coroutines.debug.internal.DebugProbesImpl) r0     // Catch: java.lang.Throwable -> L29
            java.lang.String r0 = "kotlinx.coroutines.debug.internal.ByteBuddyDynamicAttach"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> L29
            java.lang.reflect.Constructor[] r0 = r0.getConstructors()     // Catch: java.lang.Throwable -> L29
            r1 = 0
            r0 = r0[r1]     // Catch: java.lang.Throwable -> L29
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L29
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.Throwable -> L29
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Function1<kotlin.Boolean, kotlin.Unit>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)     // Catch: java.lang.Throwable -> L29
            r1 = 1
            java.lang.Object r0 = kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(r0, r1)     // Catch: java.lang.Throwable -> L29
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0     // Catch: java.lang.Throwable -> L29
            java.lang.Object r0 = kotlin.Result.m6622constructorimpl(r0)     // Catch: java.lang.Throwable -> L29
            goto L34
        L29:
            r0 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m6622constructorimpl(r0)
        L34:
            boolean r1 = kotlin.Result.m6628isFailureimpl(r0)
            if (r1 == 0) goto L3b
            r0 = 0
        L3b:
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            return r0
    }

    private final boolean isFinished(kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner<?> r4) {
            r3 = this;
            kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl r0 = r4.info
            kotlin.coroutines.CoroutineContext r0 = r0.getContext()
            r1 = 0
            if (r0 == 0) goto L24
            kotlinx.coroutines.Job$Key r2 = kotlinx.coroutines.Job.Key
            kotlin.coroutines.CoroutineContext$Key r2 = (kotlin.coroutines.CoroutineContext.Key) r2
            kotlin.coroutines.CoroutineContext$Element r0 = r0.get(r2)
            kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
            if (r0 != 0) goto L16
            goto L24
        L16:
            boolean r0 = r0.isCompleted()
            if (r0 != 0) goto L1d
            return r1
        L1d:
            kotlinx.coroutines.debug.internal.ConcurrentWeakMap<kotlinx.coroutines.debug.internal.DebugProbesImpl$CoroutineOwner<?>, java.lang.Boolean> r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl.capturedCoroutinesMap
            r0.remove(r4)
            r4 = 1
            return r4
        L24:
            return r1
    }

    private final boolean isInternalMethod(java.lang.StackTraceElement r5) {
            r4 = this;
            java.lang.String r5 = r5.getClassName()
            r0 = 2
            r1 = 0
            java.lang.String r2 = "kotlinx.coroutines"
            r3 = 0
            boolean r5 = kotlin.text.StringsKt.startsWith$default(r5, r2, r3, r0, r1)
            return r5
    }

    private final kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner<?> owner(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            boolean r0 = r3 instanceof kotlin.coroutines.jvm.internal.CoroutineStackFrame
            r1 = 0
            if (r0 == 0) goto L8
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r3 = (kotlin.coroutines.jvm.internal.CoroutineStackFrame) r3
            goto L9
        L8:
            r3 = r1
        L9:
            if (r3 == 0) goto Lf
            kotlinx.coroutines.debug.internal.DebugProbesImpl$CoroutineOwner r1 = r2.owner(r3)
        Lf:
            return r1
    }

    private final kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner<?> owner(kotlin.coroutines.jvm.internal.CoroutineStackFrame r2) {
            r1 = this;
        L0:
            boolean r0 = r2 instanceof kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner
            if (r0 == 0) goto L7
            kotlinx.coroutines.debug.internal.DebugProbesImpl$CoroutineOwner r2 = (kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner) r2
            goto Lf
        L7:
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r2 = r2.getCallerFrame()
            if (r2 == 0) goto Le
            goto L0
        Le:
            r2 = 0
        Lf:
            return r2
    }

    private final void printStackTrace(java.io.PrintStream r4, java.util.List<java.lang.StackTraceElement> r5) {
            r3 = this;
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L6:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L25
            java.lang.Object r0 = r5.next()
            java.lang.StackTraceElement r0 = (java.lang.StackTraceElement) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "\n\tat "
            r1.<init>(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            r4.print(r0)
            goto L6
        L25:
            return
    }

    private final void probeCoroutineCompleted(kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner<?> r2) {
            r1 = this;
            kotlinx.coroutines.debug.internal.ConcurrentWeakMap<kotlinx.coroutines.debug.internal.DebugProbesImpl$CoroutineOwner<?>, java.lang.Boolean> r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl.capturedCoroutinesMap
            r0.remove(r2)
            kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl r2 = r2.info
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r2 = r2.getLastObservedFrame$kotlinx_coroutines_core()
            if (r2 == 0) goto L19
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r2 = r1.realCaller(r2)
            if (r2 != 0) goto L14
            goto L19
        L14:
            kotlinx.coroutines.debug.internal.ConcurrentWeakMap<kotlin.coroutines.jvm.internal.CoroutineStackFrame, kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl> r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl.callerInfoCache
            r0.remove(r2)
        L19:
            return
    }

    private final kotlin.coroutines.jvm.internal.CoroutineStackFrame realCaller(kotlin.coroutines.jvm.internal.CoroutineStackFrame r2) {
            r1 = this;
        L0:
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r2 = r2.getCallerFrame()
            if (r2 != 0) goto L8
            r2 = 0
            return r2
        L8:
            java.lang.StackTraceElement r0 = r2.getStackTraceElement()
            if (r0 == 0) goto L0
            return r2
    }

    private final <T extends java.lang.Throwable> java.util.List<java.lang.StackTraceElement> sanitizeStackTrace(T r9) {
            r8 = this;
            java.lang.StackTraceElement[] r9 = r9.getStackTrace()
            int r0 = r9.length
            int r1 = r9.length
            r2 = -1
            int r1 = r1 + r2
            if (r1 < 0) goto L21
        La:
            int r3 = r1 + (-1)
            r4 = r9[r1]
            java.lang.String r4 = r4.getClassName()
            java.lang.String r5 = "kotlin.coroutines.jvm.internal.DebugProbesKt"
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L1c
            r2 = r1
            goto L21
        L1c:
            if (r3 >= 0) goto L1f
            goto L21
        L1f:
            r1 = r3
            goto La
        L21:
            r1 = 1
            int r2 = r2 + r1
            boolean r3 = kotlinx.coroutines.debug.internal.DebugProbesImpl.sanitizeStackTraces
            if (r3 != 0) goto L3d
            int r0 = r0 - r2
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r3 = 0
        L2e:
            if (r3 >= r0) goto L3a
            int r4 = r3 + r2
            r4 = r9[r4]
            r1.add(r4)
            int r3 = r3 + 1
            goto L2e
        L3a:
            java.util.List r1 = (java.util.List) r1
            return r1
        L3d:
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r0 - r2
            int r4 = r4 + r1
            r3.<init>(r4)
        L45:
            if (r2 >= r0) goto L91
            r1 = r9[r2]
            boolean r1 = r8.isInternalMethod(r1)
            if (r1 == 0) goto L86
            r1 = r3
            java.util.Collection r1 = (java.util.Collection) r1
            r4 = r9[r2]
            r1.add(r4)
            int r4 = r2 + 1
        L59:
            if (r4 >= r0) goto L66
            r5 = r9[r4]
            boolean r5 = r8.isInternalMethod(r5)
            if (r5 == 0) goto L66
            int r4 = r4 + 1
            goto L59
        L66:
            int r5 = r4 + (-1)
            r6 = r5
        L69:
            if (r6 <= r2) goto L76
            r7 = r9[r6]
            java.lang.String r7 = r7.getFileName()
            if (r7 != 0) goto L76
            int r6 = r6 + (-1)
            goto L69
        L76:
            if (r6 <= r2) goto L7f
            if (r6 >= r5) goto L7f
            r2 = r9[r6]
            r1.add(r2)
        L7f:
            r2 = r9[r5]
            r1.add(r2)
            r2 = r4
            goto L45
        L86:
            r1 = r3
            java.util.Collection r1 = (java.util.Collection) r1
            r4 = r9[r2]
            r1.add(r4)
            int r2 = r2 + 1
            goto L45
        L91:
            java.util.List r3 = (java.util.List) r3
            return r3
    }

    private final void startWeakRefCleanerThread() {
            r9 = this;
            kotlinx.coroutines.debug.internal.DebugProbesImpl$startWeakRefCleanerThread$1 r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl$startWeakRefCleanerThread$1.INSTANCE
            r6 = r0
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            r7 = 21
            r8 = 0
            r1 = 0
            r2 = 1
            r3 = 0
            java.lang.String r4 = "Coroutines Debugger Cleaner"
            r5 = 0
            java.lang.Thread r0 = kotlin.concurrent.ThreadsKt.thread$default(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlinx.coroutines.debug.internal.DebugProbesImpl.weakRefCleanerThread = r0
            return
    }

    private final void stopWeakRefCleanerThread() {
            r2 = this;
            java.lang.Thread r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl.weakRefCleanerThread
            if (r0 != 0) goto L5
            return
        L5:
            r1 = 0
            kotlinx.coroutines.debug.internal.DebugProbesImpl.weakRefCleanerThread = r1
            r0.interrupt()
            r0.join()
            return
    }

    private final kotlinx.coroutines.debug.internal.StackTraceFrame toStackTraceFrame(java.util.List<java.lang.StackTraceElement> r4) {
            r3 = this;
            boolean r0 = r4.isEmpty()
            r1 = 0
            if (r0 != 0) goto L24
            int r0 = r4.size()
            java.util.ListIterator r4 = r4.listIterator(r0)
        Lf:
            boolean r0 = r4.hasPrevious()
            if (r0 == 0) goto L24
            java.lang.Object r0 = r4.previous()
            java.lang.StackTraceElement r0 = (java.lang.StackTraceElement) r0
            kotlinx.coroutines.debug.internal.StackTraceFrame r2 = new kotlinx.coroutines.debug.internal.StackTraceFrame
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r1 = (kotlin.coroutines.jvm.internal.CoroutineStackFrame) r1
            r2.<init>(r1, r0)
            r1 = r2
            goto Lf
        L24:
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r1 = (kotlin.coroutines.jvm.internal.CoroutineStackFrame) r1
            java.lang.StackTraceElement r4 = kotlinx.coroutines.debug.internal.DebugProbesImpl.ARTIFICIAL_FRAME
            kotlinx.coroutines.debug.internal.StackTraceFrame r0 = new kotlinx.coroutines.debug.internal.StackTraceFrame
            r0.<init>(r1, r4)
            return r0
    }

    private final java.lang.String toStringRepr(java.lang.Object r1) {
            r0 = this;
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = kotlinx.coroutines.debug.internal.DebugProbesImplKt.access$repr(r1)
            return r1
    }

    private final void updateRunningState(kotlin.coroutines.jvm.internal.CoroutineStackFrame r5, java.lang.String r6) {
            r4 = this;
            boolean r0 = r4.isInstalled$kotlinx_coroutines_debug()
            if (r0 != 0) goto L7
            return
        L7:
            kotlinx.coroutines.debug.internal.ConcurrentWeakMap<kotlin.coroutines.jvm.internal.CoroutineStackFrame, kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl> r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl.callerInfoCache
            java.lang.Object r1 = r0.remove(r5)
            kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl r1 = (kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl) r1
            if (r1 == 0) goto L13
            r2 = 0
            goto L30
        L13:
            kotlinx.coroutines.debug.internal.DebugProbesImpl$CoroutineOwner r1 = r4.owner(r5)
            if (r1 == 0) goto L47
            kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl r1 = r1.info
            if (r1 != 0) goto L1e
            goto L47
        L1e:
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r2 = r1.getLastObservedFrame$kotlinx_coroutines_core()
            if (r2 == 0) goto L29
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r2 = r4.realCaller(r2)
            goto L2a
        L29:
            r2 = 0
        L2a:
            if (r2 == 0) goto L2f
            r0.remove(r2)
        L2f:
            r2 = 1
        L30:
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.coroutines.Continuation<*>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r3)
            r3 = r5
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r1.updateState$kotlinx_coroutines_core(r6, r3, r2)
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r5 = r4.realCaller(r5)
            if (r5 != 0) goto L42
            return
        L42:
            java.util.Map r0 = (java.util.Map) r0
            r0.put(r5, r1)
        L47:
            return
    }

    private final void updateState(kotlin.coroutines.Continuation<?> r3, java.lang.String r4) {
            r2 = this;
            boolean r0 = r2.isInstalled$kotlinx_coroutines_debug()
            if (r0 != 0) goto L7
            return
        L7:
            boolean r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl.ignoreCoroutinesWithEmptyContext
            if (r0 == 0) goto L14
            kotlin.coroutines.CoroutineContext r0 = r3.getContext()
            kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            if (r0 != r1) goto L14
            return
        L14:
            java.lang.String r0 = "RUNNING"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L2b
            boolean r0 = r3 instanceof kotlin.coroutines.jvm.internal.CoroutineStackFrame
            if (r0 == 0) goto L23
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r3 = (kotlin.coroutines.jvm.internal.CoroutineStackFrame) r3
            goto L24
        L23:
            r3 = 0
        L24:
            if (r3 != 0) goto L27
            return
        L27:
            r2.updateRunningState(r3, r4)
            return
        L2b:
            kotlinx.coroutines.debug.internal.DebugProbesImpl$CoroutineOwner r0 = r2.owner(r3)
            if (r0 != 0) goto L32
            return
        L32:
            r2.updateState(r0, r3, r4)
            return
    }

    private final void updateState(kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner<?> r2, kotlin.coroutines.Continuation<?> r3, java.lang.String r4) {
            r1 = this;
            boolean r0 = r1.isInstalled$kotlinx_coroutines_debug()
            if (r0 != 0) goto L7
            return
        L7:
            kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl r2 = r2.info
            r0 = 1
            r2.updateState$kotlinx_coroutines_core(r4, r3, r0)
            return
    }

    public final void dumpCoroutines(java.io.PrintStream r2) {
            r1 = this;
            monitor-enter(r2)
            kotlinx.coroutines.debug.internal.DebugProbesImpl r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl.INSTANCE     // Catch: java.lang.Throwable -> La
            r0.dumpCoroutinesSynchronized(r2)     // Catch: java.lang.Throwable -> La
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)
            return
        La:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
    }

    public final java.util.List<kotlinx.coroutines.debug.internal.DebugCoroutineInfo> dumpCoroutinesInfo() {
            r2 = this;
            boolean r0 = r2.isInstalled$kotlinx_coroutines_debug()
            if (r0 == 0) goto L2b
            java.util.Set r0 = r2.getCapturedCoroutines()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            kotlin.sequences.Sequence r0 = kotlin.collections.CollectionsKt.asSequence(r0)
            kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpCoroutinesInfoImpl$$inlined$sortedBy$1 r1 = new kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpCoroutinesInfoImpl$$inlined$sortedBy$1
            r1.<init>()
            java.util.Comparator r1 = (java.util.Comparator) r1
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.sortedWith(r0, r1)
            kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpCoroutinesInfo$$inlined$dumpCoroutinesInfoImpl$1 r1 = new kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpCoroutinesInfo$$inlined$dumpCoroutinesInfoImpl$1
            r1.<init>()
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.mapNotNull(r0, r1)
            java.util.List r0 = kotlin.sequences.SequencesKt.toList(r0)
            return r0
        L2b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Debug probes are not installed"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final java.lang.Object[] dumpCoroutinesInfoAsJsonAndReferences() {
            r15 = this;
            java.util.List r0 = r15.dumpCoroutinesInfo()
            int r1 = r0.size()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r1)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r1)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r1)
            java.util.Iterator r1 = r0.iterator()
        L1b:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto Lc6
            java.lang.Object r5 = r1.next()
            kotlinx.coroutines.debug.internal.DebugCoroutineInfo r5 = (kotlinx.coroutines.debug.internal.DebugCoroutineInfo) r5
            kotlin.coroutines.CoroutineContext r6 = r5.getContext()
            kotlinx.coroutines.CoroutineName$Key r7 = kotlinx.coroutines.CoroutineName.Key
            kotlin.coroutines.CoroutineContext$Key r7 = (kotlin.coroutines.CoroutineContext.Key) r7
            kotlin.coroutines.CoroutineContext$Element r7 = r6.get(r7)
            kotlinx.coroutines.CoroutineName r7 = (kotlinx.coroutines.CoroutineName) r7
            r8 = 0
            if (r7 == 0) goto L43
            java.lang.String r7 = r7.getName()
            if (r7 == 0) goto L43
            java.lang.String r7 = r15.toStringRepr(r7)
            goto L44
        L43:
            r7 = r8
        L44:
            kotlinx.coroutines.CoroutineDispatcher$Key r9 = kotlinx.coroutines.CoroutineDispatcher.Key
            kotlin.coroutines.CoroutineContext$Key r9 = (kotlin.coroutines.CoroutineContext.Key) r9
            kotlin.coroutines.CoroutineContext$Element r9 = r6.get(r9)
            kotlinx.coroutines.CoroutineDispatcher r9 = (kotlinx.coroutines.CoroutineDispatcher) r9
            if (r9 == 0) goto L55
            java.lang.String r9 = r15.toStringRepr(r9)
            goto L56
        L55:
            r9 = r8
        L56:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "\n                {\n                    \"name\": "
            r10.<init>(r11)
            java.lang.StringBuilder r7 = r10.append(r7)
            java.lang.String r10 = ",\n                    \"id\": "
            java.lang.StringBuilder r7 = r7.append(r10)
            kotlinx.coroutines.CoroutineId$Key r10 = kotlinx.coroutines.CoroutineId.Key
            kotlin.coroutines.CoroutineContext$Key r10 = (kotlin.coroutines.CoroutineContext.Key) r10
            kotlin.coroutines.CoroutineContext$Element r6 = r6.get(r10)
            kotlinx.coroutines.CoroutineId r6 = (kotlinx.coroutines.CoroutineId) r6
            if (r6 == 0) goto L7b
            long r10 = r6.getId()
            java.lang.Long r8 = java.lang.Long.valueOf(r10)
        L7b:
            java.lang.StringBuilder r6 = r7.append(r8)
            java.lang.String r7 = ",\n                    \"dispatcher\": "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r9)
            java.lang.String r7 = ",\n                    \"sequenceNumber\": "
            java.lang.StringBuilder r6 = r6.append(r7)
            long r7 = r5.getSequenceNumber()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = ",\n                    \"state\": \""
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = r5.getState()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = "\"\n                } \n                "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.String r6 = kotlin.text.StringsKt.trimIndent(r6)
            r4.add(r6)
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r6 = r5.getLastObservedFrame()
            r3.add(r6)
            java.lang.Thread r5 = r5.getLastObservedThread()
            r2.add(r5)
            goto L1b
        Lc6:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "["
            r1.<init>(r5)
            r6 = r4
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r13 = 63
            r14 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            java.lang.String r4 = kotlin.collections.CollectionsKt.joinToString$default(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.StringBuilder r1 = r1.append(r4)
            r4 = 93
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.util.Collection r2 = (java.util.Collection) r2
            r4 = 0
            java.lang.Thread[] r5 = new java.lang.Thread[r4]
            java.lang.Object[] r2 = r2.toArray(r5)
            java.util.Collection r3 = (java.util.Collection) r3
            kotlin.coroutines.jvm.internal.CoroutineStackFrame[] r5 = new kotlin.coroutines.jvm.internal.CoroutineStackFrame[r4]
            java.lang.Object[] r3 = r3.toArray(r5)
            java.util.Collection r0 = (java.util.Collection) r0
            kotlinx.coroutines.debug.internal.DebugCoroutineInfo[] r4 = new kotlinx.coroutines.debug.internal.DebugCoroutineInfo[r4]
            java.lang.Object[] r0 = r0.toArray(r4)
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r2, r3, r0}
            return r0
    }

    public final java.util.List<kotlinx.coroutines.debug.internal.DebuggerInfo> dumpDebuggerInfo() {
            r2 = this;
            boolean r0 = r2.isInstalled$kotlinx_coroutines_debug()
            if (r0 == 0) goto L2b
            java.util.Set r0 = r2.getCapturedCoroutines()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            kotlin.sequences.Sequence r0 = kotlin.collections.CollectionsKt.asSequence(r0)
            kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpCoroutinesInfoImpl$$inlined$sortedBy$1 r1 = new kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpCoroutinesInfoImpl$$inlined$sortedBy$1
            r1.<init>()
            java.util.Comparator r1 = (java.util.Comparator) r1
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.sortedWith(r0, r1)
            kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpDebuggerInfo$$inlined$dumpCoroutinesInfoImpl$1 r1 = new kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpDebuggerInfo$$inlined$dumpCoroutinesInfoImpl$1
            r1.<init>()
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.mapNotNull(r0, r1)
            java.util.List r0 = kotlin.sequences.SequencesKt.toList(r0)
            return r0
        L2b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Debug probes are not installed"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final java.util.List<java.lang.StackTraceElement> enhanceStackTraceWithThreadDump(kotlinx.coroutines.debug.internal.DebugCoroutineInfo r2, java.util.List<java.lang.StackTraceElement> r3) {
            r1 = this;
            java.lang.String r0 = r2.getState()
            java.lang.Thread r2 = r2.getLastObservedThread()
            java.util.List r2 = r1.enhanceStackTraceWithThreadDumpImpl(r0, r2, r3)
            return r2
    }

    public final java.lang.String enhanceStackTraceWithThreadDumpAsJson(kotlinx.coroutines.debug.internal.DebugCoroutineInfo r12) {
            r11 = this;
            java.util.List r0 = r12.lastObservedStackTrace()
            java.util.List r12 = r11.enhanceStackTraceWithThreadDump(r12, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r12 = r12.iterator()
        L13:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L72
            java.lang.Object r1 = r12.next()
            java.lang.StackTraceElement r1 = (java.lang.StackTraceElement) r1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "\n                {\n                    \"declaringClass\": \""
            r2.<init>(r3)
            java.lang.String r3 = r1.getClassName()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = "\",\n                    \"methodName\": \""
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = r1.getMethodName()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = "\",\n                    \"fileName\": "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = r1.getFileName()
            if (r3 == 0) goto L4d
            java.lang.String r3 = r11.toStringRepr(r3)
            goto L4e
        L4d:
            r3 = 0
        L4e:
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = ",\n                    \"lineNumber\": "
            java.lang.StringBuilder r2 = r2.append(r3)
            int r1 = r1.getLineNumber()
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r2 = "\n                }\n                "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = kotlin.text.StringsKt.trimIndent(r1)
            r0.add(r1)
            goto L13
        L72:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r12.<init>(r1)
            r2 = r0
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r9 = 63
            r10 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.StringBuilder r12 = r12.append(r0)
            r0 = 93
            java.lang.StringBuilder r12 = r12.append(r0)
            java.lang.String r12 = r12.toString()
            return r12
    }

    public final boolean getEnableCreationStackTraces$kotlinx_coroutines_core() {
            r1 = this;
            boolean r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl.enableCreationStackTraces
            return r0
    }

    public final boolean getIgnoreCoroutinesWithEmptyContext() {
            r1 = this;
            boolean r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl.ignoreCoroutinesWithEmptyContext
            return r0
    }

    public final boolean getSanitizeStackTraces$kotlinx_coroutines_core() {
            r1 = this;
            boolean r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl.sanitizeStackTraces
            return r0
    }

    public final java.lang.String hierarchyToString$kotlinx_coroutines_core(kotlinx.coroutines.Job r6) {
            r5 = this;
            boolean r0 = r5.isInstalled$kotlinx_coroutines_debug()
            if (r0 == 0) goto L89
            java.util.Set r0 = r5.getCapturedCoroutines()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r0 = r0.iterator()
        L17:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L38
            java.lang.Object r2 = r0.next()
            r3 = r2
            kotlinx.coroutines.debug.internal.DebugProbesImpl$CoroutineOwner r3 = (kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner) r3
            kotlin.coroutines.Continuation<T> r3 = r3.delegate
            kotlin.coroutines.CoroutineContext r3 = r3.getContext()
            kotlinx.coroutines.Job$Key r4 = kotlinx.coroutines.Job.Key
            kotlin.coroutines.CoroutineContext$Key r4 = (kotlin.coroutines.CoroutineContext.Key) r4
            kotlin.coroutines.CoroutineContext$Element r3 = r3.get(r4)
            if (r3 == 0) goto L17
            r1.add(r2)
            goto L17
        L38:
            java.util.List r1 = (java.util.List) r1
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            int r0 = kotlin.collections.MapsKt.mapCapacity(r0)
            r2 = 16
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r2)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>(r0)
            java.util.Map r2 = (java.util.Map) r2
            java.util.Iterator r0 = r1.iterator()
        L57:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L73
            java.lang.Object r1 = r0.next()
            kotlinx.coroutines.debug.internal.DebugProbesImpl$CoroutineOwner r1 = (kotlinx.coroutines.debug.internal.DebugProbesImpl.CoroutineOwner) r1
            kotlin.coroutines.Continuation<T> r3 = r1.delegate
            kotlin.coroutines.CoroutineContext r3 = r3.getContext()
            kotlinx.coroutines.Job r3 = kotlinx.coroutines.JobKt.getJob(r3)
            kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl r1 = r1.info
            r2.put(r3, r1)
            goto L57
        L73:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            kotlinx.coroutines.debug.internal.DebugProbesImpl r1 = kotlinx.coroutines.debug.internal.DebugProbesImpl.INSTANCE
            java.lang.String r3 = ""
            r1.build(r6, r2, r0, r3)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            return r6
        L89:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "Debug probes are not installed"
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
    }

    public final void install$kotlinx_coroutines_core() {
            r2 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl$Installations$kotlinx$VolatileWrapper.access$getInstallations$FU$p()
            kotlinx.coroutines.debug.internal.DebugProbesImpl$Installations$kotlinx$VolatileWrapper r1 = kotlinx.coroutines.debug.internal.DebugProbesImpl.installations$kotlinx$VolatileWrapper
            int r0 = r0.incrementAndGet(r1)
            r1 = 1
            if (r0 <= r1) goto Le
            return
        Le:
            r2.startWeakRefCleanerThread()
            kotlinx.coroutines.debug.internal.AgentInstallationType r0 = kotlinx.coroutines.debug.internal.AgentInstallationType.INSTANCE
            boolean r0 = r0.isInstalledStatically$kotlinx_coroutines_core()
            if (r0 == 0) goto L1a
            return
        L1a:
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl.dynamicAttach
            if (r0 == 0) goto L25
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.invoke(r1)
        L25:
            return
    }

    public final boolean isInstalled$kotlinx_coroutines_debug() {
            r2 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl$Installations$kotlinx$VolatileWrapper.access$getInstallations$FU$p()
            kotlinx.coroutines.debug.internal.DebugProbesImpl$Installations$kotlinx$VolatileWrapper r1 = kotlinx.coroutines.debug.internal.DebugProbesImpl.installations$kotlinx$VolatileWrapper
            int r0 = r0.get(r1)
            if (r0 <= 0) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            return r0
    }

    public final <T> kotlin.coroutines.Continuation<T> probeCoroutineCreated$kotlinx_coroutines_core(kotlin.coroutines.Continuation<? super T> r3) {
            r2 = this;
            boolean r0 = r2.isInstalled$kotlinx_coroutines_debug()
            if (r0 != 0) goto L7
            return r3
        L7:
            boolean r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl.ignoreCoroutinesWithEmptyContext
            if (r0 == 0) goto L14
            kotlin.coroutines.CoroutineContext r0 = r3.getContext()
            kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            if (r0 != r1) goto L14
            return r3
        L14:
            kotlinx.coroutines.debug.internal.DebugProbesImpl$CoroutineOwner r0 = r2.owner(r3)
            if (r0 == 0) goto L1b
            return r3
        L1b:
            boolean r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl.enableCreationStackTraces
            if (r0 == 0) goto L2f
            java.lang.Exception r0 = new java.lang.Exception
            r0.<init>()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            java.util.List r0 = r2.sanitizeStackTrace(r0)
            kotlinx.coroutines.debug.internal.StackTraceFrame r0 = r2.toStackTraceFrame(r0)
            goto L30
        L2f:
            r0 = 0
        L30:
            kotlin.coroutines.Continuation r3 = r2.createOwner(r3, r0)
            return r3
    }

    public final void probeCoroutineResumed$kotlinx_coroutines_core(kotlin.coroutines.Continuation<?> r2) {
            r1 = this;
            java.lang.String r0 = "RUNNING"
            r1.updateState(r2, r0)
            return
    }

    public final void probeCoroutineSuspended$kotlinx_coroutines_core(kotlin.coroutines.Continuation<?> r2) {
            r1 = this;
            java.lang.String r0 = "SUSPENDED"
            r1.updateState(r2, r0)
            return
    }

    public final void setEnableCreationStackTraces$kotlinx_coroutines_core(boolean r1) {
            r0 = this;
            kotlinx.coroutines.debug.internal.DebugProbesImpl.enableCreationStackTraces = r1
            return
    }

    public final void setIgnoreCoroutinesWithEmptyContext(boolean r1) {
            r0 = this;
            kotlinx.coroutines.debug.internal.DebugProbesImpl.ignoreCoroutinesWithEmptyContext = r1
            return
    }

    public final void setSanitizeStackTraces$kotlinx_coroutines_core(boolean r1) {
            r0 = this;
            kotlinx.coroutines.debug.internal.DebugProbesImpl.sanitizeStackTraces = r1
            return
    }

    public final void uninstall$kotlinx_coroutines_core() {
            r2 = this;
            boolean r0 = r2.isInstalled$kotlinx_coroutines_debug()
            if (r0 == 0) goto L36
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl$Installations$kotlinx$VolatileWrapper.access$getInstallations$FU$p()
            kotlinx.coroutines.debug.internal.DebugProbesImpl$Installations$kotlinx$VolatileWrapper r1 = kotlinx.coroutines.debug.internal.DebugProbesImpl.installations$kotlinx$VolatileWrapper
            int r0 = r0.decrementAndGet(r1)
            if (r0 == 0) goto L13
            return
        L13:
            r2.stopWeakRefCleanerThread()
            kotlinx.coroutines.debug.internal.ConcurrentWeakMap<kotlinx.coroutines.debug.internal.DebugProbesImpl$CoroutineOwner<?>, java.lang.Boolean> r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl.capturedCoroutinesMap
            r0.clear()
            kotlinx.coroutines.debug.internal.ConcurrentWeakMap<kotlin.coroutines.jvm.internal.CoroutineStackFrame, kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl> r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl.callerInfoCache
            r0.clear()
            kotlinx.coroutines.debug.internal.AgentInstallationType r0 = kotlinx.coroutines.debug.internal.AgentInstallationType.INSTANCE
            boolean r0 = r0.isInstalledStatically$kotlinx_coroutines_core()
            if (r0 == 0) goto L29
            return
        L29:
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl.dynamicAttach
            if (r0 == 0) goto L35
            r1 = 0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.invoke(r1)
        L35:
            return
        L36:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Agent was not installed"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }
}
