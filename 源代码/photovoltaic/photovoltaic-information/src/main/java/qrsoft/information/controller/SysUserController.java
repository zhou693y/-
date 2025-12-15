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
import qrsoft.information.dto.input.ChangePassword;
import qrsoft.information.dto.input.SysUserInput;
import qrsoft.information.dto.input.SysUserRole;
import qrsoft.information.dto.output.SysUserOutput;
import qrsoft.information.dto.output.SysUserSimpleOutput;
import qrsoft.information.dto.page.SysUserPage;
import qrsoft.information.service.ISysUserService;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/user")
@Api(tags = "用户数据操作")
public class SysUserController {

	@Autowired
	private ISysUserService userService;

	@PostMapping("/save")
	@SysLog(action = "用户数据保存/修改")
	@ApiOperation(value = "用户数据保存/修改")
	public WrappedResult<Boolean> saveOrUpdate(@Validated @RequestBody SysUserInput input) {
		userService.saveOrUpdate(input);
		return WrappedResult.successWrappedResult(true);
	}

	@PostMapping("/pageByParam")
	@SysLog(action = "用户信息分页查询")
	@ApiOperation(value = "用户信息分页查询")
	public WrappedResult<ResultPage<SysUserSimpleOutput>> pageByParam(@RequestBody SysUserPage input) {
		ResultPage<SysUserSimpleOutput> outputs = userService.pageByParam(input);
		return WrappedResult.successWrappedResult(outputs);
	}

	@GetMapping("/detail/{id}")
	@SysLog(action = "获取用户详情")
	@ApiOperation(value = "获取用户详情")
	public WrappedResult<SysUserOutput> detail(@ApiParam(value = "用户id", required = true, example = "0") @PathVariable Integer id) {
		SysUserOutput output = userService.detail(id);
		return WrappedResult.successWrappedResult(output);
	}

	@GetMapping("/delete/{id}")
	@SysLog(action = "删除用户")
	@ApiOperation(value = "删除用户")
	public WrappedResult<Boolean> delete(@ApiParam(value = "用户id", required = true, example = "0") @PathVariable Integer id) {
		userService.delete(id);
		return WrappedResult.successWrappedResult(true);
	}

	@PostMapping("/changePassword")
	@SysLog(action = "修改密码")
	@ApiOperation(value = "修改密码")
	public WrappedResult<Boolean> changePassword(@RequestBody ChangePassword input, HttpServletRequest request) {
		userService.changePassword(input, request);
		return WrappedResult.successWrappedResult(true);
	}

	@GetMapping("/loginOut")
	@SysLog(action = "用户退出")
	@ApiOperation(value = "用户退出")
	public WrappedResult<Boolean> loginOut(HttpServletRequest request) {
		userService.loginOut(request);
		return WrappedResult.successWrappedResult(true);
	}

	@PostMapping("/assignRole")
	@SysLog(action = "用户分配角色")
	@ApiOperation(value = "用户分配角色")
	public WrappedResult<Boolean> assignRole(@RequestBody SysUserRole input) {
		userService.assignRole(input);
		return WrappedResult.successWrappedResult(true);
	}

	@GetMapping("/userList")
	@SysLog(action = "获取用户列表")
	@ApiOperation(value = "获取用户列表")
	public WrappedResult<List<SysUserSimpleOutput>> userList() {
		List<SysUserSimpleOutput> outputs = userService.userList();
		return WrappedResult.successWrappedResult(outputs);
	}
}
