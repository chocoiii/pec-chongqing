package com.pec.web.controller.tool;

import com.pec.common.json.JSONObject;
import com.pec.framework.web.service.DictService;
import com.pec.system.domain.SysDictData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/tool/dict")
public class DictController {
    @Autowired
    private DictService dictService;

    @GetMapping("/getType")
    public List<SysDictData> getType(@RequestParam String type)
    {
        List<SysDictData> list = dictService.getType(type);
        return list;
    }

    @GetMapping("/getLabel")
    public JSONObject getLabel(@RequestParam String dictType,@RequestParam String dictValue)
    {
        JSONObject jsonObject = new JSONObject();
        String list = dictService.getLabel(dictType,dictValue);
        jsonObject.put("label",list);
        return jsonObject;
    }
}
