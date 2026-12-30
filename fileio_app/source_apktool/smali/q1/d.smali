.class public final Lq1/d;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public final synthetic i:Ljava/util/ArrayList;

.field public final synthetic j:Lq1/f;


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;Lq1/f;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq1/d;->i:Ljava/util/ArrayList;

    .line 2
    .line 3
    iput-object p2, p0, Lq1/d;->j:Lq1/f;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lx1/i;-><init>(ILv1/d;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 2

    .line 1
    new-instance p1, Lq1/d;

    .line 2
    .line 3
    iget-object v0, p0, Lq1/d;->i:Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object v1, p0, Lq1/d;->j:Lq1/f;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, p2}, Lq1/d;-><init>(Ljava/util/ArrayList;Lq1/f;Lv1/d;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 4
    .line 5
    iget v2, v0, Lq1/d;->h:I

    .line 6
    .line 7
    iget-object v3, v0, Lq1/d;->i:Ljava/util/ArrayList;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    iget-object v5, v0, Lq1/d;->j:Lq1/f;

    .line 11
    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    if-ne v2, v4, :cond_0

    .line 15
    .line 16
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    move-object/from16 v2, p1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v1

    .line 30
    :cond_1
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    sget-object v2, LM1/D;->b:LT1/c;

    .line 34
    .line 35
    new-instance v6, Lq1/c;

    .line 36
    .line 37
    const/4 v7, 0x0

    .line 38
    invoke-direct {v6, v3, v5, v7}, Lq1/c;-><init>(Ljava/util/ArrayList;Lq1/f;Lv1/d;)V

    .line 39
    .line 40
    .line 41
    iput v4, v0, Lq1/d;->h:I

    .line 42
    .line 43
    invoke-static {v2, v6, v0}, LM1/x;->w(Lv1/i;Lkotlin/jvm/functions/Function2;Lv1/d;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    if-ne v2, v1, :cond_2

    .line 48
    .line 49
    return-object v1

    .line 50
    :cond_2
    :goto_0
    move-object/from16 v27, v2

    .line 51
    .line 52
    check-cast v27, Ljava/lang/String;

    .line 53
    .line 54
    if-nez v27, :cond_3

    .line 55
    .line 56
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    const/16 v2, 0x28

    .line 61
    .line 62
    invoke-static {v1, v4, v2}, La/a;->u(III)I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    iget-object v2, v5, Lq1/f;->e:Landroid/content/SharedPreferences;

    .line 67
    .line 68
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const-string v4, "selected_count"

    .line 73
    .line 74
    invoke-interface {v2, v4, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v5}, Lq1/f;->h()Lq1/i;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    new-instance v3, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    const-string v4, "Imported "

    .line 92
    .line 93
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string v2, " accounts"

    .line 100
    .line 101
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v27

    .line 108
    const/16 v25, 0x0

    .line 109
    .line 110
    const/16 v26, 0x0

    .line 111
    .line 112
    const/4 v7, 0x0

    .line 113
    const/4 v8, 0x0

    .line 114
    const/4 v9, 0x0

    .line 115
    const/4 v10, 0x0

    .line 116
    const/4 v11, 0x0

    .line 117
    const/4 v12, 0x0

    .line 118
    const/4 v13, 0x0

    .line 119
    const/4 v14, 0x0

    .line 120
    const/4 v15, 0x0

    .line 121
    const/16 v16, 0x0

    .line 122
    .line 123
    const/16 v17, 0x0

    .line 124
    .line 125
    const/16 v18, 0x0

    .line 126
    .line 127
    const/16 v19, 0x0

    .line 128
    .line 129
    const/16 v21, 0x0

    .line 130
    .line 131
    const/16 v22, 0x0

    .line 132
    .line 133
    const/16 v23, 0x0

    .line 134
    .line 135
    const/16 v24, 0x0

    .line 136
    .line 137
    const v28, 0x7dfff

    .line 138
    .line 139
    .line 140
    move/from16 v20, v1

    .line 141
    .line 142
    invoke-static/range {v6 .. v28}, Lq1/i;->a(Lq1/i;ZZZZIIILjava/lang/Double;IILjava/lang/String;Ljava/lang/String;IIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)Lq1/i;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-virtual {v5, v1}, Lq1/f;->l(Lq1/i;)V

    .line 147
    .line 148
    .line 149
    iget-object v1, v5, Lq1/f;->d:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 150
    .line 151
    invoke-virtual {v1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->requestHonorRefresh()V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v5}, Lq1/f;->k()V

    .line 155
    .line 156
    .line 157
    goto :goto_1

    .line 158
    :cond_3
    invoke-virtual {v5}, Lq1/f;->h()Lq1/i;

    .line 159
    .line 160
    .line 161
    move-result-object v6

    .line 162
    const/16 v25, 0x0

    .line 163
    .line 164
    const/16 v26, 0x0

    .line 165
    .line 166
    const/4 v7, 0x0

    .line 167
    const/4 v8, 0x0

    .line 168
    const/4 v9, 0x0

    .line 169
    const/4 v10, 0x0

    .line 170
    const/4 v11, 0x0

    .line 171
    const/4 v12, 0x0

    .line 172
    const/4 v13, 0x0

    .line 173
    const/4 v14, 0x0

    .line 174
    const/4 v15, 0x0

    .line 175
    const/16 v16, 0x0

    .line 176
    .line 177
    const/16 v17, 0x0

    .line 178
    .line 179
    const/16 v18, 0x0

    .line 180
    .line 181
    const/16 v19, 0x0

    .line 182
    .line 183
    const/16 v20, 0x0

    .line 184
    .line 185
    const/16 v21, 0x0

    .line 186
    .line 187
    const/16 v22, 0x0

    .line 188
    .line 189
    const/16 v23, 0x0

    .line 190
    .line 191
    const/16 v24, 0x0

    .line 192
    .line 193
    const v28, 0x7ffff

    .line 194
    .line 195
    .line 196
    invoke-static/range {v6 .. v28}, Lq1/i;->a(Lq1/i;ZZZZIIILjava/lang/Double;IILjava/lang/String;Ljava/lang/String;IIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)Lq1/i;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    invoke-virtual {v5, v1}, Lq1/f;->l(Lq1/i;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v5}, Lq1/f;->k()V

    .line 204
    .line 205
    .line 206
    :goto_1
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 207
    .line 208
    return-object v1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM1/w;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lq1/d;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lq1/d;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lq1/d;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
