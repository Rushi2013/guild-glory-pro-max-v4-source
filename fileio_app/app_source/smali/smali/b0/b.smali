.class public final Lb0/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb0/d;


# instance fields
.field public final d:Lb0/a;

.field public final e:LF0/n;

.field public f:LZ/g;

.field public g:LZ/g;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lb0/a;

    .line 5
    .line 6
    sget-object v1, Lb0/c;->a:LL0/c;

    .line 7
    .line 8
    sget-object v2, LL0/k;->d:LL0/k;

    .line 9
    .line 10
    new-instance v3, Lb0/e;

    .line 11
    .line 12
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v1, v0, Lb0/a;->a:LL0/b;

    .line 19
    .line 20
    iput-object v2, v0, Lb0/a;->b:LL0/k;

    .line 21
    .line 22
    iput-object v3, v0, Lb0/a;->c:LZ/p;

    .line 23
    .line 24
    const-wide/16 v1, 0x0

    .line 25
    .line 26
    iput-wide v1, v0, Lb0/a;->d:J

    .line 27
    .line 28
    iput-object v0, p0, Lb0/b;->d:Lb0/a;

    .line 29
    .line 30
    new-instance v0, LF0/n;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p0, v0, LF0/n;->c:Ljava/lang/Object;

    .line 36
    .line 37
    new-instance v1, LA/Z;

    .line 38
    .line 39
    const/16 v2, 0x13

    .line 40
    .line 41
    invoke-direct {v1, v2, v0}, LA/Z;-><init>(ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iput-object v1, v0, LF0/n;->b:Ljava/lang/Object;

    .line 45
    .line 46
    iput-object v0, p0, Lb0/b;->e:LF0/n;

    .line 47
    .line 48
    return-void
.end method

.method public static a(Lb0/b;JLb0/c;FLZ/l;I)LZ/g;
    .locals 0

    .line 1
    invoke-virtual {p0, p3}, Lb0/b;->d(Lb0/c;)LZ/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/high16 p3, 0x3f800000    # 1.0f

    .line 6
    .line 7
    cmpg-float p3, p4, p3

    .line 8
    .line 9
    if-nez p3, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {p1, p2}, LZ/t;->d(J)F

    .line 13
    .line 14
    .line 15
    move-result p3

    .line 16
    mul-float/2addr p3, p4

    .line 17
    invoke-static {p3, p1, p2}, LZ/t;->b(FJ)J

    .line 18
    .line 19
    .line 20
    move-result-wide p1

    .line 21
    :goto_0
    iget-object p3, p0, LZ/g;->a:Landroid/graphics/Paint;

    .line 22
    .line 23
    invoke-virtual {p3}, Landroid/graphics/Paint;->getColor()I

    .line 24
    .line 25
    .line 26
    move-result p3

    .line 27
    invoke-static {p3}, LZ/J;->c(I)J

    .line 28
    .line 29
    .line 30
    move-result-wide p3

    .line 31
    invoke-static {p3, p4, p1, p2}, LZ/t;->c(JJ)Z

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    if-nez p3, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0, p1, p2}, LZ/g;->e(J)V

    .line 38
    .line 39
    .line 40
    :cond_1
    iget-object p1, p0, LZ/g;->c:Landroid/graphics/Shader;

    .line 41
    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    invoke-virtual {p0, p1}, LZ/g;->h(Landroid/graphics/Shader;)V

    .line 46
    .line 47
    .line 48
    :cond_2
    iget-object p1, p0, LZ/g;->d:LZ/l;

    .line 49
    .line 50
    invoke-static {p1, p5}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-nez p1, :cond_3

    .line 55
    .line 56
    invoke-virtual {p0, p5}, LZ/g;->f(LZ/l;)V

    .line 57
    .line 58
    .line 59
    :cond_3
    iget p1, p0, LZ/g;->b:I

    .line 60
    .line 61
    invoke-static {p1, p6}, LZ/J;->m(II)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-nez p1, :cond_4

    .line 66
    .line 67
    invoke-virtual {p0, p6}, LZ/g;->d(I)V

    .line 68
    .line 69
    .line 70
    :cond_4
    iget-object p1, p0, LZ/g;->a:Landroid/graphics/Paint;

    .line 71
    .line 72
    invoke-virtual {p1}, Landroid/graphics/Paint;->isFilterBitmap()Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    const/4 p2, 0x1

    .line 77
    if-ne p1, p2, :cond_5

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_5
    invoke-virtual {p0, p2}, LZ/g;->g(I)V

    .line 81
    .line 82
    .line 83
    :goto_1
    return-object p0
.end method


# virtual methods
.method public final F(JFJFLb0/c;LZ/l;I)V
    .locals 9

    .line 1
    move-object v7, p0

    .line 2
    iget-object v0, v7, Lb0/b;->d:Lb0/a;

    .line 3
    .line 4
    iget-object v8, v0, Lb0/a;->c:LZ/p;

    .line 5
    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-object/from16 v3, p7

    .line 9
    .line 10
    move v4, p6

    .line 11
    move-object/from16 v5, p8

    .line 12
    .line 13
    move/from16 v6, p9

    .line 14
    .line 15
    invoke-static/range {v0 .. v6}, Lb0/b;->a(Lb0/b;JLb0/c;FLZ/l;I)LZ/g;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    move v1, p3

    .line 20
    move-wide v2, p4

    .line 21
    invoke-interface {v8, p3, p4, p5, v0}, LZ/p;->f(FJLZ/g;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final S()LF0/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lb0/b;->e:LF0/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public final T(JFFJJFLb0/c;LZ/l;I)V
    .locals 13

    .line 1
    move-object v7, p0

    .line 2
    iget-object v0, v7, Lb0/b;->d:Lb0/a;

    .line 3
    .line 4
    iget-object v8, v0, Lb0/a;->c:LZ/p;

    .line 5
    .line 6
    invoke-static/range {p5 .. p6}, LY/c;->d(J)F

    .line 7
    .line 8
    .line 9
    move-result v9

    .line 10
    invoke-static/range {p5 .. p6}, LY/c;->e(J)F

    .line 11
    .line 12
    .line 13
    move-result v10

    .line 14
    invoke-static/range {p5 .. p6}, LY/c;->d(J)F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-static/range {p7 .. p8}, LY/i;->d(J)F

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    add-float v11, v1, v0

    .line 23
    .line 24
    invoke-static/range {p5 .. p6}, LY/c;->e(J)F

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-static/range {p7 .. p8}, LY/i;->b(J)F

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    add-float v12, v1, v0

    .line 33
    .line 34
    move-object v0, p0

    .line 35
    move-wide v1, p1

    .line 36
    move-object/from16 v3, p10

    .line 37
    .line 38
    move/from16 v4, p9

    .line 39
    .line 40
    move-object/from16 v5, p11

    .line 41
    .line 42
    move/from16 v6, p12

    .line 43
    .line 44
    invoke-static/range {v0 .. v6}, Lb0/b;->a(Lb0/b;JLb0/c;FLZ/l;I)LZ/g;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    move-object/from16 p5, v8

    .line 49
    .line 50
    move/from16 p6, v9

    .line 51
    .line 52
    move/from16 p7, v10

    .line 53
    .line 54
    move/from16 p8, v11

    .line 55
    .line 56
    move/from16 p9, v12

    .line 57
    .line 58
    move/from16 p10, p3

    .line 59
    .line 60
    move/from16 p11, p4

    .line 61
    .line 62
    move-object/from16 p12, v0

    .line 63
    .line 64
    invoke-interface/range {p5 .. p12}, LZ/p;->s(FFFFFFLZ/g;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public final X(JJJFLb0/c;LZ/l;I)V
    .locals 13

    .line 1
    move-object v7, p0

    .line 2
    iget-object v0, v7, Lb0/b;->d:Lb0/a;

    .line 3
    .line 4
    iget-object v8, v0, Lb0/a;->c:LZ/p;

    .line 5
    .line 6
    invoke-static/range {p3 .. p4}, LY/c;->d(J)F

    .line 7
    .line 8
    .line 9
    move-result v9

    .line 10
    invoke-static/range {p3 .. p4}, LY/c;->e(J)F

    .line 11
    .line 12
    .line 13
    move-result v10

    .line 14
    invoke-static/range {p3 .. p4}, LY/c;->d(J)F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-static/range {p5 .. p6}, LY/i;->d(J)F

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    add-float v11, v1, v0

    .line 23
    .line 24
    invoke-static/range {p3 .. p4}, LY/c;->e(J)F

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-static/range {p5 .. p6}, LY/i;->b(J)F

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    add-float v12, v1, v0

    .line 33
    .line 34
    move-object v0, p0

    .line 35
    move-wide v1, p1

    .line 36
    move-object/from16 v3, p8

    .line 37
    .line 38
    move/from16 v4, p7

    .line 39
    .line 40
    move-object/from16 v5, p9

    .line 41
    .line 42
    move/from16 v6, p10

    .line 43
    .line 44
    invoke-static/range {v0 .. v6}, Lb0/b;->a(Lb0/b;JLb0/c;FLZ/l;I)LZ/g;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    move-object p1, v8

    .line 49
    move p2, v9

    .line 50
    move/from16 p3, v10

    .line 51
    .line 52
    move/from16 p4, v11

    .line 53
    .line 54
    move/from16 p5, v12

    .line 55
    .line 56
    move-object/from16 p6, v0

    .line 57
    .line 58
    invoke-interface/range {p1 .. p6}, LZ/p;->m(FFFFLZ/g;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final b()F
    .locals 1

    .line 1
    iget-object v0, p0, Lb0/b;->d:Lb0/a;

    .line 2
    .line 3
    iget-object v0, v0, Lb0/a;->a:LL0/b;

    .line 4
    .line 5
    invoke-interface {v0}, LL0/b;->b()F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final c(LZ/J;Lb0/c;FLZ/l;II)LZ/g;
    .locals 4

    .line 1
    invoke-virtual {p0, p2}, Lb0/b;->d(Lb0/c;)LZ/g;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, Lb0/d;->g()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-virtual {p1, p3, v0, v1, p2}, LZ/J;->k(FJLZ/g;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object p1, p2, LZ/g;->c:Landroid/graphics/Shader;

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-virtual {p2, p1}, LZ/g;->h(Landroid/graphics/Shader;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-object p1, p2, LZ/g;->a:Landroid/graphics/Paint;

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/graphics/Paint;->getColor()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    invoke-static {p1}, LZ/J;->c(I)J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    sget-wide v2, LZ/t;->b:J

    .line 34
    .line 35
    invoke-static {v0, v1, v2, v3}, LZ/t;->c(JJ)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p2, v2, v3}, LZ/g;->e(J)V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget-object p1, p2, LZ/g;->a:Landroid/graphics/Paint;

    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/graphics/Paint;->getAlpha()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    int-to-float p1, p1

    .line 51
    const/high16 v0, 0x437f0000    # 255.0f

    .line 52
    .line 53
    div-float/2addr p1, v0

    .line 54
    cmpg-float p1, p1, p3

    .line 55
    .line 56
    if-nez p1, :cond_3

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    invoke-virtual {p2, p3}, LZ/g;->c(F)V

    .line 60
    .line 61
    .line 62
    :goto_0
    iget-object p1, p2, LZ/g;->d:LZ/l;

    .line 63
    .line 64
    invoke-static {p1, p4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-nez p1, :cond_4

    .line 69
    .line 70
    invoke-virtual {p2, p4}, LZ/g;->f(LZ/l;)V

    .line 71
    .line 72
    .line 73
    :cond_4
    iget p1, p2, LZ/g;->b:I

    .line 74
    .line 75
    invoke-static {p1, p5}, LZ/J;->m(II)Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-nez p1, :cond_5

    .line 80
    .line 81
    invoke-virtual {p2, p5}, LZ/g;->d(I)V

    .line 82
    .line 83
    .line 84
    :cond_5
    iget-object p1, p2, LZ/g;->a:Landroid/graphics/Paint;

    .line 85
    .line 86
    invoke-virtual {p1}, Landroid/graphics/Paint;->isFilterBitmap()Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-ne p1, p6, :cond_6

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_6
    invoke-virtual {p2, p6}, LZ/g;->g(I)V

    .line 94
    .line 95
    .line 96
    :goto_1
    return-object p2
.end method

.method public final d(Lb0/c;)LZ/g;
    .locals 4

    .line 1
    sget-object v0, Lb0/f;->b:Lb0/f;

    .line 2
    .line 3
    invoke-static {p1, v0}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lb0/b;->f:LZ/g;

    .line 10
    .line 11
    if-nez p1, :cond_7

    .line 12
    .line 13
    invoke-static {}, LZ/J;->g()LZ/g;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p1, v0}, LZ/g;->l(I)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lb0/b;->f:LZ/g;

    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_0
    instance-of v0, p1, Lb0/g;

    .line 25
    .line 26
    if-eqz v0, :cond_8

    .line 27
    .line 28
    iget-object v0, p0, Lb0/b;->g:LZ/g;

    .line 29
    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    invoke-static {}, LZ/J;->g()LZ/g;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const/4 v1, 0x1

    .line 37
    invoke-virtual {v0, v1}, LZ/g;->l(I)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lb0/b;->g:LZ/g;

    .line 41
    .line 42
    :cond_1
    iget-object v1, v0, LZ/g;->a:Landroid/graphics/Paint;

    .line 43
    .line 44
    invoke-virtual {v1}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    check-cast p1, Lb0/g;

    .line 49
    .line 50
    iget v3, p1, Lb0/g;->b:F

    .line 51
    .line 52
    cmpg-float v2, v2, v3

    .line 53
    .line 54
    if-nez v2, :cond_2

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    invoke-virtual {v0, v3}, LZ/g;->k(F)V

    .line 58
    .line 59
    .line 60
    :goto_0
    invoke-virtual {v0}, LZ/g;->a()I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    iget v3, p1, Lb0/g;->d:I

    .line 65
    .line 66
    invoke-static {v2, v3}, LZ/J;->p(II)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-nez v2, :cond_3

    .line 71
    .line 72
    invoke-virtual {v0, v3}, LZ/g;->i(I)V

    .line 73
    .line 74
    .line 75
    :cond_3
    invoke-virtual {v1}, Landroid/graphics/Paint;->getStrokeMiter()F

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    iget v2, p1, Lb0/g;->c:F

    .line 80
    .line 81
    cmpg-float v1, v1, v2

    .line 82
    .line 83
    if-nez v1, :cond_4

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_4
    iget-object v1, v0, LZ/g;->a:Landroid/graphics/Paint;

    .line 87
    .line 88
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeMiter(F)V

    .line 89
    .line 90
    .line 91
    :goto_1
    invoke-virtual {v0}, LZ/g;->b()I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    iget p1, p1, Lb0/g;->e:I

    .line 96
    .line 97
    invoke-static {v1, p1}, LZ/J;->q(II)Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    if-nez v1, :cond_5

    .line 102
    .line 103
    invoke-virtual {v0, p1}, LZ/g;->j(I)V

    .line 104
    .line 105
    .line 106
    :cond_5
    const/4 p1, 0x0

    .line 107
    invoke-static {p1, p1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    if-nez v1, :cond_6

    .line 112
    .line 113
    iget-object v1, v0, LZ/g;->a:Landroid/graphics/Paint;

    .line 114
    .line 115
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 116
    .line 117
    .line 118
    :cond_6
    move-object p1, v0

    .line 119
    :cond_7
    :goto_2
    return-object p1

    .line 120
    :cond_8
    new-instance p1, LM1/o;

    .line 121
    .line 122
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 123
    .line 124
    .line 125
    throw p1
.end method

.method public final getLayoutDirection()LL0/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lb0/b;->d:Lb0/a;

    .line 2
    .line 3
    iget-object v0, v0, Lb0/a;->b:LL0/k;

    .line 4
    .line 5
    return-object v0
.end method

.method public final j(LZ/I;LZ/J;FLb0/c;LZ/l;I)V
    .locals 8

    .line 1
    iget-object v0, p0, Lb0/b;->d:Lb0/a;

    .line 2
    .line 3
    iget-object v0, v0, Lb0/a;->c:LZ/p;

    .line 4
    .line 5
    const/4 v7, 0x1

    .line 6
    move-object v1, p0

    .line 7
    move-object v2, p2

    .line 8
    move-object v3, p4

    .line 9
    move v4, p3

    .line 10
    move-object v5, p5

    .line 11
    move v6, p6

    .line 12
    invoke-virtual/range {v1 .. v7}, Lb0/b;->c(LZ/J;Lb0/c;FLZ/l;II)LZ/g;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-interface {v0, p1, p2}, LZ/p;->d(LZ/I;LZ/g;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final j0(LA/Z;JJJJFLb0/c;LZ/l;II)V
    .locals 19

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    iget-object v0, v7, Lb0/b;->d:Lb0/a;

    .line 4
    .line 5
    iget-object v8, v0, Lb0/a;->c:LZ/p;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    move-object/from16 v0, p0

    .line 9
    .line 10
    move-object/from16 v2, p11

    .line 11
    .line 12
    move/from16 v3, p10

    .line 13
    .line 14
    move-object/from16 v4, p12

    .line 15
    .line 16
    move/from16 v5, p13

    .line 17
    .line 18
    move/from16 v6, p14

    .line 19
    .line 20
    invoke-virtual/range {v0 .. v6}, Lb0/b;->c(LZ/J;Lb0/c;FLZ/l;II)LZ/g;

    .line 21
    .line 22
    .line 23
    move-result-object v18

    .line 24
    move-object/from16 v9, p1

    .line 25
    .line 26
    move-wide/from16 v10, p2

    .line 27
    .line 28
    move-wide/from16 v12, p4

    .line 29
    .line 30
    move-wide/from16 v14, p6

    .line 31
    .line 32
    move-wide/from16 v16, p8

    .line 33
    .line 34
    invoke-interface/range {v8 .. v18}, LZ/p;->t(LA/Z;JJJJLZ/g;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final p(JJJFIFLZ/l;I)V
    .locals 14

    .line 1
    move-object v0, p0

    .line 2
    move/from16 v1, p7

    .line 3
    .line 4
    move/from16 v2, p8

    .line 5
    .line 6
    move-object/from16 v3, p10

    .line 7
    .line 8
    move/from16 v4, p11

    .line 9
    .line 10
    iget-object v5, v0, Lb0/b;->d:Lb0/a;

    .line 11
    .line 12
    iget-object v6, v5, Lb0/a;->c:LZ/p;

    .line 13
    .line 14
    iget-object v5, v0, Lb0/b;->g:LZ/g;

    .line 15
    .line 16
    const/4 v7, 0x1

    .line 17
    if-nez v5, :cond_0

    .line 18
    .line 19
    invoke-static {}, LZ/J;->g()LZ/g;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-virtual {v5, v7}, LZ/g;->l(I)V

    .line 24
    .line 25
    .line 26
    iput-object v5, v0, Lb0/b;->g:LZ/g;

    .line 27
    .line 28
    :cond_0
    move-object v11, v5

    .line 29
    const/high16 v5, 0x3f800000    # 1.0f

    .line 30
    .line 31
    cmpg-float v5, p9, v5

    .line 32
    .line 33
    if-nez v5, :cond_1

    .line 34
    .line 35
    move-wide v8, p1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-static/range {p1 .. p2}, LZ/t;->d(J)F

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    mul-float v5, v5, p9

    .line 42
    .line 43
    move-wide v8, p1

    .line 44
    invoke-static {v5, v8, v9}, LZ/t;->b(FJ)J

    .line 45
    .line 46
    .line 47
    move-result-wide v8

    .line 48
    :goto_0
    iget-object v5, v11, LZ/g;->a:Landroid/graphics/Paint;

    .line 49
    .line 50
    invoke-virtual {v5}, Landroid/graphics/Paint;->getColor()I

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    invoke-static {v5}, LZ/J;->c(I)J

    .line 55
    .line 56
    .line 57
    move-result-wide v12

    .line 58
    invoke-static {v12, v13, v8, v9}, LZ/t;->c(JJ)Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    if-nez v5, :cond_2

    .line 63
    .line 64
    invoke-virtual {v11, v8, v9}, LZ/g;->e(J)V

    .line 65
    .line 66
    .line 67
    :cond_2
    iget-object v5, v11, LZ/g;->c:Landroid/graphics/Shader;

    .line 68
    .line 69
    const/4 v8, 0x0

    .line 70
    if-eqz v5, :cond_3

    .line 71
    .line 72
    invoke-virtual {v11, v8}, LZ/g;->h(Landroid/graphics/Shader;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    iget-object v5, v11, LZ/g;->d:LZ/l;

    .line 76
    .line 77
    invoke-static {v5, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    if-nez v5, :cond_4

    .line 82
    .line 83
    invoke-virtual {v11, v3}, LZ/g;->f(LZ/l;)V

    .line 84
    .line 85
    .line 86
    :cond_4
    iget v3, v11, LZ/g;->b:I

    .line 87
    .line 88
    invoke-static {v3, v4}, LZ/J;->m(II)Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    if-nez v3, :cond_5

    .line 93
    .line 94
    invoke-virtual {v11, v4}, LZ/g;->d(I)V

    .line 95
    .line 96
    .line 97
    :cond_5
    iget-object v3, v11, LZ/g;->a:Landroid/graphics/Paint;

    .line 98
    .line 99
    invoke-virtual {v3}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    cmpg-float v4, v4, v1

    .line 104
    .line 105
    if-nez v4, :cond_6

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_6
    invoke-virtual {v11, v1}, LZ/g;->k(F)V

    .line 109
    .line 110
    .line 111
    :goto_1
    invoke-virtual {v3}, Landroid/graphics/Paint;->getStrokeMiter()F

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    const/high16 v4, 0x40800000    # 4.0f

    .line 116
    .line 117
    cmpg-float v1, v1, v4

    .line 118
    .line 119
    if-nez v1, :cond_7

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_7
    iget-object v1, v11, LZ/g;->a:Landroid/graphics/Paint;

    .line 123
    .line 124
    invoke-virtual {v1, v4}, Landroid/graphics/Paint;->setStrokeMiter(F)V

    .line 125
    .line 126
    .line 127
    :goto_2
    invoke-virtual {v11}, LZ/g;->a()I

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    invoke-static {v1, v2}, LZ/J;->p(II)Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    if-nez v1, :cond_8

    .line 136
    .line 137
    invoke-virtual {v11, v2}, LZ/g;->i(I)V

    .line 138
    .line 139
    .line 140
    :cond_8
    invoke-virtual {v11}, LZ/g;->b()I

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    const/4 v2, 0x0

    .line 145
    invoke-static {v1, v2}, LZ/J;->q(II)Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    if-nez v1, :cond_9

    .line 150
    .line 151
    invoke-virtual {v11, v2}, LZ/g;->j(I)V

    .line 152
    .line 153
    .line 154
    :cond_9
    invoke-static {v8, v8}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    if-nez v1, :cond_a

    .line 159
    .line 160
    iget-object v1, v11, LZ/g;->a:Landroid/graphics/Paint;

    .line 161
    .line 162
    invoke-virtual {v1, v8}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 163
    .line 164
    .line 165
    :cond_a
    invoke-virtual {v3}, Landroid/graphics/Paint;->isFilterBitmap()Z

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    if-ne v1, v7, :cond_b

    .line 170
    .line 171
    goto :goto_3

    .line 172
    :cond_b
    invoke-virtual {v11, v7}, LZ/g;->g(I)V

    .line 173
    .line 174
    .line 175
    :goto_3
    move-wide/from16 v7, p3

    .line 176
    .line 177
    move-wide/from16 v9, p5

    .line 178
    .line 179
    invoke-interface/range {v6 .. v11}, LZ/p;->i(JJLZ/g;)V

    .line 180
    .line 181
    .line 182
    return-void
.end method

.method public final q()F
    .locals 1

    .line 1
    iget-object v0, p0, Lb0/b;->d:Lb0/a;

    .line 2
    .line 3
    iget-object v0, v0, Lb0/a;->a:LL0/b;

    .line 4
    .line 5
    invoke-interface {v0}, LL0/b;->q()F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method
