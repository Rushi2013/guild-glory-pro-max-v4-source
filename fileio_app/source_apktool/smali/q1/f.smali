.class public final Lq1/f;
.super Landroidx/lifecycle/a;
.source "SourceFile"


# instance fields
.field public final c:Lp1/u;

.field public final d:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

.field public final e:Landroid/content/SharedPreferences;

.field public f:Z

.field public g:Z

.field public final h:LG/j0;


# direct methods
.method public constructor <init>(Landroid/app/Application;)V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v2, "app"

    .line 6
    .line 7
    invoke-static {v0, v2}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-direct/range {p0 .. p1}, Landroidx/lifecycle/a;-><init>(Landroid/app/Application;)V

    .line 11
    .line 12
    .line 13
    sget-object v2, Lp1/u;->e:LE0/a;

    .line 14
    .line 15
    monitor-enter v2

    .line 16
    :try_start_0
    sget-object v3, Lp1/u;->f:Lp1/u;

    .line 17
    .line 18
    if-nez v3, :cond_0

    .line 19
    .line 20
    new-instance v3, Lp1/u;

    .line 21
    .line 22
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    const-string v5, "getApplicationContext(...)"

    .line 27
    .line 28
    invoke-static {v4, v5}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {v3, v4}, Lp1/u;-><init>(Landroid/content/Context;)V

    .line 32
    .line 33
    .line 34
    sput-object v3, Lp1/u;->f:Lp1/u;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    goto/16 :goto_5

    .line 39
    .line 40
    :cond_0
    :goto_0
    monitor-exit v2

    .line 41
    iput-object v3, v1, Lq1/f;->c:Lp1/u;

    .line 42
    .line 43
    sget-object v2, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->Companion:Lp1/F;

    .line 44
    .line 45
    invoke-virtual {v2, v0}, Lp1/F;->a(Landroid/content/Context;)Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    iput-object v2, v1, Lq1/f;->d:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 50
    .line 51
    const-string v2, "develop_by_suresh_ui"

    .line 52
    .line 53
    const/4 v3, 0x0

    .line 54
    invoke-virtual {v0, v2, v3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, v1, Lq1/f;->e:Landroid/content/SharedPreferences;

    .line 59
    .line 60
    const-string v2, "guild_id"

    .line 61
    .line 62
    const-string v3, ""

    .line 63
    .line 64
    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    if-nez v2, :cond_1

    .line 69
    .line 70
    move-object/from16 v21, v3

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    move-object/from16 v21, v2

    .line 74
    .line 75
    :goto_1
    const-string v2, "region"

    .line 76
    .line 77
    const-string v3, "IND"

    .line 78
    .line 79
    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    if-eqz v2, :cond_3

    .line 84
    .line 85
    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 86
    .line 87
    invoke-virtual {v2, v4}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    const-string v4, "toUpperCase(...)"

    .line 92
    .line 93
    invoke-static {v2, v4}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    sget-object v4, Lq1/g;->a:Ljava/util/List;

    .line 97
    .line 98
    invoke-interface {v4, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    if-eqz v4, :cond_2

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_2
    const/4 v2, 0x0

    .line 106
    :goto_2
    if-eqz v2, :cond_3

    .line 107
    .line 108
    move-object/from16 v22, v2

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_3
    move-object/from16 v22, v3

    .line 112
    .line 113
    :goto_3
    const-string v2, "selected_count"

    .line 114
    .line 115
    const/4 v3, 0x4

    .line 116
    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    invoke-static {v2}, Lq1/g;->b(I)I

    .line 121
    .line 122
    .line 123
    move-result v18

    .line 124
    const-string v2, "selected_mode"

    .line 125
    .line 126
    const-string v3, "BR_RANK"

    .line 127
    .line 128
    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    if-nez v0, :cond_4

    .line 133
    .line 134
    goto :goto_4

    .line 135
    :cond_4
    move-object v3, v0

    .line 136
    :goto_4
    invoke-static {v3}, Lq1/g;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v23

    .line 140
    new-instance v0, Lq1/i;

    .line 141
    .line 142
    sget-object v20, Ls1/t;->d:Ls1/t;

    .line 143
    .line 144
    const-string v16, ""

    .line 145
    .line 146
    const/16 v17, 0x0

    .line 147
    .line 148
    const/16 v19, 0x0

    .line 149
    .line 150
    const/4 v5, 0x0

    .line 151
    const/4 v6, 0x0

    .line 152
    const/4 v7, 0x0

    .line 153
    const/4 v8, 0x0

    .line 154
    const/4 v9, 0x0

    .line 155
    const/4 v10, 0x0

    .line 156
    const/4 v11, 0x0

    .line 157
    const/4 v12, 0x0

    .line 158
    const/4 v13, 0x0

    .line 159
    const/4 v14, 0x0

    .line 160
    const/4 v15, 0x0

    .line 161
    const/16 v24, 0x0

    .line 162
    .line 163
    const/16 v25, 0x0

    .line 164
    .line 165
    move-object v4, v0

    .line 166
    invoke-direct/range {v4 .. v25}, Lq1/i;-><init>(ZZZZIIILjava/lang/Double;IILjava/lang/String;Ljava/lang/String;IIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    .line 167
    .line 168
    .line 169
    sget-object v2, LG/W;->i:LG/W;

    .line 170
    .line 171
    invoke-static {v0, v2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    iput-object v0, v1, Lq1/f;->h:LG/j0;

    .line 176
    .line 177
    invoke-virtual/range {p0 .. p0}, Lq1/f;->k()V

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :goto_5
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 182
    throw v0
.end method


# virtual methods
.method public final e()V
    .locals 24

    .line 1
    invoke-virtual/range {p0 .. p0}, Lq1/f;->h()Lq1/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lq1/i;->u:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual/range {p0 .. p0}, Lq1/f;->h()Lq1/i;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/16 v21, 0x0

    .line 14
    .line 15
    const/16 v22, 0x0

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    const/4 v5, 0x0

    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v7, 0x0

    .line 23
    const/4 v8, 0x0

    .line 24
    const/4 v9, 0x0

    .line 25
    const/4 v10, 0x0

    .line 26
    const/4 v11, 0x0

    .line 27
    const/4 v12, 0x0

    .line 28
    const/4 v13, 0x0

    .line 29
    const/4 v14, 0x0

    .line 30
    const/4 v15, 0x0

    .line 31
    const/16 v16, 0x0

    .line 32
    .line 33
    const/16 v17, 0x0

    .line 34
    .line 35
    const/16 v18, 0x0

    .line 36
    .line 37
    const/16 v19, 0x0

    .line 38
    .line 39
    const/16 v20, 0x0

    .line 40
    .line 41
    const v23, 0xfffff

    .line 42
    .line 43
    .line 44
    invoke-static/range {v1 .. v23}, Lq1/i;->a(Lq1/i;ZZZZIIILjava/lang/Double;IILjava/lang/String;Ljava/lang/String;IIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)Lq1/i;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    move-object/from16 v1, p0

    .line 49
    .line 50
    invoke-virtual {v1, v0}, Lq1/f;->l(Lq1/i;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    move-object/from16 v1, p0

    .line 55
    .line 56
    :goto_0
    return-void
.end method

.method public final f(Ljava/io/File;)V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "dest"

    .line 6
    .line 7
    invoke-static {v1, v2}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lp1/r;->g()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_2

    .line 15
    .line 16
    invoke-static {}, Lp1/r;->j()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual/range {p0 .. p0}, Lq1/f;->h()Lq1/i;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    iget-boolean v2, v2, Lq1/i;->a:Z

    .line 28
    .line 29
    if-nez v2, :cond_2

    .line 30
    .line 31
    invoke-virtual/range {p0 .. p0}, Lq1/f;->h()Lq1/i;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iget-boolean v2, v2, Lq1/i;->b:Z

    .line 36
    .line 37
    if-nez v2, :cond_2

    .line 38
    .line 39
    invoke-virtual/range {p0 .. p0}, Lq1/f;->h()Lq1/i;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    iget-boolean v2, v2, Lq1/i;->c:Z

    .line 44
    .line 45
    if-nez v2, :cond_2

    .line 46
    .line 47
    invoke-virtual/range {p0 .. p0}, Lq1/f;->h()Lq1/i;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    iget-boolean v2, v2, Lq1/i;->t:Z

    .line 52
    .line 53
    if-eqz v2, :cond_1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-virtual/range {p0 .. p0}, Lq1/f;->h()Lq1/i;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    const/16 v23, 0x1

    .line 61
    .line 62
    const/16 v24, 0x0

    .line 63
    .line 64
    const/4 v4, 0x0

    .line 65
    const/4 v5, 0x0

    .line 66
    const/4 v6, 0x0

    .line 67
    const/4 v7, 0x0

    .line 68
    const/4 v8, 0x0

    .line 69
    const/4 v9, 0x0

    .line 70
    const/4 v10, 0x0

    .line 71
    const/4 v11, 0x0

    .line 72
    const/4 v12, 0x0

    .line 73
    const/4 v13, 0x0

    .line 74
    const/4 v14, 0x0

    .line 75
    const/4 v15, 0x0

    .line 76
    const/16 v16, 0x0

    .line 77
    .line 78
    const/16 v17, 0x0

    .line 79
    .line 80
    const/16 v18, 0x0

    .line 81
    .line 82
    const/16 v19, 0x0

    .line 83
    .line 84
    const/16 v20, 0x0

    .line 85
    .line 86
    const/16 v21, 0x0

    .line 87
    .line 88
    const/16 v22, 0x0

    .line 89
    .line 90
    const v25, 0x7ffff

    .line 91
    .line 92
    .line 93
    invoke-static/range {v3 .. v25}, Lq1/i;->a(Lq1/i;ZZZZIIILjava/lang/Double;IILjava/lang/String;Ljava/lang/String;IIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)Lq1/i;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {v0, v2}, Lq1/f;->l(Lq1/i;)V

    .line 98
    .line 99
    .line 100
    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/J;->g(Landroidx/lifecycle/O;)Li1/a;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    new-instance v3, Lq1/b;

    .line 105
    .line 106
    const/4 v4, 0x0

    .line 107
    invoke-direct {v3, v0, v1, v4}, Lq1/b;-><init>(Lq1/f;Ljava/io/File;Lv1/d;)V

    .line 108
    .line 109
    .line 110
    const/4 v1, 0x3

    .line 111
    invoke-static {v2, v4, v5, v3, v1}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 112
    .line 113
    .line 114
    :cond_2
    :goto_0
    return-void
.end method

.method public final g()V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, v0, Lq1/f;->g:Z

    .line 5
    .line 6
    invoke-virtual/range {p0 .. p0}, Lq1/f;->h()Lq1/i;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    const/16 v22, 0x0

    .line 11
    .line 12
    const/16 v23, 0x0

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v7, 0x0

    .line 19
    const/4 v8, 0x0

    .line 20
    const/4 v9, 0x0

    .line 21
    const/4 v10, 0x0

    .line 22
    const/4 v11, 0x0

    .line 23
    const/4 v12, 0x0

    .line 24
    const/4 v13, 0x0

    .line 25
    const/4 v14, 0x0

    .line 26
    const/4 v15, 0x0

    .line 27
    const/16 v16, 0x0

    .line 28
    .line 29
    const/16 v17, 0x0

    .line 30
    .line 31
    const/16 v18, 0x0

    .line 32
    .line 33
    const/16 v19, 0x0

    .line 34
    .line 35
    const/16 v20, 0x0

    .line 36
    .line 37
    const/16 v21, 0x0

    .line 38
    .line 39
    const v24, 0x1ffffb

    .line 40
    .line 41
    .line 42
    invoke-static/range {v2 .. v24}, Lq1/i;->a(Lq1/i;ZZZZIIILjava/lang/Double;IILjava/lang/String;Ljava/lang/String;IIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)Lq1/i;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, v1}, Lq1/f;->l(Lq1/i;)V

    .line 47
    .line 48
    .line 49
    iget-object v1, v0, Lq1/f;->d:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 50
    .line 51
    invoke-virtual {v1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->forceStop()V

    .line 52
    .line 53
    .line 54
    iget-object v1, v0, Lq1/f;->c:Lp1/u;

    .line 55
    .line 56
    invoke-virtual {v1}, Lp1/u;->d()V

    .line 57
    .line 58
    .line 59
    invoke-virtual/range {p0 .. p0}, Landroidx/lifecycle/a;->d()Landroid/app/Application;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    new-instance v2, Landroid/content/Intent;

    .line 64
    .line 65
    invoke-virtual/range {p0 .. p0}, Landroidx/lifecycle/a;->d()Landroid/app/Application;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    const-class v4, Lcom/guild/glory/updated/dbs3/engine/BotService;

    .line 70
    .line 71
    invoke-direct {v2, v3, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1, v2}, Landroid/content/Context;->stopService(Landroid/content/Intent;)Z

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public final h()Lq1/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lq1/f;->h:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lq1/i;

    .line 8
    .line 9
    return-object v0
.end method

.method public final i(Ljava/util/ArrayList;)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static {}, Lp1/r;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_5

    .line 8
    .line 9
    invoke-static {}, Lp1/r;->j()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    goto/16 :goto_1

    .line 16
    .line 17
    :cond_0
    invoke-virtual/range {p0 .. p0}, Lq1/f;->h()Lq1/i;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-boolean v1, v1, Lq1/i;->a:Z

    .line 22
    .line 23
    if-nez v1, :cond_5

    .line 24
    .line 25
    invoke-virtual/range {p0 .. p0}, Lq1/f;->h()Lq1/i;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-boolean v1, v1, Lq1/i;->b:Z

    .line 30
    .line 31
    if-nez v1, :cond_5

    .line 32
    .line 33
    invoke-virtual/range {p0 .. p0}, Lq1/f;->h()Lq1/i;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iget-boolean v1, v1, Lq1/i;->c:Z

    .line 38
    .line 39
    if-nez v1, :cond_5

    .line 40
    .line 41
    invoke-virtual/range {p0 .. p0}, Lq1/f;->h()Lq1/i;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    iget-boolean v1, v1, Lq1/i;->t:Z

    .line 46
    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    invoke-virtual/range {p1 .. p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_2

    .line 55
    .line 56
    return-void

    .line 57
    :cond_2
    invoke-static {}, Lp1/k;->v()Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_4

    .line 62
    .line 63
    invoke-static {}, Lp1/r;->i()I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_3

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_3
    invoke-virtual/range {p0 .. p0}, Lq1/f;->h()Lq1/i;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    const/16 v22, 0x1

    .line 75
    .line 76
    const/16 v23, 0x0

    .line 77
    .line 78
    const/4 v3, 0x0

    .line 79
    const/4 v4, 0x0

    .line 80
    const/4 v5, 0x0

    .line 81
    const/4 v6, 0x0

    .line 82
    const/4 v7, 0x0

    .line 83
    const/4 v8, 0x0

    .line 84
    const/4 v9, 0x0

    .line 85
    const/4 v10, 0x0

    .line 86
    const/4 v11, 0x0

    .line 87
    const/4 v12, 0x0

    .line 88
    const/4 v13, 0x0

    .line 89
    const/4 v14, 0x0

    .line 90
    const/4 v15, 0x0

    .line 91
    const/16 v16, 0x0

    .line 92
    .line 93
    const/16 v17, 0x0

    .line 94
    .line 95
    const/16 v18, 0x0

    .line 96
    .line 97
    const/16 v19, 0x0

    .line 98
    .line 99
    const/16 v20, 0x0

    .line 100
    .line 101
    const/16 v21, 0x0

    .line 102
    .line 103
    const v24, 0x7ffff

    .line 104
    .line 105
    .line 106
    invoke-static/range {v2 .. v24}, Lq1/i;->a(Lq1/i;ZZZZIIILjava/lang/Double;IILjava/lang/String;Ljava/lang/String;IIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)Lq1/i;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {v0, v1}, Lq1/f;->l(Lq1/i;)V

    .line 111
    .line 112
    .line 113
    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/J;->g(Landroidx/lifecycle/O;)Li1/a;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    new-instance v2, Lq1/d;

    .line 118
    .line 119
    const/4 v3, 0x0

    .line 120
    move-object/from16 v4, p1

    .line 121
    .line 122
    invoke-direct {v2, v4, v0, v3}, Lq1/d;-><init>(Ljava/util/ArrayList;Lq1/f;Lv1/d;)V

    .line 123
    .line 124
    .line 125
    const/4 v4, 0x3

    .line 126
    invoke-static {v1, v3, v5, v2, v4}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :cond_4
    :goto_0
    invoke-virtual/range {p0 .. p0}, Lq1/f;->g()V

    .line 131
    .line 132
    .line 133
    :cond_5
    :goto_1
    return-void
.end method

.method public final j()V
    .locals 3

    .line 1
    invoke-static {}, Lp1/r;->j()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lq1/f;->e:Landroid/content/SharedPreferences;

    .line 9
    .line 10
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0}, Lq1/f;->h()Lq1/i;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object v1, v1, Lq1/i;->q:Ljava/lang/String;

    .line 19
    .line 20
    const-string v2, "guild_id"

    .line 21
    .line 22
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0}, Lq1/f;->h()Lq1/i;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget-object v1, v1, Lq1/i;->r:Ljava/lang/String;

    .line 31
    .line 32
    const-string v2, "region"

    .line 33
    .line 34
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p0}, Lq1/f;->h()Lq1/i;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iget v1, v1, Lq1/i;->n:I

    .line 43
    .line 44
    const-string v2, "selected_count"

    .line 45
    .line 46
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {p0}, Lq1/f;->h()Lq1/i;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    iget-object v1, v1, Lq1/i;->s:Ljava/lang/String;

    .line 55
    .line 56
    const-string v2, "selected_mode"

    .line 57
    .line 58
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final k()V
    .locals 49

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v3, 0x1

    .line 5
    invoke-static {}, Lp1/r;->j()Z

    .line 6
    .line 7
    .line 8
    move-result v4

    .line 9
    if-nez v4, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v4, v0, Lq1/f;->c:Lp1/u;

    .line 13
    .line 14
    invoke-virtual/range {p0 .. p0}, Lq1/f;->h()Lq1/i;

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    iget v5, v5, Lq1/i;->n:I

    .line 19
    .line 20
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lp1/r;->j()Z

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    const-wide/16 v7, 0x5

    .line 28
    .line 29
    const/4 v9, 0x0

    .line 30
    if-nez v6, :cond_2

    .line 31
    .line 32
    :catchall_0
    :cond_1
    move-object v5, v9

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    const-string v6, "status_json"

    .line 43
    .line 44
    invoke-virtual {v4, v6, v5, v7, v8}, Lp1/u;->a(Ljava/lang/String;[Ljava/lang/Object;J)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    if-eqz v4, :cond_1

    .line 49
    .line 50
    :try_start_0
    new-instance v5, Lorg/json/JSONObject;

    .line 51
    .line 52
    invoke-direct {v5, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    .line 55
    :goto_0
    if-nez v5, :cond_3

    .line 56
    .line 57
    new-instance v5, Lorg/json/JSONObject;

    .line 58
    .line 59
    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    .line 60
    .line 61
    .line 62
    :cond_3
    const-string v4, "busy"

    .line 63
    .line 64
    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 65
    .line 66
    .line 67
    move-result v11

    .line 68
    iget-object v4, v0, Lq1/f;->c:Lp1/u;

    .line 69
    .line 70
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    invoke-static {}, Lp1/r;->g()Z

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    sget-object v10, Ls1/t;->d:Ls1/t;

    .line 78
    .line 79
    if-nez v6, :cond_5

    .line 80
    .line 81
    :catchall_1
    :cond_4
    move-object v7, v10

    .line 82
    goto :goto_2

    .line 83
    :cond_5
    new-array v6, v1, [Ljava/lang/Object;

    .line 84
    .line 85
    const-string v12, "logs_json"

    .line 86
    .line 87
    invoke-virtual {v4, v12, v6, v7, v8}, Lp1/u;->a(Ljava/lang/String;[Ljava/lang/Object;J)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    if-eqz v4, :cond_4

    .line 92
    .line 93
    :try_start_1
    new-instance v6, Lorg/json/JSONArray;

    .line 94
    .line 95
    invoke-direct {v6, v4}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v6}, Lorg/json/JSONArray;->length()I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    invoke-static {v1, v4}, La/a;->O(II)LI1/d;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    new-instance v7, Ljava/util/ArrayList;

    .line 107
    .line 108
    invoke-static {v4}, Ls1/n;->K(Ljava/lang/Iterable;)I

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v4}, LI1/b;->iterator()Ljava/util/Iterator;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    :goto_1
    move-object v8, v4

    .line 120
    check-cast v8, LI1/c;

    .line 121
    .line 122
    iget-boolean v8, v8, LI1/c;->f:Z

    .line 123
    .line 124
    if-eqz v8, :cond_6

    .line 125
    .line 126
    move-object v8, v4

    .line 127
    check-cast v8, LI1/c;

    .line 128
    .line 129
    invoke-virtual {v8}, LI1/c;->a()I

    .line 130
    .line 131
    .line 132
    move-result v8

    .line 133
    invoke-virtual {v6, v8}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v8

    .line 137
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 138
    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_6
    :goto_2
    iget-object v4, v0, Lq1/f;->d:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 142
    .line 143
    if-nez v11, :cond_7

    .line 144
    .line 145
    invoke-virtual/range {p0 .. p0}, Lq1/f;->h()Lq1/i;

    .line 146
    .line 147
    .line 148
    move-result-object v6

    .line 149
    iget-boolean v6, v6, Lq1/i;->a:Z

    .line 150
    .line 151
    if-nez v6, :cond_7

    .line 152
    .line 153
    move v6, v3

    .line 154
    goto :goto_3

    .line 155
    :cond_7
    move v6, v1

    .line 156
    :goto_3
    invoke-static {v4, v1, v6, v3, v9}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->poll$default(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;ZZILjava/lang/Object;)Lp1/H;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    const-string v6, "account_count"

    .line 161
    .line 162
    invoke-virtual {v5, v6}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 163
    .line 164
    .line 165
    move-result v6

    .line 166
    if-eqz v4, :cond_9

    .line 167
    .line 168
    iget-object v8, v4, Lp1/H;->l:Ljava/util/List;

    .line 169
    .line 170
    if-nez v8, :cond_8

    .line 171
    .line 172
    goto :goto_4

    .line 173
    :cond_8
    move-object/from16 v26, v8

    .line 174
    .line 175
    goto :goto_5

    .line 176
    :cond_9
    :goto_4
    move-object/from16 v26, v10

    .line 177
    .line 178
    :goto_5
    invoke-interface/range {v26 .. v26}, Ljava/util/List;->size()I

    .line 179
    .line 180
    .line 181
    move-result v8

    .line 182
    invoke-static {v6, v8}, Ljava/lang/Math;->max(II)I

    .line 183
    .line 184
    .line 185
    move-result v6

    .line 186
    if-eqz v4, :cond_a

    .line 187
    .line 188
    iget-boolean v8, v4, Lp1/H;->b:Z

    .line 189
    .line 190
    if-ne v8, v3, :cond_a

    .line 191
    .line 192
    move v12, v3

    .line 193
    goto :goto_6

    .line 194
    :cond_a
    move v12, v1

    .line 195
    :goto_6
    if-eqz v4, :cond_b

    .line 196
    .line 197
    iget-boolean v8, v4, Lp1/H;->c:Z

    .line 198
    .line 199
    if-ne v8, v3, :cond_b

    .line 200
    .line 201
    goto :goto_7

    .line 202
    :cond_b
    iget-boolean v8, v0, Lq1/f;->g:Z

    .line 203
    .line 204
    if-eqz v8, :cond_c

    .line 205
    .line 206
    if-eqz v12, :cond_c

    .line 207
    .line 208
    :goto_7
    move v13, v3

    .line 209
    goto :goto_8

    .line 210
    :cond_c
    move v13, v1

    .line 211
    :goto_8
    iget-boolean v8, v0, Lq1/f;->g:Z

    .line 212
    .line 213
    if-eqz v8, :cond_d

    .line 214
    .line 215
    if-eqz v4, :cond_d

    .line 216
    .line 217
    iget-boolean v8, v4, Lp1/H;->b:Z

    .line 218
    .line 219
    if-nez v8, :cond_d

    .line 220
    .line 221
    iput-boolean v1, v0, Lq1/f;->g:Z

    .line 222
    .line 223
    invoke-virtual/range {p0 .. p0}, Landroidx/lifecycle/a;->d()Landroid/app/Application;

    .line 224
    .line 225
    .line 226
    move-result-object v8

    .line 227
    new-instance v14, Landroid/content/Intent;

    .line 228
    .line 229
    invoke-virtual/range {p0 .. p0}, Landroidx/lifecycle/a;->d()Landroid/app/Application;

    .line 230
    .line 231
    .line 232
    move-result-object v15

    .line 233
    const-class v9, Lcom/guild/glory/updated/dbs3/engine/BotService;

    .line 234
    .line 235
    invoke-direct {v14, v15, v9}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v8, v14}, Landroid/content/Context;->stopService(Landroid/content/Intent;)Z

    .line 239
    .line 240
    .line 241
    :cond_d
    if-eqz v4, :cond_f

    .line 242
    .line 243
    invoke-virtual {v4}, Lp1/H;->a()I

    .line 244
    .line 245
    .line 246
    move-result v8

    .line 247
    if-le v8, v6, :cond_e

    .line 248
    .line 249
    move v8, v6

    .line 250
    :cond_e
    move/from16 v20, v8

    .line 251
    .line 252
    goto :goto_9

    .line 253
    :cond_f
    move/from16 v20, v1

    .line 254
    .line 255
    :goto_9
    if-eqz v4, :cond_11

    .line 256
    .line 257
    iget-object v8, v4, Lp1/H;->m:Ljava/util/List;

    .line 258
    .line 259
    if-nez v8, :cond_10

    .line 260
    .line 261
    goto :goto_a

    .line 262
    :cond_10
    move-object v10, v8

    .line 263
    :cond_11
    :goto_a
    sget-object v8, Lp1/o;->a:LL1/e;

    .line 264
    .line 265
    if-nez v12, :cond_13

    .line 266
    .line 267
    if-eqz v13, :cond_12

    .line 268
    .line 269
    goto :goto_b

    .line 270
    :cond_12
    invoke-static {v7, v10}, Ls1/l;->Y(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 271
    .line 272
    .line 273
    move-result-object v10

    .line 274
    :cond_13
    :goto_b
    new-instance v7, Ljava/util/ArrayList;

    .line 275
    .line 276
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 277
    .line 278
    .line 279
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 280
    .line 281
    .line 282
    move-result-object v8

    .line 283
    :cond_14
    :goto_c
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 284
    .line 285
    .line 286
    move-result v9

    .line 287
    const-string v10, ""

    .line 288
    .line 289
    const/4 v14, 0x2

    .line 290
    if-eqz v9, :cond_19

    .line 291
    .line 292
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v9

    .line 296
    check-cast v9, Ljava/lang/String;

    .line 297
    .line 298
    invoke-static {v9}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 299
    .line 300
    .line 301
    move-result-object v9

    .line 302
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v9

    .line 306
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 307
    .line 308
    .line 309
    move-result v15

    .line 310
    if-nez v15, :cond_15

    .line 311
    .line 312
    const/4 v9, 0x0

    .line 313
    goto :goto_d

    .line 314
    :cond_15
    sget-object v15, Lp1/o;->a:LL1/e;

    .line 315
    .line 316
    invoke-virtual {v15, v9}, LL1/e;->b(Ljava/lang/String;)LF0/n;

    .line 317
    .line 318
    .line 319
    move-result-object v15

    .line 320
    if-eqz v15, :cond_16

    .line 321
    .line 322
    new-instance v9, Lp1/n;

    .line 323
    .line 324
    invoke-virtual {v15}, LF0/n;->l()Ljava/util/List;

    .line 325
    .line 326
    .line 327
    move-result-object v10

    .line 328
    check-cast v10, LL1/d;

    .line 329
    .line 330
    invoke-virtual {v10, v3}, LL1/d;->get(I)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v10

    .line 334
    check-cast v10, Ljava/lang/String;

    .line 335
    .line 336
    invoke-virtual {v15}, LF0/n;->l()Ljava/util/List;

    .line 337
    .line 338
    .line 339
    move-result-object v15

    .line 340
    check-cast v15, LL1/d;

    .line 341
    .line 342
    invoke-virtual {v15, v14}, LL1/d;->get(I)Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v14

    .line 346
    check-cast v14, Ljava/lang/String;

    .line 347
    .line 348
    invoke-direct {v9, v10, v14}, Lp1/n;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    goto :goto_d

    .line 352
    :cond_16
    sget-object v15, Lp1/o;->b:LL1/e;

    .line 353
    .line 354
    invoke-virtual {v15, v9}, LL1/e;->b(Ljava/lang/String;)LF0/n;

    .line 355
    .line 356
    .line 357
    move-result-object v15

    .line 358
    if-eqz v15, :cond_17

    .line 359
    .line 360
    new-instance v9, Lp1/n;

    .line 361
    .line 362
    invoke-virtual {v15}, LF0/n;->l()Ljava/util/List;

    .line 363
    .line 364
    .line 365
    move-result-object v10

    .line 366
    check-cast v10, LL1/d;

    .line 367
    .line 368
    invoke-virtual {v10, v3}, LL1/d;->get(I)Ljava/lang/Object;

    .line 369
    .line 370
    .line 371
    move-result-object v10

    .line 372
    check-cast v10, Ljava/lang/String;

    .line 373
    .line 374
    invoke-virtual {v15}, LF0/n;->l()Ljava/util/List;

    .line 375
    .line 376
    .line 377
    move-result-object v15

    .line 378
    check-cast v15, LL1/d;

    .line 379
    .line 380
    invoke-virtual {v15, v14}, LL1/d;->get(I)Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v14

    .line 384
    check-cast v14, Ljava/lang/String;

    .line 385
    .line 386
    invoke-direct {v9, v10, v14}, Lp1/n;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    goto :goto_d

    .line 390
    :cond_17
    sget-object v14, Lp1/o;->c:LL1/e;

    .line 391
    .line 392
    invoke-virtual {v14, v9}, LL1/e;->b(Ljava/lang/String;)LF0/n;

    .line 393
    .line 394
    .line 395
    move-result-object v14

    .line 396
    if-eqz v14, :cond_18

    .line 397
    .line 398
    new-instance v9, Lp1/n;

    .line 399
    .line 400
    invoke-virtual {v14}, LF0/n;->l()Ljava/util/List;

    .line 401
    .line 402
    .line 403
    move-result-object v14

    .line 404
    check-cast v14, LL1/d;

    .line 405
    .line 406
    invoke-virtual {v14, v3}, LL1/d;->get(I)Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    move-result-object v14

    .line 410
    check-cast v14, Ljava/lang/String;

    .line 411
    .line 412
    invoke-direct {v9, v10, v14}, Lp1/n;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    goto :goto_d

    .line 416
    :cond_18
    new-instance v14, Lp1/n;

    .line 417
    .line 418
    invoke-direct {v14, v10, v9}, Lp1/n;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 419
    .line 420
    .line 421
    move-object v9, v14

    .line 422
    :goto_d
    if-eqz v9, :cond_14

    .line 423
    .line 424
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 425
    .line 426
    .line 427
    goto/16 :goto_c

    .line 428
    .line 429
    :cond_19
    new-instance v8, Ljava/util/ArrayList;

    .line 430
    .line 431
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 432
    .line 433
    .line 434
    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 435
    .line 436
    .line 437
    move-result-object v9

    .line 438
    :cond_1a
    :goto_e
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 439
    .line 440
    .line 441
    move-result v15

    .line 442
    sget-object v2, Lp1/o;->d:LL1/e;

    .line 443
    .line 444
    if-eqz v15, :cond_1c

    .line 445
    .line 446
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 447
    .line 448
    .line 449
    move-result-object v15

    .line 450
    check-cast v15, Lp1/n;

    .line 451
    .line 452
    iget-object v15, v15, Lp1/n;->b:Ljava/lang/String;

    .line 453
    .line 454
    invoke-virtual {v2, v15}, LL1/e;->b(Ljava/lang/String;)LF0/n;

    .line 455
    .line 456
    .line 457
    move-result-object v2

    .line 458
    if-eqz v2, :cond_1b

    .line 459
    .line 460
    invoke-virtual {v2}, LF0/n;->l()Ljava/util/List;

    .line 461
    .line 462
    .line 463
    move-result-object v2

    .line 464
    check-cast v2, LL1/d;

    .line 465
    .line 466
    invoke-virtual {v2, v3}, LL1/d;->get(I)Ljava/lang/Object;

    .line 467
    .line 468
    .line 469
    move-result-object v2

    .line 470
    check-cast v2, Ljava/lang/String;

    .line 471
    .line 472
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 473
    .line 474
    .line 475
    move-result v2

    .line 476
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 477
    .line 478
    .line 479
    move-result-object v2

    .line 480
    goto :goto_f

    .line 481
    :cond_1b
    const/4 v2, 0x0

    .line 482
    :goto_f
    if-eqz v2, :cond_1a

    .line 483
    .line 484
    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 485
    .line 486
    .line 487
    goto :goto_e

    .line 488
    :cond_1c
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 489
    .line 490
    .line 491
    move-result v9

    .line 492
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    .line 493
    .line 494
    .line 495
    move-result v15

    .line 496
    if-eqz v15, :cond_1d

    .line 497
    .line 498
    move-object/from16 v21, v2

    .line 499
    .line 500
    const/4 v1, 0x0

    .line 501
    goto :goto_10

    .line 502
    :cond_1d
    invoke-static {v8}, Ls1/l;->N(Ljava/util/ArrayList;)D

    .line 503
    .line 504
    .line 505
    move-result-wide v18

    .line 506
    move-object/from16 v21, v2

    .line 507
    .line 508
    invoke-static/range {v18 .. v19}, Ljava/lang/Math;->round(D)J

    .line 509
    .line 510
    .line 511
    move-result-wide v1

    .line 512
    long-to-int v1, v1

    .line 513
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 514
    .line 515
    .line 516
    move-result-object v1

    .line 517
    :goto_10
    invoke-static {v8}, Ls1/l;->X(Ljava/lang/Iterable;)Ljava/lang/Comparable;

    .line 518
    .line 519
    .line 520
    move-result-object v2

    .line 521
    check-cast v2, Ljava/lang/Integer;

    .line 522
    .line 523
    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 524
    .line 525
    .line 526
    move-result-object v8

    .line 527
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 528
    .line 529
    .line 530
    move-result v18

    .line 531
    if-nez v18, :cond_1e

    .line 532
    .line 533
    const/4 v15, 0x0

    .line 534
    goto :goto_12

    .line 535
    :cond_1e
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 536
    .line 537
    .line 538
    move-result-object v18

    .line 539
    check-cast v18, Ljava/lang/Comparable;

    .line 540
    .line 541
    move-object/from16 v15, v18

    .line 542
    .line 543
    :goto_11
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 544
    .line 545
    .line 546
    move-result v18

    .line 547
    if-eqz v18, :cond_20

    .line 548
    .line 549
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 550
    .line 551
    .line 552
    move-result-object v18

    .line 553
    move-object/from16 v14, v18

    .line 554
    .line 555
    check-cast v14, Ljava/lang/Comparable;

    .line 556
    .line 557
    invoke-interface {v15, v14}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 558
    .line 559
    .line 560
    move-result v18

    .line 561
    if-gez v18, :cond_1f

    .line 562
    .line 563
    move-object v15, v14

    .line 564
    :cond_1f
    const/4 v14, 0x2

    .line 565
    goto :goto_11

    .line 566
    :cond_20
    :goto_12
    move-object v8, v15

    .line 567
    check-cast v8, Ljava/lang/Integer;

    .line 568
    .line 569
    new-instance v14, Ljava/util/LinkedHashMap;

    .line 570
    .line 571
    invoke-direct {v14}, Ljava/util/LinkedHashMap;-><init>()V

    .line 572
    .line 573
    .line 574
    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 575
    .line 576
    .line 577
    move-result-object v15

    .line 578
    const/16 v33, 0x0

    .line 579
    .line 580
    :goto_13
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    .line 581
    .line 582
    .line 583
    move-result v18

    .line 584
    sget-object v3, Lp1/o;->e:LL1/e;

    .line 585
    .line 586
    move/from16 v34, v13

    .line 587
    .line 588
    sget-object v13, Lp1/o;->g:LL1/e;

    .line 589
    .line 590
    if-eqz v18, :cond_23

    .line 591
    .line 592
    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 593
    .line 594
    .line 595
    move-result-object v18

    .line 596
    move-object/from16 v24, v15

    .line 597
    .line 598
    move-object/from16 v15, v18

    .line 599
    .line 600
    check-cast v15, Lp1/n;

    .line 601
    .line 602
    move/from16 v18, v12

    .line 603
    .line 604
    iget-object v12, v15, Lp1/n;->b:Ljava/lang/String;

    .line 605
    .line 606
    invoke-virtual {v13, v12}, LL1/e;->b(Ljava/lang/String;)LF0/n;

    .line 607
    .line 608
    .line 609
    move-result-object v12

    .line 610
    if-eqz v12, :cond_21

    .line 611
    .line 612
    invoke-virtual {v12}, LF0/n;->l()Ljava/util/List;

    .line 613
    .line 614
    .line 615
    move-result-object v12

    .line 616
    check-cast v12, LL1/d;

    .line 617
    .line 618
    const/4 v13, 0x1

    .line 619
    invoke-virtual {v12, v13}, LL1/d;->get(I)Ljava/lang/Object;

    .line 620
    .line 621
    .line 622
    move-result-object v12

    .line 623
    check-cast v12, Ljava/lang/String;

    .line 624
    .line 625
    invoke-static {v12}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 626
    .line 627
    .line 628
    move-result v12

    .line 629
    move/from16 v13, v33

    .line 630
    .line 631
    invoke-static {v13, v12}, Ljava/lang/Math;->max(II)I

    .line 632
    .line 633
    .line 634
    move-result v12

    .line 635
    move/from16 v33, v12

    .line 636
    .line 637
    goto :goto_14

    .line 638
    :cond_21
    move/from16 v13, v33

    .line 639
    .line 640
    :goto_14
    iget-object v12, v15, Lp1/n;->b:Ljava/lang/String;

    .line 641
    .line 642
    invoke-virtual {v3, v12}, LL1/e;->b(Ljava/lang/String;)LF0/n;

    .line 643
    .line 644
    .line 645
    move-result-object v3

    .line 646
    if-eqz v3, :cond_22

    .line 647
    .line 648
    invoke-virtual {v3}, LF0/n;->l()Ljava/util/List;

    .line 649
    .line 650
    .line 651
    move-result-object v12

    .line 652
    check-cast v12, LL1/d;

    .line 653
    .line 654
    const/4 v13, 0x2

    .line 655
    invoke-virtual {v12, v13}, LL1/d;->get(I)Ljava/lang/Object;

    .line 656
    .line 657
    .line 658
    move-result-object v12

    .line 659
    check-cast v12, Ljava/lang/String;

    .line 660
    .line 661
    invoke-static {v12}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 662
    .line 663
    .line 664
    move-result-object v12

    .line 665
    invoke-virtual {v12}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 666
    .line 667
    .line 668
    move-result-object v12

    .line 669
    invoke-virtual {v3}, LF0/n;->l()Ljava/util/List;

    .line 670
    .line 671
    .line 672
    move-result-object v3

    .line 673
    check-cast v3, LL1/d;

    .line 674
    .line 675
    const/4 v13, 0x1

    .line 676
    invoke-virtual {v3, v13}, LL1/d;->get(I)Ljava/lang/Object;

    .line 677
    .line 678
    .line 679
    move-result-object v3

    .line 680
    check-cast v3, Ljava/lang/String;

    .line 681
    .line 682
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 683
    .line 684
    .line 685
    move-result v3

    .line 686
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 687
    .line 688
    .line 689
    move-result-object v3

    .line 690
    invoke-interface {v14, v12, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 691
    .line 692
    .line 693
    :cond_22
    move/from16 v12, v18

    .line 694
    .line 695
    move-object/from16 v15, v24

    .line 696
    .line 697
    move/from16 v13, v34

    .line 698
    .line 699
    const/4 v3, 0x1

    .line 700
    goto :goto_13

    .line 701
    :cond_23
    move/from16 v18, v12

    .line 702
    .line 703
    move/from16 v12, v33

    .line 704
    .line 705
    invoke-virtual {v14}, Ljava/util/AbstractMap;->size()I

    .line 706
    .line 707
    .line 708
    move-result v15

    .line 709
    invoke-static {v12, v6}, Ljava/lang/Math;->max(II)I

    .line 710
    .line 711
    .line 712
    move-result v12

    .line 713
    invoke-static {v15, v12}, Ljava/lang/Math;->max(II)I

    .line 714
    .line 715
    .line 716
    move-result v12

    .line 717
    new-instance v15, Ljava/util/ArrayList;

    .line 718
    .line 719
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 720
    .line 721
    .line 722
    new-instance v24, Ljava/util/HashSet;

    .line 723
    .line 724
    invoke-direct/range {v24 .. v24}, Ljava/util/HashSet;-><init>()V

    .line 725
    .line 726
    .line 727
    new-instance v25, Ljava/util/HashSet;

    .line 728
    .line 729
    invoke-direct/range {v25 .. v25}, Ljava/util/HashSet;-><init>()V

    .line 730
    .line 731
    .line 732
    move-object/from16 v27, v15

    .line 733
    .line 734
    new-instance v15, LD1/t;

    .line 735
    .line 736
    invoke-direct {v15}, Ljava/lang/Object;-><init>()V

    .line 737
    .line 738
    .line 739
    iput-object v10, v15, LD1/t;->d:Ljava/lang/Object;

    .line 740
    .line 741
    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 742
    .line 743
    .line 744
    move-result-object v7

    .line 745
    const/16 v28, 0x0

    .line 746
    .line 747
    const/16 v29, 0x0

    .line 748
    .line 749
    :goto_15
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 750
    .line 751
    .line 752
    move-result v30

    .line 753
    if-eqz v30, :cond_62

    .line 754
    .line 755
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 756
    .line 757
    .line 758
    move-result-object v30

    .line 759
    move-object/from16 v31, v7

    .line 760
    .line 761
    move-object/from16 v7, v30

    .line 762
    .line 763
    check-cast v7, Lp1/n;

    .line 764
    .line 765
    move/from16 v33, v11

    .line 766
    .line 767
    iget-object v11, v7, Lp1/n;->b:Ljava/lang/String;

    .line 768
    .line 769
    invoke-static {v11}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 770
    .line 771
    .line 772
    move-result-object v11

    .line 773
    invoke-virtual {v11}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 774
    .line 775
    .line 776
    move-result-object v11

    .line 777
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 778
    .line 779
    .line 780
    move-result v30

    .line 781
    if-nez v30, :cond_24

    .line 782
    .line 783
    move-object/from16 v44, v2

    .line 784
    .line 785
    move-object/from16 v30, v4

    .line 786
    .line 787
    move-object/from16 v32, v5

    .line 788
    .line 789
    move-object/from16 v46, v8

    .line 790
    .line 791
    move/from16 v47, v9

    .line 792
    .line 793
    move-object/from16 v43, v10

    .line 794
    .line 795
    :goto_16
    move/from16 v48, v12

    .line 796
    .line 797
    move-object/from16 v45, v21

    .line 798
    .line 799
    move-object/from16 v10, v27

    .line 800
    .line 801
    move-object/from16 v21, v1

    .line 802
    .line 803
    move-object/from16 v27, v3

    .line 804
    .line 805
    :goto_17
    const/4 v3, 0x1

    .line 806
    goto/16 :goto_32

    .line 807
    .line 808
    :cond_24
    move-object/from16 v30, v4

    .line 809
    .line 810
    move-object/from16 v32, v5

    .line 811
    .line 812
    const/4 v4, 0x0

    .line 813
    :goto_18
    const/4 v5, 0x4

    .line 814
    if-ge v4, v5, :cond_25

    .line 815
    .line 816
    sget-object v5, Lp1/o;->q:LL1/e;

    .line 817
    .line 818
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 819
    .line 820
    .line 821
    const-string v0, "input"

    .line 822
    .line 823
    invoke-static {v11, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 824
    .line 825
    .line 826
    iget-object v0, v5, LL1/e;->d:Ljava/util/regex/Pattern;

    .line 827
    .line 828
    invoke-virtual {v0, v11}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 829
    .line 830
    .line 831
    move-result-object v0

    .line 832
    invoke-virtual {v0, v10}, Ljava/util/regex/Matcher;->replaceFirst(Ljava/lang/String;)Ljava/lang/String;

    .line 833
    .line 834
    .line 835
    move-result-object v0

    .line 836
    const-string v5, "replaceFirst(...)"

    .line 837
    .line 838
    invoke-static {v0, v5}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 839
    .line 840
    .line 841
    invoke-virtual {v0, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 842
    .line 843
    .line 844
    move-result v5

    .line 845
    if-nez v5, :cond_25

    .line 846
    .line 847
    invoke-static {v0}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 848
    .line 849
    .line 850
    move-result-object v0

    .line 851
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 852
    .line 853
    .line 854
    move-result-object v11

    .line 855
    const/4 v0, 0x1

    .line 856
    add-int/2addr v4, v0

    .line 857
    move-object/from16 v0, p0

    .line 858
    .line 859
    goto :goto_18

    .line 860
    :cond_25
    const-string v0, "MR. OPPY"

    .line 861
    .line 862
    const-string v4, "Developer Suresh"

    .line 863
    .line 864
    invoke-static {v11, v0, v4}, LL1/n;->n0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 865
    .line 866
    .line 867
    move-result-object v0

    .line 868
    const-string v5, "Mr. OPPY"

    .line 869
    .line 870
    invoke-static {v0, v5, v4}, LL1/n;->n0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 871
    .line 872
    .line 873
    move-result-object v0

    .line 874
    const-string v5, "mr. oppy"

    .line 875
    .line 876
    invoke-static {v0, v5, v4}, LL1/n;->n0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 877
    .line 878
    .line 879
    move-result-object v0

    .line 880
    const-string v5, "OPPY"

    .line 881
    .line 882
    invoke-static {v0, v5, v4}, LL1/n;->n0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 883
    .line 884
    .line 885
    move-result-object v0

    .line 886
    const-string v5, "Oppy"

    .line 887
    .line 888
    invoke-static {v0, v5, v4}, LL1/n;->n0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 889
    .line 890
    .line 891
    move-result-object v0

    .line 892
    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 893
    .line 894
    invoke-virtual {v0, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 895
    .line 896
    .line 897
    move-result-object v5

    .line 898
    const-string v11, "toLowerCase(...)"

    .line 899
    .line 900
    invoke-static {v5, v11}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 901
    .line 902
    .line 903
    move-object/from16 v43, v10

    .line 904
    .line 905
    const-string v10, "[equip] step"

    .line 906
    .line 907
    move-object/from16 v35, v11

    .line 908
    .line 909
    const/4 v11, 0x0

    .line 910
    invoke-static {v5, v10, v11}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 911
    .line 912
    .line 913
    move-result v10

    .line 914
    if-nez v10, :cond_61

    .line 915
    .line 916
    const-string v10, "starting automated equip"

    .line 917
    .line 918
    invoke-static {v5, v10, v11}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 919
    .line 920
    .line 921
    move-result v10

    .line 922
    if-eqz v10, :cond_26

    .line 923
    .line 924
    goto/16 :goto_19

    .line 925
    .line 926
    :cond_26
    const-string v10, "saved account"

    .line 927
    .line 928
    invoke-static {v5, v10, v11}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 929
    .line 930
    .line 931
    move-result v10

    .line 932
    if-nez v10, :cond_61

    .line 933
    .line 934
    const-string v10, "join status:"

    .line 935
    .line 936
    invoke-static {v5, v10, v11}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 937
    .line 938
    .line 939
    move-result v10

    .line 940
    if-nez v10, :cond_61

    .line 941
    .line 942
    const-string v10, "came online solo"

    .line 943
    .line 944
    invoke-static {v5, v10, v11}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 945
    .line 946
    .line 947
    move-result v10

    .line 948
    if-eqz v10, :cond_27

    .line 949
    .line 950
    goto/16 :goto_31

    .line 951
    .line 952
    :cond_27
    const-string v10, "came online & sent join"

    .line 953
    .line 954
    invoke-static {v5, v10, v11}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 955
    .line 956
    .line 957
    move-result v10

    .line 958
    if-nez v10, :cond_61

    .line 959
    .line 960
    const-string v10, "join request"

    .line 961
    .line 962
    invoke-static {v5, v10, v11}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 963
    .line 964
    .line 965
    move-result v10

    .line 966
    if-eqz v10, :cond_28

    .line 967
    .line 968
    goto/16 :goto_31

    .line 969
    .line 970
    :cond_28
    const-string v10, "[party]"

    .line 971
    .line 972
    invoke-static {v5, v10, v11}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 973
    .line 974
    .line 975
    move-result v10

    .line 976
    if-nez v10, :cond_61

    .line 977
    .line 978
    const-string v10, "[clan]"

    .line 979
    .line 980
    invoke-static {v5, v10, v11}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 981
    .line 982
    .line 983
    move-result v10

    .line 984
    if-nez v10, :cond_61

    .line 985
    .line 986
    const-string v10, "[guild]"

    .line 987
    .line 988
    invoke-static {v5, v10, v11}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 989
    .line 990
    .line 991
    move-result v10

    .line 992
    if-nez v10, :cond_61

    .line 993
    .line 994
    const-string v10, "[homer]"

    .line 995
    .line 996
    invoke-static {v5, v10, v11}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 997
    .line 998
    .line 999
    move-result v10

    .line 1000
    if-eqz v10, :cond_29

    .line 1001
    .line 1002
    goto/16 :goto_31

    .line 1003
    .line 1004
    :cond_29
    const-string v10, "forming br "

    .line 1005
    .line 1006
    invoke-static {v5, v10, v11}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1007
    .line 1008
    .line 1009
    move-result v10

    .line 1010
    if-nez v10, :cond_61

    .line 1011
    .line 1012
    const-string v10, "squad assembled"

    .line 1013
    .line 1014
    invoke-static {v5, v10, v11}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1015
    .line 1016
    .line 1017
    move-result v10

    .line 1018
    if-nez v10, :cond_61

    .line 1019
    .line 1020
    const-string v10, "team code ready"

    .line 1021
    .line 1022
    invoke-static {v5, v10, v11}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1023
    .line 1024
    .line 1025
    move-result v10

    .line 1026
    if-nez v10, :cond_61

    .line 1027
    .line 1028
    const-string v10, "teammate ready"

    .line 1029
    .line 1030
    invoke-static {v5, v10, v11}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1031
    .line 1032
    .line 1033
    move-result v10

    .line 1034
    if-eqz v10, :cond_2a

    .line 1035
    .line 1036
    :goto_19
    goto/16 :goto_31

    .line 1037
    .line 1038
    :cond_2a
    const-string v10, "called checked jni"

    .line 1039
    .line 1040
    invoke-static {v5, v10, v11}, LL1/n;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1041
    .line 1042
    .line 1043
    move-result v10

    .line 1044
    if-nez v10, :cond_61

    .line 1045
    .line 1046
    const-string v10, "lookup jni"

    .line 1047
    .line 1048
    invoke-static {v5, v10, v11}, LL1/n;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1049
    .line 1050
    .line 1051
    move-result v5

    .line 1052
    move-object/from16 v10, v27

    .line 1053
    .line 1054
    if-eqz v5, :cond_2b

    .line 1055
    .line 1056
    goto :goto_1a

    .line 1057
    :cond_2b
    const-string v5, "Generation retry:"

    .line 1058
    .line 1059
    const/4 v11, 0x1

    .line 1060
    invoke-static {v0, v5, v11}, LL1/n;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1061
    .line 1062
    .line 1063
    move-result v5

    .line 1064
    const-string v11, ":"

    .line 1065
    .line 1066
    if-eqz v5, :cond_2c

    .line 1067
    .line 1068
    invoke-static {v0, v11}, LL1/g;->A0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1069
    .line 1070
    .line 1071
    move-result-object v0

    .line 1072
    invoke-static {v0}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v0

    .line 1076
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1077
    .line 1078
    .line 1079
    move-result-object v41

    .line 1080
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 1081
    .line 1082
    const/16 v42, 0x0

    .line 1083
    .line 1084
    const-string v40, "WARN"

    .line 1085
    .line 1086
    move-object/from16 v35, v15

    .line 1087
    .line 1088
    move-object/from16 v36, v25

    .line 1089
    .line 1090
    move-object/from16 v37, v24

    .line 1091
    .line 1092
    move-object/from16 v38, v10

    .line 1093
    .line 1094
    move-object/from16 v39, v0

    .line 1095
    .line 1096
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1097
    .line 1098
    .line 1099
    :goto_1a
    move-object/from16 v44, v2

    .line 1100
    .line 1101
    move-object/from16 v27, v3

    .line 1102
    .line 1103
    move-object/from16 v46, v8

    .line 1104
    .line 1105
    move/from16 v47, v9

    .line 1106
    .line 1107
    move/from16 v48, v12

    .line 1108
    .line 1109
    move-object/from16 v45, v21

    .line 1110
    .line 1111
    const/4 v3, 0x1

    .line 1112
    move-object/from16 v21, v1

    .line 1113
    .line 1114
    goto/16 :goto_32

    .line 1115
    .line 1116
    :cond_2c
    const-string v5, "Generation:"

    .line 1117
    .line 1118
    move-object/from16 v27, v4

    .line 1119
    .line 1120
    const/4 v4, 0x1

    .line 1121
    invoke-static {v0, v5, v4}, LL1/n;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1122
    .line 1123
    .line 1124
    move-result v5

    .line 1125
    if-eqz v5, :cond_2d

    .line 1126
    .line 1127
    invoke-static {v0, v11}, LL1/g;->A0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1128
    .line 1129
    .line 1130
    move-result-object v0

    .line 1131
    invoke-static {v0}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 1132
    .line 1133
    .line 1134
    move-result-object v0

    .line 1135
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1136
    .line 1137
    .line 1138
    move-result-object v41

    .line 1139
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 1140
    .line 1141
    const/16 v42, 0x0

    .line 1142
    .line 1143
    const-string v40, "SYNC"

    .line 1144
    .line 1145
    move-object/from16 v35, v15

    .line 1146
    .line 1147
    move-object/from16 v36, v25

    .line 1148
    .line 1149
    move-object/from16 v37, v24

    .line 1150
    .line 1151
    move-object/from16 v38, v10

    .line 1152
    .line 1153
    move-object/from16 v39, v0

    .line 1154
    .line 1155
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1156
    .line 1157
    .line 1158
    goto :goto_1a

    .line 1159
    :cond_2d
    sget-object v4, Lp1/o;->o:LL1/e;

    .line 1160
    .line 1161
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1162
    .line 1163
    .line 1164
    iget-object v4, v4, LL1/e;->d:Ljava/util/regex/Pattern;

    .line 1165
    .line 1166
    invoke-virtual {v4, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 1167
    .line 1168
    .line 1169
    move-result-object v4

    .line 1170
    invoke-virtual {v4}, Ljava/util/regex/Matcher;->find()Z

    .line 1171
    .line 1172
    .line 1173
    move-result v4

    .line 1174
    if-eqz v4, :cond_2e

    .line 1175
    .line 1176
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 1177
    .line 1178
    const-string v41, "Game server rate-limited (HTTP 429) \u00b7 retry in a few minutes"

    .line 1179
    .line 1180
    const-string v42, "rate_limited"

    .line 1181
    .line 1182
    const-string v40, "WARN"

    .line 1183
    .line 1184
    move-object/from16 v35, v15

    .line 1185
    .line 1186
    move-object/from16 v36, v25

    .line 1187
    .line 1188
    move-object/from16 v37, v24

    .line 1189
    .line 1190
    move-object/from16 v38, v10

    .line 1191
    .line 1192
    move-object/from16 v39, v0

    .line 1193
    .line 1194
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1195
    .line 1196
    .line 1197
    goto :goto_1a

    .line 1198
    :cond_2e
    sget-object v4, Lp1/o;->p:LL1/e;

    .line 1199
    .line 1200
    invoke-virtual {v4, v0}, LL1/e;->b(Ljava/lang/String;)LF0/n;

    .line 1201
    .line 1202
    .line 1203
    move-result-object v4

    .line 1204
    if-eqz v4, :cond_2f

    .line 1205
    .line 1206
    invoke-virtual {v4}, LF0/n;->l()Ljava/util/List;

    .line 1207
    .line 1208
    .line 1209
    move-result-object v0

    .line 1210
    check-cast v0, LL1/d;

    .line 1211
    .line 1212
    const/4 v4, 0x1

    .line 1213
    invoke-virtual {v0, v4}, LL1/d;->get(I)Ljava/lang/Object;

    .line 1214
    .line 1215
    .line 1216
    move-result-object v0

    .line 1217
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1218
    .line 1219
    const-string v5, "Accounts ready \u00b7 "

    .line 1220
    .line 1221
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1222
    .line 1223
    .line 1224
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1225
    .line 1226
    .line 1227
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1228
    .line 1229
    .line 1230
    move-result-object v41

    .line 1231
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 1232
    .line 1233
    const-string v40, "SYNC"

    .line 1234
    .line 1235
    const-string v42, "accounts_ready"

    .line 1236
    .line 1237
    move-object/from16 v35, v15

    .line 1238
    .line 1239
    move-object/from16 v36, v25

    .line 1240
    .line 1241
    move-object/from16 v37, v24

    .line 1242
    .line 1243
    move-object/from16 v38, v10

    .line 1244
    .line 1245
    move-object/from16 v39, v0

    .line 1246
    .line 1247
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1248
    .line 1249
    .line 1250
    goto/16 :goto_1a

    .line 1251
    .line 1252
    :cond_2f
    move-object/from16 v4, v21

    .line 1253
    .line 1254
    iget-object v5, v4, LL1/e;->d:Ljava/util/regex/Pattern;

    .line 1255
    .line 1256
    invoke-virtual {v5, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 1257
    .line 1258
    .line 1259
    move-result-object v5

    .line 1260
    invoke-virtual {v5}, Ljava/util/regex/Matcher;->matches()Z

    .line 1261
    .line 1262
    .line 1263
    move-result v5

    .line 1264
    if-eqz v5, :cond_33

    .line 1265
    .line 1266
    if-lez v6, :cond_30

    .line 1267
    .line 1268
    if-lt v9, v6, :cond_32

    .line 1269
    .line 1270
    :cond_30
    if-nez v28, :cond_32

    .line 1271
    .line 1272
    invoke-static {v2, v8}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1273
    .line 1274
    .line 1275
    move-result v0

    .line 1276
    const-string v5, "Honor "

    .line 1277
    .line 1278
    if-eqz v0, :cond_31

    .line 1279
    .line 1280
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1281
    .line 1282
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1283
    .line 1284
    .line 1285
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1286
    .line 1287
    .line 1288
    :goto_1b
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1289
    .line 1290
    .line 1291
    move-result-object v0

    .line 1292
    goto :goto_1c

    .line 1293
    :cond_31
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1294
    .line 1295
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1296
    .line 1297
    .line 1298
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1299
    .line 1300
    .line 1301
    const-string v5, "\u2013"

    .line 1302
    .line 1303
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1304
    .line 1305
    .line 1306
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1307
    .line 1308
    .line 1309
    goto :goto_1b

    .line 1310
    :goto_1c
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1311
    .line 1312
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 1313
    .line 1314
    .line 1315
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1316
    .line 1317
    .line 1318
    const-string v11, " accounts loaded \u00b7 "

    .line 1319
    .line 1320
    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1321
    .line 1322
    .line 1323
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1324
    .line 1325
    .line 1326
    const-string v0, " \u00b7 Avg "

    .line 1327
    .line 1328
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1329
    .line 1330
    .line 1331
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1332
    .line 1333
    .line 1334
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1335
    .line 1336
    .line 1337
    move-result-object v41

    .line 1338
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 1339
    .line 1340
    const/16 v42, 0x0

    .line 1341
    .line 1342
    const-string v40, "SYNC"

    .line 1343
    .line 1344
    move-object/from16 v35, v15

    .line 1345
    .line 1346
    move-object/from16 v36, v25

    .line 1347
    .line 1348
    move-object/from16 v37, v24

    .line 1349
    .line 1350
    move-object/from16 v38, v10

    .line 1351
    .line 1352
    move-object/from16 v39, v0

    .line 1353
    .line 1354
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1355
    .line 1356
    .line 1357
    const/16 v28, 0x1

    .line 1358
    .line 1359
    :cond_32
    :goto_1d
    move-object/from16 v0, p0

    .line 1360
    .line 1361
    move-object/from16 v21, v4

    .line 1362
    .line 1363
    move-object/from16 v27, v10

    .line 1364
    .line 1365
    move-object/from16 v4, v30

    .line 1366
    .line 1367
    move-object/from16 v7, v31

    .line 1368
    .line 1369
    move-object/from16 v5, v32

    .line 1370
    .line 1371
    move/from16 v11, v33

    .line 1372
    .line 1373
    :goto_1e
    move-object/from16 v10, v43

    .line 1374
    .line 1375
    goto/16 :goto_15

    .line 1376
    .line 1377
    :cond_33
    sget-object v5, Lp1/o;->n:LL1/e;

    .line 1378
    .line 1379
    iget-object v5, v5, LL1/e;->d:Ljava/util/regex/Pattern;

    .line 1380
    .line 1381
    invoke-virtual {v5, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 1382
    .line 1383
    .line 1384
    move-result-object v5

    .line 1385
    invoke-virtual {v5}, Ljava/util/regex/Matcher;->matches()Z

    .line 1386
    .line 1387
    .line 1388
    move-result v5

    .line 1389
    if-eqz v5, :cond_35

    .line 1390
    .line 1391
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 1392
    .line 1393
    const-string v41, "Honor Score unavailable"

    .line 1394
    .line 1395
    const-string v42, "honor_unavailable"

    .line 1396
    .line 1397
    const-string v40, "WARN"

    .line 1398
    .line 1399
    move-object/from16 v35, v15

    .line 1400
    .line 1401
    move-object/from16 v36, v25

    .line 1402
    .line 1403
    move-object/from16 v37, v24

    .line 1404
    .line 1405
    move-object/from16 v38, v10

    .line 1406
    .line 1407
    move-object/from16 v39, v0

    .line 1408
    .line 1409
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1410
    .line 1411
    .line 1412
    :cond_34
    move-object/from16 v21, v1

    .line 1413
    .line 1414
    move-object/from16 v44, v2

    .line 1415
    .line 1416
    :goto_1f
    move-object/from16 v27, v3

    .line 1417
    .line 1418
    move-object/from16 v45, v4

    .line 1419
    .line 1420
    move-object/from16 v46, v8

    .line 1421
    .line 1422
    move/from16 v47, v9

    .line 1423
    .line 1424
    move/from16 v48, v12

    .line 1425
    .line 1426
    goto/16 :goto_17

    .line 1427
    .line 1428
    :cond_35
    iget-object v5, v13, LL1/e;->d:Ljava/util/regex/Pattern;

    .line 1429
    .line 1430
    invoke-virtual {v5, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 1431
    .line 1432
    .line 1433
    move-result-object v5

    .line 1434
    invoke-virtual {v5}, Ljava/util/regex/Matcher;->matches()Z

    .line 1435
    .line 1436
    .line 1437
    move-result v5

    .line 1438
    if-nez v5, :cond_34

    .line 1439
    .line 1440
    invoke-virtual {v3, v0}, LL1/e;->b(Ljava/lang/String;)LF0/n;

    .line 1441
    .line 1442
    .line 1443
    move-result-object v5

    .line 1444
    if-eqz v5, :cond_36

    .line 1445
    .line 1446
    if-nez v29, :cond_32

    .line 1447
    .line 1448
    invoke-virtual {v14}, Ljava/util/AbstractMap;->size()I

    .line 1449
    .line 1450
    .line 1451
    move-result v0

    .line 1452
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1453
    .line 1454
    const-string v11, "All groups connected \u00b7 "

    .line 1455
    .line 1456
    invoke-direct {v5, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1457
    .line 1458
    .line 1459
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1460
    .line 1461
    .line 1462
    const-string v0, "/"

    .line 1463
    .line 1464
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1465
    .line 1466
    .line 1467
    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1468
    .line 1469
    .line 1470
    const-string v0, " players online"

    .line 1471
    .line 1472
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1473
    .line 1474
    .line 1475
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1476
    .line 1477
    .line 1478
    move-result-object v41

    .line 1479
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 1480
    .line 1481
    const/16 v42, 0x0

    .line 1482
    .line 1483
    const-string v40, "READY"

    .line 1484
    .line 1485
    move-object/from16 v35, v15

    .line 1486
    .line 1487
    move-object/from16 v36, v25

    .line 1488
    .line 1489
    move-object/from16 v37, v24

    .line 1490
    .line 1491
    move-object/from16 v38, v10

    .line 1492
    .line 1493
    move-object/from16 v39, v0

    .line 1494
    .line 1495
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1496
    .line 1497
    .line 1498
    const/16 v29, 0x1

    .line 1499
    .line 1500
    goto/16 :goto_1d

    .line 1501
    .line 1502
    :cond_36
    sget-object v5, Lp1/o;->f:LL1/e;

    .line 1503
    .line 1504
    invoke-virtual {v5, v0}, LL1/e;->b(Ljava/lang/String;)LF0/n;

    .line 1505
    .line 1506
    .line 1507
    move-result-object v5

    .line 1508
    move-object/from16 v21, v1

    .line 1509
    .line 1510
    const-string v1, " "

    .line 1511
    .line 1512
    move-object/from16 v44, v2

    .line 1513
    .line 1514
    const-string v2, "_"

    .line 1515
    .line 1516
    if-eqz v5, :cond_39

    .line 1517
    .line 1518
    invoke-virtual {v5}, LF0/n;->l()Ljava/util/List;

    .line 1519
    .line 1520
    .line 1521
    move-result-object v0

    .line 1522
    check-cast v0, LL1/d;

    .line 1523
    .line 1524
    const/4 v11, 0x1

    .line 1525
    invoke-virtual {v0, v11}, LL1/d;->get(I)Ljava/lang/Object;

    .line 1526
    .line 1527
    .line 1528
    move-result-object v0

    .line 1529
    check-cast v0, Ljava/lang/String;

    .line 1530
    .line 1531
    move-object/from16 v11, v27

    .line 1532
    .line 1533
    invoke-virtual {v0, v11}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 1534
    .line 1535
    .line 1536
    move-result-object v0

    .line 1537
    const-string v11, "toUpperCase(...)"

    .line 1538
    .line 1539
    invoke-static {v0, v11}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1540
    .line 1541
    .line 1542
    invoke-static {v0, v1, v2}, LL1/n;->n0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1543
    .line 1544
    .line 1545
    move-result-object v0

    .line 1546
    const-string v1, "CLASSIC"

    .line 1547
    .line 1548
    const/4 v2, 0x0

    .line 1549
    invoke-static {v0, v1, v2}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1550
    .line 1551
    .line 1552
    move-result v1

    .line 1553
    if-eqz v1, :cond_37

    .line 1554
    .line 1555
    const-string v1, "BR Classic"

    .line 1556
    .line 1557
    goto :goto_20

    .line 1558
    :cond_37
    const-string v1, "CS"

    .line 1559
    .line 1560
    invoke-static {v0, v1, v2}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1561
    .line 1562
    .line 1563
    move-result v1

    .line 1564
    if-eqz v1, :cond_38

    .line 1565
    .line 1566
    const-string v1, "CS Rank"

    .line 1567
    .line 1568
    goto :goto_20

    .line 1569
    :cond_38
    const-string v1, "BR Ranked"

    .line 1570
    .line 1571
    :goto_20
    invoke-virtual {v5}, LF0/n;->l()Ljava/util/List;

    .line 1572
    .line 1573
    .line 1574
    move-result-object v2

    .line 1575
    check-cast v2, LL1/d;

    .line 1576
    .line 1577
    const/4 v5, 0x2

    .line 1578
    invoke-virtual {v2, v5}, LL1/d;->get(I)Ljava/lang/Object;

    .line 1579
    .line 1580
    .line 1581
    move-result-object v2

    .line 1582
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1583
    .line 1584
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 1585
    .line 1586
    .line 1587
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1588
    .line 1589
    .line 1590
    const-string v1, " launched \u00b7 "

    .line 1591
    .line 1592
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1593
    .line 1594
    .line 1595
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1596
    .line 1597
    .line 1598
    const-string v1, " groups \u00b7 Unlimited"

    .line 1599
    .line 1600
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1601
    .line 1602
    .line 1603
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1604
    .line 1605
    .line 1606
    move-result-object v41

    .line 1607
    const-string v1, "run_"

    .line 1608
    .line 1609
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1610
    .line 1611
    .line 1612
    move-result-object v42

    .line 1613
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 1614
    .line 1615
    const-string v40, "RUN"

    .line 1616
    .line 1617
    move-object/from16 v35, v15

    .line 1618
    .line 1619
    move-object/from16 v36, v25

    .line 1620
    .line 1621
    move-object/from16 v37, v24

    .line 1622
    .line 1623
    move-object/from16 v38, v10

    .line 1624
    .line 1625
    move-object/from16 v39, v0

    .line 1626
    .line 1627
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1628
    .line 1629
    .line 1630
    goto/16 :goto_1f

    .line 1631
    .line 1632
    :cond_39
    move-object/from16 v5, v27

    .line 1633
    .line 1634
    move-object/from16 v27, v3

    .line 1635
    .line 1636
    sget-object v3, Lp1/o;->h:LL1/e;

    .line 1637
    .line 1638
    invoke-virtual {v3, v0}, LL1/e;->b(Ljava/lang/String;)LF0/n;

    .line 1639
    .line 1640
    .line 1641
    move-result-object v3

    .line 1642
    move-object/from16 v45, v4

    .line 1643
    .line 1644
    const-string v4, "match_"

    .line 1645
    .line 1646
    move-object/from16 v46, v8

    .line 1647
    .line 1648
    const-string v8, " started"

    .line 1649
    .line 1650
    move/from16 v47, v9

    .line 1651
    .line 1652
    const-string v9, " \u00b7 Match #"

    .line 1653
    .line 1654
    move/from16 v48, v12

    .line 1655
    .line 1656
    const-string v12, "Group "

    .line 1657
    .line 1658
    if-eqz v3, :cond_3a

    .line 1659
    .line 1660
    invoke-virtual {v3}, LF0/n;->l()Ljava/util/List;

    .line 1661
    .line 1662
    .line 1663
    move-result-object v0

    .line 1664
    check-cast v0, LL1/d;

    .line 1665
    .line 1666
    const/4 v1, 0x1

    .line 1667
    invoke-virtual {v0, v1}, LL1/d;->get(I)Ljava/lang/Object;

    .line 1668
    .line 1669
    .line 1670
    move-result-object v0

    .line 1671
    invoke-virtual {v3}, LF0/n;->l()Ljava/util/List;

    .line 1672
    .line 1673
    .line 1674
    move-result-object v1

    .line 1675
    check-cast v1, LL1/d;

    .line 1676
    .line 1677
    const/4 v5, 0x2

    .line 1678
    invoke-virtual {v1, v5}, LL1/d;->get(I)Ljava/lang/Object;

    .line 1679
    .line 1680
    .line 1681
    move-result-object v1

    .line 1682
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1683
    .line 1684
    invoke-direct {v5, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1685
    .line 1686
    .line 1687
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1688
    .line 1689
    .line 1690
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1691
    .line 1692
    .line 1693
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1694
    .line 1695
    .line 1696
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1697
    .line 1698
    .line 1699
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1700
    .line 1701
    .line 1702
    move-result-object v41

    .line 1703
    invoke-virtual {v3}, LF0/n;->l()Ljava/util/List;

    .line 1704
    .line 1705
    .line 1706
    move-result-object v0

    .line 1707
    check-cast v0, LL1/d;

    .line 1708
    .line 1709
    const/4 v1, 0x1

    .line 1710
    invoke-virtual {v0, v1}, LL1/d;->get(I)Ljava/lang/Object;

    .line 1711
    .line 1712
    .line 1713
    move-result-object v0

    .line 1714
    invoke-virtual {v3}, LF0/n;->l()Ljava/util/List;

    .line 1715
    .line 1716
    .line 1717
    move-result-object v1

    .line 1718
    check-cast v1, LL1/d;

    .line 1719
    .line 1720
    const/4 v3, 0x2

    .line 1721
    invoke-virtual {v1, v3}, LL1/d;->get(I)Ljava/lang/Object;

    .line 1722
    .line 1723
    .line 1724
    move-result-object v1

    .line 1725
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1726
    .line 1727
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1728
    .line 1729
    .line 1730
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1731
    .line 1732
    .line 1733
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1734
    .line 1735
    .line 1736
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1737
    .line 1738
    .line 1739
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1740
    .line 1741
    .line 1742
    move-result-object v42

    .line 1743
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 1744
    .line 1745
    const-string v40, "MATCH"

    .line 1746
    .line 1747
    move-object/from16 v35, v15

    .line 1748
    .line 1749
    move-object/from16 v36, v25

    .line 1750
    .line 1751
    move-object/from16 v37, v24

    .line 1752
    .line 1753
    move-object/from16 v38, v10

    .line 1754
    .line 1755
    move-object/from16 v39, v0

    .line 1756
    .line 1757
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1758
    .line 1759
    .line 1760
    goto/16 :goto_17

    .line 1761
    .line 1762
    :cond_3a
    sget-object v3, Lp1/o;->i:LL1/e;

    .line 1763
    .line 1764
    invoke-virtual {v3, v0}, LL1/e;->b(Ljava/lang/String;)LF0/n;

    .line 1765
    .line 1766
    .line 1767
    move-result-object v3

    .line 1768
    if-eqz v3, :cond_3b

    .line 1769
    .line 1770
    invoke-virtual {v3}, LF0/n;->l()Ljava/util/List;

    .line 1771
    .line 1772
    .line 1773
    move-result-object v0

    .line 1774
    check-cast v0, LL1/d;

    .line 1775
    .line 1776
    const/4 v1, 0x1

    .line 1777
    invoke-virtual {v0, v1}, LL1/d;->get(I)Ljava/lang/Object;

    .line 1778
    .line 1779
    .line 1780
    move-result-object v0

    .line 1781
    invoke-virtual {v3}, LF0/n;->l()Ljava/util/List;

    .line 1782
    .line 1783
    .line 1784
    move-result-object v1

    .line 1785
    check-cast v1, LL1/d;

    .line 1786
    .line 1787
    const/4 v5, 0x2

    .line 1788
    invoke-virtual {v1, v5}, LL1/d;->get(I)Ljava/lang/Object;

    .line 1789
    .line 1790
    .line 1791
    move-result-object v1

    .line 1792
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1793
    .line 1794
    invoke-direct {v5, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1795
    .line 1796
    .line 1797
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1798
    .line 1799
    .line 1800
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1801
    .line 1802
    .line 1803
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1804
    .line 1805
    .line 1806
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1807
    .line 1808
    .line 1809
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1810
    .line 1811
    .line 1812
    move-result-object v41

    .line 1813
    invoke-virtual {v3}, LF0/n;->l()Ljava/util/List;

    .line 1814
    .line 1815
    .line 1816
    move-result-object v0

    .line 1817
    check-cast v0, LL1/d;

    .line 1818
    .line 1819
    const/4 v1, 0x1

    .line 1820
    invoke-virtual {v0, v1}, LL1/d;->get(I)Ljava/lang/Object;

    .line 1821
    .line 1822
    .line 1823
    move-result-object v0

    .line 1824
    invoke-virtual {v3}, LF0/n;->l()Ljava/util/List;

    .line 1825
    .line 1826
    .line 1827
    move-result-object v1

    .line 1828
    check-cast v1, LL1/d;

    .line 1829
    .line 1830
    const/4 v3, 0x2

    .line 1831
    invoke-virtual {v1, v3}, LL1/d;->get(I)Ljava/lang/Object;

    .line 1832
    .line 1833
    .line 1834
    move-result-object v1

    .line 1835
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1836
    .line 1837
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1838
    .line 1839
    .line 1840
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1841
    .line 1842
    .line 1843
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1844
    .line 1845
    .line 1846
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1847
    .line 1848
    .line 1849
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1850
    .line 1851
    .line 1852
    move-result-object v42

    .line 1853
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 1854
    .line 1855
    const-string v40, "MATCH"

    .line 1856
    .line 1857
    move-object/from16 v35, v15

    .line 1858
    .line 1859
    move-object/from16 v36, v25

    .line 1860
    .line 1861
    move-object/from16 v37, v24

    .line 1862
    .line 1863
    move-object/from16 v38, v10

    .line 1864
    .line 1865
    move-object/from16 v39, v0

    .line 1866
    .line 1867
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1868
    .line 1869
    .line 1870
    goto/16 :goto_17

    .line 1871
    .line 1872
    :cond_3b
    sget-object v3, Lp1/o;->j:LL1/e;

    .line 1873
    .line 1874
    invoke-virtual {v3, v0}, LL1/e;->b(Ljava/lang/String;)LF0/n;

    .line 1875
    .line 1876
    .line 1877
    move-result-object v3

    .line 1878
    if-eqz v3, :cond_3c

    .line 1879
    .line 1880
    invoke-virtual {v3}, LF0/n;->l()Ljava/util/List;

    .line 1881
    .line 1882
    .line 1883
    move-result-object v0

    .line 1884
    check-cast v0, LL1/d;

    .line 1885
    .line 1886
    const/4 v1, 0x1

    .line 1887
    invoke-virtual {v0, v1}, LL1/d;->get(I)Ljava/lang/Object;

    .line 1888
    .line 1889
    .line 1890
    move-result-object v0

    .line 1891
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1892
    .line 1893
    invoke-direct {v4, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1894
    .line 1895
    .line 1896
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1897
    .line 1898
    .line 1899
    const-string v0, " \u00b7 Landed \u00b7 Auto navigation on"

    .line 1900
    .line 1901
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1902
    .line 1903
    .line 1904
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1905
    .line 1906
    .line 1907
    move-result-object v41

    .line 1908
    invoke-virtual {v3}, LF0/n;->l()Ljava/util/List;

    .line 1909
    .line 1910
    .line 1911
    move-result-object v0

    .line 1912
    check-cast v0, LL1/d;

    .line 1913
    .line 1914
    invoke-virtual {v0, v1}, LL1/d;->get(I)Ljava/lang/Object;

    .line 1915
    .line 1916
    .line 1917
    move-result-object v0

    .line 1918
    invoke-virtual {v3}, LF0/n;->l()Ljava/util/List;

    .line 1919
    .line 1920
    .line 1921
    move-result-object v1

    .line 1922
    check-cast v1, LL1/d;

    .line 1923
    .line 1924
    const/4 v3, 0x2

    .line 1925
    invoke-virtual {v1, v3}, LL1/d;->get(I)Ljava/lang/Object;

    .line 1926
    .line 1927
    .line 1928
    move-result-object v1

    .line 1929
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1930
    .line 1931
    const-string v5, "landed_"

    .line 1932
    .line 1933
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1934
    .line 1935
    .line 1936
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1937
    .line 1938
    .line 1939
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1940
    .line 1941
    .line 1942
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1943
    .line 1944
    .line 1945
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1946
    .line 1947
    .line 1948
    move-result-object v42

    .line 1949
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 1950
    .line 1951
    const-string v40, "INGAME"

    .line 1952
    .line 1953
    move-object/from16 v35, v15

    .line 1954
    .line 1955
    move-object/from16 v36, v25

    .line 1956
    .line 1957
    move-object/from16 v37, v24

    .line 1958
    .line 1959
    move-object/from16 v38, v10

    .line 1960
    .line 1961
    move-object/from16 v39, v0

    .line 1962
    .line 1963
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1964
    .line 1965
    .line 1966
    goto/16 :goto_17

    .line 1967
    .line 1968
    :cond_3c
    const/4 v3, 0x2

    .line 1969
    sget-object v2, Lp1/o;->k:LL1/e;

    .line 1970
    .line 1971
    invoke-virtual {v2, v0}, LL1/e;->b(Ljava/lang/String;)LF0/n;

    .line 1972
    .line 1973
    .line 1974
    move-result-object v2

    .line 1975
    if-eqz v2, :cond_3d

    .line 1976
    .line 1977
    invoke-virtual {v2}, LF0/n;->l()Ljava/util/List;

    .line 1978
    .line 1979
    .line 1980
    move-result-object v0

    .line 1981
    check-cast v0, LL1/d;

    .line 1982
    .line 1983
    const/4 v1, 0x1

    .line 1984
    invoke-virtual {v0, v1}, LL1/d;->get(I)Ljava/lang/Object;

    .line 1985
    .line 1986
    .line 1987
    move-result-object v0

    .line 1988
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1989
    .line 1990
    invoke-direct {v4, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1991
    .line 1992
    .line 1993
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1994
    .line 1995
    .line 1996
    const-string v0, " \u00b7 Finished"

    .line 1997
    .line 1998
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1999
    .line 2000
    .line 2001
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2002
    .line 2003
    .line 2004
    move-result-object v41

    .line 2005
    invoke-virtual {v2}, LF0/n;->l()Ljava/util/List;

    .line 2006
    .line 2007
    .line 2008
    move-result-object v0

    .line 2009
    check-cast v0, LL1/d;

    .line 2010
    .line 2011
    invoke-virtual {v0, v1}, LL1/d;->get(I)Ljava/lang/Object;

    .line 2012
    .line 2013
    .line 2014
    move-result-object v0

    .line 2015
    new-instance v1, Ljava/lang/StringBuilder;

    .line 2016
    .line 2017
    const-string v2, "finished_"

    .line 2018
    .line 2019
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2020
    .line 2021
    .line 2022
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2023
    .line 2024
    .line 2025
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2026
    .line 2027
    .line 2028
    move-result-object v42

    .line 2029
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 2030
    .line 2031
    const-string v40, "MATCH"

    .line 2032
    .line 2033
    move-object/from16 v35, v15

    .line 2034
    .line 2035
    move-object/from16 v36, v25

    .line 2036
    .line 2037
    move-object/from16 v37, v24

    .line 2038
    .line 2039
    move-object/from16 v38, v10

    .line 2040
    .line 2041
    move-object/from16 v39, v0

    .line 2042
    .line 2043
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2044
    .line 2045
    .line 2046
    goto/16 :goto_17

    .line 2047
    .line 2048
    :cond_3d
    sget-object v2, Lp1/o;->l:LL1/e;

    .line 2049
    .line 2050
    invoke-virtual {v2, v0}, LL1/e;->b(Ljava/lang/String;)LF0/n;

    .line 2051
    .line 2052
    .line 2053
    move-result-object v2

    .line 2054
    if-eqz v2, :cond_46

    .line 2055
    .line 2056
    new-instance v1, LL1/e;

    .line 2057
    .line 2058
    const-string v4, "sign-in failed\\s*\\((.*)\\)\\s*$"

    .line 2059
    .line 2060
    invoke-direct {v1, v4}, LL1/e;-><init>(Ljava/lang/String;)V

    .line 2061
    .line 2062
    .line 2063
    invoke-static {v1, v0}, LL1/e;->a(LL1/e;Ljava/lang/String;)LF0/n;

    .line 2064
    .line 2065
    .line 2066
    move-result-object v0

    .line 2067
    if-eqz v0, :cond_3e

    .line 2068
    .line 2069
    invoke-virtual {v0}, LF0/n;->l()Ljava/util/List;

    .line 2070
    .line 2071
    .line 2072
    move-result-object v0

    .line 2073
    check-cast v0, LL1/d;

    .line 2074
    .line 2075
    const/4 v1, 0x1

    .line 2076
    invoke-virtual {v0, v1}, LL1/d;->get(I)Ljava/lang/Object;

    .line 2077
    .line 2078
    .line 2079
    move-result-object v0

    .line 2080
    check-cast v0, Ljava/lang/String;

    .line 2081
    .line 2082
    if-eqz v0, :cond_3e

    .line 2083
    .line 2084
    invoke-virtual {v0, v5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 2085
    .line 2086
    .line 2087
    move-result-object v0

    .line 2088
    move-object/from16 v1, v35

    .line 2089
    .line 2090
    invoke-static {v0, v1}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2091
    .line 2092
    .line 2093
    goto :goto_21

    .line 2094
    :cond_3e
    const/4 v0, 0x0

    .line 2095
    :goto_21
    if-nez v0, :cond_3f

    .line 2096
    .line 2097
    move-object/from16 v0, v43

    .line 2098
    .line 2099
    :cond_3f
    new-instance v1, LL1/e;

    .line 2100
    .line 2101
    const-string v4, "http\\s*(\\d{3})"

    .line 2102
    .line 2103
    invoke-direct {v1, v4}, LL1/e;-><init>(Ljava/lang/String;)V

    .line 2104
    .line 2105
    .line 2106
    invoke-static {v1, v0}, LL1/e;->a(LL1/e;Ljava/lang/String;)LF0/n;

    .line 2107
    .line 2108
    .line 2109
    move-result-object v1

    .line 2110
    if-eqz v1, :cond_40

    .line 2111
    .line 2112
    invoke-virtual {v1}, LF0/n;->l()Ljava/util/List;

    .line 2113
    .line 2114
    .line 2115
    move-result-object v1

    .line 2116
    check-cast v1, LL1/d;

    .line 2117
    .line 2118
    const/4 v4, 0x1

    .line 2119
    invoke-virtual {v1, v4}, LL1/d;->get(I)Ljava/lang/Object;

    .line 2120
    .line 2121
    .line 2122
    move-result-object v1

    .line 2123
    check-cast v1, Ljava/lang/String;

    .line 2124
    .line 2125
    goto :goto_22

    .line 2126
    :cond_40
    const/4 v1, 0x0

    .line 2127
    :goto_22
    if-eqz v1, :cond_41

    .line 2128
    .line 2129
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2130
    .line 2131
    const-string v4, "Server rejected (HTTP "

    .line 2132
    .line 2133
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2134
    .line 2135
    .line 2136
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2137
    .line 2138
    .line 2139
    const-string v1, ")"

    .line 2140
    .line 2141
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2142
    .line 2143
    .line 2144
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2145
    .line 2146
    .line 2147
    move-result-object v0

    .line 2148
    goto :goto_25

    .line 2149
    :cond_41
    const-string v1, "banned"

    .line 2150
    .line 2151
    const/4 v4, 0x0

    .line 2152
    invoke-static {v0, v1, v4}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 2153
    .line 2154
    .line 2155
    move-result v1

    .line 2156
    if-nez v1, :cond_45

    .line 2157
    .line 2158
    const-string v1, "restricted"

    .line 2159
    .line 2160
    invoke-static {v0, v1, v4}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 2161
    .line 2162
    .line 2163
    move-result v1

    .line 2164
    if-eqz v1, :cond_42

    .line 2165
    .line 2166
    goto :goto_24

    .line 2167
    :cond_42
    const-string v1, "network"

    .line 2168
    .line 2169
    invoke-static {v0, v1, v4}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 2170
    .line 2171
    .line 2172
    move-result v1

    .line 2173
    if-nez v1, :cond_44

    .line 2174
    .line 2175
    const-string v1, "builder error"

    .line 2176
    .line 2177
    invoke-static {v0, v1, v4}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 2178
    .line 2179
    .line 2180
    move-result v1

    .line 2181
    if-nez v1, :cond_44

    .line 2182
    .line 2183
    const-string v1, "timeout"

    .line 2184
    .line 2185
    invoke-static {v0, v1, v4}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 2186
    .line 2187
    .line 2188
    move-result v0

    .line 2189
    if-eqz v0, :cond_43

    .line 2190
    .line 2191
    goto :goto_23

    .line 2192
    :cond_43
    const-string v0, "Sign-in rejected"

    .line 2193
    .line 2194
    goto :goto_25

    .line 2195
    :cond_44
    :goto_23
    const-string v0, "Network issue"

    .line 2196
    .line 2197
    goto :goto_25

    .line 2198
    :cond_45
    :goto_24
    const-string v0, "Account restricted"

    .line 2199
    .line 2200
    :goto_25
    invoke-virtual {v2}, LF0/n;->l()Ljava/util/List;

    .line 2201
    .line 2202
    .line 2203
    move-result-object v1

    .line 2204
    check-cast v1, LL1/d;

    .line 2205
    .line 2206
    const/4 v5, 0x1

    .line 2207
    invoke-virtual {v1, v5}, LL1/d;->get(I)Ljava/lang/Object;

    .line 2208
    .line 2209
    .line 2210
    move-result-object v1

    .line 2211
    new-instance v8, Ljava/lang/StringBuilder;

    .line 2212
    .line 2213
    const-string v9, "Login failed \u00b7 Group "

    .line 2214
    .line 2215
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2216
    .line 2217
    .line 2218
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2219
    .line 2220
    .line 2221
    const-string v1, " \u00b7 "

    .line 2222
    .line 2223
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2224
    .line 2225
    .line 2226
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2227
    .line 2228
    .line 2229
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2230
    .line 2231
    .line 2232
    move-result-object v41

    .line 2233
    invoke-virtual {v2}, LF0/n;->l()Ljava/util/List;

    .line 2234
    .line 2235
    .line 2236
    move-result-object v0

    .line 2237
    check-cast v0, LL1/d;

    .line 2238
    .line 2239
    invoke-virtual {v0, v5}, LL1/d;->get(I)Ljava/lang/Object;

    .line 2240
    .line 2241
    .line 2242
    move-result-object v0

    .line 2243
    new-instance v1, Ljava/lang/StringBuilder;

    .line 2244
    .line 2245
    const-string v2, "login_failed_"

    .line 2246
    .line 2247
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2248
    .line 2249
    .line 2250
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2251
    .line 2252
    .line 2253
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2254
    .line 2255
    .line 2256
    move-result-object v42

    .line 2257
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 2258
    .line 2259
    const-string v40, "ERROR"

    .line 2260
    .line 2261
    move-object/from16 v35, v15

    .line 2262
    .line 2263
    move-object/from16 v36, v25

    .line 2264
    .line 2265
    move-object/from16 v37, v24

    .line 2266
    .line 2267
    move-object/from16 v38, v10

    .line 2268
    .line 2269
    move-object/from16 v39, v0

    .line 2270
    .line 2271
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2272
    .line 2273
    .line 2274
    goto/16 :goto_17

    .line 2275
    .line 2276
    :cond_46
    sget-object v2, Lp1/o;->m:LL1/e;

    .line 2277
    .line 2278
    invoke-virtual {v2, v0}, LL1/e;->b(Ljava/lang/String;)LF0/n;

    .line 2279
    .line 2280
    .line 2281
    move-result-object v2

    .line 2282
    if-eqz v2, :cond_47

    .line 2283
    .line 2284
    invoke-virtual {v2}, LF0/n;->l()Ljava/util/List;

    .line 2285
    .line 2286
    .line 2287
    move-result-object v0

    .line 2288
    check-cast v0, LL1/d;

    .line 2289
    .line 2290
    const/4 v1, 0x1

    .line 2291
    invoke-virtual {v0, v1}, LL1/d;->get(I)Ljava/lang/Object;

    .line 2292
    .line 2293
    .line 2294
    move-result-object v0

    .line 2295
    new-instance v5, Ljava/lang/StringBuilder;

    .line 2296
    .line 2297
    invoke-direct {v5, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2298
    .line 2299
    .line 2300
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2301
    .line 2302
    .line 2303
    const-string v0, " skipped \u00b7 Login incomplete"

    .line 2304
    .line 2305
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2306
    .line 2307
    .line 2308
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2309
    .line 2310
    .line 2311
    move-result-object v41

    .line 2312
    invoke-virtual {v2}, LF0/n;->l()Ljava/util/List;

    .line 2313
    .line 2314
    .line 2315
    move-result-object v0

    .line 2316
    check-cast v0, LL1/d;

    .line 2317
    .line 2318
    invoke-virtual {v0, v1}, LL1/d;->get(I)Ljava/lang/Object;

    .line 2319
    .line 2320
    .line 2321
    move-result-object v0

    .line 2322
    new-instance v1, Ljava/lang/StringBuilder;

    .line 2323
    .line 2324
    const-string v2, "skipped_"

    .line 2325
    .line 2326
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2327
    .line 2328
    .line 2329
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2330
    .line 2331
    .line 2332
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2333
    .line 2334
    .line 2335
    move-result-object v42

    .line 2336
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 2337
    .line 2338
    const-string v40, "WARN"

    .line 2339
    .line 2340
    move-object/from16 v35, v15

    .line 2341
    .line 2342
    move-object/from16 v36, v25

    .line 2343
    .line 2344
    move-object/from16 v37, v24

    .line 2345
    .line 2346
    move-object/from16 v38, v10

    .line 2347
    .line 2348
    move-object/from16 v39, v0

    .line 2349
    .line 2350
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2351
    .line 2352
    .line 2353
    goto/16 :goto_17

    .line 2354
    .line 2355
    :cond_47
    const-string v2, "Developer Suresh is ready."

    .line 2356
    .line 2357
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 2358
    .line 2359
    .line 2360
    move-result v2

    .line 2361
    if-nez v2, :cond_48

    .line 2362
    .line 2363
    const-string v2, "MR. OPPY is ready."

    .line 2364
    .line 2365
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 2366
    .line 2367
    .line 2368
    move-result v2

    .line 2369
    if-eqz v2, :cond_49

    .line 2370
    .line 2371
    :cond_48
    const/4 v3, 0x1

    .line 2372
    goto/16 :goto_30

    .line 2373
    .line 2374
    :cond_49
    const-string v2, "Auto-reconnect OK:"

    .line 2375
    .line 2376
    const/4 v5, 0x1

    .line 2377
    invoke-static {v0, v2, v5}, LL1/n;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 2378
    .line 2379
    .line 2380
    move-result v2

    .line 2381
    if-eqz v2, :cond_4a

    .line 2382
    .line 2383
    invoke-static {v0, v11}, LL1/g;->A0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 2384
    .line 2385
    .line 2386
    move-result-object v0

    .line 2387
    invoke-static {v0}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 2388
    .line 2389
    .line 2390
    move-result-object v0

    .line 2391
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2392
    .line 2393
    .line 2394
    move-result-object v41

    .line 2395
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 2396
    .line 2397
    const-string v40, "SYNC"

    .line 2398
    .line 2399
    const-string v42, "auto_reconnect_ok"

    .line 2400
    .line 2401
    move-object/from16 v35, v15

    .line 2402
    .line 2403
    move-object/from16 v36, v25

    .line 2404
    .line 2405
    move-object/from16 v37, v24

    .line 2406
    .line 2407
    move-object/from16 v38, v10

    .line 2408
    .line 2409
    move-object/from16 v39, v0

    .line 2410
    .line 2411
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2412
    .line 2413
    .line 2414
    goto/16 :goto_17

    .line 2415
    .line 2416
    :cond_4a
    const-string v2, "Auto-reconnect:"

    .line 2417
    .line 2418
    const/4 v5, 0x1

    .line 2419
    invoke-static {v0, v2, v5}, LL1/n;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 2420
    .line 2421
    .line 2422
    move-result v2

    .line 2423
    if-eqz v2, :cond_4b

    .line 2424
    .line 2425
    invoke-static {v0, v11}, LL1/g;->A0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 2426
    .line 2427
    .line 2428
    move-result-object v0

    .line 2429
    invoke-static {v0}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 2430
    .line 2431
    .line 2432
    move-result-object v0

    .line 2433
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2434
    .line 2435
    .line 2436
    move-result-object v41

    .line 2437
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 2438
    .line 2439
    const-string v40, "WARN"

    .line 2440
    .line 2441
    const-string v42, "auto_reconnect_warn"

    .line 2442
    .line 2443
    move-object/from16 v35, v15

    .line 2444
    .line 2445
    move-object/from16 v36, v25

    .line 2446
    .line 2447
    move-object/from16 v37, v24

    .line 2448
    .line 2449
    move-object/from16 v38, v10

    .line 2450
    .line 2451
    move-object/from16 v39, v0

    .line 2452
    .line 2453
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2454
    .line 2455
    .line 2456
    goto/16 :goto_17

    .line 2457
    .line 2458
    :cond_4b
    const-string v2, "Graceful stop: waiting for live match"

    .line 2459
    .line 2460
    const/4 v5, 0x1

    .line 2461
    invoke-static {v0, v2, v5}, LL1/n;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 2462
    .line 2463
    .line 2464
    move-result v2

    .line 2465
    if-eqz v2, :cond_4c

    .line 2466
    .line 2467
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 2468
    .line 2469
    const-string v41, "Stop requested \u00b7 finishing live matches"

    .line 2470
    .line 2471
    const-string v42, "stop_requested"

    .line 2472
    .line 2473
    const-string v40, "RUN"

    .line 2474
    .line 2475
    move-object/from16 v35, v15

    .line 2476
    .line 2477
    move-object/from16 v36, v25

    .line 2478
    .line 2479
    move-object/from16 v37, v24

    .line 2480
    .line 2481
    move-object/from16 v38, v10

    .line 2482
    .line 2483
    move-object/from16 v39, v0

    .line 2484
    .line 2485
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2486
    .line 2487
    .line 2488
    goto/16 :goto_17

    .line 2489
    .line 2490
    :cond_4c
    const-string v2, "Graceful stop: finishing live match..."

    .line 2491
    .line 2492
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 2493
    .line 2494
    .line 2495
    move-result v2

    .line 2496
    if-eqz v2, :cond_4d

    .line 2497
    .line 2498
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 2499
    .line 2500
    const/16 v42, 0x0

    .line 2501
    .line 2502
    const-string v40, "RUN"

    .line 2503
    .line 2504
    const-string v41, "Finishing live match"

    .line 2505
    .line 2506
    move-object/from16 v35, v15

    .line 2507
    .line 2508
    move-object/from16 v36, v25

    .line 2509
    .line 2510
    move-object/from16 v37, v24

    .line 2511
    .line 2512
    move-object/from16 v38, v10

    .line 2513
    .line 2514
    move-object/from16 v39, v0

    .line 2515
    .line 2516
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2517
    .line 2518
    .line 2519
    goto/16 :goto_17

    .line 2520
    .line 2521
    :cond_4d
    const-string v2, "Force stopping"

    .line 2522
    .line 2523
    const/4 v5, 0x1

    .line 2524
    invoke-static {v0, v2, v5}, LL1/n;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 2525
    .line 2526
    .line 2527
    move-result v2

    .line 2528
    if-nez v2, :cond_4e

    .line 2529
    .line 2530
    const-string v2, "Stopping..."

    .line 2531
    .line 2532
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 2533
    .line 2534
    .line 2535
    move-result v2

    .line 2536
    if-eqz v2, :cond_4f

    .line 2537
    .line 2538
    :cond_4e
    const/4 v3, 0x1

    .line 2539
    goto/16 :goto_2f

    .line 2540
    .line 2541
    :cond_4f
    const-string v2, "All equip tasks completed (8/8 accepted)."

    .line 2542
    .line 2543
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 2544
    .line 2545
    .line 2546
    move-result v2

    .line 2547
    if-eqz v2, :cond_50

    .line 2548
    .line 2549
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 2550
    .line 2551
    const-string v41, "Account setup completed"

    .line 2552
    .line 2553
    const-string v42, "account_setup"

    .line 2554
    .line 2555
    const-string v40, "READY"

    .line 2556
    .line 2557
    move-object/from16 v35, v15

    .line 2558
    .line 2559
    move-object/from16 v36, v25

    .line 2560
    .line 2561
    move-object/from16 v37, v24

    .line 2562
    .line 2563
    move-object/from16 v38, v10

    .line 2564
    .line 2565
    move-object/from16 v39, v0

    .line 2566
    .line 2567
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2568
    .line 2569
    .line 2570
    goto/16 :goto_17

    .line 2571
    .line 2572
    :cond_50
    const-string v2, "^\\d+ accounts Team \\d+ ready!$"

    .line 2573
    .line 2574
    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 2575
    .line 2576
    .line 2577
    move-result-object v2

    .line 2578
    const-string v5, "compile(...)"

    .line 2579
    .line 2580
    invoke-static {v2, v5}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2581
    .line 2582
    .line 2583
    invoke-virtual {v2, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 2584
    .line 2585
    .line 2586
    move-result-object v2

    .line 2587
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 2588
    .line 2589
    .line 2590
    move-result v2

    .line 2591
    if-nez v2, :cond_53

    .line 2592
    .line 2593
    const-string v2, "^\\d+ accounts ready!$"

    .line 2594
    .line 2595
    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 2596
    .line 2597
    .line 2598
    move-result-object v2

    .line 2599
    invoke-static {v2, v5}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2600
    .line 2601
    .line 2602
    invoke-virtual {v2, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 2603
    .line 2604
    .line 2605
    move-result-object v2

    .line 2606
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 2607
    .line 2608
    .line 2609
    move-result v2

    .line 2610
    if-eqz v2, :cond_51

    .line 2611
    .line 2612
    goto :goto_26

    .line 2613
    :cond_51
    const-string v2, "accounts Team"

    .line 2614
    .line 2615
    const/4 v8, 0x1

    .line 2616
    invoke-static {v0, v2, v8}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 2617
    .line 2618
    .line 2619
    move-result v2

    .line 2620
    if-eqz v2, :cond_52

    .line 2621
    .line 2622
    const-string v37, "ready!"

    .line 2623
    .line 2624
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 2625
    .line 2626
    .line 2627
    move-result v2

    .line 2628
    invoke-virtual/range {v37 .. v37}, Ljava/lang/String;->length()I

    .line 2629
    .line 2630
    .line 2631
    move-result v8

    .line 2632
    sub-int v36, v2, v8

    .line 2633
    .line 2634
    invoke-virtual/range {v37 .. v37}, Ljava/lang/String;->length()I

    .line 2635
    .line 2636
    .line 2637
    move-result v39

    .line 2638
    const/16 v40, 0x1

    .line 2639
    .line 2640
    const/16 v38, 0x0

    .line 2641
    .line 2642
    move-object/from16 v35, v0

    .line 2643
    .line 2644
    invoke-static/range {v35 .. v40}, LL1/n;->l0(Ljava/lang/String;ILjava/lang/String;IIZ)Z

    .line 2645
    .line 2646
    .line 2647
    move-result v2

    .line 2648
    if-eqz v2, :cond_52

    .line 2649
    .line 2650
    goto/16 :goto_17

    .line 2651
    .line 2652
    :cond_52
    const-string v2, "\\s+"

    .line 2653
    .line 2654
    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 2655
    .line 2656
    .line 2657
    move-result-object v2

    .line 2658
    invoke-static {v2, v5}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2659
    .line 2660
    .line 2661
    invoke-virtual {v2, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 2662
    .line 2663
    .line 2664
    move-result-object v0

    .line 2665
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 2666
    .line 2667
    .line 2668
    move-result-object v0

    .line 2669
    const-string v1, "replaceAll(...)"

    .line 2670
    .line 2671
    invoke-static {v0, v1}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2672
    .line 2673
    .line 2674
    invoke-static {v0}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 2675
    .line 2676
    .line 2677
    move-result-object v0

    .line 2678
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2679
    .line 2680
    .line 2681
    move-result-object v0

    .line 2682
    const/16 v1, 0xb4

    .line 2683
    .line 2684
    invoke-static {v0, v1}, LL1/g;->C0(Ljava/lang/String;I)Ljava/lang/String;

    .line 2685
    .line 2686
    .line 2687
    move-result-object v41

    .line 2688
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 2689
    .line 2690
    const/16 v42, 0x0

    .line 2691
    .line 2692
    const-string v40, "INFO"

    .line 2693
    .line 2694
    move-object/from16 v35, v15

    .line 2695
    .line 2696
    move-object/from16 v36, v25

    .line 2697
    .line 2698
    move-object/from16 v37, v24

    .line 2699
    .line 2700
    move-object/from16 v38, v10

    .line 2701
    .line 2702
    move-object/from16 v39, v0

    .line 2703
    .line 2704
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2705
    .line 2706
    .line 2707
    goto/16 :goto_17

    .line 2708
    .line 2709
    :cond_53
    :goto_26
    const/16 v1, 0x20

    .line 2710
    .line 2711
    const/4 v2, 0x6

    .line 2712
    const/4 v4, 0x0

    .line 2713
    invoke-static {v0, v1, v4, v4, v2}, LL1/g;->u0(Ljava/lang/CharSequence;CIZI)I

    .line 2714
    .line 2715
    .line 2716
    move-result v1

    .line 2717
    const/4 v2, -0x1

    .line 2718
    if-ne v1, v2, :cond_54

    .line 2719
    .line 2720
    :goto_27
    const/16 v1, 0xa

    .line 2721
    .line 2722
    goto :goto_28

    .line 2723
    :cond_54
    invoke-virtual {v0, v4, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 2724
    .line 2725
    .line 2726
    move-result-object v0

    .line 2727
    const-string v1, "substring(...)"

    .line 2728
    .line 2729
    invoke-static {v0, v1}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2730
    .line 2731
    .line 2732
    goto :goto_27

    .line 2733
    :goto_28
    invoke-static {v1}, Li0/c;->j(I)V

    .line 2734
    .line 2735
    .line 2736
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 2737
    .line 2738
    .line 2739
    move-result v1

    .line 2740
    if-nez v1, :cond_56

    .line 2741
    .line 2742
    :cond_55
    :goto_29
    const/4 v0, 0x0

    .line 2743
    const/4 v3, 0x1

    .line 2744
    goto/16 :goto_2d

    .line 2745
    .line 2746
    :cond_56
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    .line 2747
    .line 2748
    .line 2749
    move-result v2

    .line 2750
    const/16 v5, 0x30

    .line 2751
    .line 2752
    invoke-static {v2, v5}, LD1/i;->f(II)I

    .line 2753
    .line 2754
    .line 2755
    move-result v5

    .line 2756
    const v8, -0x7fffffff

    .line 2757
    .line 2758
    .line 2759
    if-gez v5, :cond_5a

    .line 2760
    .line 2761
    const/4 v5, 0x1

    .line 2762
    if-ne v1, v5, :cond_57

    .line 2763
    .line 2764
    move v3, v5

    .line 2765
    const/4 v0, 0x0

    .line 2766
    goto :goto_2d

    .line 2767
    :cond_57
    const/16 v5, 0x2b

    .line 2768
    .line 2769
    if-eq v2, v5, :cond_59

    .line 2770
    .line 2771
    const/16 v5, 0x2d

    .line 2772
    .line 2773
    if-eq v2, v5, :cond_58

    .line 2774
    .line 2775
    goto :goto_29

    .line 2776
    :cond_58
    const/high16 v8, -0x80000000

    .line 2777
    .line 2778
    const/4 v2, 0x1

    .line 2779
    :goto_2a
    const/16 v19, 0x1

    .line 2780
    .line 2781
    goto :goto_2b

    .line 2782
    :cond_59
    move v2, v4

    .line 2783
    goto :goto_2a

    .line 2784
    :cond_5a
    move v2, v4

    .line 2785
    move/from16 v19, v2

    .line 2786
    .line 2787
    :goto_2b
    const v5, -0x38e38e3

    .line 2788
    .line 2789
    .line 2790
    move v11, v4

    .line 2791
    move v12, v5

    .line 2792
    move/from16 v9, v19

    .line 2793
    .line 2794
    :goto_2c
    if-ge v9, v1, :cond_5e

    .line 2795
    .line 2796
    invoke-virtual {v0, v9}, Ljava/lang/String;->charAt(I)C

    .line 2797
    .line 2798
    .line 2799
    move-result v3

    .line 2800
    const/16 v4, 0xa

    .line 2801
    .line 2802
    invoke-static {v3, v4}, Ljava/lang/Character;->digit(II)I

    .line 2803
    .line 2804
    .line 2805
    move-result v3

    .line 2806
    if-gez v3, :cond_5b

    .line 2807
    .line 2808
    goto :goto_29

    .line 2809
    :cond_5b
    if-ge v11, v12, :cond_5c

    .line 2810
    .line 2811
    if-ne v12, v5, :cond_55

    .line 2812
    .line 2813
    div-int/lit8 v12, v8, 0xa

    .line 2814
    .line 2815
    if-ge v11, v12, :cond_5c

    .line 2816
    .line 2817
    goto :goto_29

    .line 2818
    :cond_5c
    mul-int/2addr v11, v4

    .line 2819
    add-int v4, v8, v3

    .line 2820
    .line 2821
    if-ge v11, v4, :cond_5d

    .line 2822
    .line 2823
    goto :goto_29

    .line 2824
    :cond_5d
    sub-int/2addr v11, v3

    .line 2825
    const/4 v3, 0x1

    .line 2826
    add-int/2addr v9, v3

    .line 2827
    const/4 v3, 0x2

    .line 2828
    const/4 v4, 0x0

    .line 2829
    goto :goto_2c

    .line 2830
    :cond_5e
    const/4 v3, 0x1

    .line 2831
    if-eqz v2, :cond_5f

    .line 2832
    .line 2833
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2834
    .line 2835
    .line 2836
    move-result-object v0

    .line 2837
    goto :goto_2d

    .line 2838
    :cond_5f
    neg-int v0, v11

    .line 2839
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2840
    .line 2841
    .line 2842
    move-result-object v0

    .line 2843
    :goto_2d
    if-eqz v0, :cond_60

    .line 2844
    .line 2845
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 2846
    .line 2847
    .line 2848
    move-result v0

    .line 2849
    goto :goto_2e

    .line 2850
    :cond_60
    const/4 v0, 0x0

    .line 2851
    :goto_2e
    const-string v1, "Accounts generated \u00b7 "

    .line 2852
    .line 2853
    invoke-static {v1, v0}, LA/m;->d(Ljava/lang/String;I)Ljava/lang/String;

    .line 2854
    .line 2855
    .line 2856
    move-result-object v41

    .line 2857
    const-string v1, "accounts_generated_"

    .line 2858
    .line 2859
    invoke-static {v1, v0}, LA/m;->d(Ljava/lang/String;I)Ljava/lang/String;

    .line 2860
    .line 2861
    .line 2862
    move-result-object v42

    .line 2863
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 2864
    .line 2865
    const-string v40, "SYNC"

    .line 2866
    .line 2867
    move-object/from16 v35, v15

    .line 2868
    .line 2869
    move-object/from16 v36, v25

    .line 2870
    .line 2871
    move-object/from16 v37, v24

    .line 2872
    .line 2873
    move-object/from16 v38, v10

    .line 2874
    .line 2875
    move-object/from16 v39, v0

    .line 2876
    .line 2877
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2878
    .line 2879
    .line 2880
    goto :goto_32

    .line 2881
    :goto_2f
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 2882
    .line 2883
    const-string v41, "Stopping engine"

    .line 2884
    .line 2885
    const-string v42, "stopping_engine"

    .line 2886
    .line 2887
    const-string v40, "RUN"

    .line 2888
    .line 2889
    move-object/from16 v35, v15

    .line 2890
    .line 2891
    move-object/from16 v36, v25

    .line 2892
    .line 2893
    move-object/from16 v37, v24

    .line 2894
    .line 2895
    move-object/from16 v38, v10

    .line 2896
    .line 2897
    move-object/from16 v39, v0

    .line 2898
    .line 2899
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2900
    .line 2901
    .line 2902
    goto :goto_32

    .line 2903
    :goto_30
    iget-object v0, v7, Lp1/n;->a:Ljava/lang/String;

    .line 2904
    .line 2905
    const/16 v42, 0x0

    .line 2906
    .line 2907
    const-string v40, "BOOT"

    .line 2908
    .line 2909
    const-string v41, "Developer Suresh core online"

    .line 2910
    .line 2911
    move-object/from16 v35, v15

    .line 2912
    .line 2913
    move-object/from16 v36, v25

    .line 2914
    .line 2915
    move-object/from16 v37, v24

    .line 2916
    .line 2917
    move-object/from16 v38, v10

    .line 2918
    .line 2919
    move-object/from16 v39, v0

    .line 2920
    .line 2921
    invoke-static/range {v35 .. v42}, Lp1/o;->a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2922
    .line 2923
    .line 2924
    goto :goto_32

    .line 2925
    :cond_61
    :goto_31
    move-object/from16 v44, v2

    .line 2926
    .line 2927
    move-object/from16 v46, v8

    .line 2928
    .line 2929
    move/from16 v47, v9

    .line 2930
    .line 2931
    goto/16 :goto_16

    .line 2932
    .line 2933
    :goto_32
    move-object/from16 v0, p0

    .line 2934
    .line 2935
    move-object/from16 v1, v21

    .line 2936
    .line 2937
    move-object/from16 v3, v27

    .line 2938
    .line 2939
    move-object/from16 v4, v30

    .line 2940
    .line 2941
    move-object/from16 v7, v31

    .line 2942
    .line 2943
    move-object/from16 v5, v32

    .line 2944
    .line 2945
    move/from16 v11, v33

    .line 2946
    .line 2947
    move-object/from16 v2, v44

    .line 2948
    .line 2949
    move-object/from16 v21, v45

    .line 2950
    .line 2951
    move-object/from16 v8, v46

    .line 2952
    .line 2953
    move/from16 v9, v47

    .line 2954
    .line 2955
    move/from16 v12, v48

    .line 2956
    .line 2957
    move-object/from16 v27, v10

    .line 2958
    .line 2959
    goto/16 :goto_1e

    .line 2960
    .line 2961
    :cond_62
    move-object/from16 v30, v4

    .line 2962
    .line 2963
    move-object/from16 v32, v5

    .line 2964
    .line 2965
    move/from16 v33, v11

    .line 2966
    .line 2967
    move-object/from16 v10, v27

    .line 2968
    .line 2969
    const/4 v3, 0x1

    .line 2970
    const/16 v0, 0x78

    .line 2971
    .line 2972
    invoke-static {v0, v10}, Ls1/l;->b0(ILjava/util/List;)Ljava/util/List;

    .line 2973
    .line 2974
    .line 2975
    move-result-object v35

    .line 2976
    move-object/from16 v0, p0

    .line 2977
    .line 2978
    iget-object v1, v0, Lq1/f;->d:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 2979
    .line 2980
    invoke-virtual {v1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->getLastError()Ljava/lang/String;

    .line 2981
    .line 2982
    .line 2983
    move-result-object v1

    .line 2984
    if-eqz v1, :cond_63

    .line 2985
    .line 2986
    invoke-static {v1}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 2987
    .line 2988
    .line 2989
    move-result v2

    .line 2990
    if-nez v2, :cond_63

    .line 2991
    .line 2992
    goto :goto_33

    .line 2993
    :cond_63
    const/4 v1, 0x0

    .line 2994
    :goto_33
    if-nez v1, :cond_66

    .line 2995
    .line 2996
    const-string v1, "last_error"

    .line 2997
    .line 2998
    move-object/from16 v5, v32

    .line 2999
    .line 3000
    invoke-virtual {v5, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 3001
    .line 3002
    .line 3003
    move-result-object v1

    .line 3004
    invoke-static {v1}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 3005
    .line 3006
    .line 3007
    move-result v2

    .line 3008
    if-eqz v2, :cond_64

    .line 3009
    .line 3010
    const/4 v1, 0x0

    .line 3011
    :cond_64
    if-nez v1, :cond_65

    .line 3012
    .line 3013
    iget-object v1, v0, Lq1/f;->c:Lp1/u;

    .line 3014
    .line 3015
    iget-object v1, v1, Lp1/u;->d:Ljava/lang/String;

    .line 3016
    .line 3017
    :cond_65
    :goto_34
    move-object/from16 v21, v1

    .line 3018
    .line 3019
    goto :goto_35

    .line 3020
    :cond_66
    move-object/from16 v5, v32

    .line 3021
    .line 3022
    goto :goto_34

    .line 3023
    :goto_35
    invoke-virtual/range {p0 .. p0}, Lq1/f;->h()Lq1/i;

    .line 3024
    .line 3025
    .line 3026
    move-result-object v10

    .line 3027
    iget-object v1, v0, Lq1/f;->c:Lp1/u;

    .line 3028
    .line 3029
    iget-boolean v1, v1, Lp1/u;->c:Z

    .line 3030
    .line 3031
    if-eqz v1, :cond_67

    .line 3032
    .line 3033
    iget-object v1, v0, Lq1/f;->d:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 3034
    .line 3035
    invoke-virtual {v1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->getReady()Z

    .line 3036
    .line 3037
    .line 3038
    move-result v1

    .line 3039
    if-eqz v1, :cond_67

    .line 3040
    .line 3041
    move v14, v3

    .line 3042
    goto :goto_36

    .line 3043
    :cond_67
    const/4 v14, 0x0

    .line 3044
    :goto_36
    move-object/from16 v1, v30

    .line 3045
    .line 3046
    if-eqz v30, :cond_68

    .line 3047
    .line 3048
    iget v2, v1, Lp1/H;->f:I

    .line 3049
    .line 3050
    move v15, v2

    .line 3051
    goto :goto_37

    .line 3052
    :cond_68
    const/4 v15, 0x0

    .line 3053
    :goto_37
    if-eqz v1, :cond_69

    .line 3054
    .line 3055
    iget v2, v1, Lp1/H;->g:I

    .line 3056
    .line 3057
    goto :goto_38

    .line 3058
    :cond_69
    const/4 v2, 0x0

    .line 3059
    :goto_38
    if-eqz v1, :cond_6a

    .line 3060
    .line 3061
    iget v3, v1, Lp1/H;->h:I

    .line 3062
    .line 3063
    move/from16 v17, v3

    .line 3064
    .line 3065
    goto :goto_39

    .line 3066
    :cond_6a
    const/16 v17, 0x0

    .line 3067
    .line 3068
    :goto_39
    if-eqz v1, :cond_6b

    .line 3069
    .line 3070
    iget-object v9, v1, Lp1/H;->i:Ljava/lang/Double;

    .line 3071
    .line 3072
    goto :goto_3a

    .line 3073
    :cond_6b
    const/4 v9, 0x0

    .line 3074
    :goto_3a
    if-eqz v1, :cond_6c

    .line 3075
    .line 3076
    iget-object v1, v1, Lp1/H;->k:Ljava/util/List;

    .line 3077
    .line 3078
    if-eqz v1, :cond_6c

    .line 3079
    .line 3080
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 3081
    .line 3082
    .line 3083
    move-result v1

    .line 3084
    move/from16 v19, v1

    .line 3085
    .line 3086
    goto :goto_3b

    .line 3087
    :cond_6c
    const/16 v19, 0x0

    .line 3088
    .line 3089
    :goto_3b
    const-string v1, "pending_count"

    .line 3090
    .line 3091
    invoke-virtual {v5, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 3092
    .line 3093
    .line 3094
    move-result v25

    .line 3095
    const/16 v38, 0x0

    .line 3096
    .line 3097
    const/16 v39, 0x0

    .line 3098
    .line 3099
    const-string v36, "\n"

    .line 3100
    .line 3101
    const/16 v37, 0x0

    .line 3102
    .line 3103
    const/16 v40, 0x3e

    .line 3104
    .line 3105
    invoke-static/range {v35 .. v40}, Ls1/l;->U(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 3106
    .line 3107
    .line 3108
    move-result-object v22

    .line 3109
    const/16 v30, 0x0

    .line 3110
    .line 3111
    const/16 v31, 0x0

    .line 3112
    .line 3113
    const/16 v24, 0x0

    .line 3114
    .line 3115
    const/16 v27, 0x0

    .line 3116
    .line 3117
    const/16 v28, 0x0

    .line 3118
    .line 3119
    const/16 v29, 0x0

    .line 3120
    .line 3121
    const v32, 0x1f2000

    .line 3122
    .line 3123
    .line 3124
    move/from16 v11, v33

    .line 3125
    .line 3126
    move/from16 v12, v18

    .line 3127
    .line 3128
    move/from16 v13, v34

    .line 3129
    .line 3130
    move/from16 v16, v2

    .line 3131
    .line 3132
    move-object/from16 v18, v9

    .line 3133
    .line 3134
    move/from16 v23, v6

    .line 3135
    .line 3136
    invoke-static/range {v10 .. v32}, Lq1/i;->a(Lq1/i;ZZZZIIILjava/lang/Double;IILjava/lang/String;Ljava/lang/String;IIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)Lq1/i;

    .line 3137
    .line 3138
    .line 3139
    move-result-object v1

    .line 3140
    invoke-virtual {v0, v1}, Lq1/f;->l(Lq1/i;)V

    .line 3141
    .line 3142
    .line 3143
    return-void
.end method

.method public final l(Lq1/i;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lq1/f;->h:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
