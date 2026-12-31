package kotlinx.coroutines.selects;
/* compiled from: SelectUnbiased.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0011\u0010\t\u001a\u00028\u0000H\u0091@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0002J3\u0010\r\u001a\u00020\f*\u00020\u000e2\u001c\u0010\u000f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0010H\u0096\u0002ø\u0001\u0000¢\u0006\u0002\u0010\u0013JE\u0010\r\u001a\u00020\f\"\u0004\b\u0001\u0010\u0014*\b\u0012\u0004\u0012\u0002H\u00140\u00152\"\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0016H\u0096\u0002ø\u0001\u0000¢\u0006\u0002\u0010\u0017JY\u0010\r\u001a\u00020\f\"\u0004\b\u0001\u0010\u0018\"\u0004\b\u0002\u0010\u0014*\u000e\u0012\u0004\u0012\u0002H\u0018\u0012\u0004\u0012\u0002H\u00140\u00192\u0006\u0010\u001a\u001a\u0002H\u00182\"\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0016H\u0096\u0002ø\u0001\u0000¢\u0006\u0002\u0010\u001bR\u001e\u0010\u0006\u001a\u0012\u0012\u000e\u0012\f0\bR\b\u0012\u0004\u0012\u00028\u00000\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Lkotlinx/coroutines/selects/UnbiasedSelectImplementation;", "R", "Lkotlinx/coroutines/selects/SelectImplementation;", "context", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlin/coroutines/CoroutineContext;)V", "clausesToRegister", "", "Lkotlinx/coroutines/selects/SelectImplementation$ClauseData;", "doSelect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shuffleAndRegisterClauses", "", "invoke", "Lkotlinx/coroutines/selects/SelectClause0;", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/selects/SelectClause0;Lkotlin/jvm/functions/Function1;)V", "Q", "Lkotlinx/coroutines/selects/SelectClause1;", "Lkotlin/Function2;", "(Lkotlinx/coroutines/selects/SelectClause1;Lkotlin/jvm/functions/Function2;)V", "P", "Lkotlinx/coroutines/selects/SelectClause2;", "param", "(Lkotlinx/coroutines/selects/SelectClause2;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public class UnbiasedSelectImplementation<R> extends kotlinx.coroutines.selects.SelectImplementation<R> {
    private final java.util.List<kotlinx.coroutines.selects.SelectImplementation<R>.ClauseData> clausesToRegister;

    public UnbiasedSelectImplementation(kotlin.coroutines.CoroutineContext r1) {
            r0 = this;
            r0.<init>(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            r0.clausesToRegister = r1
            return
    }

    static /* synthetic */ <R> java.lang.Object doSelect$suspendImpl(kotlinx.coroutines.selects.UnbiasedSelectImplementation<R> r0, kotlin.coroutines.Continuation<? super R> r1) {
            r0.shuffleAndRegisterClauses()
            java.lang.Object r0 = super.doSelect(r1)
            return r0
    }

    private final void shuffleAndRegisterClauses() {
            r6 = this;
            java.util.List<kotlinx.coroutines.selects.SelectImplementation<R>$ClauseData> r0 = r6.clausesToRegister     // Catch: java.lang.Throwable -> L29
            java.util.Collections.shuffle(r0)     // Catch: java.lang.Throwable -> L29
            java.util.List<kotlinx.coroutines.selects.SelectImplementation<R>$ClauseData> r0 = r6.clausesToRegister     // Catch: java.lang.Throwable -> L29
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L29
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L29
        Ld:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L29
            if (r1 == 0) goto L23
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L29
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r1 = (kotlinx.coroutines.selects.SelectImplementation.ClauseData) r1     // Catch: java.lang.Throwable -> L29
            r2 = r6
            kotlinx.coroutines.selects.SelectImplementation r2 = (kotlinx.coroutines.selects.SelectImplementation) r2     // Catch: java.lang.Throwable -> L29
            r3 = 1
            r4 = 0
            r5 = 0
            kotlinx.coroutines.selects.SelectImplementation.register$default(r2, r1, r5, r3, r4)     // Catch: java.lang.Throwable -> L29
            goto Ld
        L23:
            java.util.List<kotlinx.coroutines.selects.SelectImplementation<R>$ClauseData> r0 = r6.clausesToRegister
            r0.clear()
            return
        L29:
            r0 = move-exception
            java.util.List<kotlinx.coroutines.selects.SelectImplementation<R>$ClauseData> r1 = r6.clausesToRegister
            r1.clear()
            throw r0
    }

    @Override // kotlinx.coroutines.selects.SelectImplementation
    public java.lang.Object doSelect(kotlin.coroutines.Continuation<? super R> r1) {
            r0 = this;
            java.lang.Object r1 = doSelect$suspendImpl(r0, r1)
            return r1
    }

    @Override // kotlinx.coroutines.selects.SelectImplementation, kotlinx.coroutines.selects.SelectBuilder
    public void invoke(kotlinx.coroutines.selects.SelectClause0 r11, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r12) {
            r10 = this;
            java.util.List<kotlinx.coroutines.selects.SelectImplementation<R>$ClauseData> r0 = r10.clausesToRegister
            java.util.Collection r0 = (java.util.Collection) r0
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r9 = new kotlinx.coroutines.selects.SelectImplementation$ClauseData
            r2 = r10
            kotlinx.coroutines.selects.SelectImplementation r2 = (kotlinx.coroutines.selects.SelectImplementation) r2
            java.lang.Object r3 = r11.getClauseObject()
            kotlin.jvm.functions.Function3 r4 = r11.getRegFunc()
            kotlin.jvm.functions.Function3 r5 = r11.getProcessResFunc()
            kotlinx.coroutines.internal.Symbol r6 = kotlinx.coroutines.selects.SelectKt.getPARAM_CLAUSE_0()
            kotlin.jvm.functions.Function3 r8 = r11.getOnCancellationConstructor()
            r1 = r9
            r7 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r0.add(r9)
            return
    }

    @Override // kotlinx.coroutines.selects.SelectImplementation, kotlinx.coroutines.selects.SelectBuilder
    public <Q> void invoke(kotlinx.coroutines.selects.SelectClause1<? extends Q> r11, kotlin.jvm.functions.Function2<? super Q, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r12) {
            r10 = this;
            java.util.List<kotlinx.coroutines.selects.SelectImplementation<R>$ClauseData> r0 = r10.clausesToRegister
            java.util.Collection r0 = (java.util.Collection) r0
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r9 = new kotlinx.coroutines.selects.SelectImplementation$ClauseData
            r2 = r10
            kotlinx.coroutines.selects.SelectImplementation r2 = (kotlinx.coroutines.selects.SelectImplementation) r2
            java.lang.Object r3 = r11.getClauseObject()
            kotlin.jvm.functions.Function3 r4 = r11.getRegFunc()
            kotlin.jvm.functions.Function3 r5 = r11.getProcessResFunc()
            r6 = 0
            kotlin.jvm.functions.Function3 r8 = r11.getOnCancellationConstructor()
            r1 = r9
            r7 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r0.add(r9)
            return
    }

    @Override // kotlinx.coroutines.selects.SelectImplementation, kotlinx.coroutines.selects.SelectBuilder
    public <P, Q> void invoke(kotlinx.coroutines.selects.SelectClause2<? super P, ? extends Q> r11, P r12, kotlin.jvm.functions.Function2<? super Q, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r13) {
            r10 = this;
            java.util.List<kotlinx.coroutines.selects.SelectImplementation<R>$ClauseData> r0 = r10.clausesToRegister
            java.util.Collection r0 = (java.util.Collection) r0
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r9 = new kotlinx.coroutines.selects.SelectImplementation$ClauseData
            r2 = r10
            kotlinx.coroutines.selects.SelectImplementation r2 = (kotlinx.coroutines.selects.SelectImplementation) r2
            java.lang.Object r3 = r11.getClauseObject()
            kotlin.jvm.functions.Function3 r4 = r11.getRegFunc()
            kotlin.jvm.functions.Function3 r5 = r11.getProcessResFunc()
            kotlin.jvm.functions.Function3 r8 = r11.getOnCancellationConstructor()
            r1 = r9
            r6 = r12
            r7 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r0.add(r9)
            return
    }
}
