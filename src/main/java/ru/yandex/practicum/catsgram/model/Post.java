package ru.yandex.practicum.catsgram.model;

import lombok.Data;
import lombok.Builder;
import java.time.Instant;
import lombok.NonNull;

@Data
@Builder
public class Post {
    private Long id;
    private String description;
    private Instant postDate;
}
