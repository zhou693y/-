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
import qrsoft.common.constant.BaseConstant;
import qrsoft.information.dto.input.InspectionPlanInput;
import qrsoft.information.dto.output.InspectionPlanDetailOutput;
import qrsoft.information.dto.output.InspectionPlanOutput;
import qrsoft.information.dto.output.InspectionPointOutput;
import qrsoft.information.dto.page.InspectionPlanPage;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.mapper.*;
import qrsoft.information.service.InspectionPlanService;
import qrsoft.information.service.InspectionPointService;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @ClassName InspectionPlanServiceImpl
 * @Description
 * @Author zh
 * @Date 2021/4/8 17:59
 */
@Service
public class InspectionPlanServiceImpl implements InspectionPlanService {

    @Autowired
    private InspectionPlanMapper planMapper;

    @Autowired
    private InspectionPlanPointMapper planPointMapper;

    @Autowired
    private InspectionPlanUserMapper planUserMapper;

    @Autowired
    private SysUserMapper userMapper;

    @Autowired
    private InspectionPointService pointService;

    @Autowired
    private InspectionPointMapper pointMapper;

    @Autowired
    private InspectionProjectMapper projectMapper;

    @Autowired
    private InspectionManageMapper manageMapper;


    /**
     * @Description 巡检计划分页查询
     * @Date 2021/4/8 18:00
     * @param input: 
     * @return: qrsoft.information.dto.vo.ResultPage<qrsoft.common.entity.InspectionPoint>
     **/
    @Override
    public ResultPage<InspectionPlanOutput> pagePlanByParam(InspectionPlanPage input) {
        QueryWrapper<InspectionPlan> query = new QueryWrapper<>();

        // 查询条件-开始日期结束日期
        if (input.getBeginDate() != null && input.getEndDate() != null )
            query.le("begin_date", input.getBeginDate()).ge("end_date", input.getBeginDate())
                    .or(i->i.le("begin_date", input.getEndDate()).ge("end_date", input.getEndDate()));

        // 查询条件-巡检计划名称
        if (StringUtils.isNotBlank(input.getPlanName()))
            query.like("name", SQLUtil.filter(input.getPlanName()));

        // 倒序
        query.orderByDesc("id");

        // 分页条件
        Page<InspectionPlan> page = new Page<>(input.getPage(), input.getLimit());
        // 查询结果
        Page<InspectionPlan> planPage = planMapper.selectPage(page, query);
        // 数据转换及返回值封装
        ResultPage<InspectionPlanOutput> outputs = new ResultPage<>(planPage);
        List<InspectionPlanOutput> list = planPage.getRecords().stream().map(item -> {
            InspectionPlanOutput output = new InspectionPlanOutput();
            BeanUtils.copyProperties(item, output);
            return  output;
        }).collect(Collectors.toList());

        outputs.setList(list);
        return outputs;
    }

    /**
     * @Description 获取巡检计划详情
     * @Date 2021/4/8 18:00
     * @param id: 
     * @return: qrsoft.common.entity.InspectionPoint
     **/
    @Override
    public InspectionPlanInput detailPlan(Integer id) {
        InspectionPlanInput output = new InspectionPlanInput();
        InspectionPlan plan = planMapper.selectOne(new QueryWrapper<InspectionPlan>().eq("id", id));
        if(plan == null)
            throw new RuntimeException("巡检计划不存在或已被删除，请重试！");
        //为对象赋值
        BeanUtils.copyProperties(plan,output);
        //获取关联巡检点列表
        List<Integer> pointList = planPointMapper.selectList(new QueryWrapper<InspectionPlanPoint>().eq("plan", id)).stream().map(InspectionPlanPoint::getPoint).collect(Collectors.toList());
        output.setPointList(pointList);
        //获取关联用户列表
        List<Integer> userList = planUserMapper.selectList(new QueryWrapper<InspectionPlanUser>().eq("plan", id)).stream().map(InspectionPlanUser::getUser).collect(Collectors.toList());
        output.setUserList(userList);
        return output;
    }

    /**
     * @Description 查看巡检计划详情
     * @Date 2021/4/8 18:00
     * @param id:
     * @return: qrsoft.common.entity.InspectionPoint
     **/
    @Override
    public InspectionPlanDetailOutput viewPlan(Integer id) {
        InspectionPlanDetailOutput output = new InspectionPlanDetailOutput();
        InspectionPlan plan = planMapper.selectOne(new QueryWrapper<InspectionPlan>().eq("id", id));
        if(plan == null)
            throw new RuntimeException("巡检计划不存在或已被删除，请重试！");
        //为对象赋值
        BeanUtils.copyProperties(plan,output);

        //获取计划关联事项列表
        List<InspectionPointOutput> pointList = planPointMapper.selectList(new QueryWrapper<InspectionPlanPoint>().eq("plan", id)).stream().
                map(item -> {
                    InspectionPointOutput pointOutput = new InspectionPointOutput();
                    pointOutput.setItemList(pointService.getItemByPoint(item.getPoint()));
                    InspectionPoint point = pointMapper.selectOne(new QueryWrapper<InspectionPoint>().eq("id", item.getPoint()));
                    if(point != null){
                        pointOutput.setId(point.getId());
                        pointOutput.setName(point.getName());
                        InspectionProject project = projectMapper.selectOne(new QueryWrapper<InspectionProject>().eq("id", point.getProject()));
                        if(project != null){
                            pointOutput.setProjectName(project.getName());
                        }
                    }
                    return pointOutput;
                }).collect(Collectors.toList());
        output.setPointList(pointList);
        //获取关联用户列表
        List<SysUser> userList = planUserMapper.selectList(new QueryWrapper<InspectionPlanUser>().eq("plan", id)).stream()
                .map(item -> userMapper.selectOne(new QueryWrapper<SysUser>().eq("id", item.getUser())))
                .collect(Collectors.toList());
        output.setUserList(userList);
        return output;
    }

    /**
     * @Description 巡检计划保存
     * @Date 2021/4/8 18:00
     * @param input: 
     * @return: void
     **/
    @Override
    @Transactional
    public void saveOrUpdatePlan(InspectionPlanInput input) {

        InspectionPlan plan = input.getId() != null ? planMapper.selectById(input.getId()) : new InspectionPlan();
        if (plan == null)
            throw new RuntimeException("巡检计划不存在或已被删除，请重试！");
        InspectionPlan inspectionPlan = planMapper.selectOne(new QueryWrapper<InspectionPlan>().eq("name", input.getName()));
        if (inspectionPlan != null && inspectionPlan.getId() != input.getId())
            throw new RuntimeException("巡检计划名称已存在，请重新输入！");

        //为对象赋值
        BeanUtils.copyProperties(input, plan);
        //数据保存
        int i = input.getId() == null ? planMapper.insert(plan) : planMapper.updateById(plan);
        //数据保存验证
        if (i != 1)
            throw new RuntimeException("保存巡检计划失败，请重试！");

        //删除之前维护的信息
        if (input.getId() != null){
            planPointMapper.delete(new QueryWrapper<InspectionPlanPoint>().eq("plan", input.getId()));
            planUserMapper.delete(new QueryWrapper<InspectionPlanUser>().eq("plan", input.getId()));
            //生成实际计划
            addPlan(plan,1);
        }else {
            //生成实际计划
            addPlan(plan,0);
        }

        //添加巡检计划关联巡检点
        if(CollectionUtils.isNotEmpty(input.getPointList())){
            input.getPointList().stream().forEach(item -> {
                InspectionPlanPoint planPoint = new InspectionPlanPoint();
                planPoint.setPoint(item);
                planPoint.setPlan(plan.getId());
                planPointMapper.insert(planPoint);
            });
        }
        //添加巡检计划关联用户
        if(CollectionUtils.isNotEmpty(input.getUserList())){
            input.getUserList().stream().forEach(item -> {
                InspectionPlanUser planUser = new InspectionPlanUser();
                planUser.setUser(item);
                planUser.setPlan(plan.getId());
                planUserMapper.insert(planUser);
            });
        }

    }

    /**
     * @Description 删除巡检计划
     * @Date 2021/4/8 18:00
     * @param id: 
     * @return: void
     **/
    @Override
    public void deletePlan(Integer id) {
        int i = planMapper.deleteById(id);
        if (i != 1)
            throw new RuntimeException("删除巡检计划失败，请重试！");
        //删除关联信息
        planPointMapper.delete(new QueryWrapper<InspectionPlanPoint>().eq("plan", id));
        planUserMapper.delete(new QueryWrapper<InspectionPlanUser>().eq("plan", id));
    }

    /**
     * @Description 根据计划生成进度
     * @Date 2021/4/9 16:17

     * @return: null
     **/
    private void addPlan(InspectionPlan plan,Integer type){
        if(type == 1){
            //删除已生成的计划
            manageMapper.delete(new QueryWrapper<InspectionManage>().eq("plan", plan.getId()));
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        //转化日期
        LocalDate beginDate = plan.getBeginDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate endDate = plan.getEndDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        //判断时间是否满足
        while (beginDate.isBefore(endDate)){
            InspectionManage manage = new InspectionManage();
            manage.setPlan(plan.getId());
            manage.setStatus(BaseConstant.INSPECT_NOT);
            manage.setCreateTime(new Date());
            manage.setBeginDate(Date.from(beginDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant()));

            LocalDate localDate = beginDate.plusDays(plan.getDuration() - 1);
            manage.setEndDate(Date.from(localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant()));
            manage.setName(sdf.format(manage.getBeginDate()) + "~" + sdf.format(manage.getEndDate()));
            manageMapper.insert(manage);
            //添加时间间隔
            beginDate = beginDate.plusDays(plan.getIntervals());
        }
    }
}
