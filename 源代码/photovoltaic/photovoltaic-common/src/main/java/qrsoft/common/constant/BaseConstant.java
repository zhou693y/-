package qrsoft.common.constant;

/**
 * @ClassName BaseConstant
 * @Description  常量
 * @Author zh
 * @Date 2021/4/8 14:56
 */

public class BaseConstant {

    /**
     * 电站id默认为1
     */
    public static final Integer STATION = 1;

    /**
     *工单状态(1：新建 2、处理中  3、已解决  4、关闭)
     */
    public static final Integer ORDER_STATUS_NEW = 1;

    public static final Integer ORDER_STATUS_PROCESSING = 2;

    public static final Integer ORDER_STATUS_SOLVED = 3;

    public static final Integer ORDER_STATUS_CLOSED = 4;

    /**
     * 巡检状态(0未巡检，1巡检中，2已巡检3、未完成)
     */
    public static final Integer INSPECT_NOT = 0;

    public static final Integer INSPECTING = 1;

    public static final Integer INSPECTED = 2;

    public static final Integer INSPECTUN_DONE = 3;

    /**
     * 日期查询类型(0天，1月，2年)
     */
    public static final Integer DATE_DAY = 0;

    public static final Integer DATE_MONTH = 1;

    public static final Integer DATE_YEAR = 2;


    /**
     * 设备类型:逆变器
     */
    public static final int DEVICE_INVERTER = 0;

    /**
     * 设备类型:汇流箱
     */
    public static final int DEVICE_COMBINER_BOX = 1;

    /**
     * 设备类型:直流柜
     */
    public static final int DEVICE_DC_CABINET = 2;

    /**
     * 设备类型:气象站4
     */
    public static final int DEVICE_WEATHER = 3;

    /**
     * 设备类型:电表
     */
    public static final int DEVICE_AMMETER = 4;

    /**
     * 电表名称
     */
    public static final String[] ammeterList = {"01号电表", "02号电表"};

    /**
     * 逆变器名称
     * <p>
     * 对应电表个数
     */
    public static final String[] inverterList = {"01号逆变器", "02号逆变器"};

    /**
     * 直流柜名称
     * <p>
     * 对应逆变器个数
     */
    public static final String[] dcCabinetList = {"01号直流柜", "02号直流柜"};

    /**
     * 汇流箱名称
     * <p>
     * 一维长度对应逆变器个数
     */
    public static final String[][] combinerBoxList = {{"01号汇流箱", "02号汇流箱"}, {"03号汇流箱", "04号汇流箱", "05号汇流箱"}};

    /**
     * 固定电压值
     */
    public static final String VOLTAGE = "220";
}
