.class public final Ly/q;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ly/q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ly/q;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ly/q;->a:Ly/q;

    .line 7
    .line 8
    return-void
.end method

.method private final C(Lw/Q;Landroid/view/inputmethod/SelectGesture;LA/b0;)V
    .locals 3

    .line 1
    if-eqz p3, :cond_2

    .line 2
    .line 3
    invoke-static {p2}, Ly/o;->h(Landroid/view/inputmethod/SelectGesture;)Landroid/graphics/RectF;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {p2}, Ly/o;->b(Landroid/view/inputmethod/SelectGesture;)I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    invoke-direct {p0, p2}, Ly/q;->G(I)I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    invoke-static {p1, v0, p2}, LY/d;->W(Lw/Q;LY/e;I)J

    .line 20
    .line 21
    .line 22
    move-result-wide p1

    .line 23
    iget-object v0, p3, LA/b0;->d:Lw/Q;

    .line 24
    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {v0, p1, p2}, Lw/Q;->f(J)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v0, p3, LA/b0;->d:Lw/Q;

    .line 32
    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    sget-wide v1, Lz0/F;->b:J

    .line 37
    .line 38
    invoke-virtual {v0, v1, v2}, Lw/Q;->e(J)V

    .line 39
    .line 40
    .line 41
    :goto_1
    invoke-static {p1, p2}, Lz0/F;->b(J)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-nez p1, :cond_2

    .line 46
    .line 47
    const/4 p1, 0x0

    .line 48
    invoke-virtual {p3, p1}, LA/b0;->p(Z)V

    .line 49
    .line 50
    .line 51
    sget-object p1, Lw/G;->d:Lw/G;

    .line 52
    .line 53
    invoke-virtual {p3, p1}, LA/b0;->n(Lw/G;)V

    .line 54
    .line 55
    .line 56
    :cond_2
    return-void
.end method

.method private final D(Ly/C;Landroid/view/inputmethod/SelectGesture;Ly/B;)V
    .locals 0

    .line 1
    invoke-static {p2}, Ly/o;->h(Landroid/view/inputmethod/SelectGesture;)Landroid/graphics/RectF;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 6
    .line 7
    .line 8
    invoke-static {p2}, Ly/o;->b(Landroid/view/inputmethod/SelectGesture;)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-direct {p0, p1}, Ly/q;->G(I)I

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    throw p1
.end method

.method private final E(Lw/Q;Landroid/view/inputmethod/SelectRangeGesture;LA/b0;)V
    .locals 3

    .line 1
    if-eqz p3, :cond_2

    .line 2
    .line 3
    invoke-static {p2}, LA0/a;->d(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {p2}, LA0/a;->t(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {p2}, Ly/o;->c(Landroid/view/inputmethod/SelectRangeGesture;)I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    invoke-direct {p0, p2}, Ly/q;->G(I)I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    invoke-static {p1, v0, v1, p2}, LY/d;->K(Lw/Q;LY/e;LY/e;I)J

    .line 28
    .line 29
    .line 30
    move-result-wide p1

    .line 31
    iget-object v0, p3, LA/b0;->d:Lw/Q;

    .line 32
    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {v0, p1, p2}, Lw/Q;->f(J)V

    .line 37
    .line 38
    .line 39
    :goto_0
    iget-object v0, p3, LA/b0;->d:Lw/Q;

    .line 40
    .line 41
    if-nez v0, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    sget-wide v1, Lz0/F;->b:J

    .line 45
    .line 46
    invoke-virtual {v0, v1, v2}, Lw/Q;->e(J)V

    .line 47
    .line 48
    .line 49
    :goto_1
    invoke-static {p1, p2}, Lz0/F;->b(J)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-nez p1, :cond_2

    .line 54
    .line 55
    const/4 p1, 0x0

    .line 56
    invoke-virtual {p3, p1}, LA/b0;->p(Z)V

    .line 57
    .line 58
    .line 59
    sget-object p1, Lw/G;->d:Lw/G;

    .line 60
    .line 61
    invoke-virtual {p3, p1}, LA/b0;->n(Lw/G;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    return-void
.end method

.method private final F(Ly/C;Landroid/view/inputmethod/SelectRangeGesture;Ly/B;)V
    .locals 0

    .line 1
    invoke-static {p2}, LA0/a;->d(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 6
    .line 7
    .line 8
    invoke-static {p2}, LA0/a;->t(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 13
    .line 14
    .line 15
    invoke-static {p2}, Ly/o;->c(Landroid/view/inputmethod/SelectRangeGesture;)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-direct {p0, p1}, Ly/q;->G(I)I

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    throw p1
.end method

.method private final G(I)I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_0

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :cond_0
    return v0
.end method

.method private final a(Ly/C;Landroid/view/inputmethod/HandwritingGesture;)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    throw p1
.end method

.method private final b(Landroid/view/inputmethod/HandwritingGesture;Lkotlin/jvm/functions/Function1;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/inputmethod/HandwritingGesture;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LF0/i;",
            "Lr1/m;",
            ">;)I"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ly/o;->l(Landroid/view/inputmethod/HandwritingGesture;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x3

    .line 8
    return p1

    .line 9
    :cond_0
    new-instance v0, LF0/a;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, p1, v1}, LF0/a;-><init>(Ljava/lang/String;I)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x5

    .line 19
    return p1
.end method

.method private final c(Lw/Q;Landroid/view/inputmethod/DeleteGesture;Lz0/f;Lkotlin/jvm/functions/Function1;)I
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw/Q;",
            "Landroid/view/inputmethod/DeleteGesture;",
            "Lz0/f;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LF0/i;",
            "Lr1/m;",
            ">;)I"
        }
    .end annotation

    .line 1
    invoke-static {p2}, LA0/a;->b(Landroid/view/inputmethod/DeleteGesture;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-direct {p0, v0}, Ly/q;->G(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {p2}, LA0/a;->c(Landroid/view/inputmethod/DeleteGesture;)Landroid/graphics/RectF;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v1}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {p1, v1, v0}, LY/d;->W(Lw/Q;LY/e;I)J

    .line 18
    .line 19
    .line 20
    move-result-wide v3

    .line 21
    invoke-static {v3, v4}, Lz0/F;->b(J)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    sget-object p1, Ly/q;->a:Ly/q;

    .line 28
    .line 29
    invoke-static {p2}, Ly/o;->i(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-direct {p1, p2, p4}, Ly/q;->b(Landroid/view/inputmethod/HandwritingGesture;Lkotlin/jvm/functions/Function1;)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    return p1

    .line 38
    :cond_0
    const/4 p1, 0x1

    .line 39
    if-ne v0, p1, :cond_1

    .line 40
    .line 41
    move v6, p1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 p2, 0x0

    .line 44
    move v6, p2

    .line 45
    :goto_0
    move-object v2, p0

    .line 46
    move-object v5, p3

    .line 47
    move-object v7, p4

    .line 48
    invoke-direct/range {v2 .. v7}, Ly/q;->h(JLz0/f;ZLkotlin/jvm/functions/Function1;)V

    .line 49
    .line 50
    .line 51
    return p1
.end method

.method private final d(Ly/C;Landroid/view/inputmethod/DeleteGesture;Ly/B;)I
    .locals 0

    .line 1
    invoke-static {p2}, LA0/a;->b(Landroid/view/inputmethod/DeleteGesture;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-direct {p0, p1}, Ly/q;->G(I)I

    .line 6
    .line 7
    .line 8
    invoke-static {p2}, LA0/a;->c(Landroid/view/inputmethod/DeleteGesture;)Landroid/graphics/RectF;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    throw p1
.end method

.method private final e(Lw/Q;Landroid/view/inputmethod/DeleteRangeGesture;Lz0/f;Lkotlin/jvm/functions/Function1;)I
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw/Q;",
            "Landroid/view/inputmethod/DeleteRangeGesture;",
            "Lz0/f;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LF0/i;",
            "Lr1/m;",
            ">;)I"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Ly/o;->a(Landroid/view/inputmethod/DeleteRangeGesture;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-direct {p0, v0}, Ly/q;->G(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {p2}, Ly/o;->g(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v1}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {p2}, Ly/o;->p(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {v2}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-static {p1, v1, v2, v0}, LY/d;->K(Lw/Q;LY/e;LY/e;I)J

    .line 26
    .line 27
    .line 28
    move-result-wide v4

    .line 29
    invoke-static {v4, v5}, Lz0/F;->b(J)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    sget-object p1, Ly/q;->a:Ly/q;

    .line 36
    .line 37
    invoke-static {p2}, Ly/o;->i(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-direct {p1, p2, p4}, Ly/q;->b(Landroid/view/inputmethod/HandwritingGesture;Lkotlin/jvm/functions/Function1;)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    return p1

    .line 46
    :cond_0
    const/4 p1, 0x1

    .line 47
    if-ne v0, p1, :cond_1

    .line 48
    .line 49
    move v7, p1

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    const/4 p2, 0x0

    .line 52
    move v7, p2

    .line 53
    :goto_0
    move-object v3, p0

    .line 54
    move-object v6, p3

    .line 55
    move-object v8, p4

    .line 56
    invoke-direct/range {v3 .. v8}, Ly/q;->h(JLz0/f;ZLkotlin/jvm/functions/Function1;)V

    .line 57
    .line 58
    .line 59
    return p1
.end method

.method private final f(Ly/C;Landroid/view/inputmethod/DeleteRangeGesture;Ly/B;)I
    .locals 0

    .line 1
    invoke-static {p2}, Ly/o;->a(Landroid/view/inputmethod/DeleteRangeGesture;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-direct {p0, p1}, Ly/q;->G(I)I

    .line 6
    .line 7
    .line 8
    invoke-static {p2}, Ly/o;->g(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 13
    .line 14
    .line 15
    invoke-static {p2}, Ly/o;->p(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p1}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    throw p1
.end method

.method private final g(Ly/C;JZ)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    if-eqz p4, :cond_0

    .line 3
    .line 4
    throw p1

    .line 5
    :cond_0
    throw p1
.end method

.method private final h(JLz0/f;ZLkotlin/jvm/functions/Function1;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lz0/f;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LF0/i;",
            "Lr1/m;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const-wide v1, 0xffffffffL

    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    if-eqz p4, :cond_7

    .line 8
    .line 9
    sget p4, Lz0/F;->c:I

    .line 10
    .line 11
    const/16 p4, 0x20

    .line 12
    .line 13
    shr-long v3, p1, p4

    .line 14
    .line 15
    long-to-int p4, v3

    .line 16
    and-long v3, p1, v1

    .line 17
    .line 18
    long-to-int v3, v3

    .line 19
    const/16 v4, 0xa

    .line 20
    .line 21
    if-lez p4, :cond_0

    .line 22
    .line 23
    invoke-static {p3, p4}, Ljava/lang/Character;->codePointBefore(Ljava/lang/CharSequence;I)I

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v5, v4

    .line 29
    :goto_0
    iget-object v6, p3, Lz0/f;->a:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    if-ge v3, v6, :cond_1

    .line 36
    .line 37
    invoke-static {p3, v3}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    :cond_1
    invoke-static {v5}, LY/d;->e0(I)Z

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    if-eqz v6, :cond_4

    .line 46
    .line 47
    invoke-static {v4}, LY/d;->d0(I)Z

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    if-nez v6, :cond_2

    .line 52
    .line 53
    invoke-static {v4}, LY/d;->a0(I)Z

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    if-eqz v6, :cond_4

    .line 58
    .line 59
    :cond_2
    invoke-static {v5}, Ljava/lang/Character;->charCount(I)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    sub-int/2addr p4, p1

    .line 64
    if-eqz p4, :cond_3

    .line 65
    .line 66
    invoke-static {p3, p4}, Ljava/lang/Character;->codePointBefore(Ljava/lang/CharSequence;I)I

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    invoke-static {v5}, LY/d;->e0(I)Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-nez p1, :cond_2

    .line 75
    .line 76
    :cond_3
    invoke-static {p4, v3}, LY/f;->e(II)J

    .line 77
    .line 78
    .line 79
    move-result-wide p1

    .line 80
    goto :goto_1

    .line 81
    :cond_4
    invoke-static {v4}, LY/d;->e0(I)Z

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    if-eqz v6, :cond_7

    .line 86
    .line 87
    invoke-static {v5}, LY/d;->d0(I)Z

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    if-nez v6, :cond_5

    .line 92
    .line 93
    invoke-static {v5}, LY/d;->a0(I)Z

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    if-eqz v5, :cond_7

    .line 98
    .line 99
    :cond_5
    invoke-static {v4}, Ljava/lang/Character;->charCount(I)I

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    add-int/2addr v3, p1

    .line 104
    iget-object p1, p3, Lz0/f;->a:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-eq v3, p1, :cond_6

    .line 111
    .line 112
    invoke-static {p3, v3}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    invoke-static {v4}, LY/d;->e0(I)Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-nez p1, :cond_5

    .line 121
    .line 122
    :cond_6
    invoke-static {p4, v3}, LY/f;->e(II)J

    .line 123
    .line 124
    .line 125
    move-result-wide p1

    .line 126
    :cond_7
    :goto_1
    new-instance p3, LF0/x;

    .line 127
    .line 128
    and-long/2addr v1, p1

    .line 129
    long-to-int p4, v1

    .line 130
    invoke-direct {p3, p4, p4}, LF0/x;-><init>(II)V

    .line 131
    .line 132
    .line 133
    invoke-static {p1, p2}, Lz0/F;->c(J)I

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    new-instance p2, LF0/g;

    .line 138
    .line 139
    invoke-direct {p2, p1, v0}, LF0/g;-><init>(II)V

    .line 140
    .line 141
    .line 142
    const/4 p1, 0x2

    .line 143
    new-array p1, p1, [LF0/i;

    .line 144
    .line 145
    aput-object p3, p1, v0

    .line 146
    .line 147
    const/4 p3, 0x1

    .line 148
    aput-object p2, p1, p3

    .line 149
    .line 150
    new-instance p2, Ly/r;

    .line 151
    .line 152
    invoke-direct {p2, p1}, Ly/r;-><init>([LF0/i;)V

    .line 153
    .line 154
    .line 155
    invoke-interface {p5, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    return-void
.end method

.method private final k(Lw/Q;Landroid/view/inputmethod/InsertGesture;Lr0/W0;Lkotlin/jvm/functions/Function1;)I
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw/Q;",
            "Landroid/view/inputmethod/InsertGesture;",
            "Lr0/W0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LF0/i;",
            "Lr1/m;",
            ">;)I"
        }
    .end annotation

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    invoke-static {p2}, Ly/o;->i(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1, p4}, Ly/q;->b(Landroid/view/inputmethod/HandwritingGesture;Lkotlin/jvm/functions/Function1;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-static {p2}, Ly/o;->d(Landroid/view/inputmethod/InsertGesture;)Landroid/graphics/PointF;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget v1, v0, Landroid/graphics/PointF;->x:F

    .line 17
    .line 18
    iget v0, v0, Landroid/graphics/PointF;->y:F

    .line 19
    .line 20
    invoke-static {v1, v0}, LY/d;->z(FF)J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    invoke-virtual {p1}, Lw/Q;->d()Lw/p0;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const/4 v3, 0x1

    .line 29
    const/4 v4, -0x1

    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    iget-object v2, v2, Lw/p0;->a:Lz0/D;

    .line 33
    .line 34
    iget-object v2, v2, Lz0/D;->b:Lz0/m;

    .line 35
    .line 36
    invoke-virtual {p1}, Lw/Q;->c()Lo0/p;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    invoke-interface {v5, v0, v1}, Lo0/p;->n(J)J

    .line 43
    .line 44
    .line 45
    move-result-wide v0

    .line 46
    invoke-static {v2, v0, v1, p3}, LY/d;->V(Lz0/m;JLr0/W0;)I

    .line 47
    .line 48
    .line 49
    move-result p3

    .line 50
    if-ne p3, v4, :cond_1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-virtual {v2, p3}, Lz0/m;->d(I)F

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    invoke-virtual {v2, p3}, Lz0/m;->b(I)F

    .line 58
    .line 59
    .line 60
    move-result p3

    .line 61
    add-float/2addr p3, v5

    .line 62
    const/high16 v5, 0x40000000    # 2.0f

    .line 63
    .line 64
    div-float/2addr p3, v5

    .line 65
    invoke-static {v0, v1, p3, v3}, LY/c;->a(JFI)J

    .line 66
    .line 67
    .line 68
    move-result-wide v0

    .line 69
    invoke-virtual {v2, v0, v1}, Lz0/m;->e(J)I

    .line 70
    .line 71
    .line 72
    move-result p3

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    :goto_0
    move p3, v4

    .line 75
    :goto_1
    if-eq p3, v4, :cond_4

    .line 76
    .line 77
    invoke-virtual {p1}, Lw/Q;->d()Lw/p0;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-eqz p1, :cond_3

    .line 82
    .line 83
    iget-object p1, p1, Lw/p0;->a:Lz0/D;

    .line 84
    .line 85
    invoke-static {p1, p3}, LY/d;->L(Lz0/D;I)Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-ne p1, v3, :cond_3

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_3
    invoke-static {p2}, Ly/o;->m(Landroid/view/inputmethod/InsertGesture;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-direct {p0, p3, p1, p4}, Ly/q;->m(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 97
    .line 98
    .line 99
    return v3

    .line 100
    :cond_4
    :goto_2
    invoke-static {p2}, Ly/o;->i(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-direct {p0, p1, p4}, Ly/q;->b(Landroid/view/inputmethod/HandwritingGesture;Lkotlin/jvm/functions/Function1;)I

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    return p1
.end method

.method private final l(Ly/C;Landroid/view/inputmethod/InsertGesture;Ly/B;Lr0/W0;)I
    .locals 0

    .line 1
    invoke-static {p2}, Ly/o;->d(Landroid/view/inputmethod/InsertGesture;)Landroid/graphics/PointF;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget p2, p1, Landroid/graphics/PointF;->x:F

    .line 6
    .line 7
    iget p1, p1, Landroid/graphics/PointF;->y:F

    .line 8
    .line 9
    invoke-static {p2, p1}, LY/d;->z(FF)J

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    throw p1
.end method

.method private final m(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LF0/i;",
            "Lr1/m;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LF0/x;

    .line 2
    .line 3
    invoke-direct {v0, p1, p1}, LF0/x;-><init>(II)V

    .line 4
    .line 5
    .line 6
    new-instance p1, LF0/a;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {p1, p2, v1}, LF0/a;-><init>(Ljava/lang/String;I)V

    .line 10
    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    new-array p2, p2, [LF0/i;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    aput-object v0, p2, v2

    .line 17
    .line 18
    aput-object p1, p2, v1

    .line 19
    .line 20
    new-instance p1, Ly/r;

    .line 21
    .line 22
    invoke-direct {p1, p2}, Ly/r;-><init>([LF0/i;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private final n(Lw/Q;Landroid/view/inputmethod/JoinOrSplitGesture;Lz0/f;Lr0/W0;Lkotlin/jvm/functions/Function1;)I
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw/Q;",
            "Landroid/view/inputmethod/JoinOrSplitGesture;",
            "Lz0/f;",
            "Lr0/W0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LF0/i;",
            "Lr1/m;",
            ">;)I"
        }
    .end annotation

    .line 1
    if-nez p4, :cond_0

    .line 2
    .line 3
    invoke-static {p2}, Ly/o;->i(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1, p5}, Ly/q;->b(Landroid/view/inputmethod/HandwritingGesture;Lkotlin/jvm/functions/Function1;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-static {p2}, Ly/o;->e(Landroid/view/inputmethod/JoinOrSplitGesture;)Landroid/graphics/PointF;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget v1, v0, Landroid/graphics/PointF;->x:F

    .line 17
    .line 18
    iget v0, v0, Landroid/graphics/PointF;->y:F

    .line 19
    .line 20
    invoke-static {v1, v0}, LY/d;->z(FF)J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    invoke-virtual {p1}, Lw/Q;->d()Lw/p0;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const/4 v3, 0x1

    .line 29
    const/4 v4, -0x1

    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    iget-object v2, v2, Lw/p0;->a:Lz0/D;

    .line 33
    .line 34
    iget-object v2, v2, Lz0/D;->b:Lz0/m;

    .line 35
    .line 36
    invoke-virtual {p1}, Lw/Q;->c()Lo0/p;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    invoke-interface {v5, v0, v1}, Lo0/p;->n(J)J

    .line 43
    .line 44
    .line 45
    move-result-wide v0

    .line 46
    invoke-static {v2, v0, v1, p4}, LY/d;->V(Lz0/m;JLr0/W0;)I

    .line 47
    .line 48
    .line 49
    move-result p4

    .line 50
    if-ne p4, v4, :cond_1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-virtual {v2, p4}, Lz0/m;->d(I)F

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    invoke-virtual {v2, p4}, Lz0/m;->b(I)F

    .line 58
    .line 59
    .line 60
    move-result p4

    .line 61
    add-float/2addr p4, v5

    .line 62
    const/high16 v5, 0x40000000    # 2.0f

    .line 63
    .line 64
    div-float/2addr p4, v5

    .line 65
    invoke-static {v0, v1, p4, v3}, LY/c;->a(JFI)J

    .line 66
    .line 67
    .line 68
    move-result-wide v0

    .line 69
    invoke-virtual {v2, v0, v1}, Lz0/m;->e(J)I

    .line 70
    .line 71
    .line 72
    move-result p4

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    :goto_0
    move p4, v4

    .line 75
    :goto_1
    if-eq p4, v4, :cond_9

    .line 76
    .line 77
    invoke-virtual {p1}, Lw/Q;->d()Lw/p0;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-eqz p1, :cond_3

    .line 82
    .line 83
    iget-object p1, p1, Lw/p0;->a:Lz0/D;

    .line 84
    .line 85
    invoke-static {p1, p4}, LY/d;->L(Lz0/D;I)Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-ne p1, v3, :cond_3

    .line 90
    .line 91
    goto :goto_6

    .line 92
    :cond_3
    move p1, p4

    .line 93
    :goto_2
    if-lez p1, :cond_5

    .line 94
    .line 95
    invoke-static {p3, p1}, Ljava/lang/Character;->codePointBefore(Ljava/lang/CharSequence;I)I

    .line 96
    .line 97
    .line 98
    move-result p2

    .line 99
    invoke-static {p2}, LY/d;->d0(I)Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-nez v0, :cond_4

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_4
    invoke-static {p2}, Ljava/lang/Character;->charCount(I)I

    .line 107
    .line 108
    .line 109
    move-result p2

    .line 110
    sub-int/2addr p1, p2

    .line 111
    goto :goto_2

    .line 112
    :cond_5
    :goto_3
    iget-object p2, p3, Lz0/f;->a:Ljava/lang/String;

    .line 113
    .line 114
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 115
    .line 116
    .line 117
    move-result p2

    .line 118
    if-ge p4, p2, :cond_7

    .line 119
    .line 120
    invoke-static {p3, p4}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    .line 121
    .line 122
    .line 123
    move-result p2

    .line 124
    invoke-static {p2}, LY/d;->d0(I)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-nez v0, :cond_6

    .line 129
    .line 130
    goto :goto_4

    .line 131
    :cond_6
    invoke-static {p2}, Ljava/lang/Character;->charCount(I)I

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    add-int/2addr p4, p2

    .line 136
    goto :goto_3

    .line 137
    :cond_7
    :goto_4
    invoke-static {p1, p4}, LY/f;->e(II)J

    .line 138
    .line 139
    .line 140
    move-result-wide v5

    .line 141
    invoke-static {v5, v6}, Lz0/F;->b(J)Z

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    if-eqz p1, :cond_8

    .line 146
    .line 147
    const/16 p1, 0x20

    .line 148
    .line 149
    shr-long p1, v5, p1

    .line 150
    .line 151
    long-to-int p1, p1

    .line 152
    const-string p2, " "

    .line 153
    .line 154
    invoke-direct {p0, p1, p2, p5}, Ly/q;->m(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 155
    .line 156
    .line 157
    goto :goto_5

    .line 158
    :cond_8
    const/4 v8, 0x0

    .line 159
    move-object v4, p0

    .line 160
    move-object v7, p3

    .line 161
    move-object v9, p5

    .line 162
    invoke-direct/range {v4 .. v9}, Ly/q;->h(JLz0/f;ZLkotlin/jvm/functions/Function1;)V

    .line 163
    .line 164
    .line 165
    :goto_5
    return v3

    .line 166
    :cond_9
    :goto_6
    invoke-static {p2}, Ly/o;->i(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-direct {p0, p1, p5}, Ly/q;->b(Landroid/view/inputmethod/HandwritingGesture;Lkotlin/jvm/functions/Function1;)I

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    return p1
.end method

.method private final o(Ly/C;Landroid/view/inputmethod/JoinOrSplitGesture;Ly/B;Lr0/W0;)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    throw p1
.end method

.method private final p(Lw/Q;Landroid/view/inputmethod/RemoveSpaceGesture;Lz0/f;Lr0/W0;Lkotlin/jvm/functions/Function1;)I
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw/Q;",
            "Landroid/view/inputmethod/RemoveSpaceGesture;",
            "Lz0/f;",
            "Lr0/W0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LF0/i;",
            "Lr1/m;",
            ">;)I"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    move-object/from16 v1, p5

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x0

    .line 8
    invoke-virtual/range {p1 .. p1}, Lw/Q;->d()Lw/p0;

    .line 9
    .line 10
    .line 11
    move-result-object v5

    .line 12
    if-eqz v5, :cond_0

    .line 13
    .line 14
    iget-object v5, v5, Lw/p0;->a:Lz0/D;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v5, 0x0

    .line 18
    :goto_0
    invoke-static/range {p2 .. p2}, Ly/o;->f(Landroid/view/inputmethod/RemoveSpaceGesture;)Landroid/graphics/PointF;

    .line 19
    .line 20
    .line 21
    move-result-object v7

    .line 22
    iget v8, v7, Landroid/graphics/PointF;->x:F

    .line 23
    .line 24
    iget v7, v7, Landroid/graphics/PointF;->y:F

    .line 25
    .line 26
    invoke-static {v8, v7}, LY/d;->z(FF)J

    .line 27
    .line 28
    .line 29
    move-result-wide v7

    .line 30
    invoke-static/range {p2 .. p2}, Ly/o;->o(Landroid/view/inputmethod/RemoveSpaceGesture;)Landroid/graphics/PointF;

    .line 31
    .line 32
    .line 33
    move-result-object v9

    .line 34
    iget v10, v9, Landroid/graphics/PointF;->x:F

    .line 35
    .line 36
    iget v9, v9, Landroid/graphics/PointF;->y:F

    .line 37
    .line 38
    invoke-static {v10, v9}, LY/d;->z(FF)J

    .line 39
    .line 40
    .line 41
    move-result-wide v9

    .line 42
    invoke-virtual/range {p1 .. p1}, Lw/Q;->c()Lo0/p;

    .line 43
    .line 44
    .line 45
    move-result-object v11

    .line 46
    const/4 v12, -0x1

    .line 47
    if-eqz v5, :cond_5

    .line 48
    .line 49
    if-nez v11, :cond_1

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_1
    invoke-interface {v11, v7, v8}, Lo0/p;->n(J)J

    .line 53
    .line 54
    .line 55
    move-result-wide v7

    .line 56
    invoke-interface {v11, v9, v10}, Lo0/p;->n(J)J

    .line 57
    .line 58
    .line 59
    move-result-wide v9

    .line 60
    iget-object v5, v5, Lz0/D;->b:Lz0/m;

    .line 61
    .line 62
    invoke-static {v5, v7, v8, v0}, LY/d;->V(Lz0/m;JLr0/W0;)I

    .line 63
    .line 64
    .line 65
    move-result v11

    .line 66
    invoke-static {v5, v9, v10, v0}, LY/d;->V(Lz0/m;JLr0/W0;)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-ne v11, v12, :cond_2

    .line 71
    .line 72
    if-ne v0, v12, :cond_4

    .line 73
    .line 74
    sget-wide v7, Lz0/F;->b:J

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_2
    if-ne v0, v12, :cond_3

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_3
    invoke-static {v11, v0}, Ljava/lang/Math;->min(II)I

    .line 81
    .line 82
    .line 83
    move-result v11

    .line 84
    :goto_1
    move v0, v11

    .line 85
    :cond_4
    invoke-virtual {v5, v0}, Lz0/m;->d(I)F

    .line 86
    .line 87
    .line 88
    move-result v11

    .line 89
    invoke-virtual {v5, v0}, Lz0/m;->b(I)F

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    add-float/2addr v0, v11

    .line 94
    int-to-float v11, v3

    .line 95
    div-float/2addr v0, v11

    .line 96
    new-instance v11, LY/e;

    .line 97
    .line 98
    invoke-static {v7, v8}, LY/c;->d(J)F

    .line 99
    .line 100
    .line 101
    move-result v13

    .line 102
    invoke-static {v9, v10}, LY/c;->d(J)F

    .line 103
    .line 104
    .line 105
    move-result v14

    .line 106
    invoke-static {v13, v14}, Ljava/lang/Math;->min(FF)F

    .line 107
    .line 108
    .line 109
    move-result v13

    .line 110
    const v14, 0x3dcccccd    # 0.1f

    .line 111
    .line 112
    .line 113
    sub-float v15, v0, v14

    .line 114
    .line 115
    invoke-static {v7, v8}, LY/c;->d(J)F

    .line 116
    .line 117
    .line 118
    move-result v7

    .line 119
    invoke-static {v9, v10}, LY/c;->d(J)F

    .line 120
    .line 121
    .line 122
    move-result v8

    .line 123
    invoke-static {v7, v8}, Ljava/lang/Math;->max(FF)F

    .line 124
    .line 125
    .line 126
    move-result v7

    .line 127
    add-float/2addr v0, v14

    .line 128
    invoke-direct {v11, v13, v15, v7, v0}, LY/e;-><init>(FFFF)V

    .line 129
    .line 130
    .line 131
    sget-object v0, Lz0/B;->a:LA/s;

    .line 132
    .line 133
    invoke-virtual {v5, v11, v4, v0}, Lz0/m;->f(LY/e;ILA/s;)J

    .line 134
    .line 135
    .line 136
    move-result-wide v7

    .line 137
    goto :goto_3

    .line 138
    :cond_5
    :goto_2
    sget-wide v7, Lz0/F;->b:J

    .line 139
    .line 140
    :goto_3
    invoke-static {v7, v8}, Lz0/F;->b(J)Z

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    if-eqz v0, :cond_6

    .line 145
    .line 146
    sget-object v0, Ly/q;->a:Ly/q;

    .line 147
    .line 148
    invoke-static/range {p2 .. p2}, Ly/o;->i(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-direct {v0, v2, v1}, Ly/q;->b(Landroid/view/inputmethod/HandwritingGesture;Lkotlin/jvm/functions/Function1;)I

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    return v0

    .line 157
    :cond_6
    invoke-static {v7, v8}, Lz0/F;->e(J)I

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    invoke-static {v7, v8}, Lz0/F;->d(J)I

    .line 162
    .line 163
    .line 164
    move-result v5

    .line 165
    move-object/from16 v9, p3

    .line 166
    .line 167
    invoke-virtual {v9, v0, v5}, Lz0/f;->b(II)Lz0/f;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    new-instance v5, LL1/e;

    .line 172
    .line 173
    const-string v9, "\\s+"

    .line 174
    .line 175
    invoke-direct {v5, v9}, LL1/e;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    const-string v9, "input"

    .line 179
    .line 180
    iget-object v0, v0, Lz0/f;->a:Ljava/lang/String;

    .line 181
    .line 182
    invoke-static {v0, v9}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    invoke-static {v5, v0}, LL1/e;->a(LL1/e;Ljava/lang/String;)LF0/n;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    if-nez v5, :cond_7

    .line 190
    .line 191
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    move v11, v12

    .line 196
    move v13, v11

    .line 197
    goto/16 :goto_9

    .line 198
    .line 199
    :cond_7
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 200
    .line 201
    .line 202
    move-result v9

    .line 203
    new-instance v10, Ljava/lang/StringBuilder;

    .line 204
    .line 205
    invoke-direct {v10, v9}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 206
    .line 207
    .line 208
    move v11, v4

    .line 209
    move v13, v12

    .line 210
    :goto_4
    invoke-virtual {v5}, LF0/n;->o()LI1/d;

    .line 211
    .line 212
    .line 213
    move-result-object v14

    .line 214
    iget v14, v14, LI1/b;->d:I

    .line 215
    .line 216
    invoke-virtual {v10, v0, v11, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    if-ne v13, v12, :cond_8

    .line 220
    .line 221
    invoke-virtual {v5}, LF0/n;->o()LI1/d;

    .line 222
    .line 223
    .line 224
    move-result-object v11

    .line 225
    iget v13, v11, LI1/b;->d:I

    .line 226
    .line 227
    :cond_8
    invoke-virtual {v5}, LF0/n;->o()LI1/d;

    .line 228
    .line 229
    .line 230
    move-result-object v11

    .line 231
    iget v11, v11, LI1/b;->e:I

    .line 232
    .line 233
    add-int/2addr v11, v2

    .line 234
    const-string v14, ""

    .line 235
    .line 236
    invoke-virtual {v10, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    invoke-virtual {v5}, LF0/n;->o()LI1/d;

    .line 240
    .line 241
    .line 242
    move-result-object v14

    .line 243
    iget v14, v14, LI1/b;->e:I

    .line 244
    .line 245
    add-int/2addr v14, v2

    .line 246
    iget-object v15, v5, LF0/n;->b:Ljava/lang/Object;

    .line 247
    .line 248
    check-cast v15, Ljava/util/regex/Matcher;

    .line 249
    .line 250
    invoke-virtual {v15}, Ljava/util/regex/Matcher;->end()I

    .line 251
    .line 252
    .line 253
    move-result v16

    .line 254
    invoke-virtual {v15}, Ljava/util/regex/Matcher;->end()I

    .line 255
    .line 256
    .line 257
    move-result v6

    .line 258
    invoke-virtual {v15}, Ljava/util/regex/Matcher;->start()I

    .line 259
    .line 260
    .line 261
    move-result v4

    .line 262
    if-ne v6, v4, :cond_9

    .line 263
    .line 264
    move v4, v2

    .line 265
    goto :goto_5

    .line 266
    :cond_9
    const/4 v4, 0x0

    .line 267
    :goto_5
    add-int v4, v16, v4

    .line 268
    .line 269
    iget-object v5, v5, LF0/n;->a:Ljava/lang/Object;

    .line 270
    .line 271
    check-cast v5, Ljava/lang/String;

    .line 272
    .line 273
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 274
    .line 275
    .line 276
    move-result v6

    .line 277
    if-gt v4, v6, :cond_b

    .line 278
    .line 279
    invoke-virtual {v15}, Ljava/util/regex/Matcher;->pattern()Ljava/util/regex/Pattern;

    .line 280
    .line 281
    .line 282
    move-result-object v6

    .line 283
    invoke-virtual {v6, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 284
    .line 285
    .line 286
    move-result-object v6

    .line 287
    const-string v15, "matcher(...)"

    .line 288
    .line 289
    invoke-static {v6, v15}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v6, v4}, Ljava/util/regex/Matcher;->find(I)Z

    .line 293
    .line 294
    .line 295
    move-result v4

    .line 296
    if-nez v4, :cond_a

    .line 297
    .line 298
    const/4 v4, 0x0

    .line 299
    goto :goto_6

    .line 300
    :cond_a
    new-instance v4, LF0/n;

    .line 301
    .line 302
    invoke-direct {v4, v6, v5}, LF0/n;-><init>(Ljava/util/regex/Matcher;Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    :goto_6
    move-object v5, v4

    .line 306
    goto :goto_7

    .line 307
    :cond_b
    const/4 v5, 0x0

    .line 308
    :goto_7
    if-ge v14, v9, :cond_d

    .line 309
    .line 310
    if-nez v5, :cond_c

    .line 311
    .line 312
    goto :goto_8

    .line 313
    :cond_c
    move v11, v14

    .line 314
    const/4 v4, 0x0

    .line 315
    goto :goto_4

    .line 316
    :cond_d
    :goto_8
    if-ge v14, v9, :cond_e

    .line 317
    .line 318
    invoke-virtual {v10, v0, v14, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    :cond_e
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    const-string v4, "toString(...)"

    .line 326
    .line 327
    invoke-static {v0, v4}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    :goto_9
    if-eq v13, v12, :cond_10

    .line 331
    .line 332
    if-ne v11, v12, :cond_f

    .line 333
    .line 334
    goto :goto_a

    .line 335
    :cond_f
    const/16 v4, 0x20

    .line 336
    .line 337
    shr-long v4, v7, v4

    .line 338
    .line 339
    long-to-int v4, v4

    .line 340
    add-int v5, v4, v13

    .line 341
    .line 342
    add-int/2addr v4, v11

    .line 343
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 344
    .line 345
    .line 346
    move-result v6

    .line 347
    invoke-static {v7, v8}, Lz0/F;->c(J)I

    .line 348
    .line 349
    .line 350
    move-result v7

    .line 351
    sub-int/2addr v7, v11

    .line 352
    sub-int/2addr v6, v7

    .line 353
    invoke-virtual {v0, v13, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    const-string v6, "this as java.lang.String\u2026ing(startIndex, endIndex)"

    .line 358
    .line 359
    invoke-static {v0, v6}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 360
    .line 361
    .line 362
    new-instance v6, LF0/x;

    .line 363
    .line 364
    invoke-direct {v6, v5, v4}, LF0/x;-><init>(II)V

    .line 365
    .line 366
    .line 367
    new-instance v4, LF0/a;

    .line 368
    .line 369
    invoke-direct {v4, v0, v2}, LF0/a;-><init>(Ljava/lang/String;I)V

    .line 370
    .line 371
    .line 372
    new-array v0, v3, [LF0/i;

    .line 373
    .line 374
    const/4 v3, 0x0

    .line 375
    aput-object v6, v0, v3

    .line 376
    .line 377
    aput-object v4, v0, v2

    .line 378
    .line 379
    new-instance v3, Ly/r;

    .line 380
    .line 381
    invoke-direct {v3, v0}, Ly/r;-><init>([LF0/i;)V

    .line 382
    .line 383
    .line 384
    invoke-interface {v1, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    return v2

    .line 388
    :cond_10
    :goto_a
    invoke-static/range {p2 .. p2}, Ly/o;->i(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    move-object/from16 v2, p0

    .line 393
    .line 394
    invoke-direct {v2, v0, v1}, Ly/q;->b(Landroid/view/inputmethod/HandwritingGesture;Lkotlin/jvm/functions/Function1;)I

    .line 395
    .line 396
    .line 397
    move-result v0

    .line 398
    return v0
.end method

.method private final q(Ly/C;Landroid/view/inputmethod/RemoveSpaceGesture;Ly/B;Lr0/W0;)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    throw p1
.end method

.method private final r(Lw/Q;Landroid/view/inputmethod/SelectGesture;LA/b0;Lkotlin/jvm/functions/Function1;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw/Q;",
            "Landroid/view/inputmethod/SelectGesture;",
            "LA/b0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LF0/i;",
            "Lr1/m;",
            ">;)I"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Ly/o;->h(Landroid/view/inputmethod/SelectGesture;)Landroid/graphics/RectF;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {p2}, Ly/o;->b(Landroid/view/inputmethod/SelectGesture;)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-direct {p0, v1}, Ly/q;->G(I)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-static {p1, v0, v1}, LY/d;->W(Lw/Q;LY/e;I)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    invoke-static {v0, v1}, Lz0/F;->b(J)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    sget-object p1, Ly/q;->a:Ly/q;

    .line 28
    .line 29
    invoke-static {p2}, Ly/o;->i(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-direct {p1, p2, p4}, Ly/q;->b(Landroid/view/inputmethod/HandwritingGesture;Lkotlin/jvm/functions/Function1;)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    return p1

    .line 38
    :cond_0
    invoke-direct {p0, v0, v1, p3, p4}, Ly/q;->v(JLA/b0;Lkotlin/jvm/functions/Function1;)V

    .line 39
    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    return p1
.end method

.method private final s(Ly/C;Landroid/view/inputmethod/SelectGesture;Ly/B;)I
    .locals 0

    .line 1
    invoke-static {p2}, Ly/o;->h(Landroid/view/inputmethod/SelectGesture;)Landroid/graphics/RectF;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 6
    .line 7
    .line 8
    invoke-static {p2}, Ly/o;->b(Landroid/view/inputmethod/SelectGesture;)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-direct {p0, p1}, Ly/q;->G(I)I

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    throw p1
.end method

.method private final t(Lw/Q;Landroid/view/inputmethod/SelectRangeGesture;LA/b0;Lkotlin/jvm/functions/Function1;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw/Q;",
            "Landroid/view/inputmethod/SelectRangeGesture;",
            "LA/b0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LF0/i;",
            "Lr1/m;",
            ">;)I"
        }
    .end annotation

    .line 1
    invoke-static {p2}, LA0/a;->d(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {p2}, LA0/a;->t(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v1}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {p2}, Ly/o;->c(Landroid/view/inputmethod/SelectRangeGesture;)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-direct {p0, v2}, Ly/q;->G(I)I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-static {p1, v0, v1, v2}, LY/d;->K(Lw/Q;LY/e;LY/e;I)J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    invoke-static {v0, v1}, Lz0/F;->b(J)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    sget-object p1, Ly/q;->a:Ly/q;

    .line 36
    .line 37
    invoke-static {p2}, Ly/o;->i(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-direct {p1, p2, p4}, Ly/q;->b(Landroid/view/inputmethod/HandwritingGesture;Lkotlin/jvm/functions/Function1;)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    return p1

    .line 46
    :cond_0
    invoke-direct {p0, v0, v1, p3, p4}, Ly/q;->v(JLA/b0;Lkotlin/jvm/functions/Function1;)V

    .line 47
    .line 48
    .line 49
    const/4 p1, 0x1

    .line 50
    return p1
.end method

.method private final u(Ly/C;Landroid/view/inputmethod/SelectRangeGesture;Ly/B;)I
    .locals 0

    .line 1
    invoke-static {p2}, LA0/a;->d(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 6
    .line 7
    .line 8
    invoke-static {p2}, LA0/a;->t(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 13
    .line 14
    .line 15
    invoke-static {p2}, Ly/o;->c(Landroid/view/inputmethod/SelectRangeGesture;)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-direct {p0, p1}, Ly/q;->G(I)I

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    throw p1
.end method

.method private final v(JLA/b0;Lkotlin/jvm/functions/Function1;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "LA/b0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LF0/i;",
            "Lr1/m;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LF0/x;

    .line 2
    .line 3
    sget v1, Lz0/F;->c:I

    .line 4
    .line 5
    const/16 v1, 0x20

    .line 6
    .line 7
    shr-long v1, p1, v1

    .line 8
    .line 9
    long-to-int v1, v1

    .line 10
    const-wide v2, 0xffffffffL

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    and-long/2addr p1, v2

    .line 16
    long-to-int p1, p1

    .line 17
    invoke-direct {v0, v1, p1}, LF0/x;-><init>(II)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p4, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    if-eqz p3, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    invoke-virtual {p3, p1}, LA/b0;->f(Z)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method private final w(Lw/Q;Landroid/view/inputmethod/DeleteGesture;LA/b0;)V
    .locals 3

    .line 1
    if-eqz p3, :cond_2

    .line 2
    .line 3
    invoke-static {p2}, LA0/a;->c(Landroid/view/inputmethod/DeleteGesture;)Landroid/graphics/RectF;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {p2}, LA0/a;->b(Landroid/view/inputmethod/DeleteGesture;)I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    invoke-direct {p0, p2}, Ly/q;->G(I)I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    invoke-static {p1, v0, p2}, LY/d;->W(Lw/Q;LY/e;I)J

    .line 20
    .line 21
    .line 22
    move-result-wide p1

    .line 23
    iget-object v0, p3, LA/b0;->d:Lw/Q;

    .line 24
    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {v0, p1, p2}, Lw/Q;->e(J)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v0, p3, LA/b0;->d:Lw/Q;

    .line 32
    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    sget-wide v1, Lz0/F;->b:J

    .line 37
    .line 38
    invoke-virtual {v0, v1, v2}, Lw/Q;->f(J)V

    .line 39
    .line 40
    .line 41
    :goto_1
    invoke-static {p1, p2}, Lz0/F;->b(J)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-nez p1, :cond_2

    .line 46
    .line 47
    const/4 p1, 0x0

    .line 48
    invoke-virtual {p3, p1}, LA/b0;->p(Z)V

    .line 49
    .line 50
    .line 51
    sget-object p1, Lw/G;->d:Lw/G;

    .line 52
    .line 53
    invoke-virtual {p3, p1}, LA/b0;->n(Lw/G;)V

    .line 54
    .line 55
    .line 56
    :cond_2
    return-void
.end method

.method private final x(Ly/C;Landroid/view/inputmethod/DeleteGesture;Ly/B;)V
    .locals 0

    .line 1
    invoke-static {p2}, LA0/a;->c(Landroid/view/inputmethod/DeleteGesture;)Landroid/graphics/RectF;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 6
    .line 7
    .line 8
    invoke-static {p2}, LA0/a;->b(Landroid/view/inputmethod/DeleteGesture;)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-direct {p0, p1}, Ly/q;->G(I)I

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    throw p1
.end method

.method private final y(Lw/Q;Landroid/view/inputmethod/DeleteRangeGesture;LA/b0;)V
    .locals 3

    .line 1
    if-eqz p3, :cond_2

    .line 2
    .line 3
    invoke-static {p2}, Ly/o;->g(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {p2}, Ly/o;->p(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {p2}, Ly/o;->a(Landroid/view/inputmethod/DeleteRangeGesture;)I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    invoke-direct {p0, p2}, Ly/q;->G(I)I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    invoke-static {p1, v0, v1, p2}, LY/d;->K(Lw/Q;LY/e;LY/e;I)J

    .line 28
    .line 29
    .line 30
    move-result-wide p1

    .line 31
    iget-object v0, p3, LA/b0;->d:Lw/Q;

    .line 32
    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {v0, p1, p2}, Lw/Q;->e(J)V

    .line 37
    .line 38
    .line 39
    :goto_0
    iget-object v0, p3, LA/b0;->d:Lw/Q;

    .line 40
    .line 41
    if-nez v0, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    sget-wide v1, Lz0/F;->b:J

    .line 45
    .line 46
    invoke-virtual {v0, v1, v2}, Lw/Q;->f(J)V

    .line 47
    .line 48
    .line 49
    :goto_1
    invoke-static {p1, p2}, Lz0/F;->b(J)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-nez p1, :cond_2

    .line 54
    .line 55
    const/4 p1, 0x0

    .line 56
    invoke-virtual {p3, p1}, LA/b0;->p(Z)V

    .line 57
    .line 58
    .line 59
    sget-object p1, Lw/G;->d:Lw/G;

    .line 60
    .line 61
    invoke-virtual {p3, p1}, LA/b0;->n(Lw/G;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    return-void
.end method

.method private final z(Ly/C;Landroid/view/inputmethod/DeleteRangeGesture;Ly/B;)V
    .locals 0

    .line 1
    invoke-static {p2}, Ly/o;->g(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 6
    .line 7
    .line 8
    invoke-static {p2}, Ly/o;->p(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 13
    .line 14
    .line 15
    invoke-static {p2}, Ly/o;->a(Landroid/view/inputmethod/DeleteRangeGesture;)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-direct {p0, p1}, Ly/q;->G(I)I

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    throw p1
.end method


# virtual methods
.method public final A(Lw/Q;Landroid/view/inputmethod/PreviewableHandwritingGesture;LA/b0;Landroid/os/CancellationSignal;)Z
    .locals 3

    .line 1
    iget-object v0, p1, Lw/Q;->j:Lz0/f;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {p1}, Lw/Q;->d()Lw/p0;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    iget-object v2, v2, Lw/p0;->a:Lz0/D;

    .line 14
    .line 15
    iget-object v2, v2, Lz0/D;->a:Lz0/C;

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    iget-object v2, v2, Lz0/C;->a:Lz0/f;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v2, 0x0

    .line 23
    :goto_0
    invoke-virtual {v0, v2}, Lz0/f;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    return v1

    .line 30
    :cond_2
    invoke-static {p2}, Ly/o;->q(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    invoke-static {p2}, Ly/o;->k(Ljava/lang/Object;)Landroid/view/inputmethod/SelectGesture;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-direct {p0, p1, p2, p3}, Ly/q;->C(Lw/Q;Landroid/view/inputmethod/SelectGesture;LA/b0;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_3
    invoke-static {p2}, LA0/a;->q(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    invoke-static {p2}, LA0/a;->g(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteGesture;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-direct {p0, p1, p2, p3}, Ly/q;->w(Lw/Q;Landroid/view/inputmethod/DeleteGesture;LA/b0;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_4
    invoke-static {p2}, LA0/a;->v(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_5

    .line 63
    .line 64
    invoke-static {p2}, LA0/a;->k(Ljava/lang/Object;)Landroid/view/inputmethod/SelectRangeGesture;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-direct {p0, p1, p2, p3}, Ly/q;->E(Lw/Q;Landroid/view/inputmethod/SelectRangeGesture;LA/b0;)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_5
    invoke-static {p2}, LA0/a;->x(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_7

    .line 77
    .line 78
    invoke-static {p2}, LA0/a;->h(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteRangeGesture;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-direct {p0, p1, p2, p3}, Ly/q;->y(Lw/Q;Landroid/view/inputmethod/DeleteRangeGesture;LA/b0;)V

    .line 83
    .line 84
    .line 85
    :goto_1
    if-eqz p4, :cond_6

    .line 86
    .line 87
    new-instance p1, Lw0/g;

    .line 88
    .line 89
    const/4 p2, 0x1

    .line 90
    invoke-direct {p1, p2, p3}, Lw0/g;-><init>(ILjava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p4, p1}, Landroid/os/CancellationSignal;->setOnCancelListener(Landroid/os/CancellationSignal$OnCancelListener;)V

    .line 94
    .line 95
    .line 96
    :cond_6
    const/4 p1, 0x1

    .line 97
    return p1

    .line 98
    :cond_7
    return v1
.end method

.method public final B(Ly/C;Landroid/view/inputmethod/PreviewableHandwritingGesture;Ly/B;Landroid/os/CancellationSignal;)Z
    .locals 1

    .line 1
    invoke-static {p2}, Ly/o;->q(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p2}, Ly/o;->k(Ljava/lang/Object;)Landroid/view/inputmethod/SelectGesture;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-direct {p0, p1, p2, p3}, Ly/q;->D(Ly/C;Landroid/view/inputmethod/SelectGesture;Ly/B;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-static {p2}, LA0/a;->q(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-static {p2}, LA0/a;->g(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteGesture;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-direct {p0, p1, p2, p3}, Ly/q;->x(Ly/C;Landroid/view/inputmethod/DeleteGesture;Ly/B;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-static {p2}, LA0/a;->v(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    invoke-static {p2}, LA0/a;->k(Ljava/lang/Object;)Landroid/view/inputmethod/SelectRangeGesture;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-direct {p0, p1, p2, p3}, Ly/q;->F(Ly/C;Landroid/view/inputmethod/SelectRangeGesture;Ly/B;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    invoke-static {p2}, LA0/a;->x(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    invoke-static {p2}, LA0/a;->h(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteRangeGesture;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-direct {p0, p1, p2, p3}, Ly/q;->z(Ly/C;Landroid/view/inputmethod/DeleteRangeGesture;Ly/B;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    if-eqz p4, :cond_3

    .line 57
    .line 58
    new-instance p1, Ly/p;

    .line 59
    .line 60
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p4, p1}, Landroid/os/CancellationSignal;->setOnCancelListener(Landroid/os/CancellationSignal$OnCancelListener;)V

    .line 64
    .line 65
    .line 66
    :cond_3
    const/4 p1, 0x1

    .line 67
    return p1

    .line 68
    :cond_4
    const/4 p1, 0x0

    .line 69
    return p1
.end method

.method public final i(Lw/Q;Landroid/view/inputmethod/HandwritingGesture;LA/b0;Lr0/W0;Lkotlin/jvm/functions/Function1;)I
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw/Q;",
            "Landroid/view/inputmethod/HandwritingGesture;",
            "LA/b0;",
            "Lr0/W0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LF0/i;",
            "Lr1/m;",
            ">;)I"
        }
    .end annotation

    .line 1
    iget-object v3, p1, Lw/Q;->j:Lz0/f;

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    if-nez v3, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    invoke-virtual {p1}, Lw/Q;->d()Lw/p0;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    iget-object v1, v1, Lw/p0;->a:Lz0/D;

    .line 14
    .line 15
    iget-object v1, v1, Lz0/D;->a:Lz0/C;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-object v1, v1, Lz0/C;->a:Lz0/f;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v1, 0x0

    .line 23
    :goto_0
    invoke-virtual {v3, v1}, Lz0/f;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_2

    .line 28
    .line 29
    return v0

    .line 30
    :cond_2
    invoke-static {p2}, Ly/o;->q(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    invoke-static {p2}, Ly/o;->k(Ljava/lang/Object;)Landroid/view/inputmethod/SelectGesture;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-direct {p0, p1, p2, p3, p5}, Ly/q;->r(Lw/Q;Landroid/view/inputmethod/SelectGesture;LA/b0;Lkotlin/jvm/functions/Function1;)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    goto/16 :goto_1

    .line 45
    .line 46
    :cond_3
    invoke-static {p2}, LA0/a;->q(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    invoke-static {p2}, LA0/a;->g(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteGesture;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-direct {p0, p1, p2, v3, p5}, Ly/q;->c(Lw/Q;Landroid/view/inputmethod/DeleteGesture;Lz0/f;Lkotlin/jvm/functions/Function1;)I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    goto :goto_1

    .line 61
    :cond_4
    invoke-static {p2}, LA0/a;->v(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_5

    .line 66
    .line 67
    invoke-static {p2}, LA0/a;->k(Ljava/lang/Object;)Landroid/view/inputmethod/SelectRangeGesture;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-direct {p0, p1, p2, p3, p5}, Ly/q;->t(Lw/Q;Landroid/view/inputmethod/SelectRangeGesture;LA/b0;Lkotlin/jvm/functions/Function1;)I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    goto :goto_1

    .line 76
    :cond_5
    invoke-static {p2}, LA0/a;->x(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result p3

    .line 80
    if-eqz p3, :cond_6

    .line 81
    .line 82
    invoke-static {p2}, LA0/a;->h(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteRangeGesture;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-direct {p0, p1, p2, v3, p5}, Ly/q;->e(Lw/Q;Landroid/view/inputmethod/DeleteRangeGesture;Lz0/f;Lkotlin/jvm/functions/Function1;)I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    goto :goto_1

    .line 91
    :cond_6
    invoke-static {p2}, Ly/o;->n(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result p3

    .line 95
    if-eqz p3, :cond_7

    .line 96
    .line 97
    invoke-static {p2}, Ly/o;->j(Ljava/lang/Object;)Landroid/view/inputmethod/JoinOrSplitGesture;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    move-object v0, p0

    .line 102
    move-object v1, p1

    .line 103
    move-object v4, p4

    .line 104
    move-object v5, p5

    .line 105
    invoke-direct/range {v0 .. v5}, Ly/q;->n(Lw/Q;Landroid/view/inputmethod/JoinOrSplitGesture;Lz0/f;Lr0/W0;Lkotlin/jvm/functions/Function1;)I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    goto :goto_1

    .line 110
    :cond_7
    invoke-static {p2}, LA0/a;->z(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result p3

    .line 114
    if-eqz p3, :cond_8

    .line 115
    .line 116
    invoke-static {p2}, LA0/a;->i(Ljava/lang/Object;)Landroid/view/inputmethod/InsertGesture;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    invoke-direct {p0, p1, p2, p4, p5}, Ly/q;->k(Lw/Q;Landroid/view/inputmethod/InsertGesture;Lr0/W0;Lkotlin/jvm/functions/Function1;)I

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    goto :goto_1

    .line 125
    :cond_8
    invoke-static {p2}, LA0/a;->B(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result p3

    .line 129
    if-eqz p3, :cond_9

    .line 130
    .line 131
    invoke-static {p2}, LA0/a;->j(Ljava/lang/Object;)Landroid/view/inputmethod/RemoveSpaceGesture;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    move-object v0, p0

    .line 136
    move-object v1, p1

    .line 137
    move-object v4, p4

    .line 138
    move-object v5, p5

    .line 139
    invoke-direct/range {v0 .. v5}, Ly/q;->p(Lw/Q;Landroid/view/inputmethod/RemoveSpaceGesture;Lz0/f;Lr0/W0;Lkotlin/jvm/functions/Function1;)I

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    goto :goto_1

    .line 144
    :cond_9
    const/4 p1, 0x2

    .line 145
    :goto_1
    return p1
.end method

.method public final j(Ly/C;Landroid/view/inputmethod/HandwritingGesture;Ly/B;Lr0/W0;)I
    .locals 1

    .line 1
    invoke-static {p2}, Ly/o;->q(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p2}, Ly/o;->k(Ljava/lang/Object;)Landroid/view/inputmethod/SelectGesture;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-direct {p0, p1, p2, p3}, Ly/q;->s(Ly/C;Landroid/view/inputmethod/SelectGesture;Ly/B;)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {p2}, LA0/a;->q(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-static {p2}, LA0/a;->g(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteGesture;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-direct {p0, p1, p2, p3}, Ly/q;->d(Ly/C;Landroid/view/inputmethod/DeleteGesture;Ly/B;)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-static {p2}, LA0/a;->v(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    invoke-static {p2}, LA0/a;->k(Ljava/lang/Object;)Landroid/view/inputmethod/SelectRangeGesture;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-direct {p0, p1, p2, p3}, Ly/q;->u(Ly/C;Landroid/view/inputmethod/SelectRangeGesture;Ly/B;)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    invoke-static {p2}, LA0/a;->x(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    invoke-static {p2}, LA0/a;->h(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteRangeGesture;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-direct {p0, p1, p2, p3}, Ly/q;->f(Ly/C;Landroid/view/inputmethod/DeleteRangeGesture;Ly/B;)I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    goto :goto_0

    .line 61
    :cond_3
    invoke-static {p2}, Ly/o;->n(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_4

    .line 66
    .line 67
    invoke-static {p2}, Ly/o;->j(Ljava/lang/Object;)Landroid/view/inputmethod/JoinOrSplitGesture;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-direct {p0, p1, p2, p3, p4}, Ly/q;->o(Ly/C;Landroid/view/inputmethod/JoinOrSplitGesture;Ly/B;Lr0/W0;)I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    goto :goto_0

    .line 76
    :cond_4
    invoke-static {p2}, LA0/a;->z(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_5

    .line 81
    .line 82
    invoke-static {p2}, LA0/a;->i(Ljava/lang/Object;)Landroid/view/inputmethod/InsertGesture;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-direct {p0, p1, p2, p3, p4}, Ly/q;->l(Ly/C;Landroid/view/inputmethod/InsertGesture;Ly/B;Lr0/W0;)I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    goto :goto_0

    .line 91
    :cond_5
    invoke-static {p2}, LA0/a;->B(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_6

    .line 96
    .line 97
    invoke-static {p2}, LA0/a;->j(Ljava/lang/Object;)Landroid/view/inputmethod/RemoveSpaceGesture;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-direct {p0, p1, p2, p3, p4}, Ly/q;->q(Ly/C;Landroid/view/inputmethod/RemoveSpaceGesture;Ly/B;Lr0/W0;)I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    goto :goto_0

    .line 106
    :cond_6
    const/4 p1, 0x2

    .line 107
    :goto_0
    return p1
.end method
