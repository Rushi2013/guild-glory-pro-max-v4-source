.class public final Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;
.super Lq0/S;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lq0/S;"
    }
.end annotation


# instance fields
.field public final a:Lz0/f;

.field public final b:Lz0/G;

.field public final c:LE0/e;

.field public final d:Lkotlin/jvm/functions/Function1;

.field public final e:I

.field public final f:Z

.field public final g:I

.field public final h:I

.field public final i:LA/Z;


# direct methods
.method public constructor <init>(Lz0/f;Lz0/G;LE0/e;Lkotlin/jvm/functions/Function1;IZIILA/Z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->a:Lz0/f;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:Lz0/G;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->c:LE0/e;

    .line 9
    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->d:Lkotlin/jvm/functions/Function1;

    .line 11
    .line 12
    iput p5, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->e:I

    .line 13
    .line 14
    iput-boolean p6, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->f:Z

    .line 15
    .line 16
    iput p7, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->g:I

    .line 17
    .line 18
    iput p8, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->h:I

    .line 19
    .line 20
    iput-object p9, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->i:LA/Z;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;

    .line 12
    .line 13
    iget-object v1, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->i:LA/Z;

    .line 14
    .line 15
    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->i:LA/Z;

    .line 16
    .line 17
    invoke-static {v3, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->a:Lz0/f;

    .line 25
    .line 26
    iget-object v3, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->a:Lz0/f;

    .line 27
    .line 28
    invoke-virtual {v1, v3}, Lz0/f;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:Lz0/G;

    .line 36
    .line 37
    iget-object v3, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:Lz0/G;

    .line 38
    .line 39
    invoke-static {v1, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    const/4 v1, 0x0

    .line 47
    invoke-static {v1, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-nez v3, :cond_5

    .line 52
    .line 53
    return v2

    .line 54
    :cond_5
    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->c:LE0/e;

    .line 55
    .line 56
    iget-object v4, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->c:LE0/e;

    .line 57
    .line 58
    invoke-static {v3, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-nez v3, :cond_6

    .line 63
    .line 64
    return v2

    .line 65
    :cond_6
    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->d:Lkotlin/jvm/functions/Function1;

    .line 66
    .line 67
    iget-object v4, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->d:Lkotlin/jvm/functions/Function1;

    .line 68
    .line 69
    if-eq v3, v4, :cond_7

    .line 70
    .line 71
    return v2

    .line 72
    :cond_7
    iget v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->e:I

    .line 73
    .line 74
    iget v4, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->e:I

    .line 75
    .line 76
    invoke-static {v3, v4}, Li0/c;->p(II)Z

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    if-nez v3, :cond_8

    .line 81
    .line 82
    return v2

    .line 83
    :cond_8
    iget-boolean v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->f:Z

    .line 84
    .line 85
    iget-boolean v4, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->f:Z

    .line 86
    .line 87
    if-eq v3, v4, :cond_9

    .line 88
    .line 89
    return v2

    .line 90
    :cond_9
    iget v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->g:I

    .line 91
    .line 92
    iget v4, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->g:I

    .line 93
    .line 94
    if-eq v3, v4, :cond_a

    .line 95
    .line 96
    return v2

    .line 97
    :cond_a
    iget v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->h:I

    .line 98
    .line 99
    iget p1, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->h:I

    .line 100
    .line 101
    if-eq v3, p1, :cond_b

    .line 102
    .line 103
    return v2

    .line 104
    :cond_b
    invoke-static {v1, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    if-nez p1, :cond_c

    .line 109
    .line 110
    return v2

    .line 111
    :cond_c
    return v0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->a:Lz0/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/f;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:Lz0/G;

    .line 11
    .line 12
    invoke-virtual {v2}, Lz0/G;->hashCode()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->c:LE0/e;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v2

    .line 25
    mul-int/2addr v0, v1

    .line 26
    const/4 v2, 0x0

    .line 27
    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->d:Lkotlin/jvm/functions/Function1;

    .line 28
    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move v3, v2

    .line 37
    :goto_0
    add-int/2addr v0, v3

    .line 38
    mul-int/2addr v0, v1

    .line 39
    iget v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->e:I

    .line 40
    .line 41
    invoke-static {v3, v0, v1}, Lm/g;->a(III)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iget-boolean v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->f:Z

    .line 46
    .line 47
    invoke-static {v0, v1, v3}, LA/m;->c(IIZ)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iget v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->g:I

    .line 52
    .line 53
    add-int/2addr v0, v3

    .line 54
    mul-int/2addr v0, v1

    .line 55
    iget v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->h:I

    .line 56
    .line 57
    add-int/2addr v0, v3

    .line 58
    const v3, 0xe1781

    .line 59
    .line 60
    .line 61
    mul-int/2addr v0, v3

    .line 62
    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->i:LA/Z;

    .line 63
    .line 64
    if-eqz v3, :cond_1

    .line 65
    .line 66
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    :cond_1
    add-int/2addr v0, v2

    .line 71
    mul-int/2addr v0, v1

    .line 72
    return v0
.end method

.method public final k()LS/p;
    .locals 3

    .line 1
    new-instance v0, Lz/h;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->a:Lz0/f;

    .line 4
    .line 5
    invoke-direct {v0}, LS/p;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object v1, v0, Lz/h;->q:Lz0/f;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:Lz0/G;

    .line 11
    .line 12
    iput-object v1, v0, Lz/h;->r:Lz0/G;

    .line 13
    .line 14
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->c:LE0/e;

    .line 15
    .line 16
    iput-object v1, v0, Lz/h;->s:LE0/e;

    .line 17
    .line 18
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->d:Lkotlin/jvm/functions/Function1;

    .line 19
    .line 20
    iput-object v1, v0, Lz/h;->t:Lkotlin/jvm/functions/Function1;

    .line 21
    .line 22
    iget v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->e:I

    .line 23
    .line 24
    iput v1, v0, Lz/h;->u:I

    .line 25
    .line 26
    iget-boolean v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->f:Z

    .line 27
    .line 28
    iput-boolean v1, v0, Lz/h;->v:Z

    .line 29
    .line 30
    iget v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->g:I

    .line 31
    .line 32
    iput v1, v0, Lz/h;->w:I

    .line 33
    .line 34
    iget v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->h:I

    .line 35
    .line 36
    iput v1, v0, Lz/h;->x:I

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    iput-object v1, v0, Lz/h;->y:Ljava/util/List;

    .line 40
    .line 41
    iput-object v1, v0, Lz/h;->z:Lkotlin/jvm/functions/Function1;

    .line 42
    .line 43
    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->i:LA/Z;

    .line 44
    .line 45
    iput-object v2, v0, Lz/h;->A:LA/Z;

    .line 46
    .line 47
    iput-object v1, v0, Lz/h;->B:Lkotlin/jvm/functions/Function1;

    .line 48
    .line 49
    return-object v0
.end method

.method public final l(LS/p;)V
    .locals 14

    .line 1
    check-cast p1, Lz/h;

    .line 2
    .line 3
    iget-object v0, p1, Lz/h;->A:LA/Z;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->i:LA/Z;

    .line 6
    .line 7
    invoke-static {v1, v0}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput-object v1, p1, Lz/h;->A:LA/Z;

    .line 12
    .line 13
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:Lz0/G;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x1

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p1, Lz/h;->r:Lz0/G;

    .line 20
    .line 21
    if-eq v1, v0, :cond_0

    .line 22
    .line 23
    iget-object v4, v1, Lz0/G;->a:Lz0/z;

    .line 24
    .line 25
    iget-object v0, v0, Lz0/G;->a:Lz0/z;

    .line 26
    .line 27
    invoke-virtual {v4, v0}, Lz0/z;->b(Lz0/z;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    :goto_0
    move v0, v2

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v0, v3

    .line 40
    :goto_1
    iget-object v4, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->a:Lz0/f;

    .line 41
    .line 42
    iget-object v5, p1, Lz/h;->q:Lz0/f;

    .line 43
    .line 44
    iget-object v5, v5, Lz0/f;->a:Ljava/lang/String;

    .line 45
    .line 46
    iget-object v6, v4, Lz0/f;->a:Ljava/lang/String;

    .line 47
    .line 48
    invoke-static {v5, v6}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    iget-object v6, p1, Lz/h;->q:Lz0/f;

    .line 53
    .line 54
    invoke-virtual {v6}, Lz0/f;->a()Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    invoke-virtual {v4}, Lz0/f;->a()Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v7

    .line 62
    invoke-virtual {v6, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    iget-object v7, p1, Lz/h;->q:Lz0/f;

    .line 67
    .line 68
    sget-object v8, Ls1/t;->d:Ls1/t;

    .line 69
    .line 70
    iget-object v7, v7, Lz0/f;->c:Ljava/util/List;

    .line 71
    .line 72
    if-nez v7, :cond_2

    .line 73
    .line 74
    move-object v7, v8

    .line 75
    :cond_2
    iget-object v9, v4, Lz0/f;->c:Ljava/util/List;

    .line 76
    .line 77
    if-nez v9, :cond_3

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_3
    move-object v8, v9

    .line 81
    :goto_2
    invoke-virtual {v7, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    iget-object v8, p1, Lz/h;->q:Lz0/f;

    .line 86
    .line 87
    iget-object v8, v8, Lz0/f;->d:Ljava/util/List;

    .line 88
    .line 89
    iget-object v9, v4, Lz0/f;->d:Ljava/util/List;

    .line 90
    .line 91
    invoke-static {v8, v9}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v8

    .line 95
    if-eqz v5, :cond_5

    .line 96
    .line 97
    if-eqz v6, :cond_5

    .line 98
    .line 99
    if-eqz v7, :cond_5

    .line 100
    .line 101
    if-nez v8, :cond_4

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_4
    move v6, v2

    .line 105
    goto :goto_4

    .line 106
    :cond_5
    :goto_3
    move v6, v3

    .line 107
    :goto_4
    if-eqz v6, :cond_6

    .line 108
    .line 109
    iput-object v4, p1, Lz/h;->q:Lz0/f;

    .line 110
    .line 111
    :cond_6
    const/4 v4, 0x0

    .line 112
    if-nez v5, :cond_7

    .line 113
    .line 114
    iput-object v4, p1, Lz/h;->F:Lz/f;

    .line 115
    .line 116
    :cond_7
    iget-object v5, p1, Lz/h;->r:Lz0/G;

    .line 117
    .line 118
    invoke-virtual {v5, v1}, Lz0/G;->c(Lz0/G;)Z

    .line 119
    .line 120
    .line 121
    move-result v5

    .line 122
    xor-int/2addr v5, v3

    .line 123
    iput-object v1, p1, Lz/h;->r:Lz0/G;

    .line 124
    .line 125
    iget-object v1, p1, Lz/h;->y:Ljava/util/List;

    .line 126
    .line 127
    invoke-static {v1, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-nez v1, :cond_8

    .line 132
    .line 133
    iput-object v4, p1, Lz/h;->y:Ljava/util/List;

    .line 134
    .line 135
    move v5, v3

    .line 136
    :cond_8
    iget v1, p1, Lz/h;->x:I

    .line 137
    .line 138
    iget v7, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->h:I

    .line 139
    .line 140
    if-eq v1, v7, :cond_9

    .line 141
    .line 142
    iput v7, p1, Lz/h;->x:I

    .line 143
    .line 144
    move v5, v3

    .line 145
    :cond_9
    iget v1, p1, Lz/h;->w:I

    .line 146
    .line 147
    iget v7, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->g:I

    .line 148
    .line 149
    if-eq v1, v7, :cond_a

    .line 150
    .line 151
    iput v7, p1, Lz/h;->w:I

    .line 152
    .line 153
    move v5, v3

    .line 154
    :cond_a
    iget-boolean v1, p1, Lz/h;->v:Z

    .line 155
    .line 156
    iget-boolean v7, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->f:Z

    .line 157
    .line 158
    if-eq v1, v7, :cond_b

    .line 159
    .line 160
    iput-boolean v7, p1, Lz/h;->v:Z

    .line 161
    .line 162
    move v5, v3

    .line 163
    :cond_b
    iget-object v1, p1, Lz/h;->s:LE0/e;

    .line 164
    .line 165
    iget-object v7, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->c:LE0/e;

    .line 166
    .line 167
    invoke-static {v1, v7}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    if-nez v1, :cond_c

    .line 172
    .line 173
    iput-object v7, p1, Lz/h;->s:LE0/e;

    .line 174
    .line 175
    move v5, v3

    .line 176
    :cond_c
    iget v1, p1, Lz/h;->u:I

    .line 177
    .line 178
    iget v7, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->e:I

    .line 179
    .line 180
    invoke-static {v1, v7}, Li0/c;->p(II)Z

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    if-nez v1, :cond_d

    .line 185
    .line 186
    iput v7, p1, Lz/h;->u:I

    .line 187
    .line 188
    move v5, v3

    .line 189
    :cond_d
    iget-object v1, p1, Lz/h;->t:Lkotlin/jvm/functions/Function1;

    .line 190
    .line 191
    iget-object v7, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->d:Lkotlin/jvm/functions/Function1;

    .line 192
    .line 193
    if-eq v1, v7, :cond_e

    .line 194
    .line 195
    iput-object v7, p1, Lz/h;->t:Lkotlin/jvm/functions/Function1;

    .line 196
    .line 197
    move v2, v3

    .line 198
    :cond_e
    iget-object v1, p1, Lz/h;->z:Lkotlin/jvm/functions/Function1;

    .line 199
    .line 200
    if-eqz v1, :cond_f

    .line 201
    .line 202
    iput-object v4, p1, Lz/h;->z:Lkotlin/jvm/functions/Function1;

    .line 203
    .line 204
    move v2, v3

    .line 205
    :cond_f
    invoke-static {v4, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    if-nez v1, :cond_10

    .line 210
    .line 211
    move v2, v3

    .line 212
    :cond_10
    iget-object v1, p1, Lz/h;->B:Lkotlin/jvm/functions/Function1;

    .line 213
    .line 214
    if-eqz v1, :cond_11

    .line 215
    .line 216
    iput-object v4, p1, Lz/h;->B:Lkotlin/jvm/functions/Function1;

    .line 217
    .line 218
    goto :goto_5

    .line 219
    :cond_11
    move v3, v2

    .line 220
    :goto_5
    if-nez v6, :cond_12

    .line 221
    .line 222
    if-nez v5, :cond_12

    .line 223
    .line 224
    if-eqz v3, :cond_13

    .line 225
    .line 226
    :cond_12
    invoke-virtual {p1}, Lz/h;->w0()Lz/d;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    iget-object v2, p1, Lz/h;->q:Lz0/f;

    .line 231
    .line 232
    iget-object v7, p1, Lz/h;->r:Lz0/G;

    .line 233
    .line 234
    iget-object v8, p1, Lz/h;->s:LE0/e;

    .line 235
    .line 236
    iget v9, p1, Lz/h;->u:I

    .line 237
    .line 238
    iget-boolean v10, p1, Lz/h;->v:Z

    .line 239
    .line 240
    iget v11, p1, Lz/h;->w:I

    .line 241
    .line 242
    iget v12, p1, Lz/h;->x:I

    .line 243
    .line 244
    iget-object v13, p1, Lz/h;->y:Ljava/util/List;

    .line 245
    .line 246
    iput-object v2, v1, Lz/d;->a:Lz0/f;

    .line 247
    .line 248
    iput-object v7, v1, Lz/d;->b:Lz0/G;

    .line 249
    .line 250
    iput-object v8, v1, Lz/d;->c:LE0/e;

    .line 251
    .line 252
    iput v9, v1, Lz/d;->d:I

    .line 253
    .line 254
    iput-boolean v10, v1, Lz/d;->e:Z

    .line 255
    .line 256
    iput v11, v1, Lz/d;->f:I

    .line 257
    .line 258
    iput v12, v1, Lz/d;->g:I

    .line 259
    .line 260
    iput-object v13, v1, Lz/d;->h:Ljava/util/List;

    .line 261
    .line 262
    iput-object v4, v1, Lz/d;->l:LA0/t;

    .line 263
    .line 264
    iput-object v4, v1, Lz/d;->n:Lz0/D;

    .line 265
    .line 266
    const/4 v2, -0x1

    .line 267
    iput v2, v1, Lz/d;->p:I

    .line 268
    .line 269
    iput v2, v1, Lz/d;->o:I

    .line 270
    .line 271
    :cond_13
    iget-boolean v1, p1, LS/p;->p:Z

    .line 272
    .line 273
    if-nez v1, :cond_14

    .line 274
    .line 275
    goto :goto_6

    .line 276
    :cond_14
    if-nez v6, :cond_15

    .line 277
    .line 278
    if-eqz v0, :cond_16

    .line 279
    .line 280
    iget-object v1, p1, Lz/h;->E:Lz/g;

    .line 281
    .line 282
    if-eqz v1, :cond_16

    .line 283
    .line 284
    :cond_15
    invoke-static {p1}, Lq0/f;->o(Lq0/m0;)V

    .line 285
    .line 286
    .line 287
    :cond_16
    if-nez v6, :cond_17

    .line 288
    .line 289
    if-nez v5, :cond_17

    .line 290
    .line 291
    if-eqz v3, :cond_18

    .line 292
    .line 293
    :cond_17
    invoke-static {p1}, Lq0/f;->n(Lq0/w;)V

    .line 294
    .line 295
    .line 296
    invoke-static {p1}, Lq0/f;->m(Lq0/o;)V

    .line 297
    .line 298
    .line 299
    :cond_18
    if-eqz v0, :cond_19

    .line 300
    .line 301
    invoke-static {p1}, Lq0/f;->m(Lq0/o;)V

    .line 302
    .line 303
    .line 304
    :cond_19
    :goto_6
    return-void
.end method
