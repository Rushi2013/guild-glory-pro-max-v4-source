package kotlin.concurrent;
/* compiled from: Timer.kt */
@kotlin.Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"kotlin/concurrent/TimersKt$timerTask$1", "Ljava/util/TimerTask;", "run", "", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 176)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class TimersKt$timerTask$1 extends java.util.TimerTask {
    final /* synthetic */ kotlin.jvm.functions.Function1<java.util.TimerTask, kotlin.Unit> $action;

    public TimersKt$timerTask$1(kotlin.jvm.functions.Function1<? super java.util.TimerTask, kotlin.Unit> r1) {
            r0 = this;
            r0.$action = r1
            r0.<init>()
            return
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
            r1 = this;
            kotlin.jvm.functions.Function1<java.util.TimerTask, kotlin.Unit> r0 = r1.$action
            r0.invoke(r1)
            return
    }
}
