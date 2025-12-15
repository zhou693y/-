package qrsoft.information.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import qrsoft.information.aspect.SysLog;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.dto.output.SysAuthAssignOutput;
import qrsoft.information.service.ISysAuthService;

@RestController
@RequestMapping("/auth")
@Api(tags = "菜单/权限相关操作")
public class SysAuthController {

	@Autowired
	private ISysAuthService authService;

	@GetMapping("/getAuthByRole/{role}")
	@SysLog(action = "角色关联权限获取:角色对应的权限列表和全部权限树")
	@ApiOperation(value = "角色关联权限获取:角色对应的权限列表和全部权限树")
	public WrappedResult<SysAuthAssignOutput> getAuthByRole(@ApiParam(value = "角色id", required = true, example = "0") @PathVariable Integer role) {
		SysAuthAssignOutput output = authService.getAuthByRole(role);
		return WrappedResult.successWrappedResult(output);
	}
}
