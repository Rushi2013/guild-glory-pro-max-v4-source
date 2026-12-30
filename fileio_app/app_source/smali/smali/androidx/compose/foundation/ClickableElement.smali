.class final Landroidx/compose/foundation/ClickableElement;
.super Lq0/S;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lq0/S;"
    }
.end annotation


# instance fields
.field public final a:Lq/i;

.field public final b:Ln/O;

.field public final c:Z

.field public final d:Ljava/lang/String;

.field public final e:Lx0/f;

.field public final f:Lkotlin/jvm/functions/Function0;


# direct methods
.method public constructor <init>(Lq/i;Ln/O;ZLjava/lang/String;Lx0/f;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/ClickableElement;->a:Lq/i;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/ClickableElement;->b:Ln/O;

    .line 7
    .line 8
    iput-boolean p3, p0, Landroidx/compose/foundation/ClickableElement;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/ClickableElement;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/ClickableElement;->e:Lx0/f;

    .line 13
    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/ClickableElement;->f:Lkotlin/jvm/functions/Function0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v1

    .line 9
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const-class v3, Landroidx/compose/foundation/ClickableElement;

    .line 14
    .line 15
    if-eq v3, v2, :cond_2

    .line 16
    .line 17
    return v1

    .line 18
    :cond_2
    check-cast p1, Landroidx/compose/foundation/ClickableElement;

    .line 19
    .line 20
    iget-object v2, p0, Landroidx/compose/foundation/ClickableElement;->a:Lq/i;

    .line 21
    .line 22
    iget-object v3, p1, Landroidx/compose/foundation/ClickableElement;->a:Lq/i;

    .line 23
    .line 24
    invoke-static {v2, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_3

    .line 29
    .line 30
    return v1

    .line 31
    :cond_3
    iget-object v2, p0, Landroidx/compose/foundation/ClickableElement;->b:Ln/O;

    .line 32
    .line 33
    iget-object v3, p1, Landroidx/compose/foundation/ClickableElement;->b:Ln/O;

    .line 34
    .line 35
    invoke-static {v2, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_4

    .line 40
    .line 41
    return v1

    .line 42
    :cond_4
    iget-boolean v2, p0, Landroidx/compose/foundation/ClickableElement;->c:Z

    .line 43
    .line 44
    iget-boolean v3, p1, Landroidx/compose/foundation/ClickableElement;->c:Z

    .line 45
    .line 46
    if-eq v2, v3, :cond_5

    .line 47
    .line 48
    return v1

    .line 49
    :cond_5
    iget-object v2, p0, Landroidx/compose/foundation/ClickableElement;->d:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v3, p1, Landroidx/compose/foundation/ClickableElement;->d:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {v2, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-nez v2, :cond_6

    .line 58
    .line 59
    return v1

    .line 60
    :cond_6
    iget-object v2, p0, Landroidx/compose/foundation/ClickableElement;->e:Lx0/f;

    .line 61
    .line 62
    iget-object v3, p1, Landroidx/compose/foundation/ClickableElement;->e:Lx0/f;

    .line 63
    .line 64
    invoke-static {v2, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-nez v2, :cond_7

    .line 69
    .line 70
    return v1

    .line 71
    :cond_7
    iget-object v2, p0, Landroidx/compose/foundation/ClickableElement;->f:Lkotlin/jvm/functions/Function0;

    .line 72
    .line 73
    iget-object p1, p1, Landroidx/compose/foundation/ClickableElement;->f:Lkotlin/jvm/functions/Function0;

    .line 74
    .line 75
    if-eq v2, p1, :cond_8

    .line 76
    .line 77
    return v1

    .line 78
    :cond_8
    return v0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Landroidx/compose/foundation/ClickableElement;->a:Lq/i;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v1, v0

    .line 12
    :goto_0
    const/16 v2, 0x1f

    .line 13
    .line 14
    mul-int/2addr v1, v2

    .line 15
    iget-object v3, p0, Landroidx/compose/foundation/ClickableElement;->b:Ln/O;

    .line 16
    .line 17
    if-eqz v3, :cond_1

    .line 18
    .line 19
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v3, v0

    .line 25
    :goto_1
    add-int/2addr v1, v3

    .line 26
    mul-int/2addr v1, v2

    .line 27
    iget-boolean v3, p0, Landroidx/compose/foundation/ClickableElement;->c:Z

    .line 28
    .line 29
    invoke-static {v1, v2, v3}, LA/m;->c(IIZ)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    iget-object v3, p0, Landroidx/compose/foundation/ClickableElement;->d:Ljava/lang/String;

    .line 34
    .line 35
    if-eqz v3, :cond_2

    .line 36
    .line 37
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    move v3, v0

    .line 43
    :goto_2
    add-int/2addr v1, v3

    .line 44
    mul-int/2addr v1, v2

    .line 45
    iget-object v3, p0, Landroidx/compose/foundation/ClickableElement;->e:Lx0/f;

    .line 46
    .line 47
    if-eqz v3, :cond_3

    .line 48
    .line 49
    iget v0, v3, Lx0/f;->a:I

    .line 50
    .line 51
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    :cond_3
    add-int/2addr v1, v0

    .line 56
    mul-int/2addr v1, v2

    .line 57
    iget-object v0, p0, Landroidx/compose/foundation/ClickableElement;->f:Lkotlin/jvm/functions/Function0;

    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    add-int/2addr v0, v1

    .line 64
    return v0
.end method

.method public final k()LS/p;
    .locals 8

    .line 1
    new-instance v7, Ln/s;

    .line 2
    .line 3
    iget-boolean v3, p0, Landroidx/compose/foundation/ClickableElement;->c:Z

    .line 4
    .line 5
    iget-object v4, p0, Landroidx/compose/foundation/ClickableElement;->d:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/ClickableElement;->a:Lq/i;

    .line 8
    .line 9
    iget-object v2, p0, Landroidx/compose/foundation/ClickableElement;->b:Ln/O;

    .line 10
    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/ClickableElement;->e:Lx0/f;

    .line 12
    .line 13
    iget-object v6, p0, Landroidx/compose/foundation/ClickableElement;->f:Lkotlin/jvm/functions/Function0;

    .line 14
    .line 15
    move-object v0, v7

    .line 16
    invoke-direct/range {v0 .. v6}, Ln/s;-><init>(Lq/i;Ln/O;ZLjava/lang/String;Lx0/f;Lkotlin/jvm/functions/Function0;)V

    .line 17
    .line 18
    .line 19
    return-object v7
.end method

.method public final l(LS/p;)V
    .locals 7

    .line 1
    check-cast p1, Ln/s;

    .line 2
    .line 3
    iget-object v0, p1, Ln/s;->G:Lq/i;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/ClickableElement;->a:Lq/i;

    .line 6
    .line 7
    invoke-static {v0, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x1

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Ln/s;->z0()V

    .line 16
    .line 17
    .line 18
    iput-object v1, p1, Ln/s;->G:Lq/i;

    .line 19
    .line 20
    iput-object v1, p1, Ln/s;->s:Lq/i;

    .line 21
    .line 22
    move v0, v3

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v0, v2

    .line 25
    :goto_0
    iget-object v1, p1, Ln/s;->t:Ln/O;

    .line 26
    .line 27
    iget-object v4, p0, Landroidx/compose/foundation/ClickableElement;->b:Ln/O;

    .line 28
    .line 29
    invoke-static {v1, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_1

    .line 34
    .line 35
    iput-object v4, p1, Ln/s;->t:Ln/O;

    .line 36
    .line 37
    move v0, v3

    .line 38
    :cond_1
    iget-boolean v1, p1, Ln/s;->w:Z

    .line 39
    .line 40
    iget-boolean v4, p0, Landroidx/compose/foundation/ClickableElement;->c:Z

    .line 41
    .line 42
    iget-object v5, p1, Ln/s;->z:Ln/E;

    .line 43
    .line 44
    if-eq v1, v4, :cond_3

    .line 45
    .line 46
    iget-object v1, p1, Ln/s;->y:Ln/A;

    .line 47
    .line 48
    if-eqz v4, :cond_2

    .line 49
    .line 50
    invoke-virtual {p1, v1}, Lq0/m;->w0(Lq0/l;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v5}, Lq0/m;->w0(Lq0/l;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    invoke-virtual {p1, v1}, Lq0/m;->x0(Lq0/l;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v5}, Lq0/m;->x0(Lq0/l;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1}, Ln/s;->z0()V

    .line 64
    .line 65
    .line 66
    :goto_1
    invoke-static {p1}, Lq0/f;->o(Lq0/m0;)V

    .line 67
    .line 68
    .line 69
    iput-boolean v4, p1, Ln/s;->w:Z

    .line 70
    .line 71
    :cond_3
    iget-object v1, p1, Ln/s;->u:Ljava/lang/String;

    .line 72
    .line 73
    iget-object v4, p0, Landroidx/compose/foundation/ClickableElement;->d:Ljava/lang/String;

    .line 74
    .line 75
    invoke-static {v1, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-nez v1, :cond_4

    .line 80
    .line 81
    iput-object v4, p1, Ln/s;->u:Ljava/lang/String;

    .line 82
    .line 83
    invoke-static {p1}, Lq0/f;->o(Lq0/m0;)V

    .line 84
    .line 85
    .line 86
    :cond_4
    iget-object v1, p1, Ln/s;->v:Lx0/f;

    .line 87
    .line 88
    iget-object v4, p0, Landroidx/compose/foundation/ClickableElement;->e:Lx0/f;

    .line 89
    .line 90
    invoke-static {v1, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-nez v1, :cond_5

    .line 95
    .line 96
    iput-object v4, p1, Ln/s;->v:Lx0/f;

    .line 97
    .line 98
    invoke-static {p1}, Lq0/f;->o(Lq0/m0;)V

    .line 99
    .line 100
    .line 101
    :cond_5
    iget-object v1, p0, Landroidx/compose/foundation/ClickableElement;->f:Lkotlin/jvm/functions/Function0;

    .line 102
    .line 103
    iput-object v1, p1, Ln/s;->x:Lkotlin/jvm/functions/Function0;

    .line 104
    .line 105
    iget-boolean v1, p1, Ln/s;->H:Z

    .line 106
    .line 107
    iget-object v4, p1, Ln/s;->G:Lq/i;

    .line 108
    .line 109
    if-nez v4, :cond_6

    .line 110
    .line 111
    iget-object v6, p1, Ln/s;->t:Ln/O;

    .line 112
    .line 113
    if-eqz v6, :cond_6

    .line 114
    .line 115
    move v6, v3

    .line 116
    goto :goto_2

    .line 117
    :cond_6
    move v6, v2

    .line 118
    :goto_2
    if-eq v1, v6, :cond_8

    .line 119
    .line 120
    if-nez v4, :cond_7

    .line 121
    .line 122
    iget-object v1, p1, Ln/s;->t:Ln/O;

    .line 123
    .line 124
    if-eqz v1, :cond_7

    .line 125
    .line 126
    move v2, v3

    .line 127
    :cond_7
    iput-boolean v2, p1, Ln/s;->H:Z

    .line 128
    .line 129
    if-nez v2, :cond_8

    .line 130
    .line 131
    iget-object v1, p1, Ln/s;->B:Lq0/l;

    .line 132
    .line 133
    if-nez v1, :cond_8

    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_8
    move v3, v0

    .line 137
    :goto_3
    if-eqz v3, :cond_b

    .line 138
    .line 139
    iget-object v0, p1, Ln/s;->B:Lq0/l;

    .line 140
    .line 141
    if-nez v0, :cond_9

    .line 142
    .line 143
    iget-boolean v1, p1, Ln/s;->H:Z

    .line 144
    .line 145
    if-nez v1, :cond_b

    .line 146
    .line 147
    :cond_9
    if-eqz v0, :cond_a

    .line 148
    .line 149
    invoke-virtual {p1, v0}, Lq0/m;->x0(Lq0/l;)V

    .line 150
    .line 151
    .line 152
    :cond_a
    const/4 v0, 0x0

    .line 153
    iput-object v0, p1, Ln/s;->B:Lq0/l;

    .line 154
    .line 155
    invoke-virtual {p1}, Ln/s;->A0()V

    .line 156
    .line 157
    .line 158
    :cond_b
    iget-object p1, p1, Ln/s;->s:Lq/i;

    .line 159
    .line 160
    invoke-virtual {v5, p1}, Ln/E;->z0(Lq/i;)V

    .line 161
    .line 162
    .line 163
    return-void
.end method
