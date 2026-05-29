package com.amu.amutakeout.Service.EmpServiceImpl;

import com.amu.amutakeout.Mapper.SetMealDishMapper;
import com.amu.amutakeout.Mapper.SetMealMapper;
import com.amu.amutakeout.Service.CategoryService;
import com.amu.amutakeout.Service.SetMealService;
import com.amu.amutakeout.pojo.PageResult;
import com.amu.amutakeout.pojo.SetMeal;
import com.amu.amutakeout.pojo.SetMealDish;
import com.amu.amutakeout.pojo.SetMealPageQuery;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SetMealServiceImpl implements SetMealService {
    @Autowired
    private SetMealMapper setMealMapper;
    @Autowired
    private SetMealDishMapper setMealDishMapper;

    @Override
    public PageResult pageQuery(SetMealPageQuery query) {
        PageHelper.startPage(query.getPage(), query.getPageSize());
        List<SetMeal> records = setMealMapper.pageQuery(query);
        Page<SetMeal> p = (Page<SetMeal>) records;
        return new PageResult<>(p.getTotal(), records);
    }
    @Transactional
    @Override
    public void insert(SetMeal setMeal) {
        setMeal.setCreateTime(LocalDateTime.now());
        setMeal.setUpdateTime(LocalDateTime.now());
        setMealMapper.insert(setMeal);
        Long setmealid = setMeal.getId();
        List<SetMealDish> setmealDishes = setMeal.getSetmealDishes();
        for (SetMealDish setmealDish : setmealDishes){
            setmealDish.setSetMealId(setmealid);
        }

        setMealDishMapper.insert(setmealDishes);

    }

    @Override
    public SetMeal query(Long id) {
        SetMeal setMeal =setMealMapper.query(id);
        if (setMeal == null){
            return null;
        }

        Long setMealId = setMeal.getId();
        List<SetMealDish> setmealDishes = setMealDishMapper.getBySetMealId(setMealId);
        setMeal.setSetmealDishes(setmealDishes);
        return setMeal;
    }
    @Transactional
    @Override
    public void update(SetMeal setMeal) {
        setMeal.setUpdateTime(LocalDateTime.now());
        setMealMapper.update(setMeal);
        Long setMealId = setMeal.getId();
        setMealDishMapper.deleteBySetMealId(setMealId);
        List<SetMealDish> setmealDishes = setMeal.getSetmealDishes();
        if (setmealDishes != null && !setmealDishes.isEmpty()){
            for (SetMealDish setmealDish : setmealDishes){
                setmealDish.setSetMealId(setMealId);
            }
            setMealDishMapper.insert(setmealDishes);
        }

    }

    @Override
    public void deleteById(List<Long> ids) {
        for (Long id : ids){
            setMealDishMapper.deleteBySetMealId(id);
        }
        setMealMapper.deleteById(ids);
    }

    @Override
    public void updateStatusById(Long id, Object status) {
        setMealMapper.updateStatus(id,status);
    }

    @Override
    public List<SetMeal> querySetMealById(Long categoryId) {
        List<SetMeal> setMealList =setMealMapper.getByCategoryId(categoryId);
        return setMealList;
    }

    @Override
    public List<SetMealDish> queryDishesById(Long id) {
        List<SetMealDish> setmealDishes = setMealDishMapper.getBySetMealId(id);
        return setmealDishes;
    }
}
