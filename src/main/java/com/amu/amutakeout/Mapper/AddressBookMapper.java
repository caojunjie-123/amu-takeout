package com.amu.amutakeout.Mapper;

import com.amu.amutakeout.pojo.AddressBook;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AddressBookMapper {
    List<AddressBook> listByUserId(Long userId);

    AddressBook getByIdAndUserId(@Param("id") Long id, @Param("userId") Long userId);

    AddressBook getDefaultByUserId(Long userId);

    void insert(AddressBook addressBook);

    void update(AddressBook addressBook);

    void deleteByIdAndUserId(@Param("id") Long id, @Param("userId") Long userId);

    void clearDefault(Long userId);

    void setDefault(@Param("id") Long id, @Param("userId") Long userId);
}
