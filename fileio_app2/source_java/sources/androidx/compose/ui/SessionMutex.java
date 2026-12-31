package androidx.compose.ui;
/* compiled from: SessionMutex.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001'B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B1\b\u0002\u0012&\u0010\u0005\u001a\"\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00070\u0006j\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007`\b¢\u0006\u0004\b\u0003\u0010\tJ\u001a\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J]\u0010\u001a\u001a\u0002H\u001b\"\u0004\b\u0001\u0010\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00028\u00000\u001d21\u0010\u001f\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001b0$\u0012\u0006\u0012\u0004\u0018\u00010\u00020 H\u0086@¢\u0006\u0004\b%\u0010&R\u0013\u0010\n\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR.\u0010\u0005\u001a\"\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00070\u0006j\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0005\u0092\u0001\"\u0012\f\u0012\n\u0012\u0004\u0012\u0002H\u0001\u0018\u00010\u00070\u0006j\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u0002H\u0001\u0018\u00010\u0007`\b¨\u0006("}, d2 = {"Landroidx/compose/ui/SessionMutex;", "T", "", "constructor-impl", "()Ljava/util/concurrent/atomic/AtomicReference;", "currentSessionHolder", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/ui/SessionMutex$Session;", "Landroidx/compose/ui/AtomicReference;", "(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/util/concurrent/atomic/AtomicReference;", "currentSession", "getCurrentSession-impl", "(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Object;", "equals", "", "other", "equals-impl", "(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/util/concurrent/atomic/AtomicReference;)I", "toString", "", "toString-impl", "(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/String;", "withSessionCancellingPrevious", "R", "sessionInitializer", "Lkotlin/Function1;", "Lkotlinx/coroutines/CoroutineScope;", "session", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "data", "Lkotlin/coroutines/Continuation;", "withSessionCancellingPrevious-impl", "(Ljava/util/concurrent/atomic/AtomicReference;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Session", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SessionMutex<T> {
    private final java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex.Session<T>> currentSessionHolder;

    /* compiled from: SessionMutex.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Landroidx/compose/ui/SessionMutex$Session;", "T", "", "job", "Lkotlinx/coroutines/Job;", "value", "(Lkotlinx/coroutines/Job;Ljava/lang/Object;)V", "getJob", "()Lkotlinx/coroutines/Job;", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class Session<T> {
        private final kotlinx.coroutines.Job job;
        private final T value;

        public Session(kotlinx.coroutines.Job r1, T r2) {
                r0 = this;
                r0.<init>()
                r0.job = r1
                r0.value = r2
                return
        }

        public final kotlinx.coroutines.Job getJob() {
                r1 = this;
                kotlinx.coroutines.Job r0 = r1.job
                return r0
        }

        public final T getValue() {
                r1 = this;
                T r0 = r1.value
                return r0
        }
    }

    private /* synthetic */ SessionMutex(java.util.concurrent.atomic.AtomicReference r1) {
            r0 = this;
            r0.<init>()
            r0.currentSessionHolder = r1
            return
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.SessionMutex m3447boximpl(java.util.concurrent.atomic.AtomicReference r1) {
            androidx.compose.ui.SessionMutex r0 = new androidx.compose.ui.SessionMutex
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static <T> java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex.Session<T>> m3448constructorimpl() {
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r1 = 0
            r0.<init>(r1)
            java.util.concurrent.atomic.AtomicReference r0 = m3449constructorimpl(r0)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static <T> java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex.Session<T>> m3449constructorimpl(java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex.Session<T>> r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m3450equalsimpl(java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex.Session<T>> r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.SessionMutex
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.SessionMutex r3 = (androidx.compose.ui.SessionMutex) r3
            java.util.concurrent.atomic.AtomicReference r3 = r3.m3456unboximpl()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L13
            return r1
        L13:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m3451equalsimpl0(java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex.Session<T>> r0, java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex.Session<T>> r1) {
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            return r0
    }

    /* renamed from: getCurrentSession-impl  reason: not valid java name */
    public static final T m3452getCurrentSessionimpl(java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex.Session<T>> r0) {
            java.lang.Object r0 = r0.get()
            androidx.compose.ui.SessionMutex$Session r0 = (androidx.compose.ui.SessionMutex.Session) r0
            if (r0 == 0) goto Ld
            java.lang.Object r0 = r0.getValue()
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m3453hashCodeimpl(java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex.Session<T>> r0) {
            int r0 = r0.hashCode()
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m3454toStringimpl(java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex.Session<T>> r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SessionMutex(currentSessionHolder="
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    /* renamed from: withSessionCancellingPrevious-impl  reason: not valid java name */
    public static final <R> java.lang.Object m3455withSessionCancellingPreviousimpl(java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex.Session<T>> r2, kotlin.jvm.functions.Function1<? super kotlinx.coroutines.CoroutineScope, ? extends T> r3, kotlin.jvm.functions.Function2<? super T, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r4, kotlin.coroutines.Continuation<? super R> r5) {
            androidx.compose.ui.SessionMutex$withSessionCancellingPrevious$2 r0 = new androidx.compose.ui.SessionMutex$withSessionCancellingPrevious$2
            r1 = 0
            r0.<init>(r3, r2, r4, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.Object r2 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r5)
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex$Session<T>> r0 = r1.currentSessionHolder
            boolean r2 = m3450equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex$Session<T>> r0 = r1.currentSessionHolder
            int r0 = m3453hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex$Session<T>> r0 = r1.currentSessionHolder
            java.lang.String r0 = m3454toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ java.util.concurrent.atomic.AtomicReference m3456unboximpl() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex$Session<T>> r0 = r1.currentSessionHolder
            return r0
    }
}
