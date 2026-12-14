/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package cn.sliew.carp.framework.feign.endpoint;

import org.jspecify.annotations.NonNull;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Represents a service endpoint URL and name.
 */
public class DefaultServiceEndpoint implements ServiceEndpoint {

    /**
     * Name of the service
     */
    @NonNull
    private final String name;

    /**
     * Base API url
     */
    @NonNull
    private final String baseUrl;

    /**
     * Misc. config necessary for the service client.
     */
    @NonNull
    private final Map<String, String> config;

    public DefaultServiceEndpoint(@NonNull String name, @NonNull String baseUrl) {
        this(name, baseUrl, new HashMap<>());
    }

    public DefaultServiceEndpoint(
            @NonNull String name,
            @NonNull String baseUrl,
            @NonNull Map<String, String> config) {
        this.name = Objects.requireNonNull(name);
        this.baseUrl = Objects.requireNonNull(baseUrl);
        this.config = Objects.requireNonNull(config);
    }

    @Override
    @NonNull
    public String getName() {
        return name;
    }

    @Override
    @NonNull
    public String getBaseUrl() {
        return baseUrl;
    }

    @NonNull
    @Override
    public Map<String, String> getConfig() {
        return config;
    }
}
