package kotlinx.coroutines.channels;
/* JADX INFO: Add missing generic type declarations: [E] */
/* compiled from: BufferedChannel.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
/* synthetic */ class BufferedChannelKt$createSegmentFunction$1<E> extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function2<java.lang.Long, kotlinx.coroutines.channels.ChannelSegment<E>, kotlinx.coroutines.channels.ChannelSegment<E>> {
    public static final kotlinx.coroutines.channels.BufferedChannelKt$createSegmentFunction$1 INSTANCE = null;

    static {
            kotlinx.coroutines.channels.BufferedChannelKt$createSegmentFunction$1 r0 = new kotlinx.coroutines.channels.BufferedChannelKt$createSegmentFunction$1
            r0.<init>()
            kotlinx.coroutines.channels.BufferedChannelKt$createSegmentFunction$1.INSTANCE = r0
            return
    }

    BufferedChannelKt$createSegmentFunction$1() {
            r6 = this;
            java.lang.Class<kotlinx.coroutines.channels.BufferedChannelKt> r2 = kotlinx.coroutines.channels.BufferedChannelKt.class
            java.lang.String r4 = "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;"
            r5 = 1
            r1 = 2
            java.lang.String r3 = "createSegment"
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Long r3, java.lang.Object r4) {
            r2 = this;
            java.lang.Number r3 = (java.lang.Number) r3
            long r0 = r3.longValue()
            kotlinx.coroutines.channels.ChannelSegment r4 = (kotlinx.coroutines.channels.ChannelSegment) r4
            kotlinx.coroutines.channels.ChannelSegment r3 = r2.invoke(r0, r4)
            return r3
    }

    public final kotlinx.coroutines.channels.ChannelSegment<E> invoke(long r1, kotlinx.coroutines.channels.ChannelSegment<E> r3) {
            r0 = this;
            kotlinx.coroutines.channels.ChannelSegment r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$createSegment(r1, r3)
            return r1
    }
}
