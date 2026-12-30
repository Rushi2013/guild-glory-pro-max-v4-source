.class public interface abstract Lb0/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL0/b;


# direct methods
.method public static synthetic K(Lb0/d;JJI)V
    .locals 12

    .line 1
    and-int/lit8 v0, p5, 0x4

    .line 2
    .line 3
    const-wide/16 v4, 0x0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, Lb0/d;->g()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1, v4, v5}, Lb0/d;->i0(JJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    move-wide v6, v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-wide v6, p3

    .line 18
    :goto_0
    sget-object v9, Lb0/f;->b:Lb0/f;

    .line 19
    .line 20
    and-int/lit8 v0, p5, 0x40

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x3

    .line 25
    :goto_1
    move v11, v0

    .line 26
    goto :goto_2

    .line 27
    :cond_1
    const/4 v0, 0x0

    .line 28
    goto :goto_1

    .line 29
    :goto_2
    const/high16 v8, 0x3f800000    # 1.0f

    .line 30
    .line 31
    const/4 v10, 0x0

    .line 32
    move-object v1, p0

    .line 33
    move-wide v2, p1

    .line 34
    invoke-interface/range {v1 .. v11}, Lb0/d;->X(JJJFLb0/c;LZ/l;I)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public static synthetic Y(Lb0/d;JFJI)V
    .locals 12

    .line 1
    and-int/lit8 v0, p6, 0x4

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lb0/d;->v()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    move-wide v6, v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-wide/from16 v6, p4

    .line 12
    .line 13
    :goto_0
    sget-object v9, Lb0/f;->b:Lb0/f;

    .line 14
    .line 15
    const/4 v11, 0x3

    .line 16
    const/high16 v8, 0x3f800000    # 1.0f

    .line 17
    .line 18
    const/4 v10, 0x0

    .line 19
    move-object v2, p0

    .line 20
    move-wide v3, p1

    .line 21
    move v5, p3

    .line 22
    invoke-interface/range {v2 .. v11}, Lb0/d;->F(JFJFLb0/c;LZ/l;I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static synthetic b0(Lb0/d;JJJFII)V
    .locals 13

    .line 1
    and-int/lit8 v0, p9, 0x10

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    move v9, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move/from16 v9, p8

    .line 9
    .line 10
    :goto_0
    const/4 v12, 0x3

    .line 11
    const/high16 v10, 0x3f800000    # 1.0f

    .line 12
    .line 13
    const/4 v11, 0x0

    .line 14
    move-object v1, p0

    .line 15
    move-wide v2, p1

    .line 16
    move-wide/from16 v4, p3

    .line 17
    .line 18
    move-wide/from16 v6, p5

    .line 19
    .line 20
    move/from16 v8, p7

    .line 21
    .line 22
    invoke-interface/range {v1 .. v12}, Lb0/d;->p(JJJFIFLZ/l;I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static i0(JJ)J
    .locals 2

    .line 1
    invoke-static {p0, p1}, LY/i;->d(J)F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p2, p3}, LY/c;->d(J)F

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-float/2addr v0, v1

    .line 10
    invoke-static {p0, p1}, LY/i;->b(J)F

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    invoke-static {p2, p3}, LY/c;->e(J)F

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    sub-float/2addr p0, p1

    .line 19
    invoke-static {v0, p0}, LY/d;->E(FF)J

    .line 20
    .line 21
    .line 22
    move-result-wide p0

    .line 23
    return-wide p0
.end method

.method public static synthetic o(Lb0/d;LZ/I;LZ/J;FLb0/g;I)V
    .locals 7

    .line 1
    and-int/lit8 v0, p5, 0x4

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/high16 p3, 0x3f800000    # 1.0f

    .line 6
    .line 7
    :cond_0
    move v3, p3

    .line 8
    and-int/lit8 p3, p5, 0x8

    .line 9
    .line 10
    if-eqz p3, :cond_1

    .line 11
    .line 12
    sget-object p4, Lb0/f;->b:Lb0/f;

    .line 13
    .line 14
    :cond_1
    move-object v4, p4

    .line 15
    and-int/lit8 p3, p5, 0x20

    .line 16
    .line 17
    if-eqz p3, :cond_2

    .line 18
    .line 19
    const/4 p3, 0x3

    .line 20
    :goto_0
    move v6, p3

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    const/4 p3, 0x0

    .line 23
    goto :goto_0

    .line 24
    :goto_1
    const/4 v5, 0x0

    .line 25
    move-object v0, p0

    .line 26
    move-object v1, p1

    .line 27
    move-object v2, p2

    .line 28
    invoke-interface/range {v0 .. v6}, Lb0/d;->j(LZ/I;LZ/J;FLb0/c;LZ/l;I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public static y(Lq0/F;LA/Z;LZ/l;)V
    .locals 9

    .line 1
    sget-object v2, Lb0/f;->b:Lb0/f;

    .line 2
    .line 3
    const/4 v5, 0x3

    .line 4
    iget-object v0, p0, Lq0/F;->d:Lb0/b;

    .line 5
    .line 6
    const-wide/16 v7, 0x0

    .line 7
    .line 8
    const/high16 v3, 0x3f800000    # 1.0f

    .line 9
    .line 10
    iget-object p0, v0, Lb0/b;->d:Lb0/a;

    .line 11
    .line 12
    iget-object p0, p0, Lb0/a;->c:LZ/p;

    .line 13
    .line 14
    const/4 v6, 0x1

    .line 15
    const/4 v1, 0x0

    .line 16
    move-object v4, p2

    .line 17
    invoke-virtual/range {v0 .. v6}, Lb0/b;->c(LZ/J;Lb0/c;FLZ/l;II)LZ/g;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-interface {p0, p1, v7, v8, p2}, LZ/p;->c(LA/Z;JLZ/g;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public abstract F(JFJFLb0/c;LZ/l;I)V
.end method

.method public abstract S()LF0/n;
.end method

.method public abstract T(JFFJJFLb0/c;LZ/l;I)V
.end method

.method public abstract X(JJJFLb0/c;LZ/l;I)V
.end method

.method public g()J
    .locals 2

    .line 1
    invoke-interface {p0}, Lb0/d;->S()LF0/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LF0/n;->p()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public abstract getLayoutDirection()LL0/k;
.end method

.method public abstract j(LZ/I;LZ/J;FLb0/c;LZ/l;I)V
.end method

.method public abstract j0(LA/Z;JJJJFLb0/c;LZ/l;II)V
.end method

.method public abstract p(JJJFIFLZ/l;I)V
.end method

.method public v()J
    .locals 2

    .line 1
    invoke-interface {p0}, Lb0/d;->S()LF0/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LF0/n;->p()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, LY/d;->T(J)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method
