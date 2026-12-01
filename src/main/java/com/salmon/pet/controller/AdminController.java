package com.salmon.pet.controller;

import com.salmon.pet.mapper.DashboardMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;

@Controller
public class AdminController {

    @Autowired
    private DashboardMapper dashboardMapper;

    @GetMapping("/admin/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("stats", dashboardMapper.selectCounts());
        List<Map<String, Object>> trend = dashboardMapper.selectAdoptionTrend();
        int max = 1;
        for (Map<String, Object> item : trend) {
            max = Math.max(max, ((Number) item.get("total")).intValue());
        }
        for (Map<String, Object> item : trend) {
            int total = ((Number) item.get("total")).intValue();
            item.put("barPercent", total == 0 ? 0 : Math.max(7, total * 100 / max));
        }
        model.addAttribute("adoptionTrend", trend);
        return "admin/dashboard";
    }
}
