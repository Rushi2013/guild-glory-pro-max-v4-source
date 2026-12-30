.class public final LF0/n;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    sparse-switch p1, :sswitch_data_0

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v0, LO/t;->a:LO/s;

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, LF0/n;->b:Ljava/lang/Object;

    .line 8
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LF0/n;->a:Ljava/lang/Object;

    return-void

    .line 9
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    new-instance p1, LA/K;

    const/16 v0, 0xf

    invoke-direct {p1, v0, p0}, LA/K;-><init>(ILjava/lang/Object;)V

    iput-object p1, p0, LF0/n;->a:Ljava/lang/Object;

    return-void

    .line 11
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    new-instance p1, Ljava/util/WeakHashMap;

    invoke-direct {p1}, Ljava/util/WeakHashMap;-><init>()V

    iput-object p1, p0, LF0/n;->b:Ljava/lang/Object;

    .line 13
    new-instance p1, Ljava/util/WeakHashMap;

    invoke-direct {p1}, Ljava/util/WeakHashMap;-><init>()V

    iput-object p1, p0, LF0/n;->a:Ljava/lang/Object;

    .line 14
    new-instance p1, Ljava/util/WeakHashMap;

    invoke-direct {p1}, Ljava/util/WeakHashMap;-><init>()V

    iput-object p1, p0, LF0/n;->c:Ljava/lang/Object;

    return-void

    .line 15
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    new-instance p1, LE0/a;

    const/4 v0, 0x4

    .line 17
    invoke-direct {p1, v0}, LE0/a;-><init>(I)V

    .line 18
    iput-object p1, p0, LF0/n;->c:Ljava/lang/Object;

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x2 -> :sswitch_2
        0x4 -> :sswitch_1
        0xb -> :sswitch_0
    .end sparse-switch
.end method

.method public constructor <init>(LE0/t;LF0/n;)V
    .locals 0

    .line 205
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 206
    iput-object p1, p0, LF0/n;->b:Ljava/lang/Object;

    .line 207
    iput-object p2, p0, LF0/n;->c:Ljava/lang/Object;

    .line 208
    iget-object p1, p1, LE0/t;->d:Ljava/lang/Object;

    .line 209
    iput-object p1, p0, LF0/n;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LQ0/d;)V
    .locals 20

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    .line 19
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 20
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    iput-object v0, v1, LF0/n;->c:Ljava/lang/Object;

    .line 22
    iput-object v2, v1, LF0/n;->a:Ljava/lang/Object;

    .line 23
    iget-object v0, v2, LQ0/d;->a:Landroid/content/ContextWrapper;

    .line 24
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    iget-object v4, v2, LQ0/d;->k:Ljava/lang/String;

    const/16 v5, 0x1a

    if-lt v3, v5, :cond_0

    .line 25
    invoke-static {v0, v4}, LQ0/e;->a(Landroid/content/ContextWrapper;Ljava/lang/String;)Landroid/app/Notification$Builder;

    move-result-object v0

    iput-object v0, v1, LF0/n;->b:Ljava/lang/Object;

    goto :goto_0

    .line 26
    :cond_0
    new-instance v0, Landroid/app/Notification$Builder;

    iget-object v3, v2, LQ0/d;->a:Landroid/content/ContextWrapper;

    invoke-direct {v0, v3}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;)V

    iput-object v0, v1, LF0/n;->b:Ljava/lang/Object;

    .line 27
    :goto_0
    iget-object v3, v2, LQ0/d;->m:Landroid/app/Notification;

    .line 28
    iget-object v0, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v0, Landroid/app/Notification$Builder;

    iget-wide v6, v3, Landroid/app/Notification;->when:J

    invoke-virtual {v0, v6, v7}, Landroid/app/Notification$Builder;->setWhen(J)Landroid/app/Notification$Builder;

    move-result-object v0

    iget v6, v3, Landroid/app/Notification;->icon:I

    iget v7, v3, Landroid/app/Notification;->iconLevel:I

    .line 29
    invoke-virtual {v0, v6, v7}, Landroid/app/Notification$Builder;->setSmallIcon(II)Landroid/app/Notification$Builder;

    move-result-object v0

    iget-object v6, v3, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 30
    invoke-virtual {v0, v6}, Landroid/app/Notification$Builder;->setContent(Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    move-result-object v0

    iget-object v6, v3, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    const/4 v7, 0x0

    .line 31
    invoke-virtual {v0, v6, v7}, Landroid/app/Notification$Builder;->setTicker(Ljava/lang/CharSequence;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    move-result-object v0

    iget-object v6, v3, Landroid/app/Notification;->vibrate:[J

    .line 32
    invoke-virtual {v0, v6}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    move-result-object v0

    iget v6, v3, Landroid/app/Notification;->ledARGB:I

    iget v8, v3, Landroid/app/Notification;->ledOnMS:I

    iget v9, v3, Landroid/app/Notification;->ledOffMS:I

    .line 33
    invoke-virtual {v0, v6, v8, v9}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    move-result-object v0

    iget v6, v3, Landroid/app/Notification;->flags:I

    const/4 v8, 0x2

    and-int/2addr v6, v8

    const/4 v9, 0x0

    const/4 v10, 0x1

    if-eqz v6, :cond_1

    move v6, v10

    goto :goto_1

    :cond_1
    move v6, v9

    .line 34
    :goto_1
    invoke-virtual {v0, v6}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    move-result-object v0

    iget v6, v3, Landroid/app/Notification;->flags:I

    and-int/lit8 v6, v6, 0x8

    if-eqz v6, :cond_2

    move v6, v10

    goto :goto_2

    :cond_2
    move v6, v9

    .line 35
    :goto_2
    invoke-virtual {v0, v6}, Landroid/app/Notification$Builder;->setOnlyAlertOnce(Z)Landroid/app/Notification$Builder;

    move-result-object v0

    iget v6, v3, Landroid/app/Notification;->flags:I

    and-int/lit8 v6, v6, 0x10

    if-eqz v6, :cond_3

    move v6, v10

    goto :goto_3

    :cond_3
    move v6, v9

    .line 36
    :goto_3
    invoke-virtual {v0, v6}, Landroid/app/Notification$Builder;->setAutoCancel(Z)Landroid/app/Notification$Builder;

    move-result-object v0

    iget v6, v3, Landroid/app/Notification;->defaults:I

    .line 37
    invoke-virtual {v0, v6}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    move-result-object v0

    iget-object v6, v2, LQ0/d;->e:Ljava/lang/CharSequence;

    .line 38
    invoke-virtual {v0, v6}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v0

    iget-object v6, v2, LQ0/d;->f:Ljava/lang/CharSequence;

    .line 39
    invoke-virtual {v0, v6}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v0

    .line 40
    invoke-virtual {v0, v7}, Landroid/app/Notification$Builder;->setContentInfo(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v0

    .line 41
    invoke-virtual {v0, v7}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    move-result-object v0

    iget-object v6, v3, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    .line 42
    invoke-virtual {v0, v6}, Landroid/app/Notification$Builder;->setDeleteIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    move-result-object v0

    iget v6, v3, Landroid/app/Notification;->flags:I

    and-int/lit16 v6, v6, 0x80

    if-eqz v6, :cond_4

    goto :goto_4

    :cond_4
    move v10, v9

    .line 43
    :goto_4
    invoke-virtual {v0, v7, v10}, Landroid/app/Notification$Builder;->setFullScreenIntent(Landroid/app/PendingIntent;Z)Landroid/app/Notification$Builder;

    move-result-object v0

    .line 44
    invoke-virtual {v0, v9}, Landroid/app/Notification$Builder;->setNumber(I)Landroid/app/Notification$Builder;

    move-result-object v0

    .line 45
    invoke-virtual {v0, v9, v9, v9}, Landroid/app/Notification$Builder;->setProgress(IIZ)Landroid/app/Notification$Builder;

    .line 46
    iget-object v0, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v0, Landroid/app/Notification$Builder;

    .line 47
    invoke-virtual {v0, v7}, Landroid/app/Notification$Builder;->setLargeIcon(Landroid/graphics/drawable/Icon;)Landroid/app/Notification$Builder;

    .line 48
    iget-object v0, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v0, Landroid/app/Notification$Builder;

    invoke-virtual {v0, v7}, Landroid/app/Notification$Builder;->setSubText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v0

    .line 49
    invoke-virtual {v0, v9}, Landroid/app/Notification$Builder;->setUsesChronometer(Z)Landroid/app/Notification$Builder;

    move-result-object v0

    .line 50
    iget v6, v2, LQ0/d;->g:I

    invoke-virtual {v0, v6}, Landroid/app/Notification$Builder;->setPriority(I)Landroid/app/Notification$Builder;

    .line 51
    iget-object v0, v2, LQ0/d;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_5
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const-string v11, "android.support.allowGeneratedReplies"

    if-eqz v0, :cond_14

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v13, v0

    check-cast v13, LQ0/c;

    .line 52
    sget v14, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 53
    iget-object v0, v13, LQ0/c;->b:Landroidx/core/graphics/drawable/IconCompat;

    if-nez v0, :cond_5

    .line 54
    iget v0, v13, LQ0/c;->e:I

    if-eqz v0, :cond_5

    .line 55
    invoke-static {v0}, Landroidx/core/graphics/drawable/IconCompat;->a(I)Landroidx/core/graphics/drawable/IconCompat;

    move-result-object v0

    iput-object v0, v13, LQ0/c;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 56
    :cond_5
    iget-object v15, v13, LQ0/c;->b:Landroidx/core/graphics/drawable/IconCompat;

    if-eqz v15, :cond_e

    .line 57
    iget v0, v15, Landroidx/core/graphics/drawable/IconCompat;->a:I

    const-string v10, "IconCompat"

    packed-switch v0, :pswitch_data_0

    .line 58
    :pswitch_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v2, "Unknown type"

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_1
    const/16 v0, 0x1e

    if-lt v14, v0, :cond_6

    .line 59
    invoke-virtual {v15}, Landroidx/core/graphics/drawable/IconCompat;->c()Landroid/net/Uri;

    move-result-object v0

    invoke-static {v0}, LU0/a;->a(Landroid/net/Uri;)Landroid/graphics/drawable/Icon;

    move-result-object v0

    :goto_6
    move-object/from16 v19, v3

    move-object/from16 v17, v4

    move-object/from16 v16, v6

    move v4, v8

    goto/16 :goto_f

    .line 60
    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Context is required to resolve the file uri of the icon: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 61
    invoke-virtual {v15}, Landroidx/core/graphics/drawable/IconCompat;->c()Landroid/net/Uri;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_2
    if-lt v14, v5, :cond_7

    .line 62
    iget-object v0, v15, Landroidx/core/graphics/drawable/IconCompat;->b:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Bitmap;

    invoke-static {v0}, LQ0/e;->b(Landroid/graphics/Bitmap;)Landroid/graphics/drawable/Icon;

    move-result-object v0

    goto :goto_6

    .line 63
    :cond_7
    iget-object v0, v15, Landroidx/core/graphics/drawable/IconCompat;->b:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Bitmap;

    .line 64
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v10

    .line 65
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v5

    .line 66
    invoke-static {v10, v5}, Ljava/lang/Math;->min(II)I

    move-result v5

    int-to-float v5, v5

    const v10, 0x3f2aaaab

    mul-float/2addr v5, v10

    float-to-int v5, v5

    .line 67
    sget-object v10, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v5, v5, v10}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v10

    .line 68
    new-instance v9, Landroid/graphics/Canvas;

    invoke-direct {v9, v10}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 69
    new-instance v8, Landroid/graphics/Paint;

    const/4 v7, 0x3

    invoke-direct {v8, v7}, Landroid/graphics/Paint;-><init>(I)V

    int-to-float v7, v5

    const/high16 v16, 0x3f000000    # 0.5f

    mul-float v7, v7, v16

    const v16, 0x3f6aaaab

    mul-float v12, v7, v16

    move-object/from16 v16, v6

    const/high16 v6, -0x1000000

    .line 70
    invoke-virtual {v8, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 71
    new-instance v6, Landroid/graphics/BitmapShader;

    move-object/from16 v17, v4

    sget-object v4, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    invoke-direct {v6, v0, v4, v4}, Landroid/graphics/BitmapShader;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Shader$TileMode;Landroid/graphics/Shader$TileMode;)V

    .line 72
    new-instance v4, Landroid/graphics/Matrix;

    invoke-direct {v4}, Landroid/graphics/Matrix;-><init>()V

    .line 73
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v18

    move-object/from16 v19, v3

    sub-int v3, v18, v5

    neg-int v3, v3

    int-to-float v3, v3

    const/high16 v18, 0x40000000    # 2.0f

    div-float v3, v3, v18

    .line 74
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v0

    sub-int/2addr v0, v5

    neg-int v0, v0

    int-to-float v0, v0

    div-float v0, v0, v18

    .line 75
    invoke-virtual {v4, v3, v0}, Landroid/graphics/Matrix;->setTranslate(FF)V

    .line 76
    invoke-virtual {v6, v4}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 77
    invoke-virtual {v8, v6}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 78
    invoke-virtual {v9, v7, v7, v12, v8}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    const/4 v0, 0x0

    .line 79
    invoke-virtual {v9, v0}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 80
    invoke-static {v10}, Landroid/graphics/drawable/Icon;->createWithBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/drawable/Icon;

    move-result-object v0

    :goto_7
    const/4 v4, 0x2

    goto/16 :goto_f

    :pswitch_3
    move-object/from16 v19, v3

    move-object/from16 v17, v4

    move-object/from16 v16, v6

    .line 81
    iget-object v0, v15, Landroidx/core/graphics/drawable/IconCompat;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Landroid/graphics/drawable/Icon;->createWithContentUri(Ljava/lang/String;)Landroid/graphics/drawable/Icon;

    move-result-object v0

    goto :goto_7

    :pswitch_4
    move-object/from16 v19, v3

    move-object/from16 v17, v4

    move-object/from16 v16, v6

    .line 82
    iget-object v0, v15, Landroidx/core/graphics/drawable/IconCompat;->b:Ljava/lang/Object;

    check-cast v0, [B

    iget v3, v15, Landroidx/core/graphics/drawable/IconCompat;->e:I

    iget v4, v15, Landroidx/core/graphics/drawable/IconCompat;->f:I

    invoke-static {v0, v3, v4}, Landroid/graphics/drawable/Icon;->createWithData([BII)Landroid/graphics/drawable/Icon;

    move-result-object v0

    goto :goto_7

    :pswitch_5
    move-object/from16 v19, v3

    move-object/from16 v17, v4

    move-object/from16 v16, v6

    const/4 v3, -0x1

    if-ne v0, v3, :cond_9

    .line 83
    iget-object v0, v15, Landroidx/core/graphics/drawable/IconCompat;->b:Ljava/lang/Object;

    .line 84
    const-string v3, "Unable to get icon package"

    const/16 v4, 0x1c

    if-lt v14, v4, :cond_8

    .line 85
    invoke-static {v0}, LQ0/f;->c(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    goto :goto_c

    .line 86
    :cond_8
    :try_start_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v4

    const-string v5, "getResPackage"

    const/4 v6, 0x0

    invoke-virtual {v4, v5, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    invoke-virtual {v4, v0, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_c

    :catch_0
    move-exception v0

    goto :goto_8

    :catch_1
    move-exception v0

    goto :goto_a

    :catch_2
    move-exception v0

    goto :goto_b

    .line 87
    :goto_8
    invoke-static {v10, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_9
    const/4 v0, 0x0

    goto :goto_c

    .line 88
    :goto_a
    invoke-static {v10, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_9

    .line 89
    :goto_b
    invoke-static {v10, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_9

    :goto_c
    const/4 v4, 0x2

    goto :goto_e

    :cond_9
    const/4 v4, 0x2

    if-ne v0, v4, :cond_c

    .line 90
    iget-object v0, v15, Landroidx/core/graphics/drawable/IconCompat;->j:Ljava/lang/String;

    if-eqz v0, :cond_b

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_a

    goto :goto_d

    .line 91
    :cond_a
    iget-object v0, v15, Landroidx/core/graphics/drawable/IconCompat;->j:Ljava/lang/String;

    goto :goto_e

    .line 92
    :cond_b
    :goto_d
    iget-object v0, v15, Landroidx/core/graphics/drawable/IconCompat;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    const-string v5, ":"

    invoke-virtual {v0, v5, v3}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v0

    const/4 v3, 0x0

    aget-object v0, v0, v3

    .line 93
    :goto_e
    iget v3, v15, Landroidx/core/graphics/drawable/IconCompat;->e:I

    invoke-static {v0, v3}, Landroid/graphics/drawable/Icon;->createWithResource(Ljava/lang/String;I)Landroid/graphics/drawable/Icon;

    move-result-object v0

    goto :goto_f

    .line 94
    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "called getResPackage() on "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_6
    move-object/from16 v19, v3

    move-object/from16 v17, v4

    move-object/from16 v16, v6

    move v4, v8

    .line 95
    iget-object v0, v15, Landroidx/core/graphics/drawable/IconCompat;->b:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Bitmap;

    invoke-static {v0}, Landroid/graphics/drawable/Icon;->createWithBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/drawable/Icon;

    move-result-object v0

    .line 96
    :goto_f
    iget-object v3, v15, Landroidx/core/graphics/drawable/IconCompat;->g:Landroid/content/res/ColorStateList;

    if-eqz v3, :cond_d

    .line 97
    invoke-virtual {v0, v3}, Landroid/graphics/drawable/Icon;->setTintList(Landroid/content/res/ColorStateList;)Landroid/graphics/drawable/Icon;

    .line 98
    :cond_d
    iget-object v3, v15, Landroidx/core/graphics/drawable/IconCompat;->h:Landroid/graphics/PorterDuff$Mode;

    sget-object v5, Landroidx/core/graphics/drawable/IconCompat;->k:Landroid/graphics/PorterDuff$Mode;

    if-eq v3, v5, :cond_f

    .line 99
    invoke-virtual {v0, v3}, Landroid/graphics/drawable/Icon;->setTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/graphics/drawable/Icon;

    goto :goto_10

    :pswitch_7
    move-object/from16 v19, v3

    move-object/from16 v17, v4

    move-object/from16 v16, v6

    move v4, v8

    .line 100
    iget-object v0, v15, Landroidx/core/graphics/drawable/IconCompat;->b:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/drawable/Icon;

    goto :goto_10

    :cond_e
    move-object/from16 v19, v3

    move-object/from16 v17, v4

    move-object/from16 v16, v6

    move v4, v8

    const/4 v0, 0x0

    .line 101
    :cond_f
    :goto_10
    new-instance v3, Landroid/app/Notification$Action$Builder;

    iget-object v5, v13, LQ0/c;->f:Ljava/lang/CharSequence;

    iget-object v6, v13, LQ0/c;->g:Landroid/app/PendingIntent;

    invoke-direct {v3, v0, v5, v6}, Landroid/app/Notification$Action$Builder;-><init>(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 102
    iget-object v0, v13, LQ0/c;->a:Landroid/os/Bundle;

    if-eqz v0, :cond_10

    .line 103
    new-instance v5, Landroid/os/Bundle;

    invoke-direct {v5, v0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    goto :goto_11

    .line 104
    :cond_10
    new-instance v5, Landroid/os/Bundle;

    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 105
    :goto_11
    iget-boolean v0, v13, LQ0/c;->c:Z

    invoke-virtual {v5, v11, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 106
    invoke-virtual {v3, v0}, Landroid/app/Notification$Action$Builder;->setAllowGeneratedReplies(Z)Landroid/app/Notification$Action$Builder;

    .line 107
    const-string v0, "android.support.action.semanticAction"

    const/4 v6, 0x0

    invoke-virtual {v5, v0, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const/16 v6, 0x1c

    if-lt v14, v6, :cond_11

    .line 108
    invoke-static {v3}, LQ0/f;->j(Landroid/app/Notification$Action$Builder;)V

    :cond_11
    const/16 v6, 0x1d

    if-lt v14, v6, :cond_12

    .line 109
    invoke-static {v3}, LQ0/g;->d(Landroid/app/Notification$Action$Builder;)V

    :cond_12
    const/16 v0, 0x1f

    if-lt v14, v0, :cond_13

    .line 110
    invoke-static {v3}, LQ0/h;->a(Landroid/app/Notification$Action$Builder;)V

    .line 111
    :cond_13
    const-string v0, "android.support.action.showsUserInterface"

    iget-boolean v6, v13, LQ0/c;->d:Z

    invoke-virtual {v5, v0, v6}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 112
    invoke-virtual {v3, v5}, Landroid/app/Notification$Action$Builder;->addExtras(Landroid/os/Bundle;)Landroid/app/Notification$Action$Builder;

    .line 113
    invoke-virtual {v3}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    move-result-object v0

    .line 114
    iget-object v3, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    invoke-virtual {v3, v0}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    move v8, v4

    move-object/from16 v6, v16

    move-object/from16 v4, v17

    move-object/from16 v3, v19

    const/16 v5, 0x1a

    const/4 v7, 0x0

    const/4 v9, 0x0

    goto/16 :goto_5

    :cond_14
    move-object/from16 v19, v3

    move-object/from16 v17, v4

    .line 115
    iget-object v0, v2, LQ0/d;->j:Landroid/os/Bundle;

    if-eqz v0, :cond_15

    .line 116
    iget-object v3, v1, LF0/n;->c:Ljava/lang/Object;

    check-cast v3, Landroid/os/Bundle;

    invoke-virtual {v3, v0}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 117
    :cond_15
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 118
    iget-object v3, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    iget-boolean v4, v2, LQ0/d;->h:Z

    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setShowWhen(Z)Landroid/app/Notification$Builder;

    .line 119
    iget-object v3, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    const/4 v4, 0x0

    .line 120
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setLocalOnly(Z)Landroid/app/Notification$Builder;

    .line 121
    iget-object v3, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    const/4 v4, 0x0

    .line 122
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setGroup(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 123
    iget-object v3, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    .line 124
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setSortKey(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 125
    iget-object v3, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    const/4 v4, 0x0

    .line 126
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setGroupSummary(Z)Landroid/app/Notification$Builder;

    .line 127
    iget-object v3, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    iget-object v5, v2, LQ0/d;->i:Ljava/lang/String;

    .line 128
    invoke-virtual {v3, v5}, Landroid/app/Notification$Builder;->setCategory(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 129
    iget-object v3, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    .line 130
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setColor(I)Landroid/app/Notification$Builder;

    .line 131
    iget-object v3, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    .line 132
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setVisibility(I)Landroid/app/Notification$Builder;

    .line 133
    iget-object v3, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    const/4 v4, 0x0

    .line 134
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setPublicVersion(Landroid/app/Notification;)Landroid/app/Notification$Builder;

    .line 135
    iget-object v3, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    move-object/from16 v4, v19

    iget-object v5, v4, Landroid/app/Notification;->sound:Landroid/net/Uri;

    iget-object v4, v4, Landroid/app/Notification;->audioAttributes:Landroid/media/AudioAttributes;

    .line 136
    invoke-virtual {v3, v5, v4}, Landroid/app/Notification$Builder;->setSound(Landroid/net/Uri;Landroid/media/AudioAttributes;)Landroid/app/Notification$Builder;

    .line 137
    iget-object v3, v2, LQ0/d;->n:Ljava/util/ArrayList;

    iget-object v4, v2, LQ0/d;->c:Ljava/util/ArrayList;

    const/16 v5, 0x1c

    if-ge v0, v5, :cond_1a

    if-nez v4, :cond_16

    const/4 v0, 0x0

    goto :goto_12

    .line 138
    :cond_16
    new-instance v0, Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v5

    invoke-direct {v0, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 139
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-nez v6, :cond_19

    :goto_12
    if-nez v0, :cond_17

    goto :goto_13

    :cond_17
    if-nez v3, :cond_18

    move-object v3, v0

    goto :goto_13

    .line 140
    :cond_18
    new-instance v5, Lj/g;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v6

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v7

    add-int/2addr v7, v6

    invoke-direct {v5, v7}, Lj/g;-><init>(I)V

    .line 141
    invoke-virtual {v5, v0}, Lj/g;->addAll(Ljava/util/Collection;)Z

    .line 142
    invoke-virtual {v5, v3}, Lj/g;->addAll(Ljava/util/Collection;)Z

    .line 143
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    goto :goto_13

    .line 144
    :cond_19
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    .line 145
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    :cond_1a
    :goto_13
    if-eqz v3, :cond_1b

    .line 147
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1b

    .line 148
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_14
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1b

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 149
    iget-object v5, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v5, Landroid/app/Notification$Builder;

    .line 150
    invoke-virtual {v5, v3}, Landroid/app/Notification$Builder;->addPerson(Ljava/lang/String;)Landroid/app/Notification$Builder;

    goto :goto_14

    .line 151
    :cond_1b
    iget-object v0, v2, LQ0/d;->d:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-lez v3, :cond_23

    .line 152
    iget-object v3, v2, LQ0/d;->j:Landroid/os/Bundle;

    if-nez v3, :cond_1c

    .line 153
    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    iput-object v3, v2, LQ0/d;->j:Landroid/os/Bundle;

    .line 154
    :cond_1c
    iget-object v3, v2, LQ0/d;->j:Landroid/os/Bundle;

    .line 155
    const-string v5, "android.car.EXTENSIONS"

    invoke-virtual {v3, v5}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v3

    if-nez v3, :cond_1d

    .line 156
    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 157
    :cond_1d
    new-instance v6, Landroid/os/Bundle;

    invoke-direct {v6, v3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 158
    new-instance v7, Landroid/os/Bundle;

    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    const/4 v8, 0x0

    .line 159
    :goto_15
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v9

    if-ge v8, v9, :cond_21

    .line 160
    invoke-static {v8}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v9

    .line 161
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LQ0/c;

    .line 162
    new-instance v12, Landroid/os/Bundle;

    invoke-direct {v12}, Landroid/os/Bundle;-><init>()V

    .line 163
    iget-object v13, v10, LQ0/c;->b:Landroidx/core/graphics/drawable/IconCompat;

    if-nez v13, :cond_1e

    .line 164
    iget v13, v10, LQ0/c;->e:I

    if-eqz v13, :cond_1e

    .line 165
    invoke-static {v13}, Landroidx/core/graphics/drawable/IconCompat;->a(I)Landroidx/core/graphics/drawable/IconCompat;

    move-result-object v13

    iput-object v13, v10, LQ0/c;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 166
    :cond_1e
    iget-object v13, v10, LQ0/c;->b:Landroidx/core/graphics/drawable/IconCompat;

    if-eqz v13, :cond_1f

    .line 167
    invoke-virtual {v13}, Landroidx/core/graphics/drawable/IconCompat;->b()I

    move-result v13

    goto :goto_16

    :cond_1f
    const/4 v13, 0x0

    :goto_16
    const-string v14, "icon"

    invoke-virtual {v12, v14, v13}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 168
    const-string v13, "title"

    iget-object v14, v10, LQ0/c;->f:Ljava/lang/CharSequence;

    invoke-virtual {v12, v13, v14}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 169
    const-string v13, "actionIntent"

    iget-object v14, v10, LQ0/c;->g:Landroid/app/PendingIntent;

    invoke-virtual {v12, v13, v14}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 170
    iget-object v13, v10, LQ0/c;->a:Landroid/os/Bundle;

    if-eqz v13, :cond_20

    .line 171
    new-instance v14, Landroid/os/Bundle;

    invoke-direct {v14, v13}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    goto :goto_17

    .line 172
    :cond_20
    new-instance v14, Landroid/os/Bundle;

    invoke-direct {v14}, Landroid/os/Bundle;-><init>()V

    .line 173
    :goto_17
    iget-boolean v13, v10, LQ0/c;->c:Z

    invoke-virtual {v14, v11, v13}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 174
    const-string v13, "extras"

    invoke-virtual {v12, v13, v14}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 175
    const-string v13, "remoteInputs"

    const/4 v14, 0x0

    invoke-virtual {v12, v13, v14}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 176
    const-string v13, "showsUserInterface"

    iget-boolean v10, v10, LQ0/c;->d:Z

    invoke-virtual {v12, v13, v10}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 177
    const-string v10, "semanticAction"

    const/4 v13, 0x0

    invoke-virtual {v12, v10, v13}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 178
    invoke-virtual {v7, v9, v12}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    add-int/lit8 v8, v8, 0x1

    goto :goto_15

    .line 179
    :cond_21
    const-string v0, "invisible_actions"

    invoke-virtual {v3, v0, v7}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 180
    invoke-virtual {v6, v0, v7}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 181
    iget-object v0, v2, LQ0/d;->j:Landroid/os/Bundle;

    if-nez v0, :cond_22

    .line 182
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    iput-object v0, v2, LQ0/d;->j:Landroid/os/Bundle;

    .line 183
    :cond_22
    iget-object v0, v2, LQ0/d;->j:Landroid/os/Bundle;

    .line 184
    invoke-virtual {v0, v5, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 185
    iget-object v0, v1, LF0/n;->c:Ljava/lang/Object;

    check-cast v0, Landroid/os/Bundle;

    invoke-virtual {v0, v5, v6}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 186
    :cond_23
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 187
    iget-object v3, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    iget-object v5, v2, LQ0/d;->j:Landroid/os/Bundle;

    invoke-virtual {v3, v5}, Landroid/app/Notification$Builder;->setExtras(Landroid/os/Bundle;)Landroid/app/Notification$Builder;

    .line 188
    iget-object v3, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    const/4 v5, 0x0

    .line 189
    invoke-virtual {v3, v5}, Landroid/app/Notification$Builder;->setRemoteInputHistory([Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    const/16 v3, 0x1a

    if-lt v0, v3, :cond_24

    .line 190
    iget-object v3, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    invoke-static {v3}, LQ0/e;->e(Landroid/app/Notification$Builder;)V

    .line 191
    iget-object v3, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    invoke-static {v3}, LQ0/e;->g(Landroid/app/Notification$Builder;)V

    .line 192
    iget-object v3, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    invoke-static {v3}, LQ0/e;->h(Landroid/app/Notification$Builder;)V

    .line 193
    iget-object v3, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    invoke-static {v3}, LQ0/e;->i(Landroid/app/Notification$Builder;)V

    .line 194
    iget-object v3, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    invoke-static {v3}, LQ0/e;->f(Landroid/app/Notification$Builder;)V

    .line 195
    invoke-static/range {v17 .. v17}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_24

    .line 196
    iget-object v3, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    const/4 v5, 0x0

    invoke-virtual {v3, v5}, Landroid/app/Notification$Builder;->setSound(Landroid/net/Uri;)Landroid/app/Notification$Builder;

    move-result-object v3

    const/4 v6, 0x0

    .line 197
    invoke-virtual {v3, v6}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    move-result-object v3

    .line 198
    invoke-virtual {v3, v6, v6, v6}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    move-result-object v3

    .line 199
    invoke-virtual {v3, v5}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    :cond_24
    const/16 v3, 0x1c

    if-lt v0, v3, :cond_25

    .line 200
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-nez v4, :cond_26

    :cond_25
    const/16 v3, 0x1d

    goto :goto_18

    :cond_26
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    .line 201
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 202
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    :goto_18
    if-lt v0, v3, :cond_27

    .line 203
    iget-object v0, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v0, Landroid/app/Notification$Builder;

    iget-boolean v2, v2, LQ0/d;->l:Z

    invoke-static {v0, v2}, LQ0/g;->b(Landroid/app/Notification$Builder;Z)V

    .line 204
    iget-object v0, v1, LF0/n;->b:Ljava/lang/Object;

    check-cast v0, Landroid/app/Notification$Builder;

    invoke-static {v0}, LQ0/g;->c(Landroid/app/Notification$Builder;)V

    :cond_27
    return-void

    nop

    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_7
        :pswitch_0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public constructor <init>(Landroidx/lifecycle/T;Landroidx/lifecycle/Q;Lg1/b;)V
    .locals 1

    const-string v0, "store"

    invoke-static {p1, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "extras"

    invoke-static {p3, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LF0/n;->b:Ljava/lang/Object;

    .line 4
    iput-object p2, p0, LF0/n;->a:Ljava/lang/Object;

    .line 5
    iput-object p3, p0, LF0/n;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF0/n;->b:Ljava/lang/Object;

    iput-object p2, p0, LF0/n;->a:Ljava/lang/Object;

    iput-object p3, p0, LF0/n;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/util/regex/Matcher;Ljava/lang/String;)V
    .locals 1

    const-string v0, "input"

    invoke-static {p2, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 213
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LF0/n;->b:Ljava/lang/Object;

    iput-object p2, p0, LF0/n;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lq0/D;)V
    .locals 1

    .line 210
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LF0/n;->b:Ljava/lang/Object;

    .line 211
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LF0/n;->c:Ljava/lang/Object;

    .line 212
    iput-object p1, p0, LF0/n;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public A(J)V
    .locals 1

    .line 1
    iget-object v0, p0, LF0/n;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lb0/b;

    .line 4
    .line 5
    iget-object v0, v0, Lb0/b;->d:Lb0/a;

    .line 6
    .line 7
    iput-wide p1, v0, Lb0/a;->d:J

    .line 8
    .line 9
    return-void
.end method

.method public B()V
    .locals 4

    .line 1
    iget-object v0, p0, LF0/n;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LP/l;

    .line 4
    .line 5
    iget-object v1, v0, LP/l;->c:Ljava/util/LinkedHashMap;

    .line 6
    .line 7
    iget-object v2, p0, LF0/n;->a:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Ljava/lang/String;

    .line 10
    .line 11
    invoke-interface {v1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Ljava/util/List;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-object v3, p0, LF0/n;->c:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v3, LA/K;

    .line 22
    .line 23
    invoke-interface {v1, v3}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    :cond_0
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-nez v3, :cond_1

    .line 33
    .line 34
    iget-object v0, v0, LP/l;->c:Ljava/util/LinkedHashMap;

    .line 35
    .line 36
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public C()V
    .locals 2

    .line 1
    iget-object v0, p0, LF0/n;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/lit8 v1, v1, -0x1

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, LF0/n;->a:Ljava/lang/Object;

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    const-string v0, "empty stack"

    .line 25
    .line 26
    invoke-static {v0}, LG/d;->S(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    throw v0
.end method

.method public a(JLjava/util/List;Z)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    iget-object v3, v0, LF0/n;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v3, Lk0/h;

    .line 8
    .line 9
    iget-object v4, v0, LF0/n;->c:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v4, Lj/t;

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    iput v5, v4, Lj/t;->e:I

    .line 15
    .line 16
    iget-object v6, v4, Lj/t;->a:[J

    .line 17
    .line 18
    sget-object v7, Lj/F;->a:[J

    .line 19
    .line 20
    const-wide/16 v8, 0xff

    .line 21
    .line 22
    const/4 v10, 0x7

    .line 23
    if-eq v6, v7, :cond_0

    .line 24
    .line 25
    invoke-static {v6}, Ls1/k;->y0([J)V

    .line 26
    .line 27
    .line 28
    iget-object v6, v4, Lj/t;->a:[J

    .line 29
    .line 30
    iget v7, v4, Lj/t;->d:I

    .line 31
    .line 32
    shr-int/lit8 v11, v7, 0x3

    .line 33
    .line 34
    and-int/2addr v7, v10

    .line 35
    shl-int/lit8 v7, v7, 0x3

    .line 36
    .line 37
    aget-wide v12, v6, v11

    .line 38
    .line 39
    shl-long v14, v8, v7

    .line 40
    .line 41
    not-long v8, v14

    .line 42
    and-long v7, v12, v8

    .line 43
    .line 44
    or-long/2addr v7, v14

    .line 45
    aput-wide v7, v6, v11

    .line 46
    .line 47
    :cond_0
    iget-object v6, v4, Lj/t;->c:[Ljava/lang/Object;

    .line 48
    .line 49
    iget v7, v4, Lj/t;->d:I

    .line 50
    .line 51
    invoke-static {v6, v5, v7}, Ls1/k;->x0([Ljava/lang/Object;II)V

    .line 52
    .line 53
    .line 54
    iget v6, v4, Lj/t;->d:I

    .line 55
    .line 56
    invoke-static {v6}, Lj/F;->c(I)I

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    iget v7, v4, Lj/t;->e:I

    .line 61
    .line 62
    sub-int/2addr v6, v7

    .line 63
    iput v6, v4, Lj/t;->f:I

    .line 64
    .line 65
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    const/4 v7, 0x1

    .line 70
    move-object v11, v3

    .line 71
    move v8, v5

    .line 72
    move v9, v7

    .line 73
    :goto_0
    if-ge v8, v6, :cond_8

    .line 74
    .line 75
    move-object/from16 v12, p3

    .line 76
    .line 77
    invoke-interface {v12, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v13

    .line 81
    check-cast v13, LS/p;

    .line 82
    .line 83
    if-eqz v9, :cond_6

    .line 84
    .line 85
    iget-object v14, v11, Lk0/h;->a:LI/d;

    .line 86
    .line 87
    iget v15, v14, LI/d;->f:I

    .line 88
    .line 89
    if-lez v15, :cond_3

    .line 90
    .line 91
    iget-object v14, v14, LI/d;->d:[Ljava/lang/Object;

    .line 92
    .line 93
    move/from16 v18, v5

    .line 94
    .line 95
    :goto_1
    aget-object v19, v14, v18

    .line 96
    .line 97
    move-object/from16 v5, v19

    .line 98
    .line 99
    check-cast v5, Lk0/g;

    .line 100
    .line 101
    iget-object v5, v5, Lk0/g;->b:LS/p;

    .line 102
    .line 103
    invoke-static {v5, v13}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    if-eqz v5, :cond_1

    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_1
    add-int/lit8 v5, v18, 0x1

    .line 111
    .line 112
    if-lt v5, v15, :cond_2

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_2
    move/from16 v18, v5

    .line 116
    .line 117
    const/4 v5, 0x0

    .line 118
    goto :goto_1

    .line 119
    :cond_3
    :goto_2
    const/16 v19, 0x0

    .line 120
    .line 121
    :goto_3
    move-object/from16 v5, v19

    .line 122
    .line 123
    check-cast v5, Lk0/g;

    .line 124
    .line 125
    if-eqz v5, :cond_5

    .line 126
    .line 127
    iput-boolean v7, v5, Lk0/g;->h:Z

    .line 128
    .line 129
    iget-object v11, v5, Lk0/g;->c:LL/m;

    .line 130
    .line 131
    invoke-virtual {v11, v1, v2}, LL/m;->a(J)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v4, v1, v2}, Lj/t;->b(J)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v11

    .line 138
    if-nez v11, :cond_4

    .line 139
    .line 140
    new-instance v11, Lj/x;

    .line 141
    .line 142
    invoke-direct {v11}, Lj/x;-><init>()V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v4, v1, v2, v11}, Lj/t;->d(JLj/x;)V

    .line 146
    .line 147
    .line 148
    :cond_4
    check-cast v11, Lj/x;

    .line 149
    .line 150
    invoke-virtual {v11, v5}, Lj/x;->a(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    :goto_4
    move-object v11, v5

    .line 154
    goto :goto_5

    .line 155
    :cond_5
    const/4 v9, 0x0

    .line 156
    :cond_6
    new-instance v5, Lk0/g;

    .line 157
    .line 158
    invoke-direct {v5, v13}, Lk0/g;-><init>(LS/p;)V

    .line 159
    .line 160
    .line 161
    iget-object v13, v5, Lk0/g;->c:LL/m;

    .line 162
    .line 163
    invoke-virtual {v13, v1, v2}, LL/m;->a(J)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v4, v1, v2}, Lj/t;->b(J)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v13

    .line 170
    if-nez v13, :cond_7

    .line 171
    .line 172
    new-instance v13, Lj/x;

    .line 173
    .line 174
    invoke-direct {v13}, Lj/x;-><init>()V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v4, v1, v2, v13}, Lj/t;->d(JLj/x;)V

    .line 178
    .line 179
    .line 180
    :cond_7
    check-cast v13, Lj/x;

    .line 181
    .line 182
    invoke-virtual {v13, v5}, Lj/x;->a(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    iget-object v11, v11, Lk0/h;->a:LI/d;

    .line 186
    .line 187
    invoke-virtual {v11, v5}, LI/d;->b(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    goto :goto_4

    .line 191
    :goto_5
    add-int/lit8 v8, v8, 0x1

    .line 192
    .line 193
    const/4 v5, 0x0

    .line 194
    goto :goto_0

    .line 195
    :cond_8
    if-eqz p4, :cond_e

    .line 196
    .line 197
    iget-object v1, v4, Lj/t;->b:[J

    .line 198
    .line 199
    iget-object v2, v4, Lj/t;->c:[Ljava/lang/Object;

    .line 200
    .line 201
    iget-object v4, v4, Lj/t;->a:[J

    .line 202
    .line 203
    array-length v5, v4

    .line 204
    add-int/lit8 v5, v5, -0x2

    .line 205
    .line 206
    if-ltz v5, :cond_e

    .line 207
    .line 208
    const/4 v6, 0x0

    .line 209
    :goto_6
    aget-wide v8, v4, v6

    .line 210
    .line 211
    not-long v11, v8

    .line 212
    shl-long/2addr v11, v10

    .line 213
    and-long/2addr v11, v8

    .line 214
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    and-long/2addr v11, v13

    .line 220
    cmp-long v11, v11, v13

    .line 221
    .line 222
    if-eqz v11, :cond_d

    .line 223
    .line 224
    sub-int v11, v6, v5

    .line 225
    .line 226
    not-int v11, v11

    .line 227
    ushr-int/lit8 v11, v11, 0x1f

    .line 228
    .line 229
    const/16 v12, 0x8

    .line 230
    .line 231
    rsub-int/lit8 v11, v11, 0x8

    .line 232
    .line 233
    const/4 v13, 0x0

    .line 234
    :goto_7
    if-ge v13, v11, :cond_c

    .line 235
    .line 236
    const-wide/16 v14, 0xff

    .line 237
    .line 238
    and-long v16, v8, v14

    .line 239
    .line 240
    const-wide/16 v18, 0x80

    .line 241
    .line 242
    cmp-long v16, v16, v18

    .line 243
    .line 244
    if-gez v16, :cond_b

    .line 245
    .line 246
    shl-int/lit8 v16, v6, 0x3

    .line 247
    .line 248
    add-int v16, v16, v13

    .line 249
    .line 250
    aget-wide v14, v1, v16

    .line 251
    .line 252
    aget-object v16, v2, v16

    .line 253
    .line 254
    move-object/from16 v10, v16

    .line 255
    .line 256
    check-cast v10, Lj/x;

    .line 257
    .line 258
    iget-object v12, v3, Lk0/h;->a:LI/d;

    .line 259
    .line 260
    iget v7, v12, LI/d;->f:I

    .line 261
    .line 262
    if-lez v7, :cond_a

    .line 263
    .line 264
    iget-object v12, v12, LI/d;->d:[Ljava/lang/Object;

    .line 265
    .line 266
    const/16 v18, 0x0

    .line 267
    .line 268
    :goto_8
    aget-object v19, v12, v18

    .line 269
    .line 270
    move-object/from16 v0, v19

    .line 271
    .line 272
    check-cast v0, Lk0/g;

    .line 273
    .line 274
    invoke-virtual {v0, v14, v15, v10}, Lk0/g;->i(JLj/x;)V

    .line 275
    .line 276
    .line 277
    move-object/from16 v16, v1

    .line 278
    .line 279
    const/4 v0, 0x1

    .line 280
    add-int/lit8 v1, v18, 0x1

    .line 281
    .line 282
    if-lt v1, v7, :cond_9

    .line 283
    .line 284
    goto :goto_9

    .line 285
    :cond_9
    move-object/from16 v0, p0

    .line 286
    .line 287
    move/from16 v18, v1

    .line 288
    .line 289
    move-object/from16 v1, v16

    .line 290
    .line 291
    goto :goto_8

    .line 292
    :cond_a
    move-object/from16 v16, v1

    .line 293
    .line 294
    const/4 v0, 0x1

    .line 295
    :goto_9
    const/16 v1, 0x8

    .line 296
    .line 297
    goto :goto_a

    .line 298
    :cond_b
    move-object/from16 v16, v1

    .line 299
    .line 300
    move v0, v7

    .line 301
    move v1, v12

    .line 302
    :goto_a
    shr-long/2addr v8, v1

    .line 303
    add-int/lit8 v13, v13, 0x1

    .line 304
    .line 305
    move v7, v0

    .line 306
    move v12, v1

    .line 307
    move-object/from16 v1, v16

    .line 308
    .line 309
    const/4 v10, 0x7

    .line 310
    move-object/from16 v0, p0

    .line 311
    .line 312
    goto :goto_7

    .line 313
    :cond_c
    move-object/from16 v16, v1

    .line 314
    .line 315
    move v0, v7

    .line 316
    move v1, v12

    .line 317
    if-ne v11, v1, :cond_e

    .line 318
    .line 319
    goto :goto_b

    .line 320
    :cond_d
    move-object/from16 v16, v1

    .line 321
    .line 322
    move v0, v7

    .line 323
    :goto_b
    if-eq v6, v5, :cond_e

    .line 324
    .line 325
    add-int/lit8 v6, v6, 0x1

    .line 326
    .line 327
    move v7, v0

    .line 328
    move-object/from16 v1, v16

    .line 329
    .line 330
    const/4 v10, 0x7

    .line 331
    move-object/from16 v0, p0

    .line 332
    .line 333
    goto :goto_6

    .line 334
    :cond_e
    return-void
.end method

.method public b()V
    .locals 1

    .line 1
    iget-object v0, p0, LF0/n;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LF0/n;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lq0/D;

    .line 11
    .line 12
    iput-object v0, p0, LF0/n;->a:Ljava/lang/Object;

    .line 13
    .line 14
    iget-object v0, p0, LF0/n;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lq0/D;

    .line 17
    .line 18
    invoke-virtual {v0}, Lq0/D;->L()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public c(Ly/s;Z)Z
    .locals 9

    .line 1
    iget-object v0, p0, LF0/n;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lk0/h;

    .line 4
    .line 5
    iget-object v1, p1, Ly/s;->e:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lj/m;

    .line 8
    .line 9
    iget-object v2, p0, LF0/n;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Lo0/p;

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2, p1, p2}, Lk0/h;->a(Lj/m;Lo0/p;Ly/s;Z)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    return v2

    .line 21
    :cond_0
    iget-object v1, v0, Lk0/h;->a:LI/d;

    .line 22
    .line 23
    iget v3, v1, LI/d;->f:I

    .line 24
    .line 25
    const/4 v4, 0x1

    .line 26
    if-lez v3, :cond_4

    .line 27
    .line 28
    iget-object v5, v1, LI/d;->d:[Ljava/lang/Object;

    .line 29
    .line 30
    move v6, v2

    .line 31
    move v7, v6

    .line 32
    :cond_1
    aget-object v8, v5, v6

    .line 33
    .line 34
    check-cast v8, Lk0/g;

    .line 35
    .line 36
    invoke-virtual {v8, p1, p2}, Lk0/g;->h(Ly/s;Z)Z

    .line 37
    .line 38
    .line 39
    move-result v8

    .line 40
    if-nez v8, :cond_3

    .line 41
    .line 42
    if-eqz v7, :cond_2

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    move v7, v2

    .line 46
    goto :goto_1

    .line 47
    :cond_3
    :goto_0
    move v7, v4

    .line 48
    :goto_1
    add-int/lit8 v6, v6, 0x1

    .line 49
    .line 50
    if-lt v6, v3, :cond_1

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_4
    move v7, v2

    .line 54
    :goto_2
    iget p2, v1, LI/d;->f:I

    .line 55
    .line 56
    if-lez p2, :cond_8

    .line 57
    .line 58
    iget-object v1, v1, LI/d;->d:[Ljava/lang/Object;

    .line 59
    .line 60
    move v3, v2

    .line 61
    move v5, v3

    .line 62
    :cond_5
    aget-object v6, v1, v3

    .line 63
    .line 64
    check-cast v6, Lk0/g;

    .line 65
    .line 66
    invoke-virtual {v6, p1}, Lk0/g;->g(Ly/s;)Z

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    if-nez v6, :cond_7

    .line 71
    .line 72
    if-eqz v5, :cond_6

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_6
    move v5, v2

    .line 76
    goto :goto_4

    .line 77
    :cond_7
    :goto_3
    move v5, v4

    .line 78
    :goto_4
    add-int/lit8 v3, v3, 0x1

    .line 79
    .line 80
    if-lt v3, p2, :cond_5

    .line 81
    .line 82
    goto :goto_5

    .line 83
    :cond_8
    move v5, v2

    .line 84
    :goto_5
    invoke-virtual {v0, p1}, Lk0/h;->c(Ly/s;)V

    .line 85
    .line 86
    .line 87
    if-nez v5, :cond_9

    .line 88
    .line 89
    if-eqz v7, :cond_a

    .line 90
    .line 91
    :cond_9
    move v2, v4

    .line 92
    :cond_a
    return v2
.end method

.method public d(JJLx1/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p5, Lj0/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, Lj0/a;

    .line 7
    .line 8
    iget v1, v0, Lj0/a;->i:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lj0/a;->i:I

    .line 18
    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lj0/a;

    .line 22
    .line 23
    invoke-direct {v0, p0, p5}, Lj0/a;-><init>(LF0/n;Lx1/c;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p5, v6, Lj0/a;->g:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 30
    .line 31
    iget v1, v6, Lj0/a;->i:I

    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    if-ne v1, v2, :cond_1

    .line 37
    .line 38
    invoke-static {p5}, LY/d;->o0(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :cond_2
    invoke-static {p5}, LY/d;->o0(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p5, p0, LF0/n;->b:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p5, Lj0/e;

    .line 56
    .line 57
    const/4 v1, 0x0

    .line 58
    if-eqz p5, :cond_3

    .line 59
    .line 60
    iget-boolean v3, p5, LS/p;->p:Z

    .line 61
    .line 62
    if-eqz v3, :cond_3

    .line 63
    .line 64
    invoke-static {p5}, Lq0/f;->k(Lq0/p0;)Lq0/p0;

    .line 65
    .line 66
    .line 67
    move-result-object p5

    .line 68
    move-object v1, p5

    .line 69
    check-cast v1, Lj0/e;

    .line 70
    .line 71
    :cond_3
    if-eqz v1, :cond_5

    .line 72
    .line 73
    iput v2, v6, Lj0/a;->i:I

    .line 74
    .line 75
    move-wide v2, p1

    .line 76
    move-wide v4, p3

    .line 77
    invoke-virtual/range {v1 .. v6}, Lj0/e;->x0(JJLx1/c;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p5

    .line 81
    if-ne p5, v0, :cond_4

    .line 82
    .line 83
    return-object v0

    .line 84
    :cond_4
    :goto_2
    check-cast p5, LL0/o;

    .line 85
    .line 86
    iget-wide p1, p5, LL0/o;->a:J

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_5
    const-wide/16 p1, 0x0

    .line 90
    .line 91
    :goto_3
    new-instance p3, LL0/o;

    .line 92
    .line 93
    invoke-direct {p3, p1, p2}, LL0/o;-><init>(J)V

    .line 94
    .line 95
    .line 96
    return-object p3
.end method

.method public e(JLx1/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p3, Lj0/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lj0/b;

    .line 7
    .line 8
    iget v1, v0, Lj0/b;->i:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lj0/b;->i:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lj0/b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lj0/b;-><init>(LF0/n;Lx1/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lj0/b;->g:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 28
    .line 29
    iget v2, v0, Lj0/b;->i:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p3}, LY/d;->o0(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p1

    .line 48
    :cond_2
    invoke-static {p3}, LY/d;->o0(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p3, p0, LF0/n;->b:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p3, Lj0/e;

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    if-eqz p3, :cond_3

    .line 57
    .line 58
    iget-boolean v4, p3, LS/p;->p:Z

    .line 59
    .line 60
    if-eqz v4, :cond_3

    .line 61
    .line 62
    invoke-static {p3}, Lq0/f;->k(Lq0/p0;)Lq0/p0;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    move-object v2, p3

    .line 67
    check-cast v2, Lj0/e;

    .line 68
    .line 69
    :cond_3
    if-eqz v2, :cond_5

    .line 70
    .line 71
    iput v3, v0, Lj0/b;->i:I

    .line 72
    .line 73
    invoke-virtual {v2, p1, p2, v0}, Lj0/e;->z0(JLv1/d;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p3

    .line 77
    if-ne p3, v1, :cond_4

    .line 78
    .line 79
    return-object v1

    .line 80
    :cond_4
    :goto_1
    check-cast p3, LL0/o;

    .line 81
    .line 82
    iget-wide p1, p3, LL0/o;->a:J

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_5
    const-wide/16 p1, 0x0

    .line 86
    .line 87
    :goto_2
    new-instance p3, LL0/o;

    .line 88
    .line 89
    invoke-direct {p3, p1, p2}, LL0/o;-><init>(J)V

    .line 90
    .line 91
    .line 92
    return-object p3
.end method

.method public f(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LF0/n;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object v1, p0, LF0/n;->a:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, LF0/n;->a:Ljava/lang/Object;

    .line 11
    .line 12
    return-void
.end method

.method public g()Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->getId()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    sget-wide v2, LG/b;->a:J

    .line 10
    .line 11
    cmp-long v2, v0, v2

    .line 12
    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, LF0/n;->c:Ljava/lang/Object;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v2, p0, LF0/n;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v2, Ljava/util/concurrent/atomic/AtomicReference;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, LO/s;

    .line 27
    .line 28
    invoke-virtual {v2, v0, v1}, LO/s;->a(J)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-ltz v0, :cond_1

    .line 33
    .line 34
    iget-object v1, v2, LO/s;->c:[Ljava/lang/Object;

    .line 35
    .line 36
    aget-object v0, v1, v0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 v0, 0x0

    .line 40
    :goto_0
    return-object v0
.end method

.method public h()LZ/p;
    .locals 1

    .line 1
    iget-object v0, p0, LF0/n;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lb0/b;

    .line 4
    .line 5
    iget-object v0, v0, Lb0/b;->d:Lb0/a;

    .line 6
    .line 7
    iget-object v0, v0, Lb0/a;->c:LZ/p;

    .line 8
    .line 9
    return-object v0
.end method

.method public i()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LF0/n;->a:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()LL0/b;
    .locals 1

    .line 1
    iget-object v0, p0, LF0/n;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lb0/b;

    .line 4
    .line 5
    iget-object v0, v0, Lb0/b;->d:Lb0/a;

    .line 6
    .line 7
    iget-object v0, v0, Lb0/a;->a:LL0/b;

    .line 8
    .line 9
    return-object v0
.end method

.method public k()Lc0/b;
    .locals 1

    .line 1
    iget-object v0, p0, LF0/n;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lc0/b;

    .line 4
    .line 5
    return-object v0
.end method

.method public l()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, LF0/n;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LL1/d;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, LL1/d;

    .line 8
    .line 9
    invoke-direct {v0, p0}, LL1/d;-><init>(LF0/n;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LF0/n;->c:Ljava/lang/Object;

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, LF0/n;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, LL1/d;

    .line 17
    .line 18
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public m()Lw/O;
    .locals 1

    .line 1
    iget-object v0, p0, LF0/n;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lw/O;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    const-string v0, "keyboardActions"

    .line 9
    .line 10
    invoke-static {v0}, LD1/i;->h(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    throw v0
.end method

.method public n()LL0/k;
    .locals 1

    .line 1
    iget-object v0, p0, LF0/n;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lb0/b;

    .line 4
    .line 5
    iget-object v0, v0, Lb0/b;->d:Lb0/a;

    .line 6
    .line 7
    iget-object v0, v0, Lb0/a;->b:LL0/k;

    .line 8
    .line 9
    return-object v0
.end method

.method public o()LI1/d;
    .locals 2

    .line 1
    iget-object v0, p0, LF0/n;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/regex/Matcher;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->start()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->end()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {v1, v0}, La/a;->O(II)LI1/d;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public p()J
    .locals 2

    .line 1
    iget-object v0, p0, LF0/n;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lb0/b;

    .line 4
    .line 5
    iget-object v0, v0, Lb0/b;->d:Lb0/a;

    .line 6
    .line 7
    iget-wide v0, v0, Lb0/a;->d:J

    .line 8
    .line 9
    return-wide v0
.end method

.method public q(LD1/e;Ljava/lang/String;)Landroidx/lifecycle/O;
    .locals 5

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p2, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LF0/n;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroidx/lifecycle/T;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget-object v0, v0, Landroidx/lifecycle/T;->a:Ljava/util/LinkedHashMap;

    .line 14
    .line 15
    invoke-virtual {v0, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Landroidx/lifecycle/O;

    .line 20
    .line 21
    const-string v2, "jClass"

    .line 22
    .line 23
    iget-object v3, p1, LD1/e;->d:Ljava/lang/Class;

    .line 24
    .line 25
    invoke-static {v3, v2}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    sget-object v2, LD1/e;->e:Ljava/util/Map;

    .line 29
    .line 30
    const-string v4, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>"

    .line 31
    .line 32
    invoke-static {v2, v4}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Ljava/lang/Integer;

    .line 40
    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    invoke-static {v2, v1}, LD1/w;->e(ILjava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-virtual {v3}, Ljava/lang/Class;->isPrimitive()Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_1

    .line 57
    .line 58
    invoke-static {v3}, LD1/u;->a(Ljava/lang/Class;)LD1/e;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-static {v2}, La/a;->D(LJ1/b;)Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    :cond_1
    invoke-virtual {v3, v1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    :goto_0
    iget-object v3, p0, LF0/n;->a:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v3, Landroidx/lifecycle/Q;

    .line 73
    .line 74
    if-eqz v2, :cond_3

    .line 75
    .line 76
    instance-of p1, v3, Landroidx/lifecycle/M;

    .line 77
    .line 78
    if-eqz p1, :cond_2

    .line 79
    .line 80
    check-cast v3, Landroidx/lifecycle/M;

    .line 81
    .line 82
    invoke-static {v1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    iget-object p1, v3, Landroidx/lifecycle/M;->d:Landroidx/lifecycle/p;

    .line 86
    .line 87
    if-eqz p1, :cond_2

    .line 88
    .line 89
    iget-object p2, v3, Landroidx/lifecycle/M;->e:Lk1/e;

    .line 90
    .line 91
    invoke-static {p2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    invoke-static {v1, p2, p1}, Landroidx/lifecycle/J;->a(Landroidx/lifecycle/O;Lk1/e;Landroidx/lifecycle/p;)V

    .line 95
    .line 96
    .line 97
    :cond_2
    const-string p1, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel"

    .line 98
    .line 99
    invoke-static {v1, p1}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    return-object v1

    .line 103
    :cond_3
    new-instance v1, Lg1/c;

    .line 104
    .line 105
    iget-object v2, p0, LF0/n;->c:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v2, Lg1/b;

    .line 108
    .line 109
    invoke-direct {v1, v2}, Lg1/c;-><init>(Lg1/b;)V

    .line 110
    .line 111
    .line 112
    sget-object v2, Li1/d;->a:Li1/d;

    .line 113
    .line 114
    iget-object v4, v1, Lg1/b;->a:Ljava/util/LinkedHashMap;

    .line 115
    .line 116
    invoke-interface {v4, v2, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    :try_start_0
    invoke-interface {v3, p1, v1}, Landroidx/lifecycle/Q;->a(LD1/e;Lg1/c;)Landroidx/lifecycle/O;

    .line 120
    .line 121
    .line 122
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/AbstractMethodError; {:try_start_0 .. :try_end_0} :catch_0

    .line 123
    goto :goto_1

    .line 124
    :catch_0
    :try_start_1
    invoke-static {p1}, La/a;->C(LD1/e;)Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-interface {v3, v2, v1}, Landroidx/lifecycle/Q;->c(Ljava/lang/Class;Lg1/c;)Landroidx/lifecycle/O;

    .line 129
    .line 130
    .line 131
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/AbstractMethodError; {:try_start_1 .. :try_end_1} :catch_1

    .line 132
    goto :goto_1

    .line 133
    :catch_1
    invoke-static {p1}, La/a;->C(LD1/e;)Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-interface {v3, p1}, Landroidx/lifecycle/Q;->b(Ljava/lang/Class;)Landroidx/lifecycle/O;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    :goto_1
    const-string v1, "viewModel"

    .line 142
    .line 143
    invoke-static {p1, v1}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-interface {v0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    check-cast p2, Landroidx/lifecycle/O;

    .line 151
    .line 152
    if-eqz p2, :cond_4

    .line 153
    .line 154
    invoke-virtual {p2}, Landroidx/lifecycle/O;->b()V

    .line 155
    .line 156
    .line 157
    :cond_4
    return-object p1
.end method

.method public r(Ljava/lang/CharSequence;IILc1/u;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iget v1, p4, Lc1/u;->c:I

    .line 3
    .line 4
    and-int/lit8 v1, v1, 0x3

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v1, :cond_4

    .line 9
    .line 10
    iget-object v1, p0, LF0/n;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lc1/d;

    .line 13
    .line 14
    invoke-virtual {p4}, Lc1/u;->c()Ld1/a;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    const/16 v5, 0x8

    .line 19
    .line 20
    invoke-virtual {v4, v5}, Ld1/c;->a(I)I

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    if-eqz v5, :cond_0

    .line 25
    .line 26
    iget-object v6, v4, Ld1/c;->b:Ljava/nio/ByteBuffer;

    .line 27
    .line 28
    iget v4, v4, Ld1/c;->a:I

    .line 29
    .line 30
    add-int/2addr v5, v4

    .line 31
    invoke-virtual {v6, v5}, Ljava/nio/ByteBuffer;->getShort(I)S

    .line 32
    .line 33
    .line 34
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    sget-object v4, Lc1/d;->b:Ljava/lang/ThreadLocal;

    .line 38
    .line 39
    invoke-virtual {v4}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    if-nez v5, :cond_1

    .line 44
    .line 45
    new-instance v5, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4, v5}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    invoke-virtual {v4}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    check-cast v4, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 60
    .line 61
    .line 62
    :goto_0
    if-ge p2, p3, :cond_2

    .line 63
    .line 64
    invoke-interface {p1, p2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    add-int/2addr p2, v0

    .line 72
    goto :goto_0

    .line 73
    :cond_2
    iget-object p1, v1, Lc1/d;->a:Landroid/text/TextPaint;

    .line 74
    .line 75
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    sget p3, LT0/b;->a:I

    .line 80
    .line 81
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->hasGlyph(Ljava/lang/String;)Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    iget p2, p4, Lc1/u;->c:I

    .line 86
    .line 87
    and-int/lit8 p2, p2, 0x4

    .line 88
    .line 89
    if-eqz p1, :cond_3

    .line 90
    .line 91
    or-int/lit8 p1, p2, 0x2

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_3
    or-int/lit8 p1, p2, 0x1

    .line 95
    .line 96
    :goto_1
    iput p1, p4, Lc1/u;->c:I

    .line 97
    .line 98
    :cond_4
    iget p1, p4, Lc1/u;->c:I

    .line 99
    .line 100
    and-int/lit8 p1, p1, 0x3

    .line 101
    .line 102
    if-ne p1, v2, :cond_5

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_5
    move v0, v3

    .line 106
    :goto_2
    return v0
.end method

.method public s()Z
    .locals 2

    .line 1
    iget-object v0, p0, LF0/n;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LE0/t;

    .line 4
    .line 5
    iget-object v0, v0, LE0/t;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v1, p0, LF0/n;->a:Ljava/lang/Object;

    .line 8
    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, LF0/n;->c:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, LF0/n;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, LF0/n;->s()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 27
    :goto_1
    return v0
.end method

.method public t()V
    .locals 1

    .line 1
    iget-object v0, p0, LF0/n;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lq0/D;

    .line 4
    .line 5
    iget-object v0, v0, Lq0/D;->l:Lr0/w;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lr0/w;->w()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public u(Ljava/lang/CharSequence;IIIZLc1/o;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    move-object/from16 v4, p6

    .line 10
    .line 11
    new-instance v5, LD0/b;

    .line 12
    .line 13
    iget-object v6, v0, LF0/n;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v6, Lc1/t;

    .line 16
    .line 17
    iget-object v6, v6, Lc1/t;->f:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v6, Lc1/s;

    .line 20
    .line 21
    invoke-direct {v5, v6}, LD0/b;-><init>(Lc1/s;)V

    .line 22
    .line 23
    .line 24
    invoke-static/range {p1 .. p2}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    .line 25
    .line 26
    .line 27
    move-result v6

    .line 28
    const/4 v7, 0x1

    .line 29
    const/4 v8, 0x0

    .line 30
    move v9, v6

    .line 31
    move v11, v7

    .line 32
    move v10, v8

    .line 33
    move/from16 v6, p2

    .line 34
    .line 35
    :cond_0
    :goto_0
    move v8, v6

    .line 36
    :goto_1
    const/4 v12, 0x2

    .line 37
    if-ge v6, v2, :cond_f

    .line 38
    .line 39
    if-ge v10, v3, :cond_f

    .line 40
    .line 41
    if-eqz v11, :cond_f

    .line 42
    .line 43
    iget-object v13, v5, LD0/b;->f:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v13, Lc1/s;

    .line 46
    .line 47
    iget-object v13, v13, Lc1/s;->a:Landroid/util/SparseArray;

    .line 48
    .line 49
    if-nez v13, :cond_1

    .line 50
    .line 51
    const/4 v13, 0x0

    .line 52
    goto :goto_2

    .line 53
    :cond_1
    invoke-virtual {v13, v9}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v13

    .line 57
    check-cast v13, Lc1/s;

    .line 58
    .line 59
    :goto_2
    iget v14, v5, LD0/b;->b:I

    .line 60
    .line 61
    const/4 v15, 0x3

    .line 62
    if-eq v14, v12, :cond_3

    .line 63
    .line 64
    if-nez v13, :cond_2

    .line 65
    .line 66
    invoke-virtual {v5}, LD0/b;->c()V

    .line 67
    .line 68
    .line 69
    :goto_3
    move v13, v7

    .line 70
    goto :goto_6

    .line 71
    :cond_2
    iput v12, v5, LD0/b;->b:I

    .line 72
    .line 73
    iput-object v13, v5, LD0/b;->f:Ljava/lang/Object;

    .line 74
    .line 75
    iput v7, v5, LD0/b;->d:I

    .line 76
    .line 77
    :goto_4
    move v13, v12

    .line 78
    goto :goto_6

    .line 79
    :cond_3
    if-eqz v13, :cond_4

    .line 80
    .line 81
    iput-object v13, v5, LD0/b;->f:Ljava/lang/Object;

    .line 82
    .line 83
    iget v13, v5, LD0/b;->d:I

    .line 84
    .line 85
    add-int/2addr v13, v7

    .line 86
    iput v13, v5, LD0/b;->d:I

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_4
    const v13, 0xfe0e

    .line 90
    .line 91
    .line 92
    if-ne v9, v13, :cond_5

    .line 93
    .line 94
    invoke-virtual {v5}, LD0/b;->c()V

    .line 95
    .line 96
    .line 97
    goto :goto_3

    .line 98
    :cond_5
    const v13, 0xfe0f

    .line 99
    .line 100
    .line 101
    if-ne v9, v13, :cond_6

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_6
    iget-object v13, v5, LD0/b;->f:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v13, Lc1/s;

    .line 107
    .line 108
    iget-object v14, v13, Lc1/s;->b:Lc1/u;

    .line 109
    .line 110
    if-eqz v14, :cond_9

    .line 111
    .line 112
    iget v14, v5, LD0/b;->d:I

    .line 113
    .line 114
    if-ne v14, v7, :cond_8

    .line 115
    .line 116
    invoke-virtual {v5}, LD0/b;->d()Z

    .line 117
    .line 118
    .line 119
    move-result v13

    .line 120
    if-eqz v13, :cond_7

    .line 121
    .line 122
    iget-object v13, v5, LD0/b;->f:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v13, Lc1/s;

    .line 125
    .line 126
    iput-object v13, v5, LD0/b;->g:Ljava/lang/Object;

    .line 127
    .line 128
    invoke-virtual {v5}, LD0/b;->c()V

    .line 129
    .line 130
    .line 131
    :goto_5
    move v13, v15

    .line 132
    goto :goto_6

    .line 133
    :cond_7
    invoke-virtual {v5}, LD0/b;->c()V

    .line 134
    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_8
    iput-object v13, v5, LD0/b;->g:Ljava/lang/Object;

    .line 138
    .line 139
    invoke-virtual {v5}, LD0/b;->c()V

    .line 140
    .line 141
    .line 142
    goto :goto_5

    .line 143
    :cond_9
    invoke-virtual {v5}, LD0/b;->c()V

    .line 144
    .line 145
    .line 146
    goto :goto_3

    .line 147
    :goto_6
    iput v9, v5, LD0/b;->c:I

    .line 148
    .line 149
    if-eq v13, v7, :cond_e

    .line 150
    .line 151
    if-eq v13, v12, :cond_c

    .line 152
    .line 153
    if-eq v13, v15, :cond_a

    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_a
    if-nez p5, :cond_b

    .line 157
    .line 158
    iget-object v12, v5, LD0/b;->g:Ljava/lang/Object;

    .line 159
    .line 160
    check-cast v12, Lc1/s;

    .line 161
    .line 162
    iget-object v12, v12, Lc1/s;->b:Lc1/u;

    .line 163
    .line 164
    invoke-virtual {v0, v1, v8, v6, v12}, LF0/n;->r(Ljava/lang/CharSequence;IILc1/u;)Z

    .line 165
    .line 166
    .line 167
    move-result v12

    .line 168
    if-nez v12, :cond_0

    .line 169
    .line 170
    :cond_b
    iget-object v11, v5, LD0/b;->g:Ljava/lang/Object;

    .line 171
    .line 172
    check-cast v11, Lc1/s;

    .line 173
    .line 174
    iget-object v11, v11, Lc1/s;->b:Lc1/u;

    .line 175
    .line 176
    invoke-interface {v4, v1, v8, v6, v11}, Lc1/o;->d(Ljava/lang/CharSequence;IILc1/u;)Z

    .line 177
    .line 178
    .line 179
    move-result v11

    .line 180
    add-int/lit8 v10, v10, 0x1

    .line 181
    .line 182
    goto/16 :goto_0

    .line 183
    .line 184
    :cond_c
    invoke-static {v9}, Ljava/lang/Character;->charCount(I)I

    .line 185
    .line 186
    .line 187
    move-result v12

    .line 188
    add-int/2addr v12, v6

    .line 189
    if-ge v12, v2, :cond_d

    .line 190
    .line 191
    invoke-static {v1, v12}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    .line 192
    .line 193
    .line 194
    move-result v6

    .line 195
    move v9, v6

    .line 196
    :cond_d
    move v6, v12

    .line 197
    goto/16 :goto_1

    .line 198
    .line 199
    :cond_e
    invoke-static {v1, v8}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    .line 200
    .line 201
    .line 202
    move-result v6

    .line 203
    invoke-static {v6}, Ljava/lang/Character;->charCount(I)I

    .line 204
    .line 205
    .line 206
    move-result v6

    .line 207
    add-int/2addr v6, v8

    .line 208
    if-ge v6, v2, :cond_0

    .line 209
    .line 210
    invoke-static {v1, v6}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    .line 211
    .line 212
    .line 213
    move-result v8

    .line 214
    move v9, v8

    .line 215
    goto/16 :goto_0

    .line 216
    .line 217
    :cond_f
    iget v2, v5, LD0/b;->b:I

    .line 218
    .line 219
    if-ne v2, v12, :cond_12

    .line 220
    .line 221
    iget-object v2, v5, LD0/b;->f:Ljava/lang/Object;

    .line 222
    .line 223
    check-cast v2, Lc1/s;

    .line 224
    .line 225
    iget-object v2, v2, Lc1/s;->b:Lc1/u;

    .line 226
    .line 227
    if-eqz v2, :cond_12

    .line 228
    .line 229
    iget v2, v5, LD0/b;->d:I

    .line 230
    .line 231
    if-gt v2, v7, :cond_10

    .line 232
    .line 233
    invoke-virtual {v5}, LD0/b;->d()Z

    .line 234
    .line 235
    .line 236
    move-result v2

    .line 237
    if-eqz v2, :cond_12

    .line 238
    .line 239
    :cond_10
    if-ge v10, v3, :cond_12

    .line 240
    .line 241
    if-eqz v11, :cond_12

    .line 242
    .line 243
    if-nez p5, :cond_11

    .line 244
    .line 245
    iget-object v2, v5, LD0/b;->f:Ljava/lang/Object;

    .line 246
    .line 247
    check-cast v2, Lc1/s;

    .line 248
    .line 249
    iget-object v2, v2, Lc1/s;->b:Lc1/u;

    .line 250
    .line 251
    invoke-virtual {v0, v1, v8, v6, v2}, LF0/n;->r(Ljava/lang/CharSequence;IILc1/u;)Z

    .line 252
    .line 253
    .line 254
    move-result v2

    .line 255
    if-nez v2, :cond_12

    .line 256
    .line 257
    :cond_11
    iget-object v2, v5, LD0/b;->f:Ljava/lang/Object;

    .line 258
    .line 259
    check-cast v2, Lc1/s;

    .line 260
    .line 261
    iget-object v2, v2, Lc1/s;->b:Lc1/u;

    .line 262
    .line 263
    invoke-interface {v4, v1, v8, v6, v2}, Lc1/o;->d(Ljava/lang/CharSequence;IILc1/u;)Z

    .line 264
    .line 265
    .line 266
    :cond_12
    invoke-interface/range {p6 .. p6}, Lc1/o;->a()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    return-object v1
.end method

.method public v(Ljava/lang/Object;)V
    .locals 5

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->getId()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    sget-wide v2, LG/b;->a:J

    .line 10
    .line 11
    cmp-long v2, v0, v2

    .line 12
    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    iput-object p1, p0, LF0/n;->c:Ljava/lang/Object;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v2, p0, LF0/n;->a:Ljava/lang/Object;

    .line 19
    .line 20
    monitor-enter v2

    .line 21
    :try_start_0
    iget-object v3, p0, LF0/n;->b:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v3, Ljava/util/concurrent/atomic/AtomicReference;

    .line 24
    .line 25
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, LO/s;

    .line 30
    .line 31
    invoke-virtual {v3, v0, v1}, LO/s;->a(J)I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-gez v4, :cond_1

    .line 36
    .line 37
    iget-object v4, p0, LF0/n;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v4, Ljava/util/concurrent/atomic/AtomicReference;

    .line 40
    .line 41
    invoke-virtual {v3, v0, v1, p1}, LO/s;->b(JLjava/lang/Object;)LO/s;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {v4, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    .line 48
    monitor-exit v2

    .line 49
    :goto_0
    return-void

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    :try_start_1
    iget-object v0, v3, LO/s;->c:[Ljava/lang/Object;

    .line 53
    .line 54
    aput-object p1, v0, v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    .line 56
    monitor-exit v2

    .line 57
    return-void

    .line 58
    :goto_1
    monitor-exit v2

    .line 59
    throw p1
.end method

.method public w(LZ/p;)V
    .locals 1

    .line 1
    iget-object v0, p0, LF0/n;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lb0/b;

    .line 4
    .line 5
    iget-object v0, v0, Lb0/b;->d:Lb0/a;

    .line 6
    .line 7
    iput-object p1, v0, Lb0/a;->c:LZ/p;

    .line 8
    .line 9
    return-void
.end method

.method public x(LL0/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LF0/n;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lb0/b;

    .line 4
    .line 5
    iget-object v0, v0, Lb0/b;->d:Lb0/a;

    .line 6
    .line 7
    iput-object p1, v0, Lb0/a;->a:LL0/b;

    .line 8
    .line 9
    return-void
.end method

.method public y(Lc0/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF0/n;->a:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public z(LL0/k;)V
    .locals 1

    .line 1
    iget-object v0, p0, LF0/n;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lb0/b;

    .line 4
    .line 5
    iget-object v0, v0, Lb0/b;->d:Lb0/a;

    .line 6
    .line 7
    iput-object p1, v0, Lb0/a;->b:LL0/k;

    .line 8
    .line 9
    return-void
.end method
