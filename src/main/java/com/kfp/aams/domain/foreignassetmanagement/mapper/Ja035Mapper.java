package com.kfp.aams.domain.foreignassetmanagement.mapper;

import com.kfp.aams.domain.foreignassetmanagement.dto.Ja035Dto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * W_JA035 외화파생 / 해외선물·옵션 종목등록 MyBatis 매퍼
 */
@Mapper
public interface Ja035Mapper {

    List<Ja035Dto> selectList(@Param("corpGr") String corpGr,
                              @Param("jasanGb") String jasanGb);

    List<Ja035Dto> selectPageList(@Param("corpGr") String corpGr,
                                  @Param("jasanGb") String jasanGb,
                                  @Param("keyword") String keyword,
                                  @Param("offset") int offset,
                                  @Param("limit") int limit);

    long selectTotalCount(@Param("corpGr") String corpGr,
                          @Param("jasanGb") String jasanGb,
                          @Param("keyword") String keyword);

    int insertItem(Ja035Dto item);

    int updateItem(Ja035Dto item);

    int deleteItem(@Param("corpGr") String corpGr,
                   @Param("jmCd") String jmCd,
                   @Param("jasanGb") String jasanGb);

    String selectCurrencyByNation(@Param("nationCd") String nationCd);

    String selectNationByCurrency(@Param("currency") String currency);

    String selectNationByStockGb(@Param("sebuCd") String sebuCd);
}
