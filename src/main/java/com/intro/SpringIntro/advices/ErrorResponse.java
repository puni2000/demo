package com.intro.SpringIntro.advices;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


//@AllArgumentConstructor
//@NoArgumentConstructor
//@RequiredArgumentConstructor
@Builder
@Getter
@Setter
public class ErrorResponse {

    private String message;
    private Integer statusCode;
    private LocalDateTime time;

}
