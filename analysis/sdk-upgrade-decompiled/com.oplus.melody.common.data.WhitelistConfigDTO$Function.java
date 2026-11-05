package com.oplus.melody.common.data;
public final class WhitelistConfigDTO$Function extends com.oplus.melody.common.data.a implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private int adaptiveEar;
    private int adaptiveVolume;
    private int aiClearCall;
    private int aiSummary;
    private int aiSummaryToneSource;
    private int aiTranslate;
    private com.oplus.melody.common.data.WhitelistConfigDTO$AiTranslateCompat aiTranslateCompat;
    private int appUpdateRemindVersion;
    private int autoBTBond;
    private int autoFirmwareUpdate;
    private int autoSwitchLink;
    private int bassEngineSupport;
    private int batteryInfo;
    private int batteryRadix;
    private int brLeCoexist;
    private java.util.List callControl;
    private int carouselDress;
    private int cleanGuide;
    private int clickTakePic;
    private int clickTakePicNew;
    private int collectLogs;
    private java.util.List control;
    private int controlAutoVolumeSupport;
    private int controlGuideSupport;
    private java.util.List controlList;
    private int customDress;
    private java.util.List customEqFrequency;
    private int customEqMax;
    private int customEqUiVersion;
    private int customEqualizer;
    private int defaultSoundChannelSwitchOn;
    private int deviceInfo;
    private int deviceLostRemind;
    private int diagnostic;
    private java.util.List dialogTags;
    private int dolbyAtmos;
    private java.util.List dressFilterList;
    private int earScan;
    private int equalizer;
    private java.util.List equalizerMode;
    private java.util.List equalizerModeByColor;
    private java.util.List equalizerModeByVersion;
    private java.util.List equalizerModeCompat;
    private int fastDiscovery;
    private int feedback;
    private int findDevice;
    private int firmwareCheckCommandId;
    private int firmwareDiscovery;
    private int firmwareFileCheckFlags;
    private int firmwareTrack;
    private int fitDetection;
    private int functionGuide;
    private int functionIntroductionGuide;
    private java.util.List gameEqPkgList;
    private Integer gameEqualizer;
    private int gameMode;
    private java.util.List gameModeList;
    private java.util.List gameSoundList;
    private java.util.List gameSoundMutexes;
    private int headMotion;
    private int headSetSoundRecord;
    private int hearingEnhancement;
    private int hearingEnhancementNew;
    private int hearingJudgeDb;
    private int hearingOptimize;
    private int heyFindDevice;
    private int heyMelodyDownload;
    private int hideFromUIList;
    private int highAudio;
    private int highToneQuality;
    private int holdInBoxPairing;
    private int honorWall;
    private int immersiveRecord;
    private int inBoxStatus;
    private int incomingCallControl;
    private java.util.List introductionGuideList;
    private java.util.List leFilterFunctions;
    private int longPowerMode;
    private int longPressType;
    private int longPressVolume;
    private int meetingAssistant;
    private int minOtaBattery;
    private java.util.List multiConnectFunctions;
    private int multiDevicesConnect;
    private java.util.List musicControl;
    private java.util.List mutexFunctions;
    private int newFunctionGuide;
    private java.util.List noiseReductionMode;
    private int noiseReductionUIVersion;
    private int openBoxPairing;
    private int opsReduction;
    private int pairingInBoxCount;
    private int pairingModeTip;
    private int personalNoise;
    private com.oplus.melody.common.data.WhitelistConfigDTO$PersonalNoiseCompat personalNoiseCompat;
    private int promptVolume;
    private com.oplus.melody.common.data.WhitelistConfigDTO$PromptVolumeRange promptVolumeRange;
    private int related;
    private int rlmMoreFunction;
    private boolean showTurnAutoSwitchOnDialog;
    private int sleepDetection;
    private int smartCall;
    private int spatialDescriptionType;
    private int spatialEarphoneFirst;
    private int spatialHiResMutex;
    private java.util.List spatialTypes;
    private int spatialVip;
    private int speechPerception;
    private int spineHealth;
    private int spyTap;
    private int strongNoiseReductionRealTime;
    private int supportPinch;
    private int swiftPair;
    private int tapLevelSetting;
    private int tutorialGuide;
    private int upgradeMtu;
    private int vocalEnhance;
    private int voiceCommand;
    private java.util.List voiceCommandItems;
    private int voiceWake;
    private int wearDetection;
    private int wearingVideoTutorial;
    private int whiteNoise;
    private int zenMode;

    static WhitelistConfigDTO$Function()
    {
        com.oplus.melody.common.data.WhitelistConfigDTO$Function.CREATOR = new com.oplus.melody.common.data.WhitelistConfigDTO$Function$a();
        return;
    }

    public WhitelistConfigDTO$Function()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1, 268435455, 0);
        return;
    }

    public WhitelistConfigDTO$Function(int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, int p10, int p11, int p12, int p13, int p14, int p15, int p16, int p17, int p18, int p19, int p20, int p21, int p22, int p23, int p24, int p25, int p26, int p27, int p28, int p29, java.util.List p30, java.util.List p31, java.util.List p32, java.util.List p33, int p34, int p35, int p36, com.oplus.melody.common.data.WhitelistConfigDTO$PromptVolumeRange p37, int p38, java.util.List p39, java.util.List p40, java.util.List p41, java.util.List p42, int p43, java.util.List p44, com.oplus.melody.common.data.WhitelistConfigDTO$PersonalNoiseCompat p45, com.oplus.melody.common.data.WhitelistConfigDTO$AiTranslateCompat p46, java.util.List p47, int p48, int p49, int p50, int p51, int p52, java.util.List p53, int p54, int p55, int p56, int p57, int p58, java.util.List p59, int p60, int p61, int p62, int p63, int p64, java.util.List p65, int p66, int p67, int p68, int p69, int p70, int p71, int p72, int p73, int p74, int p75, int p76, int p77, int p78, java.util.List p79, int p80, int p81, java.util.List p82, Integer p83, java.util.List p84, int p85, int p86, int p87, int p88, boolean p89, java.util.List p90, int p91, int p92, int p93, int p94, int p95, java.util.List p96, int p97, int p98, int p99, java.util.List p100, int p101, int p102, int p103, int p104, int p105, int p106, int p107, int p108, int p109, java.util.List p110, int p111, int p112, int p113, int p114, int p115, java.util.List p116, int p117, int p118, int p119, int p120, int p121, java.util.List p122, int p123, int p124)
    {
        this.opsReduction = p1;
        this.zenMode = p2;
        this.batteryInfo = p3;
        this.heyMelodyDownload = p4;
        this.batteryRadix = p5;
        this.equalizer = p6;
        this.customEqualizer = p7;
        this.customEqMax = p8;
        this.findDevice = p9;
        this.headMotion = p10;
        this.heyFindDevice = p11;
        this.dolbyAtmos = p12;
        this.fitDetection = p13;
        this.autoFirmwareUpdate = p14;
        this.wearDetection = p15;
        this.inBoxStatus = p16;
        this.clickTakePic = p17;
        this.clickTakePicNew = p18;
        this.headSetSoundRecord = p19;
        this.immersiveRecord = p20;
        this.vocalEnhance = p21;
        this.personalNoise = p22;
        this.functionGuide = p23;
        this.fastDiscovery = p24;
        this.firmwareDiscovery = p25;
        this.openBoxPairing = p26;
        this.holdInBoxPairing = p27;
        this.pairingModeTip = p28;
        this.hideFromUIList = p29;
        this.control = p30;
        this.callControl = p31;
        this.musicControl = p32;
        this.controlList = p33;
        this.firmwareCheckCommandId = p34;
        this.firmwareFileCheckFlags = p35;
        this.promptVolume = p36;
        this.promptVolumeRange = p37;
        this.noiseReductionUIVersion = p38;
        this.noiseReductionMode = p39;
        this.equalizerMode = p40;
        this.equalizerModeCompat = p41;
        this.equalizerModeByColor = p42;
        this.longPressType = p43;
        this.equalizerModeByVersion = p44;
        this.personalNoiseCompat = p45;
        this.aiTranslateCompat = p46;
        this.introductionGuideList = p47;
        this.hearingEnhancement = p48;
        this.hearingEnhancementNew = p49;
        this.hearingJudgeDb = p50;
        this.earScan = p51;
        this.multiDevicesConnect = p52;
        this.multiConnectFunctions = p53;
        this.smartCall = p54;
        this.highToneQuality = p55;
        this.highAudio = p56;
        this.voiceWake = p57;
        this.voiceCommand = p58;
        this.voiceCommandItems = p59;
        this.incomingCallControl = p60;
        this.longPowerMode = p61;
        this.deviceLostRemind = p62;
        this.related = p63;
        this.gameMode = p64;
        this.gameModeList = p65;
        this.collectLogs = p66;
        this.controlGuideSupport = p67;
        this.controlAutoVolumeSupport = p68;
        this.longPressVolume = p69;
        this.tapLevelSetting = p70;
        this.diagnostic = p71;
        this.aiSummary = p72;
        this.aiSummaryToneSource = p73;
        this.aiClearCall = p74;
        this.aiTranslate = p75;
        this.functionIntroductionGuide = p76;
        this.bassEngineSupport = p77;
        this.spineHealth = p78;
        this.spatialTypes = p79;
        this.spatialVip = p80;
        this.supportPinch = p81;
        this.gameEqPkgList = p82;
        this.gameEqualizer = p83;
        this.gameSoundList = p84;
        this.rlmMoreFunction = p85;
        this.autoSwitchLink = p86;
        this.autoBTBond = p87;
        this.feedback = p88;
        this.showTurnAutoSwitchOnDialog = p89;
        this.leFilterFunctions = p90;
        this.customDress = p91;
        this.carouselDress = p92;
        this.spatialDescriptionType = p93;
        this.minOtaBattery = p94;
        this.spatialHiResMutex = p95;
        this.gameSoundMutexes = p96;
        this.cleanGuide = p97;
        this.honorWall = p98;
        this.strongNoiseReductionRealTime = p99;
        this.dialogTags = p100;
        this.tutorialGuide = p101;
        this.wearingVideoTutorial = p102;
        this.adaptiveVolume = p103;
        this.adaptiveEar = p104;
        this.speechPerception = p105;
        this.firmwareTrack = p106;
        this.meetingAssistant = p107;
        this.spatialEarphoneFirst = p108;
        this.defaultSoundChannelSwitchOn = p109;
        this.customEqFrequency = p110;
        this.spyTap = p111;
        this.swiftPair = p112;
        this.hearingOptimize = p113;
        this.customEqUiVersion = p114;
        this.appUpdateRemindVersion = p115;
        this.dressFilterList = p116;
        this.whiteNoise = p117;
        this.sleepDetection = p118;
        this.deviceInfo = p119;
        this.upgradeMtu = p120;
        this.brLeCoexist = p121;
        this.mutexFunctions = p122;
        this.pairingInBoxCount = p123;
        this.newFunctionGuide = p124;
        return;
    }

    public synthetic WhitelistConfigDTO$Function(int p100, int p101, int p102, int p103, int p104, int p105, int p106, int p107, int p108, int p109, int p110, int p111, int p112, int p113, int p114, int p115, int p116, int p117, int p118, int p119, int p120, int p121, int p122, int p123, int p124, int p125, int p126, int p127, int p128, java.util.List p129, java.util.List p130, java.util.List p131, java.util.List p132, int p133, int p134, int p135, com.oplus.melody.common.data.WhitelistConfigDTO$PromptVolumeRange p136, int p137, java.util.List p138, java.util.List p139, java.util.List p140, java.util.List p141, int p142, java.util.List p143, com.oplus.melody.common.data.WhitelistConfigDTO$PersonalNoiseCompat p144, com.oplus.melody.common.data.WhitelistConfigDTO$AiTranslateCompat p145, java.util.List p146, int p147, int p148, int p149, int p150, int p151, java.util.List p152, int p153, int p154, int p155, int p156, int p157, java.util.List p158, int p159, int p160, int p161, int p162, int p163, java.util.List p164, int p165, int p166, int p167, int p168, int p169, int p170, int p171, int p172, int p173, int p174, int p175, int p176, int p177, java.util.List p178, int p179, int p180, java.util.List p181, Integer p182, java.util.List p183, int p184, int p185, int p186, int p187, boolean p188, java.util.List p189, int p190, int p191, int p192, int p193, int p194, java.util.List p195, int p196, int p197, int p198, java.util.List p199, int p200, int p201, int p202, int p203, int p204, int p205, int p206, int p207, int p208, java.util.List p209, int p210, int p211, int p212, int p213, int p214, java.util.List p215, int p216, int p217, int p218, int p219, int p220, java.util.List p221, int p222, int p223, int p224, int p225, int p226, int p227, kotlin.jvm.internal.e p228)
    {
        int v4_4;
        if ((p224 & 1) == 0) {
            v4_4 = p100;
        } else {
            v4_4 = 0;
        }
        int v6_0;
        if ((p224 & 2) == 0) {
            v6_0 = p101;
        } else {
            v6_0 = 0;
        }
        int v7_1;
        if ((p224 & 4) == 0) {
            v7_1 = p102;
        } else {
            v7_1 = 1;
        }
        int v9_1;
        if ((p224 & 8) == 0) {
            v9_1 = p103;
        } else {
            v9_1 = 1;
        }
        int v10_1;
        if ((p224 & 16) == 0) {
            v10_1 = p104;
        } else {
            v10_1 = 10;
        }
        int v11_1;
        if ((p224 & 32) == 0) {
            v11_1 = p105;
        } else {
            v11_1 = -1;
        }
        int v13_1;
        if ((p224 & 64) == 0) {
            v13_1 = p106;
        } else {
            v13_1 = -1;
        }
        int v14_1;
        if ((p224 & 128) == 0) {
            v14_1 = p107;
        } else {
            v14_1 = 3;
        }
        int v15_1;
        if ((p224 & 256) == 0) {
            v15_1 = p108;
        } else {
            v15_1 = -1;
        }
        int v5_1;
        if ((p224 & 512) == 0) {
            v5_1 = p109;
        } else {
            v5_1 = -1;
        }
        int v8_1;
        if ((p224 & 1024) == 0) {
            v8_1 = p110;
        } else {
            v8_1 = -1;
        }
        int v12_1;
        if ((p224 & 2048) == 0) {
            v12_1 = p111;
        } else {
            v12_1 = -1;
        }
        int v4_2;
        if ((p224 & 4096) == 0) {
            v4_2 = p112;
        } else {
            v4_2 = -1;
        }
        int v4_5;
        if ((p224 & 8192) == 0) {
            v4_5 = p113;
        } else {
            v4_5 = -1;
        }
        int v4_7;
        if ((p224 & 16384) == 0) {
            v4_7 = p114;
        } else {
            v4_7 = -1;
        }
        int v18_1;
        if ((p224 & 32768) == 0) {
            v18_1 = p115;
        } else {
            v18_1 = -1;
        }
        int v20_1;
        if ((p224 & 65536) == 0) {
            v20_1 = p116;
        } else {
            v20_1 = -1;
        }
        int v22_1;
        if ((p224 & 131072) == 0) {
            v22_1 = p117;
        } else {
            v22_1 = -1;
        }
        int v24_1;
        if ((p224 & 262144) == 0) {
            v24_1 = p118;
        } else {
            v24_1 = -1;
        }
        int v25_2;
        if ((p224 & 524288) == 0) {
            v25_2 = p119;
        } else {
            v25_2 = -1;
        }
        int v26_2;
        if ((p224 & 1048576) == 0) {
            v26_2 = p120;
        } else {
            v26_2 = -1;
        }
        int v27_0;
        if ((p224 & 2097152) == 0) {
            v27_0 = p121;
        } else {
            v27_0 = -1;
        }
        int v28_2;
        if ((p224 & 4194304) == 0) {
            v28_2 = p122;
        } else {
            v28_2 = -1;
        }
        int v29_2;
        if ((p224 & 8388608) == 0) {
            v29_2 = p123;
        } else {
            v29_2 = 0;
        }
        int v30_2;
        if ((p224 & 16777216) == 0) {
            v30_2 = p124;
        } else {
            v30_2 = -1;
        }
        int v31_2;
        if ((p224 & 33554432) == 0) {
            v31_2 = p125;
        } else {
            v31_2 = -1;
        }
        int v32_2;
        if ((p224 & 67108864) == 0) {
            v32_2 = p126;
        } else {
            v32_2 = -1;
        }
        int v33_2;
        if ((p224 & 134217728) == 0) {
            v33_2 = p127;
        } else {
            v33_2 = 0;
        }
        int v34_2;
        if ((p224 & 268435456) == 0) {
            v34_2 = p128;
        } else {
            v34_2 = -1;
        }
        java.util.List v35_2;
        java.util.List v36 = 0;
        if ((p224 & 536870912) == 0) {
            v35_2 = p129;
        } else {
            v35_2 = 0;
        }
        java.util.List v37_2;
        if ((p224 & 1073741824) == 0) {
            v37_2 = p130;
        } else {
            v37_2 = 0;
        }
        int v0_2;
        if ((p224 & -2147483648) == 0) {
            v0_2 = p131;
        } else {
            v0_2 = 0;
        }
        java.util.List v38_2;
        if ((p225 & 1) == 0) {
            v38_2 = p132;
        } else {
            v38_2 = 0;
        }
        int v39_1;
        if ((p225 & 2) == 0) {
            v39_1 = p133;
        } else {
            v39_1 = -1;
        }
        int v40_1;
        if ((p225 & 4) == 0) {
            v40_1 = p134;
        } else {
            v40_1 = 0;
        }
        int v41_1;
        if ((p225 & 8) == 0) {
            v41_1 = p135;
        } else {
            v41_1 = -1;
        }
        com.oplus.melody.common.data.WhitelistConfigDTO$PromptVolumeRange v42_1;
        if ((p225 & 16) == 0) {
            v42_1 = p136;
        } else {
            v42_1 = 0;
        }
        int v43_1;
        if ((p225 & 32) == 0) {
            v43_1 = p137;
        } else {
            v43_1 = 1;
        }
        java.util.List v44_1;
        if ((p225 & 64) == 0) {
            v44_1 = p138;
        } else {
            v44_1 = 0;
        }
        int v0_4;
        if ((p225 & 128) == 0) {
            v0_4 = p139;
        } else {
            v0_4 = 0;
        }
        int v0_6;
        if ((p225 & 256) == 0) {
            v0_6 = p140;
        } else {
            v0_6 = 0;
        }
        int v0_8;
        if ((p225 & 512) == 0) {
            v0_8 = p141;
        } else {
            v0_8 = 0;
        }
        int v0_10;
        if ((p225 & 1024) == 0) {
            v0_10 = p142;
        } else {
            v0_10 = 0;
        }
        int v0_12;
        if ((p225 & 2048) == 0) {
            v0_12 = p143;
        } else {
            v0_12 = 0;
        }
        int v0_14;
        if ((p225 & 4096) == 0) {
            v0_14 = p144;
        } else {
            v0_14 = 0;
        }
        int v0_16;
        if ((p225 & 8192) == 0) {
            v0_16 = p145;
        } else {
            v0_16 = 0;
        }
        int v0_18;
        if ((p225 & 16384) == 0) {
            v0_18 = p146;
        } else {
            v0_18 = 0;
        }
        int v45_1;
        if ((p225 & 32768) == 0) {
            v45_1 = p147;
        } else {
            v45_1 = -1;
        }
        int v46_1;
        if ((p225 & 65536) == 0) {
            v46_1 = p148;
        } else {
            v46_1 = -1;
        }
        int v47_1;
        if ((p225 & 131072) == 0) {
            v47_1 = p149;
        } else {
            v47_1 = -1;
        }
        int v48_1;
        if ((p225 & 262144) == 0) {
            v48_1 = p150;
        } else {
            v48_1 = -1;
        }
        int v49_2;
        if ((p225 & 524288) == 0) {
            v49_2 = p151;
        } else {
            v49_2 = -1;
        }
        java.util.List v50_2;
        if ((p225 & 1048576) == 0) {
            v50_2 = p152;
        } else {
            v50_2 = 0;
        }
        int v51_2;
        if ((p225 & 2097152) == 0) {
            v51_2 = p153;
        } else {
            v51_2 = -1;
        }
        int v52_2;
        if ((p225 & 4194304) == 0) {
            v52_2 = p154;
        } else {
            v52_2 = -1;
        }
        int v53_2;
        if ((p225 & 8388608) == 0) {
            v53_2 = p155;
        } else {
            v53_2 = -1;
        }
        int v54_2;
        if ((p225 & 16777216) == 0) {
            v54_2 = p156;
        } else {
            v54_2 = -1;
        }
        int v55_2;
        if ((p225 & 33554432) == 0) {
            v55_2 = p157;
        } else {
            v55_2 = -1;
        }
        java.util.List v56_2;
        if ((p225 & 67108864) == 0) {
            v56_2 = p158;
        } else {
            v56_2 = 0;
        }
        int v57_2;
        if ((p225 & 134217728) == 0) {
            v57_2 = p159;
        } else {
            v57_2 = -1;
        }
        int v58_2;
        if ((p225 & 268435456) == 0) {
            v58_2 = p160;
        } else {
            v58_2 = -1;
        }
        int v59_2;
        if ((p225 & 536870912) == 0) {
            v59_2 = p161;
        } else {
            v59_2 = -1;
        }
        int v60_2;
        if ((p225 & 1073741824) == 0) {
            v60_2 = p162;
        } else {
            v60_2 = -1;
        }
        int v1_2;
        if ((p225 & -2147483648) == 0) {
            v1_2 = p163;
        } else {
            v1_2 = -1;
        }
        java.util.List v61_2;
        if ((p226 & 1) == 0) {
            v61_2 = p164;
        } else {
            v61_2 = 0;
        }
        int v62_1;
        if ((p226 & 2) == 0) {
            v62_1 = p165;
        } else {
            v62_1 = -1;
        }
        int v63_1;
        if ((p226 & 4) == 0) {
            v63_1 = p166;
        } else {
            v63_1 = -1;
        }
        int v64_1;
        if ((p226 & 8) == 0) {
            v64_1 = p167;
        } else {
            v64_1 = -1;
        }
        int v65_1;
        if ((p226 & 16) == 0) {
            v65_1 = p168;
        } else {
            v65_1 = -1;
        }
        int v66_1;
        if ((p226 & 32) == 0) {
            v66_1 = p169;
        } else {
            v66_1 = -1;
        }
        int v67_1;
        if ((p226 & 64) == 0) {
            v67_1 = p170;
        } else {
            v67_1 = -1;
        }
        int v0_20;
        if ((p226 & 128) == 0) {
            v0_20 = p171;
        } else {
            v0_20 = -1;
        }
        int v0_22;
        if ((p226 & 256) == 0) {
            v0_22 = p172;
        } else {
            v0_22 = 0;
        }
        int v0_24;
        if ((p226 & 512) == 0) {
            v0_24 = p173;
        } else {
            v0_24 = -1;
        }
        int v0_26;
        if ((p226 & 1024) == 0) {
            v0_26 = p174;
        } else {
            v0_26 = -1;
        }
        int v0_28;
        if ((p226 & 2048) == 0) {
            v0_28 = p175;
        } else {
            v0_28 = -1;
        }
        int v0_30;
        if ((p226 & 4096) == 0) {
            v0_30 = p176;
        } else {
            v0_30 = -1;
        }
        int v0_32;
        if ((p226 & 8192) == 0) {
            v0_32 = p177;
        } else {
            v0_32 = -1;
        }
        int v0_34;
        if ((p226 & 16384) == 0) {
            v0_34 = p178;
        } else {
            v0_34 = 0;
        }
        int v68_1;
        if ((p226 & 32768) == 0) {
            v68_1 = p179;
        } else {
            v68_1 = 0;
        }
        int v69_1;
        if ((p226 & 65536) == 0) {
            v69_1 = p180;
        } else {
            v69_1 = -1;
        }
        java.util.List v70_1;
        if ((p226 & 131072) == 0) {
            v70_1 = p181;
        } else {
            v70_1 = 0;
        }
        Integer v71_1;
        if ((p226 & 262144) == 0) {
            v71_1 = p182;
        } else {
            v71_1 = 0;
        }
        java.util.List v72_2;
        if ((p226 & 524288) == 0) {
            v72_2 = p183;
        } else {
            v72_2 = 0;
        }
        int v73_2;
        if ((p226 & 1048576) == 0) {
            v73_2 = p184;
        } else {
            v73_2 = -1;
        }
        int v74_2;
        if ((p226 & 2097152) == 0) {
            v74_2 = p185;
        } else {
            v74_2 = -1;
        }
        int v75_2;
        if ((p226 & 4194304) == 0) {
            v75_2 = p186;
        } else {
            v75_2 = -1;
        }
        int v76_2;
        if ((p226 & 8388608) == 0) {
            v76_2 = p187;
        } else {
            v76_2 = -1;
        }
        boolean v77_2;
        if ((p226 & 16777216) == 0) {
            v77_2 = p188;
        } else {
            v77_2 = 0;
        }
        java.util.List v78_2;
        if ((p226 & 33554432) == 0) {
            v78_2 = p189;
        } else {
            v78_2 = 0;
        }
        int v79_2;
        if ((p226 & 67108864) == 0) {
            v79_2 = p190;
        } else {
            v79_2 = -1;
        }
        int v80_2;
        if ((p226 & 134217728) == 0) {
            v80_2 = p191;
        } else {
            v80_2 = -1;
        }
        int v81_2;
        if ((p226 & 268435456) == 0) {
            v81_2 = p192;
        } else {
            v81_2 = 1;
        }
        int v82_2;
        if ((p226 & 536870912) == 0) {
            v82_2 = p193;
        } else {
            v82_2 = 30;
        }
        int v83_2;
        if ((p226 & 1073741824) == 0) {
            v83_2 = p194;
        } else {
            v83_2 = -1;
        }
        java.util.List v2_2;
        if ((p226 & -2147483648) == 0) {
            v2_2 = p195;
        } else {
            v2_2 = 0;
        }
        int v84_2;
        if ((p227 & 1) == 0) {
            v84_2 = p196;
        } else {
            v84_2 = 0;
        }
        int v85_1;
        if ((p227 & 2) == 0) {
            v85_1 = p197;
        } else {
            v85_1 = 0;
        }
        int v86_1;
        if ((p227 & 4) == 0) {
            v86_1 = p198;
        } else {
            v86_1 = -1;
        }
        java.util.List v87_1;
        if ((p227 & 8) == 0) {
            v87_1 = p199;
        } else {
            v87_1 = 0;
        }
        int v88_1;
        if ((p227 & 16) == 0) {
            v88_1 = p200;
        } else {
            v88_1 = -1;
        }
        int v89_1;
        if ((p227 & 32) == 0) {
            v89_1 = p201;
        } else {
            v89_1 = -1;
        }
        int v90_1;
        if ((p227 & 64) == 0) {
            v90_1 = p202;
        } else {
            v90_1 = -1;
        }
        int v0_36;
        if ((p227 & 128) == 0) {
            v0_36 = p203;
        } else {
            v0_36 = -1;
        }
        int v0_38;
        if ((p227 & 256) == 0) {
            v0_38 = p204;
        } else {
            v0_38 = -1;
        }
        int v0_40;
        if ((p227 & 512) == 0) {
            v0_40 = p205;
        } else {
            v0_40 = -1;
        }
        int v0_42;
        if ((p227 & 1024) == 0) {
            v0_42 = p206;
        } else {
            v0_42 = -1;
        }
        int v0_44;
        if ((p227 & 2048) == 0) {
            v0_44 = p207;
        } else {
            v0_44 = -1;
        }
        int v0_46;
        if ((p227 & 4096) == 0) {
            v0_46 = p208;
        } else {
            v0_46 = -1;
        }
        int v0_48;
        if ((p227 & 8192) == 0) {
            v0_48 = p209;
        } else {
            v0_48 = 0;
        }
        int v0_50;
        if ((p227 & 16384) == 0) {
            v0_50 = p210;
        } else {
            v0_50 = -1;
        }
        int v17_1;
        if ((p227 & 32768) == 0) {
            v17_1 = p211;
        } else {
            v17_1 = -1;
        }
        int v19_1;
        if ((p227 & 65536) == 0) {
            v19_1 = p212;
        } else {
            v19_1 = -1;
        }
        int v21_1;
        if ((p227 & 131072) == 0) {
            v21_1 = p213;
        } else {
            v21_1 = 1;
        }
        int v23_1;
        if ((p227 & 262144) == 0) {
            v23_1 = p214;
        } else {
            v23_1 = 0;
        }
        java.util.List v91_2;
        if ((p227 & 524288) == 0) {
            v91_2 = p215;
        } else {
            v91_2 = 0;
        }
        int v92_2;
        if ((p227 & 1048576) == 0) {
            v92_2 = p216;
        } else {
            v92_2 = 0;
        }
        int v93_2;
        if ((p227 & 2097152) == 0) {
            v93_2 = p217;
        } else {
            v93_2 = -1;
        }
        int v94_2;
        if ((p227 & 4194304) == 0) {
            v94_2 = p218;
        } else {
            v94_2 = -1;
        }
        int v95_2;
        if ((p227 & 8388608) == 0) {
            v95_2 = p219;
        } else {
            v95_2 = -1;
        }
        int v96_2;
        if ((p227 & 16777216) == 0) {
            v96_2 = p220;
        } else {
            v96_2 = -1;
        }
        if ((p227 & 33554432) == 0) {
            v36 = p221;
        }
        int v97_4;
        if ((p227 & 67108864) == 0) {
            v97_4 = p222;
        } else {
            v97_4 = -1;
        }
        int v224_1;
        if ((p227 & 134217728) == 0) {
            v224_1 = p223;
        } else {
            v224_1 = 1;
        }
        this(v4_4, v6_0, v7_1, v9_1, v10_1, v11_1, v13_1, v14_1, v15_1, v5_1, v8_1, v12_1, v4_2, v4_5, v4_7, v18_1, v20_1, v22_1, v24_1, v25_2, v26_2, v27_0, v28_2, v29_2, v30_2, v31_2, v32_2, v33_2, v34_2, v35_2, v37_2, v0_2, v38_2, v39_1, v40_1, v41_1, v42_1, v43_1, v44_1, v0_4, v0_6, v0_8, v0_10, v0_12, v0_14, v0_16, v0_18, v45_1, v46_1, v47_1, v48_1, v49_2, v50_2, v51_2, v52_2, v53_2, v54_2, v55_2, v56_2, v57_2, v58_2, v59_2, v60_2, v1_2, v61_2, v62_1, v63_1, v64_1, v65_1, v66_1, v67_1, v0_20, v0_22, v0_24, v0_26, v0_28, v0_30, v0_32, v0_34, v68_1, v69_1, v70_1, v71_1, v72_2, v73_2, v74_2, v75_2, v76_2, v77_2, v78_2, v79_2, v80_2, v81_2, v82_2, v83_2, v2_2, v84_2, v85_1, v86_1, v87_1, v88_1, v89_1, v90_1, v0_36, v0_38, v0_40, v0_42, v0_44, v0_46, v0_48, v0_50, v17_1, v19_1, v21_1, v23_1, v91_2, v92_2, v93_2, v94_2, v95_2, v96_2, v36, v97_4, v224_1);
        return;
    }

    public static synthetic int c(B9.n p0, Object p1)
    {
        return com.oplus.melody.common.data.WhitelistConfigDTO$Function.getEqualizerModeByColorId$lambda$5(p0, p1);
    }

    private final Integer component83()
    {
        return this.gameEqualizer;
    }

    public static synthetic com.oplus.melody.common.data.WhitelistConfigDTO$Function copy$default(com.oplus.melody.common.data.WhitelistConfigDTO$Function p24, int p25, int p26, int p27, int p28, int p29, int p30, int p31, int p32, int p33, int p34, int p35, int p36, int p37, int p38, int p39, int p40, int p41, int p42, int p43, int p44, int p45, int p46, int p47, int p48, int p49, int p50, int p51, int p52, int p53, java.util.List p54, java.util.List p55, java.util.List p56, java.util.List p57, int p58, int p59, int p60, com.oplus.melody.common.data.WhitelistConfigDTO$PromptVolumeRange p61, int p62, java.util.List p63, java.util.List p64, java.util.List p65, java.util.List p66, int p67, java.util.List p68, com.oplus.melody.common.data.WhitelistConfigDTO$PersonalNoiseCompat p69, com.oplus.melody.common.data.WhitelistConfigDTO$AiTranslateCompat p70, java.util.List p71, int p72, int p73, int p74, int p75, int p76, java.util.List p77, int p78, int p79, int p80, int p81, int p82, java.util.List p83, int p84, int p85, int p86, int p87, int p88, java.util.List p89, int p90, int p91, int p92, int p93, int p94, int p95, int p96, int p97, int p98, int p99, int p100, int p101, int p102, java.util.List p103, int p104, int p105, java.util.List p106, Integer p107, java.util.List p108, int p109, int p110, int p111, int p112, boolean p113, java.util.List p114, int p115, int p116, int p117, int p118, int p119, java.util.List p120, int p121, int p122, int p123, java.util.List p124, int p125, int p126, int p127, int p128, int p129, int p130, int p131, int p132, int p133, java.util.List p134, int p135, int p136, int p137, int p138, int p139, java.util.List p140, int p141, int p142, int p143, int p144, int p145, java.util.List p146, int p147, int p148, int p149, int p150, int p151, int p152, Object p153)
    {
        int v5_9;
        if ((p149 & 1) == 0) {
            v5_9 = p25;
        } else {
            v5_9 = p24.opsReduction;
        }
        int v6_0;
        if ((p149 & 2) == 0) {
            v6_0 = p26;
        } else {
            v6_0 = p24.zenMode;
        }
        int v7_1;
        if ((p149 & 4) == 0) {
            v7_1 = p27;
        } else {
            v7_1 = p24.batteryInfo;
        }
        int v8_1;
        if ((p149 & 8) == 0) {
            v8_1 = p28;
        } else {
            v8_1 = p24.heyMelodyDownload;
        }
        int v9_1;
        if ((p149 & 16) == 0) {
            v9_1 = p29;
        } else {
            v9_1 = p24.batteryRadix;
        }
        int v10_1;
        if ((p149 & 32) == 0) {
            v10_1 = p30;
        } else {
            v10_1 = p24.equalizer;
        }
        int v11_1;
        if ((p149 & 64) == 0) {
            v11_1 = p31;
        } else {
            v11_1 = p24.customEqualizer;
        }
        int v12_1;
        if ((p149 & 128) == 0) {
            v12_1 = p32;
        } else {
            v12_1 = p24.customEqMax;
        }
        int v13_1;
        if ((p149 & 256) == 0) {
            v13_1 = p33;
        } else {
            v13_1 = p24.findDevice;
        }
        int v14_1;
        if ((p149 & 512) == 0) {
            v14_1 = p34;
        } else {
            v14_1 = p24.headMotion;
        }
        int v15_1;
        if ((p149 & 1024) == 0) {
            v15_1 = p35;
        } else {
            v15_1 = p24.heyFindDevice;
        }
        int v5_2;
        if ((p149 & 2048) == 0) {
            v5_2 = p36;
        } else {
            v5_2 = p24.dolbyAtmos;
        }
        int v5_4;
        if ((p149 & 4096) == 0) {
            v5_4 = p37;
        } else {
            v5_4 = p24.fitDetection;
        }
        int v5_6;
        if ((p149 & 8192) == 0) {
            v5_6 = p38;
        } else {
            v5_6 = p24.autoFirmwareUpdate;
        }
        int v5_8;
        if ((p149 & 16384) == 0) {
            v5_8 = p39;
        } else {
            v5_8 = p24.wearDetection;
        }
        int v1_126;
        if ((p149 & 32768) == 0) {
            v1_126 = p40;
        } else {
            v1_126 = p24.inBoxStatus;
        }
        int v1_127;
        if ((p149 & 65536) == 0) {
            v1_127 = p41;
        } else {
            v1_127 = p24.clickTakePic;
        }
        int v1_128;
        if ((p149 & 131072) == 0) {
            v1_128 = p42;
        } else {
            v1_128 = p24.clickTakePicNew;
        }
        int v1_129;
        if ((p149 & 262144) == 0) {
            v1_129 = p43;
        } else {
            v1_129 = p24.headSetSoundRecord;
        }
        int v1_130;
        if ((p149 & 524288) == 0) {
            v1_130 = p44;
        } else {
            v1_130 = p24.immersiveRecord;
        }
        int v1_1;
        if ((p149 & 1048576) == 0) {
            v1_1 = p45;
        } else {
            v1_1 = p24.vocalEnhance;
        }
        int v1_2;
        if ((p149 & 2097152) == 0) {
            v1_2 = p46;
        } else {
            v1_2 = p24.personalNoise;
        }
        int v1_3;
        if ((p149 & 4194304) == 0) {
            v1_3 = p47;
        } else {
            v1_3 = p24.functionGuide;
        }
        int v1_4;
        if ((p149 & 8388608) == 0) {
            v1_4 = p48;
        } else {
            v1_4 = p24.fastDiscovery;
        }
        int v1_5;
        if ((p149 & 16777216) == 0) {
            v1_5 = p49;
        } else {
            v1_5 = p24.firmwareDiscovery;
        }
        int v1_6;
        if ((p149 & 33554432) == 0) {
            v1_6 = p50;
        } else {
            v1_6 = p24.openBoxPairing;
        }
        int v1_7;
        if ((p149 & 67108864) == 0) {
            v1_7 = p51;
        } else {
            v1_7 = p24.holdInBoxPairing;
        }
        int v1_8;
        if ((p149 & 134217728) == 0) {
            v1_8 = p52;
        } else {
            v1_8 = p24.pairingModeTip;
        }
        int v1_9;
        if ((p149 & 268435456) == 0) {
            v1_9 = p53;
        } else {
            v1_9 = p24.hideFromUIList;
        }
        int v1_10;
        if ((p149 & 536870912) == 0) {
            v1_10 = p54;
        } else {
            v1_10 = p24.control;
        }
        int v1_11;
        if ((p149 & 1073741824) == 0) {
            v1_11 = p55;
        } else {
            v1_11 = p24.callControl;
        }
        int v1_12;
        if ((p149 & -2147483648) == 0) {
            v1_12 = p56;
        } else {
            v1_12 = p24.musicControl;
        }
        int v1_13;
        if ((p150 & 1) == 0) {
            v1_13 = p57;
        } else {
            v1_13 = p24.controlList;
        }
        int v1_14;
        if ((p150 & 2) == 0) {
            v1_14 = p58;
        } else {
            v1_14 = p24.firmwareCheckCommandId;
        }
        int v1_15;
        if ((p150 & 4) == 0) {
            v1_15 = p59;
        } else {
            v1_15 = p24.firmwareFileCheckFlags;
        }
        int v1_16;
        if ((p150 & 8) == 0) {
            v1_16 = p60;
        } else {
            v1_16 = p24.promptVolume;
        }
        int v1_17;
        if ((p150 & 16) == 0) {
            v1_17 = p61;
        } else {
            v1_17 = p24.promptVolumeRange;
        }
        int v1_18;
        if ((p150 & 32) == 0) {
            v1_18 = p62;
        } else {
            v1_18 = p24.noiseReductionUIVersion;
        }
        int v1_19;
        if ((p150 & 64) == 0) {
            v1_19 = p63;
        } else {
            v1_19 = p24.noiseReductionMode;
        }
        int v1_21;
        if ((p150 & 128) == 0) {
            v1_21 = p64;
        } else {
            v1_21 = p24.equalizerMode;
        }
        int v1_23;
        if ((p150 & 256) == 0) {
            v1_23 = p65;
        } else {
            v1_23 = p24.equalizerModeCompat;
        }
        int v1_25;
        if ((p150 & 512) == 0) {
            v1_25 = p66;
        } else {
            v1_25 = p24.equalizerModeByColor;
        }
        int v1_27;
        if ((p150 & 1024) == 0) {
            v1_27 = p67;
        } else {
            v1_27 = p24.longPressType;
        }
        int v1_29;
        if ((p150 & 2048) == 0) {
            v1_29 = p68;
        } else {
            v1_29 = p24.equalizerModeByVersion;
        }
        int v1_31;
        if ((p150 & 4096) == 0) {
            v1_31 = p69;
        } else {
            v1_31 = p24.personalNoiseCompat;
        }
        int v1_33;
        if ((p150 & 8192) == 0) {
            v1_33 = p70;
        } else {
            v1_33 = p24.aiTranslateCompat;
        }
        int v1_35;
        if ((p150 & 16384) == 0) {
            v1_35 = p71;
        } else {
            v1_35 = p24.introductionGuideList;
        }
        int v1_36;
        if ((p150 & 32768) == 0) {
            v1_36 = p72;
        } else {
            v1_36 = p24.hearingEnhancement;
        }
        int v1_37;
        if ((p150 & 65536) == 0) {
            v1_37 = p73;
        } else {
            v1_37 = p24.hearingEnhancementNew;
        }
        int v1_38;
        if ((p150 & 131072) == 0) {
            v1_38 = p74;
        } else {
            v1_38 = p24.hearingJudgeDb;
        }
        int v1_39;
        if ((p150 & 262144) == 0) {
            v1_39 = p75;
        } else {
            v1_39 = p24.earScan;
        }
        int v1_40;
        if ((p150 & 524288) == 0) {
            v1_40 = p76;
        } else {
            v1_40 = p24.multiDevicesConnect;
        }
        int v1_41;
        if ((p150 & 1048576) == 0) {
            v1_41 = p77;
        } else {
            v1_41 = p24.multiConnectFunctions;
        }
        int v1_42;
        if ((p150 & 2097152) == 0) {
            v1_42 = p78;
        } else {
            v1_42 = p24.smartCall;
        }
        int v1_43;
        if ((p150 & 4194304) == 0) {
            v1_43 = p79;
        } else {
            v1_43 = p24.highToneQuality;
        }
        int v1_44;
        if ((p150 & 8388608) == 0) {
            v1_44 = p80;
        } else {
            v1_44 = p24.highAudio;
        }
        int v1_45;
        if ((p150 & 16777216) == 0) {
            v1_45 = p81;
        } else {
            v1_45 = p24.voiceWake;
        }
        int v1_46;
        if ((p150 & 33554432) == 0) {
            v1_46 = p82;
        } else {
            v1_46 = p24.voiceCommand;
        }
        int v1_47;
        if ((p150 & 67108864) == 0) {
            v1_47 = p83;
        } else {
            v1_47 = p24.voiceCommandItems;
        }
        int v1_48;
        if ((p150 & 134217728) == 0) {
            v1_48 = p84;
        } else {
            v1_48 = p24.incomingCallControl;
        }
        int v1_49;
        if ((p150 & 268435456) == 0) {
            v1_49 = p85;
        } else {
            v1_49 = p24.longPowerMode;
        }
        int v1_50;
        if ((p150 & 536870912) == 0) {
            v1_50 = p86;
        } else {
            v1_50 = p24.deviceLostRemind;
        }
        int v1_51;
        if ((p150 & 1073741824) == 0) {
            v1_51 = p87;
        } else {
            v1_51 = p24.related;
        }
        int v2_2;
        if ((p150 & -2147483648) == 0) {
            v2_2 = p88;
        } else {
            v2_2 = p24.gameMode;
        }
        int v1_52;
        if ((p151 & 1) == 0) {
            v1_52 = p89;
        } else {
            v1_52 = p24.gameModeList;
        }
        int v1_53;
        if ((p151 & 2) == 0) {
            v1_53 = p90;
        } else {
            v1_53 = p24.collectLogs;
        }
        int v1_54;
        if ((p151 & 4) == 0) {
            v1_54 = p91;
        } else {
            v1_54 = p24.controlGuideSupport;
        }
        int v1_55;
        if ((p151 & 8) == 0) {
            v1_55 = p92;
        } else {
            v1_55 = p24.controlAutoVolumeSupport;
        }
        int v1_56;
        if ((p151 & 16) == 0) {
            v1_56 = p93;
        } else {
            v1_56 = p24.longPressVolume;
        }
        int v1_57;
        if ((p151 & 32) == 0) {
            v1_57 = p94;
        } else {
            v1_57 = p24.tapLevelSetting;
        }
        int v1_58;
        if ((p151 & 64) == 0) {
            v1_58 = p95;
        } else {
            v1_58 = p24.diagnostic;
        }
        int v1_60;
        if ((p151 & 128) == 0) {
            v1_60 = p96;
        } else {
            v1_60 = p24.aiSummary;
        }
        int v1_62;
        if ((p151 & 256) == 0) {
            v1_62 = p97;
        } else {
            v1_62 = p24.aiSummaryToneSource;
        }
        int v1_64;
        if ((p151 & 512) == 0) {
            v1_64 = p98;
        } else {
            v1_64 = p24.aiClearCall;
        }
        int v1_66;
        if ((p151 & 1024) == 0) {
            v1_66 = p99;
        } else {
            v1_66 = p24.aiTranslate;
        }
        int v1_68;
        if ((p151 & 2048) == 0) {
            v1_68 = p100;
        } else {
            v1_68 = p24.functionIntroductionGuide;
        }
        int v1_70;
        if ((p151 & 4096) == 0) {
            v1_70 = p101;
        } else {
            v1_70 = p24.bassEngineSupport;
        }
        int v1_72;
        if ((p151 & 8192) == 0) {
            v1_72 = p102;
        } else {
            v1_72 = p24.spineHealth;
        }
        int v1_74;
        if ((p151 & 16384) == 0) {
            v1_74 = p103;
        } else {
            v1_74 = p24.spatialTypes;
        }
        int v1_75;
        if ((p151 & 32768) == 0) {
            v1_75 = p104;
        } else {
            v1_75 = p24.spatialVip;
        }
        int v1_76;
        if ((p151 & 65536) == 0) {
            v1_76 = p105;
        } else {
            v1_76 = p24.supportPinch;
        }
        int v1_77;
        if ((p151 & 131072) == 0) {
            v1_77 = p106;
        } else {
            v1_77 = p24.gameEqPkgList;
        }
        int v1_78;
        if ((p151 & 262144) == 0) {
            v1_78 = p107;
        } else {
            v1_78 = p24.gameEqualizer;
        }
        int v1_79;
        if ((p151 & 524288) == 0) {
            v1_79 = p108;
        } else {
            v1_79 = p24.gameSoundList;
        }
        int v1_80;
        if ((p151 & 1048576) == 0) {
            v1_80 = p109;
        } else {
            v1_80 = p24.rlmMoreFunction;
        }
        int v1_81;
        if ((p151 & 2097152) == 0) {
            v1_81 = p110;
        } else {
            v1_81 = p24.autoSwitchLink;
        }
        int v1_82;
        if ((p151 & 4194304) == 0) {
            v1_82 = p111;
        } else {
            v1_82 = p24.autoBTBond;
        }
        int v1_83;
        if ((p151 & 8388608) == 0) {
            v1_83 = p112;
        } else {
            v1_83 = p24.feedback;
        }
        int v1_84;
        if ((p151 & 16777216) == 0) {
            v1_84 = p113;
        } else {
            v1_84 = p24.showTurnAutoSwitchOnDialog;
        }
        int v1_85;
        if ((p151 & 33554432) == 0) {
            v1_85 = p114;
        } else {
            v1_85 = p24.leFilterFunctions;
        }
        int v1_86;
        if ((p151 & 67108864) == 0) {
            v1_86 = p115;
        } else {
            v1_86 = p24.customDress;
        }
        int v1_87;
        if ((p151 & 134217728) == 0) {
            v1_87 = p116;
        } else {
            v1_87 = p24.carouselDress;
        }
        int v1_88;
        if ((p151 & 268435456) == 0) {
            v1_88 = p117;
        } else {
            v1_88 = p24.spatialDescriptionType;
        }
        int v1_89;
        if ((p151 & 536870912) == 0) {
            v1_89 = p118;
        } else {
            v1_89 = p24.minOtaBattery;
        }
        int v1_90;
        if ((p151 & 1073741824) == 0) {
            v1_90 = p119;
        } else {
            v1_90 = p24.spatialHiResMutex;
        }
        java.util.List v3_2;
        if ((p151 & -2147483648) == 0) {
            v3_2 = p120;
        } else {
            v3_2 = p24.gameSoundMutexes;
        }
        int v1_91;
        if ((p152 & 1) == 0) {
            v1_91 = p121;
        } else {
            v1_91 = p24.cleanGuide;
        }
        int v1_92;
        if ((p152 & 2) == 0) {
            v1_92 = p122;
        } else {
            v1_92 = p24.honorWall;
        }
        int v1_93;
        if ((p152 & 4) == 0) {
            v1_93 = p123;
        } else {
            v1_93 = p24.strongNoiseReductionRealTime;
        }
        int v1_94;
        if ((p152 & 8) == 0) {
            v1_94 = p124;
        } else {
            v1_94 = p24.dialogTags;
        }
        int v1_95;
        if ((p152 & 16) == 0) {
            v1_95 = p125;
        } else {
            v1_95 = p24.tutorialGuide;
        }
        int v1_96;
        if ((p152 & 32) == 0) {
            v1_96 = p126;
        } else {
            v1_96 = p24.wearingVideoTutorial;
        }
        int v1_97;
        if ((p152 & 64) == 0) {
            v1_97 = p127;
        } else {
            v1_97 = p24.adaptiveVolume;
        }
        int v1_99;
        if ((p152 & 128) == 0) {
            v1_99 = p128;
        } else {
            v1_99 = p24.adaptiveEar;
        }
        int v1_101;
        if ((p152 & 256) == 0) {
            v1_101 = p129;
        } else {
            v1_101 = p24.speechPerception;
        }
        int v1_103;
        if ((p152 & 512) == 0) {
            v1_103 = p130;
        } else {
            v1_103 = p24.firmwareTrack;
        }
        int v1_105;
        if ((p152 & 1024) == 0) {
            v1_105 = p131;
        } else {
            v1_105 = p24.meetingAssistant;
        }
        int v1_107;
        if ((p152 & 2048) == 0) {
            v1_107 = p132;
        } else {
            v1_107 = p24.spatialEarphoneFirst;
        }
        int v1_109;
        if ((p152 & 4096) == 0) {
            v1_109 = p133;
        } else {
            v1_109 = p24.defaultSoundChannelSwitchOn;
        }
        int v1_111;
        if ((p152 & 8192) == 0) {
            v1_111 = p134;
        } else {
            v1_111 = p24.customEqFrequency;
        }
        int v1_113;
        if ((p152 & 16384) == 0) {
            v1_113 = p135;
        } else {
            v1_113 = p24.spyTap;
        }
        int v1_114;
        if ((p152 & 32768) == 0) {
            v1_114 = p136;
        } else {
            v1_114 = p24.swiftPair;
        }
        int v1_115;
        if ((p152 & 65536) == 0) {
            v1_115 = p137;
        } else {
            v1_115 = p24.hearingOptimize;
        }
        int v1_116;
        if ((p152 & 131072) == 0) {
            v1_116 = p138;
        } else {
            v1_116 = p24.customEqUiVersion;
        }
        int v1_117;
        if ((p152 & 262144) == 0) {
            v1_117 = p139;
        } else {
            v1_117 = p24.appUpdateRemindVersion;
        }
        int v1_118;
        if ((p152 & 524288) == 0) {
            v1_118 = p140;
        } else {
            v1_118 = p24.dressFilterList;
        }
        int v1_119;
        if ((p152 & 1048576) == 0) {
            v1_119 = p141;
        } else {
            v1_119 = p24.whiteNoise;
        }
        int v1_120;
        if ((p152 & 2097152) == 0) {
            v1_120 = p142;
        } else {
            v1_120 = p24.sleepDetection;
        }
        int v1_121;
        if ((p152 & 4194304) == 0) {
            v1_121 = p143;
        } else {
            v1_121 = p24.deviceInfo;
        }
        int v1_122;
        if ((p152 & 8388608) == 0) {
            v1_122 = p144;
        } else {
            v1_122 = p24.upgradeMtu;
        }
        int v1_123;
        if ((p152 & 16777216) == 0) {
            v1_123 = p145;
        } else {
            v1_123 = p24.brLeCoexist;
        }
        int v1_124;
        if ((p152 & 33554432) == 0) {
            v1_124 = p146;
        } else {
            v1_124 = p24.mutexFunctions;
        }
        int v1_125;
        if ((p152 & 67108864) == 0) {
            v1_125 = p147;
        } else {
            v1_125 = p24.pairingInBoxCount;
        }
        int v149_1;
        if ((p152 & 134217728) == 0) {
            v149_1 = p148;
        } else {
            v149_1 = p24.newFunctionGuide;
        }
        return p24.copy(v5_9, v6_0, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v5_2, v5_4, v5_6, v5_8, v1_126, v1_127, v1_128, v1_129, v1_130, v1_1, v1_2, v1_3, v1_4, v1_5, v1_6, v1_7, v1_8, v1_9, v1_10, v1_11, v1_12, v1_13, v1_14, v1_15, v1_16, v1_17, v1_18, v1_19, v1_21, v1_23, v1_25, v1_27, v1_29, v1_31, v1_33, v1_35, v1_36, v1_37, v1_38, v1_39, v1_40, v1_41, v1_42, v1_43, v1_44, v1_45, v1_46, v1_47, v1_48, v1_49, v1_50, v1_51, v2_2, v1_52, v1_53, v1_54, v1_55, v1_56, v1_57, v1_58, v1_60, v1_62, v1_64, v1_66, v1_68, v1_70, v1_72, v1_74, v1_75, v1_76, v1_77, v1_78, v1_79, v1_80, v1_81, v1_82, v1_83, v1_84, v1_85, v1_86, v1_87, v1_88, v1_89, v1_90, v3_2, v1_91, v1_92, v1_93, v1_94, v1_95, v1_96, v1_97, v1_99, v1_101, v1_103, v1_105, v1_107, v1_109, v1_111, v1_113, v1_114, v1_115, v1_116, v1_117, v1_118, v1_119, v1_120, v1_121, v1_122, v1_123, v1_124, v1_125, v149_1);
    }

    public static synthetic int d(com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode p0)
    {
        return com.oplus.melody.common.data.WhitelistConfigDTO$Function.getEqualizerModeByColorId$lambda$4(p0);
    }

    private static final int getEqualizerModeByColorId$lambda$4(com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode p0)
    {
        return p0.getOrder();
    }

    private static final int getEqualizerModeByColorId$lambda$5(Fd.l p0, Object p1)
    {
        return ((Number) p0.invoke(p1)).intValue();
    }

    private static synthetic void getGameEqualizer$annotations()
    {
        return;
    }

    public static synthetic void getHeyFindDevice$annotations()
    {
        return;
    }

    public final int component1()
    {
        return this.opsReduction;
    }

    public final int component10()
    {
        return this.headMotion;
    }

    public final java.util.List component100()
    {
        return this.dialogTags;
    }

    public final int component101()
    {
        return this.tutorialGuide;
    }

    public final int component102()
    {
        return this.wearingVideoTutorial;
    }

    public final int component103()
    {
        return this.adaptiveVolume;
    }

    public final int component104()
    {
        return this.adaptiveEar;
    }

    public final int component105()
    {
        return this.speechPerception;
    }

    public final int component106()
    {
        return this.firmwareTrack;
    }

    public final int component107()
    {
        return this.meetingAssistant;
    }

    public final int component108()
    {
        return this.spatialEarphoneFirst;
    }

    public final int component109()
    {
        return this.defaultSoundChannelSwitchOn;
    }

    public final int component11()
    {
        return this.heyFindDevice;
    }

    public final java.util.List component110()
    {
        return this.customEqFrequency;
    }

    public final int component111()
    {
        return this.spyTap;
    }

    public final int component112()
    {
        return this.swiftPair;
    }

    public final int component113()
    {
        return this.hearingOptimize;
    }

    public final int component114()
    {
        return this.customEqUiVersion;
    }

    public final int component115()
    {
        return this.appUpdateRemindVersion;
    }

    public final java.util.List component116()
    {
        return this.dressFilterList;
    }

    public final int component117()
    {
        return this.whiteNoise;
    }

    public final int component118()
    {
        return this.sleepDetection;
    }

    public final int component119()
    {
        return this.deviceInfo;
    }

    public final int component12()
    {
        return this.dolbyAtmos;
    }

    public final int component120()
    {
        return this.upgradeMtu;
    }

    public final int component121()
    {
        return this.brLeCoexist;
    }

    public final java.util.List component122()
    {
        return this.mutexFunctions;
    }

    public final int component123()
    {
        return this.pairingInBoxCount;
    }

    public final int component124()
    {
        return this.newFunctionGuide;
    }

    public final int component13()
    {
        return this.fitDetection;
    }

    public final int component14()
    {
        return this.autoFirmwareUpdate;
    }

    public final int component15()
    {
        return this.wearDetection;
    }

    public final int component16()
    {
        return this.inBoxStatus;
    }

    public final int component17()
    {
        return this.clickTakePic;
    }

    public final int component18()
    {
        return this.clickTakePicNew;
    }

    public final int component19()
    {
        return this.headSetSoundRecord;
    }

    public final int component2()
    {
        return this.zenMode;
    }

    public final int component20()
    {
        return this.immersiveRecord;
    }

    public final int component21()
    {
        return this.vocalEnhance;
    }

    public final int component22()
    {
        return this.personalNoise;
    }

    public final int component23()
    {
        return this.functionGuide;
    }

    public final int component24()
    {
        return this.fastDiscovery;
    }

    public final int component25()
    {
        return this.firmwareDiscovery;
    }

    public final int component26()
    {
        return this.openBoxPairing;
    }

    public final int component27()
    {
        return this.holdInBoxPairing;
    }

    public final int component28()
    {
        return this.pairingModeTip;
    }

    public final int component29()
    {
        return this.hideFromUIList;
    }

    public final int component3()
    {
        return this.batteryInfo;
    }

    public final java.util.List component30()
    {
        return this.control;
    }

    public final java.util.List component31()
    {
        return this.callControl;
    }

    public final java.util.List component32()
    {
        return this.musicControl;
    }

    public final java.util.List component33()
    {
        return this.controlList;
    }

    public final int component34()
    {
        return this.firmwareCheckCommandId;
    }

    public final int component35()
    {
        return this.firmwareFileCheckFlags;
    }

    public final int component36()
    {
        return this.promptVolume;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$PromptVolumeRange component37()
    {
        return this.promptVolumeRange;
    }

    public final int component38()
    {
        return this.noiseReductionUIVersion;
    }

    public final java.util.List component39()
    {
        return this.noiseReductionMode;
    }

    public final int component4()
    {
        return this.heyMelodyDownload;
    }

    public final java.util.List component40()
    {
        return this.equalizerMode;
    }

    public final java.util.List component41()
    {
        return this.equalizerModeCompat;
    }

    public final java.util.List component42()
    {
        return this.equalizerModeByColor;
    }

    public final int component43()
    {
        return this.longPressType;
    }

    public final java.util.List component44()
    {
        return this.equalizerModeByVersion;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$PersonalNoiseCompat component45()
    {
        return this.personalNoiseCompat;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$AiTranslateCompat component46()
    {
        return this.aiTranslateCompat;
    }

    public final java.util.List component47()
    {
        return this.introductionGuideList;
    }

    public final int component48()
    {
        return this.hearingEnhancement;
    }

    public final int component49()
    {
        return this.hearingEnhancementNew;
    }

    public final int component5()
    {
        return this.batteryRadix;
    }

    public final int component50()
    {
        return this.hearingJudgeDb;
    }

    public final int component51()
    {
        return this.earScan;
    }

    public final int component52()
    {
        return this.multiDevicesConnect;
    }

    public final java.util.List component53()
    {
        return this.multiConnectFunctions;
    }

    public final int component54()
    {
        return this.smartCall;
    }

    public final int component55()
    {
        return this.highToneQuality;
    }

    public final int component56()
    {
        return this.highAudio;
    }

    public final int component57()
    {
        return this.voiceWake;
    }

    public final int component58()
    {
        return this.voiceCommand;
    }

    public final java.util.List component59()
    {
        return this.voiceCommandItems;
    }

    public final int component6()
    {
        return this.equalizer;
    }

    public final int component60()
    {
        return this.incomingCallControl;
    }

    public final int component61()
    {
        return this.longPowerMode;
    }

    public final int component62()
    {
        return this.deviceLostRemind;
    }

    public final int component63()
    {
        return this.related;
    }

    public final int component64()
    {
        return this.gameMode;
    }

    public final java.util.List component65()
    {
        return this.gameModeList;
    }

    public final int component66()
    {
        return this.collectLogs;
    }

    public final int component67()
    {
        return this.controlGuideSupport;
    }

    public final int component68()
    {
        return this.controlAutoVolumeSupport;
    }

    public final int component69()
    {
        return this.longPressVolume;
    }

    public final int component7()
    {
        return this.customEqualizer;
    }

    public final int component70()
    {
        return this.tapLevelSetting;
    }

    public final int component71()
    {
        return this.diagnostic;
    }

    public final int component72()
    {
        return this.aiSummary;
    }

    public final int component73()
    {
        return this.aiSummaryToneSource;
    }

    public final int component74()
    {
        return this.aiClearCall;
    }

    public final int component75()
    {
        return this.aiTranslate;
    }

    public final int component76()
    {
        return this.functionIntroductionGuide;
    }

    public final int component77()
    {
        return this.bassEngineSupport;
    }

    public final int component78()
    {
        return this.spineHealth;
    }

    public final java.util.List component79()
    {
        return this.spatialTypes;
    }

    public final int component8()
    {
        return this.customEqMax;
    }

    public final int component80()
    {
        return this.spatialVip;
    }

    public final int component81()
    {
        return this.supportPinch;
    }

    public final java.util.List component82()
    {
        return this.gameEqPkgList;
    }

    public final java.util.List component84()
    {
        return this.gameSoundList;
    }

    public final int component85()
    {
        return this.rlmMoreFunction;
    }

    public final int component86()
    {
        return this.autoSwitchLink;
    }

    public final int component87()
    {
        return this.autoBTBond;
    }

    public final int component88()
    {
        return this.feedback;
    }

    public final boolean component89()
    {
        return this.showTurnAutoSwitchOnDialog;
    }

    public final int component9()
    {
        return this.findDevice;
    }

    public final java.util.List component90()
    {
        return this.leFilterFunctions;
    }

    public final int component91()
    {
        return this.customDress;
    }

    public final int component92()
    {
        return this.carouselDress;
    }

    public final int component93()
    {
        return this.spatialDescriptionType;
    }

    public final int component94()
    {
        return this.minOtaBattery;
    }

    public final int component95()
    {
        return this.spatialHiResMutex;
    }

    public final java.util.List component96()
    {
        return this.gameSoundMutexes;
    }

    public final int component97()
    {
        return this.cleanGuide;
    }

    public final int component98()
    {
        return this.honorWall;
    }

    public final int component99()
    {
        return this.strongNoiseReductionRealTime;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$Function copy(int p126, int p127, int p128, int p129, int p130, int p131, int p132, int p133, int p134, int p135, int p136, int p137, int p138, int p139, int p140, int p141, int p142, int p143, int p144, int p145, int p146, int p147, int p148, int p149, int p150, int p151, int p152, int p153, int p154, java.util.List p155, java.util.List p156, java.util.List p157, java.util.List p158, int p159, int p160, int p161, com.oplus.melody.common.data.WhitelistConfigDTO$PromptVolumeRange p162, int p163, java.util.List p164, java.util.List p165, java.util.List p166, java.util.List p167, int p168, java.util.List p169, com.oplus.melody.common.data.WhitelistConfigDTO$PersonalNoiseCompat p170, com.oplus.melody.common.data.WhitelistConfigDTO$AiTranslateCompat p171, java.util.List p172, int p173, int p174, int p175, int p176, int p177, java.util.List p178, int p179, int p180, int p181, int p182, int p183, java.util.List p184, int p185, int p186, int p187, int p188, int p189, java.util.List p190, int p191, int p192, int p193, int p194, int p195, int p196, int p197, int p198, int p199, int p200, int p201, int p202, int p203, java.util.List p204, int p205, int p206, java.util.List p207, Integer p208, java.util.List p209, int p210, int p211, int p212, int p213, boolean p214, java.util.List p215, int p216, int p217, int p218, int p219, int p220, java.util.List p221, int p222, int p223, int p224, java.util.List p225, int p226, int p227, int p228, int p229, int p230, int p231, int p232, int p233, int p234, java.util.List p235, int p236, int p237, int p238, int p239, int p240, java.util.List p241, int p242, int p243, int p244, int p245, int p246, java.util.List p247, int p248, int p249)
    {
        return new com.oplus.melody.common.data.WhitelistConfigDTO$Function(p126, p127, p128, p129, p130, p131, p132, p133, p134, p135, p136, p137, p138, p139, p140, p141, p142, p143, p144, p145, p146, p147, p148, p149, p150, p151, p152, p153, p154, p155, p156, p157, p158, p159, p160, p161, p162, p163, p164, p165, p166, p167, p168, p169, p170, p171, p172, p173, p174, p175, p176, p177, p178, p179, p180, p181, p182, p183, p184, p185, p186, p187, p188, p189, p190, p191, p192, p193, p194, p195, p196, p197, p198, p199, p200, p201, p202, p203, p204, p205, p206, p207, p208, p209, p210, p211, p212, p213, p214, p215, p216, p217, p218, p219, p220, p221, p222, p223, p224, p225, p226, p227, p228, p229, p230, p231, p232, p233, p234, p235, p236, p237, p238, p239, p240, p241, p242, p243, p244, p245, p246, p247, p248, p249);
    }

    public final int describeContents()
    {
        return 0;
    }

    public final int getAdaptiveEar()
    {
        return this.adaptiveEar;
    }

    public final int getAdaptiveVolume()
    {
        return this.adaptiveVolume;
    }

    public final int getAiClearCall()
    {
        return this.aiClearCall;
    }

    public final int getAiSummary()
    {
        return this.aiSummary;
    }

    public final int getAiSummaryToneSource()
    {
        return this.aiSummaryToneSource;
    }

    public final int getAiTranslate()
    {
        return this.aiTranslate;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$AiTranslateCompat getAiTranslateCompat()
    {
        return this.aiTranslateCompat;
    }

    public final int getAppUpdateRemindVersion()
    {
        return this.appUpdateRemindVersion;
    }

    public final int getAutoBTBond()
    {
        return this.autoBTBond;
    }

    public final int getAutoFirmwareUpdate()
    {
        return this.autoFirmwareUpdate;
    }

    public final int getAutoSwitchLink()
    {
        return this.autoSwitchLink;
    }

    public final int getBassEngineSupport()
    {
        return this.bassEngineSupport;
    }

    public final int getBatteryInfo()
    {
        return this.batteryInfo;
    }

    public final int getBatteryRadix()
    {
        return this.batteryRadix;
    }

    public final int getBrLeCoexist()
    {
        return this.brLeCoexist;
    }

    public final java.util.List getCallControl()
    {
        return this.callControl;
    }

    public final int getCarouselDress()
    {
        return this.carouselDress;
    }

    public final int getCleanGuide()
    {
        return this.cleanGuide;
    }

    public final int getClickTakePic()
    {
        return this.clickTakePic;
    }

    public final int getClickTakePicNew()
    {
        return this.clickTakePicNew;
    }

    public final int getCollectLogs()
    {
        return this.collectLogs;
    }

    public final java.util.List getControl()
    {
        return this.control;
    }

    public final int getControlAutoVolumeSupport()
    {
        return this.controlAutoVolumeSupport;
    }

    public final int getControlGuideSupport()
    {
        return this.controlGuideSupport;
    }

    public final java.util.List getControlList()
    {
        return this.controlList;
    }

    public final int getCustomDress()
    {
        return this.customDress;
    }

    public final java.util.List getCustomEqFrequency()
    {
        return this.customEqFrequency;
    }

    public final int getCustomEqMax()
    {
        return this.customEqMax;
    }

    public final int getCustomEqUiVersion()
    {
        return this.customEqUiVersion;
    }

    public final int getCustomEqualizer()
    {
        return this.customEqualizer;
    }

    public final int getDefaultSoundChannelSwitchOn()
    {
        return this.defaultSoundChannelSwitchOn;
    }

    public final int getDeviceInfo()
    {
        return this.deviceInfo;
    }

    public final int getDeviceLostRemind()
    {
        return this.deviceLostRemind;
    }

    public final int getDiagnostic()
    {
        return this.diagnostic;
    }

    public final java.util.List getDialogTags()
    {
        return this.dialogTags;
    }

    public final int getDolbyAtmos()
    {
        return this.dolbyAtmos;
    }

    public final java.util.List getDressFilterList()
    {
        return this.dressFilterList;
    }

    public final int getEarScan()
    {
        return this.earScan;
    }

    public final int getEqualizer()
    {
        return this.equalizer;
    }

    public final java.util.List getEqualizerMode()
    {
        return this.equalizerMode;
    }

    public final java.util.List getEqualizerModeByColor()
    {
        return this.equalizerModeByColor;
    }

    public final java.util.List getEqualizerModeByColorId(int p6)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        String v1_2 = this.equalizerModeCompat;
        if (v1_2 != null) {
            v0_1.addAll(((java.util.Collection) v1_2));
        }
        String v1_9 = this.equalizerModeByColor;
        if (v1_9 != null) {
            String v1_10 = ((Iterable) v1_9);
            java.util.ArrayList v2_0 = new java.util.ArrayList();
            String v1_0 = v1_10.iterator();
            while (v1_0.hasNext()) {
                Object v3_3 = v1_0.next();
                if (((com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode) v3_3).getColorId() == p6) {
                    v2_0.add(v3_3);
                }
            }
            v0_1.addAll(v2_0);
        }
        java.util.Comparator v6_1 = this.equalizerModeByVersion;
        if (v6_1 != null) {
            String v1_1 = com.oplus.melody.common.util.j.a;
            if (v1_1 == null) {
                kotlin.jvm.internal.i.j("context");
                throw 0;
            } else {
                String v1_3 = com.oplus.melody.common.util.K.j(v1_1);
                java.util.Comparator v6_4 = ((Iterable) v6_1);
                java.util.ArrayList v2_2 = new java.util.ArrayList();
                java.util.Comparator v6_5 = v6_4.iterator();
                while (v6_5.hasNext()) {
                    Object v3_2 = v6_5.next();
                    if (v1_3 >= ((com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode) v3_2).getMinAppVersion()) {
                        v2_2.add(v3_2);
                    }
                }
                v0_1.addAll(v2_2);
            }
        }
        java.util.Comparator v6_6 = this.equalizerMode;
        if (v6_6 != null) {
            v0_1.addAll(((java.util.Collection) v6_6));
        }
        java.util.Comparator v6_10 = java.util.Comparator.comparingInt(new L8.d(new B9.n(2)));
        kotlin.jvm.internal.i.d(v6_10, "comparingInt(...)");
        td.o.k(v0_1, v6_10);
        return v0_1;
    }

    public final java.util.List getEqualizerModeByVersion()
    {
        return this.equalizerModeByVersion;
    }

    public final java.util.List getEqualizerModeCompat()
    {
        return this.equalizerModeCompat;
    }

    public final int getFastDiscovery()
    {
        return this.fastDiscovery;
    }

    public final int getFeedback()
    {
        return this.feedback;
    }

    public final int getFindDevice()
    {
        return this.findDevice;
    }

    public final int getFirmwareCheckCommandId()
    {
        return this.firmwareCheckCommandId;
    }

    public final int getFirmwareDiscovery()
    {
        return this.firmwareDiscovery;
    }

    public final int getFirmwareFileCheckFlags()
    {
        return this.firmwareFileCheckFlags;
    }

    public final int getFirmwareTrack()
    {
        return this.firmwareTrack;
    }

    public final int getFitDetection()
    {
        return this.fitDetection;
    }

    public final int getFunctionGuide()
    {
        return this.functionGuide;
    }

    public final int getFunctionIntroductionGuide()
    {
        return this.functionIntroductionGuide;
    }

    public final java.util.List getGameEqPkgList()
    {
        return this.gameEqPkgList;
    }

    public final int getGameMode()
    {
        return this.gameMode;
    }

    public final java.util.List getGameModeList()
    {
        return this.gameModeList;
    }

    public final java.util.List getGameSoundList()
    {
        return this.gameSoundList;
    }

    public final java.util.List getGameSoundMutexes()
    {
        return this.gameSoundMutexes;
    }

    public final int getHeadMotion()
    {
        return this.headMotion;
    }

    public final int getHeadSetSoundRecord()
    {
        return this.headSetSoundRecord;
    }

    public final int getHearingEnhancement()
    {
        return this.hearingEnhancement;
    }

    public final int getHearingEnhancementNew()
    {
        return this.hearingEnhancementNew;
    }

    public final int getHearingJudgeDb()
    {
        return this.hearingJudgeDb;
    }

    public final int getHearingOptimize()
    {
        return this.hearingOptimize;
    }

    public final int getHeyFindDevice()
    {
        return this.heyFindDevice;
    }

    public final int getHeyMelodyDownload()
    {
        return this.heyMelodyDownload;
    }

    public final int getHideFromUIList()
    {
        return this.hideFromUIList;
    }

    public final int getHighAudio()
    {
        return this.highAudio;
    }

    public final int getHighToneQuality()
    {
        return this.highToneQuality;
    }

    public final int getHoldInBoxPairing()
    {
        return this.holdInBoxPairing;
    }

    public final int getHonorWall()
    {
        return this.honorWall;
    }

    public final int getImmersiveRecord()
    {
        return this.immersiveRecord;
    }

    public final int getInBoxStatus()
    {
        return this.inBoxStatus;
    }

    public final int getIncomingCallControl()
    {
        return this.incomingCallControl;
    }

    public final java.util.List getIntroductionGuideList()
    {
        return this.introductionGuideList;
    }

    public final java.util.List getLeFilterFunctions()
    {
        return this.leFilterFunctions;
    }

    public final int getLongPowerMode()
    {
        return this.longPowerMode;
    }

    public final int getLongPressType()
    {
        return this.longPressType;
    }

    public final int getLongPressVolume()
    {
        return this.longPressVolume;
    }

    public final int getMeetingAssistant()
    {
        return this.meetingAssistant;
    }

    public final int getMinOtaBattery()
    {
        return this.minOtaBattery;
    }

    public final java.util.List getMultiConnectFunctions()
    {
        return this.multiConnectFunctions;
    }

    public final int getMultiDevicesConnect()
    {
        return this.multiDevicesConnect;
    }

    public final java.util.List getMusicControl()
    {
        return this.musicControl;
    }

    public final java.util.List getMutexFunctions()
    {
        return this.mutexFunctions;
    }

    public final int getNewFunctionGuide()
    {
        return this.newFunctionGuide;
    }

    public final java.util.List getNoiseReductionMode()
    {
        return this.noiseReductionMode;
    }

    public final int getNoiseReductionUIVersion()
    {
        return this.noiseReductionUIVersion;
    }

    public final int getOpenBoxPairing()
    {
        return this.openBoxPairing;
    }

    public final int getOpsReduction()
    {
        return this.opsReduction;
    }

    public final int getPairingInBoxCount()
    {
        return this.pairingInBoxCount;
    }

    public final int getPairingModeTip()
    {
        return this.pairingModeTip;
    }

    public final int getPersonalNoise()
    {
        return this.personalNoise;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$PersonalNoiseCompat getPersonalNoiseCompat()
    {
        return this.personalNoiseCompat;
    }

    public final int getPromptVolume()
    {
        return this.promptVolume;
    }

    public final com.oplus.melody.common.data.WhitelistConfigDTO$PromptVolumeRange getPromptVolumeRange()
    {
        return this.promptVolumeRange;
    }

    public final int getRelated()
    {
        return this.related;
    }

    public final int getRlmMoreFunction()
    {
        return this.rlmMoreFunction;
    }

    public final boolean getShowTurnAutoSwitchOnDialog()
    {
        return this.showTurnAutoSwitchOnDialog;
    }

    public final int getSleepDetection()
    {
        return this.sleepDetection;
    }

    public final int getSmartCall()
    {
        return this.smartCall;
    }

    public final int getSpatialDescriptionType()
    {
        return this.spatialDescriptionType;
    }

    public final int getSpatialEarphoneFirst()
    {
        return this.spatialEarphoneFirst;
    }

    public final int getSpatialHiResMutex()
    {
        return this.spatialHiResMutex;
    }

    public final java.util.List getSpatialTypes()
    {
        return this.spatialTypes;
    }

    public final int getSpatialVip()
    {
        return this.spatialVip;
    }

    public final int getSpeechPerception()
    {
        return this.speechPerception;
    }

    public final int getSpineHealth()
    {
        return this.spineHealth;
    }

    public final int getSpyTap()
    {
        return this.spyTap;
    }

    public final int getStrongNoiseReductionRealTime()
    {
        return this.strongNoiseReductionRealTime;
    }

    public final int getSupportPinch()
    {
        return this.supportPinch;
    }

    public final int getSwiftPair()
    {
        return this.swiftPair;
    }

    public final int getTapLevelSetting()
    {
        return this.tapLevelSetting;
    }

    public final int getTutorialGuide()
    {
        return this.tutorialGuide;
    }

    public final int getUpgradeMtu()
    {
        return this.upgradeMtu;
    }

    public final int getVocalEnhance()
    {
        return this.vocalEnhance;
    }

    public final int getVoiceCommand()
    {
        return this.voiceCommand;
    }

    public final java.util.List getVoiceCommandItems()
    {
        return this.voiceCommandItems;
    }

    public final int getVoiceWake()
    {
        return this.voiceWake;
    }

    public final int getWearDetection()
    {
        return this.wearDetection;
    }

    public final int getWearingVideoTutorial()
    {
        return this.wearingVideoTutorial;
    }

    public final int getWhiteNoise()
    {
        return this.whiteNoise;
    }

    public final int getZenMode()
    {
        return this.zenMode;
    }

    public final void setAdaptiveEar(int p1)
    {
        this.adaptiveEar = p1;
        return;
    }

    public final void setAdaptiveVolume(int p1)
    {
        this.adaptiveVolume = p1;
        return;
    }

    public final void setAiClearCall(int p1)
    {
        this.aiClearCall = p1;
        return;
    }

    public final void setAiSummary(int p1)
    {
        this.aiSummary = p1;
        return;
    }

    public final void setAiSummaryToneSource(int p1)
    {
        this.aiSummaryToneSource = p1;
        return;
    }

    public final void setAiTranslate(int p1)
    {
        this.aiTranslate = p1;
        return;
    }

    public final void setAiTranslateCompat(com.oplus.melody.common.data.WhitelistConfigDTO$AiTranslateCompat p1)
    {
        this.aiTranslateCompat = p1;
        return;
    }

    public final void setAppUpdateRemindVersion(int p1)
    {
        this.appUpdateRemindVersion = p1;
        return;
    }

    public final void setAutoBTBond(int p1)
    {
        this.autoBTBond = p1;
        return;
    }

    public final void setAutoFirmwareUpdate(int p1)
    {
        this.autoFirmwareUpdate = p1;
        return;
    }

    public final void setAutoSwitchLink(int p1)
    {
        this.autoSwitchLink = p1;
        return;
    }

    public final void setBassEngineSupport(int p1)
    {
        this.bassEngineSupport = p1;
        return;
    }

    public final void setBatteryInfo(int p1)
    {
        this.batteryInfo = p1;
        return;
    }

    public final void setBatteryRadix(int p1)
    {
        this.batteryRadix = p1;
        return;
    }

    public final void setBrLeCoexist(int p1)
    {
        this.brLeCoexist = p1;
        return;
    }

    public final void setCallControl(java.util.List p1)
    {
        this.callControl = p1;
        return;
    }

    public final void setCarouselDress(int p1)
    {
        this.carouselDress = p1;
        return;
    }

    public final void setCleanGuide(int p1)
    {
        this.cleanGuide = p1;
        return;
    }

    public final void setClickTakePic(int p1)
    {
        this.clickTakePic = p1;
        return;
    }

    public final void setClickTakePicNew(int p1)
    {
        this.clickTakePicNew = p1;
        return;
    }

    public final void setCollectLogs(int p1)
    {
        this.collectLogs = p1;
        return;
    }

    public final void setControl(java.util.List p1)
    {
        this.control = p1;
        return;
    }

    public final void setControlAutoVolumeSupport(int p1)
    {
        this.controlAutoVolumeSupport = p1;
        return;
    }

    public final void setControlGuideSupport(int p1)
    {
        this.controlGuideSupport = p1;
        return;
    }

    public final void setControlList(java.util.List p1)
    {
        this.controlList = p1;
        return;
    }

    public final void setCustomDress(int p1)
    {
        this.customDress = p1;
        return;
    }

    public final void setCustomEqFrequency(java.util.List p1)
    {
        this.customEqFrequency = p1;
        return;
    }

    public final void setCustomEqMax(int p1)
    {
        this.customEqMax = p1;
        return;
    }

    public final void setCustomEqUiVersion(int p1)
    {
        this.customEqUiVersion = p1;
        return;
    }

    public final void setCustomEqualizer(int p1)
    {
        this.customEqualizer = p1;
        return;
    }

    public final void setDefaultSoundChannelSwitchOn(int p1)
    {
        this.defaultSoundChannelSwitchOn = p1;
        return;
    }

    public final void setDeviceInfo(int p1)
    {
        this.deviceInfo = p1;
        return;
    }

    public final void setDeviceLostRemind(int p1)
    {
        this.deviceLostRemind = p1;
        return;
    }

    public final void setDiagnostic(int p1)
    {
        this.diagnostic = p1;
        return;
    }

    public final void setDialogTags(java.util.List p1)
    {
        this.dialogTags = p1;
        return;
    }

    public final void setDolbyAtmos(int p1)
    {
        this.dolbyAtmos = p1;
        return;
    }

    public final void setDressFilterList(java.util.List p1)
    {
        this.dressFilterList = p1;
        return;
    }

    public final void setEarScan(int p1)
    {
        this.earScan = p1;
        return;
    }

    public final void setEqualizer(int p1)
    {
        this.equalizer = p1;
        return;
    }

    public final void setEqualizerMode(java.util.List p1)
    {
        this.equalizerMode = p1;
        return;
    }

    public final void setEqualizerModeByColor(java.util.List p1)
    {
        this.equalizerModeByColor = p1;
        return;
    }

    public final void setEqualizerModeByVersion(java.util.List p1)
    {
        this.equalizerModeByVersion = p1;
        return;
    }

    public final void setEqualizerModeCompat(java.util.List p1)
    {
        this.equalizerModeCompat = p1;
        return;
    }

    public final void setFastDiscovery(int p1)
    {
        this.fastDiscovery = p1;
        return;
    }

    public final void setFeedback(int p1)
    {
        this.feedback = p1;
        return;
    }

    public final void setFindDevice(int p1)
    {
        this.findDevice = p1;
        return;
    }

    public final void setFirmwareCheckCommandId(int p1)
    {
        this.firmwareCheckCommandId = p1;
        return;
    }

    public final void setFirmwareDiscovery(int p1)
    {
        this.firmwareDiscovery = p1;
        return;
    }

    public final void setFirmwareFileCheckFlags(int p1)
    {
        this.firmwareFileCheckFlags = p1;
        return;
    }

    public final void setFirmwareTrack(int p1)
    {
        this.firmwareTrack = p1;
        return;
    }

    public final void setFitDetection(int p1)
    {
        this.fitDetection = p1;
        return;
    }

    public final void setFunctionGuide(int p1)
    {
        this.functionGuide = p1;
        return;
    }

    public final void setFunctionIntroductionGuide(int p1)
    {
        this.functionIntroductionGuide = p1;
        return;
    }

    public final void setGameEqPkgList(java.util.List p1)
    {
        this.gameEqPkgList = p1;
        return;
    }

    public final void setGameMode(int p1)
    {
        this.gameMode = p1;
        return;
    }

    public final void setGameModeList(java.util.List p1)
    {
        this.gameModeList = p1;
        return;
    }

    public final void setGameSoundList(java.util.List p1)
    {
        this.gameSoundList = p1;
        return;
    }

    public final void setGameSoundMutexes(java.util.List p1)
    {
        this.gameSoundMutexes = p1;
        return;
    }

    public final void setHeadMotion(int p1)
    {
        this.headMotion = p1;
        return;
    }

    public final void setHeadSetSoundRecord(int p1)
    {
        this.headSetSoundRecord = p1;
        return;
    }

    public final void setHearingEnhancement(int p1)
    {
        this.hearingEnhancement = p1;
        return;
    }

    public final void setHearingEnhancementNew(int p1)
    {
        this.hearingEnhancementNew = p1;
        return;
    }

    public final void setHearingJudgeDb(int p1)
    {
        this.hearingJudgeDb = p1;
        return;
    }

    public final void setHearingOptimize(int p1)
    {
        this.hearingOptimize = p1;
        return;
    }

    public final void setHeyFindDevice(int p1)
    {
        this.heyFindDevice = p1;
        return;
    }

    public final void setHeyMelodyDownload(int p1)
    {
        this.heyMelodyDownload = p1;
        return;
    }

    public final void setHideFromUIList(int p1)
    {
        this.hideFromUIList = p1;
        return;
    }

    public final void setHighAudio(int p1)
    {
        this.highAudio = p1;
        return;
    }

    public final void setHighToneQuality(int p1)
    {
        this.highToneQuality = p1;
        return;
    }

    public final void setHoldInBoxPairing(int p1)
    {
        this.holdInBoxPairing = p1;
        return;
    }

    public final void setHonorWall(int p1)
    {
        this.honorWall = p1;
        return;
    }

    public final void setImmersiveRecord(int p1)
    {
        this.immersiveRecord = p1;
        return;
    }

    public final void setInBoxStatus(int p1)
    {
        this.inBoxStatus = p1;
        return;
    }

    public final void setIncomingCallControl(int p1)
    {
        this.incomingCallControl = p1;
        return;
    }

    public final void setIntroductionGuideList(java.util.List p1)
    {
        this.introductionGuideList = p1;
        return;
    }

    public final void setLeFilterFunctions(java.util.List p1)
    {
        this.leFilterFunctions = p1;
        return;
    }

    public final void setLongPowerMode(int p1)
    {
        this.longPowerMode = p1;
        return;
    }

    public final void setLongPressType(int p1)
    {
        this.longPressType = p1;
        return;
    }

    public final void setLongPressVolume(int p1)
    {
        this.longPressVolume = p1;
        return;
    }

    public final void setMeetingAssistant(int p1)
    {
        this.meetingAssistant = p1;
        return;
    }

    public final void setMinOtaBattery(int p1)
    {
        this.minOtaBattery = p1;
        return;
    }

    public final void setMultiConnectFunctions(java.util.List p1)
    {
        this.multiConnectFunctions = p1;
        return;
    }

    public final void setMultiDevicesConnect(int p1)
    {
        this.multiDevicesConnect = p1;
        return;
    }

    public final void setMusicControl(java.util.List p1)
    {
        this.musicControl = p1;
        return;
    }

    public final void setMutexFunctions(java.util.List p1)
    {
        this.mutexFunctions = p1;
        return;
    }

    public final void setNewFunctionGuide(int p1)
    {
        this.newFunctionGuide = p1;
        return;
    }

    public final void setNoiseReductionMode(java.util.List p1)
    {
        this.noiseReductionMode = p1;
        return;
    }

    public final void setNoiseReductionUIVersion(int p1)
    {
        this.noiseReductionUIVersion = p1;
        return;
    }

    public final void setOpenBoxPairing(int p1)
    {
        this.openBoxPairing = p1;
        return;
    }

    public final void setOpsReduction(int p1)
    {
        this.opsReduction = p1;
        return;
    }

    public final void setPairingInBoxCount(int p1)
    {
        this.pairingInBoxCount = p1;
        return;
    }

    public final void setPairingModeTip(int p1)
    {
        this.pairingModeTip = p1;
        return;
    }

    public final void setPersonalNoise(int p1)
    {
        this.personalNoise = p1;
        return;
    }

    public final void setPersonalNoiseCompat(com.oplus.melody.common.data.WhitelistConfigDTO$PersonalNoiseCompat p1)
    {
        this.personalNoiseCompat = p1;
        return;
    }

    public final void setPromptVolume(int p1)
    {
        this.promptVolume = p1;
        return;
    }

    public final void setPromptVolumeRange(com.oplus.melody.common.data.WhitelistConfigDTO$PromptVolumeRange p1)
    {
        this.promptVolumeRange = p1;
        return;
    }

    public final void setRelated(int p1)
    {
        this.related = p1;
        return;
    }

    public final void setRlmMoreFunction(int p1)
    {
        this.rlmMoreFunction = p1;
        return;
    }

    public final void setShowTurnAutoSwitchOnDialog(boolean p1)
    {
        this.showTurnAutoSwitchOnDialog = p1;
        return;
    }

    public final void setSleepDetection(int p1)
    {
        this.sleepDetection = p1;
        return;
    }

    public final void setSmartCall(int p1)
    {
        this.smartCall = p1;
        return;
    }

    public final void setSpatialDescriptionType(int p1)
    {
        this.spatialDescriptionType = p1;
        return;
    }

    public final void setSpatialEarphoneFirst(int p1)
    {
        this.spatialEarphoneFirst = p1;
        return;
    }

    public final void setSpatialHiResMutex(int p1)
    {
        this.spatialHiResMutex = p1;
        return;
    }

    public final void setSpatialTypes(java.util.List p1)
    {
        this.spatialTypes = p1;
        return;
    }

    public final void setSpatialVip(int p1)
    {
        this.spatialVip = p1;
        return;
    }

    public final void setSpeechPerception(int p1)
    {
        this.speechPerception = p1;
        return;
    }

    public final void setSpineHealth(int p1)
    {
        this.spineHealth = p1;
        return;
    }

    public final void setSpyTap(int p1)
    {
        this.spyTap = p1;
        return;
    }

    public final void setStrongNoiseReductionRealTime(int p1)
    {
        this.strongNoiseReductionRealTime = p1;
        return;
    }

    public final void setSupportPinch(int p1)
    {
        this.supportPinch = p1;
        return;
    }

    public final void setSwiftPair(int p1)
    {
        this.swiftPair = p1;
        return;
    }

    public final void setTapLevelSetting(int p1)
    {
        this.tapLevelSetting = p1;
        return;
    }

    public final void setTutorialGuide(int p1)
    {
        this.tutorialGuide = p1;
        return;
    }

    public final void setUpgradeMtu(int p1)
    {
        this.upgradeMtu = p1;
        return;
    }

    public final void setVocalEnhance(int p1)
    {
        this.vocalEnhance = p1;
        return;
    }

    public final void setVoiceCommand(int p1)
    {
        this.voiceCommand = p1;
        return;
    }

    public final void setVoiceCommandItems(java.util.List p1)
    {
        this.voiceCommandItems = p1;
        return;
    }

    public final void setVoiceWake(int p1)
    {
        this.voiceWake = p1;
        return;
    }

    public final void setWearDetection(int p1)
    {
        this.wearDetection = p1;
        return;
    }

    public final void setWearingVideoTutorial(int p1)
    {
        this.wearingVideoTutorial = p1;
        return;
    }

    public final void setWhiteNoise(int p1)
    {
        this.whiteNoise = p1;
        return;
    }

    public final void setZenMode(int p1)
    {
        this.zenMode = p1;
        return;
    }

    public final void writeToParcel(android.os.Parcel p5, int p6)
    {
        kotlin.jvm.internal.i.e(p5, "dest");
        p5.writeInt(this.opsReduction);
        p5.writeInt(this.zenMode);
        p5.writeInt(this.batteryInfo);
        p5.writeInt(this.heyMelodyDownload);
        p5.writeInt(this.batteryRadix);
        p5.writeInt(this.equalizer);
        p5.writeInt(this.customEqualizer);
        p5.writeInt(this.customEqMax);
        p5.writeInt(this.findDevice);
        p5.writeInt(this.headMotion);
        p5.writeInt(this.heyFindDevice);
        p5.writeInt(this.dolbyAtmos);
        p5.writeInt(this.fitDetection);
        p5.writeInt(this.autoFirmwareUpdate);
        p5.writeInt(this.wearDetection);
        p5.writeInt(this.inBoxStatus);
        p5.writeInt(this.clickTakePic);
        p5.writeInt(this.clickTakePicNew);
        p5.writeInt(this.headSetSoundRecord);
        p5.writeInt(this.immersiveRecord);
        p5.writeInt(this.vocalEnhance);
        p5.writeInt(this.personalNoise);
        p5.writeInt(this.functionGuide);
        p5.writeInt(this.fastDiscovery);
        p5.writeInt(this.firmwareDiscovery);
        p5.writeInt(this.openBoxPairing);
        p5.writeInt(this.holdInBoxPairing);
        p5.writeInt(this.pairingModeTip);
        p5.writeInt(this.hideFromUIList);
        java.util.Iterator v0_130 = this.control;
        if (v0_130 != null) {
            java.util.Iterator v0_131 = Aa.A.g(p5, 1, v0_130);
            while (v0_131.hasNext()) {
                ((com.oplus.melody.common.data.WhitelistConfigDTO$Control) v0_131.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_132 = this.callControl;
        if (v0_132 != null) {
            java.util.Iterator v0_133 = Aa.A.g(p5, 1, v0_132);
            while (v0_133.hasNext()) {
                ((com.oplus.melody.common.data.WhitelistConfigDTO$Control) v0_133.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_135 = this.musicControl;
        if (v0_135 != null) {
            java.util.Iterator v0_136 = Aa.A.g(p5, 1, v0_135);
            while (v0_136.hasNext()) {
                ((com.oplus.melody.common.data.WhitelistConfigDTO$Control) v0_136.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_137 = this.controlList;
        if (v0_137 != null) {
            java.util.Iterator v0_2 = Aa.A.g(p5, 1, v0_137);
            while (v0_2.hasNext()) {
                ((com.oplus.melody.common.data.WhitelistConfigDTO$ControlList) v0_2.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeInt(this.firmwareCheckCommandId);
        p5.writeInt(this.firmwareFileCheckFlags);
        p5.writeInt(this.promptVolume);
        java.util.Iterator v0_6 = this.promptVolumeRange;
        if (v0_6 != null) {
            p5.writeInt(1);
            v0_6.writeToParcel(p5, p6);
        } else {
            p5.writeInt(0);
        }
        p5.writeInt(this.noiseReductionUIVersion);
        java.util.Iterator v0_9 = this.noiseReductionMode;
        if (v0_9 != null) {
            java.util.Iterator v0_10 = Aa.A.g(p5, 1, v0_9);
            while (v0_10.hasNext()) {
                ((com.oplus.melody.common.data.WhitelistConfigDTO$NoiseReductionMode) v0_10.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_11 = this.equalizerMode;
        if (v0_11 != null) {
            java.util.Iterator v0_12 = Aa.A.g(p5, 1, v0_11);
            while (v0_12.hasNext()) {
                ((com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode) v0_12.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_14 = this.equalizerModeCompat;
        if (v0_14 != null) {
            java.util.Iterator v0_15 = Aa.A.g(p5, 1, v0_14);
            while (v0_15.hasNext()) {
                ((com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode) v0_15.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_16 = this.equalizerModeByColor;
        if (v0_16 != null) {
            java.util.Iterator v0_18 = Aa.A.g(p5, 1, v0_16);
            while (v0_18.hasNext()) {
                ((com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode) v0_18.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeInt(this.longPressType);
        java.util.Iterator v0_20 = this.equalizerModeByVersion;
        if (v0_20 != null) {
            java.util.Iterator v0_21 = Aa.A.g(p5, 1, v0_20);
            while (v0_21.hasNext()) {
                ((com.oplus.melody.common.data.WhitelistConfigDTO$EqualizerMode) v0_21.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_23 = this.personalNoiseCompat;
        if (v0_23 != null) {
            p5.writeInt(1);
            v0_23.writeToParcel(p5, p6);
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_24 = this.aiTranslateCompat;
        if (v0_24 != null) {
            p5.writeInt(1);
            v0_24.writeToParcel(p5, p6);
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_25 = this.introductionGuideList;
        if (v0_25 != null) {
            java.util.Iterator v0_26 = Aa.A.g(p5, 1, v0_25);
            while (v0_26.hasNext()) {
                p5.writeInt(((Number) v0_26.next()).intValue());
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeInt(this.hearingEnhancement);
        p5.writeInt(this.hearingEnhancementNew);
        p5.writeInt(this.hearingJudgeDb);
        p5.writeInt(this.earScan);
        p5.writeInt(this.multiDevicesConnect);
        java.util.Iterator v0_34 = this.multiConnectFunctions;
        if (v0_34 != null) {
            java.util.Iterator v0_36 = Aa.A.g(p5, 1, v0_34);
            while (v0_36.hasNext()) {
                ((com.oplus.melody.common.data.WhitelistConfigDTO$MultiConnectFunction) v0_36.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeInt(this.smartCall);
        p5.writeInt(this.highToneQuality);
        p5.writeInt(this.highAudio);
        p5.writeInt(this.voiceWake);
        p5.writeInt(this.voiceCommand);
        java.util.Iterator v0_43 = this.voiceCommandItems;
        if (v0_43 != null) {
            java.util.Iterator v0_44 = Aa.A.g(p5, 1, v0_43);
            while (v0_44.hasNext()) {
                p5.writeInt(((Number) v0_44.next()).intValue());
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeInt(this.incomingCallControl);
        p5.writeInt(this.longPowerMode);
        p5.writeInt(this.deviceLostRemind);
        p5.writeInt(this.related);
        p5.writeInt(this.gameMode);
        java.util.Iterator v0_51 = this.gameModeList;
        if (v0_51 != null) {
            java.util.Iterator v0_52 = Aa.A.g(p5, 1, v0_51);
            while (v0_52.hasNext()) {
                ((com.oplus.melody.common.data.WhitelistConfigDTO$GameMode) v0_52.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeInt(this.collectLogs);
        p5.writeInt(this.controlGuideSupport);
        p5.writeInt(this.controlAutoVolumeSupport);
        p5.writeInt(this.longPressVolume);
        p5.writeInt(this.tapLevelSetting);
        p5.writeInt(this.diagnostic);
        p5.writeInt(this.aiSummary);
        p5.writeInt(this.aiSummaryToneSource);
        p5.writeInt(this.aiClearCall);
        p5.writeInt(this.aiTranslate);
        p5.writeInt(this.functionIntroductionGuide);
        p5.writeInt(this.bassEngineSupport);
        p5.writeInt(this.spineHealth);
        java.util.Iterator v0_68 = this.spatialTypes;
        if (v0_68 != null) {
            java.util.Iterator v0_69 = Aa.A.g(p5, 1, v0_68);
            while (v0_69.hasNext()) {
                p5.writeInt(((Number) v0_69.next()).intValue());
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeInt(this.spatialVip);
        p5.writeInt(this.supportPinch);
        p5.writeStringList(this.gameEqPkgList);
        java.util.Iterator v0_74 = this.gameEqualizer;
        if (v0_74 != null) {
            p5.writeInt(1);
            p5.writeInt(v0_74.intValue());
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_76 = this.gameSoundList;
        if (v0_76 != null) {
            java.util.Iterator v0_77 = Aa.A.g(p5, 1, v0_76);
            while (v0_77.hasNext()) {
                ((com.oplus.melody.common.data.WhitelistConfigDTO$GameSound) v0_77.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeInt(this.rlmMoreFunction);
        p5.writeInt(this.autoSwitchLink);
        p5.writeInt(this.autoBTBond);
        p5.writeInt(this.feedback);
        p5.writeInt(this.showTurnAutoSwitchOnDialog);
        java.util.Iterator v0_84 = this.leFilterFunctions;
        if (v0_84 != null) {
            java.util.Iterator v0_85 = Aa.A.g(p5, 1, v0_84);
            while (v0_85.hasNext()) {
                ((com.oplus.melody.common.data.WhitelistConfigDTO$LeFilterFunction) v0_85.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeInt(this.customDress);
        p5.writeInt(this.carouselDress);
        p5.writeInt(this.spatialDescriptionType);
        p5.writeInt(this.minOtaBattery);
        p5.writeInt(this.spatialHiResMutex);
        java.util.Iterator v0_92 = this.gameSoundMutexes;
        if (v0_92 != null) {
            java.util.Iterator v0_93 = Aa.A.g(p5, 1, v0_92);
            while (v0_93.hasNext()) {
                p5.writeInt(((Number) v0_93.next()).intValue());
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeInt(this.cleanGuide);
        p5.writeInt(this.honorWall);
        p5.writeInt(this.strongNoiseReductionRealTime);
        java.util.Iterator v0_98 = this.dialogTags;
        if (v0_98 != null) {
            java.util.Iterator v0_99 = Aa.A.g(p5, 1, v0_98);
            while (v0_99.hasNext()) {
                p5.writeInt(((Number) v0_99.next()).intValue());
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeInt(this.tutorialGuide);
        p5.writeInt(this.wearingVideoTutorial);
        p5.writeInt(this.adaptiveVolume);
        p5.writeInt(this.adaptiveEar);
        p5.writeInt(this.speechPerception);
        p5.writeInt(this.firmwareTrack);
        p5.writeInt(this.meetingAssistant);
        p5.writeInt(this.spatialEarphoneFirst);
        p5.writeInt(this.defaultSoundChannelSwitchOn);
        java.util.Iterator v0_112 = this.customEqFrequency;
        if (v0_112 != null) {
            java.util.Iterator v0_113 = Aa.A.g(p5, 1, v0_112);
            while (v0_113.hasNext()) {
                p5.writeInt(((Number) v0_113.next()).intValue());
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeInt(this.spyTap);
        p5.writeInt(this.swiftPair);
        p5.writeInt(this.hearingOptimize);
        p5.writeInt(this.customEqUiVersion);
        p5.writeInt(this.appUpdateRemindVersion);
        java.util.Iterator v0_120 = this.dressFilterList;
        if (v0_120 != null) {
            java.util.Iterator v0_121 = Aa.A.g(p5, 1, v0_120);
            while (v0_121.hasNext()) {
                ((com.oplus.melody.common.data.WhitelistConfigDTO$DressFilter) v0_121.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeInt(this.whiteNoise);
        p5.writeInt(this.sleepDetection);
        p5.writeInt(this.deviceInfo);
        p5.writeInt(this.upgradeMtu);
        p5.writeInt(this.brLeCoexist);
        p5.writeStringList(this.mutexFunctions);
        p5.writeInt(this.pairingInBoxCount);
        p5.writeInt(this.newFunctionGuide);
        return;
    }
}
