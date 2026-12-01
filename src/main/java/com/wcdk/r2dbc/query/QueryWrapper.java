package com.wcdk.r2dbc.query;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * 基础查询条件构造器。
 * @author wcdk
 */
public class QueryWrapper<T> {

    /**
     * 可序列化的实体 Getter 方法引用。
     * @author wcdk
     */
    @FunctionalInterface
    public interface SFunction<T, R> extends Function<T, R>, Serializable {
    }

    private final List<OrderBy> orderByList = new ArrayList<>();
    private SqlExpression expression = new SqlExpression.Empty();
    private Long limit;
    private Long offset;

    /**
     * 创建空查询条件构造器。
     * @author wcdk
     */
    public QueryWrapper() {
    }

    private QueryWrapper(QueryWrapper<T> source) {
        orderByList.addAll(source.orderByList);
        expression = source.expression;
        limit = source.limit;
        offset = source.offset;
    }

    /**
     * 复制当前查询条件构造器。
     * @author wcdk
     * @return 查询条件副本
     */
    public QueryWrapper<T> copy() {
        return new QueryWrapper<>(this);
    }

    /**
     * 添加等于条件。
     * @author wcdk
     */
    public QueryWrapper<T> eq(String column, Object value) {
        return condition(column, "=", value);
    }

    /**
     * 通过实体 Getter 方法引用设置等于条件。
     * @author wcdk
     */
    public QueryWrapper<T> eq(SFunction<T, ?> field, Object value) {
        return eq(LambdaPropertyResolver.columnName(field), value);
    }

    /**
     * 添加不等于条件。
     * @author wcdk
     */
    public QueryWrapper<T> ne(String column, Object value) {
        return condition(column, "<>", value);
    }

    /**
     * 通过实体 Getter 方法引用设置不等于条件。
     * @author wcdk
     */
    public QueryWrapper<T> ne(SFunction<T, ?> field, Object value) {
        return ne(LambdaPropertyResolver.columnName(field), value);
    }

    /**
     * 添加大于条件。
     * @author wcdk
     */
    public QueryWrapper<T> gt(String column, Object value) {
        return condition(column, ">", value);
    }

    /**
     * 通过实体 Getter 方法引用设置大于条件。
     * @author wcdk
     */
    public QueryWrapper<T> gt(SFunction<T, ?> field, Object value) {
        return gt(LambdaPropertyResolver.columnName(field), value);
    }

    /**
     * 添加大于等于条件。
     * @author wcdk
     */
    public QueryWrapper<T> ge(String column, Object value) {
        return condition(column, ">=", value);
    }

    /**
     * 通过实体 Getter 方法引用设置大于等于条件。
     * @author wcdk
     */
    public QueryWrapper<T> ge(SFunction<T, ?> field, Object value) {
        return ge(LambdaPropertyResolver.columnName(field), value);
    }

    /**
     * 添加小于条件。
     * @author wcdk
     */
    public QueryWrapper<T> lt(String column, Object value) {
        return condition(column, "<", value);
    }

    /**
     * 通过实体 Getter 方法引用设置小于条件。
     * @author wcdk
     */
    public QueryWrapper<T> lt(SFunction<T, ?> field, Object value) {
        return lt(LambdaPropertyResolver.columnName(field), value);
    }

    /**
     * 添加小于等于条件。
     * @author wcdk
     */
    public QueryWrapper<T> le(String column, Object value) {
        return condition(column, "<=", value);
    }

    /**
     * 通过实体 Getter 方法引用设置小于等于条件。
     * @author wcdk
     */
    public QueryWrapper<T> le(SFunction<T, ?> field, Object value) {
        return le(LambdaPropertyResolver.columnName(field), value);
    }

    /**
     * 添加模糊匹配条件。
     * @author wcdk
     */
    public QueryWrapper<T> like(String column, Object value) {
        return condition(column, "LIKE", value);
    }

    /**
     * 通过实体 Getter 方法引用设置模糊匹配条件。
     * @author wcdk
     */
    public QueryWrapper<T> like(SFunction<T, ?> field, Object value) {
        return like(LambdaPropertyResolver.columnName(field), value);
    }

    /**
     * 添加集合包含条件。
     * @author wcdk
     */
    public QueryWrapper<T> in(String column, Iterable<?> values) {
        return condition(column, "IN", values);
    }

    /**
     * 通过实体 Getter 方法引用设置集合包含条件。
     * @author wcdk
     */
    public QueryWrapper<T> in(SFunction<T, ?> field, Iterable<?> values) {
        return in(LambdaPropertyResolver.columnName(field), values);
    }

    /**
     * 添加数组包含条件。
     * @author wcdk
     */
    public QueryWrapper<T> inArray(String column, Object values) {
        return condition(column, "IN", values);
    }

    /**
     * 通过实体 Getter 方法引用设置数组包含条件。
     * @author wcdk
     */
    public QueryWrapper<T> inArray(SFunction<T, ?> field, Object values) {
        return inArray(LambdaPropertyResolver.columnName(field), values);
    }

    /**
     * 添加集合不包含条件。
     * @author wcdk
     */
    public QueryWrapper<T> notIn(String column, Iterable<?> values) {
        return condition(column, "NOT IN", values);
    }

    /**
     * 通过实体 Getter 方法引用设置集合不包含条件。
     * @author wcdk
     */
    public QueryWrapper<T> notIn(SFunction<T, ?> field, Iterable<?> values) {
        return notIn(LambdaPropertyResolver.columnName(field), values);
    }

    /**
     * 添加数组不包含条件。
     * @author wcdk
     */
    public QueryWrapper<T> notInArray(String column, Object values) {
        return condition(column, "NOT IN", values);
    }

    /**
     * 通过实体 Getter 方法引用设置数组不包含条件。
     * @author wcdk
     */
    public QueryWrapper<T> notInArray(SFunction<T, ?> field, Object values) {
        return notInArray(LambdaPropertyResolver.columnName(field), values);
    }

    /**
     * 添加为空条件。
     * @author wcdk
     */
    public QueryWrapper<T> isNull(String column) {
        return condition(column, "IS NULL", null);
    }

    /**
     * 通过实体 Getter 方法引用设置为空条件。
     * @author wcdk
     */
    public QueryWrapper<T> isNull(SFunction<T, ?> field) {
        return isNull(LambdaPropertyResolver.columnName(field));
    }

    /**
     * 添加不为空条件。
     * @author wcdk
     */
    public QueryWrapper<T> isNotNull(String column) {
        return condition(column, "IS NOT NULL", null);
    }

    /**
     * 通过实体 Getter 方法引用设置不为空条件。
     * @author wcdk
     */
    public QueryWrapper<T> isNotNull(SFunction<T, ?> field) {
        return isNotNull(LambdaPropertyResolver.columnName(field));
    }

    /**
     * 添加嵌套 AND 条件。
     * @author wcdk
     * @param nested 嵌套条件构造逻辑
     * @return 当前查询条件构造器
     */
    public QueryWrapper<T> and(Consumer<QueryWrapper<T>> nested) {
        return logical(SqlExpression.Operator.AND, nested);
    }

    /**
     * 添加嵌套 OR 条件。
     * @author wcdk
     * @param nested 嵌套条件构造逻辑
     * @return 当前查询条件构造器
     */
    public QueryWrapper<T> or(Consumer<QueryWrapper<T>> nested) {
        return logical(SqlExpression.Operator.OR, nested);
    }

    /**
     * 获取当前条件表达式 AST。
     * @author wcdk
     * @return SQL 条件表达式
     */
    public SqlExpression expression() {
        return expression;
    }

    /**
     * 按字段升序排序。
     * @author wcdk
     */
    public QueryWrapper<T> orderByAsc(String column) {
        return orderBy(column, true);
    }

    /**
     * 通过实体 Getter 方法引用设置升序排序。
     * @author wcdk
     */
    public QueryWrapper<T> orderByAsc(SFunction<T, ?> field) {
        return orderByAsc(LambdaPropertyResolver.columnName(field));
    }

    /**
     * 按字段降序排序。
     * @author wcdk
     */
    public QueryWrapper<T> orderByDesc(String column) {
        return orderBy(column, false);
    }

    /**
     * 通过实体 Getter 方法引用设置降序排序。
     * @author wcdk
     */
    public QueryWrapper<T> orderByDesc(SFunction<T, ?> field) {
        return orderByDesc(LambdaPropertyResolver.columnName(field));
    }

    /**
     * 设置查询条数。
     * @author wcdk
     */
    public QueryWrapper<T> limit(int value) {
        return limit((long) value);
    }

    /**
     * 设置查询条数。
     * @author wcdk
     * @param value 查询条数，必须大于 0
     * @return 当前查询条件构造器
     */
    public QueryWrapper<T> limit(long value) {
        if (value <= 0 || value > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("查询条数必须在 1 到 Integer.MAX_VALUE 之间");
        }
        limit = value;
        return this;
    }

    /**
     * 设置查询偏移量。
     * @author wcdk
     */
    public QueryWrapper<T> offset(Integer value) {
        if (value == null) {
            throw new IllegalArgumentException("查询偏移量不能为空");
        }
        return offset(value.longValue());
    }

    /**
     * 设置查询偏移量。
     * @author wcdk
     * @param value 查询偏移量，不能小于 0
     * @return 当前查询条件构造器
     */
    public QueryWrapper<T> offset(long value) {
        if (value < 0) {
            throw new IllegalArgumentException("查询偏移量不能小于0");
        }
        offset = value;
        return this;
    }

    /**
     * 使用从 1 开始的页码设置分页参数。
     * @author wcdk
     */
    public QueryWrapper<T> page(int pageNo, int pageSize) {
        return page((long) pageNo, (long) pageSize);
    }

    /**
     * 使用从 1 开始的页码设置分页参数。
     * @author wcdk
     * @param pageNo 页码，必须大于 0
     * @param pageSize 页面大小，必须大于 0
     * @return 当前查询条件构造器
     */
    public QueryWrapper<T> page(long pageNo, long pageSize) {
        if (pageNo <= 0) {
            throw new IllegalArgumentException("页码必须大于0");
        }
        if (pageSize <= 0 || pageSize > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("查询条数必须在 1 到 Integer.MAX_VALUE 之间");
        }
        try {
            long calculatedOffset = Math.multiplyExact(pageNo - 1, pageSize);
            limit = pageSize;
            offset = calculatedOffset;
            return this;
        } catch (ArithmeticException error) {
            throw new IllegalArgumentException("分页偏移量计算溢出", error);
        }
    }

/**
 * 获取只读排序条件列表。
 * @author wcdk
 */
    public List<OrderBy> orderByList() {
        return Collections.unmodifiableList(orderByList);
    }

    /**
     * 获取查询条数。
     * @author wcdk
     */
    public Long limit() {
        return limit;
    }

    /**
     * 获取查询偏移量。
     * @author wcdk
     */
    public Long offset() {
        return offset;
    }

    private QueryWrapper<T> condition(String column, String operator, Object value) {
        validateColumn(column, "条件字段");
        Object snapshot = ("IN".equals(operator) || "NOT IN".equals(operator))
                ? snapshotCollection(value) : value;
        // 条件只保存在执行使用的 AST 中。
        if ("IN".equals(operator) || "NOT IN".equals(operator)) {
            expression = append(new SqlExpression.In(column, "NOT IN".equals(operator), (List<?>) snapshot), SqlExpression.Operator.AND);
        } else if ("IS NULL".equals(operator) || "IS NOT NULL".equals(operator)) {
            expression = append(new SqlExpression.NullCheck(column, "IS NOT NULL".equals(operator)), SqlExpression.Operator.AND);
        } else {
            expression = append(new SqlExpression.Comparison(column, operator, snapshot), SqlExpression.Operator.AND);
        }
        return this;
    }

    private QueryWrapper<T> logical(SqlExpression.Operator operator, Consumer<QueryWrapper<T>> nested) {
        if (nested == null) {
            throw new IllegalArgumentException("嵌套条件构造器不能为空");
        }
        QueryWrapper<T> child = new QueryWrapper<>();
        nested.accept(child);
        if (!(child.expression() instanceof SqlExpression.Empty)) {
            expression = append(child.expression(), operator);
        }
        return this;
    }

    private SqlExpression append(SqlExpression next, SqlExpression.Operator operator) {
        if (expression instanceof SqlExpression.Empty) {
            return next;
        }
        if (expression instanceof SqlExpression.Logical logical && logical.operator() == operator) {
            List<SqlExpression> operands = new ArrayList<>(logical.operands());
            operands.add(next);
            return new SqlExpression.Logical(operator, operands);
        }
        return new SqlExpression.Logical(operator, List.of(expression, next));
    }

    private QueryWrapper<T> orderBy(String column, boolean asc) {
        validateColumn(column, "排序字段");
        orderByList.removeIf(existing -> existing.column().equalsIgnoreCase(column));
        orderByList.add(new OrderBy(column, asc));
        return this;
    }

    private void validateColumn(String column, String description) {
        if (column == null || column.isBlank()) {
            throw new IllegalArgumentException(description + "不能为空");
        }
    }

    private Object snapshotCollection(Object value) {
        if (value == null) {
            return List.of();
        }
        List<Object> snapshot = new ArrayList<>();
        if (value instanceof Iterable<?> iterable) {
            iterable.forEach(snapshot::add);
        } else if (value.getClass().isArray()) {
            for (int i = 0; i < java.lang.reflect.Array.getLength(value); i++) {
                snapshot.add(java.lang.reflect.Array.get(value, i));
            }
        } else {
            throw new IllegalArgumentException("IN和NOT IN条件的值必须是集合或数组");
        }
        return Collections.unmodifiableList(snapshot);
    }

    /**
     * 历史查询条件记录；使用 {@link SqlExpression} AST 描述条件。
     * @deprecated 使用 {@link SqlExpression.Comparison}、{@link SqlExpression.In} 或 {@link SqlExpression.NullCheck}。
     * @author wcdk
     */
    @Deprecated(since = "3.6.0", forRemoval = true)
    public record Condition(String column, String operator, Object value) {
    }

    /**
     * 排序条件记录。
     * @author wcdk
     */
    public record OrderBy(String column, boolean asc) {
    }
}
