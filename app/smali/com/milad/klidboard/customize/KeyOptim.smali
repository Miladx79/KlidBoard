.class public Lcom/milad/klidboard/customize/KeyOptim;
.super Landroid/app/Activity;
.source "KeyOptim.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 17

    invoke-super/range {p0 .. p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    const v1, 0x7f030002

    move-object/from16 v0, p0

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/customize/KeyOptim;->setContentView(I)V

    invoke-static/range {p0 .. p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v12

    const-string v1, "mkeyfont"

    const/4 v2, 0x0

    invoke-interface {v12, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v13

    const-string v1, "mkeyfontsize"

    const/16 v2, 0x12

    invoke-interface {v12, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v14

    const-string v1, "mbgcnum"

    const/4 v2, 0x1

    invoke-interface {v12, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v15

    const-string v1, "mbgcaction"

    const/4 v2, 0x1

    invoke-interface {v12, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v16

    const v1, 0x7f0d0053

    move-object/from16 v0, p0

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/customize/KeyOptim;->findViewById(I)Landroid/view/View;

    move-result-object v1

    move-object v7, v1

    check-cast v7, Landroid/widget/Spinner;

    const v1, 0x7f0d0056

    move-object/from16 v0, p0

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/customize/KeyOptim;->findViewById(I)Landroid/view/View;

    move-result-object v1

    move-object v8, v1

    check-cast v8, Landroid/widget/CheckBox;

    const v1, 0x7f0d0057

    move-object/from16 v0, p0

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/customize/KeyOptim;->findViewById(I)Landroid/view/View;

    move-result-object v1

    move-object v9, v1

    check-cast v9, Landroid/widget/CheckBox;

    const v1, 0x7f0d0055

    move-object/from16 v0, p0

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/customize/KeyOptim;->findViewById(I)Landroid/view/View;

    move-result-object v1

    move-object v10, v1

    check-cast v10, Landroid/widget/SeekBar;

    const v1, 0x7f0d0054

    move-object/from16 v0, p0

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/customize/KeyOptim;->findViewById(I)Landroid/view/View;

    move-result-object v1

    move-object v11, v1

    check-cast v11, Landroid/widget/TextView;

    new-instance v6, Lcom/milad/klidboard/customize/q;

    move-object/from16 v0, p0

    invoke-direct {v6, v0}, Lcom/milad/klidboard/customize/q;-><init>(Landroid/content/Context;)V

    new-instance v1, Lcom/milad/klidboard/customize/r;

    const v4, 0x7f03001c

    iget-object v5, v6, Lcom/milad/klidboard/customize/q;->a:[Ljava/lang/String;

    move-object/from16 v2, p0

    move-object/from16 v3, p0

    invoke-direct/range {v1 .. v6}, Lcom/milad/klidboard/customize/r;-><init>(Lcom/milad/klidboard/customize/KeyOptim;Landroid/content/Context;I[Ljava/lang/String;Lcom/milad/klidboard/customize/q;)V

    const v2, 0x1090009

    invoke-virtual {v1, v2}, Landroid/widget/ArrayAdapter;->setDropDownViewResource(I)V

    invoke-virtual {v7, v1}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    new-instance v1, Lcom/milad/klidboard/customize/s;

    move-object/from16 v0, p0

    invoke-direct {v1, v0, v12, v11}, Lcom/milad/klidboard/customize/s;-><init>(Lcom/milad/klidboard/customize/KeyOptim;Landroid/content/SharedPreferences;Landroid/widget/TextView;)V

    invoke-virtual {v7, v1}, Landroid/widget/Spinner;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    new-instance v1, Lcom/milad/klidboard/customize/t;

    move-object/from16 v0, p0

    invoke-direct {v1, v0, v12}, Lcom/milad/klidboard/customize/t;-><init>(Lcom/milad/klidboard/customize/KeyOptim;Landroid/content/SharedPreferences;)V

    invoke-virtual {v8, v1}, Landroid/widget/CheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    new-instance v1, Lcom/milad/klidboard/customize/u;

    move-object/from16 v0, p0

    invoke-direct {v1, v0, v12}, Lcom/milad/klidboard/customize/u;-><init>(Lcom/milad/klidboard/customize/KeyOptim;Landroid/content/SharedPreferences;)V

    invoke-virtual {v9, v1}, Landroid/widget/CheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    new-instance v1, Lcom/milad/klidboard/customize/v;

    move-object/from16 v0, p0

    invoke-direct {v1, v0, v12, v11}, Lcom/milad/klidboard/customize/v;-><init>(Lcom/milad/klidboard/customize/KeyOptim;Landroid/content/SharedPreferences;Landroid/widget/TextView;)V

    invoke-virtual {v10, v1}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    invoke-virtual {v7, v13}, Landroid/widget/Spinner;->setSelection(I)V

    invoke-virtual {v10, v14}, Landroid/widget/SeekBar;->setProgress(I)V

    move/from16 v0, v16

    invoke-virtual {v9, v0}, Landroid/widget/CheckBox;->setChecked(Z)V

    invoke-virtual {v8, v15}, Landroid/widget/CheckBox;->setChecked(Z)V

    const v1, 0x7f0d0012

    move-object/from16 v0, p0

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/customize/KeyOptim;->findViewById(I)Landroid/view/View;

    move-result-object v1

    new-instance v2, Lcom/milad/klidboard/customize/w;

    move-object/from16 v0, p0

    invoke-direct {v2, v0}, Lcom/milad/klidboard/customize/w;-><init>(Lcom/milad/klidboard/customize/KeyOptim;)V

    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method
