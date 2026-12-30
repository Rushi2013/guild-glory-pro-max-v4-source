.class public final LE0/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LE0/e;


# instance fields
.field public final a:LE0/a;

.field public final b:LE0/q;

.field public final c:Ly/s;

.field public final d:LE0/i;

.field public final e:LA/Z;


# direct methods
.method public constructor <init>(LE0/a;LE0/b;)V
    .locals 5

    .line 1
    sget-object v0, LE0/g;->a:Ly/s;

    .line 2
    .line 3
    new-instance v1, LE0/i;

    .line 4
    .line 5
    sget-object v2, LE0/g;->a:Ly/s;

    .line 6
    .line 7
    sget-object v2, Lv1/j;->d:Lv1/j;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    sget-object v3, LH0/i;->a:LN1/d;

    .line 13
    .line 14
    sget-object v4, LE0/i;->a:LE0/h;

    .line 15
    .line 16
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {v4, v3}, LY/d;->g0(Lv1/g;Lv1/i;)Lv1/i;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-interface {v3, v2}, Lv1/i;->o(Lv1/i;)Lv1/i;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    new-instance v3, LM1/l0;

    .line 28
    .line 29
    const/4 v4, 0x0

    .line 30
    invoke-direct {v3, v4}, LM1/X;-><init>(LM1/U;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v2, v3}, Lv1/i;->o(Lv1/i;)Lv1/i;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-static {v2}, LM1/x;->a(Lv1/i;)LR1/d;

    .line 38
    .line 39
    .line 40
    new-instance v2, LA/Z;

    .line 41
    .line 42
    const/4 v3, 0x3

    .line 43
    invoke-direct {v2, v3}, LA/Z;-><init>(I)V

    .line 44
    .line 45
    .line 46
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, LE0/f;->a:LE0/a;

    .line 50
    .line 51
    iput-object p2, p0, LE0/f;->b:LE0/q;

    .line 52
    .line 53
    iput-object v0, p0, LE0/f;->c:Ly/s;

    .line 54
    .line 55
    iput-object v1, p0, LE0/f;->d:LE0/i;

    .line 56
    .line 57
    iput-object v2, p0, LE0/f;->e:LA/Z;

    .line 58
    .line 59
    new-instance p1, LA/h0;

    .line 60
    .line 61
    const/4 p2, 0x1

    .line 62
    invoke-direct {p1, p2, p0}, LA/h0;-><init>(ILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method


# virtual methods
.method public final a(LE0/s;)LE0/t;
    .locals 6

    .line 1
    iget-object v0, p0, LE0/f;->c:Ly/s;

    .line 2
    .line 3
    iget-object v1, v0, Ly/s;->e:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, LE0/a;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    iget-object v2, v0, Ly/s;->f:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v2, LD0/b;

    .line 11
    .line 12
    invoke-virtual {v2, p1}, LD0/b;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, LE0/t;

    .line 17
    .line 18
    if-eqz v2, :cond_2

    .line 19
    .line 20
    iget-boolean v3, v2, LE0/t;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 21
    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    monitor-exit v1

    .line 25
    goto/16 :goto_7

    .line 26
    .line 27
    :cond_0
    :try_start_1
    iget-object v2, v0, Ly/s;->f:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v2, LD0/b;

    .line 30
    .line 31
    iget-object v3, v2, LD0/b;->e:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v3, LE0/a;

    .line 34
    .line 35
    monitor-enter v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 36
    :try_start_2
    iget-object v4, v2, LD0/b;->f:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v4, Ljava/util/HashMap;

    .line 39
    .line 40
    invoke-virtual {v4, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    iget-object v5, v2, LD0/b;->g:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v5, Ljava/util/LinkedHashSet;

    .line 47
    .line 48
    invoke-virtual {v5, p1}, Ljava/util/AbstractCollection;->remove(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    if-eqz v4, :cond_1

    .line 52
    .line 53
    invoke-virtual {v2}, LD0/b;->e()I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    add-int/lit8 v5, v5, -0x1

    .line 58
    .line 59
    iput v5, v2, LD0/b;->b:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catchall_0
    move-exception p1

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    :goto_0
    :try_start_3
    monitor-exit v3

    .line 65
    check-cast v4, LE0/t;

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :catchall_1
    move-exception p1

    .line 69
    goto/16 :goto_9

    .line 70
    .line 71
    :goto_1
    monitor-exit v3

    .line 72
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 73
    :cond_2
    :goto_2
    monitor-exit v1

    .line 74
    :try_start_4
    iget-object v1, p0, LE0/f;->d:LE0/i;

    .line 75
    .line 76
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    iget-object v1, p0, LE0/f;->e:LA/Z;

    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    iget-object v2, p1, LE0/s;->a:LE0/r;

    .line 85
    .line 86
    if-nez v2, :cond_3

    .line 87
    .line 88
    const/4 v3, 0x1

    .line 89
    goto :goto_3

    .line 90
    :cond_3
    instance-of v3, v2, LE0/c;

    .line 91
    .line 92
    :goto_3
    iget-object v1, v1, LA/Z;->e:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v1, LE0/a;

    .line 95
    .line 96
    iget v4, p1, LE0/s;->c:I

    .line 97
    .line 98
    iget-object v5, p1, LE0/s;->b:LE0/l;

    .line 99
    .line 100
    if-eqz v3, :cond_4

    .line 101
    .line 102
    iget v1, v1, LE0/a;->d:I

    .line 103
    .line 104
    packed-switch v1, :pswitch_data_0

    .line 105
    .line 106
    .line 107
    const/4 v1, 0x0

    .line 108
    invoke-static {v1, v5, v4}, LE0/a;->g(Ljava/lang/String;LE0/l;I)Landroid/graphics/Typeface;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    goto :goto_4

    .line 113
    :pswitch_0
    const/4 v1, 0x0

    .line 114
    invoke-static {v1, v5, v4}, LE0/a;->f(Ljava/lang/String;LE0/l;I)Landroid/graphics/Typeface;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    goto :goto_4

    .line 119
    :cond_4
    instance-of v3, v2, LE0/n;

    .line 120
    .line 121
    if-eqz v3, :cond_5

    .line 122
    .line 123
    check-cast v2, LE0/n;

    .line 124
    .line 125
    invoke-virtual {v1, v2, v5, v4}, LE0/a;->h(LE0/n;LE0/l;I)Landroid/graphics/Typeface;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    :goto_4
    new-instance v2, LE0/t;

    .line 130
    .line 131
    invoke-direct {v2, v1}, LE0/t;-><init>(Landroid/graphics/Typeface;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 132
    .line 133
    .line 134
    goto :goto_5

    .line 135
    :cond_5
    const/4 v1, 0x0

    .line 136
    move-object v2, v1

    .line 137
    :goto_5
    if-eqz v2, :cond_7

    .line 138
    .line 139
    iget-object v1, v0, Ly/s;->e:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast v1, LE0/a;

    .line 142
    .line 143
    monitor-enter v1

    .line 144
    :try_start_5
    iget-object v3, v0, Ly/s;->f:Ljava/lang/Object;

    .line 145
    .line 146
    check-cast v3, LD0/b;

    .line 147
    .line 148
    invoke-virtual {v3, p1}, LD0/b;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    if-nez v3, :cond_6

    .line 153
    .line 154
    iget-boolean v3, v2, LE0/t;->e:Z

    .line 155
    .line 156
    if-eqz v3, :cond_6

    .line 157
    .line 158
    iget-object v0, v0, Ly/s;->f:Ljava/lang/Object;

    .line 159
    .line 160
    check-cast v0, LD0/b;

    .line 161
    .line 162
    invoke-virtual {v0, p1, v2}, LD0/b;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 163
    .line 164
    .line 165
    goto :goto_6

    .line 166
    :catchall_2
    move-exception p1

    .line 167
    goto :goto_8

    .line 168
    :cond_6
    :goto_6
    monitor-exit v1

    .line 169
    :goto_7
    return-object v2

    .line 170
    :goto_8
    monitor-exit v1

    .line 171
    throw p1

    .line 172
    :cond_7
    :try_start_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 173
    .line 174
    const-string v0, "Could not load font"

    .line 175
    .line 176
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    throw p1
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 180
    :catch_0
    move-exception p1

    .line 181
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 182
    .line 183
    const-string v1, "Could not load font"

    .line 184
    .line 185
    invoke-direct {v0, v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 186
    .line 187
    .line 188
    throw v0

    .line 189
    :goto_9
    monitor-exit v1

    .line 190
    throw p1

    .line 191
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public final b(LE0/r;LE0/l;II)LE0/t;
    .locals 7

    .line 1
    new-instance v6, LE0/s;

    .line 2
    .line 3
    iget-object v0, p0, LE0/f;->b:LE0/q;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, p2}, LE0/q;->a(LE0/l;)LE0/l;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    iget-object p2, p0, LE0/f;->a:LE0/a;

    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    const/4 v5, 0x0

    .line 18
    move-object v0, v6

    .line 19
    move-object v1, p1

    .line 20
    move v3, p3

    .line 21
    move v4, p4

    .line 22
    invoke-direct/range {v0 .. v5}, LE0/s;-><init>(LE0/r;LE0/l;IILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v6}, LE0/f;->a(LE0/s;)LE0/t;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method
