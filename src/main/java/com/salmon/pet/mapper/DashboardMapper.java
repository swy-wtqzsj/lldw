package com.salmon.pet.mapper;

import java.util.Map;
import java.util.List;

/**
 * 后台数据看板统计 Mapper
 */
public interface DashboardMapper {

    /**
     * 查询看板统计数据
     */
    Map<String, Object> selectCounts();

    /** 最近六个月审核通过的领养量，包含零记录月份。 */
    List<Map<String, Object>> selectAdoptionTrend();
}
