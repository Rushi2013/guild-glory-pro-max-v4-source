.class public final Lm/d0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG/S0;


# instance fields
.field public final d:Ly/s;

.field public final e:LG/j0;

.field public final f:LG/j0;

.field public final g:LG/j0;

.field public final h:LG/j0;

.field public final i:LG/f0;

.field public j:Z

.field public final k:LG/j0;

.field public l:Lm/o;

.field public final m:LG/h0;

.field public n:Z

.field public final o:Lm/Q;

.field public final synthetic p:Lm/h0;


# direct methods
.method public constructor <init>(Lm/h0;Ljava/lang/Object;Lm/o;Ly/s;)V
    .locals 10

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm/d0;->p:Lm/h0;

    .line 5
    .line 6
    iput-object p4, p0, Lm/d0;->d:Ly/s;

    .line 7
    .line 8
    sget-object p1, LG/W;->i:LG/W;

    .line 9
    .line 10
    invoke-static {p2, p1}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lm/d0;->e:LG/j0;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x7

    .line 19
    invoke-static {v1, v2, v3}, Lm/e;->k(FLjava/lang/Object;I)Lm/Q;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-static {v3, p1}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    iput-object v3, p0, Lm/d0;->f:LG/j0;

    .line 28
    .line 29
    new-instance v3, Lm/Y;

    .line 30
    .line 31
    invoke-virtual {p0}, Lm/d0;->b()Lm/y;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v8

    .line 39
    move-object v4, v3

    .line 40
    move-object v6, p4

    .line 41
    move-object v7, p2

    .line 42
    move-object v9, p3

    .line 43
    invoke-direct/range {v4 .. v9}, Lm/Y;-><init>(Lm/i;Ly/s;Ljava/lang/Object;Ljava/lang/Object;Lm/o;)V

    .line 44
    .line 45
    .line 46
    invoke-static {v3, p1}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, Lm/d0;->g:LG/j0;

    .line 51
    .line 52
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 53
    .line 54
    invoke-static {v0, p1}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, p0, Lm/d0;->h:LG/j0;

    .line 59
    .line 60
    const/high16 v0, -0x40800000    # -1.0f

    .line 61
    .line 62
    invoke-static {v0}, LG/d;->H(F)LG/f0;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iput-object v0, p0, Lm/d0;->i:LG/f0;

    .line 67
    .line 68
    invoke-static {p2, p1}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iput-object p1, p0, Lm/d0;->k:LG/j0;

    .line 73
    .line 74
    iput-object p3, p0, Lm/d0;->l:Lm/o;

    .line 75
    .line 76
    invoke-virtual {p0}, Lm/d0;->a()Lm/Y;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Lm/Y;->c()J

    .line 81
    .line 82
    .line 83
    move-result-wide v3

    .line 84
    sget p1, LG/b;->b:I

    .line 85
    .line 86
    new-instance p1, LG/h0;

    .line 87
    .line 88
    invoke-direct {p1, v3, v4}, LG/h0;-><init>(J)V

    .line 89
    .line 90
    .line 91
    iput-object p1, p0, Lm/d0;->m:LG/h0;

    .line 92
    .line 93
    sget-object p1, Lm/v0;->a:Ljava/lang/Object;

    .line 94
    .line 95
    invoke-interface {p1, p4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    check-cast p1, Ljava/lang/Float;

    .line 100
    .line 101
    if-eqz p1, :cond_1

    .line 102
    .line 103
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    iget-object p3, p4, Ly/s;->e:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast p3, Lkotlin/jvm/functions/Function1;

    .line 110
    .line 111
    invoke-interface {p3, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    check-cast p2, Lm/o;

    .line 116
    .line 117
    invoke-virtual {p2}, Lm/o;->b()I

    .line 118
    .line 119
    .line 120
    move-result p3

    .line 121
    const/4 p4, 0x0

    .line 122
    :goto_0
    if-ge p4, p3, :cond_0

    .line 123
    .line 124
    invoke-virtual {p2, p1, p4}, Lm/o;->e(FI)V

    .line 125
    .line 126
    .line 127
    add-int/lit8 p4, p4, 0x1

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_0
    iget-object p1, p0, Lm/d0;->d:Ly/s;

    .line 131
    .line 132
    iget-object p1, p1, Ly/s;->f:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 135
    .line 136
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    :cond_1
    const/4 p1, 0x3

    .line 141
    invoke-static {v1, v2, p1}, Lm/e;->k(FLjava/lang/Object;I)Lm/Q;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    iput-object p1, p0, Lm/d0;->o:Lm/Q;

    .line 146
    .line 147
    return-void
.end method


# virtual methods
.method public final a()Lm/Y;
    .locals 1

    .line 1
    iget-object v0, p0, Lm/d0;->g:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm/Y;

    .line 8
    .line 9
    return-object v0
.end method

.method public final b()Lm/y;
    .locals 1

    .line 1
    iget-object v0, p0, Lm/d0;->f:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm/y;

    .line 8
    .line 9
    return-object v0
.end method

.method public final c()V
    .locals 4

    .line 1
    iget-object v0, p0, Lm/d0;->i:LG/f0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/f0;->g()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/high16 v1, -0x40800000    # -1.0f

    .line 8
    .line 9
    cmpg-float v0, v0, v1

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lm/d0;->n:Z

    .line 15
    .line 16
    invoke-virtual {p0}, Lm/d0;->a()Lm/Y;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v0, v0, Lm/Y;->c:Ljava/lang/Object;

    .line 21
    .line 22
    invoke-virtual {p0}, Lm/d0;->a()Lm/Y;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iget-object v1, v1, Lm/Y;->d:Ljava/lang/Object;

    .line 27
    .line 28
    invoke-static {v0, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iget-object v1, p0, Lm/d0;->k:LG/j0;

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    invoke-virtual {p0}, Lm/d0;->a()Lm/Y;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget-object v0, v0, Lm/Y;->c:Ljava/lang/Object;

    .line 41
    .line 42
    invoke-virtual {v1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-virtual {p0}, Lm/d0;->a()Lm/Y;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const-wide/16 v2, 0x0

    .line 51
    .line 52
    invoke-virtual {v0, v2, v3}, Lm/Y;->b(J)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lm/d0;->a()Lm/Y;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0, v2, v3}, Lm/Y;->g(J)Lm/o;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iput-object v0, p0, Lm/d0;->l:Lm/o;

    .line 68
    .line 69
    :cond_1
    :goto_0
    return-void
.end method

.method public final e(Ljava/lang/Object;Z)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lm/d0;->e:LG/j0;

    .line 4
    .line 5
    invoke-virtual {v1}, LG/j0;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-static {v3, v2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    iget-object v3, v0, Lm/d0;->m:LG/h0;

    .line 15
    .line 16
    iget-object v4, v0, Lm/d0;->g:LG/j0;

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    new-instance v1, Lm/Y;

    .line 21
    .line 22
    iget-object v2, v0, Lm/d0;->l:Lm/o;

    .line 23
    .line 24
    invoke-virtual {v2}, Lm/o;->c()Lm/o;

    .line 25
    .line 26
    .line 27
    move-result-object v10

    .line 28
    iget-object v6, v0, Lm/d0;->o:Lm/Q;

    .line 29
    .line 30
    iget-object v7, v0, Lm/d0;->d:Ly/s;

    .line 31
    .line 32
    move-object v5, v1

    .line 33
    move-object/from16 v8, p1

    .line 34
    .line 35
    move-object/from16 v9, p1

    .line 36
    .line 37
    invoke-direct/range {v5 .. v10}, Lm/Y;-><init>(Lm/i;Ly/s;Ljava/lang/Object;Ljava/lang/Object;Lm/o;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v4, v1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    iput-boolean v1, v0, Lm/d0;->j:Z

    .line 45
    .line 46
    invoke-virtual/range {p0 .. p0}, Lm/d0;->a()Lm/Y;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, Lm/Y;->c()J

    .line 51
    .line 52
    .line 53
    move-result-wide v1

    .line 54
    invoke-virtual {v3, v1, v2}, LG/h0;->g(J)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_0
    if-eqz p2, :cond_2

    .line 59
    .line 60
    iget-boolean v2, v0, Lm/d0;->n:Z

    .line 61
    .line 62
    if-nez v2, :cond_2

    .line 63
    .line 64
    invoke-virtual/range {p0 .. p0}, Lm/d0;->b()Lm/y;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    instance-of v2, v2, Lm/Q;

    .line 69
    .line 70
    if-eqz v2, :cond_1

    .line 71
    .line 72
    invoke-virtual/range {p0 .. p0}, Lm/d0;->b()Lm/y;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    goto :goto_0

    .line 77
    :cond_1
    iget-object v2, v0, Lm/d0;->o:Lm/Q;

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    invoke-virtual/range {p0 .. p0}, Lm/d0;->b()Lm/y;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    :goto_0
    iget-object v5, v0, Lm/d0;->p:Lm/h0;

    .line 85
    .line 86
    invoke-virtual {v5}, Lm/h0;->e()J

    .line 87
    .line 88
    .line 89
    move-result-wide v6

    .line 90
    const-wide/16 v8, 0x0

    .line 91
    .line 92
    cmp-long v6, v6, v8

    .line 93
    .line 94
    if-gtz v6, :cond_3

    .line 95
    .line 96
    move-object v12, v2

    .line 97
    goto :goto_1

    .line 98
    :cond_3
    invoke-virtual {v5}, Lm/h0;->e()J

    .line 99
    .line 100
    .line 101
    move-result-wide v6

    .line 102
    new-instance v10, Lm/S;

    .line 103
    .line 104
    invoke-direct {v10, v2, v6, v7}, Lm/S;-><init>(Lm/y;J)V

    .line 105
    .line 106
    .line 107
    move-object v12, v10

    .line 108
    :goto_1
    new-instance v2, Lm/Y;

    .line 109
    .line 110
    invoke-virtual {v1}, LG/j0;->getValue()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v15

    .line 114
    iget-object v1, v0, Lm/d0;->l:Lm/o;

    .line 115
    .line 116
    iget-object v13, v0, Lm/d0;->d:Ly/s;

    .line 117
    .line 118
    move-object v11, v2

    .line 119
    move-object/from16 v14, p1

    .line 120
    .line 121
    move-object/from16 v16, v1

    .line 122
    .line 123
    invoke-direct/range {v11 .. v16}, Lm/Y;-><init>(Lm/i;Ly/s;Ljava/lang/Object;Ljava/lang/Object;Lm/o;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v4, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual/range {p0 .. p0}, Lm/d0;->a()Lm/Y;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {v1}, Lm/Y;->c()J

    .line 134
    .line 135
    .line 136
    move-result-wide v1

    .line 137
    invoke-virtual {v3, v1, v2}, LG/h0;->g(J)V

    .line 138
    .line 139
    .line 140
    const/4 v1, 0x0

    .line 141
    iput-boolean v1, v0, Lm/d0;->j:Z

    .line 142
    .line 143
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 144
    .line 145
    iget-object v3, v5, Lm/h0;->h:LG/j0;

    .line 146
    .line 147
    invoke-virtual {v3, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v5}, Lm/h0;->g()Z

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    if-eqz v2, :cond_5

    .line 155
    .line 156
    iget-object v2, v5, Lm/h0;->i:LQ/s;

    .line 157
    .line 158
    invoke-virtual {v2}, LQ/s;->size()I

    .line 159
    .line 160
    .line 161
    move-result v4

    .line 162
    :goto_2
    if-ge v1, v4, :cond_4

    .line 163
    .line 164
    invoke-virtual {v2, v1}, LQ/s;->get(I)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    check-cast v5, Lm/d0;

    .line 169
    .line 170
    iget-object v6, v5, Lm/d0;->m:LG/h0;

    .line 171
    .line 172
    iget-object v7, v6, LG/h0;->e:LG/K0;

    .line 173
    .line 174
    invoke-static {v7, v6}, LQ/p;->t(LQ/z;LQ/x;)LQ/z;

    .line 175
    .line 176
    .line 177
    move-result-object v6

    .line 178
    check-cast v6, LG/K0;

    .line 179
    .line 180
    iget-wide v6, v6, LG/K0;->c:J

    .line 181
    .line 182
    invoke-static {v8, v9, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 183
    .line 184
    .line 185
    move-result-wide v8

    .line 186
    invoke-virtual {v5}, Lm/d0;->c()V

    .line 187
    .line 188
    .line 189
    add-int/lit8 v1, v1, 0x1

    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_4
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 193
    .line 194
    invoke-virtual {v3, v1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    :cond_5
    return-void
.end method

.method public final f(Ljava/lang/Object;Ljava/lang/Object;Lm/y;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lm/d0;->e:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lm/d0;->f:LG/j0;

    .line 7
    .line 8
    invoke-virtual {v0, p3}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lm/d0;->a()Lm/Y;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    iget-object p3, p3, Lm/Y;->d:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-static {p3, p1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    if-eqz p3, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lm/d0;->a()Lm/Y;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    iget-object p3, p3, Lm/Y;->c:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-static {p3, p2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-eqz p2, :cond_0

    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    const/4 p2, 0x0

    .line 37
    invoke-virtual {p0, p1, p2}, Lm/d0;->e(Ljava/lang/Object;Z)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final g(Ljava/lang/Object;Lm/y;)V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lm/d0;->j:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-static {p1, v0}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lm/d0;->e:LG/j0;

    .line 14
    .line 15
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v1, p1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iget-object v2, p0, Lm/d0;->i:LG/f0;

    .line 24
    .line 25
    const/high16 v3, -0x40800000    # -1.0f

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    invoke-virtual {v2}, LG/f0;->g()F

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    cmpg-float v1, v1, v3

    .line 34
    .line 35
    if-nez v1, :cond_1

    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    invoke-virtual {v0, p1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lm/d0;->f:LG/j0;

    .line 42
    .line 43
    invoke-virtual {v0, p2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2}, LG/f0;->g()F

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    const/high16 v0, -0x3fc00000    # -3.0f

    .line 51
    .line 52
    cmpg-float p2, p2, v0

    .line 53
    .line 54
    iget-object v1, p0, Lm/d0;->k:LG/j0;

    .line 55
    .line 56
    if-nez p2, :cond_2

    .line 57
    .line 58
    move-object p2, p1

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    invoke-virtual {v1}, LG/j0;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    :goto_0
    iget-object v4, p0, Lm/d0;->h:LG/j0;

    .line 65
    .line 66
    invoke-virtual {v4}, LG/j0;->getValue()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    check-cast v5, Ljava/lang/Boolean;

    .line 71
    .line 72
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    const/4 v6, 0x1

    .line 77
    xor-int/2addr v5, v6

    .line 78
    invoke-virtual {p0, p2, v5}, Lm/d0;->e(Ljava/lang/Object;Z)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v2}, LG/f0;->g()F

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    cmpg-float p2, p2, v0

    .line 86
    .line 87
    const/4 v5, 0x0

    .line 88
    if-nez p2, :cond_3

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_3
    move v6, v5

    .line 92
    :goto_1
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-virtual {v4, p2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2}, LG/f0;->g()F

    .line 100
    .line 101
    .line 102
    move-result p2

    .line 103
    const/4 v4, 0x0

    .line 104
    cmpl-float p2, p2, v4

    .line 105
    .line 106
    if-ltz p2, :cond_4

    .line 107
    .line 108
    invoke-virtual {p0}, Lm/d0;->a()Lm/Y;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p1}, Lm/Y;->c()J

    .line 113
    .line 114
    .line 115
    move-result-wide p1

    .line 116
    invoke-virtual {p0}, Lm/d0;->a()Lm/Y;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    long-to-float p1, p1

    .line 121
    invoke-virtual {v2}, LG/f0;->g()F

    .line 122
    .line 123
    .line 124
    move-result p2

    .line 125
    mul-float/2addr p2, p1

    .line 126
    float-to-long p1, p2

    .line 127
    invoke-virtual {v0, p1, p2}, Lm/Y;->b(J)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {v1, p1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_4
    invoke-virtual {v2}, LG/f0;->g()F

    .line 136
    .line 137
    .line 138
    move-result p2

    .line 139
    cmpg-float p2, p2, v0

    .line 140
    .line 141
    if-nez p2, :cond_5

    .line 142
    .line 143
    invoke-virtual {v1, p1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    :cond_5
    :goto_2
    iput-boolean v5, p0, Lm/d0;->j:Z

    .line 147
    .line 148
    invoke-virtual {v2, v3}, LG/f0;->h(F)V

    .line 149
    .line 150
    .line 151
    return-void
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lm/d0;->k:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "current value: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lm/d0;->k:LG/j0;

    .line 9
    .line 10
    invoke-virtual {v1}, LG/j0;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, ", target: "

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lm/d0;->e:LG/j0;

    .line 23
    .line 24
    invoke-virtual {v1}, LG/j0;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v1, ", spec: "

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lm/d0;->b()Lm/y;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    return-object v0
.end method
