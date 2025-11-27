/*
 * Copyright 2002-present the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.springframework.context.annotation;

import java.lang.annotation.Annotation;

import org.springframework.beans.factory.annotation.AnnotatedBeanDefinition;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.core.annotation.AnnotationAttributes;
import org.springframework.util.Assert;

/**
 * A {@link ScopeMetadataResolver} implementation that by default checks for
 * the presence of Spring's {@link Scope @Scope} annotation on the bean class.
 *
 * <p>The exact type of annotation that is checked for is configurable via
 * {@link #setScopeAnnotationType(Class)}.
 *
 * @author Mark Fisher
 * @author Juergen Hoeller
 * @author Sam Brannen
 * @since 2.5
 * @see org.springframework.context.annotation.Scope
 */
public class AnnotationScopeMetadataResolver implements ScopeMetadataResolver {

    private final ScopedProxyMode defaultProxyMode;

    protected Class<? extends Annotation> scopeAnnotationType = Scope.class;


    /**
     * Construct a new {@code AnnotationScopeMetadataResolver}.
     * @see #AnnotationScopeMetadataResolver(ScopedProxyMode)
     * @see ScopedProxyMode#NO
     */
    public AnnotationScopeMetadataResolver() {
        this.defaultProxyMode = ScopedProxyMode.NO;
    }

    /**
     * Construct a new {@code AnnotationScopeMetadataResolver} using the
     * supplied default {@link ScopedProxyMode}.
     * @param defaultProxyMode the default scoped-proxy mode
     */
    public AnnotationScopeMetadataResolver(ScopedProxyMode defaultProxyMode) {
        Assert.notNull(defaultProxyMode, "'defaultProxyMode' must not be null");
        this.defaultProxyMode = defaultProxyMode;
    }


    /**
     * Set the type of annotation that is checked for by this
     * {@code AnnotationScopeMetadataResolver}.
     * @param scopeAnnotationType the target annotation type
     */
    public void setScopeAnnotationType(Class<? extends Annotation> scopeAnnotationType) {
        Assert.notNull(scopeAnnotationType, "'scopeAnnotationType' must not be null");
        this.scopeAnnotationType = scopeAnnotationType;
    }


    @Override
    public ScopeMetadata resolveScopeMetadata(BeanDefinition definition) {
        /* ScopeMetadata 用于封装 Bean 上标注的 @Scope 注解中的属性信息
         * ScopeMetadata 类中包含两个属性，其默认值分别为
         *  private String scopeName = BeanDefinition.SCOPE_SINGLETON;
         *  private ScopedProxyMode scopedProxyMode = ScopedProxyMode.NO;
         */
        ScopeMetadata metadata = new ScopeMetadata();
        if (definition instanceof AnnotatedBeanDefinition annDef) {
            /* 获取 Bean 上标注的 @Scope 注解
             * annDef.getMetadata()：Bean 上的所有注解信息
             * this.scopeAnnotationType：@Scope 注解的 Class 对象
             */
            AnnotationAttributes attributes = AnnotationConfigUtils.attributesFor(
                    annDef.getMetadata(), this.scopeAnnotationType);
            //如果 Bean 上没有 @Scope 注解，则不进入下面的分支，而是直接返回默认的 ScopeMetadata 对象
            if (attributes != null) {
                //获取 @Scope 注解中的 value 属性值（singleton 或者 prototype），并设置给 ScopeMetadata 中的 scopeName 属性
                metadata.setScopeName(attributes.getString("value"));
                //获取 @Scope 注解中的 proxyMode 属性值，并设置给 ScopeMetadata 中的 scopedProxyMode 属性
                ScopedProxyMode proxyMode = attributes.getEnum("proxyMode");
                if (proxyMode == ScopedProxyMode.DEFAULT) {
                    //如果 @Scope 注解中的 proxyMode 属性值为 ScopedProxyMode.DEFAULT，则使用默认的 ScopedProxyMode：ScopedProxyMode.NO
                    proxyMode = this.defaultProxyMode;
                }
                metadata.setScopedProxyMode(proxyMode);
            }
        }
        return metadata;
    }

}
