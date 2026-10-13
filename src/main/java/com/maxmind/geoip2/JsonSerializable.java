package com.maxmind.geoip2;

import com.fasterxml.jackson.annotation.JsonInclude;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.json.JsonMapper;
import java.io.IOException;

/**
 * Interface for classes that can be serialized to JSON.
 * Provides default implementation for toJson() method.
 */
public interface JsonSerializable {

    /**
     * @return JSON representation of this object. The structure is the same as
     * the JSON provided by the GeoIP web service.
     * @throws IOException if there is an error serializing the object to JSON.
     */
    default String toJson() throws IOException {
        JsonMapper mapper = JsonMapper.builder()
                .disable(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES)
            .addModule(new InetAddressModule())
            .changeDefaultPropertyInclusion(incl -> incl.withContentInclusion(JsonInclude.Include.NON_NULL).withValueInclusion(JsonInclude.Include.NON_NULL))
            .changeDefaultPropertyInclusion(incl -> incl.withContentInclusion(JsonInclude.Include.NON_EMPTY).withValueInclusion(JsonInclude.Include.NON_EMPTY))
            .build();

        return mapper.writeValueAsString(this);
    }

}
