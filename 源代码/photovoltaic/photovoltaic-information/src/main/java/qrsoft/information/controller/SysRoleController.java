package qrsoft.information.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import qrsoft.information.aspect.SysLog;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.dto.input.SysRoleAuth;
import qrsoft.information.dto.input.SysRoleInput;
import qrsoft.information.dto.output.SysRoleAssignOutput;
import qrsoft.information.dto.output.SysRoleOutput;
import qrsoft.information.dto.page.SysRolePage;
import qrsoft.information.service.ISysRoleService;

@RestController
@RequestMapping("/role")
@Api(tags = "角色数据操作")
public class SysRoleController {

	@Autowired
	private ISysRoleService roleService;

	@PostMapping("/save")
	@SysLog(action = "角色数据保存/修改")
	@ApiOperation(value = "角色数据保存/修改")
	public WrappedResult<Boolean> saveOrUpdate(@Validated @RequestBody SysRoleInput input) {
		roleService.saveOrUpdate(input);
		return WrappedResult.successWrappedResult(true);
	}

	@PostMapping("/pageByParam")
	@SysLog(action = "角色信息分页查询")
	@ApiOperation(value = "角色信息分页查询")
	public WrappedResult<ResultPage<SysRoleOutput>> pageByParam(@RequestBody SysRolePage input) {
		ResultPage<SysRoleOutput> outputs = roleService.pageByParam(input);
		return WrappedResult.successWrappedResult(outputs);
	}

	@GetMapping("/detail/{id}")
	@SysLog(action = "获取角色详情")
	@ApiOperation(value = "获取角色详情")
	public WrappedResult<SysRoleOutput> detail(@ApiParam(value = "角色id", required = true, example = "0") @PathVariable Integer id) {
		SysRoleOutput output = roleService.detail(id);
		return WrappedResult.successWrappedResult(output);
	}

	@GetMapping("/delete/{id}")
	@SysLog(action = "删除角色")
	@ApiOperation(value = "删除角色")
	public WrappedResult<Boolean> delete(@ApiParam(value = "角色id", required = true, example = "0") @PathVariable Integer id) {
		roleService.delete(id);
		return WrappedResult.successWrappedResult(true);
	}

	@PostMapping("/assignAuth")
	@SysLog(action = "角色分配权限")
	@ApiOperation(value = "角色分配权限")
	public WrappedResult<Boolean> assignAuth(@RequestBody SysRoleAuth input) {
		roleService.assignAuth(input);
		return WrappedResult.successWrappedResult(true);
	}

	@GetMapping("/getRoleByUser/{user}")
	@SysLog(action = "用户关联角色获取：用户对应角色列表和全部角色列表")
	@ApiOperation(value = "用户关联角色获取：用户对应角色列表和全部角色列表")
	public WrappedResult<SysRoleAssignOutput> getRoleByUser(@ApiParam(value = "用户id", required = true, example = "0") @PathVariable Integer user) {
		SysRoleAssignOutput output = roleService.getRoleByUser(user);
		return WrappedResult.successWrappedResult(output);
	}
}
