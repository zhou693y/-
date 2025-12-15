package qrsoft.information.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import qrsoft.common.entity.*;
import qrsoft.common.util.SQLUtil;
import qrsoft.common.constant.BaseConstant;
import qrsoft.information.dto.input.HandleOrderInput;
import qrsoft.information.dto.output.WorkOrderHistoryOutput;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.input.WorkOrderInput;
import qrsoft.information.dto.output.WorkOrderOutput;
import qrsoft.information.dto.page.WorkOrderPage;
import qrsoft.information.mapper.*;
import qrsoft.information.service.IWorkOrderService;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @ClassName WorkOrderServiceImpl
 * @Description 故障工单管理实现类
 * @Author zh
 * @Date 2021/4/6 16:22
 */

@Service
public class WorkOrderServiceImpl implements IWorkOrderService {

    @Autowired
    private WorkOrderMapper orderMapper;

    @Autowired
    private WorkOrderDeviceMapper orderDeviceMapper;

    @Autowired
    private WorkOrderUserMapper orderUserMapper;

    @Autowired
    private WorkOrderHistoryMapper orderHistoryMapper;

    @Autowired
    private DeviceMapper deviceMapper;

    @Autowired
    private SysUserMapper userMapper;

    /**
     * @Description 分页查询
     * @Date 2021/4/8 13:20
     * @param input:
     * @return: qrsoft.information.dto.vo.ResultPage<qrsoft.information.dto.output.WorkOrderOutput>
     **/
    @Override
    public ResultPage<WorkOrderOutput> pageByParam(WorkOrderPage input) {
        QueryWrapper<WorkOrder> query = new QueryWrapper<>();
        // 查询条件-设备类型
        if (input.getDeviceType() != null)
            query.eq("device_type", input.getDeviceType());

        // 查询条件-设备名称
        if (StringUtils.isNotBlank(input.getDeviceName()))
            query.inSql("id","SELECT DISTINCT work_order FROM work_order_device WHERE device IN (SELECT id FROM device WHERE `name` LIKE '%" + SQLUtil.filter(input.getDeviceName()) + "%')");

        // 查询条件-工单来源
        if (input.getType() != null)
            query.eq("type", input.getType());

        // 查询条件-日期
        if (input.getBeginDate() != null && input.getBeginDate() != null)
            query.between("exception_time", input.getBeginDate(), input.getEndDate());

        // 查询条件-处理人员
        if (input.getUserName() != null)
            query.inSql("id","SELECT DISTINCT work_order FROM work_order_user WHERE `user` IN (SELECT id FROM sys_user WHERE `name` LIKE '%" + SQLUtil.filter(input.getUserName()) + "%')");

        // 查询条件-工单状态
        if (input.getStatus() != null)
            query.eq("status", input.getStatus());

        // 倒序
        query.orderByDesc("id");

        // 分页条件
        Page<WorkOrder> page = new Page<>(input.getPage(), input.getLimit());
        // 查询结果
        Page<WorkOrder> orderPage = orderMapper.selectPage(page, query);
        // 数据转换及返回值封装
        ResultPage<WorkOrderOutput> outputs = new ResultPage<>(orderPage);
        List<WorkOrderOutput> list = orderPage.getRecords().stream().map(WorkOrderOutput::entityToOutput)
                .collect(Collectors.toList());
        //获取工单关联的设备以及处理人
        list.stream().forEach(item -> {
            List<String> devices = orderDeviceMapper.selectList(new QueryWrapper<WorkOrderDevice>().eq("work_order", item.getId()))
                    .stream().map(it -> {
                        Device device = deviceMapper.selectOne(new QueryWrapper<Device>().eq("id", it.getDevice()));
                        return Optional.ofNullable(device).orElse(new Device()).getName();
                    }).collect(Collectors.toList());
            item.setDeviceNames(devices);

            List<Integer> operateUsers = orderUserMapper.selectList(new QueryWrapper<WorkOrderUser>().eq("work_order", item.getId()))
                    .stream().map(WorkOrderUser::getUser).collect(Collectors.toList());
            item.setOperateUsers(operateUsers);

            List<String> operateUserNames = orderUserMapper.selectList(new QueryWrapper<WorkOrderUser>().eq("work_order", item.getId()))
                    .stream().map(it -> {
                        SysUser user = userMapper.selectOne(new QueryWrapper<SysUser>().eq("id", it.getUser()));
                        return Optional.ofNullable(user).orElse(new SysUser()).getName();
                    }).collect(Collectors.toList());
            item.setOperateUserNames(operateUserNames);
        });
        outputs.setList(list);
        return outputs;
    }

    /**
     * @Description 根据id获取详细信息
     * @Date 2021/4/8 13:21
     * @param id:
     * @return: qrsoft.information.dto.output.WorkOrderOutput
     **/
    @Override
    public WorkOrderOutput detail(Integer id) {
        WorkOrder order = orderMapper.selectById(id);
        if (order == null)
            throw new RuntimeException("工单信息不存在或已被删除，请重试！");
        WorkOrderOutput output = new WorkOrderOutput();
        BeanUtils.copyProperties(order,output);
        //获取工单关联的设备以及处理人
        List<Integer> devices = orderDeviceMapper.selectList(new QueryWrapper<WorkOrderDevice>().eq("work_order", id))
                .stream().map(WorkOrderDevice::getDevice).collect(Collectors.toList());
        output.setDevices(devices);
        //获取设备名称
        List<String> deviceNames = devices.stream().map(it -> {
            Device device = deviceMapper.selectOne(new QueryWrapper<Device>().eq("id", it));
            return Optional.ofNullable(device).orElse(new Device()).getName();
        }).collect(Collectors.toList());
        output.setDeviceNames(deviceNames);

        List<Integer> operateUsers = orderUserMapper.selectList(new QueryWrapper<WorkOrderUser>().eq("work_order", id))
                .stream().map(WorkOrderUser::getUser).collect(Collectors.toList());
        output.setOperateUsers(operateUsers);

        List<String> operateUserNames = operateUsers.stream().map(it -> {
                    SysUser user = userMapper.selectOne(new QueryWrapper<SysUser>().eq("id", it));
                    return Optional.ofNullable(user).orElse(new SysUser()).getName();
                }).collect(Collectors.toList());
        output.setOperateUserNames(operateUserNames);
        //获取下单人姓名
        SysUser user = userMapper.selectOne(new QueryWrapper<SysUser>().eq("id", order.getUser()));
        output.setUserName(Optional.ofNullable(user).orElse(new SysUser()).getName());

        //获取处理历史记录
        List<WorkOrderHistoryOutput> historyList = orderHistoryMapper.selectList(new QueryWrapper<WorkOrderHistory>().eq("work_order", id)).stream()
                .map(item -> {
                    WorkOrderHistoryOutput historyOutput = new WorkOrderHistoryOutput();
                    BeanUtils.copyProperties(item, historyOutput);
                    SysUser sysUser = userMapper.selectOne(new QueryWrapper<SysUser>().eq("id", item.getUser()));
                    historyOutput.setUserName(Optional.ofNullable(sysUser).orElse(new SysUser()).getName());
                    return historyOutput;
                }).collect(Collectors.toList());
        output.setHistoryList(historyList);
        return output;
    }

    @Override
    @Transactional
    public void saveOrUpdate(WorkOrderInput input) {
        WorkOrder order = input.getId() != null ? orderMapper.selectById(input.getId()) : new WorkOrder();
        if (order == null)
            throw new RuntimeException("工单信息不存在或已被删除，请重试！");
        WorkOrder workOrder = orderMapper.selectOne(new QueryWrapper<WorkOrder>().eq("title", input.getTitle()));
        if (workOrder != null && workOrder.getId() != input.getId())
            throw new RuntimeException("工单标题已存在，请重新输入！");

        //为对象赋值
        BeanUtils.copyProperties(input, order);
        //数据保存
        int i = input.getId() == null ? orderMapper.insert(order) : orderMapper.updateById(order);
        //数据保存验证
        if (i != 1)
            throw new RuntimeException("保存工单失败，请重试！");

        //删除之前维护的信息
        if (input.getId() != null){
            orderUserMapper.delete(new QueryWrapper<WorkOrderUser>().eq("work_order", input.getId()));
            orderDeviceMapper.delete(new QueryWrapper<WorkOrderDevice>().eq("work_order", input.getId()));
        }
        //重新添加新的信息
        //添加工单处理人
        input.getOperateUsers().stream().forEach(item -> {
            WorkOrderUser orderUser = new WorkOrderUser();
            orderUser.setUser(item);
            orderUser.setWorkOrder(order.getId());
            orderUserMapper.insert(orderUser);
        });

        //添加工单故障设备
        input.getDevices().stream().forEach(item -> {
            WorkOrderDevice orderDevice = new WorkOrderDevice();
            orderDevice.setDevice(item);
            orderDevice.setWorkOrder(order.getId());
            orderDeviceMapper.insert(orderDevice);
        });
    }

    /**
     * @Description 删除工单
     * @Date 2021/4/8 13:26
     * @param id:
     * @return: void
     **/
    @Override
    @Transactional
    public void delete(Integer id) {
        int i = orderMapper.deleteById(id);
        if (i != 1)
            throw new RuntimeException("删除工单失败，请重试！");
        //删除关联信息
        orderDeviceMapper.delete(new QueryWrapper<WorkOrderDevice>().eq("work_order", id));
        orderUserMapper.delete(new QueryWrapper<WorkOrderUser>().eq("work_order", id));
        orderHistoryMapper.delete(new QueryWrapper<WorkOrderHistory>().eq("work_order", id));
    }

    /**
     * @Description 处理工单
     * @Date 2021/4/8 14:53
     * @param input:
     * @return: void
     **/
    @Override
    @Transactional
    public void handleOrder(HandleOrderInput input) {
        WorkOrder order = orderMapper.selectById(input.getWorkOrder());
        if (order == null)
            throw new RuntimeException("工单信息不存在或已被删除，请重试！");
        if(order.getStatus() == BaseConstant.ORDER_STATUS_CLOSED){
            throw new RuntimeException("该工单处理已关闭！");
        }
        WorkOrderHistory history = new WorkOrderHistory();
        //为对象赋值
        BeanUtils.copyProperties(input, history);
        history.setHandleTime(new Date());
        int i = orderHistoryMapper.insert(history);
        if (i != 1)
            throw new RuntimeException("处理工单失败，请重试！");

        //修改工单状态
        order.setStatus(input.getOrderStatus());
        orderMapper.updateById(order);
    }
}
