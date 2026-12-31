package androidx.compose.ui.platform;
/* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
@kotlin.Metadata(d1 = {"\u0000è\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 ú\u00012\u00020\u0001:\u0010ø\u0001ù\u0001ú\u0001û\u0001ü\u0001ý\u0001þ\u0001ÿ\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J*\u0010p\u001a\u00020!2\u0006\u0010q\u001a\u00020\u00122\u0006\u0010r\u001a\u00020*2\u0006\u0010s\u001a\u00020\u00062\b\u0010t\u001a\u0004\u0018\u00010uH\u0002J\u0010\u0010v\u001a\u00020w2\u0006\u0010x\u001a\u00020%H\u0002J\u0010\u0010y\u001a\u00020!H\u0080@¢\u0006\u0004\bz\u0010{J;\u0010|\u001a\u00020\u00142\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010}\u001a\u00020\u00142\u0006\u0010~\u001a\u00020\u00122\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0002ø\u0001\u0000¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J-\u0010|\u001a\u00020\u00142\u0006\u0010}\u001a\u00020\u00142\u0006\u0010~\u001a\u00020\u00122\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0000ø\u0001\u0000¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\t\u0010\u0085\u0001\u001a\u00020!H\u0002J\u0011\u0010\u0086\u0001\u001a\u00020\u00142\u0006\u0010q\u001a\u00020\u0012H\u0002J\u001a\u0010\u0087\u0001\u001a\u00020N2\u0006\u0010q\u001a\u00020\u00122\u0007\u0010\u0088\u0001\u001a\u00020\u0012H\u0003J\u0013\u0010\u0089\u0001\u001a\u0004\u0018\u00010*2\u0006\u0010q\u001a\u00020\u0012H\u0002J\u0014\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010x\u001a\u00030\u008b\u0001H\u0002JC\u0010\u008c\u0001\u001a\u00020N2\u0006\u0010q\u001a\u00020\u00122\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0003\u0010\u0091\u0001J\u0019\u0010\u0092\u0001\u001a\u00020\u00142\b\u0010\u0093\u0001\u001a\u00030\u0094\u0001H\u0000¢\u0006\u0003\b\u0095\u0001JF\u0010\u0096\u0001\u001a\u00020!2\b\u0010\u0097\u0001\u001a\u00030\u008b\u00012\u001b\u0010\u0098\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u008b\u00010\u0099\u0001j\n\u0012\u0005\u0012\u00030\u008b\u0001`\u009a\u00012\u0014\u0010\u009b\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008b\u00010,0WH\u0002J\u0014\u0010\u009c\u0001\u001a\u00030\u009d\u00012\b\u0010\u009e\u0001\u001a\u00030\u009f\u0001H\u0016J\u0012\u0010 \u0001\u001a\u00020\u00122\u0007\u0010x\u001a\u00030\u008b\u0001H\u0002J\u0012\u0010¡\u0001\u001a\u00020\u00122\u0007\u0010x\u001a\u00030\u008b\u0001H\u0002J\u0012\u0010¢\u0001\u001a\u00020\u00142\u0007\u0010x\u001a\u00030\u008b\u0001H\u0002J\u0014\u0010£\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010x\u001a\u00030\u008b\u0001H\u0002J\u0015\u0010¤\u0001\u001a\u0005\u0018\u00010¥\u00012\u0007\u0010x\u001a\u00030\u008b\u0001H\u0002J\u0016\u0010¦\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010x\u001a\u0005\u0018\u00010\u008b\u0001H\u0002J \u0010§\u0001\u001a\u0005\u0018\u00010¨\u00012\t\u0010x\u001a\u0005\u0018\u00010\u008b\u00012\u0007\u0010©\u0001\u001a\u00020\u0012H\u0002J#\u0010ª\u0001\u001a\u00020\u00122\b\u0010«\u0001\u001a\u00030¬\u00012\b\u0010\u00ad\u0001\u001a\u00030¬\u0001H\u0001¢\u0006\u0003\b®\u0001J\u0011\u0010¯\u0001\u001a\u00020\u00142\u0006\u0010q\u001a\u00020\u0012H\u0002J\u0012\u0010°\u0001\u001a\u00020\u00142\u0007\u0010x\u001a\u00030\u008b\u0001H\u0002J\u0012\u0010±\u0001\u001a\u00020\u00142\u0007\u0010x\u001a\u00030\u008b\u0001H\u0002J\u0012\u0010²\u0001\u001a\u00020!2\u0007\u0010³\u0001\u001a\u00020iH\u0002J\u0018\u0010´\u0001\u001a\u00020!2\u0007\u0010³\u0001\u001a\u00020iH\u0000¢\u0006\u0003\bµ\u0001J\u000f\u0010¶\u0001\u001a\u00020!H\u0000¢\u0006\u0003\b·\u0001J$\u0010¸\u0001\u001a\u00020\u00142\u0006\u0010q\u001a\u00020\u00122\u0007\u0010¹\u0001\u001a\u00020\u00122\b\u0010t\u001a\u0004\u0018\u00010uH\u0002J#\u0010º\u0001\u001a\u00020!2\u0006\u0010q\u001a\u00020\u00122\u0006\u0010r\u001a\u00020*2\b\u0010»\u0001\u001a\u00030\u008b\u0001H\u0002J!\u0010¼\u0001\u001a\u00020\u00142\u0007\u0010½\u0001\u001a\u00020\u00122\r\u0010¾\u0001\u001a\b\u0012\u0004\u0012\u00020b0/H\u0002J\u0011\u0010¿\u0001\u001a\u00020\u00142\u0006\u0010q\u001a\u00020\u0012H\u0002J\u0012\u0010À\u0001\u001a\u00020!2\u0007\u0010Á\u0001\u001a\u00020bH\u0002J'\u0010Â\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u008b\u00010Ã\u0001j\n\u0012\u0005\u0012\u00030\u008b\u0001`Ä\u00012\u0007\u0010Å\u0001\u001a\u00020\u0014H\u0082\bJ\u0012\u0010Æ\u0001\u001a\u00020\u00122\u0007\u0010½\u0001\u001a\u00020\u0012H\u0002J\u001c\u0010Ç\u0001\u001a\u00020!2\b\u0010È\u0001\u001a\u00030\u008b\u00012\u0007\u0010É\u0001\u001a\u00020]H\u0002J\u0012\u0010Ê\u0001\u001a\u00020\u00142\u0007\u0010\u0093\u0001\u001a\u00020NH\u0002J@\u0010Ë\u0001\u001a\u00020\u00142\u0006\u0010q\u001a\u00020\u00122\u0007\u0010\u0088\u0001\u001a\u00020\u00122\u000b\b\u0002\u0010Ì\u0001\u001a\u0004\u0018\u00010\u00122\u0011\b\u0002\u0010Í\u0001\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010/H\u0002¢\u0006\u0003\u0010Î\u0001J&\u0010Ï\u0001\u001a\u00020!2\u0007\u0010Ð\u0001\u001a\u00020\u00122\u0007\u0010Ì\u0001\u001a\u00020\u00122\t\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010Ò\u0001\u001a\u00020!2\u0007\u0010Ð\u0001\u001a\u00020\u0012H\u0002J\u0018\u0010Ó\u0001\u001a\u00020!2\r\u0010Ô\u0001\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002J\u001b\u0010Õ\u0001\u001a\u00020!2\u0007\u0010³\u0001\u001a\u00020i2\u0007\u0010Ö\u0001\u001a\u00020UH\u0002J\u0012\u0010×\u0001\u001a\u00020!2\u0007\u0010³\u0001\u001a\u00020iH\u0002J-\u0010Ø\u0001\u001a\u00020\u00142\u0007\u0010x\u001a\u00030\u008b\u00012\u0007\u0010Ù\u0001\u001a\u00020\u00122\u0007\u0010Ú\u0001\u001a\u00020\u00122\u0007\u0010Û\u0001\u001a\u00020\u0014H\u0002J\u001a\u0010Ü\u0001\u001a\u00020!2\u0007\u0010x\u001a\u00030\u008b\u00012\u0006\u0010r\u001a\u00020*H\u0002J\u001a\u0010Ý\u0001\u001a\u00020!2\u0007\u0010x\u001a\u00030\u008b\u00012\u0006\u0010r\u001a\u00020*H\u0002J\u001a\u0010Þ\u0001\u001a\u00020!2\u0007\u0010x\u001a\u00030\u008b\u00012\u0006\u0010r\u001a\u00020*H\u0002J\u001a\u0010ß\u0001\u001a\u00020!2\u0007\u0010x\u001a\u00030\u008b\u00012\u0006\u0010r\u001a\u00020*H\u0002J\t\u0010à\u0001\u001a\u00020!H\u0002JN\u0010á\u0001\u001a\t\u0012\u0005\u0012\u00030\u008b\u00010,2\u0007\u0010Å\u0001\u001a\u00020\u00142\u001b\u0010â\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u008b\u00010\u0099\u0001j\n\u0012\u0005\u0012\u00030\u008b\u0001`\u009a\u00012\u0016\b\u0002\u0010ã\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008b\u00010,0WH\u0002J)\u0010ä\u0001\u001a\t\u0012\u0005\u0012\u00030\u008b\u00010,2\u0007\u0010Å\u0001\u001a\u00020\u00142\u000e\u0010å\u0001\u001a\t\u0012\u0005\u0012\u00030\u008b\u00010,H\u0002J\"\u0010æ\u0001\u001a\u0005\u0018\u00010ç\u00012\n\u0010è\u0001\u001a\u0005\u0018\u00010\u008b\u00012\b\u0010é\u0001\u001a\u00030ê\u0001H\u0002J-\u0010ë\u0001\u001a\u00020\u00142\u0007\u0010x\u001a\u00030\u008b\u00012\u0007\u0010©\u0001\u001a\u00020\u00122\u0007\u0010ì\u0001\u001a\u00020\u00142\u0007\u0010í\u0001\u001a\u00020\u0014H\u0002J4\u0010î\u0001\u001a\u0005\u0018\u0001Hï\u0001\"\t\b\u0000\u0010ï\u0001*\u00020\u001e2\n\u0010\u0090\u0001\u001a\u0005\u0018\u0001Hï\u00012\t\b\u0001\u0010ð\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0003\u0010ñ\u0001J\u0011\u0010ò\u0001\u001a\u00020!2\u0006\u0010q\u001a\u00020\u0012H\u0002J\t\u0010ó\u0001\u001a\u00020!H\u0002J\u0011\u0010ô\u0001\u001a\u0005\u0018\u00010¥\u0001*\u00030õ\u0001H\u0002J\u0011\u0010ö\u0001\u001a\u0005\u0018\u00010÷\u0001*\u00030¥\u0001H\u0002R\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014@@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$8BX\u0082\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R2\u0010+\u001a&\u0012\f\u0012\n .*\u0004\u0018\u00010-0- .*\u0012\u0012\f\u0012\n .*\u0004\u0018\u00010-0-\u0018\u00010/0,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R$\u00105\u001a\u00020\u00128\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010<\u001a\u00020=X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010B\u001a\u00020=X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010?\"\u0004\bD\u0010AR\u0014\u0010E\u001a\u00020\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\u0017R\u0014\u0010G\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010\u0017R\u001a\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0I0\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010J\u001a\u00060KR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R0\u0010L\u001a\u000e\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020\u00140M8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bO\u00107\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u000e\u0010T\u001a\u00020UX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010V\u001a\b\u0012\u0004\u0012\u00020X0WX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010Y\u001a\u0004\u0018\u00010ZX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010[\u001a\b\u0012\u0004\u0012\u00020X0WX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\\\u001a\b\u0012\u0004\u0012\u00020]0WX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020]X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010_\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010`R\u001a\u0010a\u001a\u000e\u0012\u0004\u0012\u00020b\u0012\u0004\u0012\u00020!0MX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010c\u001a\b\u0012\u0004\u0012\u00020b0,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010g\u001a\b\u0012\u0004\u0012\u00020i0hX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020kX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020mX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bn\u0010o\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0080\u0002"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat;", "Landroidx/core/view/AccessibilityDelegateCompat;", "view", "Landroidx/compose/ui/platform/AndroidComposeView;", "(Landroidx/compose/ui/platform/AndroidComposeView;)V", "ExtraDataTestTraversalAfterVal", "", "getExtraDataTestTraversalAfterVal$ui_release", "()Ljava/lang/String;", "ExtraDataTestTraversalBeforeVal", "getExtraDataTestTraversalBeforeVal$ui_release", "SendRecurringAccessibilityEventsIntervalMillis", "", "getSendRecurringAccessibilityEventsIntervalMillis$ui_release", "()J", "setSendRecurringAccessibilityEventsIntervalMillis$ui_release", "(J)V", "accessibilityCursorPosition", "", "value", "", "accessibilityForceEnabledForTesting", "getAccessibilityForceEnabledForTesting$ui_release", "()Z", "setAccessibilityForceEnabledForTesting$ui_release", "(Z)V", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "actionIdToLabel", "Landroidx/collection/SparseArrayCompat;", "", "boundsUpdateChannel", "Lkotlinx/coroutines/channels/Channel;", "", "checkingForSemanticsChanges", "currentSemanticsNodes", "Landroidx/collection/IntObjectMap;", "Landroidx/compose/ui/platform/SemanticsNodeWithAdjustedBounds;", "getCurrentSemanticsNodes", "()Landroidx/collection/IntObjectMap;", "currentSemanticsNodesInvalidated", "currentlyFocusedANI", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "enabledServices", "", "Landroid/accessibilityservice/AccessibilityServiceInfo;", "kotlin.jvm.PlatformType", "", "enabledStateListener", "Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;", "focusedVirtualViewId", "handler", "Landroid/os/Handler;", "hoveredVirtualViewId", "getHoveredVirtualViewId$ui_release$annotations", "()V", "getHoveredVirtualViewId$ui_release", "()I", "setHoveredVirtualViewId$ui_release", "(I)V", "idToAfterMap", "Landroidx/collection/MutableIntIntMap;", "getIdToAfterMap$ui_release", "()Landroidx/collection/MutableIntIntMap;", "setIdToAfterMap$ui_release", "(Landroidx/collection/MutableIntIntMap;)V", "idToBeforeMap", "getIdToBeforeMap$ui_release", "setIdToBeforeMap$ui_release", "isEnabled", "isEnabled$ui_release", "isTouchExplorationEnabled", "labelToActionId", "Landroidx/collection/MutableObjectIntMap;", "nodeProvider", "Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$ComposeAccessibilityNodeProvider;", "onSendAccessibilityEvent", "Lkotlin/Function1;", "Landroid/view/accessibility/AccessibilityEvent;", "getOnSendAccessibilityEvent$ui_release$annotations", "getOnSendAccessibilityEvent$ui_release", "()Lkotlin/jvm/functions/Function1;", "setOnSendAccessibilityEvent$ui_release", "(Lkotlin/jvm/functions/Function1;)V", "paneDisplayed", "Landroidx/collection/MutableIntSet;", "pendingHorizontalScrollEvents", "Landroidx/collection/MutableIntObjectMap;", "Landroidx/compose/ui/semantics/ScrollAxisRange;", "pendingTextTraversedEvent", "Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$PendingTextTraversedEvent;", "pendingVerticalScrollEvents", "previousSemanticsNodes", "Landroidx/compose/ui/platform/SemanticsNodeCopy;", "previousSemanticsRoot", "previousTraversedNode", "Ljava/lang/Integer;", "scheduleScrollEventIfNeededLambda", "Landroidx/compose/ui/platform/ScrollObservationScope;", "scrollObservationScopes", "semanticsChangeChecker", "Ljava/lang/Runnable;", "sendingFocusAffectingEvent", "subtreeChangedLayoutNodes", "Landroidx/collection/ArraySet;", "Landroidx/compose/ui/node/LayoutNode;", "touchExplorationStateListener", "Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;", "urlSpanCache", "Landroidx/compose/ui/text/platform/URLSpanCache;", "getView", "()Landroidx/compose/ui/platform/AndroidComposeView;", "addExtraDataToAccessibilityNodeInfoHelper", "virtualViewId", "info", "extraDataKey", "arguments", "Landroid/os/Bundle;", "boundsInScreen", "Landroid/graphics/Rect;", "node", "boundsUpdatesEventLoop", "boundsUpdatesEventLoop$ui_release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "canScroll", "vertical", "direction", "position", "Landroidx/compose/ui/geometry/Offset;", "canScroll-moWRBKg", "(Landroidx/collection/IntObjectMap;ZIJ)Z", "canScroll-0AR0LA0$ui_release", "(ZIJ)Z", "checkForSemanticsChanges", "clearAccessibilityFocus", "createEvent", "eventType", "createNodeInfo", "createStateDescriptionForTextField", "Landroidx/compose/ui/semantics/SemanticsNode;", "createTextSelectionChangedEvent", "fromIndex", "toIndex", "itemCount", "text", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;", "dispatchHoverEvent", "event", "Landroid/view/MotionEvent;", "dispatchHoverEvent$ui_release", "geometryDepthFirstSearch", "currNode", "geometryList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "containerMapToChildren", "getAccessibilityNodeProvider", "Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat;", "host", "Landroid/view/View;", "getAccessibilitySelectionEnd", "getAccessibilitySelectionStart", "getInfoIsCheckable", "getInfoStateDescriptionOrNull", "getInfoText", "Landroidx/compose/ui/text/AnnotatedString;", "getIterableTextForAccessibility", "getIteratorForGranularity", "Landroidx/compose/ui/platform/AccessibilityIterators$TextSegmentIterator;", "granularity", "hitTestSemanticsAt", "x", "", "y", "hitTestSemanticsAt$ui_release", "isAccessibilityFocused", "isAccessibilitySelectionExtendable", "isScreenReaderFocusable", "notifySubtreeAccessibilityStateChangedIfNeeded", "layoutNode", "onLayoutChange", "onLayoutChange$ui_release", "onSemanticsChange", "onSemanticsChange$ui_release", "performActionHelper", "action", "populateAccessibilityNodeInfoProperties", "semanticsNode", "registerScrollingId", "id", "oldScrollObservationScopes", "requestAccessibilityFocus", "scheduleScrollEventIfNeeded", "scrollObservationScope", "semanticComparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "layoutIsRtl", "semanticsNodeIdToAccessibilityVirtualNodeId", "sendAccessibilitySemanticsStructureChangeEvents", "newNode", "oldNode", "sendEvent", "sendEventForVirtualView", "contentChangeType", "contentDescription", "(IILjava/lang/Integer;Ljava/util/List;)Z", "sendPaneChangeEvents", "semanticsNodeId", "title", "sendPendingTextTraversedAtGranularityEvent", "sendSemanticsPropertyChangeEvents", "newSemanticsNodes", "sendSubtreeChangeAccessibilityEvents", "subtreeChangedSemanticsNodesIds", "sendTypeViewScrolledAccessibilityEvent", "setAccessibilitySelection", "start", "end", "traversalMode", "setContentInvalid", "setIsCheckable", "setStateDescription", "setText", "setTraversalValues", "sortByGeometryGroupings", "parentListToSort", "containerChildrenMapping", "subtreeSortedByGeometryGrouping", "listToSort", "toScreenCoords", "Landroid/graphics/RectF;", "textNode", "bounds", "Landroidx/compose/ui/geometry/Rect;", "traverseAtGranularity", "forward", "extendSelection", "trimToSize", "T", "size", "(Ljava/lang/CharSequence;I)Ljava/lang/CharSequence;", "updateHoveredVirtualView", "updateSemanticsNodesCopyAndPanes", "getTextForTextField", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "toSpannableString", "Landroid/text/SpannableString;", "Api24Impl", "Api29Impl", "Companion", "ComposeAccessibilityNodeProvider", "LtrBoundsComparator", "PendingTextTraversedEvent", "RtlBoundsComparator", "TopBottomBoundsComparator", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidComposeViewAccessibilityDelegateCompat extends androidx.core.view.AccessibilityDelegateCompat {
    public static final int $stable = 0;
    private static final androidx.collection.IntList AccessibilityActionsResourceIds = null;
    public static final int AccessibilityCursorPositionUndefined = -1;
    public static final int AccessibilitySliderStepsCount = 20;
    public static final java.lang.String ClassName = "android.view.View";
    public static final androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.Companion Companion = null;
    public static final java.lang.String ExtraDataIdKey = "androidx.compose.ui.semantics.id";
    public static final java.lang.String ExtraDataTestTagKey = "androidx.compose.ui.semantics.testTag";
    public static final int InvalidId = Integer.MIN_VALUE;
    public static final java.lang.String LogTag = "AccessibilityDelegate";
    public static final int ParcelSafeTextLength = 100000;
    public static final java.lang.String TextClassName = "android.widget.TextView";
    public static final java.lang.String TextFieldClassName = "android.widget.EditText";
    public static final long TextTraversedEventTimeoutMillis = 1000;
    private final java.lang.String ExtraDataTestTraversalAfterVal;
    private final java.lang.String ExtraDataTestTraversalBeforeVal;
    private long SendRecurringAccessibilityEventsIntervalMillis;
    private int accessibilityCursorPosition;
    private boolean accessibilityForceEnabledForTesting;
    private final android.view.accessibility.AccessibilityManager accessibilityManager;
    private androidx.collection.SparseArrayCompat<androidx.collection.SparseArrayCompat<java.lang.CharSequence>> actionIdToLabel;
    private final kotlinx.coroutines.channels.Channel<kotlin.Unit> boundsUpdateChannel;
    private boolean checkingForSemanticsChanges;
    private androidx.collection.IntObjectMap<androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds> currentSemanticsNodes;
    private boolean currentSemanticsNodesInvalidated;
    private androidx.core.view.accessibility.AccessibilityNodeInfoCompat currentlyFocusedANI;
    private java.util.List<android.accessibilityservice.AccessibilityServiceInfo> enabledServices;
    private final android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener enabledStateListener;
    private int focusedVirtualViewId;
    private final android.os.Handler handler;
    private int hoveredVirtualViewId;
    private androidx.collection.MutableIntIntMap idToAfterMap;
    private androidx.collection.MutableIntIntMap idToBeforeMap;
    private androidx.collection.SparseArrayCompat<androidx.collection.MutableObjectIntMap<java.lang.CharSequence>> labelToActionId;
    private androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.ComposeAccessibilityNodeProvider nodeProvider;
    private kotlin.jvm.functions.Function1<? super android.view.accessibility.AccessibilityEvent, java.lang.Boolean> onSendAccessibilityEvent;
    private androidx.collection.MutableIntSet paneDisplayed;
    private final androidx.collection.MutableIntObjectMap<androidx.compose.ui.semantics.ScrollAxisRange> pendingHorizontalScrollEvents;
    private androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.PendingTextTraversedEvent pendingTextTraversedEvent;
    private final androidx.collection.MutableIntObjectMap<androidx.compose.ui.semantics.ScrollAxisRange> pendingVerticalScrollEvents;
    private androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.SemanticsNodeCopy> previousSemanticsNodes;
    private androidx.compose.ui.platform.SemanticsNodeCopy previousSemanticsRoot;
    private java.lang.Integer previousTraversedNode;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.platform.ScrollObservationScope, kotlin.Unit> scheduleScrollEventIfNeededLambda;
    private final java.util.List<androidx.compose.ui.platform.ScrollObservationScope> scrollObservationScopes;
    private final java.lang.Runnable semanticsChangeChecker;
    private boolean sendingFocusAffectingEvent;
    private final androidx.collection.ArraySet<androidx.compose.ui.node.LayoutNode> subtreeChangedLayoutNodes;
    private final android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateListener;
    private final androidx.compose.ui.text.platform.URLSpanCache urlSpanCache;
    private final androidx.compose.ui.platform.AndroidComposeView view;


    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$Api24Impl;", "", "()V", "addSetProgressAction", "", "info", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "semanticsNode", "Landroidx/compose/ui/semantics/SemanticsNode;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class Api24Impl {
        public static final androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.Api24Impl INSTANCE = null;

        static {
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$Api24Impl r0 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$Api24Impl
                r0.<init>()
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.Api24Impl.INSTANCE = r0
                return
        }

        private Api24Impl() {
                r0 = this;
                r0.<init>()
                return
        }

        @kotlin.jvm.JvmStatic
        public static final void addSetProgressAction(androidx.core.view.accessibility.AccessibilityNodeInfoCompat r2, androidx.compose.ui.semantics.SemanticsNode r3) {
                boolean r0 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$enabled(r3)
                if (r0 == 0) goto L29
                androidx.compose.ui.semantics.SemanticsConfiguration r3 = r3.getUnmergedConfig$ui_release()
                androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
                androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getSetProgress()
                java.lang.Object r3 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r3, r0)
                androidx.compose.ui.semantics.AccessibilityAction r3 = (androidx.compose.ui.semantics.AccessibilityAction) r3
                if (r3 == 0) goto L29
                androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r0 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat
                java.lang.String r3 = r3.getLabel()
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                r1 = 16908349(0x102003d, float:2.38774E-38)
                r0.<init>(r1, r3)
                r2.addAction(r0)
            L29:
                return
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$Api29Impl;", "", "()V", "addPageActions", "", "info", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "semanticsNode", "Landroidx/compose/ui/semantics/SemanticsNode;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class Api29Impl {
        public static final androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.Api29Impl INSTANCE = null;

        static {
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$Api29Impl r0 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$Api29Impl
                r0.<init>()
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.Api29Impl.INSTANCE = r0
                return
        }

        private Api29Impl() {
                r0 = this;
                r0.<init>()
                return
        }

        @kotlin.jvm.JvmStatic
        public static final void addPageActions(androidx.core.view.accessibility.AccessibilityNodeInfoCompat r3, androidx.compose.ui.semantics.SemanticsNode r4) {
                boolean r0 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$enabled(r4)
                if (r0 == 0) goto L92
                androidx.compose.ui.semantics.SemanticsConfiguration r0 = r4.getUnmergedConfig$ui_release()
                androidx.compose.ui.semantics.SemanticsActions r1 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
                androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getPageUp()
                java.lang.Object r0 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r0, r1)
                androidx.compose.ui.semantics.AccessibilityAction r0 = (androidx.compose.ui.semantics.AccessibilityAction) r0
                if (r0 == 0) goto L29
                androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r1 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat
                java.lang.String r0 = r0.getLabel()
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                r2 = 16908358(0x1020046, float:2.3877425E-38)
                r1.<init>(r2, r0)
                r3.addAction(r1)
            L29:
                androidx.compose.ui.semantics.SemanticsConfiguration r0 = r4.getUnmergedConfig$ui_release()
                androidx.compose.ui.semantics.SemanticsActions r1 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
                androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getPageDown()
                java.lang.Object r0 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r0, r1)
                androidx.compose.ui.semantics.AccessibilityAction r0 = (androidx.compose.ui.semantics.AccessibilityAction) r0
                if (r0 == 0) goto L4c
                androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r1 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat
                java.lang.String r0 = r0.getLabel()
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                r2 = 16908359(0x1020047, float:2.3877428E-38)
                r1.<init>(r2, r0)
                r3.addAction(r1)
            L4c:
                androidx.compose.ui.semantics.SemanticsConfiguration r0 = r4.getUnmergedConfig$ui_release()
                androidx.compose.ui.semantics.SemanticsActions r1 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
                androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getPageLeft()
                java.lang.Object r0 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r0, r1)
                androidx.compose.ui.semantics.AccessibilityAction r0 = (androidx.compose.ui.semantics.AccessibilityAction) r0
                if (r0 == 0) goto L6f
                androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r1 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat
                java.lang.String r0 = r0.getLabel()
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                r2 = 16908360(0x1020048, float:2.387743E-38)
                r1.<init>(r2, r0)
                r3.addAction(r1)
            L6f:
                androidx.compose.ui.semantics.SemanticsConfiguration r4 = r4.getUnmergedConfig$ui_release()
                androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
                androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getPageRight()
                java.lang.Object r4 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r4, r0)
                androidx.compose.ui.semantics.AccessibilityAction r4 = (androidx.compose.ui.semantics.AccessibilityAction) r4
                if (r4 == 0) goto L92
                androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r0 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat
                java.lang.String r4 = r4.getLabel()
                java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                r1 = 16908361(0x1020049, float:2.3877434E-38)
                r0.<init>(r1, r4)
                r3.addAction(r0)
            L92:
                return
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$Companion;", "", "()V", "AccessibilityActionsResourceIds", "Landroidx/collection/IntList;", "AccessibilityCursorPositionUndefined", "", "AccessibilitySliderStepsCount", "ClassName", "", "ExtraDataIdKey", "ExtraDataTestTagKey", "InvalidId", "LogTag", "ParcelSafeTextLength", "TextClassName", "TextFieldClassName", "TextTraversedEventTimeoutMillis", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016J\"\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$ComposeAccessibilityNodeProvider;", "Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat;", "(Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat;)V", "addExtraDataToAccessibilityNodeInfo", "", "virtualViewId", "", "info", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "extraDataKey", "", "arguments", "Landroid/os/Bundle;", "createAccessibilityNodeInfo", "findFocus", "focus", "performAction", "", "action", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class ComposeAccessibilityNodeProvider extends androidx.core.view.accessibility.AccessibilityNodeProviderCompat {
        final /* synthetic */ androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat this$0;

        public ComposeAccessibilityNodeProvider(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        public void addExtraDataToAccessibilityNodeInfo(int r2, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r3, java.lang.String r4, android.os.Bundle r5) {
                r1 = this;
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = r1.this$0
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.access$addExtraDataToAccessibilityNodeInfoHelper(r0, r2, r3, r4, r5)
                return
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        public androidx.core.view.accessibility.AccessibilityNodeInfoCompat createAccessibilityNodeInfo(int r4) {
                r3 = this;
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = r3.this$0
                androidx.core.view.accessibility.AccessibilityNodeInfoCompat r0 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.access$createNodeInfo(r0, r4)
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r1 = r3.this$0
                boolean r2 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.access$getSendingFocusAffectingEvent$p(r1)
                if (r2 == 0) goto L17
                int r2 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.access$getFocusedVirtualViewId$p(r1)
                if (r4 != r2) goto L17
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.access$setCurrentlyFocusedANI$p(r1, r0)
            L17:
                return r0
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        public androidx.core.view.accessibility.AccessibilityNodeInfoCompat findFocus(int r1) {
                r0 = this;
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r1 = r0.this$0
                int r1 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.access$getFocusedVirtualViewId$p(r1)
                androidx.core.view.accessibility.AccessibilityNodeInfoCompat r1 = r0.createAccessibilityNodeInfo(r1)
                return r1
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        public boolean performAction(int r2, int r3, android.os.Bundle r4) {
                r1 = this;
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = r1.this$0
                boolean r2 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.access$performActionHelper(r0, r2, r3, r4)
                return r2
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$LtrBoundsComparator;", "Ljava/util/Comparator;", "Landroidx/compose/ui/semantics/SemanticsNode;", "Lkotlin/Comparator;", "()V", "compare", "", "a", "b", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class LtrBoundsComparator implements java.util.Comparator<androidx.compose.ui.semantics.SemanticsNode> {
        public static final androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.LtrBoundsComparator INSTANCE = null;

        static {
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$LtrBoundsComparator r0 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$LtrBoundsComparator
                r0.<init>()
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.LtrBoundsComparator.INSTANCE = r0
                return
        }

        private LtrBoundsComparator() {
                r0 = this;
                r0.<init>()
                return
        }

        /* renamed from: compare  reason: avoid collision after fix types in other method */
        public int compare2(androidx.compose.ui.semantics.SemanticsNode r3, androidx.compose.ui.semantics.SemanticsNode r4) {
                r2 = this;
                androidx.compose.ui.geometry.Rect r3 = r3.getBoundsInWindow()
                androidx.compose.ui.geometry.Rect r4 = r4.getBoundsInWindow()
                float r0 = r3.getLeft()
                float r1 = r4.getLeft()
                int r0 = java.lang.Float.compare(r0, r1)
                if (r0 == 0) goto L17
                return r0
            L17:
                float r0 = r3.getTop()
                float r1 = r4.getTop()
                int r0 = java.lang.Float.compare(r0, r1)
                if (r0 == 0) goto L26
                return r0
            L26:
                float r0 = r3.getBottom()
                float r1 = r4.getBottom()
                int r0 = java.lang.Float.compare(r0, r1)
                if (r0 == 0) goto L35
                return r0
            L35:
                float r3 = r3.getRight()
                float r4 = r4.getRight()
                int r3 = java.lang.Float.compare(r3, r4)
                return r3
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(androidx.compose.ui.semantics.SemanticsNode r1, androidx.compose.ui.semantics.SemanticsNode r2) {
                r0 = this;
                androidx.compose.ui.semantics.SemanticsNode r1 = (androidx.compose.ui.semantics.SemanticsNode) r1
                androidx.compose.ui.semantics.SemanticsNode r2 = (androidx.compose.ui.semantics.SemanticsNode) r2
                int r1 = r0.compare2(r1, r2)
                return r1
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$PendingTextTraversedEvent;", "", "node", "Landroidx/compose/ui/semantics/SemanticsNode;", "action", "", "granularity", "fromIndex", "toIndex", "traverseTime", "", "(Landroidx/compose/ui/semantics/SemanticsNode;IIIIJ)V", "getAction", "()I", "getFromIndex", "getGranularity", "getNode", "()Landroidx/compose/ui/semantics/SemanticsNode;", "getToIndex", "getTraverseTime", "()J", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class PendingTextTraversedEvent {
        private final int action;
        private final int fromIndex;
        private final int granularity;
        private final androidx.compose.ui.semantics.SemanticsNode node;
        private final int toIndex;
        private final long traverseTime;

        public PendingTextTraversedEvent(androidx.compose.ui.semantics.SemanticsNode r1, int r2, int r3, int r4, int r5, long r6) {
                r0 = this;
                r0.<init>()
                r0.node = r1
                r0.action = r2
                r0.granularity = r3
                r0.fromIndex = r4
                r0.toIndex = r5
                r0.traverseTime = r6
                return
        }

        public final int getAction() {
                r1 = this;
                int r0 = r1.action
                return r0
        }

        public final int getFromIndex() {
                r1 = this;
                int r0 = r1.fromIndex
                return r0
        }

        public final int getGranularity() {
                r1 = this;
                int r0 = r1.granularity
                return r0
        }

        public final androidx.compose.ui.semantics.SemanticsNode getNode() {
                r1 = this;
                androidx.compose.ui.semantics.SemanticsNode r0 = r1.node
                return r0
        }

        public final int getToIndex() {
                r1 = this;
                int r0 = r1.toIndex
                return r0
        }

        public final long getTraverseTime() {
                r2 = this;
                long r0 = r2.traverseTime
                return r0
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$RtlBoundsComparator;", "Ljava/util/Comparator;", "Landroidx/compose/ui/semantics/SemanticsNode;", "Lkotlin/Comparator;", "()V", "compare", "", "a", "b", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class RtlBoundsComparator implements java.util.Comparator<androidx.compose.ui.semantics.SemanticsNode> {
        public static final androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.RtlBoundsComparator INSTANCE = null;

        static {
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$RtlBoundsComparator r0 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$RtlBoundsComparator
                r0.<init>()
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.RtlBoundsComparator.INSTANCE = r0
                return
        }

        private RtlBoundsComparator() {
                r0 = this;
                r0.<init>()
                return
        }

        /* renamed from: compare  reason: avoid collision after fix types in other method */
        public int compare2(androidx.compose.ui.semantics.SemanticsNode r3, androidx.compose.ui.semantics.SemanticsNode r4) {
                r2 = this;
                androidx.compose.ui.geometry.Rect r3 = r3.getBoundsInWindow()
                androidx.compose.ui.geometry.Rect r4 = r4.getBoundsInWindow()
                float r0 = r4.getRight()
                float r1 = r3.getRight()
                int r0 = java.lang.Float.compare(r0, r1)
                if (r0 == 0) goto L17
                return r0
            L17:
                float r0 = r3.getTop()
                float r1 = r4.getTop()
                int r0 = java.lang.Float.compare(r0, r1)
                if (r0 == 0) goto L26
                return r0
            L26:
                float r0 = r3.getBottom()
                float r1 = r4.getBottom()
                int r0 = java.lang.Float.compare(r0, r1)
                if (r0 == 0) goto L35
                return r0
            L35:
                float r4 = r4.getLeft()
                float r3 = r3.getLeft()
                int r3 = java.lang.Float.compare(r4, r3)
                return r3
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(androidx.compose.ui.semantics.SemanticsNode r1, androidx.compose.ui.semantics.SemanticsNode r2) {
                r0 = this;
                androidx.compose.ui.semantics.SemanticsNode r1 = (androidx.compose.ui.semantics.SemanticsNode) r1
                androidx.compose.ui.semantics.SemanticsNode r2 = (androidx.compose.ui.semantics.SemanticsNode) r2
                int r1 = r0.compare2(r1, r2)
                return r1
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÂ\u0002\u0018\u000026\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00020\u0001j\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002`\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0007J<\u0010\b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00022\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002H\u0016¨\u0006\f"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$TopBottomBoundsComparator;", "Ljava/util/Comparator;", "Lkotlin/Pair;", "Landroidx/compose/ui/geometry/Rect;", "", "Landroidx/compose/ui/semantics/SemanticsNode;", "Lkotlin/Comparator;", "()V", "compare", "", "a", "b", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class TopBottomBoundsComparator implements java.util.Comparator<kotlin.Pair<? extends androidx.compose.ui.geometry.Rect, ? extends java.util.List<androidx.compose.ui.semantics.SemanticsNode>>> {
        public static final androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.TopBottomBoundsComparator INSTANCE = null;

        static {
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$TopBottomBoundsComparator r0 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$TopBottomBoundsComparator
                r0.<init>()
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.TopBottomBoundsComparator.INSTANCE = r0
                return
        }

        private TopBottomBoundsComparator() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(kotlin.Pair<? extends androidx.compose.ui.geometry.Rect, ? extends java.util.List<androidx.compose.ui.semantics.SemanticsNode>> r1, kotlin.Pair<? extends androidx.compose.ui.geometry.Rect, ? extends java.util.List<androidx.compose.ui.semantics.SemanticsNode>> r2) {
                r0 = this;
                kotlin.Pair r1 = (kotlin.Pair) r1
                kotlin.Pair r2 = (kotlin.Pair) r2
                int r1 = r0.compare2(r1, r2)
                return r1
        }

        /* renamed from: compare  reason: avoid collision after fix types in other method */
        public int compare2(kotlin.Pair<androidx.compose.ui.geometry.Rect, ? extends java.util.List<androidx.compose.ui.semantics.SemanticsNode>> r3, kotlin.Pair<androidx.compose.ui.geometry.Rect, ? extends java.util.List<androidx.compose.ui.semantics.SemanticsNode>> r4) {
                r2 = this;
                java.lang.Object r0 = r3.getFirst()
                androidx.compose.ui.geometry.Rect r0 = (androidx.compose.ui.geometry.Rect) r0
                float r0 = r0.getTop()
                java.lang.Object r1 = r4.getFirst()
                androidx.compose.ui.geometry.Rect r1 = (androidx.compose.ui.geometry.Rect) r1
                float r1 = r1.getTop()
                int r0 = java.lang.Float.compare(r0, r1)
                if (r0 == 0) goto L1b
                return r0
            L1b:
                java.lang.Object r3 = r3.getFirst()
                androidx.compose.ui.geometry.Rect r3 = (androidx.compose.ui.geometry.Rect) r3
                float r3 = r3.getBottom()
                java.lang.Object r4 = r4.getFirst()
                androidx.compose.ui.geometry.Rect r4 = (androidx.compose.ui.geometry.Rect) r4
                float r4 = r4.getBottom()
                int r3 = java.lang.Float.compare(r3, r4)
                return r3
        }
    }

    /* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.state.ToggleableState[] r0 = androidx.compose.ui.state.ToggleableState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.state.ToggleableState r1 = androidx.compose.ui.state.ToggleableState.On     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.state.ToggleableState r1 = androidx.compose.ui.state.ToggleableState.Off     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.state.ToggleableState r1 = androidx.compose.ui.state.ToggleableState.Indeterminate     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* renamed from: $r8$lambda$Bjg8EVlp22_RmVyYwEP9YmwC-TM  reason: not valid java name */
    public static /* synthetic */ void m5505$r8$lambda$Bjg8EVlp22_RmVyYwEP9YmwCTM(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0, boolean r1) {
            touchExplorationStateListener$lambda$1(r0, r1)
            return
    }

    public static /* synthetic */ int $r8$lambda$Wgb_laXhUtWAhN2m_zjervsTGvY(kotlin.jvm.functions.Function2 r0, java.lang.Object r1, java.lang.Object r2) {
            int r0 = sortByGeometryGroupings$lambda$7(r0, r1, r2)
            return r0
    }

    /* renamed from: $r8$lambda$jwi4XcU60P00WX-z5TzcMCOc1u4  reason: not valid java name */
    public static /* synthetic */ void m5506$r8$lambda$jwi4XcU60P00WXz5TzcMCOc1u4(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0) {
            semanticsChangeChecker$lambda$49(r0)
            return
    }

    public static /* synthetic */ void $r8$lambda$z8GsJHrgsO9Qu7VKnO0pEHmsLYk(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0, boolean r1) {
            enabledStateListener$lambda$0(r0, r1)
            return
    }

    static {
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$Companion r0 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.Companion = r0
            r0 = 8
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.$stable = r0
            int r1 = androidx.compose.ui.R.id.accessibility_custom_action_0
            int r2 = androidx.compose.ui.R.id.accessibility_custom_action_1
            int r3 = androidx.compose.ui.R.id.accessibility_custom_action_2
            int r4 = androidx.compose.ui.R.id.accessibility_custom_action_3
            int r5 = androidx.compose.ui.R.id.accessibility_custom_action_4
            int r6 = androidx.compose.ui.R.id.accessibility_custom_action_5
            int r7 = androidx.compose.ui.R.id.accessibility_custom_action_6
            int r8 = androidx.compose.ui.R.id.accessibility_custom_action_7
            int r9 = androidx.compose.ui.R.id.accessibility_custom_action_8
            int r10 = androidx.compose.ui.R.id.accessibility_custom_action_9
            int r11 = androidx.compose.ui.R.id.accessibility_custom_action_10
            int r12 = androidx.compose.ui.R.id.accessibility_custom_action_11
            int r13 = androidx.compose.ui.R.id.accessibility_custom_action_12
            int r14 = androidx.compose.ui.R.id.accessibility_custom_action_13
            int r15 = androidx.compose.ui.R.id.accessibility_custom_action_14
            int r16 = androidx.compose.ui.R.id.accessibility_custom_action_15
            int r17 = androidx.compose.ui.R.id.accessibility_custom_action_16
            int r18 = androidx.compose.ui.R.id.accessibility_custom_action_17
            int r19 = androidx.compose.ui.R.id.accessibility_custom_action_18
            int r20 = androidx.compose.ui.R.id.accessibility_custom_action_19
            int r21 = androidx.compose.ui.R.id.accessibility_custom_action_20
            int r22 = androidx.compose.ui.R.id.accessibility_custom_action_21
            int r23 = androidx.compose.ui.R.id.accessibility_custom_action_22
            int r24 = androidx.compose.ui.R.id.accessibility_custom_action_23
            int r25 = androidx.compose.ui.R.id.accessibility_custom_action_24
            int r26 = androidx.compose.ui.R.id.accessibility_custom_action_25
            int r27 = androidx.compose.ui.R.id.accessibility_custom_action_26
            int r28 = androidx.compose.ui.R.id.accessibility_custom_action_27
            int r29 = androidx.compose.ui.R.id.accessibility_custom_action_28
            int r30 = androidx.compose.ui.R.id.accessibility_custom_action_29
            int r31 = androidx.compose.ui.R.id.accessibility_custom_action_30
            int r32 = androidx.compose.ui.R.id.accessibility_custom_action_31
            int[] r0 = new int[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32}
            androidx.collection.IntList r0 = androidx.collection.IntListKt.intListOf(r0)
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.AccessibilityActionsResourceIds = r0
            return
    }

    public AndroidComposeViewAccessibilityDelegateCompat(androidx.compose.ui.platform.AndroidComposeView r6) {
            r5 = this;
            r5.<init>()
            r5.view = r6
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r5.hoveredVirtualViewId = r0
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$onSendAccessibilityEvent$1 r1 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$onSendAccessibilityEvent$1
            r1.<init>(r5)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r5.onSendAccessibilityEvent = r1
            android.content.Context r1 = r6.getContext()
            java.lang.String r2 = "accessibility"
            java.lang.Object r1 = r1.getSystemService(r2)
            java.lang.String r2 = "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            android.view.accessibility.AccessibilityManager r1 = (android.view.accessibility.AccessibilityManager) r1
            r5.accessibilityManager = r1
            r2 = 100
            r5.SendRecurringAccessibilityEventsIntervalMillis = r2
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda1 r2 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda1
            r2.<init>(r5)
            r5.enabledStateListener = r2
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda2 r2 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda2
            r2.<init>(r5)
            r5.touchExplorationStateListener = r2
            r2 = -1
            java.util.List r1 = r1.getEnabledAccessibilityServiceList(r2)
            r5.enabledServices = r1
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            r1.<init>(r3)
            r5.handler = r1
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$ComposeAccessibilityNodeProvider r1 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$ComposeAccessibilityNodeProvider
            r1.<init>(r5)
            r5.nodeProvider = r1
            r5.focusedVirtualViewId = r0
            androidx.collection.MutableIntObjectMap r0 = new androidx.collection.MutableIntObjectMap
            r1 = 0
            r3 = 1
            r4 = 0
            r0.<init>(r1, r3, r4)
            r5.pendingHorizontalScrollEvents = r0
            androidx.collection.MutableIntObjectMap r0 = new androidx.collection.MutableIntObjectMap
            r0.<init>(r1, r3, r4)
            r5.pendingVerticalScrollEvents = r0
            androidx.collection.SparseArrayCompat r0 = new androidx.collection.SparseArrayCompat
            r0.<init>(r1, r3, r4)
            r5.actionIdToLabel = r0
            androidx.collection.SparseArrayCompat r0 = new androidx.collection.SparseArrayCompat
            r0.<init>(r1, r3, r4)
            r5.labelToActionId = r0
            r5.accessibilityCursorPosition = r2
            androidx.collection.ArraySet r0 = new androidx.collection.ArraySet
            r0.<init>(r1, r3, r4)
            r5.subtreeChangedLayoutNodes = r0
            r0 = 6
            kotlinx.coroutines.channels.Channel r0 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r3, r4, r4, r0, r4)
            r5.boundsUpdateChannel = r0
            r5.currentSemanticsNodesInvalidated = r3
            androidx.collection.IntObjectMap r0 = androidx.collection.IntObjectMapKt.intObjectMapOf()
            r5.currentSemanticsNodes = r0
            androidx.collection.MutableIntSet r0 = new androidx.collection.MutableIntSet
            r0.<init>(r1, r3, r4)
            r5.paneDisplayed = r0
            androidx.collection.MutableIntIntMap r0 = new androidx.collection.MutableIntIntMap
            r0.<init>(r1, r3, r4)
            r5.idToBeforeMap = r0
            androidx.collection.MutableIntIntMap r0 = new androidx.collection.MutableIntIntMap
            r0.<init>(r1, r3, r4)
            r5.idToAfterMap = r0
            java.lang.String r0 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL"
            r5.ExtraDataTestTraversalBeforeVal = r0
            java.lang.String r0 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL"
            r5.ExtraDataTestTraversalAfterVal = r0
            androidx.compose.ui.text.platform.URLSpanCache r0 = new androidx.compose.ui.text.platform.URLSpanCache
            r0.<init>()
            r5.urlSpanCache = r0
            androidx.collection.MutableIntObjectMap r0 = androidx.collection.IntObjectMapKt.mutableIntObjectMapOf()
            r5.previousSemanticsNodes = r0
            androidx.compose.ui.platform.SemanticsNodeCopy r0 = new androidx.compose.ui.platform.SemanticsNodeCopy
            androidx.compose.ui.semantics.SemanticsOwner r1 = r6.getSemanticsOwner()
            androidx.compose.ui.semantics.SemanticsNode r1 = r1.getUnmergedRootSemanticsNode()
            androidx.collection.IntObjectMap r2 = androidx.collection.IntObjectMapKt.intObjectMapOf()
            r0.<init>(r1, r2)
            r5.previousSemanticsRoot = r0
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$1 r0 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$1
            r0.<init>(r5)
            android.view.View$OnAttachStateChangeListener r0 = (android.view.View.OnAttachStateChangeListener) r0
            r6.addOnAttachStateChangeListener(r0)
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda3 r6 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda3
            r6.<init>(r5)
            r5.semanticsChangeChecker = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.List r6 = (java.util.List) r6
            r5.scrollObservationScopes = r6
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeededLambda$1 r6 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeededLambda$1
            r6.<init>(r5)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r5.scheduleScrollEventIfNeededLambda = r6
            return
    }

    public static final /* synthetic */ void access$addExtraDataToAccessibilityNodeInfoHelper(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0, int r1, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r2, java.lang.String r3, android.os.Bundle r4) {
            r0.addExtraDataToAccessibilityNodeInfoHelper(r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ android.graphics.Rect access$boundsInScreen(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0, androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r1) {
            android.graphics.Rect r0 = r0.boundsInScreen(r1)
            return r0
    }

    public static final /* synthetic */ androidx.core.view.accessibility.AccessibilityNodeInfoCompat access$createNodeInfo(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0, int r1) {
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat r0 = r0.createNodeInfo(r1)
            return r0
    }

    public static final /* synthetic */ android.view.accessibility.AccessibilityManager access$getAccessibilityManager$p(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0) {
            android.view.accessibility.AccessibilityManager r0 = r0.accessibilityManager
            return r0
    }

    public static final /* synthetic */ androidx.collection.IntObjectMap access$getCurrentSemanticsNodes(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0) {
            androidx.collection.IntObjectMap r0 = r0.getCurrentSemanticsNodes()
            return r0
    }

    public static final /* synthetic */ androidx.core.view.accessibility.AccessibilityNodeInfoCompat access$getCurrentlyFocusedANI$p(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0) {
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat r0 = r0.currentlyFocusedANI
            return r0
    }

    public static final /* synthetic */ android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener access$getEnabledStateListener$p(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0) {
            android.view.accessibility.AccessibilityManager$AccessibilityStateChangeListener r0 = r0.enabledStateListener
            return r0
    }

    public static final /* synthetic */ int access$getFocusedVirtualViewId$p(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0) {
            int r0 = r0.focusedVirtualViewId
            return r0
    }

    public static final /* synthetic */ android.os.Handler access$getHandler$p(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0) {
            android.os.Handler r0 = r0.handler
            return r0
    }

    public static final /* synthetic */ androidx.collection.MutableIntObjectMap access$getPendingHorizontalScrollEvents$p(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0) {
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.semantics.ScrollAxisRange> r0 = r0.pendingHorizontalScrollEvents
            return r0
    }

    public static final /* synthetic */ androidx.collection.MutableIntObjectMap access$getPendingVerticalScrollEvents$p(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0) {
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.semantics.ScrollAxisRange> r0 = r0.pendingVerticalScrollEvents
            return r0
    }

    public static final /* synthetic */ java.lang.Runnable access$getSemanticsChangeChecker$p(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0) {
            java.lang.Runnable r0 = r0.semanticsChangeChecker
            return r0
    }

    public static final /* synthetic */ boolean access$getSendingFocusAffectingEvent$p(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0) {
            boolean r0 = r0.sendingFocusAffectingEvent
            return r0
    }

    public static final /* synthetic */ android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener access$getTouchExplorationStateListener$p(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0) {
            android.view.accessibility.AccessibilityManager$TouchExplorationStateChangeListener r0 = r0.touchExplorationStateListener
            return r0
    }

    public static final /* synthetic */ void access$notifySubtreeAccessibilityStateChangedIfNeeded(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0, androidx.compose.ui.node.LayoutNode r1) {
            r0.notifySubtreeAccessibilityStateChangedIfNeeded(r1)
            return
    }

    public static final /* synthetic */ boolean access$performActionHelper(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0, int r1, int r2, android.os.Bundle r3) {
            boolean r0 = r0.performActionHelper(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ void access$scheduleScrollEventIfNeeded(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0, androidx.compose.ui.platform.ScrollObservationScope r1) {
            r0.scheduleScrollEventIfNeeded(r1)
            return
    }

    public static final /* synthetic */ int access$semanticsNodeIdToAccessibilityVirtualNodeId(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0, int r1) {
            int r0 = r0.semanticsNodeIdToAccessibilityVirtualNodeId(r1)
            return r0
    }

    public static final /* synthetic */ void access$setCurrentlyFocusedANI$p(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r1) {
            r0.currentlyFocusedANI = r1
            return
    }

    private final void addExtraDataToAccessibilityNodeInfoHelper(int r8, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r9, java.lang.String r10, android.os.Bundle r11) {
            r7 = this;
            androidx.collection.IntObjectMap r0 = r7.getCurrentSemanticsNodes()
            java.lang.Object r0 = r0.get(r8)
            androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r0 = (androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds) r0
            if (r0 == 0) goto L11e
            androidx.compose.ui.semantics.SemanticsNode r0 = r0.getSemanticsNode()
            if (r0 != 0) goto L14
            goto L11e
        L14:
            java.lang.String r1 = r7.getIterableTextForAccessibility(r0)
            java.lang.String r2 = r7.ExtraDataTestTraversalBeforeVal
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r2)
            r3 = -1
            if (r2 == 0) goto L32
            androidx.collection.MutableIntIntMap r11 = r7.idToBeforeMap
            int r8 = r11.getOrDefault(r8, r3)
            if (r8 == r3) goto L11e
            android.os.Bundle r9 = r9.getExtras()
            r9.putInt(r10, r8)
            goto L11e
        L32:
            java.lang.String r2 = r7.ExtraDataTestTraversalAfterVal
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r2)
            if (r2 == 0) goto L4b
            androidx.collection.MutableIntIntMap r11 = r7.idToAfterMap
            int r8 = r11.getOrDefault(r8, r3)
            if (r8 == r3) goto L11e
            android.os.Bundle r9 = r9.getExtras()
            r9.putInt(r10, r8)
            goto L11e
        L4b:
            androidx.compose.ui.semantics.SemanticsConfiguration r8 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r2 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getGetTextLayoutResult()
            boolean r8 = r8.contains(r2)
            if (r8 == 0) goto Ld5
            if (r11 == 0) goto Ld5
            java.lang.String r8 = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r8)
            if (r8 == 0) goto Ld5
            java.lang.String r8 = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX"
            int r8 = r11.getInt(r8, r3)
            java.lang.String r2 = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH"
            int r11 = r11.getInt(r2, r3)
            if (r11 <= 0) goto Lcd
            if (r8 < 0) goto Lcd
            if (r1 == 0) goto L7c
            int r1 = r1.length()
            goto L7f
        L7c:
            r1 = 2147483647(0x7fffffff, float:NaN)
        L7f:
            if (r8 < r1) goto L82
            goto Lcd
        L82:
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.text.TextLayoutResult r1 = androidx.compose.ui.platform.SemanticsUtils_androidKt.getTextLayoutResult(r1)
            if (r1 != 0) goto L8d
            return
        L8d:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r2 = (java.util.List) r2
            r3 = 0
            r4 = r3
        L96:
            if (r4 >= r11) goto Lbb
            int r5 = r8 + r4
            androidx.compose.ui.text.TextLayoutInput r6 = r1.getLayoutInput()
            androidx.compose.ui.text.AnnotatedString r6 = r6.getText()
            int r6 = r6.length()
            if (r5 < r6) goto Lad
            r5 = 0
            r2.add(r5)
            goto Lb8
        Lad:
            androidx.compose.ui.geometry.Rect r5 = r1.getBoundingBox(r5)
            android.graphics.RectF r5 = r7.toScreenCoords(r0, r5)
            r2.add(r5)
        Lb8:
            int r4 = r4 + 1
            goto L96
        Lbb:
            android.os.Bundle r8 = r9.getExtras()
            java.util.Collection r2 = (java.util.Collection) r2
            android.graphics.RectF[] r9 = new android.graphics.RectF[r3]
            java.lang.Object[] r9 = r2.toArray(r9)
            android.os.Parcelable[] r9 = (android.os.Parcelable[]) r9
            r8.putParcelableArray(r10, r9)
            goto L11e
        Lcd:
            java.lang.String r8 = "AccessibilityDelegate"
            java.lang.String r9 = "Invalid arguments for accessibility character locations"
            android.util.Log.e(r8, r9)
            return
        Ld5:
            androidx.compose.ui.semantics.SemanticsConfiguration r8 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getTestTag()
            boolean r8 = r8.contains(r1)
            if (r8 == 0) goto L10b
            if (r11 == 0) goto L10b
            java.lang.String r8 = "androidx.compose.ui.semantics.testTag"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r8)
            if (r8 == 0) goto L10b
            androidx.compose.ui.semantics.SemanticsConfiguration r8 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r11 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r11 = r11.getTestTag()
            java.lang.Object r8 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r8, r11)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L11e
            android.os.Bundle r9 = r9.getExtras()
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            r9.putCharSequence(r10, r8)
            goto L11e
        L10b:
            java.lang.String r8 = "androidx.compose.ui.semantics.id"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r8)
            if (r8 == 0) goto L11e
            android.os.Bundle r8 = r9.getExtras()
            int r9 = r0.getId()
            r8.putInt(r10, r9)
        L11e:
            return
    }

    private final android.graphics.Rect boundsInScreen(androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r8) {
            r7 = this;
            android.graphics.Rect r8 = r8.getAdjustedBounds()
            androidx.compose.ui.platform.AndroidComposeView r0 = r7.view
            int r1 = r8.left
            float r1 = (float) r1
            int r2 = r8.top
            float r2 = (float) r2
            long r1 = androidx.compose.ui.geometry.OffsetKt.Offset(r1, r2)
            long r0 = r0.mo5128localToScreenMKHz9U(r1)
            androidx.compose.ui.platform.AndroidComposeView r2 = r7.view
            int r3 = r8.right
            float r3 = (float) r3
            int r8 = r8.bottom
            float r8 = (float) r8
            long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r3, r8)
            long r2 = r2.mo5128localToScreenMKHz9U(r3)
            android.graphics.Rect r8 = new android.graphics.Rect
            float r4 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            double r4 = (double) r4
            double r4 = java.lang.Math.floor(r4)
            float r4 = (float) r4
            int r4 = (int) r4
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            double r0 = (double) r0
            double r0 = java.lang.Math.floor(r0)
            float r0 = (float) r0
            int r0 = (int) r0
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            double r5 = (double) r1
            double r5 = java.lang.Math.ceil(r5)
            float r1 = (float) r5
            int r1 = (int) r1
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            float r2 = (float) r2
            int r2 = (int) r2
            r8.<init>(r4, r0, r1, r2)
            return r8
    }

    /* renamed from: canScroll-moWRBKg  reason: not valid java name */
    private final boolean m5507canScrollmoWRBKg(androidx.collection.IntObjectMap<androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds> r21, boolean r22, int r23, long r24) {
            r20 = this;
            r0 = r21
            r1 = r22
            r2 = r23
            r3 = r24
            androidx.compose.ui.geometry.Offset$Companion r5 = androidx.compose.ui.geometry.Offset.Companion
            long r5 = r5.m3614getUnspecifiedF1C5BW0()
            boolean r5 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r3, r5)
            if (r5 != 0) goto Lea
            boolean r5 = androidx.compose.ui.geometry.Offset.m3602isValidimpl(r24)
            if (r5 != 0) goto L1c
            goto Lea
        L1c:
            r5 = 1
            if (r1 != r5) goto L26
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getVerticalScrollAxisRange()
            goto L2e
        L26:
            if (r1 != 0) goto Le4
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getHorizontalScrollAxisRange()
        L2e:
            java.lang.Object[] r7 = r0.values
            long[] r0 = r0.metadata
            int r8 = r0.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto Le1
            r9 = 0
            r10 = 0
        L39:
            r11 = r0[r9]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto Ld8
            int r13 = r9 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            r14 = 8
            int r13 = 8 - r13
            r15 = 0
        L53:
            if (r15 >= r13) goto Ld6
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r11 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto Ld0
            int r16 = r9 << 3
            int r16 = r16 + r15
            r16 = r7[r16]
            androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r16 = (androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds) r16
            android.graphics.Rect r17 = r16.getAdjustedBounds()
            androidx.compose.ui.geometry.Rect r5 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r17)
            boolean r5 = r5.m3625containsk4lQ0M(r3)
            if (r5 != 0) goto L76
            goto Ld0
        L76:
            androidx.compose.ui.semantics.SemanticsNode r5 = r16.getSemanticsNode()
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r5.getUnmergedConfig$ui_release()
            java.lang.Object r5 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r5, r1)
            androidx.compose.ui.semantics.ScrollAxisRange r5 = (androidx.compose.ui.semantics.ScrollAxisRange) r5
            if (r5 != 0) goto L87
            goto Ld0
        L87:
            boolean r16 = r5.getReverseScrolling()
            if (r16 == 0) goto L8f
            int r6 = -r2
            goto L90
        L8f:
            r6 = r2
        L90:
            if (r2 != 0) goto L99
            boolean r17 = r5.getReverseScrolling()
            if (r17 == 0) goto L99
            r6 = -1
        L99:
            if (r6 >= 0) goto Laf
            kotlin.jvm.functions.Function0 r5 = r5.getValue()
            java.lang.Object r5 = r5.invoke()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto Ld0
            goto Lcf
        Laf:
            kotlin.jvm.functions.Function0 r6 = r5.getValue()
            java.lang.Object r6 = r6.invoke()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            kotlin.jvm.functions.Function0 r5 = r5.getMaxValue()
            java.lang.Object r5 = r5.invoke()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 >= 0) goto Ld0
        Lcf:
            r10 = 1
        Ld0:
            long r11 = r11 >> r14
            int r15 = r15 + 1
            r5 = 1
            goto L53
        Ld6:
            if (r13 != r14) goto Le3
        Ld8:
            if (r9 == r8) goto Ldf
            int r9 = r9 + 1
            r5 = 1
            goto L39
        Ldf:
            r6 = r10
            goto Le2
        Le1:
            r6 = 0
        Le2:
            r10 = r6
        Le3:
            return r10
        Le4:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        Lea:
            r0 = 0
            return r0
    }

    private final void checkForSemanticsChanges() {
            r2 = this;
            java.lang.String r0 = "sendAccessibilitySemanticsStructureChangeEvents"
            android.os.Trace.beginSection(r0)
            boolean r0 = r2.isEnabled$ui_release()     // Catch: java.lang.Throwable -> L49
            if (r0 == 0) goto L1a
            androidx.compose.ui.platform.AndroidComposeView r0 = r2.view     // Catch: java.lang.Throwable -> L49
            androidx.compose.ui.semantics.SemanticsOwner r0 = r0.getSemanticsOwner()     // Catch: java.lang.Throwable -> L49
            androidx.compose.ui.semantics.SemanticsNode r0 = r0.getUnmergedRootSemanticsNode()     // Catch: java.lang.Throwable -> L49
            androidx.compose.ui.platform.SemanticsNodeCopy r1 = r2.previousSemanticsRoot     // Catch: java.lang.Throwable -> L49
            r2.sendAccessibilitySemanticsStructureChangeEvents(r0, r1)     // Catch: java.lang.Throwable -> L49
        L1a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L49
            android.os.Trace.endSection()
            java.lang.String r0 = "sendSemanticsPropertyChangeEvents"
            android.os.Trace.beginSection(r0)
            androidx.collection.IntObjectMap r0 = r2.getCurrentSemanticsNodes()     // Catch: java.lang.Throwable -> L44
            r2.sendSemanticsPropertyChangeEvents(r0)     // Catch: java.lang.Throwable -> L44
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L44
            android.os.Trace.endSection()
            java.lang.String r0 = "updateSemanticsNodesCopyAndPanes"
            android.os.Trace.beginSection(r0)
            r2.updateSemanticsNodesCopyAndPanes()     // Catch: java.lang.Throwable -> L3f
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3f
            android.os.Trace.endSection()
            return
        L3f:
            r0 = move-exception
            android.os.Trace.endSection()
            throw r0
        L44:
            r0 = move-exception
            android.os.Trace.endSection()
            throw r0
        L49:
            r0 = move-exception
            android.os.Trace.endSection()
            throw r0
    }

    private final boolean clearAccessibilityFocus(int r9) {
            r8 = this;
            boolean r0 = r8.isAccessibilityFocused(r9)
            if (r0 == 0) goto L20
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r8.focusedVirtualViewId = r0
            r0 = 0
            r8.currentlyFocusedANI = r0
            androidx.compose.ui.platform.AndroidComposeView r0 = r8.view
            r0.invalidate()
            r6 = 12
            r7 = 0
            r3 = 65536(0x10000, float:9.1835E-41)
            r4 = 0
            r5 = 0
            r1 = r8
            r2 = r9
            sendEventForVirtualView$default(r1, r2, r3, r4, r5, r6, r7)
            r9 = 1
            return r9
        L20:
            r9 = 0
            return r9
    }

    private final android.view.accessibility.AccessibilityEvent createEvent(int r2, int r3) {
            r1 = this;
            android.view.accessibility.AccessibilityEvent r3 = android.view.accessibility.AccessibilityEvent.obtain(r3)
            r0 = 1
            r3.setEnabled(r0)
            java.lang.String r0 = "android.view.View"
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r3.setClassName(r0)
            androidx.compose.ui.platform.AndroidComposeView r0 = r1.view
            android.content.Context r0 = r0.getContext()
            java.lang.String r0 = r0.getPackageName()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r3.setPackageName(r0)
            androidx.compose.ui.platform.AndroidComposeView r0 = r1.view
            android.view.View r0 = (android.view.View) r0
            r3.setSource(r0, r2)
            boolean r0 = r1.isEnabled$ui_release()
            if (r0 == 0) goto L4c
            androidx.collection.IntObjectMap r0 = r1.getCurrentSemanticsNodes()
            java.lang.Object r2 = r0.get(r2)
            androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r2 = (androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds) r2
            if (r2 == 0) goto L4c
            androidx.compose.ui.semantics.SemanticsNode r2 = r2.getSemanticsNode()
            androidx.compose.ui.semantics.SemanticsConfiguration r2 = r2.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getPassword()
            boolean r2 = r2.contains(r0)
            r3.setPassword(r2)
        L4c:
            return r3
    }

    private final androidx.core.view.accessibility.AccessibilityNodeInfoCompat createNodeInfo(int r7) {
            r6 = this;
            androidx.compose.ui.platform.AndroidComposeView r0 = r6.view
            androidx.compose.ui.platform.AndroidComposeView$ViewTreeOwners r0 = r0.getViewTreeOwners()
            r1 = 0
            if (r0 == 0) goto L1a
            androidx.lifecycle.LifecycleOwner r0 = r0.getLifecycleOwner()
            if (r0 == 0) goto L1a
            androidx.lifecycle.Lifecycle r0 = r0.getLifecycle()
            if (r0 == 0) goto L1a
            androidx.lifecycle.Lifecycle$State r0 = r0.getCurrentState()
            goto L1b
        L1a:
            r0 = r1
        L1b:
            androidx.lifecycle.Lifecycle$State r2 = androidx.lifecycle.Lifecycle.State.DESTROYED
            if (r0 != r2) goto L20
            return r1
        L20:
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat r0 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.obtain()
            androidx.collection.IntObjectMap r2 = r6.getCurrentSemanticsNodes()
            java.lang.Object r2 = r2.get(r7)
            androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r2 = (androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds) r2
            if (r2 != 0) goto L31
            return r1
        L31:
            androidx.compose.ui.semantics.SemanticsNode r3 = r2.getSemanticsNode()
            r4 = -1
            if (r7 != r4) goto L49
            androidx.compose.ui.platform.AndroidComposeView r4 = r6.view
            android.view.ViewParent r4 = r4.getParentForAccessibility()
            boolean r5 = r4 instanceof android.view.View
            if (r5 == 0) goto L45
            r1 = r4
            android.view.View r1 = (android.view.View) r1
        L45:
            r0.setParent(r1)
            goto L78
        L49:
            androidx.compose.ui.semantics.SemanticsNode r5 = r3.getParent()
            if (r5 == 0) goto L57
            int r1 = r5.getId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L57:
            if (r1 == 0) goto L8a
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            androidx.compose.ui.platform.AndroidComposeView r5 = r6.view
            androidx.compose.ui.semantics.SemanticsOwner r5 = r5.getSemanticsOwner()
            androidx.compose.ui.semantics.SemanticsNode r5 = r5.getUnmergedRootSemanticsNode()
            int r5 = r5.getId()
            if (r1 != r5) goto L70
            goto L71
        L70:
            r4 = r1
        L71:
            androidx.compose.ui.platform.AndroidComposeView r1 = r6.view
            android.view.View r1 = (android.view.View) r1
            r0.setParent(r1, r4)
        L78:
            androidx.compose.ui.platform.AndroidComposeView r1 = r6.view
            android.view.View r1 = (android.view.View) r1
            r0.setSource(r1, r7)
            android.graphics.Rect r1 = r6.boundsInScreen(r2)
            r0.setBoundsInScreen(r1)
            r6.populateAccessibilityNodeInfoProperties(r7, r0, r3)
            return r0
        L8a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "semanticsNode "
            r0.<init>(r1)
            java.lang.StringBuilder r7 = r0.append(r7)
            java.lang.String r0 = " has null parent"
            java.lang.StringBuilder r7 = r7.append(r0)
            java.lang.String r7 = r7.toString()
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r7)
            kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException
            r7.<init>()
            throw r7
    }

    private final java.lang.String createStateDescriptionForTextField(androidx.compose.ui.semantics.SemanticsNode r2) {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsNode r2 = r2.copyWithMergingEnabled$ui_release()
            androidx.compose.ui.semantics.SemanticsConfiguration r2 = r2.getConfig()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getContentDescription()
            java.lang.Object r0 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r2, r0)
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L1c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L45
        L1c:
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getText()
            java.lang.Object r0 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r2, r0)
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L30
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L45
        L30:
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getEditableText()
            java.lang.Object r2 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r2, r0)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            if (r2 == 0) goto L47
            int r2 = r2.length()
            if (r2 != 0) goto L45
            goto L47
        L45:
            r2 = 0
            goto L57
        L47:
            androidx.compose.ui.platform.AndroidComposeView r2 = r1.view
            android.content.Context r2 = r2.getContext()
            android.content.res.Resources r2 = r2.getResources()
            int r0 = androidx.compose.ui.R.string.state_empty
            java.lang.String r2 = r2.getString(r0)
        L57:
            return r2
    }

    private final android.view.accessibility.AccessibilityEvent createTextSelectionChangedEvent(int r2, java.lang.Integer r3, java.lang.Integer r4, java.lang.Integer r5, java.lang.CharSequence r6) {
            r1 = this;
            r0 = 8192(0x2000, float:1.148E-41)
            android.view.accessibility.AccessibilityEvent r2 = r1.createEvent(r2, r0)
            if (r3 == 0) goto L11
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r2.setFromIndex(r3)
        L11:
            if (r4 == 0) goto L1c
            java.lang.Number r4 = (java.lang.Number) r4
            int r3 = r4.intValue()
            r2.setToIndex(r3)
        L1c:
            if (r5 == 0) goto L27
            java.lang.Number r5 = (java.lang.Number) r5
            int r3 = r5.intValue()
            r2.setItemCount(r3)
        L27:
            if (r6 == 0) goto L30
            java.util.List r3 = r2.getText()
            r3.add(r6)
        L30:
            return r2
    }

    private static final void enabledStateListener$lambda$0(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r1, boolean r2) {
            if (r2 == 0) goto La
            android.view.accessibility.AccessibilityManager r2 = r1.accessibilityManager
            r0 = -1
            java.util.List r2 = r2.getEnabledAccessibilityServiceList(r0)
            goto Le
        La:
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        Le:
            r1.enabledServices = r2
            return
    }

    private final void geometryDepthFirstSearch(androidx.compose.ui.semantics.SemanticsNode r5, java.util.ArrayList<androidx.compose.ui.semantics.SemanticsNode> r6, androidx.collection.MutableIntObjectMap<java.util.List<androidx.compose.ui.semantics.SemanticsNode>> r7) {
            r4 = this;
            boolean r0 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$isRtl(r5)
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r5.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r2 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getIsTraversalGroup()
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$geometryDepthFirstSearch$isTraversalGroup$1 r3 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$geometryDepthFirstSearch$isTraversalGroup$1.INSTANCE
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            java.lang.Object r1 = r1.getOrElse(r2, r3)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L24
            boolean r2 = r4.isScreenReaderFocusable(r5)
            if (r2 == 0) goto L35
        L24:
            androidx.collection.IntObjectMap r2 = r4.getCurrentSemanticsNodes()
            int r3 = r5.getId()
            boolean r2 = r2.containsKey(r3)
            if (r2 == 0) goto L35
            r6.add(r5)
        L35:
            if (r1 == 0) goto L4d
            int r6 = r5.getId()
            java.util.List r5 = r5.getChildren()
            java.util.Collection r5 = (java.util.Collection) r5
            java.util.List r5 = kotlin.collections.CollectionsKt.toMutableList(r5)
            java.util.List r5 = r4.subtreeSortedByGeometryGrouping(r0, r5)
            r7.set(r6, r5)
            goto L64
        L4d:
            java.util.List r5 = r5.getChildren()
            int r0 = r5.size()
            r1 = 0
        L56:
            if (r1 >= r0) goto L64
            java.lang.Object r2 = r5.get(r1)
            androidx.compose.ui.semantics.SemanticsNode r2 = (androidx.compose.ui.semantics.SemanticsNode) r2
            r4.geometryDepthFirstSearch(r2, r6, r7)
            int r1 = r1 + 1
            goto L56
        L64:
            return
    }

    private final int getAccessibilitySelectionEnd(androidx.compose.ui.semantics.SemanticsNode r3) {
            r2 = this;
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r3.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getContentDescription()
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L39
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r3.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getTextSelectionRange()
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L39
            androidx.compose.ui.semantics.SemanticsConfiguration r3 = r3.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getTextSelectionRange()
            java.lang.Object r3 = r3.get(r0)
            androidx.compose.ui.text.TextRange r3 = (androidx.compose.ui.text.TextRange) r3
            long r0 = r3.m5788unboximpl()
            int r3 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r0)
            return r3
        L39:
            int r3 = r2.accessibilityCursorPosition
            return r3
    }

    private final int getAccessibilitySelectionStart(androidx.compose.ui.semantics.SemanticsNode r3) {
            r2 = this;
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r3.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getContentDescription()
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L39
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r3.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getTextSelectionRange()
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L39
            androidx.compose.ui.semantics.SemanticsConfiguration r3 = r3.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getTextSelectionRange()
            java.lang.Object r3 = r3.get(r0)
            androidx.compose.ui.text.TextRange r3 = (androidx.compose.ui.text.TextRange) r3
            long r0 = r3.m5788unboximpl()
            int r3 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r0)
            return r3
        L39:
            int r3 = r2.accessibilityCursorPosition
            return r3
    }

    private final androidx.collection.IntObjectMap<androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds> getCurrentSemanticsNodes() {
            r1 = this;
            boolean r0 = r1.currentSemanticsNodesInvalidated
            if (r0 == 0) goto L1c
            r0 = 0
            r1.currentSemanticsNodesInvalidated = r0
            androidx.compose.ui.platform.AndroidComposeView r0 = r1.view
            androidx.compose.ui.semantics.SemanticsOwner r0 = r0.getSemanticsOwner()
            androidx.collection.IntObjectMap r0 = androidx.compose.ui.platform.SemanticsUtils_androidKt.getAllUncoveredSemanticsNodesToIntObjectMap(r0)
            r1.currentSemanticsNodes = r0
            boolean r0 = r1.isEnabled$ui_release()
            if (r0 == 0) goto L1c
            r1.setTraversalValues()
        L1c:
            androidx.collection.IntObjectMap<androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds> r0 = r1.currentSemanticsNodes
            return r0
    }

    public static /* synthetic */ void getHoveredVirtualViewId$ui_release$annotations() {
            return
    }

    private final boolean getInfoIsCheckable(androidx.compose.ui.semantics.SemanticsNode r6) {
            r5 = this;
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r6.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getToggleableState()
            java.lang.Object r0 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r0, r1)
            androidx.compose.ui.state.ToggleableState r0 = (androidx.compose.ui.state.ToggleableState) r0
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r6.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r2 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getRole()
            java.lang.Object r1 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r1, r2)
            androidx.compose.ui.semantics.Role r1 = (androidx.compose.ui.semantics.Role) r1
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L26
            r0 = r2
            goto L27
        L26:
            r0 = r3
        L27:
            androidx.compose.ui.semantics.SemanticsConfiguration r6 = r6.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r4 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r4 = r4.getSelected()
            java.lang.Object r6 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r6, r4)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            if (r6 == 0) goto L52
            r6.booleanValue()
            androidx.compose.ui.semantics.Role$Companion r6 = androidx.compose.ui.semantics.Role.Companion
            int r6 = r6.m5600getTabo7Vup1c()
            if (r1 != 0) goto L45
            goto L4d
        L45:
            int r1 = r1.m5593unboximpl()
            boolean r3 = androidx.compose.ui.semantics.Role.m5590equalsimpl0(r1, r6)
        L4d:
            if (r3 != 0) goto L50
            goto L51
        L50:
            r2 = r0
        L51:
            r0 = r2
        L52:
            return r0
    }

    private final java.lang.String getInfoStateDescriptionOrNull(androidx.compose.ui.semantics.SemanticsNode r7) {
            r6 = this;
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r7.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getStateDescription()
            java.lang.Object r0 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r0, r1)
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r7.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r2 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getToggleableState()
            java.lang.Object r1 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r1, r2)
            androidx.compose.ui.state.ToggleableState r1 = (androidx.compose.ui.state.ToggleableState) r1
            androidx.compose.ui.semantics.SemanticsConfiguration r2 = r7.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r3 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r3 = r3.getRole()
            java.lang.Object r2 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r2, r3)
            androidx.compose.ui.semantics.Role r2 = (androidx.compose.ui.semantics.Role) r2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto La3
            int[] r5 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r5[r1]
            if (r1 == r3) goto L7d
            r5 = 2
            if (r1 == r5) goto L56
            r5 = 3
            if (r1 == r5) goto L43
            goto La3
        L43:
            if (r0 != 0) goto La3
            androidx.compose.ui.platform.AndroidComposeView r0 = r6.view
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r0 = r0.getResources()
            int r1 = androidx.compose.ui.R.string.indeterminate
            java.lang.String r0 = r0.getString(r1)
            goto La3
        L56:
            androidx.compose.ui.semantics.Role$Companion r1 = androidx.compose.ui.semantics.Role.Companion
            int r1 = r1.m5599getSwitcho7Vup1c()
            if (r2 != 0) goto L60
            r1 = r4
            goto L68
        L60:
            int r5 = r2.m5593unboximpl()
            boolean r1 = androidx.compose.ui.semantics.Role.m5590equalsimpl0(r5, r1)
        L68:
            if (r1 == 0) goto La3
            if (r0 != 0) goto La3
            androidx.compose.ui.platform.AndroidComposeView r0 = r6.view
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r0 = r0.getResources()
            int r1 = androidx.compose.ui.R.string.state_off
            java.lang.String r0 = r0.getString(r1)
            goto La3
        L7d:
            androidx.compose.ui.semantics.Role$Companion r1 = androidx.compose.ui.semantics.Role.Companion
            int r1 = r1.m5599getSwitcho7Vup1c()
            if (r2 != 0) goto L87
            r1 = r4
            goto L8f
        L87:
            int r5 = r2.m5593unboximpl()
            boolean r1 = androidx.compose.ui.semantics.Role.m5590equalsimpl0(r5, r1)
        L8f:
            if (r1 == 0) goto La3
            if (r0 != 0) goto La3
            androidx.compose.ui.platform.AndroidComposeView r0 = r6.view
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r0 = r0.getResources()
            int r1 = androidx.compose.ui.R.string.state_on
            java.lang.String r0 = r0.getString(r1)
        La3:
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r7.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r5 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getSelected()
            java.lang.Object r1 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r1, r5)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto Lf2
            boolean r1 = r1.booleanValue()
            androidx.compose.ui.semantics.Role$Companion r5 = androidx.compose.ui.semantics.Role.Companion
            int r5 = r5.m5600getTabo7Vup1c()
            if (r2 != 0) goto Lc3
            r2 = r4
            goto Lcb
        Lc3:
            int r2 = r2.m5593unboximpl()
            boolean r2 = androidx.compose.ui.semantics.Role.m5590equalsimpl0(r2, r5)
        Lcb:
            if (r2 != 0) goto Lf2
            if (r0 != 0) goto Lf2
            if (r1 == 0) goto Le2
            androidx.compose.ui.platform.AndroidComposeView r0 = r6.view
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r0 = r0.getResources()
            int r1 = androidx.compose.ui.R.string.selected
            java.lang.String r0 = r0.getString(r1)
            goto Lf2
        Le2:
            androidx.compose.ui.platform.AndroidComposeView r0 = r6.view
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r0 = r0.getResources()
            int r1 = androidx.compose.ui.R.string.not_selected
            java.lang.String r0 = r0.getString(r1)
        Lf2:
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r7.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r2 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getProgressBarRangeInfo()
            java.lang.Object r1 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r1, r2)
            androidx.compose.ui.semantics.ProgressBarRangeInfo r1 = (androidx.compose.ui.semantics.ProgressBarRangeInfo) r1
            if (r1 == 0) goto L1b0
            androidx.compose.ui.semantics.ProgressBarRangeInfo$Companion r2 = androidx.compose.ui.semantics.ProgressBarRangeInfo.Companion
            androidx.compose.ui.semantics.ProgressBarRangeInfo r2 = r2.getIndeterminate()
            if (r1 == r2) goto L19e
            if (r0 != 0) goto L1b0
            kotlin.ranges.ClosedFloatingPointRange r0 = r1.getRange()
            java.lang.Comparable r2 = r0.getEndInclusive()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            java.lang.Comparable r5 = r0.getStart()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            float r2 = r2 - r5
            r5 = 0
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto L12e
            r2 = r3
            goto L12f
        L12e:
            r2 = r4
        L12f:
            if (r2 == 0) goto L133
            r1 = r5
            goto L158
        L133:
            float r1 = r1.getCurrent()
            java.lang.Comparable r2 = r0.getStart()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r1 = r1 - r2
            java.lang.Comparable r2 = r0.getEndInclusive()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            java.lang.Comparable r0 = r0.getStart()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r2 = r2 - r0
            float r1 = r1 / r2
        L158:
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 >= 0) goto L15d
            r1 = r5
        L15d:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 <= 0) goto L164
            r1 = r0
        L164:
            int r2 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r2 != 0) goto L16a
            r2 = r3
            goto L16b
        L16a:
            r2 = r4
        L16b:
            if (r2 == 0) goto L16e
            goto L185
        L16e:
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L173
            r4 = r3
        L173:
            r0 = 100
            if (r4 == 0) goto L179
            r4 = r0
            goto L185
        L179:
            float r0 = (float) r0
            float r1 = r1 * r0
            int r0 = java.lang.Math.round(r1)
            r1 = 99
            int r4 = kotlin.ranges.RangesKt.coerceIn(r0, r3, r1)
        L185:
            androidx.compose.ui.platform.AndroidComposeView r0 = r6.view
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r0 = r0.getResources()
            int r1 = androidx.compose.ui.R.string.template_percent
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r0 = r0.getString(r1, r2)
            goto L1b0
        L19e:
            if (r0 != 0) goto L1b0
            androidx.compose.ui.platform.AndroidComposeView r0 = r6.view
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r0 = r0.getResources()
            int r1 = androidx.compose.ui.R.string.in_progress
            java.lang.String r0 = r0.getString(r1)
        L1b0:
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r7.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r2 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getEditableText()
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L1c4
            java.lang.String r0 = r6.createStateDescriptionForTextField(r7)
        L1c4:
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    private final androidx.compose.ui.text.AnnotatedString getInfoText(androidx.compose.ui.semantics.SemanticsNode r3) {
            r2 = this;
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r3.getUnmergedConfig$ui_release()
            androidx.compose.ui.text.AnnotatedString r0 = r2.getTextForTextField(r0)
            androidx.compose.ui.semantics.SemanticsConfiguration r3 = r3.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getText()
            java.lang.Object r3 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r3, r1)
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L21
            java.lang.Object r3 = kotlin.collections.CollectionsKt.firstOrNull(r3)
            androidx.compose.ui.text.AnnotatedString r3 = (androidx.compose.ui.text.AnnotatedString) r3
            goto L22
        L21:
            r3 = 0
        L22:
            if (r0 != 0) goto L25
            r0 = r3
        L25:
            return r0
    }

    private final java.lang.String getIterableTextForAccessibility(androidx.compose.ui.semantics.SemanticsNode r10) {
            r9 = this;
            r0 = 0
            if (r10 != 0) goto L4
            return r0
        L4:
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r10.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r2 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getContentDescription()
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L37
            androidx.compose.ui.semantics.SemanticsConfiguration r10 = r10.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getContentDescription()
            java.lang.Object r10 = r10.get(r0)
            r0 = r10
            java.util.List r0 = (java.util.List) r0
            java.lang.String r10 = ","
            r1 = r10
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r7 = 62
            r8 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            java.lang.String r10 = androidx.compose.ui.util.ListUtilsKt.fastJoinToString$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r10
        L37:
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r10.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r2 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getEditableText()
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L56
            androidx.compose.ui.semantics.SemanticsConfiguration r10 = r10.getUnmergedConfig$ui_release()
            androidx.compose.ui.text.AnnotatedString r10 = r9.getTextForTextField(r10)
            if (r10 == 0) goto L55
            java.lang.String r0 = r10.getText()
        L55:
            return r0
        L56:
            androidx.compose.ui.semantics.SemanticsConfiguration r10 = r10.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getText()
            java.lang.Object r10 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r10, r1)
            java.util.List r10 = (java.util.List) r10
            if (r10 == 0) goto L74
            java.lang.Object r10 = kotlin.collections.CollectionsKt.firstOrNull(r10)
            androidx.compose.ui.text.AnnotatedString r10 = (androidx.compose.ui.text.AnnotatedString) r10
            if (r10 == 0) goto L74
            java.lang.String r0 = r10.getText()
        L74:
            return r0
    }

    private final androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator getIteratorForGranularity(androidx.compose.ui.semantics.SemanticsNode r6, int r7) {
            r5 = this;
            r0 = 0
            if (r6 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = r5.getIterableTextForAccessibility(r6)
            r2 = r1
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            if (r2 == 0) goto Lab
            int r2 = r2.length()
            if (r2 != 0) goto L15
            goto Lab
        L15:
            r2 = 1
            if (r7 == r2) goto L8d
            r2 = 2
            if (r7 == r2) goto L71
            r2 = 4
            if (r7 == r2) goto L34
            r3 = 8
            if (r7 == r3) goto L27
            r3 = 16
            if (r7 == r3) goto L34
            return r0
        L27:
            androidx.compose.ui.platform.AccessibilityIterators$ParagraphTextSegmentIterator$Companion r6 = androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator.Companion
            androidx.compose.ui.platform.AccessibilityIterators$ParagraphTextSegmentIterator r6 = r6.getInstance()
            androidx.compose.ui.platform.AccessibilityIterators$AbstractTextSegmentIterator r6 = (androidx.compose.ui.platform.AccessibilityIterators.AbstractTextSegmentIterator) r6
            r6.initialize(r1)
            goto La8
        L34:
            androidx.compose.ui.semantics.SemanticsConfiguration r3 = r6.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r4 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r4 = r4.getGetTextLayoutResult()
            boolean r3 = r3.contains(r4)
            if (r3 != 0) goto L45
            return r0
        L45:
            androidx.compose.ui.semantics.SemanticsConfiguration r3 = r6.getUnmergedConfig$ui_release()
            androidx.compose.ui.text.TextLayoutResult r3 = androidx.compose.ui.platform.SemanticsUtils_androidKt.getTextLayoutResult(r3)
            if (r3 != 0) goto L50
            return r0
        L50:
            if (r7 != r2) goto L61
            androidx.compose.ui.platform.AccessibilityIterators$LineTextSegmentIterator$Companion r6 = androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator.Companion
            androidx.compose.ui.platform.AccessibilityIterators$LineTextSegmentIterator r6 = r6.getInstance()
            androidx.compose.ui.platform.AccessibilityIterators$AbstractTextSegmentIterator r6 = (androidx.compose.ui.platform.AccessibilityIterators.AbstractTextSegmentIterator) r6
            r7 = r6
            androidx.compose.ui.platform.AccessibilityIterators$LineTextSegmentIterator r7 = (androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator) r7
            r7.initialize(r1, r3)
            goto La8
        L61:
            androidx.compose.ui.platform.AccessibilityIterators$PageTextSegmentIterator$Companion r7 = androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator.Companion
            androidx.compose.ui.platform.AccessibilityIterators$PageTextSegmentIterator r7 = r7.getInstance()
            androidx.compose.ui.platform.AccessibilityIterators$AbstractTextSegmentIterator r7 = (androidx.compose.ui.platform.AccessibilityIterators.AbstractTextSegmentIterator) r7
            r0 = r7
            androidx.compose.ui.platform.AccessibilityIterators$PageTextSegmentIterator r0 = (androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator) r0
            r0.initialize(r1, r3, r6)
            r6 = r7
            goto La8
        L71:
            androidx.compose.ui.platform.AccessibilityIterators$WordTextSegmentIterator$Companion r6 = androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator.Companion
            androidx.compose.ui.platform.AndroidComposeView r7 = r5.view
            android.content.Context r7 = r7.getContext()
            android.content.res.Resources r7 = r7.getResources()
            android.content.res.Configuration r7 = r7.getConfiguration()
            java.util.Locale r7 = r7.locale
            androidx.compose.ui.platform.AccessibilityIterators$WordTextSegmentIterator r6 = r6.getInstance(r7)
            androidx.compose.ui.platform.AccessibilityIterators$AbstractTextSegmentIterator r6 = (androidx.compose.ui.platform.AccessibilityIterators.AbstractTextSegmentIterator) r6
            r6.initialize(r1)
            goto La8
        L8d:
            androidx.compose.ui.platform.AccessibilityIterators$CharacterTextSegmentIterator$Companion r6 = androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator.Companion
            androidx.compose.ui.platform.AndroidComposeView r7 = r5.view
            android.content.Context r7 = r7.getContext()
            android.content.res.Resources r7 = r7.getResources()
            android.content.res.Configuration r7 = r7.getConfiguration()
            java.util.Locale r7 = r7.locale
            androidx.compose.ui.platform.AccessibilityIterators$CharacterTextSegmentIterator r6 = r6.getInstance(r7)
            androidx.compose.ui.platform.AccessibilityIterators$AbstractTextSegmentIterator r6 = (androidx.compose.ui.platform.AccessibilityIterators.AbstractTextSegmentIterator) r6
            r6.initialize(r1)
        La8:
            androidx.compose.ui.platform.AccessibilityIterators$TextSegmentIterator r6 = (androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator) r6
            return r6
        Lab:
            return r0
    }

    public static /* synthetic */ void getOnSendAccessibilityEvent$ui_release$annotations() {
            return
    }

    private final androidx.compose.ui.text.AnnotatedString getTextForTextField(androidx.compose.ui.semantics.SemanticsConfiguration r2) {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getEditableText()
            java.lang.Object r2 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r2, r0)
            androidx.compose.ui.text.AnnotatedString r2 = (androidx.compose.ui.text.AnnotatedString) r2
            return r2
    }

    private final boolean isAccessibilityFocused(int r2) {
            r1 = this;
            int r0 = r1.focusedVirtualViewId
            if (r0 != r2) goto L6
            r2 = 1
            goto L7
        L6:
            r2 = 0
        L7:
            return r2
    }

    private final boolean isAccessibilitySelectionExtendable(androidx.compose.ui.semantics.SemanticsNode r3) {
            r2 = this;
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r3.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getContentDescription()
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L22
            androidx.compose.ui.semantics.SemanticsConfiguration r3 = r3.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getEditableText()
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L22
            r3 = 1
            goto L23
        L22:
            r3 = 0
        L23:
            return r3
    }

    private final boolean isScreenReaderFocusable(androidx.compose.ui.semantics.SemanticsNode r5) {
            r4 = this;
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r5.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getContentDescription()
            java.lang.Object r0 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r0, r1)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L19
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L1a
        L19:
            r0 = 0
        L1a:
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L33
            androidx.compose.ui.text.AnnotatedString r0 = r4.getInfoText(r5)
            if (r0 != 0) goto L33
            java.lang.String r0 = r4.getInfoStateDescriptionOrNull(r5)
            if (r0 != 0) goto L33
            boolean r0 = r4.getInfoIsCheckable(r5)
            if (r0 == 0) goto L31
            goto L33
        L31:
            r0 = r1
            goto L34
        L33:
            r0 = r2
        L34:
            androidx.compose.ui.semantics.SemanticsConfiguration r3 = r5.getUnmergedConfig$ui_release()
            boolean r3 = r3.isMergingSemanticsOfDescendants()
            if (r3 != 0) goto L46
            boolean r5 = r5.isUnmergedLeafNode$ui_release()
            if (r5 == 0) goto L47
            if (r0 == 0) goto L47
        L46:
            r1 = r2
        L47:
            return r1
    }

    private final boolean isTouchExplorationEnabled() {
            r1 = this;
            boolean r0 = r1.accessibilityForceEnabledForTesting
            if (r0 != 0) goto L17
            android.view.accessibility.AccessibilityManager r0 = r1.accessibilityManager
            boolean r0 = r0.isEnabled()
            if (r0 == 0) goto L15
            android.view.accessibility.AccessibilityManager r0 = r1.accessibilityManager
            boolean r0 = r0.isTouchExplorationEnabled()
            if (r0 == 0) goto L15
            goto L17
        L15:
            r0 = 0
            goto L18
        L17:
            r0 = 1
        L18:
            return r0
    }

    private final void notifySubtreeAccessibilityStateChangedIfNeeded(androidx.compose.ui.node.LayoutNode r2) {
            r1 = this;
            androidx.collection.ArraySet<androidx.compose.ui.node.LayoutNode> r0 = r1.subtreeChangedLayoutNodes
            boolean r2 = r0.add(r2)
            if (r2 == 0) goto Lf
            kotlinx.coroutines.channels.Channel<kotlin.Unit> r2 = r1.boundsUpdateChannel
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r2.mo8126trySendJP2dKIU(r0)
        Lf:
            return
    }

    private final boolean performActionHelper(int r13, int r14, android.os.Bundle r15) {
            r12 = this;
            androidx.collection.IntObjectMap r0 = r12.getCurrentSemanticsNodes()
            java.lang.Object r0 = r0.get(r13)
            androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r0 = (androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds) r0
            r1 = 0
            if (r0 == 0) goto L6ec
            androidx.compose.ui.semantics.SemanticsNode r0 = r0.getSemanticsNode()
            if (r0 != 0) goto L15
            goto L6ec
        L15:
            r2 = 64
            if (r14 == r2) goto L6e7
            r2 = 128(0x80, float:1.8E-43)
            if (r14 == r2) goto L6e2
            r2 = 256(0x100, float:3.59E-43)
            r3 = 1
            if (r14 == r2) goto L6cb
            r4 = 512(0x200, float:7.17E-43)
            if (r14 == r4) goto L6cb
            r2 = 16384(0x4000, float:2.2959E-41)
            if (r14 == r2) goto L6a6
            r2 = 131072(0x20000, float:1.83671E-40)
            if (r14 == r2) goto L67a
            boolean r2 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$enabled(r0)
            if (r2 != 0) goto L35
            return r1
        L35:
            if (r14 == r3) goto L655
            r2 = 2
            if (r14 == r2) goto L62c
            r2 = 0
            switch(r14) {
                case 16: goto L5f9;
                case 32: goto L5d4;
                case 4096: goto L370;
                case 8192: goto L370;
                case 32768: goto L34b;
                case 65536: goto L326;
                case 262144: goto L301;
                case 524288: goto L2dc;
                case 1048576: goto L2b7;
                case 2097152: goto L27b;
                case 16908342: goto L185;
                case 16908349: goto L14d;
                case 16908372: goto L128;
                default: goto L3e;
            }
        L3e:
            switch(r14) {
                case 16908344: goto L370;
                case 16908345: goto L370;
                case 16908346: goto L370;
                case 16908347: goto L370;
                default: goto L41;
            }
        L41:
            switch(r14) {
                case 16908358: goto L103;
                case 16908359: goto Lde;
                case 16908360: goto Lb9;
                case 16908361: goto L94;
                default: goto L44;
            }
        L44:
            androidx.collection.SparseArrayCompat<androidx.collection.SparseArrayCompat<java.lang.CharSequence>> r15 = r12.actionIdToLabel
            java.lang.Object r13 = r15.get(r13)
            androidx.collection.SparseArrayCompat r13 = (androidx.collection.SparseArrayCompat) r13
            if (r13 == 0) goto L93
            java.lang.Object r13 = r13.get(r14)
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13
            if (r13 != 0) goto L57
            goto L93
        L57:
            androidx.compose.ui.semantics.SemanticsConfiguration r14 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r15 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r15 = r15.getCustomActions()
            java.lang.Object r14 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r14, r15)
            java.util.List r14 = (java.util.List) r14
            if (r14 != 0) goto L6a
            return r1
        L6a:
            int r15 = r14.size()
            r0 = r1
        L6f:
            if (r0 >= r15) goto L93
            java.lang.Object r2 = r14.get(r0)
            androidx.compose.ui.semantics.CustomAccessibilityAction r2 = (androidx.compose.ui.semantics.CustomAccessibilityAction) r2
            java.lang.String r3 = r2.getLabel()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r13)
            if (r3 == 0) goto L90
            kotlin.jvm.functions.Function0 r13 = r2.getAction()
            java.lang.Object r13 = r13.invoke()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            return r13
        L90:
            int r0 = r0 + 1
            goto L6f
        L93:
            return r1
        L94:
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getPageRight()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r14)
            androidx.compose.ui.semantics.AccessibilityAction r13 = (androidx.compose.ui.semantics.AccessibilityAction) r13
            if (r13 == 0) goto Lb8
            kotlin.Function r13 = r13.getAction()
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            if (r13 == 0) goto Lb8
            java.lang.Object r13 = r13.invoke()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
        Lb8:
            return r1
        Lb9:
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getPageLeft()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r14)
            androidx.compose.ui.semantics.AccessibilityAction r13 = (androidx.compose.ui.semantics.AccessibilityAction) r13
            if (r13 == 0) goto Ldd
            kotlin.Function r13 = r13.getAction()
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            if (r13 == 0) goto Ldd
            java.lang.Object r13 = r13.invoke()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
        Ldd:
            return r1
        Lde:
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getPageDown()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r14)
            androidx.compose.ui.semantics.AccessibilityAction r13 = (androidx.compose.ui.semantics.AccessibilityAction) r13
            if (r13 == 0) goto L102
            kotlin.Function r13 = r13.getAction()
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            if (r13 == 0) goto L102
            java.lang.Object r13 = r13.invoke()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
        L102:
            return r1
        L103:
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getPageUp()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r14)
            androidx.compose.ui.semantics.AccessibilityAction r13 = (androidx.compose.ui.semantics.AccessibilityAction) r13
            if (r13 == 0) goto L127
            kotlin.Function r13 = r13.getAction()
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            if (r13 == 0) goto L127
            java.lang.Object r13 = r13.invoke()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
        L127:
            return r1
        L128:
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getOnImeAction()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r14)
            androidx.compose.ui.semantics.AccessibilityAction r13 = (androidx.compose.ui.semantics.AccessibilityAction) r13
            if (r13 == 0) goto L14c
            kotlin.Function r13 = r13.getAction()
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            if (r13 == 0) goto L14c
            java.lang.Object r13 = r13.invoke()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
        L14c:
            return r1
        L14d:
            if (r15 == 0) goto L184
            java.lang.String r13 = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"
            boolean r14 = r15.containsKey(r13)
            if (r14 != 0) goto L158
            goto L184
        L158:
            androidx.compose.ui.semantics.SemanticsConfiguration r14 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getSetProgress()
            java.lang.Object r14 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r14, r0)
            androidx.compose.ui.semantics.AccessibilityAction r14 = (androidx.compose.ui.semantics.AccessibilityAction) r14
            if (r14 == 0) goto L184
            kotlin.Function r14 = r14.getAction()
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            if (r14 == 0) goto L184
            float r13 = r15.getFloat(r13)
            java.lang.Float r13 = java.lang.Float.valueOf(r13)
            java.lang.Object r13 = r14.invoke(r13)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
        L184:
            return r1
        L185:
            androidx.compose.ui.semantics.SemanticsNode r13 = r0.getParent()
            if (r13 == 0) goto L19e
            androidx.compose.ui.semantics.SemanticsConfiguration r14 = r13.getUnmergedConfig$ui_release()
            if (r14 == 0) goto L19e
            androidx.compose.ui.semantics.SemanticsActions r15 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r15 = r15.getScrollBy()
            java.lang.Object r14 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r14, r15)
            androidx.compose.ui.semantics.AccessibilityAction r14 = (androidx.compose.ui.semantics.AccessibilityAction) r14
            goto L19f
        L19e:
            r14 = r2
        L19f:
            if (r13 == 0) goto L1bd
            if (r14 == 0) goto L1a4
            goto L1bd
        L1a4:
            androidx.compose.ui.semantics.SemanticsNode r13 = r13.getParent()
            if (r13 == 0) goto L19e
            androidx.compose.ui.semantics.SemanticsConfiguration r14 = r13.getUnmergedConfig$ui_release()
            if (r14 == 0) goto L19e
            androidx.compose.ui.semantics.SemanticsActions r15 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r15 = r15.getScrollBy()
            java.lang.Object r14 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r14, r15)
            androidx.compose.ui.semantics.AccessibilityAction r14 = (androidx.compose.ui.semantics.AccessibilityAction) r14
            goto L19f
        L1bd:
            if (r13 != 0) goto L1c0
            return r1
        L1c0:
            androidx.compose.ui.layout.LayoutInfo r15 = r13.getLayoutInfo()
            androidx.compose.ui.layout.LayoutCoordinates r15 = r15.getCoordinates()
            androidx.compose.ui.geometry.Rect r15 = androidx.compose.ui.layout.LayoutCoordinatesKt.boundsInParent(r15)
            androidx.compose.ui.layout.LayoutInfo r2 = r13.getLayoutInfo()
            androidx.compose.ui.layout.LayoutCoordinates r2 = r2.getCoordinates()
            androidx.compose.ui.layout.LayoutCoordinates r2 = r2.getParentLayoutCoordinates()
            if (r2 == 0) goto L1df
            long r4 = androidx.compose.ui.layout.LayoutCoordinatesKt.positionInRoot(r2)
            goto L1e5
        L1df:
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r4 = r2.m3615getZeroF1C5BW0()
        L1e5:
            androidx.compose.ui.geometry.Rect r15 = r15.m3636translatek4lQ0M(r4)
            long r4 = r0.m5602getPositionInRootF1C5BW0()
            long r6 = r0.m5605getSizeYbymL2g()
            long r6 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r6)
            androidx.compose.ui.geometry.Rect r2 = androidx.compose.ui.geometry.RectKt.m3639Recttz77jQw(r4, r6)
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r13.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r5 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getHorizontalScrollAxisRange()
            java.lang.Object r4 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r4, r5)
            androidx.compose.ui.semantics.ScrollAxisRange r4 = (androidx.compose.ui.semantics.ScrollAxisRange) r4
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r13.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r5 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getVerticalScrollAxisRange()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r5)
            androidx.compose.ui.semantics.ScrollAxisRange r13 = (androidx.compose.ui.semantics.ScrollAxisRange) r13
            float r5 = r2.getLeft()
            float r6 = r15.getLeft()
            float r5 = r5 - r6
            float r6 = r2.getRight()
            float r7 = r15.getRight()
            float r6 = r6 - r7
            float r5 = performActionHelper$scrollDelta(r5, r6)
            if (r4 == 0) goto L238
            boolean r4 = r4.getReverseScrolling()
            if (r4 != r3) goto L238
            float r5 = -r5
        L238:
            boolean r0 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$isRtl(r0)
            if (r0 == 0) goto L23f
            float r5 = -r5
        L23f:
            float r0 = r2.getTop()
            float r4 = r15.getTop()
            float r0 = r0 - r4
            float r2 = r2.getBottom()
            float r15 = r15.getBottom()
            float r2 = r2 - r15
            float r15 = performActionHelper$scrollDelta(r0, r2)
            if (r13 == 0) goto L25e
            boolean r13 = r13.getReverseScrolling()
            if (r13 != r3) goto L25e
            float r15 = -r15
        L25e:
            if (r14 == 0) goto L27a
            kotlin.Function r13 = r14.getAction()
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            if (r13 == 0) goto L27a
            java.lang.Float r14 = java.lang.Float.valueOf(r5)
            java.lang.Float r15 = java.lang.Float.valueOf(r15)
            java.lang.Object r13 = r13.invoke(r14, r15)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
        L27a:
            return r1
        L27b:
            if (r15 == 0) goto L283
            java.lang.String r13 = "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE"
            java.lang.String r2 = r15.getString(r13)
        L283:
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getSetText()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r14)
            androidx.compose.ui.semantics.AccessibilityAction r13 = (androidx.compose.ui.semantics.AccessibilityAction) r13
            if (r13 == 0) goto L2b6
            kotlin.Function r13 = r13.getAction()
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            if (r13 == 0) goto L2b6
            androidx.compose.ui.text.AnnotatedString r14 = new androidx.compose.ui.text.AnnotatedString
            if (r2 != 0) goto L2a3
            java.lang.String r2 = ""
        L2a3:
            r4 = r2
            r7 = 6
            r8 = 0
            r5 = 0
            r6 = 0
            r3 = r14
            r3.<init>(r4, r5, r6, r7, r8)
            java.lang.Object r13 = r13.invoke(r14)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
        L2b6:
            return r1
        L2b7:
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getDismiss()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r14)
            androidx.compose.ui.semantics.AccessibilityAction r13 = (androidx.compose.ui.semantics.AccessibilityAction) r13
            if (r13 == 0) goto L2db
            kotlin.Function r13 = r13.getAction()
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            if (r13 == 0) goto L2db
            java.lang.Object r13 = r13.invoke()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
        L2db:
            return r1
        L2dc:
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getCollapse()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r14)
            androidx.compose.ui.semantics.AccessibilityAction r13 = (androidx.compose.ui.semantics.AccessibilityAction) r13
            if (r13 == 0) goto L300
            kotlin.Function r13 = r13.getAction()
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            if (r13 == 0) goto L300
            java.lang.Object r13 = r13.invoke()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
        L300:
            return r1
        L301:
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getExpand()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r14)
            androidx.compose.ui.semantics.AccessibilityAction r13 = (androidx.compose.ui.semantics.AccessibilityAction) r13
            if (r13 == 0) goto L325
            kotlin.Function r13 = r13.getAction()
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            if (r13 == 0) goto L325
            java.lang.Object r13 = r13.invoke()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
        L325:
            return r1
        L326:
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getCutText()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r14)
            androidx.compose.ui.semantics.AccessibilityAction r13 = (androidx.compose.ui.semantics.AccessibilityAction) r13
            if (r13 == 0) goto L34a
            kotlin.Function r13 = r13.getAction()
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            if (r13 == 0) goto L34a
            java.lang.Object r13 = r13.invoke()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
        L34a:
            return r1
        L34b:
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getPasteText()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r14)
            androidx.compose.ui.semantics.AccessibilityAction r13 = (androidx.compose.ui.semantics.AccessibilityAction) r13
            if (r13 == 0) goto L36f
            kotlin.Function r13 = r13.getAction()
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            if (r13 == 0) goto L36f
            java.lang.Object r13 = r13.invoke()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
        L36f:
            return r1
        L370:
            r13 = 4096(0x1000, float:5.74E-42)
            if (r14 != r13) goto L376
            r13 = r3
            goto L377
        L376:
            r13 = r1
        L377:
            r15 = 8192(0x2000, float:1.148E-41)
            if (r14 != r15) goto L37d
            r15 = r3
            goto L37e
        L37d:
            r15 = r1
        L37e:
            r2 = 16908345(0x1020039, float:2.387739E-38)
            if (r14 != r2) goto L385
            r2 = r3
            goto L386
        L385:
            r2 = r1
        L386:
            r4 = 16908347(0x102003b, float:2.3877394E-38)
            if (r14 != r4) goto L38d
            r4 = r3
            goto L38e
        L38d:
            r4 = r1
        L38e:
            r5 = 16908344(0x1020038, float:2.3877386E-38)
            if (r14 != r5) goto L395
            r5 = r3
            goto L396
        L395:
            r5 = r1
        L396:
            r6 = 16908346(0x102003a, float:2.3877392E-38)
            if (r14 != r6) goto L39d
            r14 = r3
            goto L39e
        L39d:
            r14 = r1
        L39e:
            if (r2 != 0) goto L3a9
            if (r4 != 0) goto L3a9
            if (r13 != 0) goto L3a9
            if (r15 == 0) goto L3a7
            goto L3a9
        L3a7:
            r6 = r1
            goto L3aa
        L3a9:
            r6 = r3
        L3aa:
            if (r5 != 0) goto L3b5
            if (r14 != 0) goto L3b5
            if (r13 != 0) goto L3b5
            if (r15 == 0) goto L3b3
            goto L3b5
        L3b3:
            r14 = r1
            goto L3b6
        L3b5:
            r14 = r3
        L3b6:
            if (r13 != 0) goto L3ba
            if (r15 == 0) goto L44f
        L3ba:
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r7 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r7 = r7.getProgressBarRangeInfo()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r7)
            androidx.compose.ui.semantics.ProgressBarRangeInfo r13 = (androidx.compose.ui.semantics.ProgressBarRangeInfo) r13
            androidx.compose.ui.semantics.SemanticsConfiguration r7 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r8 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r8 = r8.getSetProgress()
            java.lang.Object r7 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r7, r8)
            androidx.compose.ui.semantics.AccessibilityAction r7 = (androidx.compose.ui.semantics.AccessibilityAction) r7
            if (r13 == 0) goto L44f
            if (r7 == 0) goto L44f
            kotlin.ranges.ClosedFloatingPointRange r14 = r13.getRange()
            java.lang.Comparable r14 = r14.getEndInclusive()
            java.lang.Number r14 = (java.lang.Number) r14
            float r14 = r14.floatValue()
            kotlin.ranges.ClosedFloatingPointRange r0 = r13.getRange()
            java.lang.Comparable r0 = r0.getStart()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r14 = kotlin.ranges.RangesKt.coerceAtLeast(r14, r0)
            kotlin.ranges.ClosedFloatingPointRange r0 = r13.getRange()
            java.lang.Comparable r0 = r0.getStart()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            kotlin.ranges.ClosedFloatingPointRange r2 = r13.getRange()
            java.lang.Comparable r2 = r2.getEndInclusive()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r2)
            int r2 = r13.getSteps()
            if (r2 <= 0) goto L42b
            float r14 = r14 - r0
            int r0 = r13.getSteps()
            int r0 = r0 + r3
            goto L42e
        L42b:
            float r14 = r14 - r0
            r0 = 20
        L42e:
            float r0 = (float) r0
            float r14 = r14 / r0
            if (r15 == 0) goto L433
            float r14 = -r14
        L433:
            kotlin.Function r15 = r7.getAction()
            kotlin.jvm.functions.Function1 r15 = (kotlin.jvm.functions.Function1) r15
            if (r15 == 0) goto L44e
            float r13 = r13.getCurrent()
            float r13 = r13 + r14
            java.lang.Float r13 = java.lang.Float.valueOf(r13)
            java.lang.Object r13 = r15.invoke(r13)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
        L44e:
            return r1
        L44f:
            androidx.compose.ui.layout.LayoutInfo r13 = r0.getLayoutInfo()
            androidx.compose.ui.layout.LayoutCoordinates r13 = r13.getCoordinates()
            androidx.compose.ui.geometry.Rect r13 = androidx.compose.ui.layout.LayoutCoordinatesKt.boundsInParent(r13)
            long r7 = r13.m3632getSizeNHjbRc()
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            java.lang.Float r13 = androidx.compose.ui.platform.SemanticsUtils_androidKt.getScrollViewportLength(r13)
            androidx.compose.ui.semantics.SemanticsConfiguration r3 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r9 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r9 = r9.getScrollBy()
            java.lang.Object r3 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r3, r9)
            androidx.compose.ui.semantics.AccessibilityAction r3 = (androidx.compose.ui.semantics.AccessibilityAction) r3
            if (r3 != 0) goto L47a
            return r1
        L47a:
            androidx.compose.ui.semantics.SemanticsConfiguration r9 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r10 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r10 = r10.getHorizontalScrollAxisRange()
            java.lang.Object r9 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r9, r10)
            androidx.compose.ui.semantics.ScrollAxisRange r9 = (androidx.compose.ui.semantics.ScrollAxisRange) r9
            r10 = 0
            if (r9 == 0) goto L52d
            if (r6 == 0) goto L52d
            if (r13 == 0) goto L496
            float r6 = r13.floatValue()
            goto L49a
        L496:
            float r6 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r7)
        L49a:
            if (r2 != 0) goto L49e
            if (r15 == 0) goto L49f
        L49e:
            float r6 = -r6
        L49f:
            boolean r11 = r9.getReverseScrolling()
            if (r11 == 0) goto L4a6
            float r6 = -r6
        L4a6:
            boolean r11 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$isRtl(r0)
            if (r11 == 0) goto L4b1
            if (r2 != 0) goto L4b0
            if (r4 == 0) goto L4b1
        L4b0:
            float r6 = -r6
        L4b1:
            boolean r2 = performActionHelper$canScroll(r9, r6)
            if (r2 == 0) goto L52d
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getPageLeft()
            boolean r13 = r13.contains(r14)
            if (r13 != 0) goto L4f3
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getPageRight()
            boolean r13 = r13.contains(r14)
            if (r13 == 0) goto L4d8
            goto L4f3
        L4d8:
            kotlin.Function r13 = r3.getAction()
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            if (r13 == 0) goto L52c
            java.lang.Float r14 = java.lang.Float.valueOf(r6)
            java.lang.Float r15 = java.lang.Float.valueOf(r10)
            java.lang.Object r13 = r13.invoke(r14, r15)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
            goto L52c
        L4f3:
            int r13 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r13 <= 0) goto L508
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getPageRight()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r14)
            androidx.compose.ui.semantics.AccessibilityAction r13 = (androidx.compose.ui.semantics.AccessibilityAction) r13
            goto L518
        L508:
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getPageLeft()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r14)
            androidx.compose.ui.semantics.AccessibilityAction r13 = (androidx.compose.ui.semantics.AccessibilityAction) r13
        L518:
            if (r13 == 0) goto L52c
            kotlin.Function r13 = r13.getAction()
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            if (r13 == 0) goto L52c
            java.lang.Object r13 = r13.invoke()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
        L52c:
            return r1
        L52d:
            androidx.compose.ui.semantics.SemanticsConfiguration r2 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r4 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r4 = r4.getVerticalScrollAxisRange()
            java.lang.Object r2 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r2, r4)
            androidx.compose.ui.semantics.ScrollAxisRange r2 = (androidx.compose.ui.semantics.ScrollAxisRange) r2
            if (r2 == 0) goto L5d3
            if (r14 == 0) goto L5d3
            if (r13 == 0) goto L548
            float r13 = r13.floatValue()
            goto L54c
        L548:
            float r13 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r7)
        L54c:
            if (r5 != 0) goto L550
            if (r15 == 0) goto L551
        L550:
            float r13 = -r13
        L551:
            boolean r14 = r2.getReverseScrolling()
            if (r14 == 0) goto L558
            float r13 = -r13
        L558:
            boolean r14 = performActionHelper$canScroll(r2, r13)
            if (r14 == 0) goto L5d3
            androidx.compose.ui.semantics.SemanticsConfiguration r14 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r15 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r15 = r15.getPageUp()
            boolean r14 = r14.contains(r15)
            if (r14 != 0) goto L59a
            androidx.compose.ui.semantics.SemanticsConfiguration r14 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r15 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r15 = r15.getPageDown()
            boolean r14 = r14.contains(r15)
            if (r14 == 0) goto L57f
            goto L59a
        L57f:
            kotlin.Function r14 = r3.getAction()
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            if (r14 == 0) goto L5d3
            java.lang.Float r15 = java.lang.Float.valueOf(r10)
            java.lang.Float r13 = java.lang.Float.valueOf(r13)
            java.lang.Object r13 = r14.invoke(r15, r13)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
            goto L5d3
        L59a:
            int r13 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r13 <= 0) goto L5af
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getPageDown()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r14)
            androidx.compose.ui.semantics.AccessibilityAction r13 = (androidx.compose.ui.semantics.AccessibilityAction) r13
            goto L5bf
        L5af:
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getPageUp()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r14)
            androidx.compose.ui.semantics.AccessibilityAction r13 = (androidx.compose.ui.semantics.AccessibilityAction) r13
        L5bf:
            if (r13 == 0) goto L5d3
            kotlin.Function r13 = r13.getAction()
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            if (r13 == 0) goto L5d3
            java.lang.Object r13 = r13.invoke()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
        L5d3:
            return r1
        L5d4:
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getOnLongClick()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r14)
            androidx.compose.ui.semantics.AccessibilityAction r13 = (androidx.compose.ui.semantics.AccessibilityAction) r13
            if (r13 == 0) goto L5f8
            kotlin.Function r13 = r13.getAction()
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            if (r13 == 0) goto L5f8
            java.lang.Object r13 = r13.invoke()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
        L5f8:
            return r1
        L5f9:
            androidx.compose.ui.semantics.SemanticsConfiguration r14 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r15 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r15 = r15.getOnClick()
            java.lang.Object r14 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r14, r15)
            androidx.compose.ui.semantics.AccessibilityAction r14 = (androidx.compose.ui.semantics.AccessibilityAction) r14
            if (r14 == 0) goto L61a
            kotlin.Function r14 = r14.getAction()
            kotlin.jvm.functions.Function0 r14 = (kotlin.jvm.functions.Function0) r14
            if (r14 == 0) goto L61a
            java.lang.Object r14 = r14.invoke()
            r2 = r14
            java.lang.Boolean r2 = (java.lang.Boolean) r2
        L61a:
            r8 = 12
            r9 = 0
            r5 = 1
            r6 = 0
            r7 = 0
            r3 = r12
            r4 = r13
            sendEventForVirtualView$default(r3, r4, r5, r6, r7, r8, r9)
            if (r2 == 0) goto L62b
            boolean r1 = r2.booleanValue()
        L62b:
            return r1
        L62c:
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r14 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getFocused()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r14)
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r3)
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r14)
            if (r13 == 0) goto L654
            androidx.compose.ui.platform.AndroidComposeView r13 = r12.view
            androidx.compose.ui.focus.FocusOwner r13 = r13.getFocusOwner()
            androidx.compose.ui.focus.FocusDirection$Companion r14 = androidx.compose.ui.focus.FocusDirection.Companion
            int r14 = r14.m3519getExitdhqQ8s()
            r13.mo3528clearFocusI7lrPNg(r1, r3, r3, r14)
            r1 = r3
        L654:
            return r1
        L655:
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getRequestFocus()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r14)
            androidx.compose.ui.semantics.AccessibilityAction r13 = (androidx.compose.ui.semantics.AccessibilityAction) r13
            if (r13 == 0) goto L679
            kotlin.Function r13 = r13.getAction()
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            if (r13 == 0) goto L679
            java.lang.Object r13 = r13.invoke()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
        L679:
            return r1
        L67a:
            r13 = -1
            if (r15 == 0) goto L684
            java.lang.String r14 = "ACTION_ARGUMENT_SELECTION_START_INT"
            int r14 = r15.getInt(r14, r13)
            goto L685
        L684:
            r14 = r13
        L685:
            if (r15 == 0) goto L68d
            java.lang.String r2 = "ACTION_ARGUMENT_SELECTION_END_INT"
            int r13 = r15.getInt(r2, r13)
        L68d:
            boolean r13 = r12.setAccessibilitySelection(r0, r14, r13, r1)
            if (r13 == 0) goto L6a5
            int r14 = r0.getId()
            int r1 = r12.semanticsNodeIdToAccessibilityVirtualNodeId(r14)
            r5 = 12
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r12
            sendEventForVirtualView$default(r0, r1, r2, r3, r4, r5, r6)
        L6a5:
            return r13
        L6a6:
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r0.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r14 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r14.getCopyText()
            java.lang.Object r13 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r13, r14)
            androidx.compose.ui.semantics.AccessibilityAction r13 = (androidx.compose.ui.semantics.AccessibilityAction) r13
            if (r13 == 0) goto L6ca
            kotlin.Function r13 = r13.getAction()
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            if (r13 == 0) goto L6ca
            java.lang.Object r13 = r13.invoke()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
        L6ca:
            return r1
        L6cb:
            if (r15 == 0) goto L6e1
            java.lang.String r13 = "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT"
            int r13 = r15.getInt(r13)
            java.lang.String r4 = "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN"
            boolean r15 = r15.getBoolean(r4)
            if (r14 != r2) goto L6dc
            r1 = r3
        L6dc:
            boolean r13 = r12.traverseAtGranularity(r0, r13, r1, r15)
            return r13
        L6e1:
            return r1
        L6e2:
            boolean r13 = r12.clearAccessibilityFocus(r13)
            return r13
        L6e7:
            boolean r13 = r12.requestAccessibilityFocus(r13)
            return r13
        L6ec:
            return r1
    }

    private static final boolean performActionHelper$canScroll(androidx.compose.ui.semantics.ScrollAxisRange r2, float r3) {
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L17
            kotlin.jvm.functions.Function0 r1 = r2.getValue()
            java.lang.Object r1 = r1.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 > 0) goto L3b
        L17:
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 <= 0) goto L3d
            kotlin.jvm.functions.Function0 r3 = r2.getValue()
            java.lang.Object r3 = r3.invoke()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            kotlin.jvm.functions.Function0 r2 = r2.getMaxValue()
            java.lang.Object r2 = r2.invoke()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 >= 0) goto L3d
        L3b:
            r2 = 1
            goto L3e
        L3d:
            r2 = 0
        L3e:
            return r2
    }

    private static final float performActionHelper$scrollDelta(float r2, float r3) {
            float r0 = java.lang.Math.signum(r2)
            float r1 = java.lang.Math.signum(r3)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L1b
            float r0 = java.lang.Math.abs(r2)
            float r1 = java.lang.Math.abs(r3)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L19
            goto L1c
        L19:
            r2 = r3
            goto L1c
        L1b:
            r2 = 0
        L1c:
            return r2
    }

    private final void populateAccessibilityNodeInfoProperties(int r17, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r18, androidx.compose.ui.semantics.SemanticsNode r19) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            java.lang.String r4 = "android.view.View"
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r2.setClassName(r4)
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r5 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getEditableText()
            boolean r4 = r4.contains(r5)
            java.lang.String r5 = "android.widget.EditText"
            if (r4 == 0) goto L27
            r4 = r5
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r2.setClassName(r4)
        L27:
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r6 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r6 = r6.getText()
            boolean r4 = r4.contains(r6)
            java.lang.String r6 = "android.widget.TextView"
            if (r4 == 0) goto L3f
            r4 = r6
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r2.setClassName(r4)
        L3f:
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r7 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r7 = r7.getRole()
            java.lang.Object r4 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r4, r7)
            androidx.compose.ui.semantics.Role r4 = (androidx.compose.ui.semantics.Role) r4
            if (r4 == 0) goto Le1
            r4.m5593unboximpl()
            boolean r7 = r19.isFake$ui_release()
            if (r7 != 0) goto L64
            java.util.List r7 = r19.getReplacedChildren$ui_release()
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto Ldd
        L64:
            androidx.compose.ui.semantics.Role$Companion r7 = androidx.compose.ui.semantics.Role.Companion
            int r7 = r7.m5600getTabo7Vup1c()
            int r8 = r4.m5593unboximpl()
            boolean r7 = androidx.compose.ui.semantics.Role.m5590equalsimpl0(r8, r7)
            if (r7 == 0) goto L8a
            androidx.compose.ui.platform.AndroidComposeView r7 = r0.view
            android.content.Context r7 = r7.getContext()
            android.content.res.Resources r7 = r7.getResources()
            int r8 = androidx.compose.ui.R.string.tab
            java.lang.String r7 = r7.getString(r8)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            r2.setRoleDescription(r7)
            goto Ldd
        L8a:
            androidx.compose.ui.semantics.Role$Companion r7 = androidx.compose.ui.semantics.Role.Companion
            int r7 = r7.m5599getSwitcho7Vup1c()
            int r8 = r4.m5593unboximpl()
            boolean r7 = androidx.compose.ui.semantics.Role.m5590equalsimpl0(r8, r7)
            if (r7 == 0) goto Lb0
            androidx.compose.ui.platform.AndroidComposeView r7 = r0.view
            android.content.Context r7 = r7.getContext()
            android.content.res.Resources r7 = r7.getResources()
            int r8 = androidx.compose.ui.R.string.switch_role
            java.lang.String r7 = r7.getString(r8)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            r2.setRoleDescription(r7)
            goto Ldd
        Lb0:
            int r7 = r4.m5593unboximpl()
            java.lang.String r7 = androidx.compose.ui.platform.SemanticsUtils_androidKt.m5567toLegacyClassNameV4PA4sw(r7)
            androidx.compose.ui.semantics.Role$Companion r8 = androidx.compose.ui.semantics.Role.Companion
            int r8 = r8.m5597getImageo7Vup1c()
            int r9 = r4.m5593unboximpl()
            boolean r8 = androidx.compose.ui.semantics.Role.m5590equalsimpl0(r9, r8)
            if (r8 == 0) goto Ld8
            boolean r8 = r19.isUnmergedLeafNode$ui_release()
            if (r8 != 0) goto Ld8
            androidx.compose.ui.semantics.SemanticsConfiguration r8 = r19.getUnmergedConfig$ui_release()
            boolean r8 = r8.isMergingSemanticsOfDescendants()
            if (r8 == 0) goto Ldd
        Ld8:
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            r2.setClassName(r7)
        Ldd:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
        Le1:
            androidx.compose.ui.semantics.SemanticsConfiguration r7 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r8 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r8 = r8.getSetText()
            boolean r7 = r7.contains(r8)
            if (r7 == 0) goto Lf6
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r2.setClassName(r5)
        Lf6:
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r7 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r7 = r7.getText()
            boolean r5 = r5.contains(r7)
            if (r5 == 0) goto L10b
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r2.setClassName(r6)
        L10b:
            androidx.compose.ui.platform.AndroidComposeView r5 = r0.view
            android.content.Context r5 = r5.getContext()
            java.lang.String r5 = r5.getPackageName()
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r2.setPackageName(r5)
            boolean r5 = androidx.compose.ui.platform.SemanticsUtils_androidKt.isImportantForAccessibility(r19)
            r2.setImportantForAccessibility(r5)
            java.util.List r5 = r19.getReplacedChildren$ui_release()
            int r6 = r5.size()
            r7 = 0
            r8 = r7
        L12b:
            r9 = -1
            if (r8 >= r6) goto L173
            java.lang.Object r10 = r5.get(r8)
            androidx.compose.ui.semantics.SemanticsNode r10 = (androidx.compose.ui.semantics.SemanticsNode) r10
            androidx.collection.IntObjectMap r11 = r16.getCurrentSemanticsNodes()
            int r12 = r10.getId()
            boolean r11 = r11.contains(r12)
            if (r11 == 0) goto L170
            androidx.compose.ui.platform.AndroidComposeView r11 = r0.view
            androidx.compose.ui.platform.AndroidViewsHandler r11 = r11.getAndroidViewsHandler$ui_release()
            java.util.HashMap r11 = r11.getLayoutNodeToHolder()
            androidx.compose.ui.node.LayoutNode r12 = r10.getLayoutNode$ui_release()
            java.lang.Object r11 = r11.get(r12)
            androidx.compose.ui.viewinterop.AndroidViewHolder r11 = (androidx.compose.ui.viewinterop.AndroidViewHolder) r11
            int r12 = r10.getId()
            if (r12 != r9) goto L15d
            goto L170
        L15d:
            if (r11 == 0) goto L165
            android.view.View r11 = (android.view.View) r11
            r2.addChild(r11)
            goto L170
        L165:
            androidx.compose.ui.platform.AndroidComposeView r9 = r0.view
            android.view.View r9 = (android.view.View) r9
            int r10 = r10.getId()
            r2.addChild(r9, r10)
        L170:
            int r8 = r8 + 1
            goto L12b
        L173:
            int r5 = r0.focusedVirtualViewId
            r6 = 1
            if (r1 != r5) goto L181
            r2.setAccessibilityFocused(r6)
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r5 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLEAR_ACCESSIBILITY_FOCUS
            r2.addAction(r5)
            goto L189
        L181:
            r2.setAccessibilityFocused(r7)
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r5 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_ACCESSIBILITY_FOCUS
            r2.addAction(r5)
        L189:
            r0.setText(r3, r2)
            r0.setContentInvalid(r3, r2)
            r0.setStateDescription(r3, r2)
            r0.setIsCheckable(r3, r2)
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r8 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r8 = r8.getToggleableState()
            java.lang.Object r5 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r5, r8)
            androidx.compose.ui.state.ToggleableState r5 = (androidx.compose.ui.state.ToggleableState) r5
            if (r5 == 0) goto L1ba
            androidx.compose.ui.state.ToggleableState r8 = androidx.compose.ui.state.ToggleableState.On
            if (r5 != r8) goto L1af
            r2.setChecked(r6)
            goto L1b6
        L1af:
            androidx.compose.ui.state.ToggleableState r8 = androidx.compose.ui.state.ToggleableState.Off
            if (r5 != r8) goto L1b6
            r2.setChecked(r7)
        L1b6:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L1ba:
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r8 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r8 = r8.getSelected()
            java.lang.Object r5 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r5, r8)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            if (r5 == 0) goto L1ef
            boolean r5 = r5.booleanValue()
            androidx.compose.ui.semantics.Role$Companion r8 = androidx.compose.ui.semantics.Role.Companion
            int r8 = r8.m5600getTabo7Vup1c()
            if (r4 != 0) goto L1da
            r8 = r7
            goto L1e2
        L1da:
            int r10 = r4.m5593unboximpl()
            boolean r8 = androidx.compose.ui.semantics.Role.m5590equalsimpl0(r10, r8)
        L1e2:
            if (r8 == 0) goto L1e8
            r2.setSelected(r5)
            goto L1eb
        L1e8:
            r2.setChecked(r5)
        L1eb:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L1ef:
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r19.getUnmergedConfig$ui_release()
            boolean r5 = r5.isMergingSemanticsOfDescendants()
            r8 = 0
            if (r5 == 0) goto L204
            java.util.List r5 = r19.getReplacedChildren$ui_release()
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L223
        L204:
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r10 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r10 = r10.getContentDescription()
            java.lang.Object r5 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r5, r10)
            java.util.List r5 = (java.util.List) r5
            if (r5 == 0) goto L21d
            java.lang.Object r5 = kotlin.collections.CollectionsKt.firstOrNull(r5)
            java.lang.String r5 = (java.lang.String) r5
            goto L21e
        L21d:
            r5 = r8
        L21e:
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r2.setContentDescription(r5)
        L223:
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r10 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r10 = r10.getTestTag()
            java.lang.Object r5 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r5, r10)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L268
            r10 = r3
        L236:
            if (r10 == 0) goto L262
            androidx.compose.ui.semantics.SemanticsConfiguration r11 = r10.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsPropertiesAndroid r12 = androidx.compose.ui.semantics.SemanticsPropertiesAndroid.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r12 = r12.getTestTagsAsResourceId()
            boolean r11 = r11.contains(r12)
            if (r11 == 0) goto L25d
            androidx.compose.ui.semantics.SemanticsConfiguration r10 = r10.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsPropertiesAndroid r11 = androidx.compose.ui.semantics.SemanticsPropertiesAndroid.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r11 = r11.getTestTagsAsResourceId()
            java.lang.Object r10 = r10.get(r11)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            goto L263
        L25d:
            androidx.compose.ui.semantics.SemanticsNode r10 = r10.getParent()
            goto L236
        L262:
            r10 = r7
        L263:
            if (r10 == 0) goto L268
            r2.setViewIdResourceName(r5)
        L268:
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r10 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r10 = r10.getHeading()
            java.lang.Object r5 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r5, r10)
            kotlin.Unit r5 = (kotlin.Unit) r5
            if (r5 == 0) goto L281
            r2.setHeading(r6)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L281:
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r10 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r10 = r10.getPassword()
            boolean r5 = r5.contains(r10)
            r2.setPassword(r5)
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r10 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r10 = r10.getIsEditable()
            boolean r5 = r5.contains(r10)
            r2.setEditable(r5)
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r10 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r10 = r10.getMaxTextLength()
            java.lang.Object r5 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r5, r10)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L2ba
            int r5 = r5.intValue()
            goto L2bb
        L2ba:
            r5 = r9
        L2bb:
            r2.setMaxTextLength(r5)
            boolean r5 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$enabled(r19)
            r2.setEnabled(r5)
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r10 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r10 = r10.getFocused()
            boolean r5 = r5.contains(r10)
            r2.setFocusable(r5)
            boolean r5 = r18.isFocusable()
            r10 = 2
            if (r5 == 0) goto L301
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r11 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r11 = r11.getFocused()
            java.lang.Object r5 = r5.get(r11)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r2.setFocused(r5)
            boolean r5 = r18.isFocused()
            if (r5 == 0) goto L2fe
            r2.addAction(r10)
            goto L301
        L2fe:
            r2.addAction(r6)
        L301:
            boolean r5 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$isVisible(r19)
            r2.setVisibleToUser(r5)
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r11 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r11 = r11.getLiveRegion()
            java.lang.Object r5 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r5, r11)
            androidx.compose.ui.semantics.LiveRegionMode r5 = (androidx.compose.ui.semantics.LiveRegionMode) r5
            if (r5 == 0) goto L33f
            int r5 = r5.m5584unboximpl()
            androidx.compose.ui.semantics.LiveRegionMode$Companion r11 = androidx.compose.ui.semantics.LiveRegionMode.Companion
            int r11 = r11.m5586getPolite0phEisY()
            boolean r11 = androidx.compose.ui.semantics.LiveRegionMode.m5581equalsimpl0(r5, r11)
            if (r11 == 0) goto L32c
        L32a:
            r10 = r6
            goto L338
        L32c:
            androidx.compose.ui.semantics.LiveRegionMode$Companion r11 = androidx.compose.ui.semantics.LiveRegionMode.Companion
            int r11 = r11.m5585getAssertive0phEisY()
            boolean r5 = androidx.compose.ui.semantics.LiveRegionMode.m5581equalsimpl0(r5, r11)
            if (r5 == 0) goto L32a
        L338:
            r2.setLiveRegion(r10)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L33f:
            r2.setClickable(r7)
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r10 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r10 = r10.getOnClick()
            java.lang.Object r5 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r5, r10)
            androidx.compose.ui.semantics.AccessibilityAction r5 = (androidx.compose.ui.semantics.AccessibilityAction) r5
            if (r5 == 0) goto L3c3
            androidx.compose.ui.semantics.SemanticsConfiguration r10 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r11 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r11 = r11.getSelected()
            java.lang.Object r10 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r10, r11)
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r6)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r11)
            androidx.compose.ui.semantics.Role$Companion r11 = androidx.compose.ui.semantics.Role.Companion
            int r11 = r11.m5600getTabo7Vup1c()
            if (r4 != 0) goto L374
            r11 = r7
            goto L37c
        L374:
            int r12 = r4.m5593unboximpl()
            boolean r11 = androidx.compose.ui.semantics.Role.m5590equalsimpl0(r12, r11)
        L37c:
            if (r11 != 0) goto L395
            androidx.compose.ui.semantics.Role$Companion r11 = androidx.compose.ui.semantics.Role.Companion
            int r11 = r11.m5598getRadioButtono7Vup1c()
            if (r4 != 0) goto L388
            r4 = r7
            goto L390
        L388:
            int r4 = r4.m5593unboximpl()
            boolean r4 = androidx.compose.ui.semantics.Role.m5590equalsimpl0(r4, r11)
        L390:
            if (r4 == 0) goto L393
            goto L395
        L393:
            r4 = r7
            goto L396
        L395:
            r4 = r6
        L396:
            if (r4 == 0) goto L39f
            if (r4 == 0) goto L39d
            if (r10 != 0) goto L39d
            goto L39f
        L39d:
            r4 = r7
            goto L3a0
        L39f:
            r4 = r6
        L3a0:
            r2.setClickable(r4)
            boolean r4 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$enabled(r19)
            if (r4 == 0) goto L3bf
            boolean r4 = r18.isClickable()
            if (r4 == 0) goto L3bf
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r4 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat
            java.lang.String r5 = r5.getLabel()
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r10 = 16
            r4.<init>(r10, r5)
            r2.addAction(r4)
        L3bf:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L3c3:
            r2.setLongClickable(r7)
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r5 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getOnLongClick()
            java.lang.Object r4 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r4, r5)
            androidx.compose.ui.semantics.AccessibilityAction r4 = (androidx.compose.ui.semantics.AccessibilityAction) r4
            if (r4 == 0) goto L3f5
            r2.setLongClickable(r6)
            boolean r5 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$enabled(r19)
            if (r5 == 0) goto L3f1
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r5 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat
            java.lang.String r4 = r4.getLabel()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r10 = 32
            r5.<init>(r10, r4)
            r2.addAction(r5)
        L3f1:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L3f5:
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r5 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getCopyText()
            java.lang.Object r4 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r4, r5)
            androidx.compose.ui.semantics.AccessibilityAction r4 = (androidx.compose.ui.semantics.AccessibilityAction) r4
            if (r4 == 0) goto L41b
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r5 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat
            java.lang.String r4 = r4.getLabel()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r10 = 16384(0x4000, float:2.2959E-41)
            r5.<init>(r10, r4)
            r2.addAction(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L41b:
            boolean r4 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$enabled(r19)
            if (r4 == 0) goto L4cd
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r5 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getSetText()
            java.lang.Object r4 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r4, r5)
            androidx.compose.ui.semantics.AccessibilityAction r4 = (androidx.compose.ui.semantics.AccessibilityAction) r4
            if (r4 == 0) goto L447
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r5 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat
            java.lang.String r4 = r4.getLabel()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r10 = 2097152(0x200000, float:2.938736E-39)
            r5.<init>(r10, r4)
            r2.addAction(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L447:
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r5 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getOnImeAction()
            java.lang.Object r4 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r4, r5)
            androidx.compose.ui.semantics.AccessibilityAction r4 = (androidx.compose.ui.semantics.AccessibilityAction) r4
            if (r4 == 0) goto L46e
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r5 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat
            java.lang.String r4 = r4.getLabel()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r10 = 16908372(0x1020054, float:2.3877464E-38)
            r5.<init>(r10, r4)
            r2.addAction(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L46e:
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r5 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getCutText()
            java.lang.Object r4 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r4, r5)
            androidx.compose.ui.semantics.AccessibilityAction r4 = (androidx.compose.ui.semantics.AccessibilityAction) r4
            if (r4 == 0) goto L494
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r5 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat
            java.lang.String r4 = r4.getLabel()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r10 = 65536(0x10000, float:9.1835E-41)
            r5.<init>(r10, r4)
            r2.addAction(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L494:
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r5 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getPasteText()
            java.lang.Object r4 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r4, r5)
            androidx.compose.ui.semantics.AccessibilityAction r4 = (androidx.compose.ui.semantics.AccessibilityAction) r4
            if (r4 == 0) goto L4cd
            boolean r5 = r18.isFocused()
            if (r5 == 0) goto L4c9
            androidx.compose.ui.platform.AndroidComposeView r5 = r0.view
            androidx.compose.ui.platform.AndroidClipboardManager r5 = r5.getClipboardManager()
            boolean r5 = r5.hasText()
            if (r5 == 0) goto L4c9
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r5 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat
            java.lang.String r4 = r4.getLabel()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r10 = 32768(0x8000, float:4.5918E-41)
            r5.<init>(r10, r4)
            r2.addAction(r5)
        L4c9:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L4cd:
            java.lang.String r4 = r0.getIterableTextForAccessibility(r3)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            if (r4 == 0) goto L4de
            int r4 = r4.length()
            if (r4 != 0) goto L4dc
            goto L4de
        L4dc:
            r4 = r7
            goto L4df
        L4de:
            r4 = r6
        L4df:
            if (r4 != 0) goto L55e
            int r4 = r0.getAccessibilitySelectionStart(r3)
            int r5 = r0.getAccessibilitySelectionEnd(r3)
            r2.setTextSelection(r4, r5)
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r5 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getSetSelection()
            java.lang.Object r4 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r4, r5)
            androidx.compose.ui.semantics.AccessibilityAction r4 = (androidx.compose.ui.semantics.AccessibilityAction) r4
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r5 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat
            if (r4 == 0) goto L505
            java.lang.String r4 = r4.getLabel()
            goto L506
        L505:
            r4 = r8
        L506:
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r10 = 131072(0x20000, float:1.83671E-40)
            r5.<init>(r10, r4)
            r2.addAction(r5)
            r4 = 256(0x100, float:3.59E-43)
            r2.addAction(r4)
            r4 = 512(0x200, float:7.17E-43)
            r2.addAction(r4)
            r4 = 11
            r2.setMovementGranularities(r4)
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r5 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getContentDescription()
            java.lang.Object r4 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r4, r5)
            java.util.List r4 = (java.util.List) r4
            java.util.Collection r4 = (java.util.Collection) r4
            if (r4 == 0) goto L53c
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L53a
            goto L53c
        L53a:
            r4 = r7
            goto L53d
        L53c:
            r4 = r6
        L53d:
            if (r4 == 0) goto L55e
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r5 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getGetTextLayoutResult()
            boolean r4 = r4.contains(r5)
            if (r4 == 0) goto L55e
            boolean r4 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$excludeLineAndPageGranularities(r19)
            if (r4 != 0) goto L55e
            int r4 = r18.getMovementGranularities()
            r4 = r4 | 20
            r2.setMovementGranularities(r4)
        L55e:
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 26
            if (r4 < r5) goto L5af
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.List r4 = (java.util.List) r4
            java.lang.String r5 = "androidx.compose.ui.semantics.id"
            r4.add(r5)
            java.lang.CharSequence r5 = r18.getText()
            if (r5 == 0) goto L57f
            int r5 = r5.length()
            if (r5 != 0) goto L57d
            goto L57f
        L57d:
            r5 = r7
            goto L580
        L57f:
            r5 = r6
        L580:
            if (r5 != 0) goto L597
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r10 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r10 = r10.getGetTextLayoutResult()
            boolean r5 = r5.contains(r10)
            if (r5 == 0) goto L597
            java.lang.String r5 = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY"
            r4.add(r5)
        L597:
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r10 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r10 = r10.getTestTag()
            boolean r5 = r5.contains(r10)
            if (r5 == 0) goto L5ac
            java.lang.String r5 = "androidx.compose.ui.semantics.testTag"
            r4.add(r5)
        L5ac:
            r2.setAvailableExtraData(r4)
        L5af:
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r5 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getProgressBarRangeInfo()
            java.lang.Object r4 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r4, r5)
            androidx.compose.ui.semantics.ProgressBarRangeInfo r4 = (androidx.compose.ui.semantics.ProgressBarRangeInfo) r4
            if (r4 == 0) goto L67f
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r10 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r10 = r10.getSetProgress()
            boolean r5 = r5.contains(r10)
            if (r5 == 0) goto L5d9
            java.lang.String r5 = "android.widget.SeekBar"
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r2.setClassName(r5)
            goto L5e0
        L5d9:
            java.lang.String r5 = "android.widget.ProgressBar"
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r2.setClassName(r5)
        L5e0:
            androidx.compose.ui.semantics.ProgressBarRangeInfo$Companion r5 = androidx.compose.ui.semantics.ProgressBarRangeInfo.Companion
            androidx.compose.ui.semantics.ProgressBarRangeInfo r5 = r5.getIndeterminate()
            if (r4 == r5) goto L60f
            kotlin.ranges.ClosedFloatingPointRange r5 = r4.getRange()
            java.lang.Comparable r5 = r5.getStart()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            kotlin.ranges.ClosedFloatingPointRange r10 = r4.getRange()
            java.lang.Comparable r10 = r10.getEndInclusive()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            float r11 = r4.getCurrent()
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$RangeInfoCompat r5 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.RangeInfoCompat.obtain(r6, r5, r10, r11)
            r2.setRangeInfo(r5)
        L60f:
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r10 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r10 = r10.getSetProgress()
            boolean r5 = r5.contains(r10)
            if (r5 == 0) goto L67f
            boolean r5 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$enabled(r19)
            if (r5 == 0) goto L67f
            float r5 = r4.getCurrent()
            kotlin.ranges.ClosedFloatingPointRange r10 = r4.getRange()
            java.lang.Comparable r10 = r10.getEndInclusive()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            kotlin.ranges.ClosedFloatingPointRange r11 = r4.getRange()
            java.lang.Comparable r11 = r11.getStart()
            java.lang.Number r11 = (java.lang.Number) r11
            float r11 = r11.floatValue()
            float r10 = kotlin.ranges.RangesKt.coerceAtLeast(r10, r11)
            int r5 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r5 >= 0) goto L652
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r5 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD
            r2.addAction(r5)
        L652:
            float r5 = r4.getCurrent()
            kotlin.ranges.ClosedFloatingPointRange r10 = r4.getRange()
            java.lang.Comparable r10 = r10.getStart()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            kotlin.ranges.ClosedFloatingPointRange r4 = r4.getRange()
            java.lang.Comparable r4 = r4.getEndInclusive()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r4 = kotlin.ranges.RangesKt.coerceAtMost(r10, r4)
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 <= 0) goto L67f
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r4 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD
            r2.addAction(r4)
        L67f:
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.Api24Impl.addSetProgressAction(r18, r19)
            androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt.setCollectionInfo(r3, r2)
            androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt.setCollectionItemInfo(r3, r2)
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r5 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getHorizontalScrollAxisRange()
            java.lang.Object r4 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r4, r5)
            androidx.compose.ui.semantics.ScrollAxisRange r4 = (androidx.compose.ui.semantics.ScrollAxisRange) r4
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r10 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r10 = r10.getScrollBy()
            java.lang.Object r5 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r5, r10)
            androidx.compose.ui.semantics.AccessibilityAction r5 = (androidx.compose.ui.semantics.AccessibilityAction) r5
            r10 = 0
            if (r4 == 0) goto L707
            if (r5 == 0) goto L707
            boolean r11 = androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt.hasCollectionInfo(r19)
            if (r11 != 0) goto L6ba
            java.lang.String r11 = "android.widget.HorizontalScrollView"
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            r2.setClassName(r11)
        L6ba:
            kotlin.jvm.functions.Function0 r11 = r4.getMaxValue()
            java.lang.Object r11 = r11.invoke()
            java.lang.Number r11 = (java.lang.Number) r11
            float r11 = r11.floatValue()
            int r11 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
            if (r11 <= 0) goto L6cf
            r2.setScrollable(r6)
        L6cf:
            boolean r11 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$enabled(r19)
            if (r11 == 0) goto L707
            boolean r11 = populateAccessibilityNodeInfoProperties$canScrollForward(r4)
            if (r11 == 0) goto L6ee
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r11 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD
            r2.addAction(r11)
            boolean r11 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$isRtl(r19)
            if (r11 != 0) goto L6e9
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r11 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_RIGHT
            goto L6eb
        L6e9:
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r11 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_LEFT
        L6eb:
            r2.addAction(r11)
        L6ee:
            boolean r4 = populateAccessibilityNodeInfoProperties$canScrollBackward(r4)
            if (r4 == 0) goto L707
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r4 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD
            r2.addAction(r4)
            boolean r4 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$isRtl(r19)
            if (r4 != 0) goto L702
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r4 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_LEFT
            goto L704
        L702:
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r4 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_RIGHT
        L704:
            r2.addAction(r4)
        L707:
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r11 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r11 = r11.getVerticalScrollAxisRange()
            java.lang.Object r4 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r4, r11)
            androidx.compose.ui.semantics.ScrollAxisRange r4 = (androidx.compose.ui.semantics.ScrollAxisRange) r4
            if (r4 == 0) goto L763
            if (r5 == 0) goto L763
            boolean r5 = androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt.hasCollectionInfo(r19)
            if (r5 != 0) goto L728
            java.lang.String r5 = "android.widget.ScrollView"
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r2.setClassName(r5)
        L728:
            kotlin.jvm.functions.Function0 r5 = r4.getMaxValue()
            java.lang.Object r5 = r5.invoke()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            int r5 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r5 <= 0) goto L73d
            r2.setScrollable(r6)
        L73d:
            boolean r5 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$enabled(r19)
            if (r5 == 0) goto L763
            boolean r5 = populateAccessibilityNodeInfoProperties$canScrollForward(r4)
            if (r5 == 0) goto L753
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r5 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD
            r2.addAction(r5)
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r5 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_DOWN
            r2.addAction(r5)
        L753:
            boolean r4 = populateAccessibilityNodeInfoProperties$canScrollBackward(r4)
            if (r4 == 0) goto L763
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r4 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD
            r2.addAction(r4)
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r4 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_UP
            r2.addAction(r4)
        L763:
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 29
            if (r4 < r5) goto L76c
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.Api29Impl.addPageActions(r18, r19)
        L76c:
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r5 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getPaneTitle()
            java.lang.Object r4 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r4, r5)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r2.setPaneTitle(r4)
            boolean r4 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$enabled(r19)
            if (r4 == 0) goto L92d
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r5 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getExpand()
            java.lang.Object r4 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r4, r5)
            androidx.compose.ui.semantics.AccessibilityAction r4 = (androidx.compose.ui.semantics.AccessibilityAction) r4
            if (r4 == 0) goto L7ab
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r5 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat
            java.lang.String r4 = r4.getLabel()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r10 = 262144(0x40000, float:3.67342E-40)
            r5.<init>(r10, r4)
            r2.addAction(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L7ab:
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r5 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getCollapse()
            java.lang.Object r4 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r4, r5)
            androidx.compose.ui.semantics.AccessibilityAction r4 = (androidx.compose.ui.semantics.AccessibilityAction) r4
            if (r4 == 0) goto L7d1
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r5 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat
            java.lang.String r4 = r4.getLabel()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r10 = 524288(0x80000, float:7.34684E-40)
            r5.<init>(r10, r4)
            r2.addAction(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L7d1:
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r5 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getDismiss()
            java.lang.Object r4 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r4, r5)
            androidx.compose.ui.semantics.AccessibilityAction r4 = (androidx.compose.ui.semantics.AccessibilityAction) r4
            if (r4 == 0) goto L7f7
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r5 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat
            java.lang.String r4 = r4.getLabel()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r10 = 1048576(0x100000, float:1.469368E-39)
            r5.<init>(r10, r4)
            r2.addAction(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L7f7:
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r5 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getCustomActions()
            boolean r4 = r4.contains(r5)
            if (r4 == 0) goto L92d
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r19.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r5 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getCustomActions()
            java.lang.Object r4 = r4.get(r5)
            java.util.List r4 = (java.util.List) r4
            int r5 = r4.size()
            androidx.collection.IntList r10 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.AccessibilityActionsResourceIds
            int r11 = r10.getSize()
            if (r5 >= r11) goto L90e
            androidx.collection.SparseArrayCompat r5 = new androidx.collection.SparseArrayCompat
            r5.<init>(r7, r6, r8)
            androidx.collection.MutableObjectIntMap r11 = androidx.collection.ObjectIntMapKt.mutableObjectIntMapOf()
            androidx.collection.SparseArrayCompat<androidx.collection.MutableObjectIntMap<java.lang.CharSequence>> r12 = r0.labelToActionId
            boolean r12 = r12.containsKey(r1)
            if (r12 == 0) goto L8d1
            androidx.collection.SparseArrayCompat<androidx.collection.MutableObjectIntMap<java.lang.CharSequence>> r12 = r0.labelToActionId
            java.lang.Object r12 = r12.get(r1)
            androidx.collection.MutableObjectIntMap r12 = (androidx.collection.MutableObjectIntMap) r12
            androidx.collection.MutableIntList r13 = new androidx.collection.MutableIntList
            r13.<init>(r7, r6, r8)
            int[] r6 = r10.content
            int r10 = r10._size
            r14 = r7
        L846:
            if (r14 >= r10) goto L850
            r15 = r6[r14]
            r13.add(r15)
            int r14 = r14 + 1
            goto L846
        L850:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.List r6 = (java.util.List) r6
            int r10 = r4.size()
            r14 = r7
        L85c:
            if (r14 >= r10) goto L8a1
            java.lang.Object r15 = r4.get(r14)
            androidx.compose.ui.semantics.CustomAccessibilityAction r15 = (androidx.compose.ui.semantics.CustomAccessibilityAction) r15
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12)
            java.lang.String r7 = r15.getLabel()
            boolean r7 = r12.contains(r7)
            if (r7 == 0) goto L899
            java.lang.String r7 = r15.getLabel()
            int r7 = r12.get(r7)
            java.lang.String r8 = r15.getLabel()
            r5.put(r7, r8)
            java.lang.String r8 = r15.getLabel()
            r11.set(r8, r7)
            r13.remove(r7)
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r8 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat
            java.lang.String r15 = r15.getLabel()
            java.lang.CharSequence r15 = (java.lang.CharSequence) r15
            r8.<init>(r7, r15)
            r2.addAction(r8)
            goto L89c
        L899:
            r6.add(r15)
        L89c:
            int r14 = r14 + 1
            r7 = 0
            r8 = 0
            goto L85c
        L8a1:
            int r4 = r6.size()
            r7 = 0
        L8a6:
            if (r7 >= r4) goto L903
            java.lang.Object r8 = r6.get(r7)
            androidx.compose.ui.semantics.CustomAccessibilityAction r8 = (androidx.compose.ui.semantics.CustomAccessibilityAction) r8
            int r10 = r13.get(r7)
            java.lang.String r12 = r8.getLabel()
            r5.put(r10, r12)
            java.lang.String r12 = r8.getLabel()
            r11.set(r12, r10)
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r12 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat
            java.lang.String r8 = r8.getLabel()
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            r12.<init>(r10, r8)
            r2.addAction(r12)
            int r7 = r7 + 1
            goto L8a6
        L8d1:
            int r6 = r4.size()
            r7 = 0
        L8d6:
            if (r7 >= r6) goto L903
            java.lang.Object r8 = r4.get(r7)
            androidx.compose.ui.semantics.CustomAccessibilityAction r8 = (androidx.compose.ui.semantics.CustomAccessibilityAction) r8
            androidx.collection.IntList r10 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.AccessibilityActionsResourceIds
            int r10 = r10.get(r7)
            java.lang.String r12 = r8.getLabel()
            r5.put(r10, r12)
            java.lang.String r12 = r8.getLabel()
            r11.set(r12, r10)
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r12 = new androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat
            java.lang.String r8 = r8.getLabel()
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            r12.<init>(r10, r8)
            r2.addAction(r12)
            int r7 = r7 + 1
            goto L8d6
        L903:
            androidx.collection.SparseArrayCompat<androidx.collection.SparseArrayCompat<java.lang.CharSequence>> r4 = r0.actionIdToLabel
            r4.put(r1, r5)
            androidx.collection.SparseArrayCompat<androidx.collection.MutableObjectIntMap<java.lang.CharSequence>> r4 = r0.labelToActionId
            r4.put(r1, r11)
            goto L92d
        L90e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Can't have more than "
            r2.<init>(r3)
            int r3 = r10.getSize()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = " custom actions for one widget"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L92d:
            boolean r3 = r0.isScreenReaderFocusable(r3)
            r2.setScreenReaderFocusable(r3)
            androidx.collection.MutableIntIntMap r3 = r0.idToBeforeMap
            int r3 = r3.getOrDefault(r1, r9)
            if (r3 == r9) goto L959
            androidx.compose.ui.platform.AndroidComposeView r4 = r0.view
            androidx.compose.ui.platform.AndroidViewsHandler r4 = r4.getAndroidViewsHandler$ui_release()
            android.view.View r4 = androidx.compose.ui.platform.SemanticsUtils_androidKt.semanticsIdToView(r4, r3)
            if (r4 == 0) goto L94c
            r2.setTraversalBefore(r4)
            goto L953
        L94c:
            androidx.compose.ui.platform.AndroidComposeView r4 = r0.view
            android.view.View r4 = (android.view.View) r4
            r2.setTraversalBefore(r4, r3)
        L953:
            java.lang.String r3 = r0.ExtraDataTestTraversalBeforeVal
            r4 = 0
            r0.addExtraDataToAccessibilityNodeInfoHelper(r1, r2, r3, r4)
        L959:
            androidx.collection.MutableIntIntMap r3 = r0.idToAfterMap
            int r3 = r3.getOrDefault(r1, r9)
            if (r3 == r9) goto L976
            androidx.compose.ui.platform.AndroidComposeView r4 = r0.view
            androidx.compose.ui.platform.AndroidViewsHandler r4 = r4.getAndroidViewsHandler$ui_release()
            android.view.View r3 = androidx.compose.ui.platform.SemanticsUtils_androidKt.semanticsIdToView(r4, r3)
            if (r3 == 0) goto L976
            r2.setTraversalAfter(r3)
            java.lang.String r3 = r0.ExtraDataTestTraversalAfterVal
            r4 = 0
            r0.addExtraDataToAccessibilityNodeInfoHelper(r1, r2, r3, r4)
        L976:
            return
    }

    private static final boolean populateAccessibilityNodeInfoProperties$canScrollBackward(androidx.compose.ui.semantics.ScrollAxisRange r2) {
            kotlin.jvm.functions.Function0 r0 = r2.getValue()
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L19
            boolean r0 = r2.getReverseScrolling()
            if (r0 == 0) goto L3f
        L19:
            kotlin.jvm.functions.Function0 r0 = r2.getValue()
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            kotlin.jvm.functions.Function0 r1 = r2.getMaxValue()
            java.lang.Object r1 = r1.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L41
            boolean r2 = r2.getReverseScrolling()
            if (r2 == 0) goto L41
        L3f:
            r2 = 1
            goto L42
        L41:
            r2 = 0
        L42:
            return r2
    }

    private static final boolean populateAccessibilityNodeInfoProperties$canScrollForward(androidx.compose.ui.semantics.ScrollAxisRange r2) {
            kotlin.jvm.functions.Function0 r0 = r2.getValue()
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            kotlin.jvm.functions.Function0 r1 = r2.getMaxValue()
            java.lang.Object r1 = r1.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L26
            boolean r0 = r2.getReverseScrolling()
            if (r0 == 0) goto L3f
        L26:
            kotlin.jvm.functions.Function0 r0 = r2.getValue()
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L41
            boolean r2 = r2.getReverseScrolling()
            if (r2 == 0) goto L41
        L3f:
            r2 = 1
            goto L42
        L41:
            r2 = 0
        L42:
            return r2
    }

    private final boolean registerScrollingId(int r8, java.util.List<androidx.compose.ui.platform.ScrollObservationScope> r9) {
            r7 = this;
            androidx.compose.ui.platform.ScrollObservationScope r9 = androidx.compose.ui.platform.SemanticsUtils_androidKt.findById(r9, r8)
            if (r9 == 0) goto L8
            r8 = 0
            goto L16
        L8:
            androidx.compose.ui.platform.ScrollObservationScope r9 = new androidx.compose.ui.platform.ScrollObservationScope
            java.util.List<androidx.compose.ui.platform.ScrollObservationScope> r2 = r7.scrollObservationScopes
            r5 = 0
            r6 = 0
            r3 = 0
            r4 = 0
            r0 = r9
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8 = 1
        L16:
            java.util.List<androidx.compose.ui.platform.ScrollObservationScope> r0 = r7.scrollObservationScopes
            r0.add(r9)
            return r8
    }

    private final boolean requestAccessibilityFocus(int r10) {
            r9 = this;
            boolean r0 = r9.isTouchExplorationEnabled()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r0 = r9.isAccessibilityFocused(r10)
            if (r0 != 0) goto L35
            int r3 = r9.focusedVirtualViewId
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 == r0) goto L1f
            r7 = 12
            r8 = 0
            r4 = 65536(0x10000, float:9.1835E-41)
            r5 = 0
            r6 = 0
            r2 = r9
            sendEventForVirtualView$default(r2, r3, r4, r5, r6, r7, r8)
        L1f:
            r9.focusedVirtualViewId = r10
            androidx.compose.ui.platform.AndroidComposeView r0 = r9.view
            r0.invalidate()
            r6 = 12
            r7 = 0
            r3 = 32768(0x8000, float:4.5918E-41)
            r4 = 0
            r5 = 0
            r1 = r9
            r2 = r10
            sendEventForVirtualView$default(r1, r2, r3, r4, r5, r6, r7)
            r10 = 1
            return r10
        L35:
            return r1
    }

    private final void scheduleScrollEventIfNeeded(androidx.compose.ui.platform.ScrollObservationScope r5) {
            r4 = this;
            boolean r0 = r5.isValidOwnerScope()
            if (r0 != 0) goto L7
            return
        L7:
            androidx.compose.ui.platform.AndroidComposeView r0 = r4.view
            androidx.compose.ui.node.OwnerSnapshotObserver r0 = r0.getSnapshotObserver()
            r1 = r5
            androidx.compose.ui.node.OwnerScope r1 = (androidx.compose.ui.node.OwnerScope) r1
            kotlin.jvm.functions.Function1<androidx.compose.ui.platform.ScrollObservationScope, kotlin.Unit> r2 = r4.scheduleScrollEventIfNeededLambda
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1 r3 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1
            r3.<init>(r5, r4)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r0.observeReads$ui_release(r1, r2, r3)
            return
    }

    private final java.util.Comparator<androidx.compose.ui.semantics.SemanticsNode> semanticComparator(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L5
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$RtlBoundsComparator r3 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.RtlBoundsComparator.INSTANCE
            goto L7
        L5:
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$LtrBoundsComparator r3 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.LtrBoundsComparator.INSTANCE
        L7:
            java.util.Comparator r3 = (java.util.Comparator) r3
            androidx.compose.ui.node.LayoutNode$Companion r0 = androidx.compose.ui.node.LayoutNode.Companion
            java.util.Comparator r0 = r0.getZComparator$ui_release()
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$semanticComparator$$inlined$thenBy$1 r1 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$semanticComparator$$inlined$thenBy$1
            r1.<init>(r3, r0)
            java.util.Comparator r1 = (java.util.Comparator) r1
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$semanticComparator$$inlined$thenBy$2 r3 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$semanticComparator$$inlined$thenBy$2
            r3.<init>(r1)
            java.util.Comparator r3 = (java.util.Comparator) r3
            return r3
    }

    private static final void semanticsChangeChecker$lambda$49(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r4) {
            java.lang.String r0 = "measureAndLayout"
            android.os.Trace.beginSection(r0)
            androidx.compose.ui.platform.AndroidComposeView r0 = r4.view     // Catch: java.lang.Throwable -> L29
            androidx.compose.ui.node.Owner r0 = (androidx.compose.ui.node.Owner) r0     // Catch: java.lang.Throwable -> L29
            r1 = 1
            r2 = 0
            r3 = 0
            androidx.compose.ui.node.Owner.measureAndLayout$default(r0, r3, r1, r2)     // Catch: java.lang.Throwable -> L29
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L29
            android.os.Trace.endSection()
            java.lang.String r0 = "checkForSemanticsChanges"
            android.os.Trace.beginSection(r0)
            r4.checkForSemanticsChanges()     // Catch: java.lang.Throwable -> L24
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L24
            android.os.Trace.endSection()
            r4.checkingForSemanticsChanges = r3
            return
        L24:
            r4 = move-exception
            android.os.Trace.endSection()
            throw r4
        L29:
            r4 = move-exception
            android.os.Trace.endSection()
            throw r4
    }

    private final int semanticsNodeIdToAccessibilityVirtualNodeId(int r2) {
            r1 = this;
            androidx.compose.ui.platform.AndroidComposeView r0 = r1.view
            androidx.compose.ui.semantics.SemanticsOwner r0 = r0.getSemanticsOwner()
            androidx.compose.ui.semantics.SemanticsNode r0 = r0.getUnmergedRootSemanticsNode()
            int r0 = r0.getId()
            if (r2 != r0) goto L11
            r2 = -1
        L11:
            return r2
    }

    private final void sendAccessibilitySemanticsStructureChangeEvents(androidx.compose.ui.semantics.SemanticsNode r17, androidx.compose.ui.platform.SemanticsNodeCopy r18) {
            r16 = this;
            r0 = r16
            androidx.collection.MutableIntSet r1 = androidx.collection.IntSetKt.mutableIntSetOf()
            java.util.List r2 = r17.getReplacedChildren$ui_release()
            int r3 = r2.size()
            r4 = 0
            r5 = r4
        L10:
            if (r5 >= r3) goto L46
            java.lang.Object r6 = r2.get(r5)
            androidx.compose.ui.semantics.SemanticsNode r6 = (androidx.compose.ui.semantics.SemanticsNode) r6
            androidx.collection.IntObjectMap r7 = r16.getCurrentSemanticsNodes()
            int r8 = r6.getId()
            boolean r7 = r7.contains(r8)
            if (r7 == 0) goto L43
            androidx.collection.MutableIntSet r7 = r18.getChildren()
            int r8 = r6.getId()
            boolean r7 = r7.contains(r8)
            if (r7 != 0) goto L3c
            androidx.compose.ui.node.LayoutNode r1 = r17.getLayoutNode$ui_release()
            r0.notifySubtreeAccessibilityStateChangedIfNeeded(r1)
            return
        L3c:
            int r6 = r6.getId()
            r1.add(r6)
        L43:
            int r5 = r5 + 1
            goto L10
        L46:
            androidx.collection.MutableIntSet r2 = r18.getChildren()
            androidx.collection.IntSet r2 = (androidx.collection.IntSet) r2
            int[] r3 = r2.elements
            long[] r2 = r2.metadata
            int r5 = r2.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L99
            r6 = r4
        L56:
            r7 = r2[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L94
            int r9 = r6 - r5
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = r4
        L70:
            if (r11 >= r9) goto L92
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L8e
            int r12 = r6 << 3
            int r12 = r12 + r11
            r12 = r3[r12]
            boolean r12 = r1.contains(r12)
            if (r12 != 0) goto L8e
            androidx.compose.ui.node.LayoutNode r1 = r17.getLayoutNode$ui_release()
            r0.notifySubtreeAccessibilityStateChangedIfNeeded(r1)
            return
        L8e:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L70
        L92:
            if (r9 != r10) goto L99
        L94:
            if (r6 == r5) goto L99
            int r6 = r6 + 1
            goto L56
        L99:
            java.util.List r1 = r17.getReplacedChildren$ui_release()
            int r2 = r1.size()
        La1:
            if (r4 >= r2) goto Lcc
            java.lang.Object r3 = r1.get(r4)
            androidx.compose.ui.semantics.SemanticsNode r3 = (androidx.compose.ui.semantics.SemanticsNode) r3
            androidx.collection.IntObjectMap r5 = r16.getCurrentSemanticsNodes()
            int r6 = r3.getId()
            boolean r5 = r5.contains(r6)
            if (r5 == 0) goto Lc9
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.SemanticsNodeCopy> r5 = r0.previousSemanticsNodes
            int r6 = r3.getId()
            java.lang.Object r5 = r5.get(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            androidx.compose.ui.platform.SemanticsNodeCopy r5 = (androidx.compose.ui.platform.SemanticsNodeCopy) r5
            r0.sendAccessibilitySemanticsStructureChangeEvents(r3, r5)
        Lc9:
            int r4 = r4 + 1
            goto La1
        Lcc:
            return
    }

    private final boolean sendEvent(android.view.accessibility.AccessibilityEvent r4) {
            r3 = this;
            boolean r0 = r3.isEnabled$ui_release()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r0 = r4.getEventType()
            r2 = 2048(0x800, float:2.87E-42)
            if (r0 == r2) goto L19
            int r0 = r4.getEventType()
            r2 = 32768(0x8000, float:4.5918E-41)
            if (r0 != r2) goto L1c
        L19:
            r0 = 1
            r3.sendingFocusAffectingEvent = r0
        L1c:
            kotlin.jvm.functions.Function1<? super android.view.accessibility.AccessibilityEvent, java.lang.Boolean> r0 = r3.onSendAccessibilityEvent     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r4 = r0.invoke(r4)     // Catch: java.lang.Throwable -> L2b
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: java.lang.Throwable -> L2b
            boolean r4 = r4.booleanValue()     // Catch: java.lang.Throwable -> L2b
            r3.sendingFocusAffectingEvent = r1
            return r4
        L2b:
            r4 = move-exception
            r3.sendingFocusAffectingEvent = r1
            throw r4
    }

    private final boolean sendEventForVirtualView(int r10, int r11, java.lang.Integer r12, java.util.List<java.lang.String> r13) {
            r9 = this;
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r10 == r0) goto L43
            boolean r0 = r9.isEnabled$ui_release()
            if (r0 != 0) goto Lb
            goto L43
        Lb:
            android.view.accessibility.AccessibilityEvent r10 = r9.createEvent(r10, r11)
            if (r12 == 0) goto L18
            int r11 = r12.intValue()
            r10.setContentChangeTypes(r11)
        L18:
            if (r13 == 0) goto L31
            java.lang.String r11 = ","
            r1 = r11
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r7 = 62
            r8 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r13
            java.lang.String r11 = androidx.compose.ui.util.ListUtilsKt.fastJoinToString$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            r10.setContentDescription(r11)
        L31:
            java.lang.String r11 = "sendEvent"
            android.os.Trace.beginSection(r11)
            boolean r10 = r9.sendEvent(r10)     // Catch: java.lang.Throwable -> L3e
            android.os.Trace.endSection()
            return r10
        L3e:
            r10 = move-exception
            android.os.Trace.endSection()
            throw r10
        L43:
            r10 = 0
            return r10
    }

    static /* synthetic */ boolean sendEventForVirtualView$default(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r1, int r2, int r3, java.lang.Integer r4, java.util.List r5, int r6, java.lang.Object r7) {
            r7 = r6 & 4
            r0 = 0
            if (r7 == 0) goto L6
            r4 = r0
        L6:
            r6 = r6 & 8
            if (r6 == 0) goto Lb
            r5 = r0
        Lb:
            boolean r1 = r1.sendEventForVirtualView(r2, r3, r4, r5)
            return r1
    }

    private final void sendPaneChangeEvents(int r2, int r3, java.lang.String r4) {
            r1 = this;
            int r2 = r1.semanticsNodeIdToAccessibilityVirtualNodeId(r2)
            r0 = 32
            android.view.accessibility.AccessibilityEvent r2 = r1.createEvent(r2, r0)
            r2.setContentChangeTypes(r3)
            if (r4 == 0) goto L16
            java.util.List r3 = r2.getText()
            r3.add(r4)
        L16:
            r1.sendEvent(r2)
            return
    }

    private final void sendPendingTextTraversedAtGranularityEvent(int r6) {
            r5 = this;
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$PendingTextTraversedEvent r0 = r5.pendingTextTraversedEvent
            if (r0 == 0) goto L5e
            androidx.compose.ui.semantics.SemanticsNode r1 = r0.getNode()
            int r1 = r1.getId()
            if (r6 == r1) goto Lf
            return
        Lf:
            long r1 = android.os.SystemClock.uptimeMillis()
            long r3 = r0.getTraverseTime()
            long r1 = r1 - r3
            r3 = 1000(0x3e8, double:4.94E-321)
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 > 0) goto L5e
            androidx.compose.ui.semantics.SemanticsNode r6 = r0.getNode()
            int r6 = r6.getId()
            int r6 = r5.semanticsNodeIdToAccessibilityVirtualNodeId(r6)
            r1 = 131072(0x20000, float:1.83671E-40)
            android.view.accessibility.AccessibilityEvent r6 = r5.createEvent(r6, r1)
            int r1 = r0.getFromIndex()
            r6.setFromIndex(r1)
            int r1 = r0.getToIndex()
            r6.setToIndex(r1)
            int r1 = r0.getAction()
            r6.setAction(r1)
            int r1 = r0.getGranularity()
            r6.setMovementGranularity(r1)
            java.util.List r1 = r6.getText()
            androidx.compose.ui.semantics.SemanticsNode r0 = r0.getNode()
            java.lang.String r0 = r5.getIterableTextForAccessibility(r0)
            r1.add(r0)
            r5.sendEvent(r6)
        L5e:
            r6 = 0
            r5.pendingTextTraversedEvent = r6
            return
    }

    private final void sendSemanticsPropertyChangeEvents(androidx.collection.IntObjectMap<androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds> r38) {
            r37 = this;
            r7 = r37
            r8 = r38
            java.util.ArrayList r9 = new java.util.ArrayList
            java.util.List<androidx.compose.ui.platform.ScrollObservationScope> r0 = r7.scrollObservationScopes
            java.util.Collection r0 = (java.util.Collection) r0
            r9.<init>(r0)
            java.util.List<androidx.compose.ui.platform.ScrollObservationScope> r0 = r7.scrollObservationScopes
            r0.clear()
            int[] r10 = r8.keys
            long[] r11 = r8.metadata
            int r0 = r11.length
            r12 = 2
            int r13 = r0 + (-2)
            if (r13 < 0) goto L67c
            r15 = 0
        L1d:
            r0 = r11[r15]
            long r2 = ~r0
            r4 = 7
            long r2 = r2 << r4
            long r2 = r2 & r0
            r4 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r2 = r2 & r4
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L669
            int r2 = r15 - r13
            int r2 = ~r2
            int r2 = r2 >>> 31
            r6 = 8
            int r5 = 8 - r2
            r16 = r0
            r4 = 0
        L39:
            if (r4 >= r5) goto L65e
            r0 = 255(0xff, double:1.26E-321)
            long r0 = r16 & r0
            r2 = 128(0x80, double:6.3E-322)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L644
            int r0 = r15 << 3
            int r0 = r0 + r4
            r3 = r10[r0]
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.SemanticsNodeCopy> r0 = r7.previousSemanticsNodes
            java.lang.Object r0 = r0.get(r3)
            r18 = r0
            androidx.compose.ui.platform.SemanticsNodeCopy r18 = (androidx.compose.ui.platform.SemanticsNodeCopy) r18
            if (r18 != 0) goto L61
            r27 = r5
            r24 = r9
            r28 = r10
            r8 = r12
            r9 = 0
            r12 = r4
            goto L636
        L61:
            java.lang.Object r0 = r8.get(r3)
            androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r0 = (androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds) r0
            r19 = 0
            if (r0 == 0) goto L71
            androidx.compose.ui.semantics.SemanticsNode r0 = r0.getSemanticsNode()
            r2 = r0
            goto L73
        L71:
            r2 = r19
        L73:
            if (r2 == 0) goto L639
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r2.getUnmergedConfig$ui_release()
            java.util.Iterator r20 = r0.iterator()
            r21 = 0
        L7f:
            boolean r0 = r20.hasNext()
            if (r0 == 0) goto L607
            java.lang.Object r0 = r20.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            androidx.compose.ui.semantics.SemanticsProperties r22 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r12 = r22.getHorizontalScrollAxisRange()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r12)
            if (r1 != 0) goto Lae
            java.lang.Object r1 = r0.getKey()
            androidx.compose.ui.semantics.SemanticsProperties r12 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r12 = r12.getVerticalScrollAxisRange()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r12)
            if (r1 == 0) goto Lac
            goto Lae
        Lac:
            r1 = 0
            goto Lb5
        Lae:
            r1 = r9
            java.util.List r1 = (java.util.List) r1
            boolean r1 = r7.registerScrollingId(r3, r1)
        Lb5:
            if (r1 != 0) goto Ld2
            java.lang.Object r1 = r0.getValue()
            androidx.compose.ui.semantics.SemanticsConfiguration r12 = r18.getUnmergedConfig()
            java.lang.Object r22 = r0.getKey()
            r14 = r22
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = (androidx.compose.ui.semantics.SemanticsPropertyKey) r14
            java.lang.Object r12 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r12, r14)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r12)
            if (r1 == 0) goto Ld2
            goto L102
        Ld2:
            java.lang.Object r1 = r0.getKey()
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = (androidx.compose.ui.semantics.SemanticsPropertyKey) r1
            androidx.compose.ui.semantics.SemanticsProperties r12 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r12 = r12.getPaneTitle()
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r12)
            if (r12 == 0) goto L10f
            java.lang.Object r0 = r0.getValue()
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            java.lang.String r0 = (java.lang.String) r0
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r18.getUnmergedConfig()
            androidx.compose.ui.semantics.SemanticsProperties r12 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r12 = r12.getPaneTitle()
            boolean r1 = r1.contains(r12)
            if (r1 == 0) goto L102
            r7.sendPaneChangeEvents(r3, r6, r0)
        L102:
            r25 = r2
            r14 = r3
            r12 = r4
            r27 = r5
        L108:
            r24 = r9
            r28 = r10
        L10c:
            r8 = 2
            goto L5ce
        L10f:
            androidx.compose.ui.semantics.SemanticsProperties r12 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r12 = r12.getStateDescription()
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r12)
            r14 = 1
            if (r12 == 0) goto L11e
            r12 = r14
            goto L128
        L11e:
            androidx.compose.ui.semantics.SemanticsProperties r12 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r12 = r12.getToggleableState()
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r12)
        L128:
            r22 = 64
            if (r12 == 0) goto L16a
            int r1 = r7.semanticsNodeIdToAccessibilityVirtualNodeId(r3)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r22)
            r14 = 8
            r22 = 0
            r23 = 2048(0x800, float:2.87E-42)
            r24 = 0
            r0 = r37
            r25 = r2
            r2 = r23
            r26 = r3
            r3 = r12
            r12 = r4
            r4 = r24
            r27 = r5
            r5 = r14
            r14 = r6
            r6 = r22
            sendEventForVirtualView$default(r0, r1, r2, r3, r4, r5, r6)
            r6 = r26
            int r1 = r7.semanticsNodeIdToAccessibilityVirtualNodeId(r6)
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r5 = 8
            r2 = 2048(0x800, float:2.87E-42)
            r4 = 0
            r0 = r37
            r14 = r6
            r6 = r22
            sendEventForVirtualView$default(r0, r1, r2, r3, r4, r5, r6)
            goto L108
        L16a:
            r25 = r2
            r12 = r4
            r27 = r5
            r2 = r14
            r14 = r3
            androidx.compose.ui.semantics.SemanticsProperties r3 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r3 = r3.getProgressBarRangeInfo()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r3 == 0) goto L1a5
            int r1 = r7.semanticsNodeIdToAccessibilityVirtualNodeId(r14)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r22)
            r5 = 8
            r22 = 0
            r2 = 2048(0x800, float:2.87E-42)
            r4 = 0
            r0 = r37
            r8 = r6
            r6 = r22
            sendEventForVirtualView$default(r0, r1, r2, r3, r4, r5, r6)
            int r1 = r7.semanticsNodeIdToAccessibilityVirtualNodeId(r14)
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r6 = 0
            r0 = r37
            sendEventForVirtualView$default(r0, r1, r2, r3, r4, r5, r6)
            goto L108
        L1a5:
            r8 = r6
            androidx.compose.ui.semantics.SemanticsProperties r3 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r3 = r3.getSelected()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            r4 = 4
            if (r3 == 0) goto L2ad
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r25.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getRole()
            java.lang.Object r0 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r0, r1)
            androidx.compose.ui.semantics.Role r0 = (androidx.compose.ui.semantics.Role) r0
            androidx.compose.ui.semantics.Role$Companion r1 = androidx.compose.ui.semantics.Role.Companion
            int r1 = r1.m5600getTabo7Vup1c()
            if (r0 != 0) goto L1cd
            r0 = 0
            goto L1d5
        L1cd:
            int r0 = r0.m5593unboximpl()
            boolean r0 = androidx.compose.ui.semantics.Role.m5590equalsimpl0(r0, r1)
        L1d5:
            if (r0 == 0) goto L28a
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r25.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getSelected()
            java.lang.Object r0 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r0, r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L274
            int r0 = r7.semanticsNodeIdToAccessibilityVirtualNodeId(r14)
            android.view.accessibility.AccessibilityEvent r0 = r7.createEvent(r0, r4)
            androidx.compose.ui.semantics.SemanticsNode r1 = r25.copyWithMergingEnabled$ui_release()
            androidx.compose.ui.semantics.SemanticsConfiguration r2 = r1.getConfig()
            androidx.compose.ui.semantics.SemanticsProperties r3 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r3 = r3.getContentDescription()
            java.lang.Object r2 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r2, r3)
            r28 = r2
            java.util.List r28 = (java.util.List) r28
            java.lang.String r2 = ","
            if (r28 == 0) goto L228
            r29 = r2
            java.lang.CharSequence r29 = (java.lang.CharSequence) r29
            r35 = 62
            r36 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            java.lang.String r3 = androidx.compose.ui.util.ListUtilsKt.fastJoinToString$default(r28, r29, r30, r31, r32, r33, r34, r35, r36)
            goto L22a
        L228:
            r3 = r19
        L22a:
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r1.getConfig()
            androidx.compose.ui.semantics.SemanticsProperties r4 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r4 = r4.getText()
            java.lang.Object r1 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r1, r4)
            r28 = r1
            java.util.List r28 = (java.util.List) r28
            if (r28 == 0) goto L255
            r29 = r2
            java.lang.CharSequence r29 = (java.lang.CharSequence) r29
            r35 = 62
            r36 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            java.lang.String r1 = androidx.compose.ui.util.ListUtilsKt.fastJoinToString$default(r28, r29, r30, r31, r32, r33, r34, r35, r36)
            goto L257
        L255:
            r1 = r19
        L257:
            if (r3 == 0) goto L262
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r0.setContentDescription(r3)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
        L262:
            if (r1 == 0) goto L26f
            java.util.List r2 = r0.getText()
            boolean r1 = r2.add(r1)
            java.lang.Boolean.valueOf(r1)
        L26f:
            r7.sendEvent(r0)
            goto L108
        L274:
            int r1 = r7.semanticsNodeIdToAccessibilityVirtualNodeId(r14)
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r5 = 8
            r6 = 0
            r2 = 2048(0x800, float:2.87E-42)
            r4 = 0
            r0 = r37
            sendEventForVirtualView$default(r0, r1, r2, r3, r4, r5, r6)
            goto L108
        L28a:
            int r1 = r7.semanticsNodeIdToAccessibilityVirtualNodeId(r14)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r22)
            r5 = 8
            r6 = 0
            r2 = 2048(0x800, float:2.87E-42)
            r4 = 0
            r0 = r37
            sendEventForVirtualView$default(r0, r1, r2, r3, r4, r5, r6)
            int r1 = r7.semanticsNodeIdToAccessibilityVirtualNodeId(r14)
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r0 = r37
            sendEventForVirtualView$default(r0, r1, r2, r3, r4, r5, r6)
            goto L108
        L2ad:
            androidx.compose.ui.semantics.SemanticsProperties r3 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r3 = r3.getContentDescription()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r3 == 0) goto L2d3
            int r1 = r7.semanticsNodeIdToAccessibilityVirtualNodeId(r14)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            java.lang.Object r0 = r0.getValue()
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
            java.util.List r0 = (java.util.List) r0
            r3 = 2048(0x800, float:2.87E-42)
            r7.sendEventForVirtualView(r1, r3, r2, r0)
            goto L108
        L2d3:
            androidx.compose.ui.semantics.SemanticsProperties r3 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r3 = r3.getEditableText()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            r4 = 100000(0x186a0, float:1.4013E-40)
            java.lang.String r5 = ""
            if (r3 == 0) goto L429
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r25.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r1 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getSetText()
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L40f
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r18.getUnmergedConfig()
            androidx.compose.ui.text.AnnotatedString r0 = r7.getTextForTextField(r0)
            if (r0 == 0) goto L301
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            goto L304
        L301:
            r0 = r5
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
        L304:
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r25.getUnmergedConfig$ui_release()
            androidx.compose.ui.text.AnnotatedString r1 = r7.getTextForTextField(r1)
            if (r1 == 0) goto L311
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            goto L314
        L311:
            r1 = r5
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
        L314:
            java.lang.CharSequence r5 = r7.trimToSize(r1, r4)
            int r3 = r0.length()
            int r4 = r1.length()
            int r6 = kotlin.ranges.RangesKt.coerceAtMost(r3, r4)
            r2 = 0
        L325:
            if (r2 >= r6) goto L33b
            char r8 = r0.charAt(r2)
            r24 = r9
            char r9 = r1.charAt(r2)
            if (r8 == r9) goto L334
            goto L33d
        L334:
            int r2 = r2 + 1
            r9 = r24
            r8 = 8
            goto L325
        L33b:
            r24 = r9
        L33d:
            r8 = 0
        L33e:
            int r9 = r6 - r2
            if (r8 >= r9) goto L35b
            int r9 = r3 + (-1)
            int r9 = r9 - r8
            char r9 = r0.charAt(r9)
            int r26 = r4 + (-1)
            r28 = r6
            int r6 = r26 - r8
            char r6 = r1.charAt(r6)
            if (r9 == r6) goto L356
            goto L35b
        L356:
            int r8 = r8 + 1
            r6 = r28
            goto L33e
        L35b:
            int r3 = r3 - r8
            int r3 = r3 - r2
            int r1 = r4 - r8
            int r1 = r1 - r2
            androidx.compose.ui.semantics.SemanticsConfiguration r6 = r18.getUnmergedConfig()
            androidx.compose.ui.semantics.SemanticsProperties r8 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r8 = r8.getPassword()
            boolean r6 = r6.contains(r8)
            androidx.compose.ui.semantics.SemanticsConfiguration r8 = r25.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r9 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r9 = r9.getPassword()
            boolean r8 = r8.contains(r9)
            androidx.compose.ui.semantics.SemanticsConfiguration r9 = r18.getUnmergedConfig()
            androidx.compose.ui.semantics.SemanticsProperties r26 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r28 = r10
            androidx.compose.ui.semantics.SemanticsPropertyKey r10 = r26.getEditableText()
            boolean r9 = r9.contains(r10)
            if (r9 == 0) goto L394
            if (r6 != 0) goto L394
            if (r8 == 0) goto L394
            r10 = 1
            goto L395
        L394:
            r10 = 0
        L395:
            if (r9 == 0) goto L39e
            if (r6 == 0) goto L39e
            if (r8 != 0) goto L39e
            r22 = 1
            goto L3a0
        L39e:
            r22 = 0
        L3a0:
            if (r10 != 0) goto L3c3
            if (r22 == 0) goto L3a5
            goto L3c3
        L3a5:
            int r4 = r7.semanticsNodeIdToAccessibilityVirtualNodeId(r14)
            r6 = 16
            android.view.accessibility.AccessibilityEvent r4 = r7.createEvent(r4, r6)
            r4.setFromIndex(r2)
            r4.setRemovedCount(r3)
            r4.setAddedCount(r1)
            r4.setBeforeText(r0)
            java.util.List r0 = r4.getText()
            r0.add(r5)
            goto L3da
        L3c3:
            int r1 = r7.semanticsNodeIdToAccessibilityVirtualNodeId(r14)
            r0 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0 = r37
            android.view.accessibility.AccessibilityEvent r4 = r0.createTextSelectionChangedEvent(r1, r2, r3, r4, r5)
        L3da:
            java.lang.String r0 = "android.widget.EditText"
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r4.setClassName(r0)
            r7.sendEvent(r4)
            if (r10 != 0) goto L3e8
            if (r22 == 0) goto L10c
        L3e8:
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r25.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getTextSelectionRange()
            java.lang.Object r0 = r0.get(r1)
            androidx.compose.ui.text.TextRange r0 = (androidx.compose.ui.text.TextRange) r0
            long r0 = r0.m5788unboximpl()
            int r2 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r0)
            r4.setFromIndex(r2)
            int r0 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r0)
            r4.setToIndex(r0)
            r7.sendEvent(r4)
            goto L10c
        L40f:
            r24 = r9
            r28 = r10
            int r1 = r7.semanticsNodeIdToAccessibilityVirtualNodeId(r14)
            r8 = 2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
            r5 = 8
            r6 = 0
            r2 = 2048(0x800, float:2.87E-42)
            r4 = 0
            r0 = r37
            sendEventForVirtualView$default(r0, r1, r2, r3, r4, r5, r6)
            goto L5ce
        L429:
            r24 = r9
            r28 = r10
            r8 = 2
            androidx.compose.ui.semantics.SemanticsProperties r2 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getTextSelectionRange()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r2 == 0) goto L498
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r25.getUnmergedConfig$ui_release()
            androidx.compose.ui.text.AnnotatedString r0 = r7.getTextForTextField(r0)
            if (r0 == 0) goto L44c
            java.lang.String r0 = r0.getText()
            if (r0 != 0) goto L44b
            goto L44c
        L44b:
            r5 = r0
        L44c:
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r25.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getTextSelectionRange()
            java.lang.Object r0 = r0.get(r1)
            androidx.compose.ui.text.TextRange r0 = (androidx.compose.ui.text.TextRange) r0
            long r0 = r0.m5788unboximpl()
            int r2 = r7.semanticsNodeIdToAccessibilityVirtualNodeId(r14)
            int r3 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r0 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r0)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            int r0 = r5.length()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            java.lang.CharSequence r5 = r7.trimToSize(r5, r4)
            r0 = r37
            r1 = r2
            r2 = r3
            r3 = r6
            r4 = r9
            android.view.accessibility.AccessibilityEvent r0 = r0.createTextSelectionChangedEvent(r1, r2, r3, r4, r5)
            r7.sendEvent(r0)
            int r0 = r25.getId()
            r7.sendPendingTextTraversedAtGranularityEvent(r0)
            goto L5ce
        L498:
            androidx.compose.ui.semantics.SemanticsProperties r2 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getHorizontalScrollAxisRange()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r2 == 0) goto L4a6
            r2 = 1
            goto L4b0
        L4a6:
            androidx.compose.ui.semantics.SemanticsProperties r2 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getVerticalScrollAxisRange()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
        L4b0:
            if (r2 == 0) goto L4ed
            androidx.compose.ui.node.LayoutNode r0 = r25.getLayoutNode$ui_release()
            r7.notifySubtreeAccessibilityStateChangedIfNeeded(r0)
            java.util.List<androidx.compose.ui.platform.ScrollObservationScope> r0 = r7.scrollObservationScopes
            androidx.compose.ui.platform.ScrollObservationScope r0 = androidx.compose.ui.platform.SemanticsUtils_androidKt.findById(r0, r14)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r25.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r2 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getHorizontalScrollAxisRange()
            java.lang.Object r1 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r1, r2)
            androidx.compose.ui.semantics.ScrollAxisRange r1 = (androidx.compose.ui.semantics.ScrollAxisRange) r1
            r0.setHorizontalScrollAxisRange(r1)
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r25.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r2 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getVerticalScrollAxisRange()
            java.lang.Object r1 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r1, r2)
            androidx.compose.ui.semantics.ScrollAxisRange r1 = (androidx.compose.ui.semantics.ScrollAxisRange) r1
            r0.setVerticalScrollAxisRange(r1)
            r7.scheduleScrollEventIfNeeded(r0)
            goto L5ce
        L4ed:
            androidx.compose.ui.semantics.SemanticsProperties r2 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getFocused()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r2 == 0) goto L535
            java.lang.Object r0 = r0.getValue()
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Boolean"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L51b
            int r0 = r25.getId()
            int r0 = r7.semanticsNodeIdToAccessibilityVirtualNodeId(r0)
            r1 = 8
            android.view.accessibility.AccessibilityEvent r0 = r7.createEvent(r0, r1)
            r7.sendEvent(r0)
        L51b:
            int r0 = r25.getId()
            int r1 = r7.semanticsNodeIdToAccessibilityVirtualNodeId(r0)
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r5 = 8
            r6 = 0
            r2 = 2048(0x800, float:2.87E-42)
            r4 = 0
            r0 = r37
            sendEventForVirtualView$default(r0, r1, r2, r3, r4, r5, r6)
            goto L5ce
        L535:
            androidx.compose.ui.semantics.SemanticsActions r2 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getCustomActions()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L5df
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r25.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r1 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getCustomActions()
            java.lang.Object r0 = r0.get(r1)
            java.util.List r0 = (java.util.List) r0
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r18.getUnmergedConfig()
            androidx.compose.ui.semantics.SemanticsActions r2 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getCustomActions()
            java.lang.Object r1 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r1, r2)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L5b7
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            java.util.Set r2 = (java.util.Set) r2
            int r3 = r0.size()
            r4 = 0
        L56f:
            if (r4 >= r3) goto L581
            java.lang.Object r5 = r0.get(r4)
            androidx.compose.ui.semantics.CustomAccessibilityAction r5 = (androidx.compose.ui.semantics.CustomAccessibilityAction) r5
            java.lang.String r5 = r5.getLabel()
            r2.add(r5)
            int r4 = r4 + 1
            goto L56f
        L581:
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.Set r0 = (java.util.Set) r0
            int r3 = r1.size()
            r4 = 0
        L58d:
            if (r4 >= r3) goto L59f
            java.lang.Object r5 = r1.get(r4)
            androidx.compose.ui.semantics.CustomAccessibilityAction r5 = (androidx.compose.ui.semantics.CustomAccessibilityAction) r5
            java.lang.String r5 = r5.getLabel()
            r0.add(r5)
            int r4 = r4 + 1
            goto L58d
        L59f:
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r2.containsAll(r1)
            if (r1 == 0) goto L5b4
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r0 = r0.containsAll(r2)
            if (r0 != 0) goto L5b1
            goto L5b4
        L5b1:
            r21 = 0
            goto L5ce
        L5b4:
            r21 = 1
            goto L5ce
        L5b7:
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L5ce
            r4 = r12
            r3 = r14
            r9 = r24
            r2 = r25
            r5 = r27
            r10 = r28
            r6 = 8
            r21 = 1
            goto L5da
        L5ce:
            r4 = r12
            r3 = r14
            r9 = r24
            r2 = r25
            r5 = r27
            r10 = r28
            r6 = 8
        L5da:
            r12 = r8
            r8 = r38
            goto L7f
        L5df:
            java.lang.Object r1 = r0.getValue()
            boolean r1 = r1 instanceof androidx.compose.ui.semantics.AccessibilityAction
            if (r1 == 0) goto L5b4
            java.lang.Object r1 = r0.getValue()
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            androidx.compose.ui.semantics.AccessibilityAction r1 = (androidx.compose.ui.semantics.AccessibilityAction) r1
            androidx.compose.ui.semantics.SemanticsConfiguration r2 = r18.getUnmergedConfig()
            java.lang.Object r0 = r0.getKey()
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = (androidx.compose.ui.semantics.SemanticsPropertyKey) r0
            java.lang.Object r0 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r2, r0)
            boolean r0 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$accessibilityEquals(r1, r0)
            if (r0 != 0) goto L5b1
            goto L5b4
        L607:
            r25 = r2
            r14 = r3
            r27 = r5
            r24 = r9
            r28 = r10
            r8 = r12
            r12 = r4
            if (r21 != 0) goto L61e
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r18.getUnmergedConfig()
            r1 = r25
            boolean r21 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$propertiesDeleted(r1, r0)
        L61e:
            if (r21 == 0) goto L635
            int r1 = r7.semanticsNodeIdToAccessibilityVirtualNodeId(r14)
            r9 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r9)
            r5 = 8
            r6 = 0
            r2 = 2048(0x800, float:2.87E-42)
            r4 = 0
            r0 = r37
            sendEventForVirtualView$default(r0, r1, r2, r3, r4, r5, r6)
            goto L636
        L635:
            r9 = 0
        L636:
            r0 = 8
            goto L64e
        L639:
            java.lang.String r0 = "no value for specified key"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        L644:
            r27 = r5
            r24 = r9
            r28 = r10
            r8 = r12
            r9 = 0
            r12 = r4
            r0 = r6
        L64e:
            long r16 = r16 >> r0
            int r4 = r12 + 1
            r6 = r0
            r12 = r8
            r9 = r24
            r5 = r27
            r10 = r28
            r8 = r38
            goto L39
        L65e:
            r0 = r6
            r24 = r9
            r28 = r10
            r8 = r12
            r9 = 0
            r6 = r5
            if (r6 != r0) goto L67c
            goto L66f
        L669:
            r24 = r9
            r28 = r10
            r8 = r12
            r9 = 0
        L66f:
            if (r15 == r13) goto L67c
            int r15 = r15 + 1
            r12 = r8
            r9 = r24
            r10 = r28
            r8 = r38
            goto L1d
        L67c:
            return
    }

    private final void sendSubtreeChangeAccessibilityEvents(androidx.compose.ui.node.LayoutNode r8, androidx.collection.MutableIntSet r9) {
            r7 = this;
            boolean r0 = r8.isAttached()
            if (r0 != 0) goto L7
            return
        L7:
            androidx.compose.ui.platform.AndroidComposeView r0 = r7.view
            androidx.compose.ui.platform.AndroidViewsHandler r0 = r0.getAndroidViewsHandler$ui_release()
            java.util.HashMap r0 = r0.getLayoutNodeToHolder()
            java.util.Map r0 = (java.util.Map) r0
            boolean r0 = r0.containsKey(r8)
            if (r0 == 0) goto L1a
            return
        L1a:
            androidx.compose.ui.node.NodeChain r0 = r8.getNodes$ui_release()
            r1 = 8
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            boolean r0 = r0.m5371hasH91voCI$ui_release(r1)
            if (r0 == 0) goto L2b
            goto L33
        L2b:
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$semanticsNode$1 r0 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$semanticsNode$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.node.LayoutNode r8 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$findClosestParentNode(r8, r0)
        L33:
            if (r8 == 0) goto L6d
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r8.getCollapsedSemantics$ui_release()
            if (r0 != 0) goto L3c
            goto L6d
        L3c:
            boolean r0 = r0.isMergingSemanticsOfDescendants()
            if (r0 != 0) goto L4d
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$1 r0 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$findClosestParentNode(r8, r0)
            if (r0 == 0) goto L4d
            r8 = r0
        L4d:
            if (r8 == 0) goto L6d
            int r8 = r8.getSemanticsId()
            boolean r9 = r9.add(r8)
            if (r9 != 0) goto L5a
            return
        L5a:
            int r1 = r7.semanticsNodeIdToAccessibilityVirtualNodeId(r8)
            r8 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
            r5 = 8
            r6 = 0
            r2 = 2048(0x800, float:2.87E-42)
            r4 = 0
            r0 = r7
            sendEventForVirtualView$default(r0, r1, r2, r3, r4, r5, r6)
        L6d:
            return
    }

    private final void sendTypeViewScrolledAccessibilityEvent(androidx.compose.ui.node.LayoutNode r4) {
            r3 = this;
            boolean r0 = r4.isAttached()
            if (r0 != 0) goto L7
            return
        L7:
            androidx.compose.ui.platform.AndroidComposeView r0 = r3.view
            androidx.compose.ui.platform.AndroidViewsHandler r0 = r0.getAndroidViewsHandler$ui_release()
            java.util.HashMap r0 = r0.getLayoutNodeToHolder()
            java.util.Map r0 = (java.util.Map) r0
            boolean r0 = r0.containsKey(r4)
            if (r0 == 0) goto L1a
            return
        L1a:
            int r4 = r4.getSemanticsId()
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.semantics.ScrollAxisRange> r0 = r3.pendingHorizontalScrollEvents
            java.lang.Object r0 = r0.get(r4)
            androidx.compose.ui.semantics.ScrollAxisRange r0 = (androidx.compose.ui.semantics.ScrollAxisRange) r0
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.semantics.ScrollAxisRange> r1 = r3.pendingVerticalScrollEvents
            java.lang.Object r1 = r1.get(r4)
            androidx.compose.ui.semantics.ScrollAxisRange r1 = (androidx.compose.ui.semantics.ScrollAxisRange) r1
            if (r0 != 0) goto L33
            if (r1 != 0) goto L33
            return
        L33:
            r2 = 4096(0x1000, float:5.74E-42)
            android.view.accessibility.AccessibilityEvent r4 = r3.createEvent(r4, r2)
            if (r0 == 0) goto L5f
            kotlin.jvm.functions.Function0 r2 = r0.getValue()
            java.lang.Object r2 = r2.invoke()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r2 = (int) r2
            r4.setScrollX(r2)
            kotlin.jvm.functions.Function0 r0 = r0.getMaxValue()
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (int) r0
            r4.setMaxScrollX(r0)
        L5f:
            if (r1 == 0) goto L85
            kotlin.jvm.functions.Function0 r0 = r1.getValue()
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (int) r0
            r4.setScrollY(r0)
            kotlin.jvm.functions.Function0 r0 = r1.getMaxValue()
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (int) r0
            r4.setMaxScrollY(r0)
        L85:
            r3.sendEvent(r4)
            return
    }

    private final boolean setAccessibilitySelection(androidx.compose.ui.semantics.SemanticsNode r9, int r10, int r11, boolean r12) {
            r8 = this;
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r9.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r1 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getSetSelection()
            boolean r0 = r0.contains(r1)
            r1 = 0
            if (r0 == 0) goto L46
            boolean r0 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$enabled(r9)
            if (r0 == 0) goto L46
            androidx.compose.ui.semantics.SemanticsConfiguration r9 = r9.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getSetSelection()
            java.lang.Object r9 = r9.get(r0)
            androidx.compose.ui.semantics.AccessibilityAction r9 = (androidx.compose.ui.semantics.AccessibilityAction) r9
            kotlin.Function r9 = r9.getAction()
            kotlin.jvm.functions.Function3 r9 = (kotlin.jvm.functions.Function3) r9
            if (r9 == 0) goto L45
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r12)
            java.lang.Object r9 = r9.invoke(r10, r11, r12)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r1 = r9.booleanValue()
        L45:
            return r1
        L46:
            if (r10 != r11) goto L4d
            int r12 = r8.accessibilityCursorPosition
            if (r11 != r12) goto L4d
            return r1
        L4d:
            java.lang.String r12 = r8.getIterableTextForAccessibility(r9)
            if (r12 != 0) goto L54
            return r1
        L54:
            if (r10 < 0) goto L5f
            if (r10 != r11) goto L5f
            int r0 = r12.length()
            if (r11 > r0) goto L5f
            goto L60
        L5f:
            r10 = -1
        L60:
            r8.accessibilityCursorPosition = r10
            r7 = r12
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            int r10 = r7.length()
            r11 = 1
            if (r10 <= 0) goto L6d
            r1 = r11
        L6d:
            int r10 = r9.getId()
            int r3 = r8.semanticsNodeIdToAccessibilityVirtualNodeId(r10)
            r10 = 0
            if (r1 == 0) goto L80
            int r0 = r8.accessibilityCursorPosition
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4 = r0
            goto L81
        L80:
            r4 = r10
        L81:
            if (r1 == 0) goto L8b
            int r0 = r8.accessibilityCursorPosition
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5 = r0
            goto L8c
        L8b:
            r5 = r10
        L8c:
            if (r1 == 0) goto L96
            int r10 = r12.length()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
        L96:
            r6 = r10
            r2 = r8
            android.view.accessibility.AccessibilityEvent r10 = r2.createTextSelectionChangedEvent(r3, r4, r5, r6, r7)
            r8.sendEvent(r10)
            int r9 = r9.getId()
            r8.sendPendingTextTraversedAtGranularityEvent(r9)
            return r11
    }

    private final void setContentInvalid(androidx.compose.ui.semantics.SemanticsNode r3, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r4) {
            r2 = this;
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r3.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getError()
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L27
            r0 = 1
            r4.setContentInvalid(r0)
            androidx.compose.ui.semantics.SemanticsConfiguration r3 = r3.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getError()
            java.lang.Object r3 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r3, r0)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r4.setError(r3)
        L27:
            return
    }

    private final void setIsCheckable(androidx.compose.ui.semantics.SemanticsNode r1, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r2) {
            r0 = this;
            boolean r1 = r0.getInfoIsCheckable(r1)
            r2.setCheckable(r1)
            return
    }

    private final void setStateDescription(androidx.compose.ui.semantics.SemanticsNode r1, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r2) {
            r0 = this;
            java.lang.String r1 = r0.getInfoStateDescriptionOrNull(r1)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2.setStateDescription(r1)
            return
    }

    private final void setText(androidx.compose.ui.semantics.SemanticsNode r1, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r2) {
            r0 = this;
            androidx.compose.ui.text.AnnotatedString r1 = r0.getInfoText(r1)
            if (r1 == 0) goto Lb
            android.text.SpannableString r1 = r0.toSpannableString(r1)
            goto Lc
        Lb:
            r1 = 0
        Lc:
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2.setText(r1)
            return
    }

    private final void setTraversalValues() {
            r6 = this;
            androidx.collection.MutableIntIntMap r0 = r6.idToBeforeMap
            r0.clear()
            androidx.collection.MutableIntIntMap r0 = r6.idToAfterMap
            r0.clear()
            androidx.collection.IntObjectMap r0 = r6.getCurrentSemanticsNodes()
            r1 = -1
            java.lang.Object r0 = r0.get(r1)
            androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r0 = (androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds) r0
            if (r0 == 0) goto L1c
            androidx.compose.ui.semantics.SemanticsNode r0 = r0.getSemanticsNode()
            goto L1d
        L1c:
            r0 = 0
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r1 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$isRtl(r0)
            r2 = 1
            androidx.compose.ui.semantics.SemanticsNode[] r3 = new androidx.compose.ui.semantics.SemanticsNode[r2]
            r4 = 0
            r3[r4] = r0
            java.util.List r0 = kotlin.collections.CollectionsKt.mutableListOf(r3)
            java.util.List r0 = r6.subtreeSortedByGeometryGrouping(r1, r0)
            int r1 = kotlin.collections.CollectionsKt.getLastIndex(r0)
            if (r2 > r1) goto L5d
        L38:
            int r3 = r2 + (-1)
            java.lang.Object r3 = r0.get(r3)
            androidx.compose.ui.semantics.SemanticsNode r3 = (androidx.compose.ui.semantics.SemanticsNode) r3
            int r3 = r3.getId()
            java.lang.Object r4 = r0.get(r2)
            androidx.compose.ui.semantics.SemanticsNode r4 = (androidx.compose.ui.semantics.SemanticsNode) r4
            int r4 = r4.getId()
            androidx.collection.MutableIntIntMap r5 = r6.idToBeforeMap
            r5.set(r3, r4)
            androidx.collection.MutableIntIntMap r5 = r6.idToAfterMap
            r5.set(r4, r3)
            if (r2 == r1) goto L5d
            int r2 = r2 + 1
            goto L38
        L5d:
            return
    }

    private final java.util.List<androidx.compose.ui.semantics.SemanticsNode> sortByGeometryGroupings(boolean r10, java.util.ArrayList<androidx.compose.ui.semantics.SemanticsNode> r11, androidx.collection.MutableIntObjectMap<java.util.List<androidx.compose.ui.semantics.SemanticsNode>> r12) {
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = r11
            java.util.List r1 = (java.util.List) r1
            int r1 = kotlin.collections.CollectionsKt.getLastIndex(r1)
            r2 = 0
            if (r1 < 0) goto L38
            r3 = r2
        L10:
            java.lang.Object r4 = r11.get(r3)
            androidx.compose.ui.semantics.SemanticsNode r4 = (androidx.compose.ui.semantics.SemanticsNode) r4
            if (r3 == 0) goto L1e
            boolean r5 = sortByGeometryGroupings$placedEntryRowOverlaps(r0, r4)
            if (r5 != 0) goto L33
        L1e:
            androidx.compose.ui.geometry.Rect r5 = r4.getBoundsInWindow()
            kotlin.Pair r6 = new kotlin.Pair
            r7 = 1
            androidx.compose.ui.semantics.SemanticsNode[] r7 = new androidx.compose.ui.semantics.SemanticsNode[r7]
            r7[r2] = r4
            java.util.List r4 = kotlin.collections.CollectionsKt.mutableListOf(r7)
            r6.<init>(r5, r4)
            r0.add(r6)
        L33:
            if (r3 == r1) goto L38
            int r3 = r3 + 1
            goto L10
        L38:
            java.util.List r0 = (java.util.List) r0
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$TopBottomBoundsComparator r11 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.TopBottomBoundsComparator.INSTANCE
            java.util.Comparator r11 = (java.util.Comparator) r11
            kotlin.collections.CollectionsKt.sortWith(r0, r11)
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            int r1 = r0.size()
            r3 = r2
        L4b:
            if (r3 >= r1) goto L85
            java.lang.Object r4 = r0.get(r3)
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r5 = r4.getSecond()
            java.util.List r5 = (java.util.List) r5
            if (r10 == 0) goto L5e
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$RtlBoundsComparator r6 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.RtlBoundsComparator.INSTANCE
            goto L60
        L5e:
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$LtrBoundsComparator r6 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.LtrBoundsComparator.INSTANCE
        L60:
            java.util.Comparator r6 = (java.util.Comparator) r6
            androidx.compose.ui.node.LayoutNode$Companion r7 = androidx.compose.ui.node.LayoutNode.Companion
            java.util.Comparator r7 = r7.getZComparator$ui_release()
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$semanticComparator$$inlined$thenBy$1 r8 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$semanticComparator$$inlined$thenBy$1
            r8.<init>(r6, r7)
            java.util.Comparator r8 = (java.util.Comparator) r8
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$semanticComparator$$inlined$thenBy$2 r6 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$semanticComparator$$inlined$thenBy$2
            r6.<init>(r8)
            java.util.Comparator r6 = (java.util.Comparator) r6
            kotlin.collections.CollectionsKt.sortWith(r5, r6)
            java.lang.Object r4 = r4.getSecond()
            java.util.Collection r4 = (java.util.Collection) r4
            r11.addAll(r4)
            int r3 = r3 + 1
            goto L4b
        L85:
            r10 = r11
            java.util.List r10 = (java.util.List) r10
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sortByGeometryGroupings$2 r0 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sortByGeometryGroupings$2.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda0 r1 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda0
            r1.<init>(r0)
            kotlin.collections.CollectionsKt.sortWith(r10, r1)
        L94:
            int r0 = kotlin.collections.CollectionsKt.getLastIndex(r10)
            if (r2 > r0) goto Lcd
            java.lang.Object r0 = r11.get(r2)
            androidx.compose.ui.semantics.SemanticsNode r0 = (androidx.compose.ui.semantics.SemanticsNode) r0
            int r0 = r0.getId()
            java.lang.Object r0 = r12.get(r0)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto Lca
            java.lang.Object r1 = r11.get(r2)
            androidx.compose.ui.semantics.SemanticsNode r1 = (androidx.compose.ui.semantics.SemanticsNode) r1
            boolean r1 = r9.isScreenReaderFocusable(r1)
            if (r1 != 0) goto Lbc
            r11.remove(r2)
            goto Lbe
        Lbc:
            int r2 = r2 + 1
        Lbe:
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            r11.addAll(r2, r1)
            int r0 = r0.size()
            int r2 = r2 + r0
            goto L94
        Lca:
            int r2 = r2 + 1
            goto L94
        Lcd:
            return r10
    }

    static /* synthetic */ java.util.List sortByGeometryGroupings$default(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0, boolean r1, java.util.ArrayList r2, androidx.collection.MutableIntObjectMap r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto L8
            androidx.collection.MutableIntObjectMap r3 = androidx.collection.IntObjectMapKt.mutableIntObjectMapOf()
        L8:
            java.util.List r0 = r0.sortByGeometryGroupings(r1, r2, r3)
            return r0
    }

    private static final int sortByGeometryGroupings$lambda$7(kotlin.jvm.functions.Function2 r0, java.lang.Object r1, java.lang.Object r2) {
            java.lang.Object r0 = r0.invoke(r1, r2)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            return r0
    }

    private static final boolean sortByGeometryGroupings$placedEntryRowOverlaps(java.util.ArrayList<kotlin.Pair<androidx.compose.ui.geometry.Rect, java.util.List<androidx.compose.ui.semantics.SemanticsNode>>> r10, androidx.compose.ui.semantics.SemanticsNode r11) {
            androidx.compose.ui.geometry.Rect r0 = r11.getBoundsInWindow()
            float r0 = r0.getTop()
            androidx.compose.ui.geometry.Rect r1 = r11.getBoundsInWindow()
            float r1 = r1.getBottom()
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r3 = 1
            r4 = 0
            if (r2 < 0) goto L18
            r2 = r3
            goto L19
        L18:
            r2 = r4
        L19:
            r5 = r10
            java.util.List r5 = (java.util.List) r5
            int r5 = kotlin.collections.CollectionsKt.getLastIndex(r5)
            if (r5 < 0) goto L84
            r6 = r4
        L23:
            java.lang.Object r7 = r10.get(r6)
            kotlin.Pair r7 = (kotlin.Pair) r7
            java.lang.Object r7 = r7.getFirst()
            androidx.compose.ui.geometry.Rect r7 = (androidx.compose.ui.geometry.Rect) r7
            float r8 = r7.getTop()
            float r9 = r7.getBottom()
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 < 0) goto L3d
            r8 = r3
            goto L3e
        L3d:
            r8 = r4
        L3e:
            if (r2 != 0) goto L7f
            if (r8 != 0) goto L7f
            float r8 = r7.getTop()
            float r8 = java.lang.Math.max(r0, r8)
            float r9 = r7.getBottom()
            float r9 = java.lang.Math.min(r1, r9)
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 >= 0) goto L7f
            r2 = 0
            r4 = 2139095040(0x7f800000, float:Infinity)
            androidx.compose.ui.geometry.Rect r0 = r7.intersect(r2, r0, r4, r1)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Object r2 = r10.get(r6)
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r2 = r2.getSecond()
            r1.<init>(r0, r2)
            r10.set(r6, r1)
            java.lang.Object r10 = r10.get(r6)
            kotlin.Pair r10 = (kotlin.Pair) r10
            java.lang.Object r10 = r10.getSecond()
            java.util.List r10 = (java.util.List) r10
            r10.add(r11)
            return r3
        L7f:
            if (r6 == r5) goto L84
            int r6 = r6 + 1
            goto L23
        L84:
            return r4
    }

    private final java.util.List<androidx.compose.ui.semantics.SemanticsNode> subtreeSortedByGeometryGrouping(boolean r6, java.util.List<androidx.compose.ui.semantics.SemanticsNode> r7) {
            r5 = this;
            androidx.collection.MutableIntObjectMap r0 = androidx.collection.IntObjectMapKt.mutableIntObjectMapOf()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            int r2 = r7.size()
            r3 = 0
        Le:
            if (r3 >= r2) goto L1c
            java.lang.Object r4 = r7.get(r3)
            androidx.compose.ui.semantics.SemanticsNode r4 = (androidx.compose.ui.semantics.SemanticsNode) r4
            r5.geometryDepthFirstSearch(r4, r1, r0)
            int r3 = r3 + 1
            goto Le
        L1c:
            java.util.List r6 = r5.sortByGeometryGroupings(r6, r1, r0)
            return r6
    }

    private final android.graphics.RectF toScreenCoords(androidx.compose.ui.semantics.SemanticsNode r5, androidx.compose.ui.geometry.Rect r6) {
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            long r1 = r5.m5602getPositionInRootF1C5BW0()
            androidx.compose.ui.geometry.Rect r6 = r6.m3636translatek4lQ0M(r1)
            androidx.compose.ui.geometry.Rect r5 = r5.getBoundsInRoot()
            boolean r1 = r6.overlaps(r5)
            if (r1 == 0) goto L1b
            androidx.compose.ui.geometry.Rect r5 = r6.intersect(r5)
            goto L1c
        L1b:
            r5 = r0
        L1c:
            if (r5 == 0) goto L58
            androidx.compose.ui.platform.AndroidComposeView r6 = r4.view
            float r0 = r5.getLeft()
            float r1 = r5.getTop()
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            long r0 = r6.mo5128localToScreenMKHz9U(r0)
            androidx.compose.ui.platform.AndroidComposeView r6 = r4.view
            float r2 = r5.getRight()
            float r5 = r5.getBottom()
            long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r2, r5)
            long r5 = r6.mo5128localToScreenMKHz9U(r2)
            android.graphics.RectF r2 = new android.graphics.RectF
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r5)
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
            r2.<init>(r3, r0, r1, r5)
            r0 = r2
        L58:
            return r0
    }

    private final android.text.SpannableString toSpannableString(androidx.compose.ui.text.AnnotatedString r4) {
            r3 = this;
            androidx.compose.ui.platform.AndroidComposeView r0 = r3.view
            androidx.compose.ui.text.font.FontFamily$Resolver r0 = r0.getFontFamilyResolver()
            androidx.compose.ui.platform.AndroidComposeView r1 = r3.view
            androidx.compose.ui.unit.Density r1 = r1.getDensity()
            androidx.compose.ui.text.platform.URLSpanCache r2 = r3.urlSpanCache
            android.text.SpannableString r4 = androidx.compose.ui.text.platform.AndroidAccessibilitySpannableString_androidKt.toAccessibilitySpannableString(r4, r1, r0, r2)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r0 = 100000(0x186a0, float:1.4013E-40)
            java.lang.CharSequence r4 = r3.trimToSize(r4, r0)
            android.text.SpannableString r4 = (android.text.SpannableString) r4
            return r4
    }

    private static final void touchExplorationStateListener$lambda$1(androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r1, boolean r2) {
            android.view.accessibility.AccessibilityManager r2 = r1.accessibilityManager
            r0 = -1
            java.util.List r2 = r2.getEnabledAccessibilityServiceList(r0)
            r1.enabledServices = r2
            return
    }

    private final boolean traverseAtGranularity(androidx.compose.ui.semantics.SemanticsNode r14, int r15, boolean r16, boolean r17) {
            r13 = this;
            r0 = r13
            int r1 = r14.getId()
            java.lang.Integer r2 = r0.previousTraversedNode
            r3 = -1
            if (r2 != 0) goto Lb
            goto L11
        Lb:
            int r2 = r2.intValue()
            if (r1 == r2) goto L1d
        L11:
            r0.accessibilityCursorPosition = r3
            int r1 = r14.getId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.previousTraversedNode = r1
        L1d:
            java.lang.String r1 = r13.getIterableTextForAccessibility(r14)
            r2 = r1
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r4 = 0
            if (r2 == 0) goto L92
            int r2 = r2.length()
            if (r2 != 0) goto L2f
            goto L92
        L2f:
            androidx.compose.ui.platform.AccessibilityIterators$TextSegmentIterator r2 = r13.getIteratorForGranularity(r14, r15)
            if (r2 != 0) goto L36
            return r4
        L36:
            int r5 = r13.getAccessibilitySelectionEnd(r14)
            if (r5 != r3) goto L45
            if (r16 == 0) goto L40
            r5 = r4
            goto L45
        L40:
            int r1 = r1.length()
            r5 = r1
        L45:
            if (r16 == 0) goto L4c
            int[] r1 = r2.following(r5)
            goto L50
        L4c:
            int[] r1 = r2.preceding(r5)
        L50:
            if (r1 != 0) goto L53
            return r4
        L53:
            r9 = r1[r4]
            r2 = 1
            r10 = r1[r2]
            if (r17 == 0) goto L71
            boolean r1 = r13.isAccessibilitySelectionExtendable(r14)
            if (r1 == 0) goto L71
            int r1 = r13.getAccessibilitySelectionStart(r14)
            if (r1 != r3) goto L6b
            if (r16 == 0) goto L6a
            r1 = r9
            goto L6b
        L6a:
            r1 = r10
        L6b:
            if (r16 == 0) goto L6f
            r3 = r10
            goto L77
        L6f:
            r3 = r9
            goto L77
        L71:
            if (r16 == 0) goto L75
            r1 = r10
            goto L76
        L75:
            r1 = r9
        L76:
            r3 = r1
        L77:
            if (r16 == 0) goto L7c
            r4 = 256(0x100, float:3.59E-43)
            goto L7e
        L7c:
            r4 = 512(0x200, float:7.17E-43)
        L7e:
            r7 = r4
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$PendingTextTraversedEvent r4 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$PendingTextTraversedEvent
            long r11 = android.os.SystemClock.uptimeMillis()
            r5 = r4
            r6 = r14
            r8 = r15
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r0.pendingTextTraversedEvent = r4
            r4 = r14
            r13.setAccessibilitySelection(r14, r1, r3, r2)
            return r2
        L92:
            return r4
    }

    private final <T extends java.lang.CharSequence> T trimToSize(T r3, int r4) {
            r2 = this;
            if (r4 <= 0) goto L34
            if (r3 == 0) goto L33
            int r0 = r3.length()
            if (r0 != 0) goto Lb
            goto L33
        Lb:
            int r0 = r3.length()
            if (r0 > r4) goto L12
            goto L33
        L12:
            int r0 = r4 + (-1)
            char r1 = r3.charAt(r0)
            boolean r1 = java.lang.Character.isHighSurrogate(r1)
            if (r1 == 0) goto L29
            char r1 = r3.charAt(r4)
            boolean r1 = java.lang.Character.isLowSurrogate(r1)
            if (r1 == 0) goto L29
            r4 = r0
        L29:
            r0 = 0
            java.lang.CharSequence r3 = r3.subSequence(r0, r4)
            java.lang.String r4 = "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
        L33:
            return r3
        L34:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "size should be greater than 0"
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    private final void updateHoveredVirtualView(int r10) {
            r9 = this;
            int r1 = r9.hoveredVirtualViewId
            if (r1 != r10) goto L5
            return
        L5:
            r9.hoveredVirtualViewId = r10
            r7 = 12
            r8 = 0
            r4 = 128(0x80, float:1.8E-43)
            r5 = 0
            r6 = 0
            r2 = r9
            r3 = r10
            sendEventForVirtualView$default(r2, r3, r4, r5, r6, r7, r8)
            r5 = 12
            r2 = 256(0x100, float:3.59E-43)
            r3 = 0
            r4 = 0
            r0 = r9
            sendEventForVirtualView$default(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    private final void updateSemanticsNodesCopyAndPanes() {
            r22 = this;
            r0 = r22
            androidx.collection.MutableIntSet r1 = new androidx.collection.MutableIntSet
            r2 = 0
            r3 = 1
            r4 = 0
            r1.<init>(r2, r3, r4)
            androidx.collection.MutableIntSet r3 = r0.paneDisplayed
            androidx.collection.IntSet r3 = (androidx.collection.IntSet) r3
            int[] r5 = r3.elements
            long[] r3 = r3.metadata
            int r6 = r3.length
            int r6 = r6 + (-2)
            r7 = 128(0x80, double:6.3E-322)
            r9 = 255(0xff, double:1.26E-321)
            r11 = 7
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r14 = 8
            if (r6 < 0) goto La9
            r15 = r2
            r17 = r5
        L26:
            r4 = r3[r15]
            r18 = r3
            long r2 = ~r4
            long r2 = r2 << r11
            long r2 = r2 & r4
            long r2 = r2 & r12
            int r2 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r2 == 0) goto L9c
            int r2 = r15 - r6
            int r2 = ~r2
            int r2 = r2 >>> 31
            int r2 = 8 - r2
            r3 = 0
        L3a:
            if (r3 >= r2) goto L9a
            long r19 = r4 & r9
            int r19 = (r19 > r7 ? 1 : (r19 == r7 ? 0 : -1))
            if (r19 >= 0) goto L92
            int r19 = r15 << 3
            int r19 = r19 + r3
            r7 = r17[r19]
            androidx.collection.IntObjectMap r8 = r22.getCurrentSemanticsNodes()
            java.lang.Object r8 = r8.get(r7)
            androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r8 = (androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds) r8
            if (r8 == 0) goto L59
            androidx.compose.ui.semantics.SemanticsNode r8 = r8.getSemanticsNode()
            goto L5a
        L59:
            r8 = 0
        L5a:
            if (r8 == 0) goto L6c
            androidx.compose.ui.semantics.SemanticsConfiguration r8 = r8.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r19 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r9 = r19.getPaneTitle()
            boolean r8 = r8.contains(r9)
            if (r8 != 0) goto L92
        L6c:
            r1.add(r7)
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.SemanticsNodeCopy> r8 = r0.previousSemanticsNodes
            java.lang.Object r8 = r8.get(r7)
            androidx.compose.ui.platform.SemanticsNodeCopy r8 = (androidx.compose.ui.platform.SemanticsNodeCopy) r8
            if (r8 == 0) goto L8c
            androidx.compose.ui.semantics.SemanticsConfiguration r8 = r8.getUnmergedConfig()
            if (r8 == 0) goto L8c
            androidx.compose.ui.semantics.SemanticsProperties r9 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r9 = r9.getPaneTitle()
            java.lang.Object r8 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r8, r9)
            java.lang.String r8 = (java.lang.String) r8
            goto L8d
        L8c:
            r8 = 0
        L8d:
            r9 = 32
            r0.sendPaneChangeEvents(r7, r9, r8)
        L92:
            long r4 = r4 >> r14
            int r3 = r3 + 1
            r7 = 128(0x80, double:6.3E-322)
            r9 = 255(0xff, double:1.26E-321)
            goto L3a
        L9a:
            if (r2 != r14) goto La9
        L9c:
            if (r15 == r6) goto La9
            int r15 = r15 + 1
            r3 = r18
            r2 = 0
            r7 = 128(0x80, double:6.3E-322)
            r9 = 255(0xff, double:1.26E-321)
            goto L26
        La9:
            androidx.collection.MutableIntSet r2 = r0.paneDisplayed
            androidx.collection.IntSet r1 = (androidx.collection.IntSet) r1
            r2.removeAll(r1)
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.SemanticsNodeCopy> r1 = r0.previousSemanticsNodes
            r1.clear()
            androidx.collection.IntObjectMap r1 = r22.getCurrentSemanticsNodes()
            int[] r2 = r1.keys
            java.lang.Object[] r3 = r1.values
            long[] r1 = r1.metadata
            int r4 = r1.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L150
            r5 = 0
        Lc5:
            r6 = r1[r5]
            long r8 = ~r6
            long r8 = r8 << r11
            long r8 = r8 & r6
            long r8 = r8 & r12
            int r8 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r8 == 0) goto L142
            int r8 = r5 - r4
            int r8 = ~r8
            int r8 = r8 >>> 31
            int r8 = 8 - r8
            r9 = 0
        Ld7:
            if (r9 >= r8) goto L13d
            r15 = 255(0xff, double:1.26E-321)
            long r18 = r6 & r15
            r20 = 128(0x80, double:6.3E-322)
            int r10 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r10 >= 0) goto L133
            int r10 = r5 << 3
            int r10 = r10 + r9
            r11 = r2[r10]
            r10 = r3[r10]
            androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r10 = (androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds) r10
            androidx.compose.ui.semantics.SemanticsNode r18 = r10.getSemanticsNode()
            androidx.compose.ui.semantics.SemanticsConfiguration r12 = r18.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r13 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r13 = r13.getPaneTitle()
            boolean r12 = r12.contains(r13)
            if (r12 == 0) goto L121
            androidx.collection.MutableIntSet r12 = r0.paneDisplayed
            boolean r12 = r12.add(r11)
            if (r12 == 0) goto L121
            androidx.compose.ui.semantics.SemanticsNode r12 = r10.getSemanticsNode()
            androidx.compose.ui.semantics.SemanticsConfiguration r12 = r12.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r13 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r13 = r13.getPaneTitle()
            java.lang.Object r12 = r12.get(r13)
            java.lang.String r12 = (java.lang.String) r12
            r13 = 16
            r0.sendPaneChangeEvents(r11, r13, r12)
        L121:
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.SemanticsNodeCopy> r12 = r0.previousSemanticsNodes
            androidx.compose.ui.platform.SemanticsNodeCopy r13 = new androidx.compose.ui.platform.SemanticsNodeCopy
            androidx.compose.ui.semantics.SemanticsNode r10 = r10.getSemanticsNode()
            androidx.collection.IntObjectMap r15 = r22.getCurrentSemanticsNodes()
            r13.<init>(r10, r15)
            r12.set(r11, r13)
        L133:
            long r6 = r6 >> r14
            int r9 = r9 + 1
            r11 = 7
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto Ld7
        L13d:
            r20 = 128(0x80, double:6.3E-322)
            if (r8 != r14) goto L150
            goto L144
        L142:
            r20 = 128(0x80, double:6.3E-322)
        L144:
            if (r5 == r4) goto L150
            int r5 = r5 + 1
            r11 = 7
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto Lc5
        L150:
            androidx.compose.ui.platform.SemanticsNodeCopy r1 = new androidx.compose.ui.platform.SemanticsNodeCopy
            androidx.compose.ui.platform.AndroidComposeView r2 = r0.view
            androidx.compose.ui.semantics.SemanticsOwner r2 = r2.getSemanticsOwner()
            androidx.compose.ui.semantics.SemanticsNode r2 = r2.getUnmergedRootSemanticsNode()
            androidx.collection.IntObjectMap r3 = r22.getCurrentSemanticsNodes()
            r1.<init>(r2, r3)
            r0.previousSemanticsRoot = r1
            return
    }

    public final java.lang.Object boundsUpdatesEventLoop$ui_release(kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
            r11 = this;
            boolean r0 = r12 instanceof androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1
            if (r0 == 0) goto L14
            r0 = r12
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1 r0 = (androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r12 = r0.label
            int r12 = r12 - r2
            r0.label = r12
            goto L19
        L14:
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1 r0 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1
            r0.<init>(r11, r12)
        L19:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L56
            if (r2 == r5) goto L43
            if (r2 != r4) goto L3b
            java.lang.Object r2 = r0.L$2
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            java.lang.Object r6 = r0.L$1
            androidx.collection.MutableIntSet r6 = (androidx.collection.MutableIntSet) r6
            java.lang.Object r7 = r0.L$0
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r7 = (androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat) r7
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L53
            goto Ld3
        L3b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L43:
            java.lang.Object r2 = r0.L$2
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            java.lang.Object r6 = r0.L$1
            androidx.collection.MutableIntSet r6 = (androidx.collection.MutableIntSet) r6
            java.lang.Object r7 = r0.L$0
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r7 = (androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat) r7
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L53
            goto L78
        L53:
            r12 = move-exception
            goto Ldf
        L56:
            kotlin.ResultKt.throwOnFailure(r12)
            androidx.collection.MutableIntSet r12 = new androidx.collection.MutableIntSet     // Catch: java.lang.Throwable -> Ldd
            r2 = 0
            r12.<init>(r3, r5, r2)     // Catch: java.lang.Throwable -> Ldd
            kotlinx.coroutines.channels.Channel<kotlin.Unit> r2 = r11.boundsUpdateChannel     // Catch: java.lang.Throwable -> Ldd
            kotlinx.coroutines.channels.ChannelIterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> Ldd
            r7 = r11
        L66:
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L53
            r0.L$1 = r12     // Catch: java.lang.Throwable -> L53
            r0.L$2 = r2     // Catch: java.lang.Throwable -> L53
            r0.label = r5     // Catch: java.lang.Throwable -> L53
            java.lang.Object r6 = r2.hasNext(r0)     // Catch: java.lang.Throwable -> L53
            if (r6 != r1) goto L75
            return r1
        L75:
            r10 = r6
            r6 = r12
            r12 = r10
        L78:
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch: java.lang.Throwable -> L53
            boolean r12 = r12.booleanValue()     // Catch: java.lang.Throwable -> L53
            if (r12 == 0) goto Ld5
            r2.next()     // Catch: java.lang.Throwable -> L53
            boolean r12 = r7.isEnabled$ui_release()     // Catch: java.lang.Throwable -> L53
            if (r12 == 0) goto Ld3
            androidx.collection.ArraySet<androidx.compose.ui.node.LayoutNode> r12 = r7.subtreeChangedLayoutNodes     // Catch: java.lang.Throwable -> L53
            int r12 = r12.size()     // Catch: java.lang.Throwable -> L53
            r8 = r3
        L90:
            if (r8 >= r12) goto La3
            androidx.collection.ArraySet<androidx.compose.ui.node.LayoutNode> r9 = r7.subtreeChangedLayoutNodes     // Catch: java.lang.Throwable -> L53
            java.lang.Object r9 = r9.valueAt(r8)     // Catch: java.lang.Throwable -> L53
            androidx.compose.ui.node.LayoutNode r9 = (androidx.compose.ui.node.LayoutNode) r9     // Catch: java.lang.Throwable -> L53
            r7.sendSubtreeChangeAccessibilityEvents(r9, r6)     // Catch: java.lang.Throwable -> L53
            r7.sendTypeViewScrolledAccessibilityEvent(r9)     // Catch: java.lang.Throwable -> L53
            int r8 = r8 + 1
            goto L90
        La3:
            r6.clear()     // Catch: java.lang.Throwable -> L53
            boolean r12 = r7.checkingForSemanticsChanges     // Catch: java.lang.Throwable -> L53
            if (r12 != 0) goto Lb3
            r7.checkingForSemanticsChanges = r5     // Catch: java.lang.Throwable -> L53
            android.os.Handler r12 = r7.handler     // Catch: java.lang.Throwable -> L53
            java.lang.Runnable r8 = r7.semanticsChangeChecker     // Catch: java.lang.Throwable -> L53
            r12.post(r8)     // Catch: java.lang.Throwable -> L53
        Lb3:
            androidx.collection.ArraySet<androidx.compose.ui.node.LayoutNode> r12 = r7.subtreeChangedLayoutNodes     // Catch: java.lang.Throwable -> L53
            r12.clear()     // Catch: java.lang.Throwable -> L53
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.semantics.ScrollAxisRange> r12 = r7.pendingHorizontalScrollEvents     // Catch: java.lang.Throwable -> L53
            r12.clear()     // Catch: java.lang.Throwable -> L53
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.semantics.ScrollAxisRange> r12 = r7.pendingVerticalScrollEvents     // Catch: java.lang.Throwable -> L53
            r12.clear()     // Catch: java.lang.Throwable -> L53
            long r8 = r7.SendRecurringAccessibilityEventsIntervalMillis     // Catch: java.lang.Throwable -> L53
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L53
            r0.L$1 = r6     // Catch: java.lang.Throwable -> L53
            r0.L$2 = r2     // Catch: java.lang.Throwable -> L53
            r0.label = r4     // Catch: java.lang.Throwable -> L53
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r8, r0)     // Catch: java.lang.Throwable -> L53
            if (r12 != r1) goto Ld3
            return r1
        Ld3:
            r12 = r6
            goto L66
        Ld5:
            androidx.collection.ArraySet<androidx.compose.ui.node.LayoutNode> r12 = r7.subtreeChangedLayoutNodes
            r12.clear()
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        Ldd:
            r12 = move-exception
            r7 = r11
        Ldf:
            androidx.collection.ArraySet<androidx.compose.ui.node.LayoutNode> r0 = r7.subtreeChangedLayoutNodes
            r0.clear()
            throw r12
    }

    /* renamed from: canScroll-0AR0LA0$ui_release  reason: not valid java name */
    public final boolean m5508canScroll0AR0LA0$ui_release(boolean r7, int r8, long r9) {
            r6 = this;
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            java.lang.Thread r0 = r0.getThread()
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L14
            r7 = 0
            return r7
        L14:
            androidx.collection.IntObjectMap r1 = r6.getCurrentSemanticsNodes()
            r0 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            boolean r7 = r0.m5507canScrollmoWRBKg(r1, r2, r3, r4)
            return r7
    }

    public final boolean dispatchHoverEvent$ui_release(android.view.MotionEvent r6) {
            r5 = this;
            boolean r0 = r5.isTouchExplorationEnabled()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r0 = r6.getAction()
            r2 = 7
            r3 = 1
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r2) goto L2e
            r2 = 9
            if (r0 == r2) goto L2e
            r2 = 10
            if (r0 == r2) goto L1b
            return r1
        L1b:
            int r0 = r5.hoveredVirtualViewId
            if (r0 == r4) goto L23
            r5.updateHoveredVirtualView(r4)
            goto L2d
        L23:
            androidx.compose.ui.platform.AndroidComposeView r0 = r5.view
            androidx.compose.ui.platform.AndroidViewsHandler r0 = r0.getAndroidViewsHandler$ui_release()
            boolean r3 = r0.dispatchGenericMotionEvent(r6)
        L2d:
            return r3
        L2e:
            float r0 = r6.getX()
            float r1 = r6.getY()
            int r0 = r5.hitTestSemanticsAt$ui_release(r0, r1)
            androidx.compose.ui.platform.AndroidComposeView r1 = r5.view
            androidx.compose.ui.platform.AndroidViewsHandler r1 = r1.getAndroidViewsHandler$ui_release()
            boolean r6 = r1.dispatchGenericMotionEvent(r6)
            r5.updateHoveredVirtualView(r0)
            if (r0 != r4) goto L4a
            r3 = r6
        L4a:
            return r3
    }

    public final boolean getAccessibilityForceEnabledForTesting$ui_release() {
            r1 = this;
            boolean r0 = r1.accessibilityForceEnabledForTesting
            return r0
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public androidx.core.view.accessibility.AccessibilityNodeProviderCompat getAccessibilityNodeProvider(android.view.View r1) {
            r0 = this;
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$ComposeAccessibilityNodeProvider r1 = r0.nodeProvider
            androidx.core.view.accessibility.AccessibilityNodeProviderCompat r1 = (androidx.core.view.accessibility.AccessibilityNodeProviderCompat) r1
            return r1
    }

    public final java.lang.String getExtraDataTestTraversalAfterVal$ui_release() {
            r1 = this;
            java.lang.String r0 = r1.ExtraDataTestTraversalAfterVal
            return r0
    }

    public final java.lang.String getExtraDataTestTraversalBeforeVal$ui_release() {
            r1 = this;
            java.lang.String r0 = r1.ExtraDataTestTraversalBeforeVal
            return r0
    }

    public final int getHoveredVirtualViewId$ui_release() {
            r1 = this;
            int r0 = r1.hoveredVirtualViewId
            return r0
    }

    public final androidx.collection.MutableIntIntMap getIdToAfterMap$ui_release() {
            r1 = this;
            androidx.collection.MutableIntIntMap r0 = r1.idToAfterMap
            return r0
    }

    public final androidx.collection.MutableIntIntMap getIdToBeforeMap$ui_release() {
            r1 = this;
            androidx.collection.MutableIntIntMap r0 = r1.idToBeforeMap
            return r0
    }

    public final kotlin.jvm.functions.Function1<android.view.accessibility.AccessibilityEvent, java.lang.Boolean> getOnSendAccessibilityEvent$ui_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super android.view.accessibility.AccessibilityEvent, java.lang.Boolean> r0 = r1.onSendAccessibilityEvent
            return r0
    }

    public final long getSendRecurringAccessibilityEventsIntervalMillis$ui_release() {
            r2 = this;
            long r0 = r2.SendRecurringAccessibilityEventsIntervalMillis
            return r0
    }

    public final androidx.compose.ui.platform.AndroidComposeView getView() {
            r1 = this;
            androidx.compose.ui.platform.AndroidComposeView r0 = r1.view
            return r0
    }

    public final int hitTestSemanticsAt$ui_release(float r13, float r14) {
            r12 = this;
            androidx.compose.ui.platform.AndroidComposeView r0 = r12.view
            androidx.compose.ui.node.Owner r0 = (androidx.compose.ui.node.Owner) r0
            r1 = 0
            r2 = 1
            r3 = 0
            androidx.compose.ui.node.Owner.measureAndLayout$default(r0, r1, r2, r3)
            androidx.compose.ui.node.HitTestResult r0 = new androidx.compose.ui.node.HitTestResult
            r0.<init>()
            androidx.compose.ui.platform.AndroidComposeView r4 = r12.view
            androidx.compose.ui.node.LayoutNode r4 = r4.getRoot()
            long r5 = androidx.compose.ui.geometry.OffsetKt.Offset(r13, r14)
            r10 = 12
            r11 = 0
            r8 = 0
            r9 = 0
            r7 = r0
            androidx.compose.ui.node.LayoutNode.m5324hitTestSemanticsM_7yMNQ$ui_release$default(r4, r5, r7, r8, r9, r10, r11)
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r13 = kotlin.collections.CollectionsKt.lastOrNull(r0)
            androidx.compose.ui.Modifier$Node r13 = (androidx.compose.ui.Modifier.Node) r13
            if (r13 == 0) goto L32
            androidx.compose.ui.node.DelegatableNode r13 = (androidx.compose.ui.node.DelegatableNode) r13
            androidx.compose.ui.node.LayoutNode r3 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r13)
        L32:
            if (r3 == 0) goto L6b
            androidx.compose.ui.node.NodeChain r13 = r3.getNodes$ui_release()
            if (r13 == 0) goto L6b
            r14 = 8
            int r14 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r14)
            boolean r13 = r13.m5371hasH91voCI$ui_release(r14)
            if (r13 != r2) goto L6b
            androidx.compose.ui.semantics.SemanticsNode r13 = androidx.compose.ui.semantics.SemanticsNodeKt.SemanticsNode(r3, r1)
            boolean r13 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.access$isVisible(r13)
            if (r13 == 0) goto L6b
            androidx.compose.ui.platform.AndroidComposeView r13 = r12.view
            androidx.compose.ui.platform.AndroidViewsHandler r13 = r13.getAndroidViewsHandler$ui_release()
            java.util.HashMap r13 = r13.getLayoutNodeToHolder()
            java.lang.Object r13 = r13.get(r3)
            androidx.compose.ui.viewinterop.AndroidViewHolder r13 = (androidx.compose.ui.viewinterop.AndroidViewHolder) r13
            if (r13 != 0) goto L6b
            int r13 = r3.getSemanticsId()
            int r13 = r12.semanticsNodeIdToAccessibilityVirtualNodeId(r13)
            goto L6d
        L6b:
            r13 = -2147483648(0xffffffff80000000, float:-0.0)
        L6d:
            return r13
    }

    public final boolean isEnabled$ui_release() {
            r1 = this;
            boolean r0 = r1.accessibilityForceEnabledForTesting
            if (r0 != 0) goto L19
            android.view.accessibility.AccessibilityManager r0 = r1.accessibilityManager
            boolean r0 = r0.isEnabled()
            if (r0 == 0) goto L17
            java.util.List<android.accessibilityservice.AccessibilityServiceInfo> r0 = r1.enabledServices
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L17
            goto L19
        L17:
            r0 = 0
            goto L1a
        L19:
            r0 = 1
        L1a:
            return r0
    }

    public final void onLayoutChange$ui_release(androidx.compose.ui.node.LayoutNode r2) {
            r1 = this;
            r0 = 1
            r1.currentSemanticsNodesInvalidated = r0
            boolean r0 = r1.isEnabled$ui_release()
            if (r0 != 0) goto La
            return
        La:
            r1.notifySubtreeAccessibilityStateChangedIfNeeded(r2)
            return
    }

    public final void onSemanticsChange$ui_release() {
            r2 = this;
            r0 = 1
            r2.currentSemanticsNodesInvalidated = r0
            boolean r1 = r2.isEnabled$ui_release()
            if (r1 == 0) goto L16
            boolean r1 = r2.checkingForSemanticsChanges
            if (r1 != 0) goto L16
            r2.checkingForSemanticsChanges = r0
            android.os.Handler r0 = r2.handler
            java.lang.Runnable r1 = r2.semanticsChangeChecker
            r0.post(r1)
        L16:
            return
    }

    public final void setAccessibilityForceEnabledForTesting$ui_release(boolean r1) {
            r0 = this;
            r0.accessibilityForceEnabledForTesting = r1
            r1 = 1
            r0.currentSemanticsNodesInvalidated = r1
            return
    }

    public final void setHoveredVirtualViewId$ui_release(int r1) {
            r0 = this;
            r0.hoveredVirtualViewId = r1
            return
    }

    public final void setIdToAfterMap$ui_release(androidx.collection.MutableIntIntMap r1) {
            r0 = this;
            r0.idToAfterMap = r1
            return
    }

    public final void setIdToBeforeMap$ui_release(androidx.collection.MutableIntIntMap r1) {
            r0 = this;
            r0.idToBeforeMap = r1
            return
    }

    public final void setOnSendAccessibilityEvent$ui_release(kotlin.jvm.functions.Function1<? super android.view.accessibility.AccessibilityEvent, java.lang.Boolean> r1) {
            r0 = this;
            r0.onSendAccessibilityEvent = r1
            return
    }

    public final void setSendRecurringAccessibilityEventsIntervalMillis$ui_release(long r1) {
            r0 = this;
            r0.SendRecurringAccessibilityEventsIntervalMillis = r1
            return
    }
}
