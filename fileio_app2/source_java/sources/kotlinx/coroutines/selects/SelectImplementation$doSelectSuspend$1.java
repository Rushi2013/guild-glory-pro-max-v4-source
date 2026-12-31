package kotlinx.coroutines.selects;
/* compiled from: Select.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "kotlinx.coroutines.selects.SelectImplementation", f = "Select.kt", i = {0}, l = {431, 434}, m = "doSelectSuspend", n = {"this"}, s = {"L$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class SelectImplementation$doSelectSuspend$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    java.lang.Object L$0;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ kotlinx.coroutines.selects.SelectImplementation<R> this$0;

    SelectImplementation$doSelectSuspend$1(kotlinx.coroutines.selects.SelectImplementation<R> r1, kotlin.coroutines.Continuation<? super kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>(r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.result = r2
            int r2 = r1.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.label = r2
            kotlinx.coroutines.selects.SelectImplementation<R> r2 = r1.this$0
            r0 = r1
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            java.lang.Object r2 = kotlinx.coroutines.selects.SelectImplementation.access$doSelectSuspend(r2, r0)
            return r2
    }
}
