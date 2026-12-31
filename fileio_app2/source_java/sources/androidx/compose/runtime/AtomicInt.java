package androidx.compose.runtime;
/* compiled from: ActualJvm.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\n\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Landroidx/compose/runtime/AtomicInt;", "Ljava/util/concurrent/atomic/AtomicInteger;", "value", "", "(I)V", "add", "amount", "toByte", "", "toChar", "", "toShort", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AtomicInt extends java.util.concurrent.atomic.AtomicInteger {
    public static final int $stable = 0;

    static {
            return
    }

    public AtomicInt(int r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public final int add(int r1) {
            r0 = this;
            int r1 = r0.addAndGet(r1)
            return r1
    }

    @Override // java.lang.Number
    public final /* bridge */ byte byteValue() {
            r1 = this;
            byte r0 = r1.toByte()
            return r0
    }

    @Override // java.util.concurrent.atomic.AtomicInteger, java.lang.Number
    public final /* bridge */ double doubleValue() {
            r2 = this;
            double r0 = r2.toDouble()
            return r0
    }

    @Override // java.util.concurrent.atomic.AtomicInteger, java.lang.Number
    public final /* bridge */ float floatValue() {
            r1 = this;
            float r0 = r1.toFloat()
            return r0
    }

    @Override // java.util.concurrent.atomic.AtomicInteger, java.lang.Number
    public final /* bridge */ int intValue() {
            r1 = this;
            int r0 = r1.toInt()
            return r0
    }

    @Override // java.util.concurrent.atomic.AtomicInteger, java.lang.Number
    public final /* bridge */ long longValue() {
            r2 = this;
            long r0 = r2.toLong()
            return r0
    }

    @Override // java.lang.Number
    public final /* bridge */ short shortValue() {
            r1 = this;
            short r0 = r1.toShort()
            return r0
    }

    public byte toByte() {
            r1 = this;
            int r0 = r1.intValue()
            byte r0 = (byte) r0
            return r0
    }

    public char toChar() {
            r1 = this;
            int r0 = r1.intValue()
            char r0 = (char) r0
            return r0
    }

    public /* bridge */ double toDouble() {
            r2 = this;
            double r0 = super.doubleValue()
            return r0
    }

    public /* bridge */ float toFloat() {
            r1 = this;
            float r0 = super.floatValue()
            return r0
    }

    public /* bridge */ int toInt() {
            r1 = this;
            int r0 = super.intValue()
            return r0
    }

    public /* bridge */ long toLong() {
            r2 = this;
            long r0 = super.longValue()
            return r0
    }

    public short toShort() {
            r1 = this;
            int r0 = r1.intValue()
            short r0 = (short) r0
            return r0
    }
}
