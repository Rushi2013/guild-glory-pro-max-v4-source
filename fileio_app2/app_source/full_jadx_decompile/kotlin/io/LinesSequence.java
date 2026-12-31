package kotlin.io;
/* compiled from: ReadWrite.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0096\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lkotlin/io/LinesSequence;", "Lkotlin/sequences/Sequence;", "", "reader", "Ljava/io/BufferedReader;", "(Ljava/io/BufferedReader;)V", "iterator", "", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class LinesSequence implements kotlin.sequences.Sequence<java.lang.String> {
    private final java.io.BufferedReader reader;

    public LinesSequence(java.io.BufferedReader r2) {
            r1 = this;
            java.lang.String r0 = "reader"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.<init>()
            r1.reader = r2
            return
    }

    public static final /* synthetic */ java.io.BufferedReader access$getReader$p(kotlin.io.LinesSequence r0) {
            java.io.BufferedReader r0 = r0.reader
            return r0
    }

    @Override // kotlin.sequences.Sequence
    public java.util.Iterator<java.lang.String> iterator() {
            r1 = this;
            kotlin.io.LinesSequence$iterator$1 r0 = new kotlin.io.LinesSequence$iterator$1
            r0.<init>(r1)
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }
}
