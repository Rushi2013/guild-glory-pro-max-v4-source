package kotlinx.coroutines.selects;
/* compiled from: Select.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "kotlinx.coroutines.selects.SelectImplementation", f = "Select.kt", i = {}, l = {706}, m = "processResultAndInvokeBlockRecoveringException", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class SelectImplementation$processResultAndInvokeBlockRecoveringException$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ kotlinx.coroutines.selects.SelectImplementation<R> this$0;

    SelectImplementation$processResultAndInvokeBlockRecoveringException$1(kotlinx.coroutines.selects.SelectImplementation<R> r1, kotlin.coroutines.Continuation<? super kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>(r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            r2.result = r3
            int r3 = r2.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 | r0
            r2.label = r3
            kotlinx.coroutines.selects.SelectImplementation<R> r3 = r2.this$0
            r0 = 0
            r1 = r2
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r3 = kotlinx.coroutines.selects.SelectImplementation.access$processResultAndInvokeBlockRecoveringException(r3, r0, r0, r1)
            return r3
    }
}
