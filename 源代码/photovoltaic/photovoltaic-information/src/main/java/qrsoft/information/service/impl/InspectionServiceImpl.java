package qrsoft.information.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import qrsoft.common.entity.InspectionItem;
import qrsoft.information.dto.output.InspectionItemDetailOutput;
import qrsoft.information.dto.output.InspectionManageOutput;
import qrsoft.information.dto.output.InspectionProjectOutput;
import qrsoft.information.mapper.InspectionItemMapper;
import qrsoft.information.mapper.InspectionManageMapper;
import qrsoft.information.mapper.InspectionProjectMapper;
import qrsoft.information.service.InspectionService;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @ClassName InspectionServiceImpl
 * @Description
 * @Author zh
 * @Date 2021/4/8 17:59
 */
@Service
public class InspectionServiceImpl implements InspectionService {

    @Autowired
    private InspectionProjectMapper projectMapper;

    @Autowired
    private InspectionItemMapper itemMapper;

    @Autowired
    private InspectionManageMapper manageMapper;

    /**
     * @Description 获取巡检项目列表
     * @Date 2021/4/8 17:59
     * @return: java.util.List<qrsoft.common.entity.InspectionProject>
     **/
    @Override
    public List<InspectionProjectOutput> getProjectList() {
        return projectMapper.selectList(new QueryWrapper<>()).stream().map(item -> {
            InspectionProjectOutput output = new InspectionProjectOutput();
            BeanUtils.copyProperties(item, output);
            return output;
        }).collect(Collectors.toList());
    }

    /**
     * @param projectId:
     * @Description 根据巡检项目获取巡检内容及事项
     * @Date 2021/4/8 17:59
     * @return: java.util.List<qrsoft.common.entity.InspectionItem>
     **/
    @Override
    public List<InspectionItemDetailOutput> getItemListByProject(Integer projectId) {
        return itemMapper.selectList(new QueryWrapper<InspectionItem>().eq("project", projectId)).stream().map(item -> {
            InspectionItemDetailOutput output = new InspectionItemDetailOutput();
            BeanUtils.copyProperties(item, output);
            return output;
        }).collect(Collectors.toList());
    }

    /**
     * @Description 获取巡检进度列表
     * @Date 2021/4/9 16:16
     * @return: java.util.List<qrsoft.common.entity.InspectionManage>
     **/
    @Override
    public Map<String, List<InspectionManageOutput>> getManageList() {
        //根据日期进行分组
        Map<Date, List<InspectionManageOutput>> dataMap = manageMapper.selectList(new QueryWrapper<>()).stream().map(item -> {
            InspectionManageOutput output = new InspectionManageOutput();
            BeanUtils.copyProperties(item, output);
            return output;
        }).collect(Collectors.groupingBy(InspectionManageOutput::getBeginDate));

        //转换日期格式
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Map<String, List<InspectionManageOutput>> resultMap = new HashMap<>();
        Set<Date> sets = dataMap.keySet();
        for (Date key : sets) {
            resultMap.put(sdf.format(key), dataMap.get(key));
        }
        return resultMap;
    }

}
