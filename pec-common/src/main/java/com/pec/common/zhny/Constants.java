package com.pec.common.zhny;

/**
 * 常量类
 * @author YR
 * @date 2020-04-10
 */
public class Constants {

	/**
	 * 公共编码
	 */

	//市场主体类型
	public static final String ENTITY_TYPEE_FD = "1"; //发电企业
	public static final String ENTITY_TYPEE_DL = "2"; //电力用户
	public static final String ENTITY_TYPEE_GLR = "3"; //供热/冷企业
	public static final String ENTITY_TYPEE_YLR = "4"; //用热/冷企业
	public static final String ENTITY_TYPEE_GGAS = "5"; //供天然气企业
	public static final String ENTITY_TYPEE_YGAS = "6"; //用天然气企业

	//地理区域
	public static final String AREA_QN = "1"; //区内
	public static final String AREA_QW = "2"; //区外

	//商业性质
	public static final String COMMERCIAL_GY = "1"; //公用
	public static final String COMMERCIAL_ZB = "2"; //自备

	//电能角色
	public static final String ELECTRICITY_GD = "1"; //供电
	public static final String ELECTRICITY_YD = "2"; //用电
	public static final String ELECTRICITY_GYD = "3"; //供电+用电
	public static final String ELECTRICITY_WGYD = "4"; //无供电+无用电

	//热能角色
	public static final String HEAT_GLR = "1"; //供热/冷
	public static final String HEAT_YLR = "2"; //用热/冷
	public static final String HEAT_GYLR = "3"; //供热/冷+用热/冷
	public static final String HEAT_WGYLR = "4"; //无供热/冷+无用热/冷

	//天然气角色
	public static final String GAS_G = "1"; //供热/冷
	public static final String GAS_Y = "2"; //供热/冷
	public static final String GAS_GY = "3"; //供天然气+用天然气
	public static final String GAS_WGY = "4"; //无供天然气+无用天然气

	//是否储能
	public static final String ENERGY_STORAGE_Y = "1"; //是
	public static final String ENERGY_STORAGE_N = "2"; //否

	//许可证是否豁免
	public static final String IS_EXEMPT_Y = "1"; //是
	public static final String IS_EXEMPT_N = "2"; //否

	//市场成员/机组/用电单元/供热单元/用热单元/供气单元/用气单元/业务单元状态
	public static final String MT_Y = "1"; //商运
	public static final String MT_N = "2"; //退市

	//机组类型
	public static final String UNIT_TYPE_WATER = "1"; //水
	public static final String UNIT_TYPE_FIRE = "2"; //火
	public static final String UNIT_TYPE_WIND = "3"; //风
	public static final String UNIT_TYPE_LIGHT = "4"; //光
	public static final String UNIT_TYPE_PIT = "5"; //核

	//天然气类型
	public static final String THE_ASSOCIATED_CLASS = "1"; //非半生类
	public static final String ASSOCIATED_CLASS = "2"; //半生类
	
	//储能单元类型
	public static final String CACHE_ELEC_POOL = "1"; //蓄电池

	//容量等级
	public static final String CAPACITY_LEVEL1 = "1"; //50KW及以下
	public static final String CAPACITY_LEVEL2 = "2"; //51-100KW
	public static final String CAPACITY_LEVEL3 = "3"; //101-200KW
	public static final String CAPACITY_LEVEL4 = "4"; //201-500KW
	public static final String CAPACITY_LEVEL5 = "5"; //501-1000KW
	public static final String CAPACITY_LEVEL6 = "6"; //1001-2000KW
	public static final String CAPACITY_LEVEL7 = "7"; //2001-5000KW
	public static final String CAPACITY_LEVEL8 = "8"; //5001KW及以上

	//机组子类型
	public static final String UNIT_SUB_TYPE_JL = "11"; //径流
	public static final String UNIT_SUB_TYPE_DS = "12"; //坝式
	public static final String UNIT_SUB_TYPE_RM = "21"; //燃煤
	public static final String UNIT_SUB_TYPE_RY = "22"; //燃油
	public static final String UNIT_SUB_TYPE_RQ = "23"; //燃气
	public static final String UNIT_SUB_TYPE_FBFD = "31"; //分布式风电
	public static final String UNIT_SUB_TYPE_JZFD = "32"; //集中风电
	public static final String UNIT_SUB_TYPE_FBGF = "41"; //分布式光伏
	public static final String UNIT_SUB_TYPE_JZGF = "42"; //集中光伏

	//是否参与调峰
	public static final String IS_PEAK_Y = "1"; //是
	public static final String IS_PEAK_N = "2"; //否

	//所属行业
	public static final String INDUSTRY_NY = "1"; //农业
	public static final String INDUSTRY_DGY = "2"; //大工业
	public static final String INDUSTRY_GS = "3"; //一般工商业及其他

	//负荷等级
	public static final String LAOD_LEVEL1 = "1"; //50KW及以下
	public static final String LAOD_LEVEL2 = "2"; //51-100KW
	public static final String LAOD_LEVEL3 = "3"; //101-200KW
	public static final String LAOD_LEVEL4 = "4"; //201-500KW
	public static final String LAOD_LEVEL5 = "5"; //501-1000KW
	public static final String LAOD_LEVEL6 = "6"; //1001-2000KW
	public static final String LAOD_LEVEL7 = "7"; //2001-5000KW
	public static final String LAOD_LEVEL8 = "8"; //5001KW及以上

	//用电电压等级
	public static final String VOLTAGE_LEVEL1 = "1"; //6KV以下
	public static final String VOLTAGE_LEVEL2 = "2"; //6KV
	public static final String VOLTAGE_LEVEL3 = "3"; //10kV
	public static final String VOLTAGE_LEVEL4 = "4"; //35kV
	public static final String VOLTAGE_LEVEL5 = "5"; //66KV
	public static final String VOLTAGE_LEVEL6 = "6"; //110KV
	public static final String VOLTAGE_LEVEL7 = "7"; //220KV


	//用热单元类型
	public static final String HEAT_UNIT_TYPE_FUEL = "1"; //燃料类
	public static final String HEAT_UNIT_TYPE_ELEC = "2"; //电热类
	public static final String HEAT_UNIT_TYPE_DR = "3"; //地热类
	public static final String HEAT_UNIT_TYPE_SOLAR_ENERGY = "4"; //太阳能类
	public static final String HEAT_UNIT_TYPE_HEAT_PUMP = "5"; //热泵类

	//所属交易id
	public static final String AFFILIATED_TRANSACTION = "2"; //热泵类

	//审批状态
	public static final String APPROVAL_STATUS_UNSUBMIT = "1"; //待提交
	public static final String APPROVAL_STATUS_PENDING = "2"; //待审批
	public static final String APPROVAL_STATUS_PASS = "3"; //审批通过
	public static final String APPROVAL_STATUS_REJECT = "4"; //已驳回

	//业务单元类型
	public static final String BUSINESS_UNIT_TYPE_TRADE = "1"; //交易
	public static final String BUSINESS_UNIT_TYPE_BALANCE = "2"; //结算
	
	
	//虚拟电厂类型
	public static final String VPP_TYPE_ONE = "1"; //一级
	public static final String VPP_TYPE_TWO = "2"; //二级

	//交易类型
	public static final String TRADE_TYPE_BILATERAL = "1"; //双边协商交易
	public static final String TRADE_TYPE_BIDDING = "2"; //集中竞价交易
	public static final String TRADE_TYPE_TLAB = "3"; //挂牌交易
	public static final String TRADE_TYPE_WALL_SELLER = "4"; //隔墙售电售方代理交易
	public static final String TRADE_TYPE_MIDDLEMAN = "5"; //隔墙售电中间商代理交易
	public static final String TRADE_TYPE_VPP_TLAB = "6"; //虚拟挂牌交易
	public static final String TRADE_TYPE_VPP = "7"; //虚拟双边交易

	//交易周期
	public static final String PERIOD_DAYS = "1"; //多日
	public static final String PERIOD_MONTH = "2"; //月
	public static final String PERIOD_MONTHS = "3"; //多月
	public static final String PERIOD_YEAR = "4"; //年

	//交易公告发布状态
	public static final String PUBLISH_STATUS_Y = "1"; //已发布
	public static final String PUBLISH_STATUS_N = "2"; //未发布

	//交易参数模块
	public static final String PARAM_MODULE_BASE = "1"; //基本信息
	public static final String PARAM_MODULE_CLAUSE = "2"; //条款信息
	public static final String PARAM_MODULE_FLOW = "3"; //流程信息
	public static final String PARAM_MODULE_ACCESS = "4"; //准入规则
	public static final String PARAM_MODULE_CLEARING = "5"; //出清规则

	//是否显示
	public static final String IS_DISPLAY_Y = "1"; //是
	public static final String IS_DISPLAY_N = "2"; //否

	//排序规则(升序\降序)
	public static final String SORT_ASC = "1"; //升序
	public static final String SORT_DESC = "2"; //降序

	//状态
	public static final String STATUS_Y = "1"; //生效
	public static final String STATUS_N = "2"; //失效

	//确认驳回状态
	public static final String CONFIRM_Y = "1"; //确认
	public static final String CONFIRM_N = "2"; //驳回

	//价格类型
	public static final String PRICE_TYPE_REPLY = "1"; //批复电价
	public static final String PRICE_TYPE_CATALOGUE = "2"; //目录电价
	public static final String PRICE_TYPE_GOV = "3"; //政府性基金及附加
	public static final String PRICE_TYPE_DISTRIBUTION = "4"; //输配电价
	public static final String PRICE_TYPE_GRID = "5"; //过网费

	//行业及电压编号
	public static final String TRADE_VOL_GS1 = "1"; //一般工商业及其他不足1kV
	public static final String TRADE_VOL_GS2 = "2"; //一般工商业及其他1-10kV
	public static final String TRADE_VOL_GS3 = "3"; //一般工商业及其他20-35kV
	public static final String TRADE_VOL_GS4 = "4"; //一般工商业及其他35-110kV
	public static final String TRADE_VOL_DGY1 = "5"; //大工业1-10kV
	public static final String TRADE_VOL_DGY2 = "6"; //大工业20-35kV
	public static final String TRADE_VOL_DGY3 = "7"; //大工业35-110kV
	public static final String TRADE_VOL_DGY4 = "8"; //大工业110kV
	public static final String TRADE_VOL_DGY5 = "9"; //大工业220kV
	public static final String TRADE_VOL_NY1 = "10"; //农业不足1kV
	public static final String TRADE_VOL_NY2 = "11"; //农业1-10kV
	public static final String TRADE_VOL_NY3 = "12"; //农业20-35kV
	public static final String TRADE_VOL_NY4 = "13"; //农业35-110kV

	//角色
	public static final String ROLE_BUYER = "1"; //购方
	public static final String ROLE_SELLER = "2"; //售方

	//申报确认状态
	public static final String DECLARATION_CONFIRMATION_STATUS_NEW = "1"; //新建
	public static final String DECLARATION_CONFIRMATION_STATUS_COMFIRM = "2"; //待确认
	public static final String DECLARATION_CONFIRMATION_STATUS_AGREE = "3"; //已同意
	public static final String DECLARATION_CONFIRMATION_STATUS_REJECT = "4"; //已驳回

	//提交状态
	public static final String SUBMIT_STATUS_Y = "1"; //已提交
	public static final String SUBMIT_STATUS_N = "2"; //未提交

	//校核状态
	public static final String CHECK_STATUS_Y = "1"; //有效
	public static final String CHECK_STATUS_N = "2"; //无效

	//申报状态
	public static final String DECLARATION_STATUS_NEW = "1"; //新建
	public static final String DECLARATION_STATUS_SUBMIT = "2"; //已提交

	//开标状态
	public static final String IS_OPEN_Y = "1"; //开标
	public static final String IS_OPEN_N = "2"; //未开标

	//是否写入合同
	public static final String IS_CONTRACT_Y = "1"; //已写入
	public static final String IS_CONTRACT_N = "2"; //未写入

	//合同状态
	public static final String CONTRACT_STATUS_Y = "1"; //生效
	public static final String CONTRACT_STATUS_N = "2"; //已终止

	//合同类型
	public static final String CONTRACT_TYPE_POWER = "1"; //电力合同
	public static final String CONTRACT_TYPE_HOTCOLD = "2"; //热/冷合同
	public static final String CONTRACT_TYPE_GAS = "3"; //天然气合同

	//现货交易类型
	public static final String SPOT_TRADE_TYPE_BIDDING = "1"; //集中竞价现货交易
	public static final String CONTRACT_TYPE_TLAB = "2"; //挂牌现货交易
	public static final String BILATERAL_SPOT_BIDDING = "3"; //双边现货交易 
	
	//综合能源交易类型
	public static final String COMPREHENSIVE_ENERGY_BILATERAL = "1"; //综合能源双边协商交易
	public static final String COMPREHENSIVE_ENERGY_CENTRALIZED_BIDDING = "2"; //综合能源集中竞价交易
	public static final String COMPREHENSIVE_ENERGY_LISTING = "3"; //综合能源挂牌交易 

	//现货交易周期
	public static final String SPOT_TRADE_PERIOD_DAY = "1"; //日内
	public static final String SPOT_TRADE_PERIOD_AGO = "2"; //日前


	//时间段号
	public static final String PART1 = "1"; //00:15-02:00
	public static final String PART2 = "2"; //02:15-04:00
	public static final String PART3 = "3"; //04:15-06:00
	public static final String PART4 = "4"; //06:15-08:00
	public static final String PART5 = "5"; //08:15-10:00
	public static final String PART6 = "6"; //10:15-12:00
	public static final String PART7 = "7"; //12:15-14:00
	public static final String PART8 = "8"; //14:15-16:00
	public static final String PART9 = "9"; //16:15-18:00
	public static final String PART10 = "10"; //18:15-20:00
	public static final String PART11 = "11"; //20:15-22:00
	public static final String PART12 = "12"; //22:15-24:00

	//时间段点
	public static final String SEGMENT11 = "1"; // 00:15
	public static final String SEGMENT12 = "2"; // 00:30
	public static final String SEGMENT13 = "3"; // 00:45
	public static final String SEGMENT14 = "4"; // 01:00
	public static final String SEGMENT15 = "5"; // 01:15
	public static final String SEGMENT16 = "6"; // 01:30
	public static final String SEGMENT17 = "7"; // 01:45
	public static final String SEGMENT18 = "8"; // 02:00
	public static final String SEGMENT21 = "9"; // 02:15
	public static final String SEGMENT22 = "10"; // 02:30
	public static final String SEGMENT23 = "11"; // 02:45
	public static final String SEGMENT24 = "12"; // 03:00
	public static final String SEGMENT25 = "13"; // 03:15
	public static final String SEGMENT26 = "14"; // 03:30
	public static final String SEGMENT27 = "15"; // 03:45
	public static final String SEGMENT28 = "16"; // 04:00
	public static final String SEGMENT31 = "17"; // 04:15
	public static final String SEGMENT32 = "18"; // 04:30
	public static final String SEGMENT33 = "19"; // 04:45
	public static final String SEGMENT34 = "20"; // 05:00
	public static final String SEGMENT35 = "21"; // 05:15
	public static final String SEGMENT36 = "22"; // 05:30
	public static final String SEGMENT37 = "23"; // 05:45
	public static final String SEGMENT38 = "24"; // 06:00
	public static final String SEGMENT41 = "25"; // 06:15
	public static final String SEGMENT42 = "26"; // 06:30
	public static final String SEGMENT43 = "27"; // 06:45
	public static final String SEGMENT44 = "28"; // 07:00
	public static final String SEGMENT45 = "29"; // 07:15
	public static final String SEGMENT46 = "30"; // 07:30
	public static final String SEGMENT47 = "31"; // 07:45
	public static final String SEGMENT48 = "32"; // 08:00
	public static final String SEGMENT51 = "33"; // 08:15
	public static final String SEGMENT52 = "34"; // 08:30
	public static final String SEGMENT53 = "35"; // 08:45
	public static final String SEGMENT54 = "36"; // 09:00
	public static final String SEGMENT55 = "37"; // 09:15
	public static final String SEGMENT56 = "38"; // 09:30
	public static final String SEGMENT57 = "39"; // 09:45
	public static final String SEGMENT58 = "40"; // 10:00
	public static final String SEGMENT61 = "41"; // 10:15
	public static final String SEGMENT62 = "42"; // 10:30
	public static final String SEGMENT63 = "43"; // 10:45
	public static final String SEGMENT64 = "44"; // 11:00
	public static final String SEGMENT65 = "45"; // 11:15
	public static final String SEGMENT66 = "46"; // 11:30
	public static final String SEGMENT67 = "47"; // 11:45
	public static final String SEGMENT68 = "48"; // 12:00
	public static final String SEGMENT71 = "49"; // 12:15
	public static final String SEGMENT72 = "50"; // 12:30
	public static final String SEGMENT73 = "51"; // 12:45
	public static final String SEGMENT74 = "52"; // 13:00
	public static final String SEGMENT75 = "53"; // 13:15
	public static final String SEGMENT76 = "54"; // 13:30
	public static final String SEGMENT77 = "55"; // 13:45
	public static final String SEGMENT78 = "56"; // 14:00
	public static final String SEGMENT81 = "57"; // 14:15
	public static final String SEGMENT82 = "58"; // 14:30
	public static final String SEGMENT83 = "59"; // 14:45
	public static final String SEGMENT84 = "60"; // 15:00
	public static final String SEGMENT85 = "61"; // 15:15
	public static final String SEGMENT86 = "62"; // 15:30
	public static final String SEGMENT87 = "63"; // 15:45
	public static final String SEGMENT88 = "64"; // 16:00
	public static final String SEGMENT91 = "65"; // 16:15
	public static final String SEGMENT92 = "66"; // 16:30
	public static final String SEGMENT93 = "67"; // 16:45
	public static final String SEGMENT94 = "68"; // 17:00
	public static final String SEGMENT95 = "69"; // 17:15
	public static final String SEGMENT96 = "70"; // 17:30
	public static final String SEGMENT97 = "71"; // 17:45
	public static final String SEGMENT98 = "72"; // 18:00
	public static final String SEGMENT101 = "73"; // 18:15
	public static final String SEGMENT102 = "74"; // 18:30
	public static final String SEGMENT103 = "75"; // 18:45
	public static final String SEGMENT104 = "76"; // 19:00
	public static final String SEGMENT105 = "77"; // 19:15
	public static final String SEGMENT106 = "78"; // 19:30
	public static final String SEGMENT107 = "79"; // 19:45
	public static final String SEGMENT108 = "80"; // 20:00
	public static final String SEGMENT111 = "81"; // 20:15
	public static final String SEGMENT112 = "82"; // 20:30
	public static final String SEGMENT113 = "83"; // 20:45
	public static final String SEGMENT114 = "84"; // 21:00
	public static final String SEGMENT115 = "85"; // 21:15
	public static final String SEGMENT116 = "86"; // 21:30
	public static final String SEGMENT117 = "87"; // 21:45
	public static final String SEGMENT118 = "88"; // 22:00
	public static final String SEGMENT121 = "89"; // 22:15
	public static final String SEGMENT122 = "90"; // 22:30
	public static final String SEGMENT123 = "91"; // 22:45
	public static final String SEGMENT124 = "92"; // 23:00
	public static final String SEGMENT125 = "93"; // 23:15
	public static final String SEGMENT126 = "94"; // 23:30
	public static final String SEGMENT127 = "95"; // 23:45
	public static final String SEGMENT128 = "96"; // 24:00
	
	//阶梯申报段数
	public static final String SEGMENT_NUMBER1 = "1";
	public static final String SEGMENT_NUMBER2 = "2";
	public static final String SEGMENT_NUMBER3 = "3";
	public static final String SEGMENT_NUMBER4 = "4";
	public static final String SEGMENT_NUMBER5 = "5";
	public static final String SEGMENT_NUMBER6 = "6";
	public static final String SEGMENT_NUMBER7 = "7";
	public static final String SEGMENT_NUMBER8 = "8";
	public static final String SEGMENT_NUMBER9 = "9";
	public static final String SEGMENT_NUMBER10 = "10";

	//上报状态
	public static final String REPORT_STATUS_Y = "1"; //已上报
	public static final String REPORT_STATUS_N = "2"; //未上报

	//挂牌状态
	public static final String LISTING_STATUS_LISTED = "1"; //挂牌中
	public static final String LISTING_STATUS_ADJUST = "2"; //调整中

	//附件类型
	public static final String FILE_TYPE_FRYY = "1"; //企业法人工商营业执照
	public static final String FILE_TYPE_YY = "2"; //营业执照（三证合一）
	public static final String FILE_TYPE_ELEC = "3"; //电力业务许可证或电力业务备案通知书
	public static final String FILE_TYPE_BWTD = "4"; //并网调度协议
	public static final String FILE_TYPE_ZZJG = "5"; //组织机构代码
	public static final String FILE_TYPE_GSD = "6"; //购售电合同
	public static final String FILE_TYPE_SWDJ = "7"; //税务登记证
	public static final String FILE_TYPE_OTHER = "8"; //其他（市场成员）
	public static final String FILE_TYPE_JYGG = "9"; //交易公告附件
	public static final String FILE_TYPE_HTFJ = "10"; //合同附件
	public static final String FILE_TYPE_GSDXY = "11"; //购售电协议附件
	public static final String FILE_TYPE_TFXY = "12"; //调峰协议附件
	public static final String FILE_TYPE_TFDY = "13"; //调峰单元附件
	public static final String FILE_TYPE_JYCQ = "14"; //交易出清校核附件

	//审批模块
	public static final String APPROVAL_MODULE_MARKET = "1"; //市场成员
	public static final String APPROVAL_MODULE_SYMX_NOTICE = "2"; //综合能源交易公告
	public static final String APPROVAL_MODULE_SPOT_NOTICE = "3"; //现货交易公告
	public static final String APPROVAL_MODULE_SYMX_RESULT = "4"; //综合能源交易结果
	public static final String APPROVAL_MODULE_SPOT_RESULT = "5"; //现货交易结果
	public static final String APPROVAL_MODULE_SELLTEMENT_RESULT = "6"; //结算结果
	public static final String APPROVAL_MODULE_WALL_SELLING = "7"; //隔墙售电交易结果
	public static final String APPROVAL_MODULE_VPP_NOTICE = "8"; //虚拟电厂交易公告
	public static final String APPROVAL_MODULE_VPP_RESULT = "9"; //虚拟电厂交易结果

	//审批类型（仅市场成员）
	public static final String MARKET_APPROVE_TYPE_REGISTER = "1"; //首次注册
	public static final String MARKET_APPROVE_TYPE_ADD_UNITS = "2"; //新增机组
	public static final String MARKET_APPROVE_TYPE_ADD_POWER = "3"; //新增用电单元
	public static final String MARKET_APPROVE_TYPE_ADD_SUPPLY_HEAT = "4"; //新增供热单元
	public static final String MARKET_APPROVE_TYPE_ADD_USE_HEAT = "5"; //新增用热单元
	public static final String MARKET_APPROVE_TYPE_ADD_SUPPLY_GAS = "6"; //新增供天然气单元
	public static final String MARKET_APPROVE_TYPE_ADD_USE_GAS = "7"; //新增用天然气单元
	public static final String MARKET_APPROVE_TYPE_ADD_ENGERGY_STORAGE = "8"; //新增储能单元
	public static final String MARKET_APPROVE_TYPE_MODIFY_MARKET = "9"; //变更市场成员
	public static final String MARKET_APPROVE_TYPE_MODIFY_UNITS = "10"; //变更机组
	public static final String MARKET_APPROVE_TYPE_MODIFY_POWER = "11"; //变更用电单元
	public static final String MARKET_APPROVE_TYPE_MODIFY_SUPPLY_HEAT = "12"; //变更供热单元
	public static final String MARKET_APPROVE_TYPE_MODIFY_USE_HEAT = "13"; //变更用热单元
	public static final String MARKET_APPROVE_TYPE_MODIFY_SUPPLY_GAS = "14"; //变更供天然气单元
	public static final String MARKET_APPROVE_TYPE_MODIFY_USE_GAS = "15"; //变更用天然气单元
	public static final String MARKET_APPROVE_TYPE_MODIFY_ENGERGY_STORAGE = "16"; //变更储能单元

	//协议周期
	public static final String PROTOCOL_PERIOD_YEAR = "1"; //年
	public static final String PROTOCOL_PERIOD_MONTHS = "2"; //多月
	public static final String PROTOCOL_PERIOD_MONTH = "3"; //月

	//协议签订状态
	public static final String SIGN_STATUS_Y = "1"; //已签订
	public static final String SIGN_STATUS_N = "2"; //未签订
	
	//需求响应单元容量
	public static final String LAOD_CAPACITY_LEVEL1 = "1"; //1000KW以下
	public static final String LAOD_CAPACITY_LEVEL2 = "2"; //1000-5000KW
	public static final String LAOD_CAPACITY_LEVEL3 = "3"; //5000KW以上
	

	//需求响应单元类型
	public static final String RESPONSE_UNIT_TYPE_POWER = "1"; //用电单元
	public static final String RESPONSE_UNIT_TYPE_ENGERGY_STORAGE = "2"; //储能单元
	public static final String RESPONSE_UNIT_TYPE_STREETLIGHT = "3"; //路灯

	//需求响应类型
	public static final String DEMAND_RESPONSE_TYPE_AGREED = "1"; //约定响应
	public static final String DEMAND_RESPONSE_TYPE_REAL_TIME = "2"; //实时响应

	//需求响应执行状态
	public static final String EXECUTE_STATUS_Y = "1"; //已执行
	public static final String EXECUTE_STATUS_N = "2"; //未执行

	//需求响应状态
	public static final String RESOPNSE_STATUS_OK = "1"; //响应
	public static final String RESOPNSE_STATUS_REFUSE = "2"; //拒绝
	public static final String RESOPNSE_STATUS_NO = "3"; //未响应
	
	//需求响应分配发布状态
	public static final String DISTRIBUT_STATUS_Y = "1"; //已发布
	public static final String DISTRIBUT_STATUS_N = "2"; //未发布
	
	//合同时间段
	public static final String CONTRACT_PART0 = "0"; //00
	public static final String CONTRACT_PART1 = "1"; //01
	public static final String CONTRACT_PART2 = "2"; //02
	public static final String CONTRACT_PART3 = "3"; //03
	public static final String CONTRACT_PART4 = "4"; //04
	public static final String CONTRACT_PART5 = "5"; //05
	public static final String CONTRACT_PART6 = "6"; //06
	public static final String CONTRACT_PART7 = "7"; //07
	public static final String CONTRACT_PART8 = "8"; //08
	public static final String CONTRACT_PART9 = "9"; //09
	public static final String CONTRACT_PART10 = "10"; //10
	public static final String CONTRACT_PART11 = "11"; //11
	public static final String CONTRACT_PART12 = "12"; //12
	public static final String CONTRACT_PART13 = "13"; //13
	public static final String CONTRACT_PART14 = "14"; //14
	public static final String CONTRACT_PART15 = "15"; //15
	public static final String CONTRACT_PART16 = "16"; //16
	public static final String CONTRACT_PART17 = "17"; //17
	public static final String CONTRACT_PART18 = "18"; //18
	public static final String CONTRACT_PART19 = "19"; //19
	public static final String CONTRACT_PART20 = "20"; //20
	public static final String CONTRACT_PART21 = "21"; //21
	public static final String CONTRACT_PART22 = "22"; //22
	public static final String CONTRACT_PART23 = "23"; //23

	//合同时间点
	public static final String CONTRACT_SEGMENT1 = "1"; //00
	public static final String CONTRACT_SEGMENT2 = "2"; //15
	public static final String CONTRACT_SEGMENT3 = "3"; //30
	public static final String CONTRACT_SEGMENT4 = "4"; //45
	
	
	//申报方
	public static final String BID_ROLE_BUY = "1"; //购方申报
	public static final String BID_ROLE_SELLER = "2"; //售方申报
	
	
	//价格出清方式
	public static final String PRICE_WAY1 = "1"; //购售方平均值
	public static final String PRICE_WAY2 = "2"; //边际电价
	public static final String PRICE_WAY3 = "3"; //加权平均电价


	/**
	 * 交易参数
	 */

	public static final String LIST = "list";  //挂牌方
	public static final String BID_ROLE = "bid_role";  //申报方
	public static final String IS_PART = "is_part";  //是否分时间段
	public static final String PART_NUM = "part_num";  //时间段数量
	public static final String IS_PRICEGAP = "is_pricegap";  //是否价差
	public static final String TRADE_AREA = "trade_area";  //交易公告发布范围
	public static final String RESULT_AREA = "result_area";  //交易结果发布范围
	public static final String BID_QUANTITY_PRECISION = "bid_quantity_precision";  //电量精度（申报数据）
	public static final String BID_POWER_PRECISION = "bid_power_precision";  //电力精度（申报数据）
	public static final String BID_PRICE_PRECISION = "bid_price_precision";  //电价精度（申报数据）
	public static final String RESULT_QUANTITY_PRECISION = "result_quantity_precision";  //电量精度（计算结果）
	public static final String RESULT_POWER_PRECISION = "result_power_precision";  //电力精度（计算结果）
	public static final String RESULT_PRICE_PRECISION = "result_price_precision";  //电价精度（计算结果）
	public static final String ENERGY_TYPE = "energy_type";  //挂牌能源种类-电力-冷热-天然气
	public static final String PRICE_WAY = "price_way";  //价格出清方式
	public static final String SELLER_POWER = "seller_power";  //同等排名购方电量分摊方式
	public static final String BUYER_POWER = "buyer_power";  //同等排名售方电量分摊方式
	public static final String TRADE_ALGORITHM_SELECT = "trade_algorithm_select";  //交易算法选择
	public static final String NEGOTIATED_BID_STARTTIME = "negotiated_bid_starttime";  //双边协商流程申报开始时间
	public static final String NEGOTIATED_BID_ENDTIME = "negotiated_bid_endtime";  //双边协商流程申报结束时间
	public static final String NEGOTIATED_BID_CTRL_STARTTIME = "negotiated_bid_ctrl_starttime";  //双边协商流程申报控制开始时间
	public static final String NEGOTIATED_BID_CTRL_ENDTIME = "negotiated_bid_ctrl_endtime";  //双边协商流程申报控制结束时间
	public static final String NEGOTIATED_CONFIRM_STARTTIME = "negotiated_confirm_starttime";  //双边协商流程确认开始时间
	public static final String NEGOTIATED_CONFIRM_ENDTIME = "negotiated_confirm_endtime";  //双边协商流程确认结束时间
	public static final String NEGOTIATED_CONFIRM_CTRL_STARTTIME = "negotiated_confirm_ctrl_starttime";  //双边协商流程确认控制开始时间
	public static final String NEGOTIATED_CONFIRM_CTRL_ENDTIME = "negotiated_confirm_ctrl_endtime";  //双边协商流程确认控制结束时间
	public static final String CURRENT_PASSWORD = "current_password";  //现货集中开标密码

	public static final String PASSWORD = "password";  //综合能源集中开标密码
	public static final String CENTRAL_BUY_BID_STARTTIME = "central_buy_bid_starttime";  //集中购方申报开始时间
	public static final String CENTRAL_BUY_BID_ENDTIME = "central_buy_bid_endtime";  //集中购方申报结束时间
	public static final String CENTRAL_BUY_BID_CTRL_STARTTIME = "central_buy_bid_ctrl_starttime";  //集中购方申报控制开始时间
	public static final String CENTRAL_BUY_BID_CTRL_ENDTIME = "central_buy_bid_ctrl_endtime";  //集中购方申报控制结束时间
	public static final String CENTRAL_SELL_BID_STARTTIME = "central_sell_bid_starttime";  //集中售方申报开始时间
	public static final String CENTRAL_SELL_BID_ENDTIME = "central_sell_bid_endtime";  //集中售方申报结束时间
	public static final String CENTRAL_SELL_BID_CTRL_STARTTIME = "central_sell_bid_ctrl_starttime";  //集中售方申报控制开始时间
	public static final String CENTRAL_SELL_BID_CTRL_ENDTIME = "central_sell_bid_ctrl_endtime";  //集中售方申报控制结束时间
	public static final String CENTRAL_CHECK_STARTTIME = "central_check_starttime";	 //集中交易校核开始时间	
	public static final String CENTRAL_CHECK_ENDTIME = "central_check_endtime";	 //集中交易校核结束时间
	public static final String CENTRAL_CHECK_CTRL_STARTTIME = "central_check_ctrl_starttime";  //集中交易校核控制开始时间
	public static final String CENTRAL_CHECK_CTRL_ENDTIME = "central_check_ctrl_endtime";  //集中交易校核控制结束时间
	public static final String TRADE_ALGORITHM = "trade_algorithm";  //集中交易交易算法
	public static final String BUY_QUANTITY_ALLOCATION ="buy_quantity_allocation"; //同等排名购方电量分摊方式
	public static final String SELL_QUANTITY_ALLOCATION ="sell_quantity_allocation"; //同等排名售方电量分摊方式
	//挂牌交易参数
	public static final String PACKAGE_SELECT1 = "package_select1";  //套餐1
	public static final String PACKAGE_SELECT2 = "package_select2";  //套餐2
	public static final String PACKAGE_SELECT3 = "package_select3";  //套餐3
	public static final String PACKAGE_SELECT4 = "package_select4";  //套餐4

	public static final String LIST_QUANTITY_SUM = "list_quantity_sum";  //挂牌总电量
	public static final String LIST_GAS_SUM = "list_gas_sum";  //挂牌天然气总量
	public static final String LIST_HEAT_SUM = "list_heat_sum";  //挂牌冷热总量
	public static final String LIST_STARTTIME = "list_starttime";  //流程开始时间
	public static final String LIST_ENDTIME = "list_endtime";  //流程结束时间
	public static final String LIST_CTRL_STARTTIME = "list_ctrl_starttime";  //控制开始时间
	public static final String LIST_CTRL_ENDTIME = "list_ctrl_endtime";  //控制结束时间
}
