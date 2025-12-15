package qrsoft.information.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import qrsoft.common.entity.*;
import qrsoft.common.util.CollectionUtils;
import qrsoft.common.util.SQLUtil;
import qrsoft.information.dto.input.InspectionPlanInput;
import qrsoft.information.dto.input.InspectionPointInput;
import qrsoft.information.dto.output.InspectionItemOutput;
import qrsoft.information.dto.output.InspectionPlanOutput;
import qrsoft.information.dto.output.InspectionPointDetailOutput;
import qrsoft.information.dto.output.InspectionPointOutput;
import qrsoft.information.dto.page.InspectionPlanPage;
import qrsoft.information.dto.page.InspectionPointPage;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.mapper.*;
import qrsoft.information.service.InspectionPointService;
import qrsoft.information.service.InspectionService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @ClassName InspectionPointServiceImpl
 * @Description
 * @Author zh
 * @Date 2021/4/8 17:59
 */
@Service
public class InspectionPointServiceImpl implements InspectionPointService {

    @Autowired
    private InspectionProjectMapper projectMapper;

    @Autowired
    private InspectionPointMapper pointMapper;

    @Autowired
    private InspectionPointDeviceMapper pointDeviceMapper;

    @Autowired
    private InspectionPointItemMapper pointItemMapper;

    @Autowired
    private DeviceMapper deviceMapper;

    @Autowired
    private InspectionItemMapper itemMapper;

    @Autowired
    private InspectionContentMapper contentMapper;

    /**
     * @Description 巡检点分页查询
     * @Date 2021/4/8 18:00
     * @param input: 
     * @return: qrsoft.information.dto.vo.ResultPage<qrsoft.common.entity.InspectionPoint>
     **/
    @Override
    public ResultPage<InspectionPointOutput> pagePointByParam(InspectionPointPage input) {
        QueryWrapper<InspectionPoint> query = new QueryWrapper<>();

        // 查询条件-巡检项目
        if (input.getProject() != null)
            query.eq("project", input.getProject());

        // 查询条件-巡检点名称
        if (StringUtils.isNotBlank(input.getPointName()))
            query.like("name", SQLUtil.filter(input.getPointName()));

        // 倒序
        query.orderByDesc("id");

        // 分页条件
        Page<InspectionPoint> page = new Page<>(input.getPage(), input.getLimit());
        // 查询结果
        Page<InspectionPoint> pointPage = pointMapper.selectPage(page, query);
        // 数据转换及返回值封装
        ResultPage<InspectionPointOutput> outputs = new ResultPage<>(pointPage);
        List<InspectionPointOutput> list = pointPage.getRecords().stream().map(item -> {
            InspectionPointOutput output = new InspectionPointOutput();
            BeanUtils.copyProperties(item, output);
            InspectionProject project = projectMapper.selectOne(new QueryWrapper<InspectionProject>().eq("id", item.getProject()));
            output.setProjectName(Optional.ofNullable(project).orElse(new InspectionProject()).getName());
            return  output;
        }).collect(Collectors.toList());

        outputs.setList(list);
        return outputs;
    }

    /**
     * @Description 获取检查点列表
     * @Date 2021/4/13 17:13
     *
     * @return: qrsoft.information.dto.input.InspectionPointInput
     **/
    @Override
    public List<InspectionPointOutput> getPointList() {
        return pointMapper.selectList(new QueryWrapper<>()).stream().map(item -> {
            InspectionPointOutput output = new InspectionPointOutput();
            BeanUtils.copyProperties(item, output);
            return output;
        }).collect(Collectors.toList());
    }

    /**
     * @Description 获取巡检点详情
     * @Date 2021/4/8 18:00
     * @param id: 
     * @return: qrsoft.common.entity.InspectionPoint
     **/
    @Override
    public InspectionPointInput detailPoint(Integer id) {
        InspectionPointInput output = new InspectionPointInput();
        InspectionPoint point = pointMapper.selectOne(new QueryWrapper<InspectionPoint>().eq("id", id));
        if(point == null)
            throw new RuntimeException("巡检点不存在或已被删除，请重试！");
        //为对象赋值
        BeanUtils.copyProperties(point,output);
        //获取关联设备列表
        List<Integer> deviceList = pointDeviceMapper.selectList(new QueryWrapper<InspectionPointDevice>().eq("point", id)).stream().map(InspectionPointDevice::getDevice).collect(Collectors.toList());
        output.setDeviceList(deviceList);
        //获取关联事项列表
        List<Integer> itemList = pointItemMapper.selectList(new QueryWrapper<InspectionPointItem>().eq("point", id)).stream().map(InspectionPointItem::getItem).collect(Collectors.toList());
        output.setItemList(itemList);
        return output;
    }

    /**
     * @Description 查看巡检点详情
     * @Date 2021/4/8 18:00
     * @param id:
     * @return: qrsoft.common.entity.InspectionPoint
     **/
    @Override
    public InspectionPointDetailOutput viewPoint(Integer id) {
        InspectionPointDetailOutput output = new InspectionPointDetailOutput();
        InspectionPoint point = pointMapper.selectOne(new QueryWrapper<InspectionPoint>().eq("id", id));
        if(point == null)
            throw new RuntimeException("巡检点不存在或已被删除，请重试！");
        //为对象赋值
        BeanUtils.copyProperties(point,output);
        //获取关联设备列表
        List<Device> deviceList = pointDeviceMapper.selectList(new QueryWrapper<InspectionPointDevice>().eq("point", id))
                .stream()
                .map(item -> deviceMapper.selectOne(new QueryWrapper<Device>().eq("id", item.getDevice())))
                .collect(Collectors.toList());
        output.setDeviceList(deviceList);
        //获取项目名称
        InspectionProject project = projectMapper.selectOne(new QueryWrapper<InspectionProject>().eq("id", point.getProject()));
        if(project != null){
            output.setProjectName(project.getName());
        }
        //获取关联事项列表
        output.setItemList(getItemByPoint(id));
        return output;
    }

    /**
     * @Description 巡检点保存
     * @Date 2021/4/8 18:00
     * @param input: 
     * @return: void
     **/
    @Override
    @Transactional
    public void saveOrUpdatePoint(InspectionPointInput input) {
        InspectionPoint point = input.getId() != null ? pointMapper.selectById(input.getId()) : new InspectionPoint();
        if (point == null)
            throw new RuntimeException("巡检点不存在或已被删除，请重试！");
        InspectionPoint inspectionPoint = pointMapper.selectOne(new QueryWrapper<InspectionPoint>().eq("name", input.getName()));
        if (inspectionPoint != null && inspectionPoint.getId() != input.getId())
            throw new RuntimeException("巡检点名称已存在，请重新输入！");

        //为对象赋值
        BeanUtils.copyProperties(input, point);
        //数据保存
        int i = input.getId() == null ? pointMapper.insert(point) : pointMapper.updateById(point);
        //数据保存验证
        if (i != 1)
            throw new RuntimeException("保存巡检点失败，请重试！");

        //删除之前维护的信息
        if (input.getId() != null){
            pointDeviceMapper.delete(new QueryWrapper<InspectionPointDevice>().eq("point", input.getId()));
            pointItemMapper.delete(new QueryWrapper<InspectionPointItem>().eq("point", input.getId()));
        }

        //添加巡检点设备
        if(CollectionUtils.isNotEmpty(input.getDeviceList())){
            input.getDeviceList().stream().forEach(item -> {
                InspectionPointDevice pointDevice = new InspectionPointDevice();
                pointDevice.setDevice(item);
                pointDevice.setPoint(point.getId());
                pointDeviceMapper.insert(pointDevice);
            });
        }
        //添加巡检内容
        if(CollectionUtils.isNotEmpty(input.getItemList())){
            input.getItemList().stream().forEach(item -> {
                InspectionPointItem pointItem = new InspectionPointItem();
                pointItem.setItem(item);
                pointItem.setPoint(point.getId());
                pointItemMapper.insert(pointItem);
            });
        }
    }

    /**
     * @Description 删除巡检点
     * @Date 2021/4/8 18:00
     * @param id: 
     * @return: void
     **/
    @Override
    public void deletePoint(Integer id) {
        int i = pointMapper.deleteById(id);
        if (i != 1)
            throw new RuntimeException("删除巡检点失败，请重试！");
        //删除关联信息
        pointDeviceMapper.delete(new QueryWrapper<InspectionPointDevice>().eq("point", id));
        pointItemMapper.delete(new QueryWrapper<InspectionPointItem>().eq("point", id));
    }

    @Override
    public List<InspectionItemOutput> getItemByPoint(Integer pointId) {
        List<InspectionItemOutput> itemList = pointItemMapper.selectList(new QueryWrapper<InspectionPointItem>().eq("point", pointId)).stream()
                .map(item -> {
                    InspectionItemOutput itemOutput = new InspectionItemOutput();
                    //获取事项
                    InspectionItem inspectionItem = itemMapper.selectOne(new QueryWrapper<InspectionItem>().eq("id", item.getItem()));
                    itemOutput.setItem(Optional.ofNullable(inspectionItem).orElse(new InspectionItem()).getMemo());
                    //获取内容
                    InspectionContent content = contentMapper.selectOne(new QueryWrapper<InspectionContent>().eq("id", inspectionItem.getContentId()));
                    itemOutput.setContent(Optional.ofNullable(content).orElse(new InspectionContent()).getContent());

                    return itemOutput;
                }).collect(Collectors.toList());
        return itemList;
    }

}
