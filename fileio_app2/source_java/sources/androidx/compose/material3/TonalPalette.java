package androidx.compose.material3;
/* compiled from: TonalPalette.kt */
@kotlin.Metadata(d1 = {"\u0000\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0003\b±\u0001\b\u0000\u0018\u00002\u00020\u0001B½\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010 \u001a\u00020\u0003\u0012\u0006\u0010!\u001a\u00020\u0003\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010$\u001a\u00020\u0003\u0012\u0006\u0010%\u001a\u00020\u0003\u0012\u0006\u0010&\u001a\u00020\u0003\u0012\u0006\u0010'\u001a\u00020\u0003\u0012\u0006\u0010(\u001a\u00020\u0003\u0012\u0006\u0010)\u001a\u00020\u0003\u0012\u0006\u0010*\u001a\u00020\u0003\u0012\u0006\u0010+\u001a\u00020\u0003\u0012\u0006\u0010,\u001a\u00020\u0003\u0012\u0006\u0010-\u001a\u00020\u0003\u0012\u0006\u0010.\u001a\u00020\u0003\u0012\u0006\u0010/\u001a\u00020\u0003\u0012\u0006\u00100\u001a\u00020\u0003\u0012\u0006\u00101\u001a\u00020\u0003\u0012\u0006\u00102\u001a\u00020\u0003\u0012\u0006\u00103\u001a\u00020\u0003\u0012\u0006\u00104\u001a\u00020\u0003\u0012\u0006\u00105\u001a\u00020\u0003\u0012\u0006\u00106\u001a\u00020\u0003\u0012\u0006\u00107\u001a\u00020\u0003\u0012\u0006\u00108\u001a\u00020\u0003\u0012\u0006\u00109\u001a\u00020\u0003\u0012\u0006\u0010:\u001a\u00020\u0003\u0012\u0006\u0010;\u001a\u00020\u0003\u0012\u0006\u0010<\u001a\u00020\u0003\u0012\u0006\u0010=\u001a\u00020\u0003\u0012\u0006\u0010>\u001a\u00020\u0003\u0012\u0006\u0010?\u001a\u00020\u0003\u0012\u0006\u0010@\u001a\u00020\u0003\u0012\u0006\u0010A\u001a\u00020\u0003\u0012\u0006\u0010B\u001a\u00020\u0003\u0012\u0006\u0010C\u001a\u00020\u0003\u0012\u0006\u0010D\u001a\u00020\u0003\u0012\u0006\u0010E\u001a\u00020\u0003\u0012\u0006\u0010F\u001a\u00020\u0003\u0012\u0006\u0010G\u001a\u00020\u0003\u0012\u0006\u0010H\u001a\u00020\u0003\u0012\u0006\u0010I\u001a\u00020\u0003\u0012\u0006\u0010J\u001a\u00020\u0003\u0012\u0006\u0010K\u001a\u00020\u0003\u0012\u0006\u0010L\u001a\u00020\u0003\u0012\u0006\u0010M\u001a\u00020\u0003\u0012\u0006\u0010N\u001a\u00020\u0003\u0012\u0006\u0010O\u001a\u00020\u0003\u0012\u0006\u0010P\u001a\u00020\u0003\u0012\u0006\u0010Q\u001a\u00020\u0003\u0012\u0006\u0010R\u001a\u00020\u0003\u0012\u0006\u0010S\u001a\u00020\u0003\u0012\u0006\u0010T\u001a\u00020\u0003\u0012\u0006\u0010U\u001a\u00020\u0003\u0012\u0006\u0010V\u001a\u00020\u0003\u0012\u0006\u0010W\u001a\u00020\u0003\u0012\u0006\u0010X\u001a\u00020\u0003\u0012\u0006\u0010Y\u001a\u00020\u0003¢\u0006\u0002\u0010ZR\u0019\u0010\u001a\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\b[\u0010\\R\u0019\u0010\u0017\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\b^\u0010\\R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\b_\u0010\\R\u0019\u0010\u0016\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\b`\u0010\\R\u0019\u0010\u0015\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\ba\u0010\\R\u0019\u0010\u0014\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bb\u0010\\R\u0019\u0010\u0013\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bc\u0010\\R\u0019\u0010\u0012\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bd\u0010\\R\u0019\u0010\u0011\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\be\u0010\\R\u0019\u0010\u0019\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bf\u0010\\R\u0019\u0010\u0010\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bg\u0010\\R\u0019\u0010\u000f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bh\u0010\\R\u0019\u0010\u0018\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bi\u0010\\R\u0019\u0010\u000e\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bj\u0010\\R\u0019\u0010\r\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bk\u0010\\R\u0019\u0010\f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bl\u0010\\R\u0019\u0010\u000b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bm\u0010\\R\u0019\u0010\n\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bn\u0010\\R\u0019\u0010\t\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bo\u0010\\R\u0019\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bp\u0010\\R\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bq\u0010\\R\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\br\u0010\\R\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bs\u0010\\R\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bt\u0010\\R\u0019\u00102\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bu\u0010\\R\u0019\u0010/\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bv\u0010\\R\u0019\u0010\u001b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bw\u0010\\R\u0019\u0010.\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bx\u0010\\R\u0019\u0010-\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\by\u0010\\R\u0019\u0010,\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\bz\u0010\\R\u0019\u0010+\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\b{\u0010\\R\u0019\u0010*\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\b|\u0010\\R\u0019\u0010)\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\b}\u0010\\R\u0019\u00101\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\b~\u0010\\R\u0019\u0010(\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010]\u001a\u0004\b\u007f\u0010\\R\u001a\u0010'\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0080\u0001\u0010\\R\u001a\u00100\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0081\u0001\u0010\\R\u001a\u0010&\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0082\u0001\u0010\\R\u001a\u0010%\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0083\u0001\u0010\\R\u001a\u0010$\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0084\u0001\u0010\\R\u001a\u0010#\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0085\u0001\u0010\\R\u001a\u0010\"\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0086\u0001\u0010\\R\u001a\u0010!\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0087\u0001\u0010\\R\u001a\u0010 \u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0088\u0001\u0010\\R\u001a\u0010\u001f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0089\u0001\u0010\\R\u001a\u0010\u001e\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u008a\u0001\u0010\\R\u001a\u0010\u001d\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u008b\u0001\u0010\\R\u001a\u0010\u001c\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u008c\u0001\u0010\\R\u001a\u0010?\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u008d\u0001\u0010\\R\u001a\u0010>\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u008e\u0001\u0010\\R\u001a\u00103\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u008f\u0001\u0010\\R\u001a\u0010=\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0090\u0001\u0010\\R\u001a\u0010<\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0091\u0001\u0010\\R\u001a\u0010;\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0092\u0001\u0010\\R\u001a\u0010:\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0093\u0001\u0010\\R\u001a\u00109\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0094\u0001\u0010\\R\u001a\u00108\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0095\u0001\u0010\\R\u001a\u00107\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0096\u0001\u0010\\R\u001a\u00106\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0097\u0001\u0010\\R\u001a\u00105\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0098\u0001\u0010\\R\u001a\u00104\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u0099\u0001\u0010\\R\u001a\u0010L\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u009a\u0001\u0010\\R\u001a\u0010K\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u009b\u0001\u0010\\R\u001a\u0010@\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u009c\u0001\u0010\\R\u001a\u0010J\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u009d\u0001\u0010\\R\u001a\u0010I\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u009e\u0001\u0010\\R\u001a\u0010H\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u009f\u0001\u0010\\R\u001a\u0010G\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b \u0001\u0010\\R\u001a\u0010F\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b¡\u0001\u0010\\R\u001a\u0010E\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b¢\u0001\u0010\\R\u001a\u0010D\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b£\u0001\u0010\\R\u001a\u0010C\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b¤\u0001\u0010\\R\u001a\u0010B\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b¥\u0001\u0010\\R\u001a\u0010A\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b¦\u0001\u0010\\R\u001a\u0010Y\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b§\u0001\u0010\\R\u001a\u0010X\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b¨\u0001\u0010\\R\u001a\u0010M\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b©\u0001\u0010\\R\u001a\u0010W\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\bª\u0001\u0010\\R\u001a\u0010V\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b«\u0001\u0010\\R\u001a\u0010U\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b¬\u0001\u0010\\R\u001a\u0010T\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b\u00ad\u0001\u0010\\R\u001a\u0010S\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b®\u0001\u0010\\R\u001a\u0010R\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b¯\u0001\u0010\\R\u001a\u0010Q\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b°\u0001\u0010\\R\u001a\u0010P\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b±\u0001\u0010\\R\u001a\u0010O\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b²\u0001\u0010\\R\u001a\u0010N\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010]\u001a\u0005\b³\u0001\u0010\\\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006´\u0001"}, d2 = {"Landroidx/compose/material3/TonalPalette;", "", "neutral100", "Landroidx/compose/ui/graphics/Color;", "neutral99", "neutral98", "neutral96", "neutral95", "neutral94", "neutral92", "neutral90", "neutral87", "neutral80", "neutral70", "neutral60", "neutral50", "neutral40", "neutral30", "neutral24", "neutral22", "neutral20", "neutral17", "neutral12", "neutral10", "neutral6", "neutral4", "neutral0", "neutralVariant100", "neutralVariant99", "neutralVariant98", "neutralVariant96", "neutralVariant95", "neutralVariant94", "neutralVariant92", "neutralVariant90", "neutralVariant87", "neutralVariant80", "neutralVariant70", "neutralVariant60", "neutralVariant50", "neutralVariant40", "neutralVariant30", "neutralVariant24", "neutralVariant22", "neutralVariant20", "neutralVariant17", "neutralVariant12", "neutralVariant10", "neutralVariant6", "neutralVariant4", "neutralVariant0", "primary100", "primary99", "primary95", "primary90", "primary80", "primary70", "primary60", "primary50", "primary40", "primary30", "primary20", "primary10", "primary0", "secondary100", "secondary99", "secondary95", "secondary90", "secondary80", "secondary70", "secondary60", "secondary50", "secondary40", "secondary30", "secondary20", "secondary10", "secondary0", "tertiary100", "tertiary99", "tertiary95", "tertiary90", "tertiary80", "tertiary70", "tertiary60", "tertiary50", "tertiary40", "tertiary30", "tertiary20", "tertiary10", "tertiary0", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getNeutral0-0d7_KjU", "()J", "J", "getNeutral10-0d7_KjU", "getNeutral100-0d7_KjU", "getNeutral12-0d7_KjU", "getNeutral17-0d7_KjU", "getNeutral20-0d7_KjU", "getNeutral22-0d7_KjU", "getNeutral24-0d7_KjU", "getNeutral30-0d7_KjU", "getNeutral4-0d7_KjU", "getNeutral40-0d7_KjU", "getNeutral50-0d7_KjU", "getNeutral6-0d7_KjU", "getNeutral60-0d7_KjU", "getNeutral70-0d7_KjU", "getNeutral80-0d7_KjU", "getNeutral87-0d7_KjU", "getNeutral90-0d7_KjU", "getNeutral92-0d7_KjU", "getNeutral94-0d7_KjU", "getNeutral95-0d7_KjU", "getNeutral96-0d7_KjU", "getNeutral98-0d7_KjU", "getNeutral99-0d7_KjU", "getNeutralVariant0-0d7_KjU", "getNeutralVariant10-0d7_KjU", "getNeutralVariant100-0d7_KjU", "getNeutralVariant12-0d7_KjU", "getNeutralVariant17-0d7_KjU", "getNeutralVariant20-0d7_KjU", "getNeutralVariant22-0d7_KjU", "getNeutralVariant24-0d7_KjU", "getNeutralVariant30-0d7_KjU", "getNeutralVariant4-0d7_KjU", "getNeutralVariant40-0d7_KjU", "getNeutralVariant50-0d7_KjU", "getNeutralVariant6-0d7_KjU", "getNeutralVariant60-0d7_KjU", "getNeutralVariant70-0d7_KjU", "getNeutralVariant80-0d7_KjU", "getNeutralVariant87-0d7_KjU", "getNeutralVariant90-0d7_KjU", "getNeutralVariant92-0d7_KjU", "getNeutralVariant94-0d7_KjU", "getNeutralVariant95-0d7_KjU", "getNeutralVariant96-0d7_KjU", "getNeutralVariant98-0d7_KjU", "getNeutralVariant99-0d7_KjU", "getPrimary0-0d7_KjU", "getPrimary10-0d7_KjU", "getPrimary100-0d7_KjU", "getPrimary20-0d7_KjU", "getPrimary30-0d7_KjU", "getPrimary40-0d7_KjU", "getPrimary50-0d7_KjU", "getPrimary60-0d7_KjU", "getPrimary70-0d7_KjU", "getPrimary80-0d7_KjU", "getPrimary90-0d7_KjU", "getPrimary95-0d7_KjU", "getPrimary99-0d7_KjU", "getSecondary0-0d7_KjU", "getSecondary10-0d7_KjU", "getSecondary100-0d7_KjU", "getSecondary20-0d7_KjU", "getSecondary30-0d7_KjU", "getSecondary40-0d7_KjU", "getSecondary50-0d7_KjU", "getSecondary60-0d7_KjU", "getSecondary70-0d7_KjU", "getSecondary80-0d7_KjU", "getSecondary90-0d7_KjU", "getSecondary95-0d7_KjU", "getSecondary99-0d7_KjU", "getTertiary0-0d7_KjU", "getTertiary10-0d7_KjU", "getTertiary100-0d7_KjU", "getTertiary20-0d7_KjU", "getTertiary30-0d7_KjU", "getTertiary40-0d7_KjU", "getTertiary50-0d7_KjU", "getTertiary60-0d7_KjU", "getTertiary70-0d7_KjU", "getTertiary80-0d7_KjU", "getTertiary90-0d7_KjU", "getTertiary95-0d7_KjU", "getTertiary99-0d7_KjU", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TonalPalette {
    public static final int $stable = 0;
    private final long neutral0;
    private final long neutral10;
    private final long neutral100;
    private final long neutral12;
    private final long neutral17;
    private final long neutral20;
    private final long neutral22;
    private final long neutral24;
    private final long neutral30;
    private final long neutral4;
    private final long neutral40;
    private final long neutral50;
    private final long neutral6;
    private final long neutral60;
    private final long neutral70;
    private final long neutral80;
    private final long neutral87;
    private final long neutral90;
    private final long neutral92;
    private final long neutral94;
    private final long neutral95;
    private final long neutral96;
    private final long neutral98;
    private final long neutral99;
    private final long neutralVariant0;
    private final long neutralVariant10;
    private final long neutralVariant100;
    private final long neutralVariant12;
    private final long neutralVariant17;
    private final long neutralVariant20;
    private final long neutralVariant22;
    private final long neutralVariant24;
    private final long neutralVariant30;
    private final long neutralVariant4;
    private final long neutralVariant40;
    private final long neutralVariant50;
    private final long neutralVariant6;
    private final long neutralVariant60;
    private final long neutralVariant70;
    private final long neutralVariant80;
    private final long neutralVariant87;
    private final long neutralVariant90;
    private final long neutralVariant92;
    private final long neutralVariant94;
    private final long neutralVariant95;
    private final long neutralVariant96;
    private final long neutralVariant98;
    private final long neutralVariant99;
    private final long primary0;
    private final long primary10;
    private final long primary100;
    private final long primary20;
    private final long primary30;
    private final long primary40;
    private final long primary50;
    private final long primary60;
    private final long primary70;
    private final long primary80;
    private final long primary90;
    private final long primary95;
    private final long primary99;
    private final long secondary0;
    private final long secondary10;
    private final long secondary100;
    private final long secondary20;
    private final long secondary30;
    private final long secondary40;
    private final long secondary50;
    private final long secondary60;
    private final long secondary70;
    private final long secondary80;
    private final long secondary90;
    private final long secondary95;
    private final long secondary99;
    private final long tertiary0;
    private final long tertiary10;
    private final long tertiary100;
    private final long tertiary20;
    private final long tertiary30;
    private final long tertiary40;
    private final long tertiary50;
    private final long tertiary60;
    private final long tertiary70;
    private final long tertiary80;
    private final long tertiary90;
    private final long tertiary95;
    private final long tertiary99;

    static {
            return
    }

    private TonalPalette(long r4, long r6, long r8, long r10, long r12, long r14, long r16, long r18, long r20, long r22, long r24, long r26, long r28, long r30, long r32, long r34, long r36, long r38, long r40, long r42, long r44, long r46, long r48, long r50, long r52, long r54, long r56, long r58, long r60, long r62, long r64, long r66, long r68, long r70, long r72, long r74, long r76, long r78, long r80, long r82, long r84, long r86, long r88, long r90, long r92, long r94, long r96, long r98, long r100, long r102, long r104, long r106, long r108, long r110, long r112, long r114, long r116, long r118, long r120, long r122, long r124, long r126, long r128, long r130, long r132, long r134, long r136, long r138, long r140, long r142, long r144, long r146, long r148, long r150, long r152, long r154, long r156, long r158, long r160, long r162, long r164, long r166, long r168, long r170, long r172, long r174, long r176) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.neutral100 = r1
            r1 = r6
            r0.neutral99 = r1
            r1 = r8
            r0.neutral98 = r1
            r1 = r10
            r0.neutral96 = r1
            r1 = r12
            r0.neutral95 = r1
            r1 = r14
            r0.neutral94 = r1
            r1 = r16
            r0.neutral92 = r1
            r1 = r18
            r0.neutral90 = r1
            r1 = r20
            r0.neutral87 = r1
            r1 = r22
            r0.neutral80 = r1
            r1 = r24
            r0.neutral70 = r1
            r1 = r26
            r0.neutral60 = r1
            r1 = r28
            r0.neutral50 = r1
            r1 = r30
            r0.neutral40 = r1
            r1 = r32
            r0.neutral30 = r1
            r1 = r34
            r0.neutral24 = r1
            r1 = r36
            r0.neutral22 = r1
            r1 = r38
            r0.neutral20 = r1
            r1 = r40
            r0.neutral17 = r1
            r1 = r42
            r0.neutral12 = r1
            r1 = r44
            r0.neutral10 = r1
            r1 = r46
            r0.neutral6 = r1
            r1 = r48
            r0.neutral4 = r1
            r1 = r50
            r0.neutral0 = r1
            r1 = r52
            r0.neutralVariant100 = r1
            r1 = r54
            r0.neutralVariant99 = r1
            r1 = r56
            r0.neutralVariant98 = r1
            r1 = r58
            r0.neutralVariant96 = r1
            r1 = r60
            r0.neutralVariant95 = r1
            r1 = r62
            r0.neutralVariant94 = r1
            r1 = r64
            r0.neutralVariant92 = r1
            r1 = r66
            r0.neutralVariant90 = r1
            r1 = r68
            r0.neutralVariant87 = r1
            r1 = r70
            r0.neutralVariant80 = r1
            r1 = r72
            r0.neutralVariant70 = r1
            r1 = r74
            r0.neutralVariant60 = r1
            r1 = r76
            r0.neutralVariant50 = r1
            r1 = r78
            r0.neutralVariant40 = r1
            r1 = r80
            r0.neutralVariant30 = r1
            r1 = r82
            r0.neutralVariant24 = r1
            r1 = r84
            r0.neutralVariant22 = r1
            r1 = r86
            r0.neutralVariant20 = r1
            r1 = r88
            r0.neutralVariant17 = r1
            r1 = r90
            r0.neutralVariant12 = r1
            r1 = r92
            r0.neutralVariant10 = r1
            r1 = r94
            r0.neutralVariant6 = r1
            r1 = r96
            r0.neutralVariant4 = r1
            r1 = r98
            r0.neutralVariant0 = r1
            r1 = r100
            r0.primary100 = r1
            r1 = r102
            r0.primary99 = r1
            r1 = r104
            r0.primary95 = r1
            r1 = r106
            r0.primary90 = r1
            r1 = r108
            r0.primary80 = r1
            r1 = r110
            r0.primary70 = r1
            r1 = r112
            r0.primary60 = r1
            r1 = r114
            r0.primary50 = r1
            r1 = r116
            r0.primary40 = r1
            r1 = r118
            r0.primary30 = r1
            r1 = r120
            r0.primary20 = r1
            r1 = r122
            r0.primary10 = r1
            r1 = r124
            r0.primary0 = r1
            r1 = r126
            r0.secondary100 = r1
            r1 = r128
            r0.secondary99 = r1
            r1 = r130
            r0.secondary95 = r1
            r1 = r132
            r0.secondary90 = r1
            r1 = r134
            r0.secondary80 = r1
            r1 = r136
            r0.secondary70 = r1
            r1 = r138
            r0.secondary60 = r1
            r1 = r140
            r0.secondary50 = r1
            r1 = r142
            r0.secondary40 = r1
            r1 = r144
            r0.secondary30 = r1
            r1 = r146
            r0.secondary20 = r1
            r1 = r148
            r0.secondary10 = r1
            r1 = r150
            r0.secondary0 = r1
            r1 = r152
            r0.tertiary100 = r1
            r1 = r154
            r0.tertiary99 = r1
            r1 = r156
            r0.tertiary95 = r1
            r1 = r158
            r0.tertiary90 = r1
            r1 = r160
            r0.tertiary80 = r1
            r1 = r162
            r0.tertiary70 = r1
            r1 = r164
            r0.tertiary60 = r1
            r1 = r166
            r0.tertiary50 = r1
            r1 = r168
            r0.tertiary40 = r1
            r1 = r170
            r0.tertiary30 = r1
            r1 = r172
            r0.tertiary20 = r1
            r1 = r174
            r0.tertiary10 = r1
            r1 = r176
            r0.tertiary0 = r1
            return
    }

    public /* synthetic */ TonalPalette(long r1, long r3, long r5, long r7, long r9, long r11, long r13, long r15, long r17, long r19, long r21, long r23, long r25, long r27, long r29, long r31, long r33, long r35, long r37, long r39, long r41, long r43, long r45, long r47, long r49, long r51, long r53, long r55, long r57, long r59, long r61, long r63, long r65, long r67, long r69, long r71, long r73, long r75, long r77, long r79, long r81, long r83, long r85, long r87, long r89, long r91, long r93, long r95, long r97, long r99, long r101, long r103, long r105, long r107, long r109, long r111, long r113, long r115, long r117, long r119, long r121, long r123, long r125, long r127, long r129, long r131, long r133, long r135, long r137, long r139, long r141, long r143, long r145, long r147, long r149, long r151, long r153, long r155, long r157, long r159, long r161, long r163, long r165, long r167, long r169, long r171, long r173, kotlin.jvm.internal.DefaultConstructorMarker r175) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r37, r39, r41, r43, r45, r47, r49, r51, r53, r55, r57, r59, r61, r63, r65, r67, r69, r71, r73, r75, r77, r79, r81, r83, r85, r87, r89, r91, r93, r95, r97, r99, r101, r103, r105, r107, r109, r111, r113, r115, r117, r119, r121, r123, r125, r127, r129, r131, r133, r135, r137, r139, r141, r143, r145, r147, r149, r151, r153, r155, r157, r159, r161, r163, r165, r167, r169, r171, r173)
            return
    }

    /* renamed from: getNeutral0-0d7_KjU  reason: not valid java name */
    public final long m2433getNeutral00d7_KjU() {
            r2 = this;
            long r0 = r2.neutral0
            return r0
    }

    /* renamed from: getNeutral10-0d7_KjU  reason: not valid java name */
    public final long m2434getNeutral100d7_KjU() {
            r2 = this;
            long r0 = r2.neutral10
            return r0
    }

    /* renamed from: getNeutral100-0d7_KjU  reason: not valid java name */
    public final long m2435getNeutral1000d7_KjU() {
            r2 = this;
            long r0 = r2.neutral100
            return r0
    }

    /* renamed from: getNeutral12-0d7_KjU  reason: not valid java name */
    public final long m2436getNeutral120d7_KjU() {
            r2 = this;
            long r0 = r2.neutral12
            return r0
    }

    /* renamed from: getNeutral17-0d7_KjU  reason: not valid java name */
    public final long m2437getNeutral170d7_KjU() {
            r2 = this;
            long r0 = r2.neutral17
            return r0
    }

    /* renamed from: getNeutral20-0d7_KjU  reason: not valid java name */
    public final long m2438getNeutral200d7_KjU() {
            r2 = this;
            long r0 = r2.neutral20
            return r0
    }

    /* renamed from: getNeutral22-0d7_KjU  reason: not valid java name */
    public final long m2439getNeutral220d7_KjU() {
            r2 = this;
            long r0 = r2.neutral22
            return r0
    }

    /* renamed from: getNeutral24-0d7_KjU  reason: not valid java name */
    public final long m2440getNeutral240d7_KjU() {
            r2 = this;
            long r0 = r2.neutral24
            return r0
    }

    /* renamed from: getNeutral30-0d7_KjU  reason: not valid java name */
    public final long m2441getNeutral300d7_KjU() {
            r2 = this;
            long r0 = r2.neutral30
            return r0
    }

    /* renamed from: getNeutral4-0d7_KjU  reason: not valid java name */
    public final long m2442getNeutral40d7_KjU() {
            r2 = this;
            long r0 = r2.neutral4
            return r0
    }

    /* renamed from: getNeutral40-0d7_KjU  reason: not valid java name */
    public final long m2443getNeutral400d7_KjU() {
            r2 = this;
            long r0 = r2.neutral40
            return r0
    }

    /* renamed from: getNeutral50-0d7_KjU  reason: not valid java name */
    public final long m2444getNeutral500d7_KjU() {
            r2 = this;
            long r0 = r2.neutral50
            return r0
    }

    /* renamed from: getNeutral6-0d7_KjU  reason: not valid java name */
    public final long m2445getNeutral60d7_KjU() {
            r2 = this;
            long r0 = r2.neutral6
            return r0
    }

    /* renamed from: getNeutral60-0d7_KjU  reason: not valid java name */
    public final long m2446getNeutral600d7_KjU() {
            r2 = this;
            long r0 = r2.neutral60
            return r0
    }

    /* renamed from: getNeutral70-0d7_KjU  reason: not valid java name */
    public final long m2447getNeutral700d7_KjU() {
            r2 = this;
            long r0 = r2.neutral70
            return r0
    }

    /* renamed from: getNeutral80-0d7_KjU  reason: not valid java name */
    public final long m2448getNeutral800d7_KjU() {
            r2 = this;
            long r0 = r2.neutral80
            return r0
    }

    /* renamed from: getNeutral87-0d7_KjU  reason: not valid java name */
    public final long m2449getNeutral870d7_KjU() {
            r2 = this;
            long r0 = r2.neutral87
            return r0
    }

    /* renamed from: getNeutral90-0d7_KjU  reason: not valid java name */
    public final long m2450getNeutral900d7_KjU() {
            r2 = this;
            long r0 = r2.neutral90
            return r0
    }

    /* renamed from: getNeutral92-0d7_KjU  reason: not valid java name */
    public final long m2451getNeutral920d7_KjU() {
            r2 = this;
            long r0 = r2.neutral92
            return r0
    }

    /* renamed from: getNeutral94-0d7_KjU  reason: not valid java name */
    public final long m2452getNeutral940d7_KjU() {
            r2 = this;
            long r0 = r2.neutral94
            return r0
    }

    /* renamed from: getNeutral95-0d7_KjU  reason: not valid java name */
    public final long m2453getNeutral950d7_KjU() {
            r2 = this;
            long r0 = r2.neutral95
            return r0
    }

    /* renamed from: getNeutral96-0d7_KjU  reason: not valid java name */
    public final long m2454getNeutral960d7_KjU() {
            r2 = this;
            long r0 = r2.neutral96
            return r0
    }

    /* renamed from: getNeutral98-0d7_KjU  reason: not valid java name */
    public final long m2455getNeutral980d7_KjU() {
            r2 = this;
            long r0 = r2.neutral98
            return r0
    }

    /* renamed from: getNeutral99-0d7_KjU  reason: not valid java name */
    public final long m2456getNeutral990d7_KjU() {
            r2 = this;
            long r0 = r2.neutral99
            return r0
    }

    /* renamed from: getNeutralVariant0-0d7_KjU  reason: not valid java name */
    public final long m2457getNeutralVariant00d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant0
            return r0
    }

    /* renamed from: getNeutralVariant10-0d7_KjU  reason: not valid java name */
    public final long m2458getNeutralVariant100d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant10
            return r0
    }

    /* renamed from: getNeutralVariant100-0d7_KjU  reason: not valid java name */
    public final long m2459getNeutralVariant1000d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant100
            return r0
    }

    /* renamed from: getNeutralVariant12-0d7_KjU  reason: not valid java name */
    public final long m2460getNeutralVariant120d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant12
            return r0
    }

    /* renamed from: getNeutralVariant17-0d7_KjU  reason: not valid java name */
    public final long m2461getNeutralVariant170d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant17
            return r0
    }

    /* renamed from: getNeutralVariant20-0d7_KjU  reason: not valid java name */
    public final long m2462getNeutralVariant200d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant20
            return r0
    }

    /* renamed from: getNeutralVariant22-0d7_KjU  reason: not valid java name */
    public final long m2463getNeutralVariant220d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant22
            return r0
    }

    /* renamed from: getNeutralVariant24-0d7_KjU  reason: not valid java name */
    public final long m2464getNeutralVariant240d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant24
            return r0
    }

    /* renamed from: getNeutralVariant30-0d7_KjU  reason: not valid java name */
    public final long m2465getNeutralVariant300d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant30
            return r0
    }

    /* renamed from: getNeutralVariant4-0d7_KjU  reason: not valid java name */
    public final long m2466getNeutralVariant40d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant4
            return r0
    }

    /* renamed from: getNeutralVariant40-0d7_KjU  reason: not valid java name */
    public final long m2467getNeutralVariant400d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant40
            return r0
    }

    /* renamed from: getNeutralVariant50-0d7_KjU  reason: not valid java name */
    public final long m2468getNeutralVariant500d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant50
            return r0
    }

    /* renamed from: getNeutralVariant6-0d7_KjU  reason: not valid java name */
    public final long m2469getNeutralVariant60d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant6
            return r0
    }

    /* renamed from: getNeutralVariant60-0d7_KjU  reason: not valid java name */
    public final long m2470getNeutralVariant600d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant60
            return r0
    }

    /* renamed from: getNeutralVariant70-0d7_KjU  reason: not valid java name */
    public final long m2471getNeutralVariant700d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant70
            return r0
    }

    /* renamed from: getNeutralVariant80-0d7_KjU  reason: not valid java name */
    public final long m2472getNeutralVariant800d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant80
            return r0
    }

    /* renamed from: getNeutralVariant87-0d7_KjU  reason: not valid java name */
    public final long m2473getNeutralVariant870d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant87
            return r0
    }

    /* renamed from: getNeutralVariant90-0d7_KjU  reason: not valid java name */
    public final long m2474getNeutralVariant900d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant90
            return r0
    }

    /* renamed from: getNeutralVariant92-0d7_KjU  reason: not valid java name */
    public final long m2475getNeutralVariant920d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant92
            return r0
    }

    /* renamed from: getNeutralVariant94-0d7_KjU  reason: not valid java name */
    public final long m2476getNeutralVariant940d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant94
            return r0
    }

    /* renamed from: getNeutralVariant95-0d7_KjU  reason: not valid java name */
    public final long m2477getNeutralVariant950d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant95
            return r0
    }

    /* renamed from: getNeutralVariant96-0d7_KjU  reason: not valid java name */
    public final long m2478getNeutralVariant960d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant96
            return r0
    }

    /* renamed from: getNeutralVariant98-0d7_KjU  reason: not valid java name */
    public final long m2479getNeutralVariant980d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant98
            return r0
    }

    /* renamed from: getNeutralVariant99-0d7_KjU  reason: not valid java name */
    public final long m2480getNeutralVariant990d7_KjU() {
            r2 = this;
            long r0 = r2.neutralVariant99
            return r0
    }

    /* renamed from: getPrimary0-0d7_KjU  reason: not valid java name */
    public final long m2481getPrimary00d7_KjU() {
            r2 = this;
            long r0 = r2.primary0
            return r0
    }

    /* renamed from: getPrimary10-0d7_KjU  reason: not valid java name */
    public final long m2482getPrimary100d7_KjU() {
            r2 = this;
            long r0 = r2.primary10
            return r0
    }

    /* renamed from: getPrimary100-0d7_KjU  reason: not valid java name */
    public final long m2483getPrimary1000d7_KjU() {
            r2 = this;
            long r0 = r2.primary100
            return r0
    }

    /* renamed from: getPrimary20-0d7_KjU  reason: not valid java name */
    public final long m2484getPrimary200d7_KjU() {
            r2 = this;
            long r0 = r2.primary20
            return r0
    }

    /* renamed from: getPrimary30-0d7_KjU  reason: not valid java name */
    public final long m2485getPrimary300d7_KjU() {
            r2 = this;
            long r0 = r2.primary30
            return r0
    }

    /* renamed from: getPrimary40-0d7_KjU  reason: not valid java name */
    public final long m2486getPrimary400d7_KjU() {
            r2 = this;
            long r0 = r2.primary40
            return r0
    }

    /* renamed from: getPrimary50-0d7_KjU  reason: not valid java name */
    public final long m2487getPrimary500d7_KjU() {
            r2 = this;
            long r0 = r2.primary50
            return r0
    }

    /* renamed from: getPrimary60-0d7_KjU  reason: not valid java name */
    public final long m2488getPrimary600d7_KjU() {
            r2 = this;
            long r0 = r2.primary60
            return r0
    }

    /* renamed from: getPrimary70-0d7_KjU  reason: not valid java name */
    public final long m2489getPrimary700d7_KjU() {
            r2 = this;
            long r0 = r2.primary70
            return r0
    }

    /* renamed from: getPrimary80-0d7_KjU  reason: not valid java name */
    public final long m2490getPrimary800d7_KjU() {
            r2 = this;
            long r0 = r2.primary80
            return r0
    }

    /* renamed from: getPrimary90-0d7_KjU  reason: not valid java name */
    public final long m2491getPrimary900d7_KjU() {
            r2 = this;
            long r0 = r2.primary90
            return r0
    }

    /* renamed from: getPrimary95-0d7_KjU  reason: not valid java name */
    public final long m2492getPrimary950d7_KjU() {
            r2 = this;
            long r0 = r2.primary95
            return r0
    }

    /* renamed from: getPrimary99-0d7_KjU  reason: not valid java name */
    public final long m2493getPrimary990d7_KjU() {
            r2 = this;
            long r0 = r2.primary99
            return r0
    }

    /* renamed from: getSecondary0-0d7_KjU  reason: not valid java name */
    public final long m2494getSecondary00d7_KjU() {
            r2 = this;
            long r0 = r2.secondary0
            return r0
    }

    /* renamed from: getSecondary10-0d7_KjU  reason: not valid java name */
    public final long m2495getSecondary100d7_KjU() {
            r2 = this;
            long r0 = r2.secondary10
            return r0
    }

    /* renamed from: getSecondary100-0d7_KjU  reason: not valid java name */
    public final long m2496getSecondary1000d7_KjU() {
            r2 = this;
            long r0 = r2.secondary100
            return r0
    }

    /* renamed from: getSecondary20-0d7_KjU  reason: not valid java name */
    public final long m2497getSecondary200d7_KjU() {
            r2 = this;
            long r0 = r2.secondary20
            return r0
    }

    /* renamed from: getSecondary30-0d7_KjU  reason: not valid java name */
    public final long m2498getSecondary300d7_KjU() {
            r2 = this;
            long r0 = r2.secondary30
            return r0
    }

    /* renamed from: getSecondary40-0d7_KjU  reason: not valid java name */
    public final long m2499getSecondary400d7_KjU() {
            r2 = this;
            long r0 = r2.secondary40
            return r0
    }

    /* renamed from: getSecondary50-0d7_KjU  reason: not valid java name */
    public final long m2500getSecondary500d7_KjU() {
            r2 = this;
            long r0 = r2.secondary50
            return r0
    }

    /* renamed from: getSecondary60-0d7_KjU  reason: not valid java name */
    public final long m2501getSecondary600d7_KjU() {
            r2 = this;
            long r0 = r2.secondary60
            return r0
    }

    /* renamed from: getSecondary70-0d7_KjU  reason: not valid java name */
    public final long m2502getSecondary700d7_KjU() {
            r2 = this;
            long r0 = r2.secondary70
            return r0
    }

    /* renamed from: getSecondary80-0d7_KjU  reason: not valid java name */
    public final long m2503getSecondary800d7_KjU() {
            r2 = this;
            long r0 = r2.secondary80
            return r0
    }

    /* renamed from: getSecondary90-0d7_KjU  reason: not valid java name */
    public final long m2504getSecondary900d7_KjU() {
            r2 = this;
            long r0 = r2.secondary90
            return r0
    }

    /* renamed from: getSecondary95-0d7_KjU  reason: not valid java name */
    public final long m2505getSecondary950d7_KjU() {
            r2 = this;
            long r0 = r2.secondary95
            return r0
    }

    /* renamed from: getSecondary99-0d7_KjU  reason: not valid java name */
    public final long m2506getSecondary990d7_KjU() {
            r2 = this;
            long r0 = r2.secondary99
            return r0
    }

    /* renamed from: getTertiary0-0d7_KjU  reason: not valid java name */
    public final long m2507getTertiary00d7_KjU() {
            r2 = this;
            long r0 = r2.tertiary0
            return r0
    }

    /* renamed from: getTertiary10-0d7_KjU  reason: not valid java name */
    public final long m2508getTertiary100d7_KjU() {
            r2 = this;
            long r0 = r2.tertiary10
            return r0
    }

    /* renamed from: getTertiary100-0d7_KjU  reason: not valid java name */
    public final long m2509getTertiary1000d7_KjU() {
            r2 = this;
            long r0 = r2.tertiary100
            return r0
    }

    /* renamed from: getTertiary20-0d7_KjU  reason: not valid java name */
    public final long m2510getTertiary200d7_KjU() {
            r2 = this;
            long r0 = r2.tertiary20
            return r0
    }

    /* renamed from: getTertiary30-0d7_KjU  reason: not valid java name */
    public final long m2511getTertiary300d7_KjU() {
            r2 = this;
            long r0 = r2.tertiary30
            return r0
    }

    /* renamed from: getTertiary40-0d7_KjU  reason: not valid java name */
    public final long m2512getTertiary400d7_KjU() {
            r2 = this;
            long r0 = r2.tertiary40
            return r0
    }

    /* renamed from: getTertiary50-0d7_KjU  reason: not valid java name */
    public final long m2513getTertiary500d7_KjU() {
            r2 = this;
            long r0 = r2.tertiary50
            return r0
    }

    /* renamed from: getTertiary60-0d7_KjU  reason: not valid java name */
    public final long m2514getTertiary600d7_KjU() {
            r2 = this;
            long r0 = r2.tertiary60
            return r0
    }

    /* renamed from: getTertiary70-0d7_KjU  reason: not valid java name */
    public final long m2515getTertiary700d7_KjU() {
            r2 = this;
            long r0 = r2.tertiary70
            return r0
    }

    /* renamed from: getTertiary80-0d7_KjU  reason: not valid java name */
    public final long m2516getTertiary800d7_KjU() {
            r2 = this;
            long r0 = r2.tertiary80
            return r0
    }

    /* renamed from: getTertiary90-0d7_KjU  reason: not valid java name */
    public final long m2517getTertiary900d7_KjU() {
            r2 = this;
            long r0 = r2.tertiary90
            return r0
    }

    /* renamed from: getTertiary95-0d7_KjU  reason: not valid java name */
    public final long m2518getTertiary950d7_KjU() {
            r2 = this;
            long r0 = r2.tertiary95
            return r0
    }

    /* renamed from: getTertiary99-0d7_KjU  reason: not valid java name */
    public final long m2519getTertiary990d7_KjU() {
            r2 = this;
            long r0 = r2.tertiary99
            return r0
    }
}
