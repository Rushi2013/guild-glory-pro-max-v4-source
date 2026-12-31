package kotlinx.coroutines.flow;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: Collect.kt */
@kotlin.Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collectIndexed$2", "Lkotlinx/coroutines/flow/FlowCollector;", "index", "", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 176)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class FlowKt__CollectKt$collectIndexed$2<T> implements kotlinx.coroutines.flow.FlowCollector<T> {
    final /* synthetic */ kotlin.jvm.functions.Function3<java.lang.Integer, T, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $action;
    private int index;

    public FlowKt__CollectKt$collectIndexed$2(kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super T, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1) {
            r0 = this;
            r0.$action = r1
            r0.<init>()
            return
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public java.lang.Object emit(T r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r3 = this;
            kotlin.jvm.functions.Function3<java.lang.Integer, T, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r0 = r3.$action
            int r1 = r3.index
            int r2 = r1 + 1
            r3.index = r2
            if (r1 < 0) goto L1c
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
            java.lang.Object r4 = r0.invoke(r1, r4, r5)
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r5) goto L19
            return r4
        L19:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L1c:
            java.lang.ArithmeticException r4 = new java.lang.ArithmeticException
            java.lang.String r5 = "Index overflow has happened"
            r4.<init>(r5)
            throw r4
    }

    public java.lang.Object emit$$forInline(T r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r3 = this;
            r0 = 4
            kotlin.jvm.internal.InlineMarker.mark(r0)
            kotlinx.coroutines.flow.FlowKt__CollectKt$collectIndexed$2$emit$1 r0 = new kotlinx.coroutines.flow.FlowKt__CollectKt$collectIndexed$2$emit$1
            r0.<init>(r3, r5)
            r0 = 5
            kotlin.jvm.internal.InlineMarker.mark(r0)
            kotlin.jvm.functions.Function3<java.lang.Integer, T, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r0 = r3.$action
            int r1 = r3.index
            int r2 = r1 + 1
            r3.index = r2
            if (r1 < 0) goto L21
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.invoke(r1, r4, r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L21:
            java.lang.ArithmeticException r4 = new java.lang.ArithmeticException
            java.lang.String r5 = "Index overflow has happened"
            r4.<init>(r5)
            throw r4
    }
}
