.class public final LA/a0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LA/b0;


# direct methods
.method public synthetic constructor <init>(LA/b0;I)V
    .locals 0

    .line 1
    iput p2, p0, LA/a0;->e:I

    iput-object p1, p0, LA/a0;->f:LA/b0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, LA/a0;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LA/a0;->f:LA/b0;

    .line 7
    .line 8
    invoke-virtual {v0}, LA/b0;->d()V

    .line 9
    .line 10
    .line 11
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 12
    .line 13
    return-object v0

    .line 14
    :pswitch_0
    iget-object v0, p0, LA/a0;->f:LA/b0;

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    invoke-virtual {v0, v1}, LA/b0;->b(Z)V

    .line 18
    .line 19
    .line 20
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 21
    .line 22
    return-object v0

    .line 23
    :pswitch_1
    iget-object v0, p0, LA/a0;->f:LA/b0;

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-virtual {v0, v1}, LA/b0;->f(Z)V

    .line 27
    .line 28
    .line 29
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 30
    .line 31
    return-object v0

    .line 32
    :pswitch_2
    iget-object v0, p0, LA/a0;->f:LA/b0;

    .line 33
    .line 34
    invoke-virtual {v0}, LA/b0;->l()V

    .line 35
    .line 36
    .line 37
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 38
    .line 39
    return-object v0

    .line 40
    :pswitch_3
    iget-object v0, p0, LA/a0;->f:LA/b0;

    .line 41
    .line 42
    invoke-virtual {v0}, LA/b0;->m()V

    .line 43
    .line 44
    .line 45
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 46
    .line 47
    return-object v0

    .line 48
    :pswitch_4
    iget-object v0, p0, LA/a0;->f:LA/b0;

    .line 49
    .line 50
    invoke-virtual {v0}, LA/b0;->l()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, LA/b0;->k()V

    .line 54
    .line 55
    .line 56
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 57
    .line 58
    return-object v0

    .line 59
    :pswitch_5
    iget-object v0, p0, LA/a0;->f:LA/b0;

    .line 60
    .line 61
    invoke-virtual {v0}, LA/b0;->d()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, LA/b0;->k()V

    .line 65
    .line 66
    .line 67
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 68
    .line 69
    return-object v0

    .line 70
    :pswitch_6
    const/4 v0, 0x1

    .line 71
    iget-object v1, p0, LA/a0;->f:LA/b0;

    .line 72
    .line 73
    invoke-virtual {v1, v0}, LA/b0;->b(Z)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1}, LA/b0;->k()V

    .line 77
    .line 78
    .line 79
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 80
    .line 81
    return-object v0

    .line 82
    nop

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
