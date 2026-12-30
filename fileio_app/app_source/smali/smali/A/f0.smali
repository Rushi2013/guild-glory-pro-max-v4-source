.class public final LA/f0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lo/o;

.field public final synthetic g:LA/b0;


# direct methods
.method public synthetic constructor <init>(Lo/o;LA/b0;I)V
    .locals 0

    .line 1
    iput p3, p0, LA/f0;->e:I

    iput-object p1, p0, LA/f0;->f:Lo/o;

    iput-object p2, p0, LA/f0;->g:LA/b0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, LA/f0;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LA/f0;->g:LA/b0;

    .line 7
    .line 8
    invoke-virtual {v0}, LA/b0;->m()V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lo/l;->a:Lo/l;

    .line 12
    .line 13
    iget-object v1, p0, LA/f0;->f:Lo/o;

    .line 14
    .line 15
    iget-object v1, v1, Lo/o;->a:LG/j0;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 21
    .line 22
    return-object v0

    .line 23
    :pswitch_0
    iget-object v0, p0, LA/f0;->g:LA/b0;

    .line 24
    .line 25
    invoke-virtual {v0}, LA/b0;->l()V

    .line 26
    .line 27
    .line 28
    sget-object v0, Lo/l;->a:Lo/l;

    .line 29
    .line 30
    iget-object v1, p0, LA/f0;->f:Lo/o;

    .line 31
    .line 32
    iget-object v1, v1, Lo/o;->a:LG/j0;

    .line 33
    .line 34
    invoke-virtual {v1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 38
    .line 39
    return-object v0

    .line 40
    :pswitch_1
    iget-object v0, p0, LA/f0;->g:LA/b0;

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    invoke-virtual {v0, v1}, LA/b0;->b(Z)V

    .line 44
    .line 45
    .line 46
    sget-object v0, Lo/l;->a:Lo/l;

    .line 47
    .line 48
    iget-object v1, p0, LA/f0;->f:Lo/o;

    .line 49
    .line 50
    iget-object v1, v1, Lo/o;->a:LG/j0;

    .line 51
    .line 52
    invoke-virtual {v1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 56
    .line 57
    return-object v0

    .line 58
    :pswitch_2
    iget-object v0, p0, LA/f0;->g:LA/b0;

    .line 59
    .line 60
    invoke-virtual {v0}, LA/b0;->d()V

    .line 61
    .line 62
    .line 63
    sget-object v0, Lo/l;->a:Lo/l;

    .line 64
    .line 65
    iget-object v1, p0, LA/f0;->f:Lo/o;

    .line 66
    .line 67
    iget-object v1, v1, Lo/o;->a:LG/j0;

    .line 68
    .line 69
    invoke-virtual {v1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 73
    .line 74
    return-object v0

    .line 75
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
