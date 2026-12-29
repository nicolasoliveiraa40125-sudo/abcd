package com.cavernas;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class EspreitadorModel<T extends Espreitador> extends HierarchicalModel<T> {
    private final ModelPart root, quadril, barriga, peito, pescoco, cabeca, queixo;
    private final ModelPart[] ombro = new ModelPart[2], cotovelo = new ModelPart[2], perna = new ModelPart[2], joelho = new ModelPart[2], pe = new ModelPart[2];

    public EspreitadorModel(ModelPart root) {
        this.root = root;
        quadril = root.getChild("quadril"); barriga = quadril.getChild("barriga"); peito = barriga.getChild("peito");
        pescoco = peito.getChild("pescoco"); cabeca = pescoco.getChild("cabeca"); queixo = cabeca.getChild("queixo");
        String[] l = {"E", "D"};
        for (int i = 0; i < 2; i++) {
            ombro[i] = peito.getChild("ombro" + l[i]); cotovelo[i] = ombro[i].getChild("cotovelo" + l[i]);
            perna[i] = quadril.getChild("perna" + l[i]); joelho[i] = perna[i].getChild("joelho" + l[i]); pe[i] = joelho[i].getChild("pe" + l[i]);
        }
    }

    public static LayerDefinition criarPai() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition raiz = mesh.getRoot();
        PartDefinition p1 = raiz.addOrReplaceChild("quadril", CubeListBuilder.create().texOffs(0,0).addBox(-4.000F,-1.500F,-2.500F,8.000F,3.000F,5.000F), PartPose.offsetAndRotation(0.000F,12.200F,0.000F,0.000F,0.000F,0.000F));
        PartDefinition p2 = p1.addOrReplaceChild("barriga", CubeListBuilder.create().texOffs(27,0).addBox(-3.500F,-4.500F,-2.250F,7.000F,5.000F,4.500F), PartPose.offsetAndRotation(0.000F,-1.000F,0.000F,0.250F,0.000F,0.000F));
        PartDefinition p3 = p2.addOrReplaceChild("peito", CubeListBuilder.create().texOffs(51,0).addBox(-6.000F,-8.000F,-3.500F,12.000F,8.000F,7.000F).texOffs(90,0).addBox(-6.300F,-9.000F,-3.700F,5.000F,4.000F,8.000F).texOffs(117,0).addBox(1.300F,-9.000F,-3.700F,5.000F,4.000F,8.000F), PartPose.offsetAndRotation(0.000F,-4.000F,0.000F,0.200F,0.000F,0.000F));
        PartDefinition p4 = p3.addOrReplaceChild("cristal0", CubeListBuilder.create().texOffs(144,0).addBox(-1.000F,-6.000F,-1.000F,2.000F,6.000F,2.000F).texOffs(153,0).addBox(-0.500F,-8.000F,-0.500F,1.000F,2.000F,1.000F), PartPose.offsetAndRotation(-3.000F,-8.000F,4.000F,-0.500F,0.000F,0.300F));
        PartDefinition p5 = p3.addOrReplaceChild("cristal1", CubeListBuilder.create().texOffs(158,0).addBox(-1.250F,-8.000F,-1.250F,2.500F,8.000F,2.500F).texOffs(169,0).addBox(-0.625F,-10.500F,-0.625F,1.250F,2.500F,1.250F), PartPose.offsetAndRotation(1.000F,-7.000F,5.000F,-0.800F,0.000F,-0.150F));
        PartDefinition p6 = p3.addOrReplaceChild("cristal2", CubeListBuilder.create().texOffs(175,0).addBox(-1.000F,-5.000F,-1.000F,2.000F,5.000F,2.000F).texOffs(184,0).addBox(-0.500F,-7.000F,-0.500F,1.000F,2.000F,1.000F), PartPose.offsetAndRotation(4.000F,-6.000F,4.000F,-0.600F,0.000F,-0.400F));
        PartDefinition p7 = p3.addOrReplaceChild("cristal3", CubeListBuilder.create().texOffs(189,0).addBox(-0.800F,-4.000F,-0.800F,1.600F,4.000F,1.600F).texOffs(197,0).addBox(-0.400F,-5.600F,-0.400F,0.800F,1.600F,0.800F), PartPose.offsetAndRotation(-2.000F,-3.000F,4.000F,-1.000F,0.000F,0.200F));
        PartDefinition p8 = p3.addOrReplaceChild("cristal4", CubeListBuilder.create().texOffs(202,0).addBox(-0.700F,-3.000F,-0.700F,1.400F,3.000F,1.400F).texOffs(209,0).addBox(-0.350F,-4.400F,-0.350F,0.700F,1.400F,0.700F), PartPose.offsetAndRotation(3.000F,-2.000F,4.000F,-1.100F,0.000F,-0.300F));
        PartDefinition p9 = p3.addOrReplaceChild("pescoco", CubeListBuilder.create().texOffs(213,0).addBox(-2.000F,-3.000F,-3.000F,4.000F,4.000F,4.000F), PartPose.offsetAndRotation(0.000F,-7.000F,-3.000F,-0.150F,0.000F,0.000F));
        PartDefinition p10 = p9.addOrReplaceChild("cabeca", CubeListBuilder.create().texOffs(0,16).addBox(-4.000F,-5.000F,-5.500F,8.000F,6.000F,7.000F).texOffs(31,16).addBox(-4.500F,-5.600F,-6.250F,9.000F,2.000F,2.500F).texOffs(55,16).addBox(-3.200F,-3.600F,-5.700F,2.400F,1.600F,0.300F).texOffs(62,16).addBox(-2.750F,-3.100F,-5.900F,1.500F,0.800F,0.300F).texOffs(67,16).addBox(0.800F,-3.600F,-5.700F,2.400F,1.600F,0.300F).texOffs(74,16).addBox(1.250F,-3.100F,-5.900F,1.500F,0.800F,0.300F).texOffs(79,16).addBox(-2.900F,0.700F,-5.400F,0.800F,1.600F,0.800F).texOffs(84,16).addBox(-1.200F,0.700F,-5.400F,0.800F,1.600F,0.800F).texOffs(89,16).addBox(0.400F,0.700F,-5.400F,0.800F,1.600F,0.800F).texOffs(94,16).addBox(2.100F,0.700F,-5.400F,0.800F,1.600F,0.800F), PartPose.offsetAndRotation(0.000F,-2.000F,-2.000F,-0.200F,0.000F,0.000F));
        PartDefinition p11 = p10.addOrReplaceChild("queixo", CubeListBuilder.create().texOffs(99,16).addBox(-3.000F,0.700F,-5.000F,6.000F,0.400F,5.000F).texOffs(122,16).addBox(-3.500F,1.000F,-5.500F,7.000F,2.000F,6.000F).texOffs(149,16).addBox(-3.200F,-0.500F,-5.400F,0.800F,1.800F,0.800F).texOffs(154,16).addBox(-2.000F,-0.500F,-5.400F,0.800F,1.800F,0.800F).texOffs(159,16).addBox(1.200F,-0.500F,-5.400F,0.800F,1.800F,0.800F).texOffs(164,16).addBox(2.400F,-0.500F,-5.400F,0.800F,1.800F,0.800F), PartPose.offsetAndRotation(0.000F,1.000F,0.000F,0.080F,0.000F,0.000F));
        PartDefinition p12 = p10.addOrReplaceChild("chifreE", CubeListBuilder.create().texOffs(169,16).addBox(-0.750F,-2.500F,-0.750F,1.500F,5.000F,1.500F), PartPose.offsetAndRotation(-3.500F,-6.000F,0.000F,-0.600F,0.000F,-0.400F));
        PartDefinition p13 = p10.addOrReplaceChild("chifreD", CubeListBuilder.create().texOffs(176,16).addBox(-0.750F,-2.500F,-0.750F,1.500F,5.000F,1.500F), PartPose.offsetAndRotation(3.500F,-6.000F,0.000F,-0.600F,0.000F,0.400F));
        PartDefinition p14 = p3.addOrReplaceChild("ombroE", CubeListBuilder.create().texOffs(183,16).addBox(-2.200F,-1.750F,-2.400F,4.400F,3.500F,4.800F).texOffs(203,16).addBox(-1.500F,0.000F,-1.600F,3.000F,8.000F,3.200F), PartPose.offsetAndRotation(-7.800F,-6.500F,0.000F,-0.450F,0.000F,0.100F));
        PartDefinition p15 = p14.addOrReplaceChild("cotoveloE", CubeListBuilder.create().texOffs(217,16).addBox(-1.300F,-1.300F,-1.400F,2.600F,2.600F,3.600F).texOffs(231,16).addBox(-2.000F,0.250F,-2.100F,4.000F,7.500F,4.200F), PartPose.offsetAndRotation(0.000F,8.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p16 = p15.addOrReplaceChild("maoE", CubeListBuilder.create().texOffs(0,30).addBox(-1.800F,-0.400F,-1.500F,3.600F,2.400F,3.000F), PartPose.offsetAndRotation(0.000F,8.000F,0.000F,0.150F,0.000F,0.000F));
        PartDefinition p17 = p16.addOrReplaceChild("dedoE0", CubeListBuilder.create().texOffs(15,30).addBox(-0.450F,0.000F,-0.450F,0.900F,2.000F,0.900F), PartPose.offsetAndRotation(-1.200F,2.000F,-0.500F,-0.150F,0.000F,0.150F));
        PartDefinition p18 = p17.addOrReplaceChild("pontaE0", CubeListBuilder.create().texOffs(20,30).addBox(-0.300F,-0.100F,-0.300F,0.600F,2.000F,0.600F), PartPose.offsetAndRotation(0.000F,2.000F,0.000F,-0.500F,0.000F,0.000F));
        PartDefinition p19 = p16.addOrReplaceChild("dedoE1", CubeListBuilder.create().texOffs(24,30).addBox(-0.450F,0.000F,-0.450F,0.900F,2.000F,0.900F), PartPose.offsetAndRotation(0.000F,2.000F,-0.500F,-0.150F,0.000F,-0.000F));
        PartDefinition p20 = p19.addOrReplaceChild("pontaE1", CubeListBuilder.create().texOffs(29,30).addBox(-0.300F,-0.100F,-0.300F,0.600F,2.000F,0.600F), PartPose.offsetAndRotation(0.000F,2.000F,0.000F,-0.500F,0.000F,0.000F));
        PartDefinition p21 = p16.addOrReplaceChild("dedoE2", CubeListBuilder.create().texOffs(33,30).addBox(-0.450F,0.000F,-0.450F,0.900F,2.000F,0.900F), PartPose.offsetAndRotation(1.200F,2.000F,-0.500F,-0.150F,0.000F,-0.150F));
        PartDefinition p22 = p21.addOrReplaceChild("pontaE2", CubeListBuilder.create().texOffs(38,30).addBox(-0.300F,-0.100F,-0.300F,0.600F,2.000F,0.600F), PartPose.offsetAndRotation(0.000F,2.000F,0.000F,-0.500F,0.000F,0.000F));
        PartDefinition p23 = p3.addOrReplaceChild("ombroD", CubeListBuilder.create().texOffs(42,30).addBox(-2.200F,-1.750F,-2.400F,4.400F,3.500F,4.800F).texOffs(62,30).addBox(-1.500F,0.000F,-1.600F,3.000F,8.000F,3.200F), PartPose.offsetAndRotation(7.800F,-6.500F,0.000F,-0.450F,0.000F,-0.100F));
        PartDefinition p24 = p23.addOrReplaceChild("cotoveloD", CubeListBuilder.create().texOffs(76,30).addBox(-1.300F,-1.300F,-1.400F,2.600F,2.600F,3.600F).texOffs(90,30).addBox(-2.000F,0.250F,-2.100F,4.000F,7.500F,4.200F), PartPose.offsetAndRotation(0.000F,8.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p25 = p24.addOrReplaceChild("maoD", CubeListBuilder.create().texOffs(108,30).addBox(-1.800F,-0.400F,-1.500F,3.600F,2.400F,3.000F), PartPose.offsetAndRotation(0.000F,8.000F,0.000F,0.150F,0.000F,0.000F));
        PartDefinition p26 = p25.addOrReplaceChild("dedoD0", CubeListBuilder.create().texOffs(123,30).addBox(-0.450F,0.000F,-0.450F,0.900F,2.000F,0.900F), PartPose.offsetAndRotation(-1.200F,2.000F,-0.500F,-0.150F,0.000F,0.150F));
        PartDefinition p27 = p26.addOrReplaceChild("pontaD0", CubeListBuilder.create().texOffs(128,30).addBox(-0.300F,-0.100F,-0.300F,0.600F,2.000F,0.600F), PartPose.offsetAndRotation(0.000F,2.000F,0.000F,-0.500F,0.000F,0.000F));
        PartDefinition p28 = p25.addOrReplaceChild("dedoD1", CubeListBuilder.create().texOffs(132,30).addBox(-0.450F,0.000F,-0.450F,0.900F,2.000F,0.900F), PartPose.offsetAndRotation(0.000F,2.000F,-0.500F,-0.150F,0.000F,-0.000F));
        PartDefinition p29 = p28.addOrReplaceChild("pontaD1", CubeListBuilder.create().texOffs(137,30).addBox(-0.300F,-0.100F,-0.300F,0.600F,2.000F,0.600F), PartPose.offsetAndRotation(0.000F,2.000F,0.000F,-0.500F,0.000F,0.000F));
        PartDefinition p30 = p25.addOrReplaceChild("dedoD2", CubeListBuilder.create().texOffs(141,30).addBox(-0.450F,0.000F,-0.450F,0.900F,2.000F,0.900F), PartPose.offsetAndRotation(1.200F,2.000F,-0.500F,-0.150F,0.000F,-0.150F));
        PartDefinition p31 = p30.addOrReplaceChild("pontaD2", CubeListBuilder.create().texOffs(146,30).addBox(-0.300F,-0.100F,-0.300F,0.600F,2.000F,0.600F), PartPose.offsetAndRotation(0.000F,2.000F,0.000F,-0.500F,0.000F,0.000F));
        PartDefinition p32 = p1.addOrReplaceChild("pernaE", CubeListBuilder.create().texOffs(150,30).addBox(-1.900F,-0.250F,-2.000F,3.800F,6.500F,4.000F), PartPose.offsetAndRotation(-3.000F,0.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p33 = p32.addOrReplaceChild("joelhoE", CubeListBuilder.create().texOffs(167,30).addBox(-1.500F,-1.200F,-2.800F,3.000F,2.400F,2.000F).texOffs(178,30).addBox(-1.600F,-0.250F,-1.600F,3.200F,5.500F,3.200F), PartPose.offsetAndRotation(0.000F,6.000F,0.000F,0.700F,0.000F,0.000F));
        PartDefinition p34 = p33.addOrReplaceChild("peE", CubeListBuilder.create().texOffs(192,30).addBox(-2.200F,-0.500F,-4.000F,4.400F,2.000F,6.000F).texOffs(214,30).addBox(-1.800F,0.600F,-5.400F,0.800F,0.800F,1.600F).texOffs(220,30).addBox(-0.400F,0.600F,-5.400F,0.800F,0.800F,1.600F).texOffs(226,30).addBox(1.000F,0.600F,-5.400F,0.800F,0.800F,1.600F), PartPose.offsetAndRotation(0.000F,5.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p35 = p1.addOrReplaceChild("pernaD", CubeListBuilder.create().texOffs(232,30).addBox(-1.900F,-0.250F,-2.000F,3.800F,6.500F,4.000F), PartPose.offsetAndRotation(3.000F,0.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p36 = p35.addOrReplaceChild("joelhoD", CubeListBuilder.create().texOffs(0,43).addBox(-1.500F,-1.200F,-2.800F,3.000F,2.400F,2.000F).texOffs(11,43).addBox(-1.600F,-0.250F,-1.600F,3.200F,5.500F,3.200F), PartPose.offsetAndRotation(0.000F,6.000F,0.000F,0.700F,0.000F,0.000F));
        PartDefinition p37 = p36.addOrReplaceChild("peD", CubeListBuilder.create().texOffs(25,43).addBox(-2.200F,-0.500F,-4.000F,4.400F,2.000F,6.000F).texOffs(47,43).addBox(-1.800F,0.600F,-5.400F,0.800F,0.800F,1.600F).texOffs(53,43).addBox(-0.400F,0.600F,-5.400F,0.800F,0.800F,1.600F).texOffs(59,43).addBox(1.000F,0.600F,-5.400F,0.800F,0.800F,1.600F), PartPose.offsetAndRotation(0.000F,5.000F,0.000F,-0.350F,0.000F,0.000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition criarFilhote() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition raiz = mesh.getRoot();
        PartDefinition p1 = raiz.addOrReplaceChild("quadril", CubeListBuilder.create().texOffs(0,0).addBox(-2.500F,-1.000F,-1.500F,5.000F,2.000F,3.000F), PartPose.offsetAndRotation(0.000F,19.000F,0.000F,0.000F,0.000F,0.000F));
        PartDefinition p2 = p1.addOrReplaceChild("barriga", CubeListBuilder.create().texOffs(17,0).addBox(-2.200F,-2.500F,-1.600F,4.400F,3.000F,3.200F), PartPose.offsetAndRotation(0.000F,-1.000F,0.000F,0.250F,0.000F,0.000F));
        PartDefinition p3 = p2.addOrReplaceChild("peito", CubeListBuilder.create().texOffs(34,0).addBox(-3.200F,-4.200F,-2.200F,6.400F,4.400F,4.400F).texOffs(57,0).addBox(-2.000F,-5.400F,1.600F,2.000F,3.200F,2.000F).texOffs(66,0).addBox(0.600F,-4.000F,2.000F,1.600F,2.400F,1.600F).texOffs(74,0).addBox(-0.400F,-1.900F,2.000F,1.200F,1.800F,1.200F), PartPose.offsetAndRotation(0.000F,-2.000F,0.000F,0.200F,0.000F,0.000F));
        PartDefinition p4 = p3.addOrReplaceChild("pescoco", CubeListBuilder.create().texOffs(80,0).addBox(-1.200F,-2.000F,-1.700F,2.400F,2.000F,2.400F), PartPose.offsetAndRotation(0.000F,-3.500F,-1.000F,-0.150F,0.000F,0.000F));
        PartDefinition p5 = p4.addOrReplaceChild("cabeca", CubeListBuilder.create().texOffs(91,0).addBox(-4.000F,-6.000F,-4.500F,8.000F,7.000F,7.000F).texOffs(0,15).addBox(-4.300F,-6.100F,-4.800F,8.600F,1.400F,2.000F).texOffs(23,15).addBox(-2.500F,-6.900F,-3.000F,5.000F,1.000F,5.000F).texOffs(44,15).addBox(-3.500F,-4.500F,-4.800F,3.000F,3.000F,0.400F).texOffs(52,15).addBox(-3.100F,-4.000F,-5.050F,2.200F,2.200F,0.400F).texOffs(59,15).addBox(-2.900F,-4.000F,-5.250F,0.800F,0.800F,0.300F).texOffs(63,15).addBox(0.500F,-4.500F,-4.800F,3.000F,3.000F,0.400F).texOffs(71,15).addBox(0.900F,-4.000F,-5.050F,2.200F,2.200F,0.400F).texOffs(78,15).addBox(1.100F,-4.000F,-5.250F,0.800F,0.800F,0.300F).texOffs(82,15).addBox(-0.600F,-1.400F,-5.100F,1.200F,0.800F,0.800F).texOffs(87,15).addBox(-1.350F,0.300F,-4.350F,0.700F,1.000F,0.700F).texOffs(91,15).addBox(0.650F,0.300F,-4.350F,0.700F,1.000F,0.700F).texOffs(95,15).addBox(-0.800F,-10.000F,-0.800F,1.600F,4.000F,1.600F).texOffs(103,15).addBox(-0.400F,-11.600F,-0.400F,0.800F,1.600F,0.800F).texOffs(108,15).addBox(-2.600F,-8.500F,0.400F,1.200F,2.600F,1.200F).texOffs(114,15).addBox(1.500F,-8.000F,0.500F,1.000F,2.000F,1.000F), PartPose.offsetAndRotation(0.000F,-1.500F,-1.000F,-0.200F,0.000F,0.000F));
        PartDefinition p6 = p5.addOrReplaceChild("queixo", CubeListBuilder.create().texOffs(0,22).addBox(-2.500F,0.400F,-3.800F,5.000F,0.400F,4.000F).texOffs(19,22).addBox(-3.000F,0.700F,-4.000F,6.000F,1.600F,5.000F).texOffs(42,22).addBox(-2.400F,-0.300F,-4.000F,0.800F,1.200F,0.800F).texOffs(47,22).addBox(1.600F,-0.300F,-4.000F,0.800F,1.200F,0.800F), PartPose.offsetAndRotation(0.000F,1.000F,0.000F,0.080F,0.000F,0.000F));
        PartDefinition p7 = p5.addOrReplaceChild("orelhaE", CubeListBuilder.create().texOffs(52,22).addBox(-3.000F,-0.800F,-0.500F,3.000F,1.600F,1.000F).texOffs(61,22).addBox(-4.400F,-1.100F,-0.500F,1.600F,1.000F,1.000F), PartPose.offsetAndRotation(-4.000F,-4.500F,-1.000F,0.000F,0.000F,0.350F));
        PartDefinition p8 = p5.addOrReplaceChild("orelhaD", CubeListBuilder.create().texOffs(68,22).addBox(0.000F,-0.800F,-0.500F,3.000F,1.600F,1.000F).texOffs(77,22).addBox(2.800F,-1.100F,-0.500F,1.600F,1.000F,1.000F), PartPose.offsetAndRotation(4.000F,-4.500F,-1.000F,0.000F,0.000F,-0.350F));
        PartDefinition p9 = p3.addOrReplaceChild("ombroE", CubeListBuilder.create().texOffs(84,22).addBox(-1.500F,-1.200F,-1.600F,3.000F,2.400F,3.200F).texOffs(98,22).addBox(-1.000F,0.000F,-1.000F,2.000F,4.000F,2.000F).texOffs(107,22).addBox(-1.100F,-2.500F,-0.500F,1.000F,1.800F,1.000F), PartPose.offsetAndRotation(-4.200F,-3.000F,0.000F,-0.450F,0.000F,0.100F));
        PartDefinition p10 = p9.addOrReplaceChild("cotoveloE", CubeListBuilder.create().texOffs(112,22).addBox(-1.000F,-1.000F,-0.800F,2.000F,2.000F,2.200F).texOffs(0,30).addBox(-1.300F,0.000F,-1.400F,2.600F,4.000F,2.800F), PartPose.offsetAndRotation(0.000F,4.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p11 = p10.addOrReplaceChild("maoE", CubeListBuilder.create().texOffs(12,30).addBox(-1.500F,-0.500F,-1.300F,3.000F,2.000F,2.600F).texOffs(25,30).addBox(-1.250F,1.000F,-1.050F,0.700F,1.800F,0.700F).texOffs(29,30).addBox(-0.350F,1.000F,-1.050F,0.700F,1.800F,0.700F).texOffs(33,30).addBox(0.550F,1.000F,-1.050F,0.700F,1.800F,0.700F), PartPose.offsetAndRotation(0.000F,4.000F,0.000F,0.150F,0.000F,0.000F));
        PartDefinition p12 = p3.addOrReplaceChild("ombroD", CubeListBuilder.create().texOffs(37,30).addBox(-1.500F,-1.200F,-1.600F,3.000F,2.400F,3.200F).texOffs(51,30).addBox(-1.000F,0.000F,-1.000F,2.000F,4.000F,2.000F).texOffs(60,30).addBox(0.100F,-2.500F,-0.500F,1.000F,1.800F,1.000F), PartPose.offsetAndRotation(4.200F,-3.000F,0.000F,-0.450F,0.000F,-0.100F));
        PartDefinition p13 = p12.addOrReplaceChild("cotoveloD", CubeListBuilder.create().texOffs(65,30).addBox(-1.000F,-1.000F,-0.800F,2.000F,2.000F,2.200F).texOffs(75,30).addBox(-1.300F,0.000F,-1.400F,2.600F,4.000F,2.800F), PartPose.offsetAndRotation(0.000F,4.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p14 = p13.addOrReplaceChild("maoD", CubeListBuilder.create().texOffs(87,30).addBox(-1.500F,-0.500F,-1.300F,3.000F,2.000F,2.600F).texOffs(100,30).addBox(-1.250F,1.000F,-1.050F,0.700F,1.800F,0.700F).texOffs(104,30).addBox(-0.350F,1.000F,-1.050F,0.700F,1.800F,0.700F).texOffs(108,30).addBox(0.550F,1.000F,-1.050F,0.700F,1.800F,0.700F), PartPose.offsetAndRotation(0.000F,4.000F,0.000F,0.150F,0.000F,0.000F));
        PartDefinition p15 = p1.addOrReplaceChild("rabo1", CubeListBuilder.create().texOffs(112,30).addBox(-0.900F,-0.900F,-0.100F,1.800F,1.800F,3.200F), PartPose.offsetAndRotation(0.000F,0.000F,1.500F,-0.300F,0.000F,0.000F));
        PartDefinition p16 = p15.addOrReplaceChild("rabo2", CubeListBuilder.create().texOffs(0,38).addBox(-0.600F,-0.600F,0.000F,1.200F,1.200F,3.000F).texOffs(10,38).addBox(-0.700F,-0.700F,2.700F,1.400F,1.400F,1.400F), PartPose.offsetAndRotation(0.000F,0.000F,3.000F,0.350F,0.000F,0.000F));
        PartDefinition p17 = p1.addOrReplaceChild("pernaE", CubeListBuilder.create().texOffs(17,38).addBox(-1.300F,-0.250F,-1.400F,2.600F,3.500F,2.800F), PartPose.offsetAndRotation(-2.000F,0.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p18 = p17.addOrReplaceChild("joelhoE", CubeListBuilder.create().texOffs(29,38).addBox(-1.000F,-0.800F,-1.700F,2.000F,1.600F,1.400F).texOffs(37,38).addBox(-1.100F,-0.250F,-1.100F,2.200F,2.500F,2.200F), PartPose.offsetAndRotation(0.000F,3.000F,0.000F,0.700F,0.000F,0.000F));
        PartDefinition p19 = p18.addOrReplaceChild("peE", CubeListBuilder.create().texOffs(47,38).addBox(-1.500F,-0.200F,-2.800F,3.000F,1.200F,4.000F).texOffs(62,38).addBox(-1.250F,0.250F,-3.800F,0.700F,0.700F,1.200F).texOffs(67,38).addBox(0.550F,0.250F,-3.800F,0.700F,0.700F,1.200F), PartPose.offsetAndRotation(0.000F,2.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p20 = p1.addOrReplaceChild("pernaD", CubeListBuilder.create().texOffs(72,38).addBox(-1.300F,-0.250F,-1.400F,2.600F,3.500F,2.800F), PartPose.offsetAndRotation(2.000F,0.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p21 = p20.addOrReplaceChild("joelhoD", CubeListBuilder.create().texOffs(84,38).addBox(-1.000F,-0.800F,-1.700F,2.000F,1.600F,1.400F).texOffs(92,38).addBox(-1.100F,-0.250F,-1.100F,2.200F,2.500F,2.200F), PartPose.offsetAndRotation(0.000F,3.000F,0.000F,0.700F,0.000F,0.000F));
        PartDefinition p22 = p21.addOrReplaceChild("peD", CubeListBuilder.create().texOffs(102,38).addBox(-1.500F,-0.200F,-2.800F,3.000F,1.200F,4.000F).texOffs(117,38).addBox(-1.250F,0.250F,-3.800F,0.700F,0.700F,1.200F).texOffs(122,38).addBox(0.550F,0.250F,-3.800F,0.700F,0.700F,1.200F), PartPose.offsetAndRotation(0.000F,2.000F,0.000F,-0.350F,0.000F,0.000F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override public ModelPart root() { return root; }

    @Override
    public void setupAnim(T e, float passo, float forca, float idade, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        float w = Math.min(forca, 1F), c = passo * 0.66F, r = Mth.sin(idade * 0.1F);
        if (e instanceof EspreitadorPai) { animarPai(w, c, r, yaw, pitch); return; }
        float a = attackTime > 0 ? Mth.sin(attackTime * Mth.PI) : 0F;
        cabeca.yRot += yaw * Mth.DEG_TO_RAD;
        cabeca.xRot += pitch * Mth.DEG_TO_RAD;
        queixo.xRot += r * 0.05F + a * 0.6F;
        peito.xRot += r * 0.025F + a * 0.3F;
        peito.yRot += Mth.sin(c) * 0.2F * w;
        quadril.y -= Math.abs(Mth.cos(c)) * 0.6F * w;
        ModelPart r1 = quadril.getChild("rabo1");
        r1.yRot += Mth.sin(idade * 0.2F) * 0.35F;
        r1.getChild("rabo2").yRot += Mth.sin(idade * 0.2F - 1F) * 0.5F;
        cabeca.getChild("orelhaE").zRot += Mth.sin(idade * 0.15F) * 0.15F;
        cabeca.getChild("orelhaD").zRot -= Mth.sin(idade * 0.15F) * 0.15F;
        for (int i = 0; i < 2; i++) {
            float fase = c + i * Mth.PI, dobra = Math.max(0, Mth.cos(fase)) * 0.9F * w;
            float giro = -Mth.sin(fase) * 0.6F * w;
            perna[i].xRot += giro;
            joelho[i].xRot += dobra;
            pe[i].xRot -= giro + dobra;
            float braco = Mth.sin(fase) * w;
            ombro[i].xRot += braco * 0.55F - a * 2.0F;
            cotovelo[i].xRot += -Math.max(0, -braco) * 0.6F - a * 0.5F;
        }
    }

    private static float golpe(float f, float ini, float pico, float fim) {
        if (f <= ini || f >= fim) return 0F;
        float t = f < pico ? (f - ini) / (pico - ini) : (fim - f) / (fim - pico);
        return t * t * (3 - 2 * t);
    }

    private void animarPai(float w, float c, float r, float yaw, float pitch) {
        float arma = golpe(attackTime, 0F, 0.4F, 0.55F), bate = golpe(attackTime, 0.4F, 0.55F, 1F);
        cabeca.yRot += yaw * Mth.DEG_TO_RAD;
        cabeca.xRot += pitch * Mth.DEG_TO_RAD + arma * 0.2F - bate * 0.2F;
        quadril.y -= Math.abs(Mth.cos(c)) * 0.6F * w;
        quadril.yRot -= Mth.sin(c) * 0.12F * w;
        barriga.xRot += -arma * 0.3F + bate * 0.35F;
        peito.xRot += -arma * 0.3F + bate * 0.3F + r * 0.025F;
        peito.yRot += Mth.sin(c) * 0.2F * w;
        pescoco.xRot -= bate * 0.35F;
        queixo.xRot += r * 0.05F + arma * 0.3F + bate * 0.55F;
        String[] l = {"E", "D"};
        for (int i = 0; i < 2; i++) {
            float lado = i == 0 ? -1F : 1F, fase = c + i * Mth.PI, sw = Mth.sin(fase) * w;
            float dobra = Math.max(0, Mth.cos(fase)) * 0.9F * w, giro = -Mth.sin(fase) * 0.5F * w;
            perna[i].xRot += giro;
            joelho[i].xRot += dobra;
            pe[i].xRot -= giro + dobra;
            ombro[i].xRot += sw * 0.55F - arma * 2.2F - bate;
            ombro[i].zRot -= lado * (arma * 0.5F - bate * 0.15F);
            cotovelo[i].xRot += -Math.max(0, -sw) * 0.6F - arma * 1.1F + bate * 0.15F;
            ModelPart mao = cotovelo[i].getChild("mao" + l[i]);
            mao.xRot += arma * 0.4F - bate * 0.5F + r * 0.05F;
            for (int d = 0; d < 3; d++) {
                ModelPart dedo = mao.getChild("dedo" + l[i] + d);
                dedo.xRot += -arma * 0.5F + bate * 0.6F;
                dedo.zRot -= (d - 1) * arma * 0.35F;
            }
        }
    }
}
