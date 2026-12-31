package androidx.compose.ui.text.android;
/* compiled from: TextAndroidCanvas.android.kt */
@kotlin.Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u000b\n\u0002\u0010\u0014\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0017\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0017J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0017J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u000bH\u0017J(\u0010\b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0017J(\u0010\b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011H\u0017J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0014H\u0017J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0014H\u0017J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u000bH\u0016J\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0017J(\u0010\u0015\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0016J0\u0010\u0015\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0017J(\u0010\u0015\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0017H\u0017J(\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u0011H\u0016J0\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&H\u0016JH\u0010 \u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&H\u0016J\"\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020)2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J,\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\n2\u0006\u0010+\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J,\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\n2\u0006\u0010+\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J*\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020)2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016JR\u0010'\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u00112\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010&H\u0017JR\u0010'\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010&H\u0017JL\u00105\u001a\u00020\u00172\u0006\u0010(\u001a\u00020)2\u0006\u00106\u001a\u00020\u00112\u0006\u00107\u001a\u00020\u00112\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u00112\b\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010;\u001a\u00020\u00112\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J(\u0010<\u001a\u00020\u00172\u0006\u0010=\u001a\u00020\r2\u0006\u0010>\u001a\u00020\r2\u0006\u0010?\u001a\u00020\r2\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010@\u001a\u00020\u00172\u0006\u0010A\u001a\u00020\u0011H\u0016J\u0018\u0010@\u001a\u00020\u00172\u0006\u0010A\u001a\u00020\u00112\u0006\u0010B\u001a\u00020CH\u0017J\u0018\u0010@\u001a\u00020\u00172\u0006\u0010A\u001a\u00020\u00112\u0006\u0010B\u001a\u00020DH\u0016J\u0010\u0010@\u001a\u00020\u00172\u0006\u0010A\u001a\u00020EH\u0017J\u0018\u0010@\u001a\u00020\u00172\u0006\u0010A\u001a\u00020E2\u0006\u0010B\u001a\u00020CH\u0017J@\u0010F\u001a\u00020\u00172\u0006\u0010G\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\r2\u0006\u0010I\u001a\u00020\r2\u0006\u0010J\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\r2\u0006\u0010L\u001a\u00020\r2\u0006\u0010%\u001a\u00020&H\u0017J0\u0010F\u001a\u00020\u00172\u0006\u0010G\u001a\u00020\u000b2\u0006\u0010M\u001a\u0002092\u0006\u0010J\u001a\u00020\u000b2\u0006\u0010N\u001a\u0002092\u0006\u0010%\u001a\u00020&H\u0017J@\u0010O\u001a\u00020\u00172\u0006\u0010P\u001a\u00020-2\u0006\u0010Q\u001a\u00020\u00112\u0006\u0010R\u001a\u0002092\u0006\u0010S\u001a\u00020\u00112\u0006\u0010T\u001a\u00020\u00112\u0006\u0010U\u001a\u00020V2\u0006\u0010%\u001a\u00020&H\u0017J0\u0010W\u001a\u00020\u00172\u0006\u0010X\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\r2\u0006\u0010Z\u001a\u00020\r2\u0006\u0010[\u001a\u00020\r2\u0006\u0010%\u001a\u00020&H\u0016J\u0018\u0010\\\u001a\u00020\u00172\u0006\u0010]\u001a\u0002092\u0006\u0010%\u001a\u00020&H\u0016J(\u0010\\\u001a\u00020\u00172\u0006\u0010]\u001a\u0002092\u0006\u0010.\u001a\u00020\u00112\u0006\u0010^\u001a\u00020\u00112\u0006\u0010%\u001a\u00020&H\u0016J\u0018\u0010_\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&H\u0016J0\u0010_\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010`\u001a\u00020\u00172\u0006\u0010%\u001a\u00020&H\u0016J\"\u0010a\u001a\u00020\u00172\u0006\u0010b\u001a\u00020c2\u0006\u0010+\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010&H\u0017J\"\u0010a\u001a\u00020\u00172\u0006\u0010b\u001a\u00020c2\u0006\u0010+\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010&H\u0017J\u0018\u0010d\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010e\u001a\u00020\u00172\u0006\u0010f\u001a\u00020gH\u0016J\u0018\u0010e\u001a\u00020\u00172\u0006\u0010f\u001a\u00020g2\u0006\u0010+\u001a\u00020\nH\u0016J\u0018\u0010e\u001a\u00020\u00172\u0006\u0010f\u001a\u00020g2\u0006\u0010+\u001a\u00020\u000bH\u0016J \u0010h\u001a\u00020\u00172\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0006\u0010%\u001a\u00020&H\u0016J\u0018\u0010i\u001a\u00020\u00172\u0006\u0010]\u001a\u0002092\u0006\u0010%\u001a\u00020&H\u0016J*\u0010i\u001a\u00020\u00172\b\u0010]\u001a\u0004\u0018\u0001092\u0006\u0010.\u001a\u00020\u00112\u0006\u0010^\u001a\u00020\u00112\u0006\u0010%\u001a\u00020&H\u0016J0\u0010j\u001a\u00020\u00172\u0006\u0010k\u001a\u00020l2\u0006\u0010m\u001a\u00020\u00112\u0006\u0010^\u001a\u00020\u00112\u0006\u0010n\u001a\u0002092\u0006\u0010%\u001a\u00020&H\u0017J \u0010j\u001a\u00020\u00172\u0006\u0010k\u001a\u00020o2\u0006\u0010n\u001a\u0002092\u0006\u0010%\u001a\u00020&H\u0017J \u0010p\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u0011H\u0016J\u0018\u0010q\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010%\u001a\u00020&H\u0016J\u0018\u0010q\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&H\u0016J0\u0010q\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010r\u001a\u00020\u00172\u0006\u0010s\u001a\u00020tH\u0017J(\u0010u\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u000b2\u0006\u0010v\u001a\u00020\r2\u0006\u0010w\u001a\u00020\r2\u0006\u0010%\u001a\u00020&H\u0016J@\u0010u\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010v\u001a\u00020\r2\u0006\u0010w\u001a\u00020\r2\u0006\u0010%\u001a\u00020&H\u0016J8\u0010x\u001a\u00020\u00172\u0006\u0010k\u001a\u00020l2\u0006\u0010m\u001a\u00020\u00112\u0006\u0010^\u001a\u00020\u00112\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0006\u0010%\u001a\u00020&H\u0016J8\u0010x\u001a\u00020\u00172\u0006\u0010k\u001a\u00020y2\u0006\u0010z\u001a\u00020\u00112\u0006\u0010{\u001a\u00020\u00112\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0006\u0010%\u001a\u00020&H\u0016J(\u0010x\u001a\u00020\u00172\u0006\u0010k\u001a\u00020o2\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0006\u0010%\u001a\u00020&H\u0016J8\u0010x\u001a\u00020\u00172\u0006\u0010k\u001a\u00020o2\u0006\u0010z\u001a\u00020\u00112\u0006\u0010{\u001a\u00020\u00112\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0006\u0010%\u001a\u00020&H\u0016J@\u0010|\u001a\u00020\u00172\u0006\u0010k\u001a\u00020l2\u0006\u0010m\u001a\u00020\u00112\u0006\u0010^\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010}\u001a\u00020\r2\u0006\u0010~\u001a\u00020\r2\u0006\u0010%\u001a\u00020&H\u0016J0\u0010|\u001a\u00020\u00172\u0006\u0010k\u001a\u00020o2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010}\u001a\u00020\r2\u0006\u0010~\u001a\u00020\r2\u0006\u0010%\u001a\u00020&H\u0016JT\u0010\u007f\u001a\u00020\u00172\u0007\u0010k\u001a\u00030\u0080\u00012\u0006\u0010z\u001a\u00020\u00112\u0006\u0010{\u001a\u00020\u00112\u0007\u0010\u0081\u0001\u001a\u00020\u00112\u0007\u0010\u0082\u0001\u001a\u00020\u00112\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0007\u0010\u0083\u0001\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&H\u0017JS\u0010\u007f\u001a\u00020\u00172\u0006\u0010k\u001a\u00020l2\u0006\u0010m\u001a\u00020\u00112\u0006\u0010^\u001a\u00020\u00112\u0007\u0010\u0084\u0001\u001a\u00020\u00112\u0007\u0010\u0085\u0001\u001a\u00020\u00112\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0007\u0010\u0083\u0001\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&H\u0017JS\u0010\u007f\u001a\u00020\u00172\u0006\u0010k\u001a\u00020y2\u0006\u0010z\u001a\u00020\u00112\u0006\u0010{\u001a\u00020\u00112\u0007\u0010\u0081\u0001\u001a\u00020\u00112\u0007\u0010\u0082\u0001\u001a\u00020\u00112\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0007\u0010\u0083\u0001\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&H\u0017Jw\u0010\u0086\u0001\u001a\u00020\u00172\u0007\u0010B\u001a\u00030\u0087\u00012\u0007\u0010\u0088\u0001\u001a\u00020\u00112\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u00112\t\u0010\u0089\u0001\u001a\u0004\u0018\u0001092\u0007\u0010\u008a\u0001\u001a\u00020\u00112\b\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010;\u001a\u00020\u00112\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u00012\u0007\u0010\u008d\u0001\u001a\u00020\u00112\u0007\u0010\u008e\u0001\u001a\u00020\u00112\u0006\u0010%\u001a\u00020&H\u0016J\t\u0010\u008f\u0001\u001a\u00020\u0017H\u0017J\u0012\u0010\u0090\u0001\u001a\u00020\u00052\u0007\u0010\u0091\u0001\u001a\u00020\nH\u0016J\t\u0010\u0092\u0001\u001a\u00020\u0011H\u0016J\f\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0094\u0001H\u0016J\t\u0010\u0095\u0001\u001a\u00020\u0011H\u0016J\u0012\u0010\u0096\u0001\u001a\u00020\u00172\u0007\u0010\u0097\u0001\u001a\u00020\u0019H\u0017J\t\u0010\u0098\u0001\u001a\u00020\u0011H\u0016J\t\u0010\u0099\u0001\u001a\u00020\u0011H\u0016J\t\u0010\u009a\u0001\u001a\u00020\u0011H\u0016J\t\u0010\u009b\u0001\u001a\u00020\u0011H\u0016J\t\u0010\u009c\u0001\u001a\u00020\u0005H\u0016J\u0011\u0010\u009d\u0001\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0017J\u001b\u0010\u009d\u0001\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u009e\u0001\u001a\u00030\u009f\u0001H\u0017J\u0011\u0010\u009d\u0001\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u000bH\u0017J\u001b\u0010\u009d\u0001\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u000b2\b\u0010\u009e\u0001\u001a\u00030\u009f\u0001H\u0017J)\u0010\u009d\u0001\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0017J3\u0010\u009d\u0001\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u009e\u0001\u001a\u00030\u009f\u0001H\u0017J\t\u0010 \u0001\u001a\u00020\u0017H\u0016J\u0012\u0010¡\u0001\u001a\u00020\u00172\u0007\u0010¢\u0001\u001a\u00020\u0011H\u0016J\u0012\u0010£\u0001\u001a\u00020\u00172\u0007\u0010¤\u0001\u001a\u00020\rH\u0016J\t\u0010¥\u0001\u001a\u00020\u0011H\u0016J\u001e\u0010¦\u0001\u001a\u00020\u00112\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u000b2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J'\u0010¦\u0001\u001a\u00020\u00112\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u000b2\b\u0010%\u001a\u0004\u0018\u00010&2\u0007\u0010§\u0001\u001a\u00020\u0011H\u0017J3\u0010¦\u0001\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J<\u0010¦\u0001\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010&2\u0007\u0010§\u0001\u001a\u00020\u0011H\u0017J\u001d\u0010¨\u0001\u001a\u00020\u00112\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u000b2\u0007\u0010©\u0001\u001a\u00020\u0011H\u0016J&\u0010¨\u0001\u001a\u00020\u00112\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u000b2\u0007\u0010©\u0001\u001a\u00020\u00112\u0007\u0010§\u0001\u001a\u00020\u0011H\u0017J2\u0010¨\u0001\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0007\u0010©\u0001\u001a\u00020\u0011H\u0016J;\u0010¨\u0001\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0007\u0010©\u0001\u001a\u00020\u00112\u0007\u0010§\u0001\u001a\u00020\u0011H\u0017J\u001b\u0010ª\u0001\u001a\u00020\u00172\u0007\u0010«\u0001\u001a\u00020\r2\u0007\u0010¬\u0001\u001a\u00020\rH\u0016J\u0013\u0010\u00ad\u0001\u001a\u00020\u00172\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u0010\u0010®\u0001\u001a\u00020\u00172\u0007\u0010¯\u0001\u001a\u00020\u0001J\u0012\u0010°\u0001\u001a\u00020\u00172\u0007\u0010±\u0001\u001a\u00020\u0011H\u0016J\u0015\u0010²\u0001\u001a\u00020\u00172\n\u0010³\u0001\u001a\u0005\u0018\u00010\u0094\u0001H\u0016J\u0013\u0010´\u0001\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001b\u0010µ\u0001\u001a\u00020\u00172\u0007\u0010«\u0001\u001a\u00020\r2\u0007\u0010¬\u0001\u001a\u00020\rH\u0016J\u001b\u0010¶\u0001\u001a\u00020\u00172\u0007\u0010·\u0001\u001a\u00020\r2\u0007\u0010¸\u0001\u001a\u00020\rH\u0016R\u000e\u0010\u0003\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000¨\u0006¹\u0001"}, d2 = {"Landroidx/compose/ui/text/android/TextAndroidCanvas;", "Landroid/graphics/Canvas;", "()V", "nativeCanvas", "clipOutPath", "", "path", "Landroid/graphics/Path;", "clipOutRect", "rect", "Landroid/graphics/Rect;", "Landroid/graphics/RectF;", "left", "", "top", "right", "bottom", "", "clipPath", "op", "Landroid/graphics/Region$Op;", "clipRect", "concat", "", "matrix", "Landroid/graphics/Matrix;", "disableZ", "drawARGB", "a", "r", "g", "b", "drawArc", "oval", "startAngle", "sweepAngle", "useCenter", "paint", "Landroid/graphics/Paint;", "drawBitmap", "bitmap", "Landroid/graphics/Bitmap;", "src", "dst", "colors", "", "offset", "stride", "x", "y", "width", "height", "hasAlpha", "drawBitmapMesh", "meshWidth", "meshHeight", "verts", "", "vertOffset", "colorOffset", "drawCircle", "cx", "cy", "radius", "drawColor", "color", "mode", "Landroid/graphics/BlendMode;", "Landroid/graphics/PorterDuff$Mode;", "", "drawDoubleRoundRect", "outer", "outerRx", "outerRy", "inner", "innerRx", "innerRy", "outerRadii", "innerRadii", "drawGlyphs", "glyphIds", "glyphIdOffset", "positions", "positionOffset", "glyphCount", "font", "Landroid/graphics/fonts/Font;", "drawLine", "startX", "startY", "stopX", "stopY", "drawLines", "pts", "count", "drawOval", "drawPaint", "drawPatch", "patch", "Landroid/graphics/NinePatch;", "drawPath", "drawPicture", "picture", "Landroid/graphics/Picture;", "drawPoint", "drawPoints", "drawPosText", "text", "", "index", "pos", "", "drawRGB", "drawRect", "drawRenderNode", "renderNode", "Landroid/graphics/RenderNode;", "drawRoundRect", "rx", "ry", "drawText", "", "start", "end", "drawTextOnPath", "hOffset", "vOffset", "drawTextRun", "Landroid/graphics/text/MeasuredText;", "contextStart", "contextEnd", "isRtl", "contextIndex", "contextCount", "drawVertices", "Landroid/graphics/Canvas$VertexMode;", "vertexCount", "texs", "texOffset", "indices", "", "indexOffset", "indexCount", "enableZ", "getClipBounds", "bounds", "getDensity", "getDrawFilter", "Landroid/graphics/DrawFilter;", "getHeight", "getMatrix", "ctm", "getMaximumBitmapHeight", "getMaximumBitmapWidth", "getSaveCount", "getWidth", "isOpaque", "quickReject", "type", "Landroid/graphics/Canvas$EdgeType;", "restore", "restoreToCount", "saveCount", "rotate", "degrees", "save", "saveLayer", "saveFlags", "saveLayerAlpha", "alpha", "scale", "sx", "sy", "setBitmap", "setCanvas", "canvas", "setDensity", "density", "setDrawFilter", "filter", "setMatrix", "skew", "translate", "dx", "dy", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextAndroidCanvas extends android.graphics.Canvas {
    public static final int $stable = 8;
    private android.graphics.Canvas nativeCanvas;

    static {
            return
    }

    public TextAndroidCanvas() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.graphics.Canvas
    public boolean clipOutPath(android.graphics.Path r3) {
            r2 = this;
            androidx.compose.ui.text.android.CanvasCompatO r0 = androidx.compose.ui.text.android.CanvasCompatO.INSTANCE
            android.graphics.Canvas r1 = r2.nativeCanvas
            if (r1 != 0) goto Lc
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lc:
            boolean r3 = r0.clipOutPath(r1, r3)
            return r3
    }

    @Override // android.graphics.Canvas
    public boolean clipOutRect(float r7, float r8, float r9, float r10) {
            r6 = this;
            androidx.compose.ui.text.android.CanvasCompatO r0 = androidx.compose.ui.text.android.CanvasCompatO.INSTANCE
            android.graphics.Canvas r1 = r6.nativeCanvas
            if (r1 != 0) goto Lc
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lc:
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            boolean r7 = r0.clipOutRect(r1, r2, r3, r4, r5)
            return r7
    }

    @Override // android.graphics.Canvas
    public boolean clipOutRect(int r7, int r8, int r9, int r10) {
            r6 = this;
            androidx.compose.ui.text.android.CanvasCompatO r0 = androidx.compose.ui.text.android.CanvasCompatO.INSTANCE
            android.graphics.Canvas r1 = r6.nativeCanvas
            if (r1 != 0) goto Lc
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lc:
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            boolean r7 = r0.clipOutRect(r1, r2, r3, r4, r5)
            return r7
    }

    @Override // android.graphics.Canvas
    public boolean clipOutRect(android.graphics.Rect r3) {
            r2 = this;
            androidx.compose.ui.text.android.CanvasCompatO r0 = androidx.compose.ui.text.android.CanvasCompatO.INSTANCE
            android.graphics.Canvas r1 = r2.nativeCanvas
            if (r1 != 0) goto Lc
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lc:
            boolean r3 = r0.clipOutRect(r1, r3)
            return r3
    }

    @Override // android.graphics.Canvas
    public boolean clipOutRect(android.graphics.RectF r3) {
            r2 = this;
            androidx.compose.ui.text.android.CanvasCompatO r0 = androidx.compose.ui.text.android.CanvasCompatO.INSTANCE
            android.graphics.Canvas r1 = r2.nativeCanvas
            if (r1 != 0) goto Lc
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lc:
            boolean r3 = r0.clipOutRect(r1, r3)
            return r3
    }

    @Override // android.graphics.Canvas
    public boolean clipPath(android.graphics.Path r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            boolean r2 = r0.clipPath(r2)
            return r2
    }

    @Override // android.graphics.Canvas
    @kotlin.Deprecated(message = "Deprecated in Java")
    public boolean clipPath(android.graphics.Path r2, android.graphics.Region.Op r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            boolean r2 = r0.clipPath(r2, r3)
            return r2
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(float r2, float r3, float r4, float r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            boolean r2 = r0.clipRect(r2, r3, r4, r5)
            return r2
    }

    @Override // android.graphics.Canvas
    @kotlin.Deprecated(message = "Deprecated in Java")
    public boolean clipRect(float r8, float r9, float r10, float r11, android.graphics.Region.Op r12) {
            r7 = this;
            android.graphics.Canvas r0 = r7.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            boolean r8 = r1.clipRect(r2, r3, r4, r5, r6)
            return r8
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(int r2, int r3, int r4, int r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            boolean r2 = r0.clipRect(r2, r3, r4, r5)
            return r2
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(android.graphics.Rect r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            boolean r2 = r0.clipRect(r2)
            return r2
    }

    @Override // android.graphics.Canvas
    @kotlin.Deprecated(message = "Deprecated in Java")
    public boolean clipRect(android.graphics.Rect r2, android.graphics.Region.Op r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            boolean r2 = r0.clipRect(r2, r3)
            return r2
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(android.graphics.RectF r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            boolean r2 = r0.clipRect(r2)
            return r2
    }

    @Override // android.graphics.Canvas
    @kotlin.Deprecated(message = "Deprecated in Java")
    public boolean clipRect(android.graphics.RectF r2, android.graphics.Region.Op r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            boolean r2 = r0.clipRect(r2, r3)
            return r2
    }

    @Override // android.graphics.Canvas
    public void concat(android.graphics.Matrix r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.concat(r2)
            return
    }

    @Override // android.graphics.Canvas
    public void disableZ() {
            r2 = this;
            androidx.compose.ui.text.android.CanvasCompatQ r0 = androidx.compose.ui.text.android.CanvasCompatQ.INSTANCE
            android.graphics.Canvas r1 = r2.nativeCanvas
            if (r1 != 0) goto Lc
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lc:
            r0.disableZ(r1)
            return
    }

    @Override // android.graphics.Canvas
    public void drawARGB(int r2, int r3, int r4, int r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawARGB(r2, r3, r4, r5)
            return
    }

    @Override // android.graphics.Canvas
    public void drawArc(float r12, float r13, float r14, float r15, float r16, float r17, boolean r18, android.graphics.Paint r19) {
            r11 = this;
            r0 = r11
            android.graphics.Canvas r1 = r0.nativeCanvas
            if (r1 != 0) goto Lb
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lb:
            r2 = r1
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r9 = r18
            r10 = r19
            r2.drawArc(r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    @Override // android.graphics.Canvas
    public void drawArc(android.graphics.RectF r8, float r9, float r10, boolean r11, android.graphics.Paint r12) {
            r7 = this;
            android.graphics.Canvas r0 = r7.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.drawArc(r2, r3, r4, r5, r6)
            return
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(android.graphics.Bitmap r2, float r3, float r4, android.graphics.Paint r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawBitmap(r2, r3, r4, r5)
            return
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(android.graphics.Bitmap r2, android.graphics.Matrix r3, android.graphics.Paint r4) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawBitmap(r2, r3, r4)
            return
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(android.graphics.Bitmap r2, android.graphics.Rect r3, android.graphics.Rect r4, android.graphics.Paint r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawBitmap(r2, r3, r4, r5)
            return
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(android.graphics.Bitmap r2, android.graphics.Rect r3, android.graphics.RectF r4, android.graphics.Paint r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawBitmap(r2, r3, r4, r5)
            return
    }

    @Override // android.graphics.Canvas
    @kotlin.Deprecated(message = "Deprecated in Java")
    public void drawBitmap(int[] r13, int r14, int r15, float r16, float r17, int r18, int r19, boolean r20, android.graphics.Paint r21) {
            r12 = this;
            r0 = r12
            android.graphics.Canvas r1 = r0.nativeCanvas
            if (r1 != 0) goto Lb
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lb:
            r2 = r1
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r11 = r21
            r2.drawBitmap(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
    }

    @Override // android.graphics.Canvas
    @kotlin.Deprecated(message = "Deprecated in Java")
    public void drawBitmap(int[] r13, int r14, int r15, int r16, int r17, int r18, int r19, boolean r20, android.graphics.Paint r21) {
            r12 = this;
            r0 = r12
            android.graphics.Canvas r1 = r0.nativeCanvas
            if (r1 != 0) goto Lb
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lb:
            r2 = r1
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r11 = r21
            r2.drawBitmap(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
    }

    @Override // android.graphics.Canvas
    public void drawBitmapMesh(android.graphics.Bitmap r12, int r13, int r14, float[] r15, int r16, int[] r17, int r18, android.graphics.Paint r19) {
            r11 = this;
            r0 = r11
            android.graphics.Canvas r1 = r0.nativeCanvas
            if (r1 != 0) goto Lb
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lb:
            r2 = r1
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r9 = r18
            r10 = r19
            r2.drawBitmapMesh(r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    @Override // android.graphics.Canvas
    public void drawCircle(float r2, float r3, float r4, android.graphics.Paint r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawCircle(r2, r3, r4, r5)
            return
    }

    @Override // android.graphics.Canvas
    public void drawColor(int r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawColor(r2)
            return
    }

    @Override // android.graphics.Canvas
    public void drawColor(int r3, android.graphics.BlendMode r4) {
            r2 = this;
            androidx.compose.ui.text.android.CanvasCompatQ r0 = androidx.compose.ui.text.android.CanvasCompatQ.INSTANCE
            android.graphics.Canvas r1 = r2.nativeCanvas
            if (r1 != 0) goto Lc
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lc:
            r0.drawColor(r1, r3, r4)
            return
    }

    @Override // android.graphics.Canvas
    public void drawColor(int r2, android.graphics.PorterDuff.Mode r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawColor(r2, r3)
            return
    }

    @Override // android.graphics.Canvas
    public void drawColor(long r3) {
            r2 = this;
            androidx.compose.ui.text.android.CanvasCompatQ r0 = androidx.compose.ui.text.android.CanvasCompatQ.INSTANCE
            android.graphics.Canvas r1 = r2.nativeCanvas
            if (r1 != 0) goto Lc
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lc:
            r0.drawColor(r1, r3)
            return
    }

    @Override // android.graphics.Canvas
    public void drawColor(long r3, android.graphics.BlendMode r5) {
            r2 = this;
            androidx.compose.ui.text.android.CanvasCompatQ r0 = androidx.compose.ui.text.android.CanvasCompatQ.INSTANCE
            android.graphics.Canvas r1 = r2.nativeCanvas
            if (r1 != 0) goto Lc
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lc:
            r0.drawColor(r1, r3, r5)
            return
    }

    @Override // android.graphics.Canvas
    public void drawDoubleRoundRect(android.graphics.RectF r11, float r12, float r13, android.graphics.RectF r14, float r15, float r16, android.graphics.Paint r17) {
            r10 = this;
            androidx.compose.ui.text.android.CanvasCompatQ r0 = androidx.compose.ui.text.android.CanvasCompatQ.INSTANCE
            r9 = r10
            android.graphics.Canvas r1 = r9.nativeCanvas
            if (r1 != 0) goto Ld
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Ld:
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r0.drawDoubleRoundRect(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    @Override // android.graphics.Canvas
    public void drawDoubleRoundRect(android.graphics.RectF r8, float[] r9, android.graphics.RectF r10, float[] r11, android.graphics.Paint r12) {
            r7 = this;
            androidx.compose.ui.text.android.CanvasCompatQ r0 = androidx.compose.ui.text.android.CanvasCompatQ.INSTANCE
            android.graphics.Canvas r1 = r7.nativeCanvas
            if (r1 != 0) goto Lc
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lc:
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r0.drawDoubleRoundRect(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // android.graphics.Canvas
    public void drawGlyphs(int[] r11, int r12, float[] r13, int r14, int r15, android.graphics.fonts.Font r16, android.graphics.Paint r17) {
            r10 = this;
            androidx.compose.ui.text.android.CanvasCompatS r0 = androidx.compose.ui.text.android.CanvasCompatS.INSTANCE
            r9 = r10
            android.graphics.Canvas r1 = r9.nativeCanvas
            if (r1 != 0) goto Ld
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Ld:
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r0.drawGlyphs(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    @Override // android.graphics.Canvas
    public void drawLine(float r8, float r9, float r10, float r11, android.graphics.Paint r12) {
            r7 = this;
            android.graphics.Canvas r0 = r7.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.drawLine(r2, r3, r4, r5, r6)
            return
    }

    @Override // android.graphics.Canvas
    public void drawLines(float[] r2, int r3, int r4, android.graphics.Paint r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawLines(r2, r3, r4, r5)
            return
    }

    @Override // android.graphics.Canvas
    public void drawLines(float[] r2, android.graphics.Paint r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawLines(r2, r3)
            return
    }

    @Override // android.graphics.Canvas
    public void drawOval(float r8, float r9, float r10, float r11, android.graphics.Paint r12) {
            r7 = this;
            android.graphics.Canvas r0 = r7.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.drawOval(r2, r3, r4, r5, r6)
            return
    }

    @Override // android.graphics.Canvas
    public void drawOval(android.graphics.RectF r2, android.graphics.Paint r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawOval(r2, r3)
            return
    }

    @Override // android.graphics.Canvas
    public void drawPaint(android.graphics.Paint r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawPaint(r2)
            return
    }

    @Override // android.graphics.Canvas
    public void drawPatch(android.graphics.NinePatch r3, android.graphics.Rect r4, android.graphics.Paint r5) {
            r2 = this;
            androidx.compose.ui.text.android.CanvasCompatS r0 = androidx.compose.ui.text.android.CanvasCompatS.INSTANCE
            android.graphics.Canvas r1 = r2.nativeCanvas
            if (r1 != 0) goto Lc
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lc:
            r0.drawPatch(r1, r3, r4, r5)
            return
    }

    @Override // android.graphics.Canvas
    public void drawPatch(android.graphics.NinePatch r3, android.graphics.RectF r4, android.graphics.Paint r5) {
            r2 = this;
            androidx.compose.ui.text.android.CanvasCompatS r0 = androidx.compose.ui.text.android.CanvasCompatS.INSTANCE
            android.graphics.Canvas r1 = r2.nativeCanvas
            if (r1 != 0) goto Lc
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lc:
            r0.drawPatch(r1, r3, r4, r5)
            return
    }

    @Override // android.graphics.Canvas
    public void drawPath(android.graphics.Path r2, android.graphics.Paint r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawPath(r2, r3)
            return
    }

    @Override // android.graphics.Canvas
    public void drawPicture(android.graphics.Picture r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawPicture(r2)
            return
    }

    @Override // android.graphics.Canvas
    public void drawPicture(android.graphics.Picture r2, android.graphics.Rect r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawPicture(r2, r3)
            return
    }

    @Override // android.graphics.Canvas
    public void drawPicture(android.graphics.Picture r2, android.graphics.RectF r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawPicture(r2, r3)
            return
    }

    @Override // android.graphics.Canvas
    public void drawPoint(float r2, float r3, android.graphics.Paint r4) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawPoint(r2, r3, r4)
            return
    }

    @Override // android.graphics.Canvas
    public void drawPoints(float[] r2, int r3, int r4, android.graphics.Paint r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawPoints(r2, r3, r4, r5)
            return
    }

    @Override // android.graphics.Canvas
    public void drawPoints(float[] r2, android.graphics.Paint r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawPoints(r2, r3)
            return
    }

    @Override // android.graphics.Canvas
    @kotlin.Deprecated(message = "Deprecated in Java")
    public void drawPosText(java.lang.String r2, float[] r3, android.graphics.Paint r4) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawPosText(r2, r3, r4)
            return
    }

    @Override // android.graphics.Canvas
    @kotlin.Deprecated(message = "Deprecated in Java")
    public void drawPosText(char[] r8, int r9, int r10, float[] r11, android.graphics.Paint r12) {
            r7 = this;
            android.graphics.Canvas r0 = r7.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.drawPosText(r2, r3, r4, r5, r6)
            return
    }

    @Override // android.graphics.Canvas
    public void drawRGB(int r2, int r3, int r4) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawRGB(r2, r3, r4)
            return
    }

    @Override // android.graphics.Canvas
    public void drawRect(float r8, float r9, float r10, float r11, android.graphics.Paint r12) {
            r7 = this;
            android.graphics.Canvas r0 = r7.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.drawRect(r2, r3, r4, r5, r6)
            return
    }

    @Override // android.graphics.Canvas
    public void drawRect(android.graphics.Rect r2, android.graphics.Paint r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawRect(r2, r3)
            return
    }

    @Override // android.graphics.Canvas
    public void drawRect(android.graphics.RectF r2, android.graphics.Paint r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawRect(r2, r3)
            return
    }

    @Override // android.graphics.Canvas
    public void drawRenderNode(android.graphics.RenderNode r3) {
            r2 = this;
            androidx.compose.ui.text.android.CanvasCompatQ r0 = androidx.compose.ui.text.android.CanvasCompatQ.INSTANCE
            android.graphics.Canvas r1 = r2.nativeCanvas
            if (r1 != 0) goto Lc
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lc:
            r0.drawRenderNode(r1, r3)
            return
    }

    @Override // android.graphics.Canvas
    public void drawRoundRect(float r11, float r12, float r13, float r14, float r15, float r16, android.graphics.Paint r17) {
            r10 = this;
            r0 = r10
            android.graphics.Canvas r1 = r0.nativeCanvas
            if (r1 != 0) goto Lb
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lb:
            r2 = r1
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r8 = r16
            r9 = r17
            r2.drawRoundRect(r3, r4, r5, r6, r7, r8, r9)
            return
    }

    @Override // android.graphics.Canvas
    public void drawRoundRect(android.graphics.RectF r2, float r3, float r4, android.graphics.Paint r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawRoundRect(r2, r3, r4, r5)
            return
    }

    @Override // android.graphics.Canvas
    public void drawText(java.lang.CharSequence r9, int r10, int r11, float r12, float r13, android.graphics.Paint r14) {
            r8 = this;
            android.graphics.Canvas r0 = r8.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r1 = r0
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r1.drawText(r2, r3, r4, r5, r6, r7)
            return
    }

    @Override // android.graphics.Canvas
    public void drawText(java.lang.String r2, float r3, float r4, android.graphics.Paint r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.drawText(r2, r3, r4, r5)
            return
    }

    @Override // android.graphics.Canvas
    public void drawText(java.lang.String r9, int r10, int r11, float r12, float r13, android.graphics.Paint r14) {
            r8 = this;
            android.graphics.Canvas r0 = r8.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r1 = r0
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r1.drawText(r2, r3, r4, r5, r6, r7)
            return
    }

    @Override // android.graphics.Canvas
    public void drawText(char[] r9, int r10, int r11, float r12, float r13, android.graphics.Paint r14) {
            r8 = this;
            android.graphics.Canvas r0 = r8.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r1 = r0
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r1.drawText(r2, r3, r4, r5, r6, r7)
            return
    }

    @Override // android.graphics.Canvas
    public void drawTextOnPath(java.lang.String r8, android.graphics.Path r9, float r10, float r11, android.graphics.Paint r12) {
            r7 = this;
            android.graphics.Canvas r0 = r7.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.drawTextOnPath(r2, r3, r4, r5, r6)
            return
    }

    @Override // android.graphics.Canvas
    public void drawTextOnPath(char[] r11, int r12, int r13, android.graphics.Path r14, float r15, float r16, android.graphics.Paint r17) {
            r10 = this;
            r0 = r10
            android.graphics.Canvas r1 = r0.nativeCanvas
            if (r1 != 0) goto Lb
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lb:
            r2 = r1
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r8 = r16
            r9 = r17
            r2.drawTextOnPath(r3, r4, r5, r6, r7, r8, r9)
            return
    }

    @Override // android.graphics.Canvas
    public void drawTextRun(android.graphics.text.MeasuredText r13, int r14, int r15, int r16, int r17, float r18, float r19, boolean r20, android.graphics.Paint r21) {
            r12 = this;
            androidx.compose.ui.text.android.CanvasCompatQ r0 = androidx.compose.ui.text.android.CanvasCompatQ.INSTANCE
            r11 = r12
            android.graphics.Canvas r1 = r11.nativeCanvas
            if (r1 != 0) goto Ld
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Ld:
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            r0.drawTextRun(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    @Override // android.graphics.Canvas
    public void drawTextRun(java.lang.CharSequence r13, int r14, int r15, int r16, int r17, float r18, float r19, boolean r20, android.graphics.Paint r21) {
            r12 = this;
            androidx.compose.ui.text.android.CanvasCompatM r0 = androidx.compose.ui.text.android.CanvasCompatM.INSTANCE
            r11 = r12
            android.graphics.Canvas r1 = r11.nativeCanvas
            if (r1 != 0) goto Ld
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Ld:
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            r0.drawTextRun(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    @Override // android.graphics.Canvas
    public void drawTextRun(char[] r13, int r14, int r15, int r16, int r17, float r18, float r19, boolean r20, android.graphics.Paint r21) {
            r12 = this;
            androidx.compose.ui.text.android.CanvasCompatM r0 = androidx.compose.ui.text.android.CanvasCompatM.INSTANCE
            r11 = r12
            android.graphics.Canvas r1 = r11.nativeCanvas
            if (r1 != 0) goto Ld
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Ld:
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            r0.drawTextRun(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    @Override // android.graphics.Canvas
    public void drawVertices(android.graphics.Canvas.VertexMode r16, int r17, float[] r18, int r19, float[] r20, int r21, int[] r22, int r23, short[] r24, int r25, int r26, android.graphics.Paint r27) {
            r15 = this;
            r0 = r15
            android.graphics.Canvas r1 = r0.nativeCanvas
            if (r1 != 0) goto Lb
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lb:
            r2 = r1
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            r9 = r22
            r10 = r23
            r11 = r24
            r12 = r25
            r13 = r26
            r14 = r27
            r2.drawVertices(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
    }

    @Override // android.graphics.Canvas
    public void enableZ() {
            r2 = this;
            androidx.compose.ui.text.android.CanvasCompatQ r0 = androidx.compose.ui.text.android.CanvasCompatQ.INSTANCE
            android.graphics.Canvas r1 = r2.nativeCanvas
            if (r1 != 0) goto Lc
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lc:
            r0.enableZ(r1)
            return
    }

    @Override // android.graphics.Canvas
    public boolean getClipBounds(android.graphics.Rect r5) {
            r4 = this;
            android.graphics.Canvas r0 = r4.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            boolean r0 = r0.getClipBounds(r5)
            if (r0 == 0) goto L1b
            int r1 = r5.width()
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 0
            r5.set(r3, r3, r1, r2)
        L1b:
            return r0
    }

    @Override // android.graphics.Canvas
    public int getDensity() {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            int r0 = r0.getDensity()
            return r0
    }

    @Override // android.graphics.Canvas
    public android.graphics.DrawFilter getDrawFilter() {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            android.graphics.DrawFilter r0 = r0.getDrawFilter()
            return r0
    }

    @Override // android.graphics.Canvas
    public int getHeight() {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            int r0 = r0.getHeight()
            return r0
    }

    @Override // android.graphics.Canvas
    @kotlin.Deprecated(message = "Deprecated in Java")
    public void getMatrix(android.graphics.Matrix r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.getMatrix(r2)
            return
    }

    @Override // android.graphics.Canvas
    public int getMaximumBitmapHeight() {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            int r0 = r0.getMaximumBitmapHeight()
            return r0
    }

    @Override // android.graphics.Canvas
    public int getMaximumBitmapWidth() {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            int r0 = r0.getMaximumBitmapWidth()
            return r0
    }

    @Override // android.graphics.Canvas
    public int getSaveCount() {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            int r0 = r0.getSaveCount()
            return r0
    }

    @Override // android.graphics.Canvas
    public int getWidth() {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            int r0 = r0.getWidth()
            return r0
    }

    @Override // android.graphics.Canvas
    public boolean isOpaque() {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            boolean r0 = r0.isOpaque()
            return r0
    }

    @Override // android.graphics.Canvas
    public boolean quickReject(float r7, float r8, float r9, float r10) {
            r6 = this;
            androidx.compose.ui.text.android.CanvasCompatR r0 = androidx.compose.ui.text.android.CanvasCompatR.INSTANCE
            android.graphics.Canvas r1 = r6.nativeCanvas
            if (r1 != 0) goto Lc
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lc:
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            boolean r7 = r0.quickReject(r1, r2, r3, r4, r5)
            return r7
    }

    @Override // android.graphics.Canvas
    @kotlin.Deprecated(message = "Deprecated in Java")
    public boolean quickReject(float r8, float r9, float r10, float r11, android.graphics.Canvas.EdgeType r12) {
            r7 = this;
            android.graphics.Canvas r0 = r7.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            boolean r8 = r1.quickReject(r2, r3, r4, r5, r6)
            return r8
    }

    @Override // android.graphics.Canvas
    public boolean quickReject(android.graphics.Path r3) {
            r2 = this;
            androidx.compose.ui.text.android.CanvasCompatR r0 = androidx.compose.ui.text.android.CanvasCompatR.INSTANCE
            android.graphics.Canvas r1 = r2.nativeCanvas
            if (r1 != 0) goto Lc
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lc:
            boolean r3 = r0.quickReject(r1, r3)
            return r3
    }

    @Override // android.graphics.Canvas
    @kotlin.Deprecated(message = "Deprecated in Java")
    public boolean quickReject(android.graphics.Path r2, android.graphics.Canvas.EdgeType r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            boolean r2 = r0.quickReject(r2, r3)
            return r2
    }

    @Override // android.graphics.Canvas
    public boolean quickReject(android.graphics.RectF r3) {
            r2 = this;
            androidx.compose.ui.text.android.CanvasCompatR r0 = androidx.compose.ui.text.android.CanvasCompatR.INSTANCE
            android.graphics.Canvas r1 = r2.nativeCanvas
            if (r1 != 0) goto Lc
            java.lang.String r1 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        Lc:
            boolean r3 = r0.quickReject(r1, r3)
            return r3
    }

    @Override // android.graphics.Canvas
    @kotlin.Deprecated(message = "Deprecated in Java")
    public boolean quickReject(android.graphics.RectF r2, android.graphics.Canvas.EdgeType r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            boolean r2 = r0.quickReject(r2, r3)
            return r2
    }

    @Override // android.graphics.Canvas
    public void restore() {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.restore()
            return
    }

    @Override // android.graphics.Canvas
    public void restoreToCount(int r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.restoreToCount(r2)
            return
    }

    @Override // android.graphics.Canvas
    public void rotate(float r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.rotate(r2)
            return
    }

    @Override // android.graphics.Canvas
    public int save() {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            int r0 = r0.save()
            return r0
    }

    @Override // android.graphics.Canvas
    public int saveLayer(float r8, float r9, float r10, float r11, android.graphics.Paint r12) {
            r7 = this;
            android.graphics.Canvas r0 = r7.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            int r8 = r1.saveLayer(r2, r3, r4, r5, r6)
            return r8
    }

    @Override // android.graphics.Canvas
    @kotlin.Deprecated(message = "Deprecated in Java")
    public int saveLayer(float r9, float r10, float r11, float r12, android.graphics.Paint r13, int r14) {
            r8 = this;
            android.graphics.Canvas r0 = r8.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r1 = r0
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            int r9 = r1.saveLayer(r2, r3, r4, r5, r6, r7)
            return r9
    }

    @Override // android.graphics.Canvas
    public int saveLayer(android.graphics.RectF r2, android.graphics.Paint r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            int r2 = r0.saveLayer(r2, r3)
            return r2
    }

    @Override // android.graphics.Canvas
    @kotlin.Deprecated(message = "Deprecated in Java")
    public int saveLayer(android.graphics.RectF r2, android.graphics.Paint r3, int r4) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            int r2 = r0.saveLayer(r2, r3, r4)
            return r2
    }

    @Override // android.graphics.Canvas
    public int saveLayerAlpha(float r8, float r9, float r10, float r11, int r12) {
            r7 = this;
            android.graphics.Canvas r0 = r7.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            int r8 = r1.saveLayerAlpha(r2, r3, r4, r5, r6)
            return r8
    }

    @Override // android.graphics.Canvas
    @kotlin.Deprecated(message = "Deprecated in Java")
    public int saveLayerAlpha(float r9, float r10, float r11, float r12, int r13, int r14) {
            r8 = this;
            android.graphics.Canvas r0 = r8.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r1 = r0
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            int r9 = r1.saveLayerAlpha(r2, r3, r4, r5, r6, r7)
            return r9
    }

    @Override // android.graphics.Canvas
    public int saveLayerAlpha(android.graphics.RectF r2, int r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            int r2 = r0.saveLayerAlpha(r2, r3)
            return r2
    }

    @Override // android.graphics.Canvas
    @kotlin.Deprecated(message = "Deprecated in Java")
    public int saveLayerAlpha(android.graphics.RectF r2, int r3, int r4) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            int r2 = r0.saveLayerAlpha(r2, r3, r4)
            return r2
    }

    @Override // android.graphics.Canvas
    public void scale(float r2, float r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.scale(r2, r3)
            return
    }

    @Override // android.graphics.Canvas
    public void setBitmap(android.graphics.Bitmap r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.setBitmap(r2)
            return
    }

    public final void setCanvas(android.graphics.Canvas r1) {
            r0 = this;
            r0.nativeCanvas = r1
            return
    }

    @Override // android.graphics.Canvas
    public void setDensity(int r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.setDensity(r2)
            return
    }

    @Override // android.graphics.Canvas
    public void setDrawFilter(android.graphics.DrawFilter r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.setDrawFilter(r2)
            return
    }

    @Override // android.graphics.Canvas
    public void setMatrix(android.graphics.Matrix r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.setMatrix(r2)
            return
    }

    @Override // android.graphics.Canvas
    public void skew(float r2, float r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.skew(r2, r3)
            return
    }

    @Override // android.graphics.Canvas
    public void translate(float r2, float r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.nativeCanvas
            if (r0 != 0) goto La
            java.lang.String r0 = "nativeCanvas"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.translate(r2, r3)
            return
    }
}
