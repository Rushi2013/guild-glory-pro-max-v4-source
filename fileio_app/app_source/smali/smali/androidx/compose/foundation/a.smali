.class public abstract Landroidx/compose/foundation/a;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(LS/q;LZ/C;)LS/q;
    .locals 8

    .line 1
    sget-object v5, LZ/J;->a:LE0/a;

    .line 2
    .line 3
    new-instance v7, Landroidx/compose/foundation/BackgroundElement;

    .line 4
    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    const/4 v6, 0x1

    .line 8
    const/high16 v4, 0x3f800000    # 1.0f

    .line 9
    .line 10
    move-object v0, v7

    .line 11
    move-object v3, p1

    .line 12
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/BackgroundElement;-><init>(JLZ/C;FLZ/O;I)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p0, v7}, LS/q;->i(LS/q;)LS/q;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static final b(LS/q;JLZ/O;)LS/q;
    .locals 8

    .line 1
    new-instance v7, Landroidx/compose/foundation/BackgroundElement;

    .line 2
    .line 3
    const/4 v3, 0x0

    .line 4
    const/high16 v4, 0x3f800000    # 1.0f

    .line 5
    .line 6
    const/4 v6, 0x2

    .line 7
    move-object v0, v7

    .line 8
    move-wide v1, p1

    .line 9
    move-object v5, p3

    .line 10
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/BackgroundElement;-><init>(JLZ/C;FLZ/O;I)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0, v7}, LS/q;->i(LS/q;)LS/q;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static synthetic c(JLS/q;)LS/q;
    .locals 1

    .line 1
    sget-object v0, LZ/J;->a:LE0/a;

    .line 2
    .line 3
    invoke-static {p2, p0, p1, v0}, Landroidx/compose/foundation/a;->b(LS/q;JLZ/O;)LS/q;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final d(LS/q;Lq/i;Ln/J;ZLjava/lang/String;Lx0/f;Lkotlin/jvm/functions/Function0;)LS/q;
    .locals 14

    .line 1
    move-object/from16 v1, p2

    .line 2
    .line 3
    instance-of v0, v1, Ln/O;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move-object v3, v1

    .line 8
    check-cast v3, Ln/O;

    .line 9
    .line 10
    new-instance v0, Landroidx/compose/foundation/ClickableElement;

    .line 11
    .line 12
    move-object v1, v0

    .line 13
    move-object v2, p1

    .line 14
    move/from16 v4, p3

    .line 15
    .line 16
    move-object/from16 v5, p4

    .line 17
    .line 18
    move-object/from16 v6, p5

    .line 19
    .line 20
    move-object/from16 v7, p6

    .line 21
    .line 22
    invoke-direct/range {v1 .. v7}, Landroidx/compose/foundation/ClickableElement;-><init>(Lq/i;Ln/O;ZLjava/lang/String;Lx0/f;Lkotlin/jvm/functions/Function0;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    move-object v1, p0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    if-nez v1, :cond_1

    .line 28
    .line 29
    new-instance v0, Landroidx/compose/foundation/ClickableElement;

    .line 30
    .line 31
    const/4 v6, 0x0

    .line 32
    move-object v4, v0

    .line 33
    move-object v5, p1

    .line 34
    move/from16 v7, p3

    .line 35
    .line 36
    move-object/from16 v8, p4

    .line 37
    .line 38
    move-object/from16 v9, p5

    .line 39
    .line 40
    move-object/from16 v10, p6

    .line 41
    .line 42
    invoke-direct/range {v4 .. v10}, Landroidx/compose/foundation/ClickableElement;-><init>(Lq/i;Ln/O;ZLjava/lang/String;Lx0/f;Lkotlin/jvm/functions/Function0;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    if-eqz p1, :cond_2

    .line 47
    .line 48
    invoke-static/range {p1 .. p2}, Landroidx/compose/foundation/d;->a(Lq/i;Ln/J;)LS/q;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    new-instance v1, Landroidx/compose/foundation/ClickableElement;

    .line 53
    .line 54
    const/4 v9, 0x0

    .line 55
    move-object v7, v1

    .line 56
    move-object v8, p1

    .line 57
    move/from16 v10, p3

    .line 58
    .line 59
    move-object/from16 v11, p4

    .line 60
    .line 61
    move-object/from16 v12, p5

    .line 62
    .line 63
    move-object/from16 v13, p6

    .line 64
    .line 65
    invoke-direct/range {v7 .. v13}, Landroidx/compose/foundation/ClickableElement;-><init>(Lq/i;Ln/O;ZLjava/lang/String;Lx0/f;Lkotlin/jvm/functions/Function0;)V

    .line 66
    .line 67
    .line 68
    invoke-interface {v0, v1}, LS/q;->i(LS/q;)LS/q;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    goto :goto_0

    .line 73
    :cond_2
    sget-object v6, LS/n;->a:LS/n;

    .line 74
    .line 75
    new-instance v7, Landroidx/compose/foundation/b;

    .line 76
    .line 77
    move-object v0, v7

    .line 78
    move-object/from16 v1, p2

    .line 79
    .line 80
    move/from16 v2, p3

    .line 81
    .line 82
    move-object/from16 v3, p4

    .line 83
    .line 84
    move-object/from16 v4, p5

    .line 85
    .line 86
    move-object/from16 v5, p6

    .line 87
    .line 88
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/b;-><init>(Ln/J;ZLjava/lang/String;Lx0/f;Lkotlin/jvm/functions/Function0;)V

    .line 89
    .line 90
    .line 91
    sget-object v0, Lr0/n;->k:Lr0/n;

    .line 92
    .line 93
    invoke-static {v6, v0, v7}, LS/a;->b(LS/q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)LS/q;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    goto :goto_0

    .line 98
    :goto_1
    invoke-interface {p0, v0}, LS/q;->i(LS/q;)LS/q;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    return-object v0
.end method

.method public static e(LS/q;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;I)LS/q;
    .locals 2

    .line 1
    and-int/lit8 v0, p4, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    move-object p2, v0

    .line 12
    :cond_1
    sget-object p4, Lr0/n;->k:Lr0/n;

    .line 13
    .line 14
    new-instance v1, Ln/q;

    .line 15
    .line 16
    invoke-direct {v1, p1, p2, v0, p3}, Ln/q;-><init>(ZLjava/lang/String;Lx0/f;Lkotlin/jvm/functions/Function0;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p0, p4, v1}, LS/a;->b(LS/q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)LS/q;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
