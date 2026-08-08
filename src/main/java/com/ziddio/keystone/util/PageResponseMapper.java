package com.ziddio.keystone.util;

import com.ziddio.keystone.domain.dto.response.PageResponseDto;
import org.springframework.data.domain.Page;

import java.util.function.Function;

public final class PageResponseMapper {

    private PageResponseMapper() {
    }

    public static <T, R> PageResponseDto<R> map(
            Page<T> page,
            Function<T, R> mapper
    ) {

        return new PageResponseDto<>(
                page.getContent()
                        .stream()
                        .map(mapper)
                        .toList(),

                page.getNumber(),

                page.getSize(),

                page.getTotalElements(),

                page.getTotalPages(),

                page.isFirst(),

                page.isLast()
        );
    }
}
