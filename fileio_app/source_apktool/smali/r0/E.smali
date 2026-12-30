.class public final Lr0/E;
.super Lx1/c;
.source "SourceFile"


# instance fields
.field public g:Lr0/I;

.field public h:Lj/s;

.field public i:LO1/a;

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:Lr0/I;

.field public l:I


# direct methods
.method public constructor <init>(Lr0/I;Lx1/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr0/E;->k:Lr0/I;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lx1/c;-><init>(Lv1/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, Lr0/E;->j:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lr0/E;->l:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lr0/E;->l:I

    .line 9
    .line 10
    iget-object p1, p0, Lr0/E;->k:Lr0/I;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Lr0/I;->d(Lx1/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
