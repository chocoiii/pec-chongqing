package com.pec.web.controller.system;

import com.pec.common.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.pec.common.annotation.Log;
import com.pec.common.config.Global;
import com.pec.common.core.controller.BaseController;
import com.pec.common.core.domain.AjaxResult;
import com.pec.common.enums.BusinessType;
import com.pec.common.utils.StringUtils;
import com.pec.common.utils.file.FileUploadUtils;
import com.pec.framework.shiro.service.SysPasswordService;
import com.pec.framework.util.ShiroUtils;
import com.pec.system.domain.SysUser;
import com.pec.system.service.ISysUserService;

/**
 * 个人信息 业务处理
 * 
 * @author pec
 */
@RestController
@RequestMapping("/system/user/profile")
public class SysProfileController extends BaseController
{
    private static final Logger log = LoggerFactory.getLogger(SysProfileController.class);

    private String prefix = "system/user/profile";

    @Autowired
    private ISysUserService userService;
    
    @Autowired
    private SysPasswordService passwordService;

    /**
     * 个人信息
     */
    @GetMapping()
    public JSONObject profile()
    {
        JSONObject jsonObject = new JSONObject();
        SysUser user = ShiroUtils.getSysUser();
        jsonObject.put("user", user);
        jsonObject.put("roleGroup", userService.selectUserRoleGroup(user.getUserId()));
        jsonObject.put("postGroup", userService.selectUserPostGroup(user.getUserId()));
        return jsonObject;
    }

    @GetMapping("/checkPassword")
    public boolean checkPassword(String password)
    {
        SysUser user = ShiroUtils.getSysUser();
        if (passwordService.matches(user, password))
        {
            return true;
        }
        return false;
    }

    @GetMapping("/resetPwd")
    public JSONObject resetPwd()
    {
        JSONObject jsonObject = new JSONObject();
        SysUser user = ShiroUtils.getSysUser();
        jsonObject.put("user", userService.selectUserById(user.getUserId()));
        return jsonObject;
    }

    @Log(title = "重置密码", businessType = BusinessType.UPDATE)
    @PostMapping("/resetPwd")
    public AjaxResult resetPwd(String oldPassword, String newPassword)
    {
        SysUser user = ShiroUtils.getSysUser();
        if (StringUtils.isNotEmpty(newPassword) && passwordService.matches(user, oldPassword))
        {
            user.setSalt(ShiroUtils.randomSalt());
            user.setPassword(passwordService.encryptPassword(user.getLoginName(), newPassword, user.getSalt()));
            if (userService.resetUserPwd(user) > 0)
            {
                ShiroUtils.setSysUser(userService.selectUserById(user.getUserId()));
                return success();
            }
            return error();
        }
        else
        {
            return error("修改密码失败，旧密码错误");
        }
    }

    /**
     * 修改用户
     */
    @GetMapping("/edit")
    public JSONObject edit()
    {
        JSONObject jsonObject = new JSONObject();
        SysUser user = ShiroUtils.getSysUser();
        jsonObject.put("user", userService.selectUserById(user.getUserId()));
        return jsonObject;
    }

    /**
     * 修改头像
     */
    @GetMapping("/avatar")
    public JSONObject avatar()
    {
        JSONObject jsonObject = new JSONObject();
        SysUser user = ShiroUtils.getSysUser();
        jsonObject.put("user", userService.selectUserById(user.getUserId()));
        return jsonObject;
    }

    /**
     * 修改用户
     */
    @Log(title = "个人信息", businessType = BusinessType.UPDATE)
    @PostMapping("/update")
    public AjaxResult update(SysUser user)
    {
        SysUser currentUser = ShiroUtils.getSysUser();
        currentUser.setUserName(user.getUserName());
        currentUser.setEmail(user.getEmail());
        currentUser.setPhonenumber(user.getPhonenumber());
        currentUser.setSex(user.getSex());
        if (userService.updateUserInfo(currentUser) > 0)
        {
            ShiroUtils.setSysUser(userService.selectUserById(currentUser.getUserId()));
            return success();
        }
        return error();
    }

    /**
     * 保存头像
     */
    @Log(title = "个人信息", businessType = BusinessType.UPDATE)
    @PostMapping("/updateAvatar")
    public AjaxResult updateAvatar(@RequestParam("avatarfile") MultipartFile file)
    {
        SysUser currentUser = ShiroUtils.getSysUser();
        try
        {
            if (!file.isEmpty())
            {
                String avatar = FileUploadUtils.upload(Global.getAvatarPath(), file);
                currentUser.setAvatar(avatar);
                if (userService.updateUserInfo(currentUser) > 0)
                {
                    ShiroUtils.setSysUser(userService.selectUserById(currentUser.getUserId()));
                    return success();
                }
            }
            return error();
        }
        catch (Exception e)
        {
            log.error("修改头像失败！", e);
            return error(e.getMessage());
        }
    }
}
