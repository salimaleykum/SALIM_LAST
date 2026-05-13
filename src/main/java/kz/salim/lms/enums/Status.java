package kz.salim.lms.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Status {
    NOT_STARTED(0),
    SENT(1),
    CHECKED(2),
    EXPIRED(3)
    ;

    private final int id;
}
