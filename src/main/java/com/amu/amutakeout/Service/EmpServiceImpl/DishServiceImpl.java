package com.amu.amutakeout.Service.EmpServiceImpl;

import com.amu.amutakeout.Mapper.DishFlavorMapper;
import com.amu.amutakeout.Mapper.DishMapper;
import com.amu.amutakeout.Service.DishService;
import com.amu.amutakeout.pojo.Dish;
import com.amu.amutakeout.pojo.DishFlavor;
import com.amu.amutakeout.pojo.DishPageQuery;
import com.amu.amutakeout.pojo.PageResult;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DishServiceImpl implements DishService {
    @Autowired
    private DishMapper dishMapper;
    @Autowired
    private DishFlavorMapper dishFlavorMapper;

    @Override
    public PageResult<Dish> pageQuery(DishPageQuery query) {
        PageHelper.startPage(query.getPage(), query.getPageSize());
        List<Dish> records = dishMapper.pageQuery(query);
        Page<Dish> p = (Page<Dish>) records;
        return new PageResult<>(p.getTotal(), records);
    }
    @Transactional
    @Override
    public void insert(Dish dish) {
        dish.setStatus(1);
        dish.setCreateTime(LocalDateTime.now());
        dish.setUpdateTime(LocalDateTime.now());
        dishMapper.insert(dish);
        List<DishFlavor> dishFlavors = dish.getFlavors();
        if(dishFlavors != null && !dishFlavors.isEmpty()){
            for (DishFlavor dishFlavor : dishFlavors){
                dishFlavor.setDishId(dish.getId());

            }
            dishFlavorMapper.insert(dishFlavors);
        }

    }
    @Transactional
    @Override
    public void update(Dish dish) {
        dish.setUpdateTime(LocalDateTime.now());
        dishMapper.update(dish);
        dishFlavorMapper.deleteByDishId(dish.getId());
        List<DishFlavor> dishFlavors = dish.getFlavors();
        if(dishFlavors != null && !dishFlavors.isEmpty()){
            for (DishFlavor dishFlavor : dishFlavors){
                dishFlavor.setDishId(dish.getId());

            }

            dishFlavorMapper.insert(dishFlavors);
        }

    }

    @Override
    public Dish getById(Long id) {
        Dish dishes = dishMapper.getById(id);
        if (dishes == null){
            return null;
        }
        List<DishFlavor> dishFlavors =dishFlavorMapper.getByDishId(id);
        dishes.setFlavors(dishFlavors);
        return dishes;
    }
    @Transactional
    @Override
    public void deleteById(List<Long> ids) {
        for (Long id : ids){
        dishFlavorMapper.deleteByDishId(id);
        }
        dishMapper.deleteById(ids);
    }

    @Override
    public void updateById(Long id, Object status) {
        dishMapper.updateStatus(id,status);
    }

    @Override
    public List<Dish> queryDishesById(Integer categoryId) {
        List<Dish> dishList = dishMapper.queryDishes(categoryId);
        return dishList;
    }

    @Override
    public List<Dish> list(DishPageQuery query) {
        return dishMapper.list(query);
    }
}
