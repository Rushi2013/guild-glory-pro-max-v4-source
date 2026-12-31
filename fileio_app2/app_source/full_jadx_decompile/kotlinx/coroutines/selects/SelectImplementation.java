package kotlinx.coroutines.selects;
/* compiled from: Select.kt */
@kotlin.Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004:\u0001HB\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000eH\u0002J\u001a\u0010\u001d\u001a\u00020\u001b2\u0010\u0010\u001e\u001a\f0\nR\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002J\u0011\u0010\u001f\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010 J\u0010\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020#H\u0016J\u0011\u0010$\u001a\u00028\u0000H\u0091@ø\u0001\u0000¢\u0006\u0002\u0010 J\u0011\u0010%\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010 J\u001c\u0010&\u001a\u000e\u0018\u00010\nR\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001c\u001a\u00020\u000eH\u0002J\u0013\u0010'\u001a\u00020\u001b2\b\u0010(\u001a\u0004\u0018\u00010)H\u0096\u0002J\u001c\u0010*\u001a\u00020\u001b2\n\u0010+\u001a\u0006\u0012\u0002\b\u00030,2\u0006\u0010-\u001a\u00020\u0014H\u0016J-\u0010.\u001a\u00028\u00002\u0010\u0010/\u001a\f0\nR\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0082@ø\u0001\u0000¢\u0006\u0002\u00100J\u0010\u00101\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000eH\u0002J\u0012\u00102\u001a\u00020\u001b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u00103\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u000e2\b\u00104\u001a\u0004\u0018\u00010\u000eH\u0016J\u0018\u00105\u001a\u0002062\u0006\u0010\u001c\u001a\u00020\u000e2\b\u00104\u001a\u0004\u0018\u00010\u000eJ\u001a\u00107\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0002J\u0011\u00108\u001a\u00020\u001bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010 J3\u0010'\u001a\u00020\u001b*\u0002092\u001c\u0010:\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000<\u0012\u0006\u0012\u0004\u0018\u00010\u000e0;H\u0096\u0002ø\u0001\u0000¢\u0006\u0002\u0010=JE\u0010'\u001a\u00020\u001b\"\u0004\b\u0001\u0010>*\b\u0012\u0004\u0012\u0002H>0?2\"\u0010:\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H>\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000<\u0012\u0006\u0012\u0004\u0018\u00010\u000e0@H\u0096\u0002ø\u0001\u0000¢\u0006\u0002\u0010AJY\u0010'\u001a\u00020\u001b\"\u0004\b\u0001\u0010B\"\u0004\b\u0002\u0010>*\u000e\u0012\u0004\u0012\u0002HB\u0012\u0004\u0012\u0002H>0C2\u0006\u0010D\u001a\u0002HB2\"\u0010:\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H>\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000<\u0012\u0006\u0012\u0004\u0018\u00010\u000e0@H\u0096\u0002ø\u0001\u0000¢\u0006\u0002\u0010EJ \u0010F\u001a\u00020\u001b*\f0\nR\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010G\u001a\u00020\u0010H\u0001R \u0010\b\u001a\u0014\u0012\u000e\u0012\f0\nR\b\u0012\u0004\u0012\u00028\u00000\u0000\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0012R\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0019X\u0082\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006I"}, d2 = {"Lkotlinx/coroutines/selects/SelectImplementation;", "R", "Lkotlinx/coroutines/CancelHandler;", "Lkotlinx/coroutines/selects/SelectBuilder;", "Lkotlinx/coroutines/selects/SelectInstanceInternal;", "context", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlin/coroutines/CoroutineContext;)V", "clauses", "", "Lkotlinx/coroutines/selects/SelectImplementation$ClauseData;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "disposableHandleOrSegment", "", "inRegistrationPhase", "", "getInRegistrationPhase", "()Z", "indexInSegment", "", "internalResult", "isCancelled", "isSelected", "state", "Lkotlinx/atomicfu/AtomicRef;", "checkClauseObject", "", "clauseObject", "cleanup", "selectedClause", "complete", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disposeOnCompletion", "disposableHandle", "Lkotlinx/coroutines/DisposableHandle;", "doSelect", "doSelectSuspend", "findClause", "invoke", "cause", "", "invokeOnCancellation", "segment", "Lkotlinx/coroutines/internal/Segment;", "index", "processResultAndInvokeBlockRecoveringException", "clause", "(Lkotlinx/coroutines/selects/SelectImplementation$ClauseData;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reregisterClause", "selectInRegistrationPhase", "trySelect", "result", "trySelectDetailed", "Lkotlinx/coroutines/selects/TrySelectDetailedResult;", "trySelectInternal", "waitUntilSelected", "Lkotlinx/coroutines/selects/SelectClause0;", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlinx/coroutines/selects/SelectClause0;Lkotlin/jvm/functions/Function1;)V", "Q", "Lkotlinx/coroutines/selects/SelectClause1;", "Lkotlin/Function2;", "(Lkotlinx/coroutines/selects/SelectClause1;Lkotlin/jvm/functions/Function2;)V", "P", "Lkotlinx/coroutines/selects/SelectClause2;", "param", "(Lkotlinx/coroutines/selects/SelectClause2;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "register", "reregister", "ClauseData", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public class SelectImplementation<R> extends kotlinx.coroutines.CancelHandler implements kotlinx.coroutines.selects.SelectBuilder<R>, kotlinx.coroutines.selects.SelectInstanceInternal<R> {
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater state$FU = null;
    private java.util.List<kotlinx.coroutines.selects.SelectImplementation<R>.ClauseData> clauses;
    private final kotlin.coroutines.CoroutineContext context;
    private java.lang.Object disposableHandleOrSegment;
    private int indexInSegment;
    private java.lang.Object internalResult;
    @kotlin.jvm.Volatile
    private volatile java.lang.Object state;

    /* compiled from: Select.kt */
    @kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B¶\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012U\u0010\u0003\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0002\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0007¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0004j\u0002`\u000b\u0012U\u0010\f\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0002\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004j\u0002`\u000e\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u000f\u001a\u00020\u0001\u0012g\u0010\u0010\u001ac\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0007¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0011\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n0\u0012\u0018\u00010\u0004j\u0004\u0018\u0001`\u0014¢\u0006\u0002\u0010\u0015J*\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n\u0018\u00010\u00122\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001J\u0006\u0010\u001a\u001a\u00020\nJ\u001b\u0010\u001b\u001a\u00028\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001J\u0014\u0010 \u001a\u00020!2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\"R\u000e\u0010\u000f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000Rq\u0010\u0010\u001ac\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0007¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0011\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n0\u0012\u0018\u00010\u0004j\u0004\u0018\u0001`\u00148\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R]\u0010\f\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0002\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004j\u0002`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R]\u0010\u0003\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0002\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0007¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0004j\u0002`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006#"}, d2 = {"Lkotlinx/coroutines/selects/SelectImplementation$ClauseData;", "", "clauseObject", "regFunc", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "param", "", "Lkotlinx/coroutines/selects/RegistrationFunction;", "processResFunc", "clauseResult", "Lkotlinx/coroutines/selects/ProcessResultFunction;", "block", "onCancellationConstructor", "internalResult", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "(Lkotlinx/coroutines/selects/SelectImplementation;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "disposableHandleOrSegment", "indexInSegment", "", "createOnCancellationAction", "dispose", "invokeBlock", "argument", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processResult", "result", "tryRegisterAsWaiter", "", "Lkotlinx/coroutines/selects/SelectImplementation;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    public final class ClauseData {
        private final java.lang.Object block;
        public final java.lang.Object clauseObject;
        public java.lang.Object disposableHandleOrSegment;
        public int indexInSegment;
        public final kotlin.jvm.functions.Function3<kotlinx.coroutines.selects.SelectInstance<?>, java.lang.Object, java.lang.Object, kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit>> onCancellationConstructor;
        private final java.lang.Object param;
        private final kotlin.jvm.functions.Function3<java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object> processResFunc;
        private final kotlin.jvm.functions.Function3<java.lang.Object, kotlinx.coroutines.selects.SelectInstance<?>, java.lang.Object, kotlin.Unit> regFunc;
        final /* synthetic */ kotlinx.coroutines.selects.SelectImplementation<R> this$0;

        public ClauseData(kotlinx.coroutines.selects.SelectImplementation r1, java.lang.Object r2, kotlin.jvm.functions.Function3<java.lang.Object, ? super kotlinx.coroutines.selects.SelectInstance<?>, java.lang.Object, kotlin.Unit> r3, kotlin.jvm.functions.Function3<java.lang.Object, java.lang.Object, java.lang.Object, ? extends java.lang.Object> r4, java.lang.Object r5, java.lang.Object r6, kotlin.jvm.functions.Function3<? super kotlinx.coroutines.selects.SelectInstance<?>, java.lang.Object, java.lang.Object, ? extends kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit>> r7) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.clauseObject = r2
                r0.regFunc = r3
                r0.processResFunc = r4
                r0.param = r5
                r0.block = r6
                r0.onCancellationConstructor = r7
                r1 = -1
                r0.indexInSegment = r1
                return
        }

        public final kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> createOnCancellationAction(kotlinx.coroutines.selects.SelectInstance<?> r3, java.lang.Object r4) {
                r2 = this;
                kotlin.jvm.functions.Function3<kotlinx.coroutines.selects.SelectInstance<?>, java.lang.Object, java.lang.Object, kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit>> r0 = r2.onCancellationConstructor
                if (r0 == 0) goto Ld
                java.lang.Object r1 = r2.param
                java.lang.Object r3 = r0.invoke(r3, r1, r4)
                kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
                goto Le
            Ld:
                r3 = 0
            Le:
                return r3
        }

        public final void dispose() {
                r4 = this;
                java.lang.Object r0 = r4.disposableHandleOrSegment
                kotlinx.coroutines.selects.SelectImplementation<R> r1 = r4.this$0
                boolean r2 = r0 instanceof kotlinx.coroutines.internal.Segment
                r3 = 0
                if (r2 == 0) goto L15
                kotlinx.coroutines.internal.Segment r0 = (kotlinx.coroutines.internal.Segment) r0
                int r2 = r4.indexInSegment
                kotlin.coroutines.CoroutineContext r1 = r1.getContext()
                r0.onCancellation(r2, r3, r1)
                goto L21
            L15:
                boolean r1 = r0 instanceof kotlinx.coroutines.DisposableHandle
                if (r1 == 0) goto L1c
                r3 = r0
                kotlinx.coroutines.DisposableHandle r3 = (kotlinx.coroutines.DisposableHandle) r3
            L1c:
                if (r3 == 0) goto L21
                r3.dispose()
            L21:
                return
        }

        public final java.lang.Object invokeBlock(java.lang.Object r4, kotlin.coroutines.Continuation<? super R> r5) {
                r3 = this;
                java.lang.Object r0 = r3.block
                java.lang.Object r1 = r3.param
                kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.selects.SelectKt.getPARAM_CLAUSE_0()
                if (r1 != r2) goto L16
                java.lang.String r4 = "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction0<R of kotlinx.coroutines.selects.SelectImplementation>"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r4)
                kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
                java.lang.Object r4 = r0.invoke(r5)
                return r4
            L16:
                java.lang.String r1 = "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction1<kotlin.Any?, R of kotlinx.coroutines.selects.SelectImplementation>"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                java.lang.Object r4 = r0.invoke(r4, r5)
                return r4
        }

        public final java.lang.Object processResult(java.lang.Object r4) {
                r3 = this;
                kotlin.jvm.functions.Function3<java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object> r0 = r3.processResFunc
                java.lang.Object r1 = r3.clauseObject
                java.lang.Object r2 = r3.param
                java.lang.Object r4 = r0.invoke(r1, r2, r4)
                return r4
        }

        public final boolean tryRegisterAsWaiter(kotlinx.coroutines.selects.SelectImplementation<R> r4) {
                r3 = this;
                boolean r0 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
                if (r0 == 0) goto L19
                boolean r0 = kotlinx.coroutines.selects.SelectImplementation.access$getInRegistrationPhase(r4)
                if (r0 != 0) goto L19
                boolean r0 = kotlinx.coroutines.selects.SelectImplementation.access$isCancelled(r4)
                if (r0 == 0) goto L13
                goto L19
            L13:
                java.lang.AssertionError r4 = new java.lang.AssertionError
                r4.<init>()
                throw r4
            L19:
                boolean r0 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
                if (r0 == 0) goto L30
                java.lang.Object r0 = kotlinx.coroutines.selects.SelectImplementation.access$getInternalResult$p(r4)
                kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.selects.SelectKt.access$getNO_RESULT$p()
                if (r0 != r1) goto L2a
                goto L30
            L2a:
                java.lang.AssertionError r4 = new java.lang.AssertionError
                r4.<init>()
                throw r4
            L30:
                kotlin.jvm.functions.Function3<java.lang.Object, kotlinx.coroutines.selects.SelectInstance<?>, java.lang.Object, kotlin.Unit> r0 = r3.regFunc
                java.lang.Object r1 = r3.clauseObject
                java.lang.Object r2 = r3.param
                r0.invoke(r1, r4, r2)
                java.lang.Object r4 = kotlinx.coroutines.selects.SelectImplementation.access$getInternalResult$p(r4)
                kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.selects.SelectKt.access$getNO_RESULT$p()
                if (r4 != r0) goto L45
                r4 = 1
                goto L46
            L45:
                r4 = 0
            L46:
                return r4
        }
    }

    static {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "state"
            java.lang.Class<kotlinx.coroutines.selects.SelectImplementation> r2 = kotlinx.coroutines.selects.SelectImplementation.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            kotlinx.coroutines.selects.SelectImplementation.state$FU = r0
            return
    }

    public SelectImplementation(kotlin.coroutines.CoroutineContext r2) {
            r1 = this;
            r1.<init>()
            r1.context = r2
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.selects.SelectKt.access$getSTATE_REG$p()
            r1.state = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 2
            r2.<init>(r0)
            java.util.List r2 = (java.util.List) r2
            r1.clauses = r2
            r2 = -1
            r1.indexInSegment = r2
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.selects.SelectKt.access$getNO_RESULT$p()
            r1.internalResult = r2
            return
    }

    public static final /* synthetic */ java.lang.Object access$complete(kotlinx.coroutines.selects.SelectImplementation r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.complete(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$doSelectSuspend(kotlinx.coroutines.selects.SelectImplementation r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.doSelectSuspend(r1)
            return r0
    }

    public static final /* synthetic */ boolean access$getInRegistrationPhase(kotlinx.coroutines.selects.SelectImplementation r0) {
            boolean r0 = r0.getInRegistrationPhase()
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getInternalResult$p(kotlinx.coroutines.selects.SelectImplementation r0) {
            java.lang.Object r0 = r0.internalResult
            return r0
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater access$getState$FU$p() {
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.selects.SelectImplementation.state$FU
            return r0
    }

    public static final /* synthetic */ boolean access$isCancelled(kotlinx.coroutines.selects.SelectImplementation r0) {
            boolean r0 = r0.isCancelled()
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$processResultAndInvokeBlockRecoveringException(kotlinx.coroutines.selects.SelectImplementation r0, kotlinx.coroutines.selects.SelectImplementation.ClauseData r1, java.lang.Object r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.processResultAndInvokeBlockRecoveringException(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ void access$reregisterClause(kotlinx.coroutines.selects.SelectImplementation r0, java.lang.Object r1) {
            r0.reregisterClause(r1)
            return
    }

    public static final /* synthetic */ java.lang.Object access$waitUntilSelected(kotlinx.coroutines.selects.SelectImplementation r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.waitUntilSelected(r1)
            return r0
    }

    private final void checkClauseObject(java.lang.Object r3) {
            r2 = this;
            java.util.List<kotlinx.coroutines.selects.SelectImplementation<R>$ClauseData> r0 = r2.clauses
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L15
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L15
            goto L43
        L15:
            java.util.Iterator r0 = r0.iterator()
        L19:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L43
            java.lang.Object r1 = r0.next()
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r1 = (kotlinx.coroutines.selects.SelectImplementation.ClauseData) r1
            java.lang.Object r1 = r1.clauseObject
            if (r1 == r3) goto L2a
            goto L19
        L2a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot use select clauses on the same object: "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        L43:
            return
    }

    private final void cleanup(kotlinx.coroutines.selects.SelectImplementation<R>.ClauseData r3) {
            r2 = this;
            boolean r0 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
            if (r0 == 0) goto L19
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.selects.SelectImplementation.state$FU
            java.lang.Object r0 = r0.get(r2)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L13
            goto L19
        L13:
            java.lang.AssertionError r3 = new java.lang.AssertionError
            r3.<init>()
            throw r3
        L19:
            java.util.List<kotlinx.coroutines.selects.SelectImplementation<R>$ClauseData> r0 = r2.clauses
            if (r0 != 0) goto L1e
            return
        L1e:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L24:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L36
            java.lang.Object r1 = r0.next()
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r1 = (kotlinx.coroutines.selects.SelectImplementation.ClauseData) r1
            if (r1 == r3) goto L24
            r1.dispose()
            goto L24
        L36:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = kotlinx.coroutines.selects.SelectImplementation.state$FU
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.selects.SelectKt.access$getSTATE_COMPLETED$p()
            r3.set(r2, r0)
            kotlinx.coroutines.internal.Symbol r3 = kotlinx.coroutines.selects.SelectKt.access$getNO_RESULT$p()
            r2.internalResult = r3
            r3 = 0
            r2.clauses = r3
            return
    }

    private final java.lang.Object complete(kotlin.coroutines.Continuation<? super R> r4) {
            r3 = this;
            boolean r0 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
            if (r0 == 0) goto L13
            boolean r0 = r3.isSelected()
            if (r0 == 0) goto Ld
            goto L13
        Ld:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            r4.<init>()
            throw r4
        L13:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.selects.SelectImplementation.state$FU
            java.lang.Object r0 = r0.get(r3)
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r0 = (kotlinx.coroutines.selects.SelectImplementation.ClauseData) r0
            java.lang.Object r1 = r3.internalResult
            r3.cleanup(r0)
            boolean r2 = kotlinx.coroutines.DebugKt.getRECOVER_STACK_TRACES()
            if (r2 != 0) goto L34
            java.lang.Object r1 = r0.processResult(r1)
            java.lang.Object r4 = r0.invokeBlock(r1, r4)
            return r4
        L34:
            java.lang.Object r4 = r3.processResultAndInvokeBlockRecoveringException(r0, r1, r4)
            return r4
    }

    static /* synthetic */ <R> java.lang.Object doSelect$suspendImpl(kotlinx.coroutines.selects.SelectImplementation<R> r1, kotlin.coroutines.Continuation<? super R> r2) {
            boolean r0 = r1.isSelected()
            if (r0 == 0) goto Lb
            java.lang.Object r1 = r1.complete(r2)
            return r1
        Lb:
            java.lang.Object r1 = r1.doSelectSuspend(r2)
            return r1
    }

    private final java.lang.Object doSelectSuspend(kotlin.coroutines.Continuation<? super R> r6) {
            r5 = this;
            boolean r0 = r6 instanceof kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1
            if (r0 == 0) goto L14
            r0 = r6
            kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1 r0 = (kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1 r0 = new kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r6)
            goto L58
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L35:
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.selects.SelectImplementation r2 = (kotlinx.coroutines.selects.SelectImplementation) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L3d:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r5.waitUntilSelected(r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            r2 = r5
        L4c:
            r6 = 0
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r6 = r2.complete(r0)
            if (r6 != r1) goto L58
            return r1
        L58:
            return r6
    }

    private final kotlinx.coroutines.selects.SelectImplementation<R>.ClauseData findClause(java.lang.Object r5) {
            r4 = this;
            java.util.List<kotlinx.coroutines.selects.SelectImplementation<R>$ClauseData> r0 = r4.clauses
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1e
            java.lang.Object r2 = r0.next()
            r3 = r2
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r3 = (kotlinx.coroutines.selects.SelectImplementation.ClauseData) r3
            java.lang.Object r3 = r3.clauseObject
            if (r3 != r5) goto Lc
            r1 = r2
        L1e:
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r1 = (kotlinx.coroutines.selects.SelectImplementation.ClauseData) r1
            if (r1 == 0) goto L23
            return r1
        L23:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Clause with object "
            r1.<init>(r2)
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.String r1 = " is not found"
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
    }

    private final boolean getInRegistrationPhase() {
            r2 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.selects.SelectImplementation.state$FU
            java.lang.Object r0 = r0.get(r2)
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.selects.SelectKt.access$getSTATE_REG$p()
            if (r0 == r1) goto L13
            boolean r0 = r0 instanceof java.util.List
            if (r0 == 0) goto L11
            goto L13
        L11:
            r0 = 0
            goto L14
        L13:
            r0 = 1
        L14:
            return r0
    }

    private final boolean isCancelled() {
            r2 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.selects.SelectImplementation.state$FU
            java.lang.Object r0 = r0.get(r2)
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.selects.SelectKt.access$getSTATE_CANCELLED$p()
            if (r0 != r1) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            return r0
    }

    private final boolean isSelected() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.selects.SelectImplementation.state$FU
            java.lang.Object r0 = r0.get(r1)
            boolean r0 = r0 instanceof kotlinx.coroutines.selects.SelectImplementation.ClauseData
            return r0
    }

    private final void loop$atomicfu(java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2, kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r3, java.lang.Object r4) {
            r1 = this;
        L0:
            java.lang.Object r0 = r2.get(r4)
            r3.invoke(r0)
            goto L0
    }

    private final java.lang.Object processResultAndInvokeBlockRecoveringException(kotlinx.coroutines.selects.SelectImplementation<R>.ClauseData r5, java.lang.Object r6, kotlin.coroutines.Continuation<? super R> r7) {
            r4 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1
            if (r0 == 0) goto L14
            r0 = r7
            kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1 r0 = (kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1 r0 = new kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1
            r0.<init>(r4, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L2a
            goto L44
        L2a:
            r5 = move-exception
            goto L45
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r6 = r5.processResult(r6)     // Catch: java.lang.Throwable -> L2a
            r0.label = r3     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r7 = r5.invokeBlock(r6, r0)     // Catch: java.lang.Throwable -> L2a
            if (r7 != r1) goto L44
            return r1
        L44:
            return r7
        L45:
            boolean r6 = kotlinx.coroutines.DebugKt.getRECOVER_STACK_TRACES()
            if (r6 == 0) goto L57
            boolean r6 = r0 instanceof kotlin.coroutines.jvm.internal.CoroutineStackFrame
            if (r6 != 0) goto L50
            throw r5
        L50:
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r0 = (kotlin.coroutines.jvm.internal.CoroutineStackFrame) r0
            java.lang.Throwable r5 = kotlinx.coroutines.internal.StackTraceRecoveryKt.access$recoverFromStackFrame(r5, r0)
            throw r5
        L57:
            throw r5
    }

    public static /* synthetic */ void register$default(kotlinx.coroutines.selects.SelectImplementation r0, kotlinx.coroutines.selects.SelectImplementation.ClauseData r1, boolean r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lb
            r3 = r3 & 1
            if (r3 == 0) goto L7
            r2 = 0
        L7:
            r0.register(r1, r2)
            return
        Lb:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: register"
            r0.<init>(r1)
            throw r0
    }

    private final void reregisterClause(java.lang.Object r2) {
            r1 = this;
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r2 = r1.findClause(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r0 = 0
            r2.disposableHandleOrSegment = r0
            r0 = -1
            r2.indexInSegment = r0
            r0 = 1
            r1.register(r2, r0)
            return
    }

    private final int trySelectInternal(java.lang.Object r6, java.lang.Object r7) {
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.selects.SelectImplementation.state$FU
            java.lang.Object r1 = r0.get(r5)
            boolean r2 = r1 instanceof kotlinx.coroutines.CancellableContinuation
            r3 = 2
            if (r2 == 0) goto L2f
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r2 = r5.findClause(r6)
            if (r2 != 0) goto L12
            goto L0
        L12:
            r4 = r5
            kotlinx.coroutines.selects.SelectInstance r4 = (kotlinx.coroutines.selects.SelectInstance) r4
            kotlin.jvm.functions.Function1 r4 = r2.createOnCancellationAction(r4, r7)
            boolean r0 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r0, r5, r1, r2)
            if (r0 == 0) goto L0
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1
            r5.internalResult = r7
            boolean r6 = kotlinx.coroutines.selects.SelectKt.access$tryResume(r1, r4)
            if (r6 == 0) goto L2b
            r6 = 0
            return r6
        L2b:
            r6 = 0
            r5.internalResult = r6
            return r3
        L2f:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.selects.SelectKt.access$getSTATE_COMPLETED$p()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r4 = 1
            if (r2 == 0) goto L3c
            r2 = r4
            goto L3e
        L3c:
            boolean r2 = r1 instanceof kotlinx.coroutines.selects.SelectImplementation.ClauseData
        L3e:
            if (r2 == 0) goto L42
            r6 = 3
            return r6
        L42:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.selects.SelectKt.access$getSTATE_CANCELLED$p()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r2 == 0) goto L4d
            return r3
        L4d:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.selects.SelectKt.access$getSTATE_REG$p()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r2 == 0) goto L62
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r6)
            boolean r0 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r0, r5, r1, r2)
            if (r0 == 0) goto L0
            return r4
        L62:
            boolean r2 = r1 instanceof java.util.List
            if (r2 == 0) goto L74
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.List r2 = kotlin.collections.CollectionsKt.plus(r2, r6)
            boolean r0 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r0, r5, r1, r2)
            if (r0 == 0) goto L0
            return r4
        L74:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Unexpected state: "
            r7.<init>(r0)
            java.lang.StringBuilder r7 = r7.append(r1)
            java.lang.String r7 = r7.toString()
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
    }

    private final void update$atomicfu(java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3, kotlin.jvm.functions.Function1<java.lang.Object, ? extends java.lang.Object> r4, java.lang.Object r5) {
            r2 = this;
        L0:
            java.lang.Object r0 = r3.get(r5)
            java.lang.Object r1 = r4.invoke(r0)
            boolean r0 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r3, r5, r0, r1)
            if (r0 == 0) goto L0
            return
    }

    private final java.lang.Object waitUntilSelected(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r6 = this;
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r7)
            r2 = 1
            r0.<init>(r1, r2)
            r0.initCancellability()
            r1 = r0
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = access$getState$FU$p()
        L14:
            java.lang.Object r3 = r2.get(r6)
            kotlinx.coroutines.internal.Symbol r4 = kotlinx.coroutines.selects.SelectKt.access$getSTATE_REG$p()
            if (r3 != r4) goto L31
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = access$getState$FU$p()
            boolean r3 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r4, r6, r3, r1)
            if (r3 == 0) goto L14
            r2 = r6
            kotlinx.coroutines.CancelHandlerBase r2 = (kotlinx.coroutines.CancelHandlerBase) r2
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1.invokeOnCancellation(r2)
            goto L70
        L31:
            boolean r4 = r3 instanceof java.util.List
            if (r4 == 0) goto L5a
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = access$getState$FU$p()
            kotlinx.coroutines.internal.Symbol r5 = kotlinx.coroutines.selects.SelectKt.access$getSTATE_REG$p()
            boolean r4 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r4, r6, r3, r5)
            if (r4 == 0) goto L14
            r4 = r3
            java.util.List r4 = (java.util.List) r4
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L4c:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L14
            java.lang.Object r4 = r3.next()
            access$reregisterClause(r6, r4)
            goto L4c
        L5a:
            boolean r2 = r3 instanceof kotlinx.coroutines.selects.SelectImplementation.ClauseData
            if (r2 == 0) goto L87
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r3 = (kotlinx.coroutines.selects.SelectImplementation.ClauseData) r3
            r4 = r6
            kotlinx.coroutines.selects.SelectInstance r4 = (kotlinx.coroutines.selects.SelectInstance) r4
            java.lang.Object r5 = access$getInternalResult$p(r6)
            kotlin.jvm.functions.Function1 r3 = r3.createOnCancellationAction(r4, r5)
            r1.resume(r2, r3)
        L70:
            java.lang.Object r0 = r0.getResult()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L7d
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r7)
        L7d:
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r7) goto L84
            return r0
        L84:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L87:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "unexpected state: "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    public void disposeOnCompletion(kotlinx.coroutines.DisposableHandle r1) {
            r0 = this;
            r0.disposableHandleOrSegment = r1
            return
    }

    public java.lang.Object doSelect(kotlin.coroutines.Continuation<? super R> r1) {
            r0 = this;
            java.lang.Object r1 = doSelect$suspendImpl(r0, r1)
            return r1
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    public kotlin.coroutines.CoroutineContext getContext() {
            r1 = this;
            kotlin.coroutines.CoroutineContext r0 = r1.context
            return r0
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Throwable r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            r0.invoke2(r1)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    @Override // kotlinx.coroutines.CancelHandlerBase
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public void invoke2(java.lang.Throwable r3) {
            r2 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = kotlinx.coroutines.selects.SelectImplementation.state$FU
        L2:
            java.lang.Object r0 = r3.get(r2)
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.selects.SelectKt.access$getSTATE_COMPLETED$p()
            if (r0 != r1) goto Ld
            return
        Ld:
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.selects.SelectKt.access$getSTATE_CANCELLED$p()
            boolean r0 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r3, r2, r0, r1)
            if (r0 == 0) goto L2
            java.util.List<kotlinx.coroutines.selects.SelectImplementation<R>$ClauseData> r3 = r2.clauses
            if (r3 != 0) goto L1c
            return
        L1c:
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L22:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r3.next()
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r0 = (kotlinx.coroutines.selects.SelectImplementation.ClauseData) r0
            r0.dispose()
            goto L22
        L32:
            kotlinx.coroutines.internal.Symbol r3 = kotlinx.coroutines.selects.SelectKt.access$getNO_RESULT$p()
            r2.internalResult = r3
            r3 = 0
            r2.clauses = r3
            return
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    public void invoke(kotlinx.coroutines.selects.SelectClause0 r10, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r11) {
            r9 = this;
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r8 = new kotlinx.coroutines.selects.SelectImplementation$ClauseData
            java.lang.Object r2 = r10.getClauseObject()
            kotlin.jvm.functions.Function3 r3 = r10.getRegFunc()
            kotlin.jvm.functions.Function3 r4 = r10.getProcessResFunc()
            kotlinx.coroutines.internal.Symbol r5 = kotlinx.coroutines.selects.SelectKt.getPARAM_CLAUSE_0()
            kotlin.jvm.functions.Function3 r7 = r10.getOnCancellationConstructor()
            r0 = r8
            r1 = r9
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r10 = 1
            r11 = 0
            r0 = 0
            register$default(r9, r8, r0, r10, r11)
            return
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    public <Q> void invoke(kotlinx.coroutines.selects.SelectClause1<? extends Q> r10, kotlin.jvm.functions.Function2<? super Q, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r11) {
            r9 = this;
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r8 = new kotlinx.coroutines.selects.SelectImplementation$ClauseData
            java.lang.Object r2 = r10.getClauseObject()
            kotlin.jvm.functions.Function3 r3 = r10.getRegFunc()
            kotlin.jvm.functions.Function3 r4 = r10.getProcessResFunc()
            r5 = 0
            kotlin.jvm.functions.Function3 r7 = r10.getOnCancellationConstructor()
            r0 = r8
            r1 = r9
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r10 = 1
            r11 = 0
            r0 = 0
            register$default(r9, r8, r0, r10, r11)
            return
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    public <P, Q> void invoke(kotlinx.coroutines.selects.SelectClause2<? super P, ? extends Q> r10, P r11, kotlin.jvm.functions.Function2<? super Q, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r12) {
            r9 = this;
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r8 = new kotlinx.coroutines.selects.SelectImplementation$ClauseData
            java.lang.Object r2 = r10.getClauseObject()
            kotlin.jvm.functions.Function3 r3 = r10.getRegFunc()
            kotlin.jvm.functions.Function3 r4 = r10.getProcessResFunc()
            kotlin.jvm.functions.Function3 r7 = r10.getOnCancellationConstructor()
            r0 = r8
            r1 = r9
            r5 = r11
            r6 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r10 = 1
            r11 = 0
            r12 = 0
            register$default(r9, r8, r12, r10, r11)
            return
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    public <P, Q> void invoke(kotlinx.coroutines.selects.SelectClause2<? super P, ? extends Q> r1, kotlin.jvm.functions.Function2<? super Q, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r2) {
            r0 = this;
            kotlinx.coroutines.selects.SelectBuilder.DefaultImpls.invoke(r0, r1, r2)
            return
    }

    @Override // kotlinx.coroutines.Waiter
    public void invokeOnCancellation(kotlinx.coroutines.internal.Segment<?> r1, int r2) {
            r0 = this;
            r0.disposableHandleOrSegment = r1
            r0.indexInSegment = r2
            return
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.ERROR, message = "Replaced with the same extension function", replaceWith = @kotlin.ReplaceWith(expression = "onTimeout", imports = {"kotlinx.coroutines.selects.onTimeout"}))
    public void onTimeout(long r1, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r3) {
            r0 = this;
            kotlinx.coroutines.selects.SelectBuilder.DefaultImpls.onTimeout(r0, r1, r3)
            return
    }

    public final void register(kotlinx.coroutines.selects.SelectImplementation<R>.ClauseData r3, boolean r4) {
            r2 = this;
            boolean r0 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
            if (r0 == 0) goto L19
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.selects.SelectImplementation.state$FU
            java.lang.Object r0 = r0.get(r2)
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.selects.SelectKt.access$getSTATE_CANCELLED$p()
            if (r0 == r1) goto L13
            goto L19
        L13:
            java.lang.AssertionError r3 = new java.lang.AssertionError
            r3.<init>()
            throw r3
        L19:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.selects.SelectImplementation.state$FU
            java.lang.Object r1 = r0.get(r2)
            boolean r1 = r1 instanceof kotlinx.coroutines.selects.SelectImplementation.ClauseData
            if (r1 == 0) goto L24
            return
        L24:
            if (r4 != 0) goto L2b
            java.lang.Object r1 = r3.clauseObject
            r2.checkClauseObject(r1)
        L2b:
            boolean r1 = r3.tryRegisterAsWaiter(r2)
            if (r1 == 0) goto L4c
            if (r4 != 0) goto L3d
            java.util.List<kotlinx.coroutines.selects.SelectImplementation<R>$ClauseData> r4 = r2.clauses
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.util.Collection r4 = (java.util.Collection) r4
            r4.add(r3)
        L3d:
            java.lang.Object r4 = r2.disposableHandleOrSegment
            r3.disposableHandleOrSegment = r4
            int r4 = r2.indexInSegment
            r3.indexInSegment = r4
            r3 = 0
            r2.disposableHandleOrSegment = r3
            r3 = -1
            r2.indexInSegment = r3
            goto L4f
        L4c:
            r0.set(r2, r3)
        L4f:
            return
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    public void selectInRegistrationPhase(java.lang.Object r1) {
            r0 = this;
            r0.internalResult = r1
            return
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    public boolean trySelect(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            int r1 = r0.trySelectInternal(r1, r2)
            if (r1 != 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            return r1
    }

    public final kotlinx.coroutines.selects.TrySelectDetailedResult trySelectDetailed(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            int r1 = r0.trySelectInternal(r1, r2)
            kotlinx.coroutines.selects.TrySelectDetailedResult r1 = kotlinx.coroutines.selects.SelectKt.access$TrySelectDetailedResult(r1)
            return r1
    }
}
