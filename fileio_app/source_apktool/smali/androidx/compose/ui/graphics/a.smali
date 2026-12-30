.class public abstract Landroidx/compose/ui/graphics/a;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Lkotlin/jvm/functions/Function1;)LS/q;
    .locals 1

    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/BlockGraphicsLayerElement;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/ui/graphics/BlockGraphicsLayerElement;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static b(LS/q;FFLZ/O;ZI)LS/q;
    .locals 22

    .line 1
    move/from16 v0, p5

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x4

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const/high16 v1, 0x3f800000    # 1.0f

    .line 8
    .line 9
    move v5, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move/from16 v5, p1

    .line 12
    .line 13
    :goto_0
    and-int/lit8 v1, v0, 0x20

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    move v8, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    move/from16 v8, p2

    .line 21
    .line 22
    :goto_1
    sget-wide v13, LZ/T;->b:J

    .line 23
    .line 24
    and-int/lit16 v1, v0, 0x800

    .line 25
    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    sget-object v1, LZ/J;->a:LE0/a;

    .line 29
    .line 30
    move-object v15, v1

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    move-object/from16 v15, p3

    .line 33
    .line 34
    :goto_2
    and-int/lit16 v0, v0, 0x1000

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    move/from16 v16, v0

    .line 40
    .line 41
    goto :goto_3

    .line 42
    :cond_3
    move/from16 v16, p4

    .line 43
    .line 44
    :goto_3
    sget-wide v19, LZ/B;->a:J

    .line 45
    .line 46
    new-instance v0, Landroidx/compose/ui/graphics/GraphicsLayerElement;

    .line 47
    .line 48
    move-object v2, v0

    .line 49
    const/high16 v3, 0x3f800000    # 1.0f

    .line 50
    .line 51
    const/high16 v4, 0x3f800000    # 1.0f

    .line 52
    .line 53
    const/4 v6, 0x0

    .line 54
    const/4 v7, 0x0

    .line 55
    const/4 v9, 0x0

    .line 56
    const/4 v10, 0x0

    .line 57
    const/4 v11, 0x0

    .line 58
    const/high16 v12, 0x41000000    # 8.0f

    .line 59
    .line 60
    const/16 v21, 0x0

    .line 61
    .line 62
    move-wide/from16 v17, v19

    .line 63
    .line 64
    invoke-direct/range {v2 .. v21}, Landroidx/compose/ui/graphics/GraphicsLayerElement;-><init>(FFFFFFFFFFJLZ/O;ZJJI)V

    .line 65
    .line 66
    .line 67
    move-object/from16 v1, p0

    .line 68
    .line 69
    invoke-interface {v1, v0}, LS/q;->i(LS/q;)LS/q;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    return-object v0
.end method
