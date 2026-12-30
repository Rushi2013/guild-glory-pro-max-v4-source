.class final Landroidx/compose/foundation/gestures/ScrollableElement;
.super Lq0/S;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lq0/S;"
    }
.end annotation


# instance fields
.field public final a:Lp/m0;

.field public final b:Lp/N;

.field public final c:Ln/c0;

.field public final d:Z

.field public final e:Z

.field public final f:Lp/m;

.field public final g:Lq/i;

.field public final h:Lp/d;


# direct methods
.method public constructor <init>(Ln/c0;Lp/d;Lp/m;Lp/N;Lp/m0;Lq/i;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p5, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->a:Lp/m0;

    .line 5
    .line 6
    iput-object p4, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->b:Lp/N;

    .line 7
    .line 8
    iput-object p1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->c:Ln/c0;

    .line 9
    .line 10
    iput-boolean p7, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->d:Z

    .line 11
    .line 12
    iput-boolean p8, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->e:Z

    .line 13
    .line 14
    iput-object p3, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->f:Lp/m;

    .line 15
    .line 16
    iput-object p6, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->g:Lq/i;

    .line 17
    .line 18
    iput-object p2, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->h:Lp/d;

    .line 19
    .line 20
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
    instance-of v1, p1, Landroidx/compose/foundation/gestures/ScrollableElement;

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
    check-cast p1, Landroidx/compose/foundation/gestures/ScrollableElement;

    .line 12
    .line 13
    iget-object v1, p1, Landroidx/compose/foundation/gestures/ScrollableElement;->a:Lp/m0;

    .line 14
    .line 15
    iget-object v3, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->a:Lp/m0;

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
    iget-object v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->b:Lp/N;

    .line 25
    .line 26
    iget-object v3, p1, Landroidx/compose/foundation/gestures/ScrollableElement;->b:Lp/N;

    .line 27
    .line 28
    if-eq v1, v3, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->c:Ln/c0;

    .line 32
    .line 33
    iget-object v3, p1, Landroidx/compose/foundation/gestures/ScrollableElement;->c:Ln/c0;

    .line 34
    .line 35
    invoke-static {v1, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_4

    .line 40
    .line 41
    return v2

    .line 42
    :cond_4
    iget-boolean v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->d:Z

    .line 43
    .line 44
    iget-boolean v3, p1, Landroidx/compose/foundation/gestures/ScrollableElement;->d:Z

    .line 45
    .line 46
    if-eq v1, v3, :cond_5

    .line 47
    .line 48
    return v2

    .line 49
    :cond_5
    iget-boolean v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->e:Z

    .line 50
    .line 51
    iget-boolean v3, p1, Landroidx/compose/foundation/gestures/ScrollableElement;->e:Z

    .line 52
    .line 53
    if-eq v1, v3, :cond_6

    .line 54
    .line 55
    return v2

    .line 56
    :cond_6
    iget-object v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->f:Lp/m;

    .line 57
    .line 58
    iget-object v3, p1, Landroidx/compose/foundation/gestures/ScrollableElement;->f:Lp/m;

    .line 59
    .line 60
    invoke-static {v1, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-nez v1, :cond_7

    .line 65
    .line 66
    return v2

    .line 67
    :cond_7
    iget-object v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->g:Lq/i;

    .line 68
    .line 69
    iget-object v3, p1, Landroidx/compose/foundation/gestures/ScrollableElement;->g:Lq/i;

    .line 70
    .line 71
    invoke-static {v1, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-nez v1, :cond_8

    .line 76
    .line 77
    return v2

    .line 78
    :cond_8
    iget-object v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->h:Lp/d;

    .line 79
    .line 80
    iget-object p1, p1, Landroidx/compose/foundation/gestures/ScrollableElement;->h:Lp/d;

    .line 81
    .line 82
    invoke-static {v1, p1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-nez p1, :cond_9

    .line 87
    .line 88
    return v2

    .line 89
    :cond_9
    return v0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->a:Lp/m0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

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
    iget-object v2, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->b:Lp/N;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    const/4 v0, 0x0

    .line 19
    iget-object v3, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->c:Ln/c0;

    .line 20
    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v3, v0

    .line 29
    :goto_0
    add-int/2addr v2, v3

    .line 30
    mul-int/2addr v2, v1

    .line 31
    iget-boolean v3, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->d:Z

    .line 32
    .line 33
    invoke-static {v2, v1, v3}, LA/m;->c(IIZ)I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    iget-boolean v3, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->e:Z

    .line 38
    .line 39
    invoke-static {v2, v1, v3}, LA/m;->c(IIZ)I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    iget-object v3, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->f:Lp/m;

    .line 44
    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    move v3, v0

    .line 53
    :goto_1
    add-int/2addr v2, v3

    .line 54
    mul-int/2addr v2, v1

    .line 55
    iget-object v3, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->g:Lq/i;

    .line 56
    .line 57
    if-eqz v3, :cond_2

    .line 58
    .line 59
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    goto :goto_2

    .line 64
    :cond_2
    move v3, v0

    .line 65
    :goto_2
    add-int/2addr v2, v3

    .line 66
    mul-int/2addr v2, v1

    .line 67
    iget-object v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->h:Lp/d;

    .line 68
    .line 69
    if-eqz v1, :cond_3

    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    :cond_3
    add-int/2addr v2, v0

    .line 76
    return v2
.end method

.method public final k()LS/p;
    .locals 10

    .line 1
    new-instance v9, Lp/l0;

    .line 2
    .line 3
    iget-object v6, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->g:Lq/i;

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->h:Lp/d;

    .line 6
    .line 7
    iget-object v5, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->a:Lp/m0;

    .line 8
    .line 9
    iget-object v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->c:Ln/c0;

    .line 10
    .line 11
    iget-object v3, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->f:Lp/m;

    .line 12
    .line 13
    iget-object v4, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->b:Lp/N;

    .line 14
    .line 15
    iget-boolean v7, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->d:Z

    .line 16
    .line 17
    iget-boolean v8, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->e:Z

    .line 18
    .line 19
    move-object v0, v9

    .line 20
    invoke-direct/range {v0 .. v8}, Lp/l0;-><init>(Ln/c0;Lp/d;Lp/m;Lp/N;Lp/m0;Lq/i;ZZ)V

    .line 21
    .line 22
    .line 23
    return-object v9
.end method

.method public final l(LS/p;)V
    .locals 11

    .line 1
    check-cast p1, Lp/l0;

    .line 2
    .line 3
    iget-boolean v0, p1, Lp/l0;->u:Z

    .line 4
    .line 5
    iget-boolean v1, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->d:Z

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p1, Lp/l0;->G:Lp/c0;

    .line 12
    .line 13
    iput-boolean v1, v0, Lp/c0;->b:Z

    .line 14
    .line 15
    iget-object v0, p1, Lp/l0;->D:Lp/V;

    .line 16
    .line 17
    iput-boolean v1, v0, Lp/V;->q:Z

    .line 18
    .line 19
    move v0, v2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v0, v3

    .line 22
    :goto_0
    iget-object v4, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->f:Lp/m;

    .line 23
    .line 24
    if-nez v4, :cond_1

    .line 25
    .line 26
    iget-object v5, p1, Lp/l0;->E:Lp/m;

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-object v5, v4

    .line 30
    :goto_1
    iget-object v6, p1, Lp/l0;->F:Lp/u0;

    .line 31
    .line 32
    iget-object v7, v6, Lp/u0;->a:Lp/m0;

    .line 33
    .line 34
    iget-object v8, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->a:Lp/m0;

    .line 35
    .line 36
    invoke-static {v7, v8}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v7

    .line 40
    if-nez v7, :cond_2

    .line 41
    .line 42
    iput-object v8, v6, Lp/u0;->a:Lp/m0;

    .line 43
    .line 44
    move v3, v2

    .line 45
    :cond_2
    iget-object v7, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->c:Ln/c0;

    .line 46
    .line 47
    iput-object v7, v6, Lp/u0;->b:Ln/c0;

    .line 48
    .line 49
    iget-object v8, v6, Lp/u0;->d:Lp/N;

    .line 50
    .line 51
    iget-object v9, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->b:Lp/N;

    .line 52
    .line 53
    if-eq v8, v9, :cond_3

    .line 54
    .line 55
    iput-object v9, v6, Lp/u0;->d:Lp/N;

    .line 56
    .line 57
    move v3, v2

    .line 58
    :cond_3
    iget-boolean v8, v6, Lp/u0;->e:Z

    .line 59
    .line 60
    iget-boolean v10, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->e:Z

    .line 61
    .line 62
    if-eq v8, v10, :cond_4

    .line 63
    .line 64
    iput-boolean v10, v6, Lp/u0;->e:Z

    .line 65
    .line 66
    move v3, v2

    .line 67
    :cond_4
    iput-object v5, v6, Lp/u0;->c:Lp/m;

    .line 68
    .line 69
    iget-object v5, p1, Lp/l0;->C:LF0/n;

    .line 70
    .line 71
    iput-object v5, v6, Lp/u0;->f:LF0/n;

    .line 72
    .line 73
    iget-object v5, p1, Lp/l0;->H:Lp/k;

    .line 74
    .line 75
    iput-object v9, v5, Lp/k;->q:Lp/N;

    .line 76
    .line 77
    iput-boolean v10, v5, Lp/k;->s:Z

    .line 78
    .line 79
    iget-object v8, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->h:Lp/d;

    .line 80
    .line 81
    iput-object v8, v5, Lp/k;->t:Lp/d;

    .line 82
    .line 83
    iput-object v7, p1, Lp/l0;->A:Ln/c0;

    .line 84
    .line 85
    iput-object v4, p1, Lp/l0;->B:Lp/m;

    .line 86
    .line 87
    sget-object v4, Lp/e;->g:Lp/e;

    .line 88
    .line 89
    iget-object v5, v6, Lp/u0;->d:Lp/N;

    .line 90
    .line 91
    sget-object v6, Lp/N;->d:Lp/N;

    .line 92
    .line 93
    if-ne v5, v6, :cond_5

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_5
    sget-object v6, Lp/N;->e:Lp/N;

    .line 97
    .line 98
    :goto_2
    iput-object v4, p1, Lp/l0;->t:Lp/e;

    .line 99
    .line 100
    iget-boolean v4, p1, Lp/l0;->u:Z

    .line 101
    .line 102
    const/4 v5, 0x0

    .line 103
    if-eq v4, v1, :cond_8

    .line 104
    .line 105
    iput-boolean v1, p1, Lp/l0;->u:Z

    .line 106
    .line 107
    if-nez v1, :cond_7

    .line 108
    .line 109
    invoke-virtual {p1}, Lp/l0;->C0()V

    .line 110
    .line 111
    .line 112
    iget-object v1, p1, Lp/l0;->z:Lk0/C;

    .line 113
    .line 114
    if-eqz v1, :cond_6

    .line 115
    .line 116
    invoke-virtual {p1, v1}, Lq0/m;->x0(Lq0/l;)V

    .line 117
    .line 118
    .line 119
    :cond_6
    iput-object v5, p1, Lp/l0;->z:Lk0/C;

    .line 120
    .line 121
    :cond_7
    move v3, v2

    .line 122
    :cond_8
    iget-object v1, p1, Lp/l0;->v:Lq/i;

    .line 123
    .line 124
    iget-object v4, p0, Landroidx/compose/foundation/gestures/ScrollableElement;->g:Lq/i;

    .line 125
    .line 126
    invoke-static {v1, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    if-nez v1, :cond_9

    .line 131
    .line 132
    invoke-virtual {p1}, Lp/l0;->C0()V

    .line 133
    .line 134
    .line 135
    iput-object v4, p1, Lp/l0;->v:Lq/i;

    .line 136
    .line 137
    :cond_9
    iget-object v1, p1, Lp/l0;->s:Lp/N;

    .line 138
    .line 139
    if-eq v1, v6, :cond_a

    .line 140
    .line 141
    iput-object v6, p1, Lp/l0;->s:Lp/N;

    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_a
    move v2, v3

    .line 145
    :goto_3
    if-eqz v2, :cond_b

    .line 146
    .line 147
    iget-object v1, p1, Lp/l0;->z:Lk0/C;

    .line 148
    .line 149
    if-eqz v1, :cond_b

    .line 150
    .line 151
    invoke-virtual {v1}, Lk0/C;->y0()V

    .line 152
    .line 153
    .line 154
    :cond_b
    if-eqz v0, :cond_c

    .line 155
    .line 156
    iput-object v5, p1, Lp/l0;->J:LD/z;

    .line 157
    .line 158
    iput-object v5, p1, Lp/l0;->K:Lp/k0;

    .line 159
    .line 160
    invoke-static {p1}, Lq0/f;->o(Lq0/m0;)V

    .line 161
    .line 162
    .line 163
    :cond_c
    return-void
.end method
