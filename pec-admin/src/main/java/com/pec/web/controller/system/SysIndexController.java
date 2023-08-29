package com.pec.web.controller.system;

import java.util.List;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;

import com.pec.common.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.pec.common.config.Global;
import com.pec.common.core.controller.BaseController;
import com.pec.common.utils.CookieUtils;
import com.pec.common.utils.ServletUtils;
import com.pec.common.utils.StringUtils;
import com.pec.framework.util.ShiroUtils;
import com.pec.system.domain.SysMenu;
import com.pec.system.domain.SysUser;
import com.pec.system.service.ISysConfigService;
import com.pec.system.service.ISysMenuService;
import org.springframework.web.bind.annotation.RestController;

/**
 * 首页 业务处理
 *
 * @author pec
 */
@RestController
public class SysIndexController extends BaseController {
    @Autowired
    private ISysMenuService menuService;

    @Autowired
    private ISysConfigService configService;

    // 系统首页
    @GetMapping("/index")
    public JSONObject index() {
        JSONObject jsonObject = new JSONObject();
        // 取身份信息
        SysUser user = ShiroUtils.getSysUser();
        // 根据用户id取出菜单
        // 使用menuService进行具体的业务处理，跳转到service层
        // 返回一个List对象，其类型是SysMenu
        // SysMenu是一个菜单的权限表对象，其设置了菜单名、类型、父菜单、子菜单等等一系列属性
        List<SysMenu> menus = menuService.selectMenusByUser(user);
        //将相关的信息放入视图map中，类型为String-Object
        jsonObject.put("menus", menus);
        jsonObject.put("user", user);
        //侧边栏主题
        jsonObject.put("sideTheme", configService.selectConfigByKey("sys.index.sideTheme"));
        //皮肤名称
        jsonObject.put("skinName", configService.selectConfigByKey("sys.index.skinName"));
        // 是否开启页脚
        jsonObject.put("ignoreFooter", configService.selectConfigByKey("sys.index.ignoreFooter"));
        //版权年份
        jsonObject.put("copyrightYear", Global.getCopyrightYear());
        //实例是否显示
        jsonObject.put("demoEnabled", Global.isDemoEnabled());

        // 菜单导航显示风格
        String menuStyle = configService.selectConfigByKey("sys.index.menuStyle");
        // 移动端，默认使左侧导航菜单，否则取默认配置
        String indexStyle = ServletUtils.checkAgentIsMobile(ServletUtils.getRequest().getHeader("User-Agent")) ? "index" : menuStyle;

        // 优先Cookie配置导航菜单
        Cookie[] cookies = ServletUtils.getRequest().getCookies();
        for (Cookie cookie : cookies) {
            if (StringUtils.isNotEmpty(cookie.getName()) && "nav-style".equalsIgnoreCase(cookie.getName())) {
                indexStyle = cookie.getValue();
                break;
            }
        }

        //页面地址
        String webIndex = "topnav".equalsIgnoreCase(indexStyle) ? "index-topnav" : "index";
        jsonObject.put("webIndex", webIndex);
        return jsonObject;
        /*String webIndex = "topnav".equalsIgnoreCase(indexStyle) ? "index-topnav" : "index";
        return webIndex;*/
    }

    // 切换主题
    @GetMapping("/system/switchSkin")
    public String switchSkin() {
        return "skin";
    }

    // 切换皮肤
    @GetMapping("/system/switchDerma")
    public String switchDerma() {
        return "derma";
    }

    // 切换菜单
    @GetMapping("/system/menuStyle/{style}")
    public void menuStyle(@PathVariable String style, HttpServletResponse response) {
        CookieUtils.setCookie(response, "nav-style", style);
    }

    // 系统介绍
    @GetMapping("/system/main")
    public JSONObject main() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("version", Global.getVersion());
        return jsonObject;
    }
}
