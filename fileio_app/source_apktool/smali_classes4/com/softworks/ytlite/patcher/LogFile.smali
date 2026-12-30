.class public final Lcom/softworks/ytlite/patcher/LogFile;
.super Ljava/lang/Object;
.source "LogFile.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0003\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u001e\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u0008\u0010\u000f\u001a\u00020\u0006H\u0002J \u0010\u0010\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/softworks/ytlite/patcher/LogFile;",
        "",
        "()V",
        "MAX_BYTES",
        "",
        "TAG",
        "",
        "e",
        "",
        "context",
        "Landroid/content/Context;",
        "msg",
        "t",
        "",
        "i",
        "ts",
        "write",
        "level",
        "app_debug"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

.field private static final MAX_BYTES:J = 0x80000L

.field private static final TAG:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/16 v0, 0x9

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/patcher/LogFile;->TAG:Ljava/lang/String;

    new-instance v0, Lcom/softworks/ytlite/patcher/LogFile;

    invoke-direct {v0}, Lcom/softworks/ytlite/patcher/LogFile;-><init>()V

    sput-object v0, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    return-void

    :array_0
    .array-data 1
        -0x10t
        -0x6et
        -0x68t
        0x58t
        -0x4bt
        0x44t
        -0x63t
        0x4dt
        -0x25t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x57t
        -0x1at
        -0x38t
        0x39t
        -0x3ft
        0x27t
        -0xbt
        0x28t
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final ts()Ljava/lang/String;
    .locals 4

    .line 48
    new-instance v0, Ljava/text/SimpleDateFormat;

    const/16 v1, 0x17

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v0, v1, v3}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v1, Ljava/util/Date;

    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    invoke-virtual {v0, v1}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0xb

    new-array v1, v1, [B

    fill-array-data v1, :array_2

    new-array v2, v2, [B

    fill-array-data v2, :array_3

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :array_0
    .array-data 1
        0x4dt
        0x13t
        0x48t
        -0x54t
        -0xet
        0x13t
        -0x30t
        0x36t
        0x50t
        0xet
        0x11t
        -0x63t
        -0x69t
        0x64t
        -0x10t
        0x76t
        0xet
        0x19t
        0x42t
        -0x5t
        -0x74t
        0xdt
        -0x32t
    .end array-data

    :array_1
    .array-data 1
        0x34t
        0x6at
        0x31t
        -0x2bt
        -0x21t
        0x5et
        -0x63t
        0x1bt
    .end array-data

    :array_2
    .array-data 1
        0x63t
        -0x55t
        -0x59t
        0x7ct
        0x3dt
        0x25t
        -0x15t
        0x32t
        0x2bt
        -0x16t
        -0x4t
    .end array-data

    :array_3
    .array-data 1
        0x5t
        -0x3ct
        -0x2bt
        0x11t
        0x5ct
        0x51t
        -0x3dt
        0x1ct
    .end array-data
.end method

.method private final declared-synchronized write(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 7
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "level"    # Ljava/lang/String;
    .param p3, "msg"    # Ljava/lang/String;

    monitor-enter p0

    .line 38
    nop

    .line 39
    :try_start_0
    new-instance v0, Ljava/io/File;

    invoke-virtual {p1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v1

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_0

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v3, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 40
    .local v0, "file":Ljava/io/File;
    invoke-virtual {v0}, Ljava/io/File;->length()J

    move-result-wide v1

    const-wide/32 v3, 0x80000

    cmp-long v1, v1, v3

    if-lez v1, :cond_0

    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 41
    :cond_0
    new-instance v1, Ljava/io/FileWriter;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, Ljava/io/FileWriter;-><init>(Ljava/io/File;Z)V

    check-cast v1, Ljava/io/Closeable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    move-object v2, v1

    check-cast v2, Ljava/io/FileWriter;

    .local v2, "w":Ljava/io/FileWriter;
    const/4 v3, 0x0

    .line 42
    .local v3, "$i$a$-use-LogFile$write$1":I
    sget-object v4, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    invoke-direct {v4}, Lcom/softworks/ytlite/patcher/LogFile;->ts()Ljava/lang/String;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-virtual {v2, v4}, Ljava/io/FileWriter;->append(Ljava/lang/CharSequence;)Ljava/io/Writer;

    move-result-object v4

    const/16 v5, 0x20

    invoke-virtual {v4, v5}, Ljava/io/Writer;->append(C)Ljava/io/Writer;

    move-result-object v4

    move-object v6, p2

    check-cast v6, Ljava/lang/CharSequence;

    invoke-virtual {v4, v6}, Ljava/io/Writer;->append(Ljava/lang/CharSequence;)Ljava/io/Writer;

    move-result-object v4

    invoke-virtual {v4, v5}, Ljava/io/Writer;->append(C)Ljava/io/Writer;

    move-result-object v4

    move-object v5, p3

    check-cast v5, Ljava/lang/CharSequence;

    invoke-virtual {v4, v5}, Ljava/io/Writer;->append(Ljava/lang/CharSequence;)Ljava/io/Writer;

    move-result-object v4

    const/16 v5, 0xa

    invoke-virtual {v4, v5}, Ljava/io/Writer;->append(C)Ljava/io/Writer;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    .end local v2    # "w":Ljava/io/FileWriter;
    .end local v3    # "$i$a$-use-LogFile$write$1":I
    const/4 v2, 0x0

    :try_start_2
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_0

    :catchall_0
    move-exception v2

    .end local v0    # "file":Ljava/io/File;
    .end local p1    # "context":Landroid/content/Context;
    .end local p2    # "level":Ljava/lang/String;
    .end local p3    # "msg":Ljava/lang/String;
    :try_start_3
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .restart local v0    # "file":Ljava/io/File;
    .restart local p1    # "context":Landroid/content/Context;
    .restart local p2    # "level":Ljava/lang/String;
    .restart local p3    # "msg":Ljava/lang/String;
    :catchall_1
    move-exception v3

    :try_start_4
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .end local p1    # "context":Landroid/content/Context;
    .end local p2    # "level":Ljava/lang/String;
    .end local p3    # "msg":Ljava/lang/String;
    throw v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 44
    .end local v0    # "file":Ljava/io/File;
    .restart local p1    # "context":Landroid/content/Context;
    .restart local p2    # "level":Ljava/lang/String;
    .restart local p3    # "msg":Ljava/lang/String;
    :catchall_2
    move-exception v0

    .line 45
    :goto_0
    monitor-exit p0

    return-void

    nop

    :array_0
    .array-data 1
        0x51t
        -0x29t
        0x2et
        0x72t
        0x7at
        -0x34t
        0x4bt
        -0x36t
    .end array-data

    :array_1
    .array-data 1
        0x3dt
        -0x48t
        0x49t
        0x1t
        0x54t
        -0x48t
        0x33t
        -0x42t
    .end array-data
.end method


# virtual methods
.method public final e(Landroid/content/Context;Ljava/lang/String;)V
    .locals 4
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "msg"    # Ljava/lang/String;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x3

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    sget-object v0, Lcom/softworks/ytlite/patcher/LogFile;->TAG:Ljava/lang/String;

    invoke-static {v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 28
    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v2, 0x0

    const/16 v3, 0x57

    aput-byte v3, v0, v2

    new-array v1, v1, [B

    fill-array-data v1, :array_4

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, p1, v0, p2}, Lcom/softworks/ytlite/patcher/LogFile;->write(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    return-void

    :array_0
    .array-data 1
        -0x32t
        0x74t
        -0x77t
        -0x24t
        -0x26t
        -0x11t
        -0x19t
    .end array-data

    :array_1
    .array-data 1
        -0x53t
        0x1bt
        -0x19t
        -0x58t
        -0x41t
        -0x69t
        -0x6dt
        -0x35t
    .end array-data

    :array_2
    .array-data 1
        0x41t
        -0x6dt
        -0x5dt
    .end array-data

    :array_3
    .array-data 1
        0x2ct
        -0x20t
        -0x3ct
        -0x2ft
        0x7ft
        -0x66t
        -0x48t
        -0x52t
    .end array-data

    :array_4
    .array-data 1
        0x12t
        0x51t
        -0xct
        0x17t
        0x5dt
        -0xft
        -0x26t
        0x62t
    .end array-data
.end method

.method public final e(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 5
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "msg"    # Ljava/lang/String;
    .param p3, "t"    # Ljava/lang/Throwable;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x3

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    new-array v2, v0, [B

    const/16 v3, -0x27

    const/4 v4, 0x0

    aput-byte v3, v2, v4

    new-array v3, v1, [B

    fill-array-data v3, :array_4

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {p3, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    sget-object v2, Lcom/softworks/ytlite/patcher/LogFile;->TAG:Ljava/lang/String;

    invoke-static {v2, p2, p3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 33
    new-array v0, v0, [B

    const/4 v2, -0x5

    aput-byte v2, v0, v4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3}, Lkotlin/ExceptionsKt;->stackTraceToString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, " | "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, p1, v0, v1}, Lcom/softworks/ytlite/patcher/LogFile;->write(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    return-void

    :array_0
    .array-data 1
        0x3dt
        0x46t
        -0x4ft
        -0x19t
        -0x7at
        -0x37t
        -0x34t
    .end array-data

    :array_1
    .array-data 1
        0x5et
        0x29t
        -0x21t
        -0x6dt
        -0x1dt
        -0x4ft
        -0x48t
        -0x71t
    .end array-data

    :array_2
    .array-data 1
        -0x62t
        0x56t
        -0x6ct
    .end array-data

    :array_3
    .array-data 1
        -0xdt
        0x25t
        -0xdt
        -0x33t
        0x62t
        -0x6ct
        -0x73t
        -0x12t
    .end array-data

    :array_4
    .array-data 1
        -0x53t
        0x7ft
        0x2et
        0x61t
        -0x2bt
        -0x63t
        0x5ct
        -0x19t
    .end array-data

    :array_5
    .array-data 1
        -0x42t
        0x1bt
        -0x2et
        0x35t
        -0x60t
        0x2dt
        0x3bt
        -0xbt
    .end array-data
.end method

.method public final i(Landroid/content/Context;Ljava/lang/String;)V
    .locals 4
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "msg"    # Ljava/lang/String;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x3

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    sget-object v0, Lcom/softworks/ytlite/patcher/LogFile;->TAG:Ljava/lang/String;

    invoke-static {v0, p2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 23
    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v2, 0x0

    const/16 v3, -0x79

    aput-byte v3, v0, v2

    new-array v1, v1, [B

    fill-array-data v1, :array_4

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, p1, v0, p2}, Lcom/softworks/ytlite/patcher/LogFile;->write(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    return-void

    :array_0
    .array-data 1
        -0x61t
        -0x77t
        -0x64t
        0x2ft
        0x3ct
        0x25t
        -0x16t
    .end array-data

    :array_1
    .array-data 1
        -0x4t
        -0x1at
        -0xet
        0x5bt
        0x59t
        0x5dt
        -0x62t
        0x6t
    .end array-data

    :array_2
    .array-data 1
        0x46t
        0x2et
        -0x62t
    .end array-data

    :array_3
    .array-data 1
        0x2bt
        0x5dt
        -0x7t
        -0x75t
        -0x48t
        0x79t
        -0x6at
        -0x2dt
    .end array-data

    :array_4
    .array-data 1
        -0x32t
        0x45t
        0x5at
        0x2at
        0x16t
        -0x71t
        -0x6at
        -0x75t
    .end array-data
.end method
