package com.wcdk.r2dbc.query;

import com.wcdk.r2dbc.repository.metadata.RepositoryMetadata;

import java.io.Serializable;
import java.lang.invoke.MethodHandleInfo;
import java.lang.invoke.MethodType;
import java.lang.invoke.SerializedLambda;
import java.lang.reflect.Method;

/**
 * Lambda 属性解析器，统一通过实体元数据获取数据库列。
 * @author wcdk
 */
@FunctionalInterface
public interface LambdaPropertyResolver {

    /**
     * 解析 Lambda 对应的实体字段，并返回统一元数据中的列定义。
     * @author wcdk
     * @param getter Lambda Getter
     * @param metadata 实体元数据
     * @return 字段列定义
     */
    RepositoryMetadata.FieldColumn resolve(Serializable getter, RepositoryMetadata metadata);

    /** 获取历史 Wrapper 共用的不引用标识符元数据，按实体类缓存。 */
    static RepositoryMetadata metadata(Class<?> entityClass) {
        return Default.METADATA.get(entityClass);
    }

    /**
     * 返回默认 Lambda 属性解析器。
     * @author wcdk
     * @return 默认解析器
     */
    static LambdaPropertyResolver defaultResolver() {
        return Default.INSTANCE;
    }

    /**
     * 从 Getter 方法引用推断实体类型并获取映射列。
     * @author wcdk
     */
    static String columnName(Serializable getter) {
        SerializedLambda lambda = Default.serializedLambda(getter);
        int kind = lambda.getImplMethodKind();
        if (lambda.getCapturedArgCount() != 0
                || (kind != MethodHandleInfo.REF_invokeVirtual && kind != MethodHandleInfo.REF_invokeInterface)) {
            throw new IllegalArgumentException("Lambda 字段必须使用实体 Getter 方法引用");
        }
        Class<?> entityClass = MethodType.fromMethodDescriptorString(
                lambda.getInstantiatedMethodType(), getter.getClass().getClassLoader()).parameterType(0);
        return Default.INSTANCE.resolve(lambda, metadata(entityClass)).rawName();
    }

    /**
     * 默认 Lambda 属性解析实现。
     * @author wcdk
     */
    final class Default implements LambdaPropertyResolver {
        private static final Default INSTANCE = new Default();
        private static final ClassValue<RepositoryMetadata> METADATA = new ClassValue<>() {
            @Override
            protected RepositoryMetadata computeValue(Class<?> type) {
                var properties = new com.wcdk.r2dbc.config.WcdkR2dbcProperties();
                properties.setQuoteIdentifier(false);
                return new RepositoryMetadata(type, properties);
            }
        };

        @Override
        public RepositoryMetadata.FieldColumn resolve(Serializable getter, RepositoryMetadata metadata) {
            if (getter == null) {
                throw new IllegalArgumentException("Lambda 字段不能为空");
            }
            if (metadata == null) {
                throw new IllegalArgumentException("实体元数据不能为空");
            }
            return resolve(serializedLambda(getter), metadata);
        }

        private RepositoryMetadata.FieldColumn resolve(SerializedLambda lambda, RepositoryMetadata metadata) {
            return metadata.columnByName(propertyName(lambda.getImplMethodName()));
        }

        private static SerializedLambda serializedLambda(Serializable getter) {
            if (getter == null) {
                throw new IllegalArgumentException("Lambda 字段不能为空");
            }
            try {
                Method writeReplace = getter.getClass().getDeclaredMethod("writeReplace");
                writeReplace.setAccessible(true);
                return (SerializedLambda) writeReplace.invoke(getter);
            } catch (ReflectiveOperationException | ClassCastException exception) {
                throw new IllegalArgumentException("无法解析 Lambda 字段，请使用实体 Getter 方法引用", exception);
            }
        }

        private String propertyName(String methodName) {
            String suffix;
            if (methodName.startsWith("get") && methodName.length() > 3) {
                suffix = methodName.substring(3);
            } else if (methodName.startsWith("is") && methodName.length() > 2) {
                suffix = methodName.substring(2);
            } else if (methodName.startsWith("set") && methodName.length() > 3) {
                suffix = methodName.substring(3);
            } else {
                throw new IllegalArgumentException("Lambda 必须引用实体 Getter 方法：" + methodName);
            }
            return suffix.length() > 1 && Character.isUpperCase(suffix.charAt(1))
                    ? suffix
                    : Character.toLowerCase(suffix.charAt(0)) + suffix.substring(1);
        }
    }
}
