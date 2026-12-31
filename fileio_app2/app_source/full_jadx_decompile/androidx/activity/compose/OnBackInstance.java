package androidx.activity.compose;
/* compiled from: PredictiveBackHandler.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001BN\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00127\u0010\u0006\u001a3\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\u0002\u0010\u000fJ\u0006\u0010\u001b\u001a\u00020\u000eJ\u0006\u0010\u001c\u001a\u00020\u0005J!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001e2\u0006\u0010\u001f\u001a\u00020\tø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b \u0010!R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\""}, d2 = {"Landroidx/activity/compose/OnBackInstance;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "isPredictiveBack", "", "onBack", "Lkotlin/Function2;", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/activity/BackEventCompat;", "Lkotlin/ParameterName;", "name", "progress", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/CoroutineScope;ZLkotlin/jvm/functions/Function2;)V", "channel", "Lkotlinx/coroutines/channels/Channel;", "getChannel", "()Lkotlinx/coroutines/channels/Channel;", "()Z", "setPredictiveBack", "(Z)V", "job", "Lkotlinx/coroutines/Job;", "getJob", "()Lkotlinx/coroutines/Job;", "cancel", "close", "send", "Lkotlinx/coroutines/channels/ChannelResult;", "backEvent", "send-JP2dKIU", "(Landroidx/activity/BackEventCompat;)Ljava/lang/Object;", "activity-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class OnBackInstance {
    private final kotlinx.coroutines.channels.Channel<androidx.activity.BackEventCompat> channel;
    private boolean isPredictiveBack;
    private final kotlinx.coroutines.Job job;

    public OnBackInstance(kotlinx.coroutines.CoroutineScope r10, boolean r11, kotlin.jvm.functions.Function2<? super kotlinx.coroutines.flow.Flow<androidx.activity.BackEventCompat>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r12) {
            r9 = this;
            r9.<init>()
            r9.isPredictiveBack = r11
            kotlinx.coroutines.channels.BufferOverflow r11 = kotlinx.coroutines.channels.BufferOverflow.SUSPEND
            r0 = 4
            r1 = -2
            r2 = 0
            kotlinx.coroutines.channels.Channel r11 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r1, r11, r2, r0, r2)
            r9.channel = r11
            androidx.activity.compose.OnBackInstance$job$1 r11 = new androidx.activity.compose.OnBackInstance$job$1
            r11.<init>(r12, r9, r2)
            r6 = r11
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            r3 = r10
            kotlinx.coroutines.Job r10 = kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
            r9.job = r10
            return
    }

    public final void cancel() {
            r3 = this;
            kotlinx.coroutines.channels.Channel<androidx.activity.BackEventCompat> r0 = r3.channel
            java.util.concurrent.CancellationException r1 = new java.util.concurrent.CancellationException
            java.lang.String r2 = "onBack cancelled"
            r1.<init>(r2)
            r0.cancel(r1)
            kotlinx.coroutines.Job r0 = r3.job
            r1 = 0
            r2 = 1
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r1, r2, r1)
            return
    }

    public final boolean close() {
            r3 = this;
            kotlinx.coroutines.channels.Channel<androidx.activity.BackEventCompat> r0 = r3.channel
            kotlinx.coroutines.channels.SendChannel r0 = (kotlinx.coroutines.channels.SendChannel) r0
            r1 = 0
            r2 = 1
            boolean r0 = kotlinx.coroutines.channels.SendChannel.DefaultImpls.close$default(r0, r1, r2, r1)
            return r0
    }

    public final kotlinx.coroutines.channels.Channel<androidx.activity.BackEventCompat> getChannel() {
            r1 = this;
            kotlinx.coroutines.channels.Channel<androidx.activity.BackEventCompat> r0 = r1.channel
            return r0
    }

    public final kotlinx.coroutines.Job getJob() {
            r1 = this;
            kotlinx.coroutines.Job r0 = r1.job
            return r0
    }

    public final boolean isPredictiveBack() {
            r1 = this;
            boolean r0 = r1.isPredictiveBack
            return r0
    }

    /* renamed from: send-JP2dKIU  reason: not valid java name */
    public final java.lang.Object m7sendJP2dKIU(androidx.activity.BackEventCompat r2) {
            r1 = this;
            kotlinx.coroutines.channels.Channel<androidx.activity.BackEventCompat> r0 = r1.channel
            java.lang.Object r2 = r0.mo8126trySendJP2dKIU(r2)
            return r2
    }

    public final void setPredictiveBack(boolean r1) {
            r0 = this;
            r0.isPredictiveBack = r1
            return
    }
}
